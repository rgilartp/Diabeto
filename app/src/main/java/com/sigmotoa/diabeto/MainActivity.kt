package com.sigmotoa.diabeto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import audio.AudioManager
import com.sigmotoa.diabeto.navigation.NavigationGraph
import com.sigmotoa.diabeto.ui.theme.DiabeteTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val lifecycleOwner = LocalLifecycleOwner.current

            // Inicializar música solo una vez
            LaunchedEffect(Unit) {
                AudioManager.initBackgroundMusic(this@MainActivity)
            }

            DisposableEffect(lifecycleOwner) {
                val observer = LifecycleEventObserver { _, event ->
                    when (event) {
                        Lifecycle.Event.ON_PAUSE -> AudioManager.pauseBackgroundMusic()
                        Lifecycle.Event.ON_RESUME -> AudioManager.resumeBackgroundMusic()
                        Lifecycle.Event.ON_DESTROY -> AudioManager.release()
                        else -> {}
                    }
                }
                lifecycleOwner.lifecycle.addObserver(observer)

                onDispose {
                    lifecycleOwner.lifecycle.removeObserver(observer)
                }
            }

            DiabeteTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    NavigationGraph()
                }
            }
        }
    }

    override fun onDestroy() {
        AudioManager.release()
        super.onDestroy()
    }
}