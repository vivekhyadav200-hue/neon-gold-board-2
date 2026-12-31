package com.neongoldboard2.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private var gameWebView: WebView? = null
    private val background = Color.rgb(13, 23, 40)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = background
        window.navigationBarColor = background
        window.decorView.systemUiVisibility = 0
        openGame()
    }

    private fun openGame() {
        val web = WebView(this).apply {
            setBackgroundColor(this@MainActivity.background)
            setLayerType(View.LAYER_TYPE_HARDWARE, null)
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            settings.loadsImagesAutomatically = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.offscreenPreRaster = true
            settings.cacheMode = android.webkit.WebSettings.LOAD_CACHE_ELSE_NETWORK
            webViewClient = WebViewClient()
            loadUrl("file:///android_asset/index.html")
        }
        gameWebView = web
        setContentView(web)
    }

    override fun onResume() {
        super.onResume()
        gameWebView?.onResume()
    }

    override fun onPause() {
        gameWebView?.onPause()
        super.onPause()
    }

    override fun onDestroy() {
        gameWebView?.apply {
            stopLoading()
            loadUrl("about:blank")
            removeAllViews()
            destroy()
        }
        gameWebView = null
        super.onDestroy()
    }

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        val web = gameWebView
        if (web == null) {
            super.onBackPressed()
            return
        }
        web.evaluateJavascript(
            "String(typeof gameStarted!=='undefined'&&gameStarted)",
            android.webkit.ValueCallback<String> { value ->
            if (value == "\"true\"") {
                web.evaluateJavascript("if(typeof pauseGame==='function')pauseGame()", null)
            } else {
                finish()
            }
        })
    }
}
