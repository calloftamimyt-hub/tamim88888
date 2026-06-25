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
