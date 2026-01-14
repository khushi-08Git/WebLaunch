package com.example.weblaunch.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.example.weblaunch.presentation.history.HistoryScreenRoute
import com.example.weblaunch.presentation.home.HomeScreenRoute
import com.example.weblaunch.presentation.home.HomeViewModel
import com.example.weblaunch.presentation.webview.WebViewScreenRoute

@Composable
fun AppNavGraph(
    topLevelBackStack: TopLevelBackStack<NavKey>,
    homeViewModel: HomeViewModel
) {
    NavDisplay(
        backStack = topLevelBackStack.backStack,
        onBack = { topLevelBackStack.removeLast() },
        entryProvider = entryProvider {

            entry<AppNavKey.Home> {
                HomeScreenRoute(
                    onOpenClick = { url ->
                        topLevelBackStack.add(
                            AppNavKey.WebView(url)
                        )
                    },
                    onHistoryClick = {
                        topLevelBackStack.add(
                            AppNavKey.History
                        )
                    }
                )
            }

            entry<AppNavKey.WebView> { key ->
                WebViewScreenRoute(
                    initialurl = key.url,
                    onBackClick = {
                        topLevelBackStack.removeLast()
                    },
                    onCloseClick = {
                        homeViewModel.clearLastUrl()
                        topLevelBackStack.removeLast()
                    }
                )
            }

            entry<AppNavKey.History> {
                HistoryScreenRoute(
                    onBackClick = {
                        topLevelBackStack.removeLast()
                    }
                )
            }
        }
    )
}