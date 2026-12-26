/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.tileentity;

import net.minecraft.init.Blocks;
import net.minecraft.tileentity.MobSpawnerBaseLogic;
import net.minecraft.tileentity.MobSpawnerBaseLogic$WeightedRandomMinecart;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class TileEntityMobSpawner$1
extends MobSpawnerBaseLogic {
    public final TileEntityMobSpawner field_150825_a;

    @Override
    public BlockPos getSpawnerPosition() {
        TileEntityMobSpawner$1 a;
        return a.field_150825_a.pos;
    }

    @Override
    public World getSpawnerWorld() {
        TileEntityMobSpawner$1 a;
        return a.field_150825_a.spawnerLogic;
    }

    @Override
    public void func_98267_a(int a) {
        TileEntityMobSpawner$1 a2;
        ((World)((Object)a2.field_150825_a.spawnerLogic)).addBlockEvent(a2.field_150825_a.pos, Blocks.log, a, 0);
    }

    @Override
    public void setRandomEntity(MobSpawnerBaseLogic$WeightedRandomMinecart a) {
        TileEntityMobSpawner$1 a2;
        TileEntityMobSpawner$1 tileEntityMobSpawner$1 = a2;
        super.setRandomEntity(a);
        if (tileEntityMobSpawner$1.getSpawnerWorld() != null) {
            a2.getSpawnerWorld().notifyLightSet(a2.field_150825_a.pos);
        }
    }

    public TileEntityMobSpawner$1(TileEntityMobSpawner a) {
        TileEntityMobSpawner$1 a2;
        a2.field_150825_a = a;
    }
}

