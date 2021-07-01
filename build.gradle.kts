import org.asciidoctor.gradle.jvm.AsciidoctorTask

// https://asciidoctor.github.io/asciidoctor-gradle-plugin/development-3.x/user-guide/
// doc: https://asciidoctor.github.io/asciidoctor-gradle-plugin/development-3.x/
// src: https://github.com/asciidoctor/asciidoctor-gradle-plugin
// project: https://asciidoctor.org/docs/asciidoctor-gradle-plugin/

repositories {
    jcenter() // don't delete, otherwise fails
}

plugins {
    id("org.asciidoctor.jvm.convert") version "3.1.0"
}


tasks {
    "asciidoctor"(AsciidoctorTask::class) {
        doFirst {
            println("asciidoctor: source=${Locations.sourceDirectory} output=${Locations.htmlBuildOutput}")
        }
        sourceDir(Locations.sourceDirectory)
        setOutputDir(Locations.htmlBuildOutput)
    }
}

val copyImagesTask = tasks.register<Copy>("copyImages") {
    doFirst {
        println("copyImages: from=${Locations.sourceDirectory} to=${Locations.htmlBuildOutput}")
    }
    from(Locations.sourceDirectory)
    include("**/*.jpg")
    into(Locations.htmlBuildOutput)
}

tasks.build {
    dependsOn(copyImagesTask)
    dependsOn("asciidoctor")
}
