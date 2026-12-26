/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISound$AttenuationType;
import net.minecraft.util.ResourceLocation;

public interface ISound {
    public ResourceLocation getSoundLocation();

    public float getVolume();

    public float getPitch();

    public int getRepeatDelay();

    public float getXPosF();

    public ISound$AttenuationType getAttenuationType();

    public float getYPosF();

    public boolean canRepeat();

    public float getZPosF();
}

