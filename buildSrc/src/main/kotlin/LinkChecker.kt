import org.gradle.api.DefaultTask
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction
import java.io.BufferedReader
import java.io.FileNotFoundException
import java.io.InputStreamReader
import java.net.HttpURLConnection
import java.net.URI

fun main() {
    LinkCheckerTask().apply {
        localBuildDir = "/Users/wu/workspace/psycho.wiki/build/output/html"
        remoteWebsite = "http://psywiki.scienceontheweb.net"
        runCommand()
    }
}

open class LinkCheckerTask : DefaultTask() {

    @Input
    lateinit var localBuildDir: String

    @Input
    lateinit var remoteWebsite: String

    @TaskAction
    fun runCommand() {
        println("checking links for. local=[$localBuildDir]; remote=[$remoteWebsite]")

        val response = requestPage(Page("/index.html"))
        println("found: $response")
        if (response.statusCode == 200) {
            // scan html, recursive call; keep track of yet visited
        } else {
            // mark failure
        }
    }

    // scan through all links online whether they are ok (internal + external)
    // scan through all local build html files, see whether they have been linked at least once

    private fun requestPage(page: Page): Response {
        val url = "$remoteWebsite${page.remotePath}"
        println("Request: $url")
        return try {
            val connection = URI(url).toURL().openConnection() as HttpURLConnection
            val responseBody = BufferedReader(InputStreamReader(connection.inputStream)).use { reader ->
                reader.readText()
            }
            Response(connection.responseCode, responseBody)
        } catch (e: FileNotFoundException) {
            Response(404, "")
        }
    }
}

data class Response(
    val statusCode: Int,
    val body: String
)

data class Page(
//    val localRelativePath: String, // relative to localBuildDir (./build/output/html); e.g. "/clinical/disorders.html"
    val remotePath: String
)
