/**
 * Project: Offline GTA SA AI NPC Companion & Mic Bridge
 * Author / Creator: MichaelAnthonyCajayon
 */
package com.michaelanthonycajayon.ainpc;

import android.content.Context;
import android.speech.tts.TextToSpeech;

import java.util.Locale;

public class OfflineNpcVoice {

    private final TextToSpeech tts;
    private boolean isReady = false;

    public OfflineNpcVoice(Context context) {
        this.tts = new TextToSpeech(context.getApplicationContext(), status -> {
            if (status == TextToSpeech.SUCCESS) {
                int filResult = tts.setLanguage(new Locale("fil", "PH"));
                if (filResult == TextToSpeech.LANG_MISSING_DATA || filResult == TextToSpeech.LANG_NOT_SUPPORTED) {
                    tts.setLanguage(Locale.US);
                }
                tts.setPitch(1.0f);
                tts.setSpeechRate(1.0f);
                isReady = true;
            }
        });
    }

    public void speak(String text) {
        if (!isReady || text == null || text.trim().isEmpty()) return;
        tts.speak(text.trim(), TextToSpeech.QUEUE_FLUSH, null, "NPC_UTTERANCE_ID");
    }

    public void shutdown() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
    }
}
