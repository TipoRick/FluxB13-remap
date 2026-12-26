/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityEnderman$AITakeBlock
extends EntityAIBase {
    private EntityEnderman enderman;

    @Override
    public boolean shouldExecute() {
        EntityEnderman$AITakeBlock a;
        if (!a.enderman.worldObj.getGameRules().getBoolean("mobGriefing")) {
            return false;
        }
        if (a.enderman.getHeldBlockState().getBlock().getMaterial() != Material.clay) {
            return false;
        }
        if (a.enderman.getRNG().nextInt(20) == 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntityEnderman$AITakeBlock a;
        EntityEnderman$AITakeBlock entityEnderman$AITakeBlock = a;
        Random a2 = entityEnderman$AITakeBlock.enderman.getRNG();
        World a3 = entityEnderman$AITakeBlock.enderman.worldObj;
        int a4 = MathHelper.floor_double(entityEnderman$AITakeBlock.enderman.bodyHelper - 2.0 + a2.nextDouble() * 4.0);
        int a5 = MathHelper.floor_double(entityEnderman$AITakeBlock.enderman.entityLivingToAttack + a2.nextDouble() * 3.0);
        int a6 = MathHelper.floor_double(entityEnderman$AITakeBlock.enderman.limbSwingAmount - 2.0 + a2.nextDouble() * 4.0);
        BlockPos a7 = new BlockPos(a4, a5, a6);
        IBlockState a8 = a3.getBlockState(a7);
        Block a9 = a8.getBlock();
        if (EntityEnderman.access$300().contains(a9)) {
            a.enderman.setHeldBlockState(a8);
            a3.setBlockState(a7, Blocks.obsidian.getDefaultState());
        }
    }

    public EntityEnderman$AITakeBlock(EntityEnderman entityEnderman) {
        EntityEnderman$AITakeBlock a;
        a.enderman = entityEnderman;
    }
}

