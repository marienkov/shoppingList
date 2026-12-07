package com.marvol.shoppinglist.domain.di

import com.marvol.shoppinglist.domain.engine.CategoryResolver
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.module

val domainModule = module {
    singleOf(::CategoryResolver)
}
