package com.utp.hackaton.core.noticias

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
fun ComercioScreen(
    nav: NavHostController
) {
    val initialUrl = "https://elcomercio.pe/noticias/elecciones-2026/"
    var currentUrl by remember { mutableStateOf(initialUrl) }

    AndroidView(
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true

                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)

                        // Hacer scroll automático 100px
                        view?.post {
                            view.scrollTo(0, 200) // x = 0, y = 100px
                        }

                        currentUrl = url ?: initialUrl
                    }
                }

                loadUrl(initialUrl)
            }
        },
        modifier = Modifier.fillMaxSize()
    )
}
