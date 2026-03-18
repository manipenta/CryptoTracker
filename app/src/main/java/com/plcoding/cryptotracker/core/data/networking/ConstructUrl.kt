package com.plcoding.cryptotracker.core.data.networking

import android.util.Log
import com.plcoding.cryptotracker.BuildConfig

fun constructUrl(url: String): String {
    Log.e("haha", "CONSTRUCT CALLED WITH $url")
    return when {
        url.contains(BuildConfig.BASE_URL) -> url
        url.startsWith("/") -> BuildConfig.BASE_URL + url.drop(1)
        else -> BuildConfig.BASE_URL + url
    }
}