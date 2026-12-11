package com.marvol.shoppinglist.platform.share.di

import com.marvol.shoppinglist.platform.share.FakeShareSheet
import com.marvol.shoppinglist.platform.share.ShareSheet
import org.koin.core.module.Module
import org.koin.dsl.bind
import org.koin.dsl.module

actual val platformShareModule: Module = module {
    single { FakeShareSheet() } bind ShareSheet::class
}
