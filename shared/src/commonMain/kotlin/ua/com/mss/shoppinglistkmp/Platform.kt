package ua.com.mss.shoppinglistkmp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
