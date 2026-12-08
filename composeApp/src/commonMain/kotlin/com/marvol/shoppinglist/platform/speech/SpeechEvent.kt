package com.marvol.shoppinglist.platform.speech

import com.marvol.shoppinglist.domain.model.DictationLanguage

sealed interface SpeechEvent {
    data class Partial(val text: String) : SpeechEvent
    data class Utterance(val text: String) : SpeechEvent
    data class Error(val error: SpeechError) : SpeechEvent
}

sealed interface SpeechError {
    data object PermissionDenied : SpeechError
    data object NoSpeechDetected : SpeechError
    data class LanguageNotSupported(val language: DictationLanguage) : SpeechError
    data object ServiceUnavailable : SpeechError
    data class Unknown(val message: String, val cause: Throwable? = null) : SpeechError
}
