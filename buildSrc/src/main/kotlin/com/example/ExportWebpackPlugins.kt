package com.example

import kotlinx.serialization.ExperimentalSerializationApi
import org.gradle.api.DefaultTask
import org.gradle.api.file.ConfigurableFileCollection
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.tasks.Classpath
import org.gradle.api.tasks.InputFiles
import org.gradle.api.tasks.OutputDirectory
import org.gradle.api.tasks.TaskAction
import org.gradle.api.tasks.TaskContainer
import org.gradle.api.tasks.TaskProvider
import java.nio.file.Paths

@OptIn(ExperimentalSerializationApi::class)
abstract class ExportWebpackPlugins : DefaultTask() {

    @get:OutputDirectory
    public abstract val webpackModulesDir: DirectoryProperty

    init {
        webpackModulesDir.convention(
            project.layout
                .intermediatesDir(WEBPACK_DIR_NAME)
        )
    }

    @TaskAction
    fun execute() {
        exportSharedModulesAsVariablesWebpackPlugin()
        exportLoaderFile()
    }

    private fun exportSharedModulesAsVariablesWebpackPlugin() {
        webpackModulesDir.get()
            .asFile
            .resolve(CUSTOM_PLUGIN_FILE_NAME)
            .outputStream()
            .use { writer ->
                requireNotNull(
                    this::class.java
                        .classLoader
                        .getResourceAsStream(
                            Paths.get(
                                WEBPACK_DIR_NAME,
                                CUSTOM_PLUGIN_FILE_NAME,
                            )
                                .toString()
                        )
                ) {
                    "Cannot prepare custom Webpack plugins"
                }
                    .copyTo(writer)
            }
    }

    private fun exportLoaderFile() {
        webpackModulesDir.get()
            .asFile
            .resolve(LOADER_FILE_NAME)
            .outputStream()
            .use { writer ->
                requireNotNull(
                    this::class.java
                        .classLoader
                        .getResourceAsStream(
                            "${WEBPACK_DIR_NAME}/$LOADER_FILE_NAME"
                        )
                ) {
                    "Cannot prepare custom Webpack loader"
                }
                    .copyTo(writer)
            }
    }

    public companion object {
        internal const val WEBPACK_DIR_NAME = "webpack"
        internal const val LOADER_FILE_NAME = "loader.js"
        internal const val CUSTOM_PLUGIN_FILE_NAME = "CustomWebpackPlugin.js"

        public const val DEFAULT_TASK_NAME: String = "exportWebpackPlugins"

        public fun register(
            tasks: TaskContainer,
            name: String = DEFAULT_TASK_NAME,
            configure: (ExportWebpackPlugins) -> Unit = {}
        ): TaskProvider<ExportWebpackPlugins> = tasks.register(name, configure)
    }
}
