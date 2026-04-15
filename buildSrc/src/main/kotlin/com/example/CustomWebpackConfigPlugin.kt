package com.example

import com.example.ExportWebpackPlugins.Companion.WEBPACK_DIR_NAME
import com.example.util.dependsOnIterable
import com.example.util.finalizedBy
import org.gradle.api.Action
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension
import org.jetbrains.kotlin.gradle.targets.js.ir.KotlinJsIrTarget

class CustomWebpackConfigPlugin : Plugin<Project> {
    override fun apply(project: Project) {

        project.afterEvaluate {
            val kmpExtension =
                project.extensions.findByType(KotlinMultiplatformExtension::class.java)
            val jsTarget = kmpExtension?.targets?.firstOrNull { it is KotlinJsIrTarget }
                ?: return@afterEvaluate

            (jsTarget as KotlinJsIrTarget).browser {
                commonWebpackConfig {
                    rules {
                        rule(
                            CustomWebpackRule::class.java,
                            "myRule",
                            object : Action<CustomWebpackRule> {
                                override fun execute(rule: CustomWebpackRule) {
                                    rule.loader.set {
                                        project.layout
                                            .intermediatesDir(WEBPACK_DIR_NAME)
                                            .get()
                                            .file(ExportWebpackPlugins.LOADER_FILE_NAME)
                                            .asFile
                                    }
                                }
                            }
                        )
                    }
                }
            }

            val exportWebpackPluginsTask = ExportWebpackPlugins.register(
                project.tasks,
            ) { task ->
                task.dependsOnIterable(
                    jsTarget.compilations.onlyNotTestCompilations()
                        .map { it.compileTaskProvider }
                )
            }

            jsTarget.compilations.onlyNotTestCompilations()
                .map { it.compileTaskProvider }
                .forEach { compileTask ->
                    compileTask.finalizedBy(
                        exportWebpackPluginsTask
                    )
                }
        }
    }
}