package com.marvol.shoppinglist.domain.model

data class Category(
    val id: String,
    val sortOrder: Int
)

object PredefinedCategories {
    val FRUIT_VEG = Category(
        id = "fruit_veg",
        sortOrder = 1
    )

    val BAKERY = Category(
        id = "bakery",
        sortOrder = 2
    )

    val DAIRY = Category(
        id = "dairy",
        sortOrder = 3
    )

    val MEAT_FISH = Category(
        id = "meat_fish",
        sortOrder = 4
    )

    val HOUSEHOLD = Category(
        id = "household",
        sortOrder = 5
    )

    val OTHER = Category(
        id = "other",
        sortOrder = 6
    )

    val ALL: List<Category> = listOf(
        FRUIT_VEG,
        BAKERY,
        DAIRY,
        MEAT_FISH,
        HOUSEHOLD,
        OTHER
    ).sortedBy { it.sortOrder }

    fun findById(id: String): Category {
        return ALL.find { it.id == id } ?: OTHER
    }
}
