/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.world.WorldProviderHell;
import net.minecraft.world.border.WorldBorder;

public class WorldProviderHell$1
extends WorldBorder {
    public final WorldProviderHell field_177764_a;

    public WorldProviderHell$1(WorldProviderHell a) {
        WorldProviderHell$1 a2;
        a2.field_177764_a = a;
    }

    @Override
    public double getCenterX() {
        WorldProviderHell$1 a;
        return super.getResizeSpeed() / 8.0;
    }

    @Override
    public double getCenterZ() {
        WorldProviderHell$1 a;
        return super.getDamageBuffer() / 8.0;
    }
}

