plugins {
  alias(libs.plugins.android.library)
}

android {
  namespace = "flow.sample.common"
  compileSdk {
    version = release(libs.versions.compileSdk.get().toInt()) {
      minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
    }
  }

  defaultConfig {
    minSdk = libs.versions.minSdk.get().toInt()
    vectorDrawables.useSupportLibrary = true
  }
}

kotlin {
  jvmToolchain(libs.versions.jvmTarget.get().toInt())
}

dependencies {
  implementation(projects.flow)

  api(libs.material)
}
