pluginManagement {
  repositories {
    google()
    mavenCentral()
    gradlePluginPortal()
  }
}

dependencyResolutionManagement {
  repositories {
    google()
    mavenCentral()
  }
}

enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

rootProject.name = "flow-android"
include(
  ":flow",
  ":flow-sample-common",
  ":flow-sample-helloworld",
  ":flow-sample-intents",
  ":flow-sample-basic",
  ":flow-sample-multikey",
  ":flow-sample-orientation-lock",
  ":flow-sample-tree",
)
