/**
 * Project: Offline GTA SA AI NPC Companion & Mic Bridge
 * Author / Creator: MichaelAnthonyCajayon
 */
package com.michaelanthonycajayon.ainpc;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;

import java.util.ArrayList;

public class OfflineMicManager {

    public interface MicCallback {
        void onListeningStarted();
        void onSpeechResult(String text);
        void onSpeechError(String reason);
    }

    private final SpeechRecognizer speechRecognizer;
    private final Intent recognizerIntent;
    private final MicCallback callback;

    public OfflineMicManager(Context context, MicCallback callback) {
        this.callback = callback;
        this.speechRecognizer = SpeechRecognizer.createSpeechRecognizer(context);
        this.recognizerIntent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
        this.recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
        this.recognizerIntent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "fil-PH");
        this.recognizerIntent.putExtra(RecognizerIntent.EXTRA_PREFER_OFFLINE, true);
        this.recognizerIntent.putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false);

        this.speechRecognizer.setRecognitionListener(new RecognitionListener() {
            @Override
            public void onReadyForSpeech(Bundle params) {
                if (callback != null) callback.onListeningStarted();
            }

            @Override public void onBeginningOfSpeech() {}
            @Override public void onRmsChanged(float rmsdB) {}
            @Override public void onBufferReceived(byte[] buffer) {}
            @Override public void onEndOfSpeech() {}

            @Override
            public void onError(int error) {
                if (callback != null) {
                    callback.onSpeechError("Mic error (" + error + "): I-check ang Mic permission o offline voice pack sa Settings.");
                }
            }

            @Override
            public void onResults(Bundle results) {
                ArrayList<String> matches = results.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION);
                if (matches != null && !matches.isEmpty() && callback != null) {
                    callback.onSpeechResult(matches.get(0));
                }
            }

            @Override public void onPartialResults(Bundle partialResults) {}
            @Override public void onEvent(int eventType, Bundle params) {}
        });
    }

    public void startListening() {
        speechRecognizer.startListening(recognizerIntent);
    }

    public void destroy() {
        speechRecognizer.destroy();
    }
}
