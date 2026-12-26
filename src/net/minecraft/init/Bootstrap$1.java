/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.world.World;

public final class Bootstrap$1
extends BehaviorProjectileDispense {
    @Override
    public IProjectile getProjectileEntity(World a, IPosition a2) {
        new EntityArrow(a, a2.getY(), a2.getZ(), a2.getX()).yTile = 1;
        return new EntityArrow(a, a2.getY(), a2.getZ(), a2.getX());
    }

    public Bootstrap$1() {
        Bootstrap$1 a;
    }
}

