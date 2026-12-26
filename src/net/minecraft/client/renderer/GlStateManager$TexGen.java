/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

public final class GlStateManager$TexGen
extends Enum {
    private static final GlStateManager$TexGen[] $VALUES;
    private static final GlStateManager$TexGen[] array;
    public static final /* enum */ GlStateManager$TexGen S;
    public static final /* enum */ GlStateManager$TexGen T;
    public static final /* enum */ GlStateManager$TexGen R;
    public static final /* enum */ GlStateManager$TexGen Q;

    private GlStateManager$TexGen() {
        GlStateManager$TexGen a;
    }

    public static GlStateManager$TexGen[] values() {
        return (GlStateManager$TexGen[])$VALUES.clone();
    }

    static {
        Q = new GlStateManager$TexGen("S", 0, "S", 0);
        S = new GlStateManager$TexGen("T", 1, "T", 1);
        R = new GlStateManager$TexGen("R", 2, "R", 2);
        T = new GlStateManager$TexGen("Q", 3, "Q", 3);
        GlStateManager$TexGen[] glStateManager$TexGenArray = new GlStateManager$TexGen[4];
        glStateManager$TexGenArray[0] = Q;
        glStateManager$TexGenArray[1] = S;
        glStateManager$TexGenArray[2] = R;
        glStateManager$TexGenArray[3] = T;
        $VALUES = glStateManager$TexGenArray;
        GlStateManager$TexGen[] glStateManager$TexGenArray2 = new GlStateManager$TexGen[4];
        glStateManager$TexGenArray2[0] = Q;
        glStateManager$TexGenArray2[1] = S;
        glStateManager$TexGenArray2[2] = R;
        glStateManager$TexGenArray2[3] = T;
        array = glStateManager$TexGenArray2;
    }

    public static GlStateManager$TexGen valueOf(String a) {
        return Enum.valueOf(GlStateManager$TexGen.class, a);
    }
}

