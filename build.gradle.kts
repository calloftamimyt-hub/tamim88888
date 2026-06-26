// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.roborazzi) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.gms.google.services) apply false
  alias(libs.plugins.kotlinx.serialization) apply false
}

tasks.register("restoreProject") {
    doLast {
        val url = java.net.URL("https://github.com/circlebazarchannel-commits/lamia/archive/refs/heads/main.zip")
        val zipFile = file("repo.zip")
        url.openStream().use { input ->
            java.io.FileOutputStream(zipFile).use { output ->
                input.copyTo(output)
            }
        }
        
        project.copy {
            from(zipTree(zipFile))
            into(file("temp_extract"))
        }
        
        project.copy {
            from(file("temp_extract/lamia-main"))
            into(file("."))
        }
        
        project.delete("temp_extract")
        project.delete("repo.zip")
    }
}
