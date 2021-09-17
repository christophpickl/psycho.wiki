package linkCheck

import SampleConfig
import java.io.File
import java.net.URL

// scan through all local build html files, see whether they have been linked at least once
class LocalPagesLinkedChecker(
    private val repo: PageRepo,
    private val localBuildDir: File,
    private val websiteBase: URL,
) {
    fun check(): List<CheckError> {
        val filesByRelativePath = collectAllHtmlFiles().associateBy { it.relativePath }
        val pagesByRelativeUrl: List<String> = allStoredRelativePages().distinct()
        val customErrors = mutableListOf<CheckError>()
        val notLinkedFiles: MutableMap<String, HtmlFile> = filesByRelativePath.toMutableMap()
        pagesByRelativeUrl.forEach { pageRelativeUrl ->
            if (!notLinkedFiles.containsKey(pageRelativeUrl)) {
                customErrors += CheckError("Linked file not found locally: $pageRelativeUrl")
            }
            notLinkedFiles.remove(pageRelativeUrl)
        }

        return (notLinkedFiles.map {
            CheckError("Not linked local file: ${it.key}")
        } + customErrors).distinct().sorted()
    }

    private fun allStoredRelativePages(): List<String> {
        val pages = repo.allPages()
        val baseLength = websiteBase.toString().length
        fun String.removeAnchor() = if (contains("#")) substringBefore("#") else this
        return pages.map { it.url.toString().substring(baseLength).removeAnchor() }
    }

    private fun collectAllHtmlFiles(): List<HtmlFile> {
        val files = mutableListOf<HtmlFile>()
        scanFolder(files, localBuildDir)
        return files
    }

    private fun scanFolder(files: MutableList<HtmlFile>, folder: File) {
        folder.listFiles().forEach {
            if (it.isDirectory) {
                scanFolder(files, it)
            } else if (it.isFile && it.extension == "html") {
                files += HtmlFile(it)
            }
        }
    }

    private val HtmlFile.relativePath: String get() = file.absolutePath.substring(localBuildDir.absolutePath.length)
}

data class HtmlFile(
    val file: File
)
