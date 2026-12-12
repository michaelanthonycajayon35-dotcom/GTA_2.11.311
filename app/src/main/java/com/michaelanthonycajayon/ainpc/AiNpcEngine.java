/**
 * Project: Offline GTA SA AI NPC Companion & Mic Bridge
 * Author / Creator: MichaelAnthonyCajayon
 * Mode: 100% Offline Local Engine
 */
package com.michaelanthonycajayon.ainpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AiNpcEngine {

    public static class NpcReply {
        public final String npcName;
        public final String dialogue;
        public final String action;
        public final String mood;

        public NpcReply(String npcName, String dialogue, String action, String mood) {
            this.npcName = npcName;
            this.dialogue = dialogue;
            this.action = action;
            this.mood = mood;
        }
    }

    private final List<String> conversationHistory = new ArrayList<>();
    private String currentNpcName = "Kanto OG";
    private String currentMood = "NEUTRAL";

    public void setNpcName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.currentNpcName = name.trim();
        }
    }

    public NpcReply processPlayerSpeech(String spokenText) {
        if (spokenText == null || spokenText.trim().isEmpty()) {
            return new NpcReply(
                currentNpcName,
                "Hindi ko masyadong narinig, pre. Pindutin ulit ang mic.",
                "IDLE",
                currentMood
            );
        }

        String cleanInput = spokenText.trim();
        String lower = cleanInput.toLowerCase(Locale.ROOT);
        conversationHistory.add("Player: " + cleanInput);
        if (conversationHistory.size() > 10) {
            conversationHistory.remove(0);
        }

        NpcReply reply;

        if (lower.contains("sunod") || lower.contains("follow") || lower.contains("tara") || lower.contains("sama")) {
            currentMood = "LOYAL";
            reply = new NpcReply(
                currentNpcName,
                "Sige pre, sa likod mo lang ako. Sabihin mo lang kung hihinto tayo.",
                "FOLLOW_PLAYER",
                currentMood
            );
        } else if (lower.contains("hinto") || lower.contains("stop") || lower.contains("dito ka lang") || lower.contains("stay")) {
            currentMood = "ALERT";
            reply = new NpcReply(
                currentNpcName,
                "Copy, dito lang muna ako magbabantay sa puwesto.",
                "HOLD_POSITION",
                currentMood
            );
        } else if (lower.contains("taas kamay") || lower.contains("hands up") || lower.contains("hold up")) {
            currentMood = "SCARED";
            reply = new NpcReply(
                currentNpcName,
                "Whoa, kalma pre! Naka-taas na kamay ko, wala akong dala!",
                "HANDS_UP",
                currentMood
            );
        } else if (lower.contains("pera") || lower.contains("money") || lower.contains("bigay") || lower.contains("bayad")) {
            currentMood = "NERVOUS";
            reply = new NpcReply(
                currentNpcName,
                "Eto na ang hawak ko, kunin mo na para walang gulo.",
                "HAND_OVER_MONEY",
                currentMood
            );
        } else if (lower.contains("takbo") || lower.contains("alis") || lower.contains("layas") || lower.contains("run")) {
            currentMood = "PANIC";
            reply = new NpcReply(
                currentNpcName,
                "Sige pre, sibat na ako dito!",
                "RUN_AWAY",
                currentMood
            );
        } else if (lower.contains("sakay") || lower.contains("kotse") || lower.contains("sasakyan") || lower.contains("vehicle")) {
            currentMood = "READY";
            reply = new NpcReply(
                currentNpcName,
                "Tara, pasok na ako sa sasakyan. Ikaw na mag-drive!",
                "ENTER_VEHICLE",
                currentMood
            );
        } else if (lower.contains("hi") || lower.contains("hello") || lower.contains("kumusta") || lower.contains("yo")) {
            currentMood = "FRIENDLY";
            reply = new NpcReply(
                currentNpcName,
                "Yo pre! Tahimik ngayon sa Los Santos. Ano'ng lakad natin?",
                "WAVE",
                currentMood
            );
        } else {
            reply = new NpcReply(
                currentNpcName,
                "Narinig kita: \"" + cleanInput + "\". Sabihin mo kung susunod ako, sasakay, o magbabantay.",
                "TALK",
                currentMood
            );
        }

        conversationHistory.add(currentNpcName + ": " + reply.dialogue);
        return reply;
    }
}
