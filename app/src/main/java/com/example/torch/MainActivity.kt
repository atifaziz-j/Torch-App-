package com.example.torch

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Highlight
import androidx.compose.material.icons.filled.HighlightOff
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.torch.ui.theme.TorchTheme

class MainActivity : ComponentActivity() {
    private val cameraPermissionRequest = 101


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Request camera permission
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
            != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.CAMERA), cameraPermissionRequest)
        }

        setContent {
            TorchTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TorchToggleUI()
                }
            }
        }
    }

    @Composable
    fun TorchToggleUI() {
        val context = LocalContext.current
        var isTorchOn by remember { mutableStateOf(false) }

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF0F2027), Color(0xFF2C5364))
                    )
                ),
            color = Color.Transparent
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                IconButton(
                    onClick = {
                        isTorchOn = !isTorchOn
                        TorchUtil.toggleFlash(context, isTorchOn)
                    },
                    modifier = Modifier
                        .size(100.dp)
                        .background(
                            color = if (isTorchOn) Color(0xFFFFD700) else Color(0xFF424242),
                            shape = CircleShape
                        )
                        .shadow(10.dp, CircleShape)
                ) {
                    Icon(
                        imageVector = if (isTorchOn) Icons.Default.Highlight else Icons.Default.HighlightOff,
                        contentDescription = "Toggle Flash",
                        tint = Color.White,
                        modifier = Modifier.size(50.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = if (isTorchOn) "Flashlight On" else "Tap to Turn On",
                    color = Color.White,
                    style = MaterialTheme.typography.titleLarge // M3 style
                )
            }
        }
    }


}
