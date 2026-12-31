package com.neongoldboard2.app

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.os.Build
import android.graphics.Color
import android.view.View
import android.view.WindowInsets
import android.view.WindowInsetsController
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private var gameWebView: WebView? = null
    private val background = Color.rgb(9, 14, 24)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        configureSystemBars()
        openGame()
    }

    private fun configureSystemBars() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            window.setDecorFitsSystemWindows(false)
            window.statusBarColor = Color.TRANSPARENT
            window.navigationBarColor = Color.TRANSPARENT
            window.decorView.windowInsetsController?.setSystemBarsAppearance(
                0,
                WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS or
                    WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
            )
        } else {
            window.statusBarColor = background
            window.navigationBarColor = background
            @Suppress("DEPRECATION")
            run { window.decorView.systemUiVisibility = 0 }
        }
    }

    @Suppress("SetJavaScriptEnabled")
    private fun openGame() {
        val web = WebView(this).apply {
            setBackgroundColor(this@MainActivity.background)
            setLayerType(View.LAYER_TYPE_HARDWARE, null)
            isVerticalScrollBarEnabled = false
            overScrollMode = View.OVER_SCROLL_NEVER

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                setOnApplyWindowInsetsListener { view, insets ->
                    val bars = insets.getInsets(WindowInsets.Type.systemBars())
                    view.setPadding(0, bars.top, 0, bars.bottom)
                    insets
                }
            }

            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.allowFileAccess = true
            settings.allowContentAccess = false
            settings.allowFileAccessFromFileURLs = false
            settings.allowUniversalAccessFromFileURLs = false
            settings.loadsImagesAutomatically = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.javaScriptCanOpenWindowsAutomatically = false
            settings.setSupportMultipleWindows(false)
            settings.offscreenPreRaster = true
            settings.cacheMode = android.webkit.WebSettings.LOAD_CACHE_ELSE_NETWORK

            webViewClient = WebViewClient()
            loadUrl("file:///android_asset/index.html")
        }
        gameWebView = web
        setContentView(web)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            web.requestApplyInsets()
        }
    }

    private fun showExitConfirmation() {
        AlertDialog.Builder(this)
            .setTitle("Exit Chawa Astha?")
            .setMessage("Do you want to close the game?")
            .setNegativeButton("CANCEL", null)
            .setPositiveButton("EXIT") { _, _ -> finish() }
            .show()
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
            "String(window.handleAndroidBack ? window.handleAndroidBack() : false)",
            android.webkit.ValueCallback<String> { value ->
                if (value != "\"true\"") showExitConfirmation()
            }
        )
    }
}
