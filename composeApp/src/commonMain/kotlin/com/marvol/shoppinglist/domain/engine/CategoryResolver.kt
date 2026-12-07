package com.marvol.shoppinglist.domain.engine

import com.marvol.shoppinglist.domain.engine.dictionaries.EnglishCategoryDictionary
import com.marvol.shoppinglist.domain.engine.dictionaries.UkrainianCategoryDictionary
import com.marvol.shoppinglist.domain.model.Category
import com.marvol.shoppinglist.domain.model.LearnedCategory
import com.marvol.shoppinglist.domain.model.PredefinedCategories

class CategoryResolver {
    private val allDictionaries: List<Map<String, String>> = listOf(
        EnglishCategoryDictionary.STEMS,
        UkrainianCategoryDictionary.STEMS
    )

    fun resolveCategory(
        rawText: String,
        learnedCategories: List<LearnedCategory> = emptyList()
    ): Category {
        val normalizedKey = KeyNormalizer.normalize(rawText)
        if (normalizedKey.isBlank()) {
            return PredefinedCategories.OTHER
        }

        // 1. Check exact match in learned categories override
        val learnedMatch = learnedCategories.find { it.matchKey == normalizedKey }
        if (learnedMatch != null) {
            return PredefinedCategories.findById(learnedMatch.categoryId)
        }

        // 2. Check bundled stem dictionaries (longest stem match wins across EN and UK)
        var bestCategoryId: String? = null
        var maxLength = 0

        val tokens = normalizedKey.split(" ")

        for (dict in allDictionaries) {
            for ((stem, categoryId) in dict) {
                if (normalizedKey.startsWith(stem) || tokens.any { it.startsWith(stem) }) {
                    if (stem.length > maxLength) {
                        maxLength = stem.length
                        bestCategoryId = categoryId
                    }
                }
            }
        }

        if (bestCategoryId != null) {
            return PredefinedCategories.findById(bestCategoryId)
        }

        // 3. Fallback to OTHER
        return PredefinedCategories.OTHER
    }
}
