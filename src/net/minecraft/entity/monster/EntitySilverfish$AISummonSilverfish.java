/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Random;
import net.minecraft.block.BlockSilverfish;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;

public class EntitySilverfish$AISummonSilverfish
extends EntityAIBase {
    private EntitySilverfish silverfish;
    private int field_179463_b;

    public void func_179462_f() {
        EntitySilverfish$AISummonSilverfish a;
        EntitySilverfish$AISummonSilverfish entitySilverfish$AISummonSilverfish = a;
        --entitySilverfish$AISummonSilverfish.field_179463_b;
        if (entitySilverfish$AISummonSilverfish.field_179463_b <= 0) {
            int a2;
            EntitySilverfish$AISummonSilverfish entitySilverfish$AISummonSilverfish2 = a;
            World a3 = entitySilverfish$AISummonSilverfish2.silverfish.worldObj;
            Random a4 = entitySilverfish$AISummonSilverfish2.silverfish.getRNG();
            BlockPos a5 = new BlockPos(a.silverfish);
            int n = a2 = 0;
            while (true) {
                int a6;
                if (n > 5) break;
                if (a2 < -5) break;
                int n2 = a6 = 0;
                while (true) {
                    int a7;
                    if (n2 > 10) break;
                    if (a6 < -10) break;
                    int n3 = a7 = 0;
                    while (true) {
                        if (n3 > 10) break;
                        if (a7 < -10) break;
                        BlockPos a8 = a5.add(a6, a2, a7);
                        IBlockState a9 = a3.getBlockState(a8);
                        if (a9.getBlock() == Blocks.sandstone_stairs) {
                            Random random;
                            if (a3.getGameRules().getBoolean("mobGriefing")) {
                                random = a4;
                                a3.destroyBlock(a8, true);
                            } else {
                                a3.setBlockState(a8, ((BlockSilverfish$EnumType)((Object)a9.getValue(BlockSilverfish.VARIANT))).getModelBlock(), 3);
                                random = a4;
                            }
                            if (random.nextBoolean()) {
                                return;
                            }
                        }
                        n3 = a7 = a7 <= 0 ? 1 - a7 : 0 - a7;
                    }
                    n2 = a6 = a6 <= 0 ? 1 - a6 : 0 - a6;
                }
                n = a2 = a2 <= 0 ? 1 - a2 : 0 - a2;
            }
        }
    }

    @Override
    public boolean shouldExecute() {
        EntitySilverfish$AISummonSilverfish a;
        if (a.field_179463_b > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updateTask() {
        EntitySilverfish$AISummonSilverfish a;
        if (a.field_179463_b == 0) {
            a.field_179463_b = 20;
        }
    }

    public EntitySilverfish$AISummonSilverfish(EntitySilverfish entitySilverfish) {
        EntitySilverfish$AISummonSilverfish a;
        a.silverfish = entitySilverfish;
    }
}

