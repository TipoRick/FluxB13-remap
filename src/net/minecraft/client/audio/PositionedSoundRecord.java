/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

import net.minecraft.client.audio.ISound$AttenuationType;
import net.minecraft.client.audio.PositionedSound;
import net.minecraft.util.ResourceLocation;

public class PositionedSoundRecord
extends PositionedSound {
    public static PositionedSoundRecord create(ResourceLocation a) {
        return new PositionedSoundRecord(a, 1.0f, 1.0f, false, 0, ISound$AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
    }

    public static PositionedSoundRecord create(ResourceLocation a, float a2) {
        return new PositionedSoundRecord(a, 0.25f, a2, false, 0, ISound$AttenuationType.NONE, 0.0f, 0.0f, 0.0f);
    }

    public PositionedSoundRecord(ResourceLocation a, float a2, float a3, float a4, float a5, float a6) {
        a7(a, a2, a3, false, 0, ISound$AttenuationType.LINEAR, a4, a5, a6);
        PositionedSoundRecord a7;
    }

    /*
     * WARNING - void declaration
     */
    private PositionedSoundRecord(ResourceLocation resourceLocation, float f, float f2, boolean bl, int n, ISound$AttenuationType iSound$AttenuationType, float f3, float f4, float f5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        PositionedSoundRecord a9;
        PositionedSoundRecord positionedSoundRecord = a9;
        PositionedSoundRecord positionedSoundRecord2 = a9;
        PositionedSoundRecord positionedSoundRecord3 = a9;
        PositionedSoundRecord positionedSoundRecord4 = a9;
        super((ResourceLocation)a8);
        positionedSoundRecord4.yPosF = a7;
        positionedSoundRecord4.zPosF = a6;
        positionedSoundRecord3.volume = a5;
        positionedSoundRecord3.pitch = a4;
        positionedSoundRecord2.xPosF = a3;
        positionedSoundRecord2.repeat = a2;
        positionedSoundRecord.repeatDelay = a;
        positionedSoundRecord.attenuationType = iSound$AttenuationType;
    }

    public static PositionedSoundRecord create(ResourceLocation a, float a2, float a3, float a4) {
        return new PositionedSoundRecord(a, 4.0f, 1.0f, false, 0, ISound$AttenuationType.LINEAR, a2, a3, a4);
    }
}

