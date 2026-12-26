/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.util.ResourceLocation;

public class SoundPoolEntry {
    private final boolean streamingSound;
    private final ResourceLocation location;
    private double pitch;
    private double volume;

    public static String method255(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 5 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = 4 << 3 ^ 3;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    /*
     * WARNING - void declaration
     */
    public SoundPoolEntry(ResourceLocation resourceLocation, double d, double d2, boolean bl) {
        void a;
        void a2;
        void a3;
        SoundPoolEntry a4;
        SoundPoolEntry soundPoolEntry = a4;
        SoundPoolEntry soundPoolEntry2 = a4;
        soundPoolEntry2.location = a3;
        soundPoolEntry2.volume = a2;
        soundPoolEntry.pitch = a;
        soundPoolEntry.streamingSound = bl;
    }

    public void setPitch(double a) {
        a.volume = a;
    }

    public void setVolume(double a) {
        a.pitch = a;
    }

    public double getPitch() {
        SoundPoolEntry a;
        return a.volume;
    }

    public double getVolume() {
        SoundPoolEntry a;
        return a.pitch;
    }

    public boolean isStreamingSound() {
        SoundPoolEntry a;
        return a.streamingSound;
    }

    /*
     * WARNING - void declaration
     */
    public SoundPoolEntry(SoundPoolEntry soundPoolEntry) {
        void a;
        SoundPoolEntry a2;
        SoundPoolEntry soundPoolEntry2 = a2;
        void v1 = a;
        a2.location = a.location;
        a2.volume = v1.volume;
        soundPoolEntry2.pitch = v1.pitch;
        soundPoolEntry2.streamingSound = soundPoolEntry.streamingSound;
    }

    public ResourceLocation getSoundPoolEntryLocation() {
        SoundPoolEntry a;
        return a.location;
    }
}

