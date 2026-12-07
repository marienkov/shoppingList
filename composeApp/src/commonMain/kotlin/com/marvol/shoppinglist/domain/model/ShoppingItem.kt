package com.marvol.shoppinglist.domain.model

data class ShoppingItem(
    val id: String,
    val listId: String,
    val text: String,
    val categoryId: String,
    val position: Int,
    val isCompleted: Boolean = false,
    val createdAt: Long
)
