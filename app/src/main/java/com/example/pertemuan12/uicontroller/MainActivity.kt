package com.example.pertemuan12.uicontroller

import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.pertemuan12.ui.theme.Pertemuan12Theme
import com.example.pertemuan12.uicontroller.route.DataSiswaApp

// Konstanta ini dipakai karena ACCESS_LOCAL_NETWORK baru ada mulai Android 17 (API 37).
private const val ACCESS_LOCAL_NETWORK = "android.permission.ACCESS_LOCAL_NETWORK"
private const val TARGET_ANDROID_17 = 37

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Pertemuan12Theme {
                val context = LocalContext.current
                var izinJaringanLokal by remember {
                    mutableStateOf(
                        Build.VERSION.SDK_INT < TARGET_ANDROID_17 ||
                            ContextCompat.checkSelfPermission(
                                context,
                                ACCESS_LOCAL_NETWORK
                            ) == PackageManager.PERMISSION_GRANTED
                    )
                }

                val launcherIzin = rememberLauncherForActivityResult(
                    ActivityResultContracts.RequestPermission()
                ) { granted -> izinJaringanLokal = granted }

                LaunchedEffect(Unit) {
                    if (!izinJaringanLokal) {
                        launcherIzin.launch(ACCESS_LOCAL_NETWORK)
                    }
                }

                if (izinJaringanLokal) {
                    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        DataSiswaApp(
                            modifier = Modifier.padding(paddingValues = innerPadding)
                        )
                    }
                } else {
                    IzinJaringanLokalDitolak(
                        onMintaIzin = { launcherIzin.launch(ACCESS_LOCAL_NETWORK) }
                    )
                }
            }
        }
    }
}

@Composable
private fun IzinJaringanLokalDitolak(onMintaIzin: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Aplikasi membutuhkan izin \"Perangkat di sekitar\" untuk " +
                "mengakses server XAMPP di jaringan lokal (10.0.2.2).",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center
        )
        Button(
            onClick = onMintaIzin,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text(text = "Beri Izin")
        }
    }
}
