package com.example

import org.gradle.api.NamedDomainObjectContainer
import org.jetbrains.kotlin.gradle.plugin.KotlinCompilation

internal fun <T : KotlinCompilation<*>> NamedDomainObjectContainer<T>.onlyNotTestCompilations(): List<T> =
    filter { compilation ->
        !compilation.name.contains(KotlinCompilation.TEST_COMPILATION_NAME, ignoreCase = true)
    }