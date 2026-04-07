plugins {
    id(Plugins.kotlinJvm) version Libs.kotlinVersion apply false
}

allprojects {
    repositories {
        mavenCentral()
    }
}

subprojects {
    group = "in.porter.flash"
    version = "0.1.0"

    apply(plugin = Plugins.kotlinJvm)

    dependencies {
        "testImplementation"(Libs.Testing.kotlinTest)
    }

    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
        kotlinOptions.jvmTarget = "11"
    }

    tasks.withType<JavaCompile> {
        sourceCompatibility = "11"
        targetCompatibility = "11"
    }
}
