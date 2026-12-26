/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.SoundList$SoundEntry$Type;

public class SoundList$SoundEntry {
    private String name;
    private float volume;
    private SoundList$SoundEntry$Type type;
    private float pitch;
    private boolean streaming;
    private int weight;

    public void setSoundEntryName(String a) {
        a.name = a;
    }

    public int getSoundEntryWeight() {
        SoundList$SoundEntry a;
        return a.weight;
    }

    public String getSoundEntryName() {
        SoundList$SoundEntry a;
        return a.name;
    }

    public SoundList$SoundEntry() {
        SoundList$SoundEntry a;
        SoundList$SoundEntry soundList$SoundEntry = a;
        SoundList$SoundEntry soundList$SoundEntry2 = a;
        soundList$SoundEntry2.pitch = 1.0f;
        soundList$SoundEntry2.volume = 1.0f;
        soundList$SoundEntry.weight = 1;
        soundList$SoundEntry.type = SoundList$SoundEntry$Type.SOUND_EVENT;
        soundList$SoundEntry.streaming = false;
    }

    public void setSoundEntryVolume(float a) {
        a.pitch = a;
    }

    public void setSoundEntryWeight(int a) {
        a.weight = a;
    }

    public boolean isStreaming() {
        SoundList$SoundEntry a;
        return a.streaming;
    }

    public float getSoundEntryVolume() {
        SoundList$SoundEntry a;
        return a.pitch;
    }

    public void setSoundEntryType(SoundList$SoundEntry$Type a) {
        a.type = a;
    }

    public float getSoundEntryPitch() {
        SoundList$SoundEntry a;
        return a.volume;
    }

    public void setSoundEntryPitch(float a) {
        a.volume = a;
    }

    public SoundList$SoundEntry$Type getSoundEntryType() {
        SoundList$SoundEntry a;
        return a.type;
    }

    public void setStreaming(boolean a) {
        a.streaming = a;
    }
}

