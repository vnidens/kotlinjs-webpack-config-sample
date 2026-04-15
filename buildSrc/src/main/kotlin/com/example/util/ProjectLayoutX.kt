package com.example

import org.gradle.api.file.Directory
import org.gradle.api.file.ProjectLayout
import org.gradle.api.provider.Provider
import java.nio.file.Paths

internal fun ProjectLayout.intermediatesDir(vararg pathComponents: String): Provider<Directory> {
    val subpath = Paths.get(ProjectPaths.Example.Intermediates, *pathComponents).toString()

    return buildDirectory.dir(subpath)
}