package com.marvol.shoppinglist.domain.model

data class ShoppingList(
    val id: String,
    val name: String,
    val createdAt: Long,
    val updatedAt: Long
)
