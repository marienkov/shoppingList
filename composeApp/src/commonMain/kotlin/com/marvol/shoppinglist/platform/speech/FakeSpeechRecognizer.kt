package com.marvol.shoppinglist.platform.speech

import com.marvol.shoppinglist.domain.model.DictationLanguage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.onCompletion

class FakeSpeechRecognizer(
    var isAvailableValue: Boolean = true,
    var isPermissionGrantedValue: Boolean = true,
) : SpeechRecognizer {

    private val _events = MutableSharedFlow<SpeechEvent>(replay = 64, extraBufferCapacity = 64)
    val events: Flow<SpeechEvent> = _events.asSharedFlow()

    private var _isListening: Boolean = false
    val isListening: Boolean get() = _isListening

    private var _lastListenedLanguage: DictationLanguage? = null
    val lastListenedLanguage: DictationLanguage? get() = _lastListenedLanguage

    private var _stopListeningCount: Int = 0
    val stopListeningCount: Int get() = _stopListeningCount

    override fun isAvailable(): Boolean = isAvailableValue

    override fun isPermissionGranted(): Boolean = isPermissionGrantedValue

    override fun listen(language: DictationLanguage): Flow<SpeechEvent> {
        _lastListenedLanguage = language
        _isListening = true
        return _events.asSharedFlow()
            .onCompletion { _isListening = false }
    }

    override fun stopListening() {
        _stopListeningCount++
        _isListening = false
    }

    suspend fun emitEvent(event: SpeechEvent) {
        _events.emit(event)
    }

    fun tryEmitEvent(event: SpeechEvent): Boolean {
        return _events.tryEmit(event)
    }

    fun emitPartial(text: String) {
        tryEmitEvent(SpeechEvent.Partial(text))
    }

    fun emitUtterance(text: String) {
        tryEmitEvent(SpeechEvent.Utterance(text))
    }

    fun emitError(error: SpeechError) {
        tryEmitEvent(SpeechEvent.Error(error))
    }

    fun reset() {
        _isListening = false
        _lastListenedLanguage = null
        _stopListeningCount = 0
    }
}
