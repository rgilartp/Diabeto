package com.sigmotoa.diabeto.components

import androidx.compose.foundation.layout.size
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import audio.AudioManager
import com.sigmotoa.diabeto.R

@Composable
fun MuteButton(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var isMuted by remember { mutableStateOf(AudioManager.isMuted()) }

    FloatingActionButton(
        onClick = {
            AudioManager.toggleMute()
            isMuted = AudioManager.isMuted()
        },
        modifier = modifier.size(56.dp)
    ) {
        Icon(
            painter = painterResource(
                id = if (isMuted) R.drawable.ic_volume_off else R.drawable.ic_volume_up
            ),
            contentDescription = if (isMuted) "Activar sonido" else "Silenciar",
            modifier = Modifier.size(24.dp)
        )
    }
}