package com.utp.hackaton.core.map

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController

@Composable
fun ElegirLocalDeVotacionScreen(
    nav: NavHostController
) {
    val initialUrl = "https://eg2026.onpe.gob.pe/para-electores/elige-tu-local-de-votacion/"
    var currentUrl by remember { mutableStateOf(initialUrl) }

    AndroidView(
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        currentUrl = url ?: initialUrl
                    }
                }
                loadUrl(initialUrl)
            }
        },
        modifier = Modifier.fillMaxSize()
    )
}