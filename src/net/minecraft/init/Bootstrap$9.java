/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.world.World;

public final class Bootstrap$9
extends BehaviorProjectileDispense {
    @Override
    public IProjectile getProjectileEntity(World a, IPosition a2) {
        return new EntityEgg(a, a2.getY(), a2.getZ(), a2.getX());
    }

    public Bootstrap$9() {
        Bootstrap$9 a;
    }
}

