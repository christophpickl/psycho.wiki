import linkCheck.CompoundWebsiteChecker
import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction
import java.io.File
import java.net.URL

fun main() {
    LinkCheckerTask().apply {
        localBuildDirAbsPath = SampleConfig.localBuildDirAbsPath
        websiteBaseUrl = SampleConfig.websiteBaseUrl
        websiteHomePagePath = SampleConfig.websiteHomePagePath
        runCommand()
    }
}

object SampleConfig {
    val localBuildDirAbsPath = "/Users/wu/workspace/psycho.wiki/build/output/html"
    val localBuildDirAbsFile = File(localBuildDirAbsPath)
    val websiteBaseUrl = "http://psywiki.scienceontheweb.net"
    val websiteBase = URL(websiteBaseUrl)
    val websiteHomePagePath = "/index.html"
}


open class LinkCheckerTask : DefaultTask() {

    @Input
    lateinit var localBuildDirAbsPath: String

    @Input
    lateinit var websiteBaseUrl: String

    @Input
    lateinit var websiteHomePagePath: String

    @Input
    lateinit var linkCheckIgnore: Set<String>

    @TaskAction
    fun runCommand() {
        println("Checking links for: localBuildDir=[$localBuildDirAbsPath]; remoteWebsite=[$websiteBaseUrl]")
        val errors =
            CompoundWebsiteChecker(
                File(localBuildDirAbsPath),
                URL(websiteBaseUrl),
                websiteHomePagePath,
                linkCheckIgnore
            ).check()
        if (errors.isEmpty()) {
            println("\u001B[32mAll good\u001B[0m ✅")
        } else {
            println("\u001B[31mErrors occurred\u001B[0m ❌")
            println()
            errors.forEach {
                println("* ${it.message}")
            }
            println()
        }
    }
}
