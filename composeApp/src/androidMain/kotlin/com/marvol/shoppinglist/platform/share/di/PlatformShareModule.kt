package com.marvol.shoppinglist.platform.share.di

import com.marvol.shoppinglist.platform.share.AndroidShareSheet
import com.marvol.shoppinglist.platform.share.ShareSheet
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformShareModule: Module = module {
    single { AndroidShareSheet(get()) } bind ShareSheet::class
}
