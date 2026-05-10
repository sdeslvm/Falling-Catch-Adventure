package com.example.catchfalling

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.ProgressBar
import androidx.activity.ComponentActivity
import androidx.lifecycle.lifecycleScope
import com.example.catchfalling.config.AppConfig
import com.example.catchfalling.config.DecisionResult
import com.example.catchfalling.config.SiteChecker
import com.example.catchfalling.webview.WebViewActivity
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private lateinit var appConfig: AppConfig
    private lateinit var siteChecker: SiteChecker

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appConfig = AppConfig(this)
        siteChecker = SiteChecker(this)

        showLoadingView()
        checkSiteAndDecide()
    }

    private fun showLoadingView() {
        val root = FrameLayout(this).apply {
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
        }

        val progressBar = ProgressBar(this).apply {
            layoutParams = FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                gravity = Gravity.CENTER
            }
            isIndeterminate = true
        }

        root.addView(progressBar)
        setContentView(root)
    }

    private fun checkSiteAndDecide() {
        lifecycleScope.launch {
            when (siteChecker.checkSiteAndDecide()) {
                DecisionResult.SHOW_GAME -> openGame()
                DecisionResult.SHOW_WEBVIEW -> openWebView()
            }
        }
    }

    private fun openWebView() {
        val intent = Intent(this, WebViewActivity::class.java).apply {
            putExtra(WebViewActivity.EXTRA_URL, appConfig.getTargetUrl())
        }
        startActivity(intent)
        finish()
    }

    private fun openGame() {
        startActivity(Intent(this, GameActivity::class.java))
        finish()
    }
}
