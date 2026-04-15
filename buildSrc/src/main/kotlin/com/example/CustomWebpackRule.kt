package com.example

import org.gradle.api.file.RegularFileProperty
import org.gradle.api.tasks.InputFile
import org.gradle.api.tasks.PathSensitive
import org.gradle.api.tasks.PathSensitivity
import org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackRule
import javax.inject.Inject

internal abstract class CustomWebpackRule
@Inject
constructor(name: String) : KotlinWebpackRule(name) {
    @get:InputFile
    @get:PathSensitive(PathSensitivity.RELATIVE)
    abstract val loader: RegularFileProperty

    init {
        // This is a hack to enforce the loader to be added
        // as a preprocessing loader.
        // Kotlin plugin doesn't contain a field for setting the `enforce` field value
        // so instead we are abusing implementation of the Webpack config file
        // output to inject this flag into the structure.
        test.convention(
            "/\\.m?js$/,\nenforce: \"pre\""
        )

        enabled.convention(true)
    }

    override fun loaders(): List<Loader> =
        listOf(
            Loader(
                loader = "\"${loader.get().asFile.absolutePath}\"",
                options = mapOf(
                    "config" to """{ "key": "value" }"""
                )
            )
        )
}