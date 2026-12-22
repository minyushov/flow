import com.vanniktech.maven.publish.DeploymentValidation

plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.vanniktech.maven.publish)
}

android {
  namespace = "flow"
  compileSdk {
    version = release(libs.versions.compileSdk.get().toInt()) {
      minorApiLevel = libs.versions.compileSdkMinor.get().toInt()
    }
  }

  defaultConfig {
    minSdk = libs.versions.minSdk.get().toInt()
  }
}

kotlin {
  jvmToolchain(libs.versions.jvmTarget.get().toInt())
}

dependencies {
  compileOnly(libs.androidx.annotation)

  testCompileOnly(libs.androidx.annotation)
  testImplementation(libs.junit)
  testImplementation(libs.assertj)
  testImplementation(libs.mockito)
}

mavenPublishing {
  coordinates("io.github.minyushov", "flow", "3.0.0")
  publishToMavenCentral(validateDeployment = DeploymentValidation.VALIDATED)
  signAllPublications()

  pom {
    name = "flow"
    description = "Flow gives names to your Activity's UI states, navigates between them, and remembers where it's been."
    url = "https://github.com/minyushov/flow"
    developers {
      developer {
        id = "minyushov"
        name = "Semyon Minyushov"
        email = "minyushov@gmail.com"
      }
    }
    licenses {
      license {
        name = "Apache-2.0"
        url = "https://www.apache.org/licenses/LICENSE-2.0.txt"
      }
    }
    scm {
      connection = "https://github.com/minyushov/flow.git"
      developerConnection = "https://github.com/minyushov/flow.git"
      url = "https://github.com/minyushov/flow/tree/master"
    }
  }
}
