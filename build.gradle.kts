import org.asciidoctor.gradle.jvm.AsciidoctorTask

// https://asciidoctor.github.io/asciidoctor-gradle-plugin/development-3.x/user-guide/
repositories {
    jcenter() // don't delete, otherwise fails
}

plugins {
    id("org.asciidoctor.jvm.convert") version "3.1.0"
    id("org.asciidoctor.jvm.pdf") version "3.1.0"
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

//asciidoctorj {
//    getModules().getPdf().version("1.2.3")
//    getModules().getPdf().use()
//}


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
