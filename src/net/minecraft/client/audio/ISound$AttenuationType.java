/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.audio;

public final class ISound$AttenuationType
extends Enum {
    private static final ISound$AttenuationType[] $VALUES;
    public static final /* enum */ ISound$AttenuationType NONE;
    private final int type;
    public static final /* enum */ ISound$AttenuationType LINEAR;

    public static ISound$AttenuationType[] values() {
        return (ISound$AttenuationType[])$VALUES.clone();
    }

    public static ISound$AttenuationType valueOf(String a) {
        return Enum.valueOf(ISound$AttenuationType.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ISound$AttenuationType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        ISound$AttenuationType a;
        a.type = var3_2;
    }

    static {
        NONE = new ISound$AttenuationType("NONE", 0, 0);
        LINEAR = new ISound$AttenuationType("LINEAR", 1, 2);
        ISound$AttenuationType[] iSound$AttenuationTypeArray = new ISound$AttenuationType[2];
        iSound$AttenuationTypeArray[0] = NONE;
        iSound$AttenuationTypeArray[1] = LINEAR;
        $VALUES = iSound$AttenuationTypeArray;
    }

    public int getTypeInt() {
        ISound$AttenuationType a;
        return a.type;
    }
}

