package org.example.kmpwithswift6

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform