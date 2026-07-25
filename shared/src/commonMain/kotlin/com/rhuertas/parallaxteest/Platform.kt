package com.rhuertas.parallaxteest

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform