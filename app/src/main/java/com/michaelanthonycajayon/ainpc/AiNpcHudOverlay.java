package com.michaelanthonycajayon.ainpc;

import android.app.Activity;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.Toast;

/**
 * HUD para sa offline AI NPC.
 * Unang version: button lang muna, hindi pa nakakabit sa engine, mic, at voice.
 */
public class AiNpcHudOverlay {

    private final Activity activity;
    private Button talkButton;

    public AiNpcHudOverlay(Activity activity) {
        this.activity = activity;
    }

    public void attachToActivity() {
        if (talkButton != null) return;

        talkButton = new Button(activity);
        talkButton.setText("AI NPC");
        talkButton.setAlpha(0.8f);
        talkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(activity, "AI NPC HUD: hindi pa nakakabit ang mic",
                        Toast.LENGTH_SHORT).show();
            }
        });

        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT,
                Gravity.END | Gravity.CENTER_VERTICAL);
        activity.addContentView(talkButton, params);
    }

    public void destroy() {
        if (talkButton == null) return;
        ViewGroup parent = (ViewGroup) talkButton.getParent();
        if (parent != null) {
            parent.removeView(talkButton);
        }
        talkButton = null;
    }
}
