/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;

public class ItemAnvilBlock
extends ItemMultiTexture {
    @Override
    public int getMetadata(int a) {
        return a << 2;
    }

    public ItemAnvilBlock(Block a) {
        ItemAnvilBlock a2;
        Block block = a;
        String[] stringArray = new String[3];
        stringArray[0] = "intact";
        stringArray[1] = "slightlyDamaged";
        stringArray[2] = "veryDamaged";
        super(block, block, stringArray);
    }
}

