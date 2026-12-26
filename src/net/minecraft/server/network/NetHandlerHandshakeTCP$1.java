/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.network;

import net.minecraft.block.BlockPressurePlate$Sensitivity;

public class NetHandlerHandshakeTCP$1 {
    public static final int[] field_151291_a = new int[BlockPressurePlate$Sensitivity.values().length];

    static {
        try {
            NetHandlerHandshakeTCP$1.field_151291_a[BlockPressurePlate$Sensitivity.EVERYTHING.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetHandlerHandshakeTCP$1.field_151291_a[BlockPressurePlate$Sensitivity.MOBS.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

