package com.marvol.shoppinglist.platform.speech.di

import com.marvol.shoppinglist.platform.speech.FakeSpeechRecognizer
import com.marvol.shoppinglist.platform.speech.SpeechRecognizer
import org.koin.dsl.bind
import org.koin.dsl.module

val platformSpeechModule = module {
    single { FakeSpeechRecognizer() } bind SpeechRecognizer::class
}
