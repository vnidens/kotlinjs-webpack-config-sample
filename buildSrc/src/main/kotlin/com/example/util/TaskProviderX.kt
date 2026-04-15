package com.example.util

import org.gradle.api.Action
import org.gradle.api.Task
import org.gradle.api.tasks.TaskProvider

internal fun <T : Task> TaskProvider<T>.finalizedBy(vararg paths: Any) {
    configure(object : Action<T> {
        override fun execute(t: T) {
            t.finalizedBy(*paths)
        }
    })
}

