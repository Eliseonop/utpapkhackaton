package com.utp.hackaton.core.informacion.avanzado

import android.net.http.SslError
import android.util.Log
import android.webkit.CookieManager
import android.webkit.SslErrorHandler
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.navigation.NavHostController

@Composable
fun AvanzadoScreen(
    nav: NavHostController
) {
    val initialUrl = "https://plataformaelectoral.jne.gob.pe/bandeja/filtros"
    var currentUrl by remember { mutableStateOf(initialUrl) }

    AndroidView(
        factory = { context ->
            WebView(context).apply {

                val s = settings

                // ====== CONFIGURACIÓN FULL CHROME ======
                s.javaScriptEnabled = true
                s.domStorageEnabled = true
                s.databaseEnabled = true
//                s.setAppCacheEnabled(true)
                s.allowContentAccess = true
                s.allowFileAccess = true
                s.allowUniversalAccessFromFileURLs = true
                s.allowFileAccessFromFileURLs = true
                s.loadsImagesAutomatically = true
                s.javaScriptCanOpenWindowsAutomatically = true
                s.useWideViewPort = true
                s.loadWithOverviewMode = true
                s.setSupportZoom(true)
                s.builtInZoomControls = true
                s.displayZoomControls = false
                s.cacheMode = WebSettings.LOAD_DEFAULT
                s.mixedContentMode = WebSettings.MIXED_CONTENT_ALWAYS_ALLOW
                s.mediaPlaybackRequiresUserGesture = false

                // User Agent de una Chrome de escritorio real
                s.userAgentString =
                    "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.6167.85 Safari/537.36"

                // COOKIES
                val cookie = CookieManager.getInstance()
                cookie.setAcceptCookie(true)
                cookie.setAcceptThirdPartyCookies(this, true)

                // Para ventanas nuevas, popups, scripts externos
                webChromeClient = object : WebChromeClient() {}

                webViewClient = object : WebViewClient() {

                    override fun onReceivedSslError(
                        view: WebView?, handler: SslErrorHandler?, error: SslError?
                    ) {
                        // ACEPTAR EL CERTIFICADO A PESAR DEL ERROR
                        handler?.proceed()
                    }

                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)

                        view?.evaluateJavascript(
                            """
            (function() {
                var sp1 = document.querySelector('.spinner-border');
                var sp2 = document.querySelector('.loading');
                var sp3 = document.querySelector('#loading');
                if (sp1) sp1.style.display = "none";
                if (sp2) sp2.style.display = "none";
                if (sp3) sp3.style.display = "none";
            })();
            """
                        ) {}

                        currentUrl = url ?: initialUrl
                    }
                }


                loadUrl(initialUrl)
            }
        }, modifier = Modifier.fillMaxSize()
    )
}
