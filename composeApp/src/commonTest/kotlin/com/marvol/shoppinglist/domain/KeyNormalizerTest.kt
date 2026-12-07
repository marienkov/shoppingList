package com.marvol.shoppinglist.domain

import com.marvol.shoppinglist.domain.engine.KeyNormalizer
import kotlin.test.Test
import kotlin.test.assertEquals

class KeyNormalizerTest {

    @Test
    fun testLowercaseAndTrim() {
        assertEquals("apple", KeyNormalizer.normalize("  APPLE  "))
    }

    @Test
    fun testStripNumbersAndUnitsUkrainian() {
        assertEquals("свіже м'ясо", KeyNormalizer.normalize("2.5 kg свіже м'ясо"))
        assertEquals("молоко", KeyNormalizer.normalize("1 л молоко"))
        assertEquals("яблука", KeyNormalizer.normalize("3 кг яблука"))
    }

    @Test
    fun testStripNumbersAndUnitsEnglish() {
        assertEquals("fresh milk", KeyNormalizer.normalize("2 bottles of fresh milk"))
        assertEquals("apples", KeyNormalizer.normalize("5 lbs apples"))
        assertEquals("sugar", KeyNormalizer.normalize("500 g sugar"))
    }

    @Test
    fun testPreserveUkrainianApostrophe() {
        assertEquals("м'ясо", KeyNormalizer.normalize("М'ЯСО"))
        assertEquals("м’ясо", KeyNormalizer.normalize("М’ЯСО"))
    }

    @Test
    fun testFallbackWhenOnlyStopWords() {
        assertEquals("kg", KeyNormalizer.normalize("kg"))
    }
}
