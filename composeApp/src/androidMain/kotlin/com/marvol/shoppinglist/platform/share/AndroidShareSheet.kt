package com.marvol.shoppinglist.platform.share

import android.content.Context
import android.content.Intent
import androidx.core.content.FileProvider
import java.io.File

class AndroidShareSheet(
    private val context: Context
) : ShareSheet {

    override fun share(payload: SharePayload) {
        val sharedDir = File(context.cacheDir, "shared_lists")
        if (sharedDir.exists()) {
            sharedDir.listFiles()?.filter { it.extension.lowercase() == "html" }?.forEach { file ->
                file.delete()
            }
        } else {
            sharedDir.mkdirs()
        }

        val sourceFile = File(payload.filePath)
        val targetFile = File(sharedDir, sourceFile.name)

        if (sourceFile.exists()) {
            sourceFile.copyTo(targetFile, overwrite = true)
        } else {
            targetFile.writeText("")
        }

        val authority = "${context.packageName}.fileprovider"
        val uri = FileProvider.getUriForFile(context, authority, targetFile)

        val sendIntent = Intent(Intent.ACTION_SEND).apply {
            type = payload.mimeType
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_TITLE, payload.title)
            putExtra(Intent.EXTRA_TEXT, payload.message)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        val chooserIntent = Intent.createChooser(sendIntent, payload.title).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }

        context.startActivity(chooserIntent)
    }
}
