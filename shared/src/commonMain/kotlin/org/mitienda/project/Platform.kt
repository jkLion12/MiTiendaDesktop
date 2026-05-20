package org.mitienda.project

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform