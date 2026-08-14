package com.example.ui.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.mutableStateOf
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.math.sin

class SpiritualAudioEngine(private val context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = null
    var isTtsReady = mutableStateOf(false)
        private set
    var isSpeaking = mutableStateOf(false)
        private set

    private var toneGen: ToneGenerator? = null
    private var backgroundToneJob: Job? = null
    var isAmbientPlaying = mutableStateOf(false)
        private set

    init {
        try {
            tts = TextToSpeech(context.applicationContext, this)
            toneGen = ToneGenerator(AudioManager.STREAM_MUSIC, 80)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts?.setLanguage(Locale("hi", "IN"))
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale.getDefault())
            }
            tts?.setSpeechRate(0.88f)
            tts?.setPitch(0.95f)

            tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {
                    isSpeaking.value = true
                }

                override fun onDone(utteranceId: String?) {
                    isSpeaking.value = false
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                    isSpeaking.value = false
                }
            })
            isTtsReady.value = true
        }
    }

    fun speak(text: String) {
        if (tts != null) {
            stopSpeech()
            tts?.speak(text, TextToSpeech.QUEUE_FLUSH, null, "BHAKTI_TTS_${System.currentTimeMillis()}")
            isSpeaking.value = true
        }
    }

    fun stopSpeech() {
        tts?.stop()
        isSpeaking.value = false
    }

    fun playTempleBell() {
        try {
            toneGen?.startTone(ToneGenerator.TONE_PROP_BEEP, 400)
            vibrate(50)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playMalaClick() {
        try {
            toneGen?.startTone(ToneGenerator.TONE_PROP_ACK, 70)
            vibrate(30)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun playMala108Complete() {
        try {
            toneGen?.startTone(ToneGenerator.TONE_PROP_PROMPT, 600)
            vibrate(200)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun toggleAmbientChant(scope: CoroutineScope) {
        if (isAmbientPlaying.value) {
            stopAmbientChant()
        } else {
            startAmbientChant(scope)
        }
    }

    private fun startAmbientChant(scope: CoroutineScope) {
        isAmbientPlaying.value = true
        backgroundToneJob = scope.launch(Dispatchers.Default) {
            val sampleRate = 44100
            val bufferSize = AudioTrack.getMinBufferSize(
                sampleRate,
                AudioFormat.CHANNEL_OUT_MONO,
                AudioFormat.ENCODING_PCM_16BIT
            ).coerceAtLeast(sampleRate)

            val audioTrack = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(bufferSize)
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()

            try {
                audioTrack.play()
                val freq1 = 136.1 // Om frequency (Earth year tone - sacred pitch)
                val freq2 = 204.15 // Fifth harmonic
                val buffer = ShortArray(bufferSize)
                var phase1 = 0.0
                var phase2 = 0.0

                while (isActive && isAmbientPlaying.value) {
                    for (i in buffer.indices) {
                        val sample1 = sin(phase1) * 0.4
                        val sample2 = sin(phase2) * 0.2
                        val combined = ((sample1 + sample2) * Short.MAX_VALUE).toInt().coerceIn(
                            Short.MIN_VALUE.toInt(),
                            Short.MAX_VALUE.toInt()
                        ).toShort()
                        buffer[i] = combined
                        phase1 += 2.0 * Math.PI * freq1 / sampleRate
                        phase2 += 2.0 * Math.PI * freq2 / sampleRate
                        if (phase1 > 2.0 * Math.PI) phase1 -= 2.0 * Math.PI
                        if (phase2 > 2.0 * Math.PI) phase2 -= 2.0 * Math.PI
                    }
                    audioTrack.write(buffer, 0, buffer.size)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                try {
                    audioTrack.stop()
                    audioTrack.release()
                } catch (e: Exception) {
                    // Ignore
                }
            }
        }
    }

    fun stopAmbientChant() {
        isAmbientPlaying.value = false
        backgroundToneJob?.cancel()
        backgroundToneJob = null
    }

    private fun vibrate(durationMs: Long) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                val vibratorManager = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as? VibratorManager
                vibratorManager?.defaultVibrator?.vibrate(
                    VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE)
                )
            } else {
                @Suppress("DEPRECATION")
                val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    vibrator?.vibrate(VibrationEffect.createOneShot(durationMs, VibrationEffect.DEFAULT_AMPLITUDE))
                } else {
                    @Suppress("DEPRECATION")
                    vibrator?.vibrate(durationMs)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun release() {
        stopSpeech()
        stopAmbientChant()
        tts?.shutdown()
        tts = null
        toneGen?.release()
        toneGen = null
    }
}
