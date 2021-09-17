enum class Target(
    val id: String,
    val websiteBaseUrl: String,
) {
    Local(
        id = "local",
        websiteBaseUrl = "http://localhost/~cpickl/psywiki",
    ),
    Remote(
        id = "remote",
        websiteBaseUrl = "http://psywiki.scienceontheweb.net",
    );

    companion object {
        fun byId(arg: String) = Target.values().firstOrNull { it.id == arg }
            ?: throw IllegalArgumentException("Unknown target: '$arg'!")
    }
}
// ./gradlew -q linkChecker -Ptarget=local --stacktrace