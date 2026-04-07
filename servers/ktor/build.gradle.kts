plugins {
    id(Plugins.kotlinJvm)
    id(Plugins.shadow) version Plugins.shadowVersion
    id(Plugins.kotlinSerialization) version Libs.kotlinVersion
    java
}

dependencies {
    // Ktor server
    implementation(Libs.Ktor.serverCore)
    implementation(Libs.Ktor.serverNetty)
    implementation(Libs.Ktor.serverContentNegotiation)
    implementation(Libs.Ktor.serializationJson)
    implementation(Libs.Ktor.serverStatusPages)

    // Logging - intentionally vulnerable Log4j
    implementation(Libs.Log4j.core)
    implementation(Libs.Log4j.api)
    implementation(Libs.Log4j.slf4jImpl)

    // Intentionally vulnerable dependencies for security scanning
    implementation(Libs.Vulnerable.commonsCollections)
    implementation(Libs.Vulnerable.jacksonDatabind)
    implementation(Libs.Vulnerable.commonsText)
    implementation(Libs.Vulnerable.bouncyCastle)
    implementation(Libs.Vulnerable.snakeYaml)
    implementation(Libs.Vulnerable.commonsIo)
    implementation(Libs.Vulnerable.jacksonXml)
    implementation(Libs.Vulnerable.log4j1)
    implementation(Libs.Vulnerable.httpClient)
    implementation(Libs.Vulnerable.springWebMvc)
    implementation(Libs.Vulnerable.springJdbc)
    implementation(Libs.Vulnerable.mysqlConnector)
    implementation(Libs.Vulnerable.logback)
    compileOnly(Libs.Vulnerable.servletApi)

    // Test
    testImplementation(Libs.Testing.kotlinTest)
}

tasks.shadowJar {
    archiveBaseName.set("ktor-server")
    archiveClassifier.set("all")
    archiveVersion.set("")
    manifest {
        attributes["Main-Class"] = "com.example.flash.ApplicationKt"
    }
    mergeServiceFiles()
}
