/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.constructor;

import net.minecraft.util.EnumFacing;

public final class SafeConstructor$1 {
    public static final int[] $SwitchMap$org$yaml$snakeyaml$nodes$NodeId = new int[EnumFacing.values().length];

    public SafeConstructor$1() {
        SafeConstructor$1 a;
    }

    static {
        try {
            SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[EnumFacing.WEST.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[EnumFacing.NORTH.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[EnumFacing.UP.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[EnumFacing.EAST.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

