package com.sundaysudoku.ahoj

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale

/** Reads Slovak text aloud with the phone's text-to-speech engine. */
class Speaker(context: Context) : TextToSpeech.OnInitListener {
    private val tts = TextToSpeech(context.applicationContext, this)

    /** True once the engine is ready and has a Slovak voice. */
    var available by mutableStateOf(false)
        private set

    /** True once the engine answered, whether or not Slovak is there. */
    var checked by mutableStateOf(false)
        private set

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val result = tts.setLanguage(Locale("sk", "SK"))
            available = result >= TextToSpeech.LANG_AVAILABLE
            tts.setSpeechRate(0.85f)
        }
        checked = true
    }

    fun speak(text: String) {
        if (available) tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "ahoj")
    }

    fun shutdown() {
        tts.stop()
        tts.shutdown()
    }
}
