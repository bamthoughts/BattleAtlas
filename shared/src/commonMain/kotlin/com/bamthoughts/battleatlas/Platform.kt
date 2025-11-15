package com.bamthoughts.battleatlas

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform