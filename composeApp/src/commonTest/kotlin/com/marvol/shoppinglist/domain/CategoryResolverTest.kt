package com.marvol.shoppinglist.domain

import com.marvol.shoppinglist.domain.engine.CategoryResolver
import com.marvol.shoppinglist.domain.model.LearnedCategory
import com.marvol.shoppinglist.domain.model.PredefinedCategories
import kotlin.test.Test
import kotlin.test.assertEquals

class CategoryResolverTest {

    private val resolver = CategoryResolver()

    @Test
    fun testLearnedCategoryOverrideMatch() {
        val learned = listOf(
            LearnedCategory(matchKey = "молоко", categoryId = "meat_fish", updatedAt = 1000L)
        )
        val resolved = resolver.resolveCategory("1л молоко", learned)
        assertEquals(PredefinedCategories.MEAT_FISH, resolved)
    }

    @Test
    fun testBundledDictionaryMatchUkrainian() {
        val resolvedApple = resolver.resolveCategory("2 кг яблука")
        assertEquals(PredefinedCategories.FRUIT_VEG, resolvedApple)

        val resolvedBread = resolver.resolveCategory("батон нарізний")
        assertEquals(PredefinedCategories.BAKERY, resolvedBread)

        val resolvedMilk = resolver.resolveCategory("свіже молоко")
        assertEquals(PredefinedCategories.DAIRY, resolvedMilk)

        val resolvedMeat = resolver.resolveCategory("куряче філе")
        assertEquals(PredefinedCategories.MEAT_FISH, resolvedMeat)

        val resolvedSoap = resolver.resolveCategory("мило рідке")
        assertEquals(PredefinedCategories.HOUSEHOLD, resolvedSoap)
    }

    @Test
    fun testBundledDictionaryMatchEnglish() {
        val resolvedBanana = resolver.resolveCategory("3 bananas")
        assertEquals(PredefinedCategories.FRUIT_VEG, resolvedBanana)

        val resolvedCroissant = resolver.resolveCategory("fresh croissant")
        assertEquals(PredefinedCategories.BAKERY, resolvedCroissant)

        val resolvedCheese = resolver.resolveCategory("cheddar cheese")
        assertEquals(PredefinedCategories.DAIRY, resolvedCheese)

        val resolvedChicken = resolver.resolveCategory("chicken breast")
        assertEquals(PredefinedCategories.MEAT_FISH, resolvedChicken)

        val resolvedShampoo = resolver.resolveCategory("hair shampoo")
        assertEquals(PredefinedCategories.HOUSEHOLD, resolvedShampoo)
    }

    @Test
    fun testFallbackToOther() {
        val resolvedUnknown = resolver.resolveCategory("xyz123 unusual gadget")
        assertEquals(PredefinedCategories.OTHER, resolvedUnknown)
    }

    @Test
    fun testCategoryStoreWalkOrder() {
        val categories = PredefinedCategories.ALL
        assertEquals(
            listOf("fruit_veg", "bakery", "dairy", "meat_fish", "household", "other"),
            categories.map { it.id }
        )
        assertEquals(listOf(1, 2, 3, 4, 5, 6), categories.map { it.sortOrder })
    }
}
