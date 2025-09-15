package com.sedakarana.datastoreapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform