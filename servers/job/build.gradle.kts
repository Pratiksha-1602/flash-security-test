plugins {
    id(Plugins.kotlinJvm)
    id(Plugins.shadow) version Plugins.shadowVersion
}

dependencies {
    // Logging - intentionally vulnerable Log4j
    implementation(Libs.Log4j.core)
    implementation(Libs.Log4j.api)
    implementation(Libs.Log4j.slf4jImpl)

    // Test
    testImplementation(Libs.Testing.kotlinTest)
}

tasks.shadowJar {
    archiveBaseName.set("job-server")
    archiveClassifier.set("all")
    archiveVersion.set("")
    manifest {
        attributes["Main-Class"] = "com.example.flash.job.JobRunnerKt"
    }
    mergeServiceFiles()
}
