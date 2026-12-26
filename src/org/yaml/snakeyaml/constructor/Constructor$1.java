/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import net.minecraft.client.renderer.GlStateManager$TexGen;

public final class Constructor$1 {
    public static final int[] $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = new int[GlStateManager$TexGen.values().length];

    public Constructor$1() {
        Constructor$1 a;
    }

    static {
        try {
            Constructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[GlStateManager$TexGen.Q.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Constructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[GlStateManager$TexGen.S.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Constructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[GlStateManager$TexGen.R.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            Constructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[GlStateManager$TexGen.T.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

