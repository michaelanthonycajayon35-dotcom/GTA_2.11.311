/**
 * Modified for Offline AI NPC & Mic Interaction by MichaelAnthonyCajayon
 */
package com.rockstargames.gtasa;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.michaelanthonycajayon.ainpc.AiNpcHudOverlay;
import com.rockstargames.oswrapper.GameActivityBase;

import java.io.File;

public class GameActivity extends GameActivityBase {

    private static final int REQ_RECORD_AUDIO = 2026;
    private AiNpcHudOverlay aiNpcHudOverlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ensureOfflineDataFolders();
        super.onCreate(savedInstanceState);

        requestOfflineMicPermission();

        aiNpcHudOverlay = new AiNpcHudOverlay(this);
        aiNpcHudOverlay.attachToActivity();
    }

    private void ensureOfflineDataFolders() {
        try {
            File extFiles = getExternalFilesDir(null);
            if (extFiles != null && !extFiles.exists()) {
                extFiles.mkdirs();
            }
            File mediaDir = new File("/storage/emulated/0/Android/media/" + getPackageName());
            if (!mediaDir.exists()) {
                mediaDir.mkdirs();
            }
        } catch (Exception ignored) {
        }
    }

    private void requestOfflineMicPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.RECORD_AUDIO},
                    REQ_RECORD_AUDIO
            );
        }
    }

    @Override
    protected void onDestroy() {
        if (aiNpcHudOverlay != null) {
            aiNpcHudOverlay.destroy();
            aiNpcHudOverlay = null;
        }
        super.onDestroy();
    }
}
