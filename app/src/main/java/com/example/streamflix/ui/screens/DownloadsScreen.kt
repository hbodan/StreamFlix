package com.example.streamflix.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.streamflix.ui.theme.BackgroundLight
import com.example.streamflix.ui.theme.PrimaryBlue

@Composable
fun DownloadsScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundLight),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Downloads Screen",
            color = PrimaryBlue,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold
        )
    }
}