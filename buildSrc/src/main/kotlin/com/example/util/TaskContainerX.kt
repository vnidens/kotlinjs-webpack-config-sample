package com.example

import org.gradle.api.Action
import org.gradle.api.Task
import org.gradle.api.tasks.TaskContainer
import org.gradle.api.tasks.TaskProvider

inline fun <reified T : Task> TaskContainer.register(
    name: String,
    action: Action<T>,
): TaskProvider<T> =
    register(name, T::class.java, action)