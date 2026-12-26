/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.init;

import net.minecraft.dispenser.BehaviorProjectileDispense;
import net.minecraft.dispenser.IPosition;
import net.minecraft.entity.IProjectile;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Bootstrap$12;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class Bootstrap$12$1
extends BehaviorProjectileDispense {
    public final Bootstrap$12 field_150837_c;
    public final ItemStack field_150836_b;

    @Override
    public float func_82498_a() {
        Bootstrap$12$1 a;
        return super.func_82500_b() * 0.5f;
    }

    /*
     * WARNING - void declaration
     */
    public Bootstrap$12$1(Bootstrap$12 bootstrap$12, ItemStack itemStack) {
        Bootstrap$12$1 a;
        void a2;
        a.field_150837_c = a2;
        a.field_150836_b = itemStack;
    }

    @Override
    public float func_82500_b() {
        Bootstrap$12$1 a;
        return super.func_82498_a() * 1.25f;
    }

    @Override
    public IProjectile getProjectileEntity(World a, IPosition a2) {
        Bootstrap$12$1 a3;
        return new EntityPotion(a, a2.getY(), a2.getZ(), a2.getX(), a3.field_150836_b.copy());
    }
}

