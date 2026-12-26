/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.world.World;

public final class Bootstrap$10
extends BehaviorProjectileDispense {
    public Bootstrap$10() {
        Bootstrap$10 a;
    }

    @Override
    public IProjectile getProjectileEntity(World a, IPosition a2) {
        return new EntitySnowball(a, a2.getY(), a2.getZ(), a2.getX());
    }
}

