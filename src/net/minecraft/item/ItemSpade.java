/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.item;

import com.google.common.collect.Sets;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item$ToolMaterial;
import net.minecraft.item.ItemTool;

public class ItemSpade
extends ItemTool {
    private static final Set EFFECTIVE_ON;

    public ItemSpade(Item$ToolMaterial a) {
        super(1.0f, a, EFFECTIVE_ON);
        ItemSpade a2;
    }

    @Override
    public boolean canHarvestBlock(Block a) {
        if (a == Blocks.nether_brick_fence) {
            return true;
        }
        if (a == Blocks.wool) {
            return true;
        }
        return false;
    }

    static {
        Object[] objectArray = new Block[10];
        objectArray[0] = Blocks.flower_pot;
        objectArray[1] = Blocks.hardened_clay;
        objectArray[2] = Blocks.quartz_block;
        objectArray[3] = Blocks.grass;
        objectArray[4] = Blocks.carpet;
        objectArray[5] = Blocks.mycelium;
        objectArray[6] = Blocks.sand;
        objectArray[7] = Blocks.wool;
        objectArray[8] = Blocks.nether_brick_fence;
        objectArray[9] = Blocks.brick_stairs;
        EFFECTIVE_ON = Sets.newHashSet((Object[])objectArray);
    }
}

