/*
 * Copyright (c) 2024. Ryan Wong (hello@ryanwebmail.com)
 */

rootProject.name = "GMap2iCal"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
        maven("https://jitpack.io")
    }
}

include(":composeApp")
