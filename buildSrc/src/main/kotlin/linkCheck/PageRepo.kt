package linkCheck

import java.net.URL

class PageRepo {

    private val pages = mutableListOf<Page>()

    fun store(page: Page) {
        log { "Storing: $page" }
        require(!pages.contains(page))
        pages += page
    }

    fun allPages(): List<Page> = pages

    fun contains(url: URL): Boolean = pages.any { it.url == url }
}

data class Page(
    val url: URL
)
