# Kotlin Webpack Gradle Plugin Customization Limitations

This project demonstrates the lack of customization options in the Kotlin Webpack Gradle Plugin API and shows the workarounds currently required.

## Current Limitations

### 1. No Webpack Plugin Support
The `org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackConfig` class does not provide any way to add custom Webpack plugins through Gradle DSL.

### 2. Missing `enforce` Field in Rules
The `org.jetbrains.kotlin.gradle.targets.js.webpack.KotlinWebpackRule` class lacks an `enforce` field to control rule application order.

**Workaround example - abusing the test field:**
```kotlin
init {
    // Kotlin plugin doesn't contain a field for setting `enforce` field value
    // so instead we are abusing its implementation of the Webpack config file
    // output to inject this flag into the structure.
    test.convention(
        "/\\.m?js$/,\nenforce: \"pre\""
    )
}
```

## Why webpack.config.d is not sufficient

While the `webpack.config.d` directory can be used for configuration files, it's not suitable when configuration needs to be:
- Generated dynamically from Gradle plugin code
- Based on runtime data from other Gradle tasks
- Integrated with Gradle's build caching system

## Proposed API changes

### 1. Add Plugins support
```kotlin
class KotlinWebpackConfig {
    var plugins: List<KotlinWebpackPlugin>
}
```

### 2. Add `enforce` field to KotlinWebpackRule

```kotlin
class KotlinWebpackRule {
  var enforce: String? = null
}
```

## Project Structure

### buildSrc/
Custom Gradle plugin demonstrating workarounds for current limitations:

- `CustomWebpackConfigPlugin.kt` - main plugin
- `CustomWebpackRule.kt` - custom Webpack rule with enforce hack

### customWebpackConfig/
Example Kotlin Multiplatform application for demonstrating the issues.

## Running

To see the workarounds in action and generate patched Webpack configurations:

```bash
./gradlew aasemble
```

There will be "From loader" lines present in the command's output originating from `loader.js` source code.