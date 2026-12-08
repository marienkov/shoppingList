package com.marvol.shoppinglist.platform.speech

import com.marvol.shoppinglist.domain.model.DictationLanguage
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class FakeSpeechRecognizerTest {

    @Test
    fun defaultStateIsAvailableAndGranted() {
        val recognizer = FakeSpeechRecognizer()
        assertTrue(recognizer.isAvailable())
        assertTrue(recognizer.isPermissionGranted())
        assertFalse(recognizer.isListening)
        assertNull(recognizer.lastListenedLanguage)
        assertEquals(0, recognizer.stopListeningCount)
    }

    @Test
    fun listenUpdatesListeningStateAndLanguage() = runBlocking {
        val recognizer = FakeSpeechRecognizer()
        val collectedEvents = mutableListOf<SpeechEvent>()

        val job = launch {
            recognizer.listen(DictationLanguage.UKRAINIAN).collect { event ->
                collectedEvents.add(event)
            }
        }

        kotlinx.coroutines.yield()

        assertTrue(recognizer.isListening)
        assertEquals(DictationLanguage.UKRAINIAN, recognizer.lastListenedLanguage)

        recognizer.emitPartial("моло")
        recognizer.emitUtterance("молоко")
        recognizer.emitError(SpeechError.NoSpeechDetected)

        kotlinx.coroutines.yield()

        job.cancelAndJoin()

        assertFalse(recognizer.isListening)

        assertEquals(3, collectedEvents.size)
        assertEquals(SpeechEvent.Partial("моло"), collectedEvents[0])
        assertEquals(SpeechEvent.Utterance("молоко"), collectedEvents[1])
        assertEquals(SpeechEvent.Error(SpeechError.NoSpeechDetected), collectedEvents[2])
    }

    @Test
    fun stopListeningIncrementsCountAndUpdatesListeningFlag() {
        val recognizer = FakeSpeechRecognizer()
        assertEquals(0, recognizer.stopListeningCount)

        recognizer.stopListening()
        assertEquals(1, recognizer.stopListeningCount)
        assertFalse(recognizer.isListening)
    }

    @Test
    fun customAvailabilityAndPermissionFlags() {
        val recognizer = FakeSpeechRecognizer(
            isAvailableValue = false,
            isPermissionGrantedValue = false,
        )
        assertFalse(recognizer.isAvailable())
        assertFalse(recognizer.isPermissionGranted())

        recognizer.isAvailableValue = true
        recognizer.isPermissionGrantedValue = true
        assertTrue(recognizer.isAvailable())
        assertTrue(recognizer.isPermissionGranted())
    }

    @Test
    fun resetClearsState() = runBlocking {
        val recognizer = FakeSpeechRecognizer()
        val job = launch {
            recognizer.listen(DictationLanguage.ENGLISH).collect {}
        }

        kotlinx.coroutines.yield()

        assertTrue(recognizer.isListening)
        assertEquals(DictationLanguage.ENGLISH, recognizer.lastListenedLanguage)

        recognizer.stopListening()
        assertEquals(1, recognizer.stopListeningCount)

        job.cancelAndJoin()

        recognizer.reset()
        assertFalse(recognizer.isListening)
        assertNull(recognizer.lastListenedLanguage)
        assertEquals(0, recognizer.stopListeningCount)
    }
}
