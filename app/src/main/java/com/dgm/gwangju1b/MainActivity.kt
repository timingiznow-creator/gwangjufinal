package com.dgm.gwangju1b

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.webkit.WebView

class MainActivity : Activity() {
    private lateinit var web: WebView
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        window.statusBarColor = Color.parseColor("#0f5c6e")
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = false
        web.settings.textZoom = 100
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }
    @Deprecated("x")
    override fun onBackPressed() { finish() }
}
