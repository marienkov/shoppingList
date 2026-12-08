package com.marvol.shoppinglist.platform.speech

import com.marvol.shoppinglist.domain.model.DictationLanguage
import kotlinx.coroutines.flow.Flow

interface SpeechRecognizer {
    fun isAvailable(): Boolean
    fun isPermissionGranted(): Boolean
    fun listen(language: DictationLanguage): Flow<SpeechEvent>
    fun stopListening()
}
