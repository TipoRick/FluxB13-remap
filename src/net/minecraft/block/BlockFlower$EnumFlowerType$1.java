/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockFlower$EnumFlowerColor;
import net.minecraft.block.BlockFlower$EnumFlowerType;

public final class BlockFlower$EnumFlowerType$1
implements Predicate {
    public final BlockFlower$EnumFlowerColor field_180351_a;

    public boolean apply(BlockFlower$EnumFlowerType a) {
        BlockFlower$EnumFlowerType$1 a2;
        if (a.getBlockType() == a2.field_180351_a) {
            return true;
        }
        return false;
    }

    public BlockFlower$EnumFlowerType$1(BlockFlower$EnumFlowerColor blockFlower$EnumFlowerColor) {
        BlockFlower$EnumFlowerType$1 a;
        a.field_180351_a = blockFlower$EnumFlowerColor;
    }
}

