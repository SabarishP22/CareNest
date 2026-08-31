package com.dev.carenest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform