/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ITickableSound;
import net.minecraft.client.audio.PositionedSound;
import net.minecraft.util.ResourceLocation;

public abstract class MovingSound
extends PositionedSound
implements ITickableSound {
    public boolean donePlaying = false;

    @Override
    public boolean isDonePlaying() {
        MovingSound a;
        return a.donePlaying;
    }

    /*
     * WARNING - void declaration
     */
    public MovingSound(ResourceLocation resourceLocation) {
        super((ResourceLocation)a);
        void a;
        MovingSound a2;
    }
}

