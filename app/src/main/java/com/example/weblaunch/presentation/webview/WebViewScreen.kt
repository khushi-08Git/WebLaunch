package com.example.weblaunch.presentation.webview

import android.annotation.SuppressLint
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.example.weblaunch.ui.theme.WebLaunchTheme

@SuppressLint("SetJavaScriptEnabled")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WebViewScreen(
    modifier: Modifier = Modifier,
    intialUrl: String,
    onUrlChanged: (String) -> Unit,
    onBackClick: () -> Unit,
    onCloseClick: () -> Unit
) {
    var currentUrl by remember { mutableStateOf(intialUrl) }
    val context = LocalContext.current

    val webView = remember {
        WebView(context).apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            webChromeClient = WebChromeClient()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = modifier.padding(horizontal = 8.dp),
                title = {
                    OutlinedTextField(
                        value = currentUrl,
                        onValueChange = {},
                        readOnly = true,
                        singleLine = true,
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .height(60.dp)
                            .fillMaxWidth()
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = onCloseClick) {
                        Icon(
                            Icons.Default.Close,
                            contentDescription = "Close"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        AndroidView(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            factory = {

                webView.webViewClient = object : WebViewClient() {

                    override fun shouldOverrideUrlLoading(
                        view: WebView?,
                        request: WebResourceRequest?
                    ): Boolean {
                        request?.url?.toString()?.let {
                            currentUrl = it
                            onUrlChanged(it) // 👈 STORE IN HISTORY
                        }
                        return false
                    }

                    override fun onPageFinished(view: WebView?, url: String?) {
                        url?.let {
                            currentUrl = it
                            onUrlChanged(it) // 👈 FALLBACK
                        }
                    }
                }

                webView.loadUrl(intialUrl)
                webView
            }
        )
    }
}

@Preview
@Composable
fun WebViewScreenPreview(modifier: Modifier = Modifier) {
    WebLaunchTheme {
        WebViewScreen(
            modifier = modifier,
            intialUrl = "",
            onBackClick = {},
            onCloseClick = {},
            onUrlChanged = {}
        )
    }
}