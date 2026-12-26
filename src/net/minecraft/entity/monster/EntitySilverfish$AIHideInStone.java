/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;

public class EntitySilverfish$AIHideInStone
extends EntityAIWander {
    private boolean field_179484_c;
    private final EntitySilverfish field_179485_a;
    private EnumFacing facing;

    @Override
    public void startExecuting() {
        EntitySilverfish$AIHideInStone a;
        if (!a.field_179484_c) {
            super.startExecuting();
            return;
        }
        World a2 = a.field_179485_a.worldObj;
        BlockPos a3 = new BlockPos(a.field_179485_a.bodyHelper, a.field_179485_a.entityLivingToAttack + 0.5, a.field_179485_a.limbSwingAmount).offset(a.facing);
        IBlockState a4 = a2.getBlockState(a3);
        if (BlockSilverfish.canContainSilverfish(a4)) {
            a2.setBlockState(a3, Blocks.sandstone_stairs.getDefaultState().withProperty(BlockSilverfish.VARIANT, (Comparable)((Object)BlockSilverfish$EnumType.forModelBlock(a4))), 3);
            EntitySilverfish$AIHideInStone entitySilverfish$AIHideInStone = a;
            entitySilverfish$AIHideInStone.field_179485_a.method2867();
            entitySilverfish$AIHideInStone.field_179485_a.preparePlayerToSpawn();
        }
    }

    @Override
    public boolean shouldExecute() {
        EntitySilverfish$AIHideInStone a;
        if (a.field_179484_c) {
            return false;
        }
        return super.shouldExecute();
    }

    @Override
    public boolean continueExecuting() {
        EntitySilverfish$AIHideInStone a;
        if (a.field_179485_a.getAttackTarget() != null) {
            return false;
        }
        if (!a.field_179485_a.getNavigator().canNavigate()) {
            return false;
        }
        Random a2 = a.field_179485_a.getRNG();
        if (a2.nextInt(10) == 0) {
            a.facing = EnumFacing.random(a2);
            EntitySilverfish$AIHideInStone entitySilverfish$AIHideInStone = a;
            BlockPos a3 = new BlockPos(entitySilverfish$AIHideInStone.field_179485_a.bodyHelper, a.field_179485_a.entityLivingToAttack + 0.5, a.field_179485_a.limbSwingAmount).offset(a.facing);
            if (BlockSilverfish.canContainSilverfish(entitySilverfish$AIHideInStone.field_179485_a.worldObj.getBlockState(a3))) {
                a.field_179484_c = true;
                return true;
            }
        }
        a.field_179484_c = false;
        return super.continueExecuting();
    }

    /*
     * WARNING - void declaration
     */
    public EntitySilverfish$AIHideInStone(EntitySilverfish entitySilverfish) {
        EntitySilverfish$AIHideInStone a;
        void a2;
        void v0 = a2;
        super((EntityCreature)v0, 1.0, 10);
        a.field_179485_a = v0;
        a.setMutexBits(1);
    }
}

