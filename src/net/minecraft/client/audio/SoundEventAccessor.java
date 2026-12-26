/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISoundEventAccessor;
import net.minecraft.client.audio.SoundPoolEntry;

public class SoundEventAccessor
implements ISoundEventAccessor {
    private final int weight;
    private final SoundPoolEntry entry;

    /*
     * WARNING - void declaration
     */
    public SoundEventAccessor(SoundPoolEntry soundPoolEntry, int n) {
        void a;
        SoundEventAccessor a2;
        SoundEventAccessor soundEventAccessor = a2;
        soundEventAccessor.entry = a;
        soundEventAccessor.weight = n;
    }

    @Override
    public int getWeight() {
        SoundEventAccessor a;
        return a.weight;
    }

    @Override
    public SoundPoolEntry cloneEntry() {
        SoundEventAccessor a;
        return new SoundPoolEntry(a.entry);
    }
}

