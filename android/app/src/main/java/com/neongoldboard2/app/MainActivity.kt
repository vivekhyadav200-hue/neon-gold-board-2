package com.neongoldboard2.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private var gameWebView: WebView? = null
    private val gold = Color.rgb(232,199,122)
    private val bg = Color.rgb(7,17,27)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun base(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER
        setPadding(28, 36, 28, 36)
        setBackgroundColor(bg)
    }

    private fun showHome() {
        val root = base()
        val title = TextView(this).apply {
            text = "NEON GOLD\nBOARD 2"
            textSize = 30f
            setTextColor(gold)
            gravity = Gravity.CENTER
            setPadding(0,0,0,28)
        }
        root.addView(title, LinearLayout.LayoutParams(-1, -2))
        root.addView(menuButton("PLAY GAME") { showGame() })
        root.addView(menuButton("SETTINGS") { showInfo("Settings", "Game settings are available inside the game.") })
        root.addView(menuButton("ABOUT") { showInfo("About", "Neon Gold Board 2\nOffline local multiplayer for four players.") })
        setContentView(root)
    }

    private fun menuButton(label: String, action: () -> Unit): Button = Button(this).apply {
        text = label
        textSize = 16f
        setTextColor(Color.WHITE)
        setBackgroundColor(Color.rgb(24,48,76))
        setOnClickListener { action() }
        val lp = LinearLayout.LayoutParams(-1, -2)
        lp.setMargins(0, 10, 0, 10)
        layoutParams = lp
    }

    private fun showInfo(titleText: String, message: String) {
        val root = base()
        root.addView(TextView(this).apply { text = titleText; textSize = 24f; setTextColor(gold) })
        root.addView(TextView(this).apply { text = message; textSize = 16f; setTextColor(Color.WHITE); gravity = Gravity.CENTER; setPadding(0,20,0,20) })
        root.addView(menuButton("BACK") { showHome() })
        setContentView(root)
    }

    private fun showGame() {
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setBackgroundColor(bg) }
        val back = Button(this).apply { text = "HOME"; setOnClickListener { showHome() } }
        root.addView(back, LinearLayout.LayoutParams(-1, -2))
        val web = WebView(this).apply {
            setBackgroundColor(bg)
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
        root.addView(web, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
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
    override fun onBackPressed() { showHome() }
}
