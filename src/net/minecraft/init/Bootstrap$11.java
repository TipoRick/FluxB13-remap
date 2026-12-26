/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.world.World;

public final class Bootstrap$11
extends BehaviorProjectileDispense {
    @Override
    public float func_82498_a() {
        Bootstrap$11 a;
        return super.func_82500_b() * 0.5f;
    }

    @Override
    public float func_82500_b() {
        Bootstrap$11 a;
        return super.func_82498_a() * 1.25f;
    }

    public Bootstrap$11() {
        Bootstrap$11 a;
    }

    @Override
    public IProjectile getProjectileEntity(World a, IPosition a2) {
        return new EntityExpBottle(a, a2.getY(), a2.getZ(), a2.getX());
    }
}

