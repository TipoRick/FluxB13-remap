/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 */
package net.minecraft.item;

import com.google.common.base.Function;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemMultiTexture$1;
import net.minecraft.item.ItemStack;

public class ItemMultiTexture
extends ItemBlock {
    public final Function nameFunction;
    public final Block theBlock;

    /*
     * WARNING - void declaration
     */
    public ItemMultiTexture(Block block, Block block2, Function function) {
        super((Block)a3);
        void a;
        void a2;
        void a3;
        ItemMultiTexture a4;
        a4.theBlock = a2;
        a4.nameFunction = a;
        a4.setMaxDamage(0);
        a4.setHasSubtypes(true);
    }

    public ItemMultiTexture(Block a, Block a2, String[] a3) {
        a4(a, a2, new ItemMultiTexture$1(a3));
        ItemMultiTexture a4;
    }

    @Override
    public String getUnlocalizedName(ItemStack a) {
        ItemMultiTexture a2;
        return new StringBuilder().insert(0, super.getUnlocalizedName()).append(".").append((String)a2.nameFunction.apply((Object)a)).toString();
    }

    @Override
    public int getMetadata(int a) {
        return a;
    }
}

