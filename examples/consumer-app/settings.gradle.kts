pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        // the Approov packages are here, not on Maven Central
        maven {
            url = uri("https://maven.approov.io")
            content { includeGroup("io.approov") }
        }
    }
}

rootProject.name = "ConsumerExample"
include(":app")
include(":approov-service-android-webview")
project(":approov-service-android-webview").projectDir = file("third_party/approov-service-android-webview")
