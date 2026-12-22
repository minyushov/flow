plugins {
  alias(libs.plugins.android.application)
}

android {
  namespace = "flow.sample.tree"
  compileSdk {
    version = release(libs.versions.compileSdk.get().toInt()) {
      minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
    }
  }

  defaultConfig {
    applicationId = "flow.sample.tree"
    minSdk = libs.versions.minSdk.get().toInt()
    targetSdk = libs.versions.targetSdk.get().toInt()
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }
}

kotlin {
  jvmToolchain(libs.versions.jvmTarget.get().toInt())
}

dependencies {
  implementation(projects.flow)
  implementation(projects.flowSampleCommon)

  implementation(libs.androidx.core.ktx)

  androidTestImplementation(libs.androidx.test.runner)
  androidTestImplementation(libs.androidx.test.espresso)
  androidTestImplementation(libs.androidx.test.junit)
}
