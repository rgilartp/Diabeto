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
    private var isInitialized = false

    fun initBackgroundMusic(context: Context) {
        if (isInitialized && backgroundMusic != null) {
            Log.d("AudioManager", "Música ya inicializada")
            return
        }

        try {
            // Liberar cualquier instancia anterior
            backgroundMusic?.release()

            backgroundMusic = MediaPlayer.create(context, R.raw.diabetosong)?.apply {
                isLooping = true
                setVolume(0.5f, 0.5f) // Volumen al 50% para evitar distorsión
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )

                setOnErrorListener { mp, what, extra ->
                    Log.e("AudioManager", "Error en MediaPlayer: what=$what, extra=$extra")
                    true
                }

                setOnPreparedListener {
                    isInitialized = true
                    if (!isMuted) {
                        start()
                    }
                    Log.d("AudioManager", "Música de fondo lista y reproduciendo")
                }
            }

            if (backgroundMusic == null) {
                Log.e("AudioManager", "No se pudo crear MediaPlayer")
            }
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al iniciar música: ${e.message}")
            e.printStackTrace()
        }
    }

    private fun playSound(context: Context, soundResId: Int) {
        if (isMuted) return

        try {
            // Liberar el sonido anterior si existe
            soundEffect?.release()
            soundEffect = null

            soundEffect = MediaPlayer.create(context, soundResId)?.apply {
                setVolume(0.7f, 0.7f) // Volumen al 70%
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .setUsage(AudioAttributes.USAGE_ASSISTANCE_SONIFICATION)
                        .build()
                )

                setOnCompletionListener { mp ->
                    mp.release()
                }

                setOnErrorListener { mp, what, extra ->
                    Log.e("AudioManager", "Error en efecto de sonido: what=$what, extra=$extra")
                    mp.release()
                    true
                }

                start()
            }
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al reproducir sonido: ${e.message}")
            e.printStackTrace()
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
        try {
            if (isMuted) {
                backgroundMusic?.pause()
            } else {
                if (backgroundMusic?.isPlaying == false) {
                    backgroundMusic?.start()
                }
            }
            Log.d("AudioManager", "Mute toggled: $isMuted")
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al toggle mute: ${e.message}")
        }
    }

    fun isMuted(): Boolean = isMuted

    fun pauseBackgroundMusic() {
        try {
            if (backgroundMusic?.isPlaying == true) {
                backgroundMusic?.pause()
                Log.d("AudioManager", "Música pausada")
            }
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al pausar música: ${e.message}")
        }
    }

    fun resumeBackgroundMusic() {
        try {
            if (!isMuted && backgroundMusic?.isPlaying == false) {
                backgroundMusic?.start()
                Log.d("AudioManager", "Música reanudada")
            }
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al reanudar música: ${e.message}")
        }
    }

    fun release() {
        try {
            backgroundMusic?.stop()
            backgroundMusic?.release()
            backgroundMusic = null

            soundEffect?.release()
            soundEffect = null

            isInitialized = false
            Log.d("AudioManager", "Recursos liberados")
        } catch (e: Exception) {
            Log.e("AudioManager", "Error al liberar recursos: ${e.message}")
        }
    }
}