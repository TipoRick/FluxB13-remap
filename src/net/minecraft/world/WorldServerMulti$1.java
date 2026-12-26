/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.world.WorldServerMulti;
import net.minecraft.world.border.IBorderListener;
import net.minecraft.world.border.WorldBorder;

public class WorldServerMulti$1
implements IBorderListener {
    public final WorldServerMulti field_177698_a;

    @Override
    public void onCenterChanged(WorldBorder a, double a2, double a3) {
        WorldServerMulti$1 a4;
        a4.field_177698_a.getWorldBorder().setCenter(a2, a3);
    }

    @Override
    public void onWarningTimeChanged(WorldBorder a, int a2) {
        WorldServerMulti$1 a3;
        a3.field_177698_a.getWorldBorder().setWarningTime(a2);
    }

    public WorldServerMulti$1(WorldServerMulti a) {
        WorldServerMulti$1 a2;
        a2.field_177698_a = a;
    }

    @Override
    public void onSizeChanged(WorldBorder a, double a2) {
        WorldServerMulti$1 a3;
        a3.field_177698_a.getWorldBorder().setDamageAmount(a2);
    }

    @Override
    public void onDamageAmountChanged(WorldBorder a, double a2) {
        WorldServerMulti$1 a3;
        a3.field_177698_a.getWorldBorder().setDamageBuffer(a2);
    }

    @Override
    public void onWarningDistanceChanged(WorldBorder a, int a2) {
        WorldServerMulti$1 a3;
        a3.field_177698_a.getWorldBorder().setWarningDistance(a2);
    }

    @Override
    public void onDamageBufferChanged(WorldBorder a, double a2) {
        WorldServerMulti$1 a3;
        a3.field_177698_a.getWorldBorder().setTransition(a2);
    }

    @Override
    public void onTransitionStarted(WorldBorder a, double a2, double a3, long a4) {
        WorldServerMulti$1 a5;
        a5.field_177698_a.getWorldBorder().setTransition(a2, a3, a4);
    }
}

