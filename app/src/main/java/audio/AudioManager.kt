package audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.util.Log
import com.sigmotoa.diabeto.R

object AudioManager {
    private var backgroundMusic: MediaPlayer? = null
    private var soundEffect: MediaPlayer? = null
    private var isMuted = false

    fun initBackgroundMusic(context: Context) {
        if (backgroundMusic == null) {
            try {
                backgroundMusic = MediaPlayer.create(context, R.raw.diabetosong).apply {
                    isLooping = true
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .build()
                    )
                    if (!isMuted) {
                        start()
                    }
                }
                Log.d("AudioManager", "Música de fondo iniciada")
            } catch (e: Exception) {
                Log.e("AudioManager", "Error al iniciar música: ${e.message}")
            }
        }
    }

    private fun playSound(context: Context, soundResId: Int) {
        if (isMuted) return

        try {
            soundEffect?.release()
            soundEffect = MediaPlayer.create(context, soundResId).apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                        .build()
                )
                setOnCompletionListener {
                    it.release()
                }
                start()
            }
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al reproducir sonido: ${e.message}")
        }
    }

    fun playBadSound(context: Context) = playSound(context, R.raw.badsound)
    fun playBloodSound(context: Context) = playSound(context, R.raw.blood)
    fun playButtonSound(context: Context) = playSound(context, R.raw.buttons)
    fun playFoodSound(context: Context) = playSound(context, R.raw.food)
    fun playGolSound(context: Context) = playSound(context, R.raw.gol)
    fun playInflarSound(context: Context) = playSound(context, R.raw.inflar)
    fun playMagicSound(context: Context) = playSound(context, R.raw.magic)

    fun toggleMute() {
        isMuted = !isMuted
        if (isMuted) {
            backgroundMusic?.pause()
        } else {
            backgroundMusic?.start()
        }
    }

    fun isMuted(): Boolean = isMuted

    fun pauseBackgroundMusic() {
        backgroundMusic?.pause()
    }

    fun resumeBackgroundMusic() {
        if (!isMuted) {
            backgroundMusic?.start()
        }
    }

    fun release() {
        backgroundMusic?.release()
        backgroundMusic = null
        soundEffect?.release()
        soundEffect = null
    }
}