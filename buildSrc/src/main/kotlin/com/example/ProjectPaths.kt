package com.example

internal interface ProjectPaths {

    object Gradle {
        internal const val Intermediates: String = "intermediates"
    }

    object Example {
        internal const val Base: String = "custom-webpack-config"
        internal const val Intermediates: String = "${Gradle.Intermediates}/$Base"
    }
}