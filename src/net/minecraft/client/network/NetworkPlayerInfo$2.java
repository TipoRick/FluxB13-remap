/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 */
package net.minecraft.client.network;

import com.mojang.authlib.minecraft.MinecraftProfileTexture;

public class NetworkPlayerInfo$2 {
    public static final int[] field_178875_a = new int[MinecraftProfileTexture.Type.values().length];

    static {
        try {
            NetworkPlayerInfo$2.field_178875_a[MinecraftProfileTexture.Type.SKIN.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            NetworkPlayerInfo$2.field_178875_a[MinecraftProfileTexture.Type.CAPE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
    }
}

