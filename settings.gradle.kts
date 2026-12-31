pluginManagement {
    plugins {
        id("com.android.library") version "8.13.2"
    }

    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral { content { excludeGroupByRegex("io\\.approov(\\..+)?") } }
        // io.approov packages come only from here
        maven {
            url = uri("https://maven.approov.io")
            content { includeGroupByRegex("io\\.approov(\\..+)?") }
        }
    }
}

rootProject.name = "approov-service-android-webview"
