package com.example.util

import org.gradle.api.Task

internal fun Task.dependsOnIterable(dependencies: Iterable<Any>) {
    dependsOn(*dependencies.toList().toTypedArray())
}