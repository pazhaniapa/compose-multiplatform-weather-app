package com.palmah.cmp.weatherapp

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform