/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.item.ItemMultiTexture;
import net.minecraft.item.ItemStack;
import net.minecraft.world.ColorizerGrass;

public class ItemDoublePlant
extends ItemMultiTexture {
    @Override
    public int getColorFromItemStack(ItemStack a, int a2) {
        BlockDoublePlant$EnumPlantType a3 = BlockDoublePlant$EnumPlantType.byMetadata(a.getMetadata());
        if (a3 != BlockDoublePlant$EnumPlantType.PAEONIA && a3 != BlockDoublePlant$EnumPlantType.SUNFLOWER) {
            ItemDoublePlant a4;
            return super.getColorFromItemStack(a, a2);
        }
        return ColorizerGrass.getGrassColor(0.5, 1.0);
    }

    public ItemDoublePlant(Block a, Block a2, Function a3) {
        super(a, a2, a3);
        ItemDoublePlant a4;
    }
}

