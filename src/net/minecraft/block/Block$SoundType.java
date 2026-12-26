/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

public class Block$SoundType {
    public final float volume;
    public final float frequency;
    public final String soundName;

    public float getVolume() {
        Block$SoundType a;
        return a.frequency;
    }

    public float getFrequency() {
        Block$SoundType a;
        return a.volume;
    }

    public String getBreakSound() {
        Block$SoundType a;
        return new StringBuilder().insert(0, "dig.").append(a.soundName).toString();
    }

    public String getStepSound() {
        Block$SoundType a;
        return a.getBreakSound();
    }

    /*
     * WARNING - void declaration
     */
    public Block$SoundType(String string, float f, float f2) {
        void a;
        void a2;
        Block$SoundType a3;
        Block$SoundType block$SoundType = a3;
        a3.soundName = a2;
        block$SoundType.frequency = a;
        block$SoundType.volume = f2;
    }

    public String getPlaceSound() {
        Block$SoundType a;
        return new StringBuilder().insert(0, "step.").append(a.soundName).toString();
    }
}

