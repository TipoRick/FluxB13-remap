/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityEnderman$AIPlaceBlock
extends EntityAIBase {
    private EntityEnderman enderman;

    private boolean func_179474_a(World a, BlockPos a2, Block a3, Block a4, Block a5) {
        if (!a3.canPlaceBlockAt(a, a2)) {
            return false;
        }
        if (a4.getMaterial() != Material.clay) {
            return false;
        }
        if (a5.getMaterial() == Material.clay) {
            return false;
        }
        return a5.isOpaqueCube();
    }

    @Override
    public boolean shouldExecute() {
        EntityEnderman$AIPlaceBlock a;
        if (!a.enderman.worldObj.getGameRules().getBoolean("mobGriefing")) {
            return false;
        }
        if (a.enderman.getHeldBlockState().getBlock().getMaterial() == Material.clay) {
            return false;
        }
        if (a.enderman.getRNG().nextInt(2000) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityEnderman$AIPlaceBlock a;
        EntityEnderman$AIPlaceBlock entityEnderman$AIPlaceBlock = a;
        Random a2 = entityEnderman$AIPlaceBlock.enderman.getRNG();
        World a3 = entityEnderman$AIPlaceBlock.enderman.worldObj;
        int a4 = MathHelper.floor_double(entityEnderman$AIPlaceBlock.enderman.bodyHelper - 1.0 + a2.nextDouble() * 2.0);
        int a5 = MathHelper.floor_double(entityEnderman$AIPlaceBlock.enderman.entityLivingToAttack + a2.nextDouble() * 2.0);
        int a6 = MathHelper.floor_double(entityEnderman$AIPlaceBlock.enderman.limbSwingAmount - 1.0 + a2.nextDouble() * 2.0);
        BlockPos a7 = new BlockPos(a4, a5, a6);
        World world = a3;
        Block a8 = world.getBlockState(a7).getBlock();
        Block a9 = world.getBlockState(a7.up()).getBlock();
        if (entityEnderman$AIPlaceBlock.func_179474_a(world, a7, a.enderman.getHeldBlockState().getBlock(), a8, a9)) {
            a3.setBlockState(a7, a.enderman.getHeldBlockState(), 3);
            a.enderman.setHeldBlockState(Blocks.obsidian.getDefaultState());
        }
    }

    public EntityEnderman$AIPlaceBlock(EntityEnderman entityEnderman) {
        EntityEnderman$AIPlaceBlock a;
        a.enderman = entityEnderman;
    }
}

