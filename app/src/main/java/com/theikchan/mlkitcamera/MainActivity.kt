package com.theikchan.mlkitcamera

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.theikchan.mlkitcamera.ui.theme.MLKitQRScannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MLKitQRScannerTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    QrScannerScreen(onQrCodeDetected = { result ->
                        Toast.makeText(this, "Scanned: $result", Toast.LENGTH_LONG).show()
                    })
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MLKitQRScannerTheme {
        QrScannerScreen(onQrCodeDetected = { result -> })
    }
}