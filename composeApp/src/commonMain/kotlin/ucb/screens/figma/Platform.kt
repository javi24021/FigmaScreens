package ucb.screens.figma

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform