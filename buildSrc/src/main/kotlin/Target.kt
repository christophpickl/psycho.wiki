sealed class Target(
    val id: String,
    val websiteBaseUrl: String
) {
    companion object {
        fun byId(arg: String): Target = when (arg) {
            LocalTarget.id -> LocalTarget
            RemoteTarget.id -> RemoteTarget
            else -> throw IllegalArgumentException("Unknown target: '$arg'!")
        }
    }
}

object LocalTarget : Target(
    id = "local",
//    websiteBaseUrl = "http://localhost/~cpickl/psywiki",
    websiteBaseUrl = "http://localhost",
) {
    val localWebRoot = "/Users/cpickl/Sites/psywiki"
//    val localWebRoot = "/Library/WebServer/Documents/"
}


object RemoteTarget : Target(
    id = "remote",
    websiteBaseUrl = "http://psywiki.scienceontheweb.net",
)

// ./gradlew -q linkChecker -Ptarget=local --stacktrace
