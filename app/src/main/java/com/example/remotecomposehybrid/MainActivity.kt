package com.example.remotecomposehybrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.remotecomposehybrid.presentation.TransferFlowScreen
import com.example.remotecomposehybrid.ui.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppTheme {
                TransferFlowScreen()
            }
        }
    }
}