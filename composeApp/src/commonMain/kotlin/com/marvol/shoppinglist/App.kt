package com.marvol.shoppinglist

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.marvol.shoppinglist.ui.components.DesignSystemShowcaseContent
import com.marvol.shoppinglist.ui.theme.ShoppingListTheme

@Composable
fun App() {
    ShoppingListTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) {
            DesignSystemShowcaseContent()
        }
    }
}
