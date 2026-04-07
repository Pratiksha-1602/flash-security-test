rootProject.name = "flash"

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.7.0"
}

include(":ktor-server")
project(":ktor-server").projectDir = File("servers/ktor")

include(":job-server")
project(":job-server").projectDir = File("servers/job")
