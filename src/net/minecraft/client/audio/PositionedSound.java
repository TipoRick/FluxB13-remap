/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.ISound$AttenuationType;
import net.minecraft.util.ResourceLocation;

public abstract class PositionedSound
implements ISound {
    public float volume;
    public final ResourceLocation positionedSoundLocation;
    public int repeatDelay;
    public float pitch;
    public float xPosF;
    public float yPosF;
    public boolean repeat;
    public ISound$AttenuationType attenuationType;
    public float zPosF;

    @Override
    public float getVolume() {
        PositionedSound a;
        return a.zPosF;
    }

    @Override
    public float getPitch() {
        PositionedSound a;
        return a.pitch;
    }

    @Override
    public float getXPosF() {
        PositionedSound a;
        return a.yPosF;
    }

    @Override
    public float getYPosF() {
        PositionedSound a;
        return a.volume;
    }

    @Override
    public int getRepeatDelay() {
        PositionedSound a;
        return a.repeatDelay;
    }

    @Override
    public float getZPosF() {
        PositionedSound a;
        return a.xPosF;
    }

    @Override
    public ISound$AttenuationType getAttenuationType() {
        PositionedSound a;
        return a.attenuationType;
    }

    public PositionedSound(ResourceLocation resourceLocation) {
        PositionedSound a;
        PositionedSound positionedSound = a;
        PositionedSound positionedSound2 = a;
        a.yPosF = 1.0f;
        positionedSound2.zPosF = 1.0f;
        positionedSound2.repeat = false;
        positionedSound.repeatDelay = 0;
        positionedSound.attenuationType = ISound$AttenuationType.LINEAR;
        positionedSound.positionedSoundLocation = resourceLocation;
    }

    @Override
    public ResourceLocation getSoundLocation() {
        PositionedSound a;
        return a.positionedSoundLocation;
    }

    @Override
    public boolean canRepeat() {
        PositionedSound a;
        return a.repeat;
    }
}

