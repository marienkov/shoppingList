package com.marvol.shoppinglist.platform.share

data class SharePayload(
    val filePath: String,
    val title: String,
    val message: String,
    val mimeType: String = "text/html"
)
