/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.potion;

import net.minecraft.potion.Potion;
import net.minecraft.util.ResourceLocation;

public class PotionHealth
extends Potion {
    @Override
    public boolean isInstant() {
        return true;
    }

    public PotionHealth(int a, ResourceLocation a2, boolean a3, int a4) {
        super(a, a2, a3, a4);
        PotionHealth a5;
    }

    @Override
    public boolean isReady(int a, int a2) {
        if (a >= 1) {
            return true;
        }
        return false;
    }
}

