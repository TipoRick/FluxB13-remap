/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntityMinecartMobSpawner$1
extends MobSpawnerBaseLogic {
    public final EntityMinecartMobSpawner field_98296_a;

    @Override
    public World getSpawnerWorld() {
        EntityMinecartMobSpawner$1 a;
        return a.field_98296_a.worldObj;
    }

    @Override
    public void func_98267_a(int a) {
        EntityMinecartMobSpawner$1 a2;
        a2.field_98296_a.worldObj.setEntityState(a2.field_98296_a, (byte)a);
    }

    public EntityMinecartMobSpawner$1(EntityMinecartMobSpawner a) {
        EntityMinecartMobSpawner$1 a2;
        a2.field_98296_a = a;
    }

    @Override
    public BlockPos getSpawnerPosition() {
        EntityMinecartMobSpawner$1 a;
        return new BlockPos(a.field_98296_a);
    }
}

