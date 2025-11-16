package com.utp.hackaton.core.informacion.informacion

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController

@Composable
fun MultasScreen(
    nav: NavHostController
) {
    val initialUrl = "https://multas.jne.gob.pe/login"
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
