package com.virtualmaster.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                    VirtualMasterApp()
                }
            }
        }
    }
}

// Deneysel API'leri kullanmak için gerekli izin
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun VirtualMasterApp() {
    var isStarted by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    if (isLoading) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // İŞTE O ŞEKİL DEĞİŞTİREN ANİMASYON (Material 3 Expressive)
                LoadingIndicator() 
                
                Spacer(modifier = Modifier.height(16.dp))
                Text("Yükleniyor...")
            }
        }
    } else if (!isStarted) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Android Kafa Simgesi
            Icon(
                painter = painterResource(id = R.drawable.ic_android),
                contentDescription = "Android",
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.height(32.dp))
            // Başlat Düğmesi
            Button(onClick = {
                isStarted = true
                isLoading = true
            }) {
                Text("Başlat")
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Yükleme Tamamlandı!")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = {
                isStarted = false
                isLoading = false
            }) {
                Text("Geri Dön")
            }
        }
    }
}
