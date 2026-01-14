package com.example.weblaunch.presentation.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.weblaunch.R
import com.example.weblaunch.ui.theme.WebLaunchTheme
import com.example.weblaunch.utils.UrlValidator
import com.example.weblaunch.utils.ValidationResult
import com.google.accompanist.pager.HorizontalPager
import com.google.accompanist.pager.HorizontalPagerIndicator
import com.google.accompanist.pager.rememberPagerState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    initialUrl: String,
    onOpenClick: (String) -> Unit,
    onHistoryClick: () -> Unit
) {
    var urlText by remember { mutableStateOf(initialUrl) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("WebLaunch") },
                actions = {
                    IconButton(onClick = onHistoryClick) {
                        Icon(
                            painter = painterResource(R.drawable.ic_history),
                            contentDescription = "History Icon",
                            modifier = Modifier
                                .size(16.dp)
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top
        ) {

            UrlCarousel()

            OutlinedTextField(
                value = urlText,
                onValueChange = {
                    urlText = it
                    errorMessage = null
                },
                label = { Text("Enter URL") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp),
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                isError = errorMessage != null
            )
            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(start = 8.dp, top = 4.dp)
                )
            }

            Button(
                onClick = {
                    when (val result = UrlValidator.validate(urlText)) {
                        is ValidationResult.Success -> {
                            errorMessage = null
                            onOpenClick(result.url)
                        }
                        is ValidationResult.Error -> {
                            errorMessage = result.message
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp)
                    .padding(top = 32.dp)
            ) {
                Text("Open")
            }
        }
    }
}

@Composable
fun UrlCarousel(modifier: Modifier = Modifier) {
    val pagerState = rememberPagerState()

    val images = listOf(
        R.drawable.img1,
        R.drawable.img2,
        R.drawable.img3
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HorizontalPager(
            count = images.size,
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .clip(RoundedCornerShape(12.dp))
        ) { page ->
            Image(
                painter = painterResource(id = images[page]),
                contentDescription = null,
                modifier = Modifier
                    .padding(horizontal = 12.dp)
                    .fillMaxSize()
                    .clip(RoundedCornerShape(16.dp))
            )
        }

        HorizontalPagerIndicator(
            modifier = Modifier
                .padding(top = 8.dp),
            pagerState = pagerState,
            activeColor = MaterialTheme.colorScheme.primary
        )
    }
}

@Preview
@Composable
fun HomeScreenPreview(modifier: Modifier = Modifier) {
    WebLaunchTheme {
        HomeScreen(
            modifier = modifier,
            onOpenClick = {},
            onHistoryClick = {},
            initialUrl = ""
        )
    }
}