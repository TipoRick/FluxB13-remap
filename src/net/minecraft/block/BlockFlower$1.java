/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockFlower$EnumFlowerType;

public class BlockFlower$1
implements Predicate {
    public final BlockFlower field_180355_a;

    public boolean apply(BlockFlower$EnumFlowerType a) {
        BlockFlower$1 a2;
        if (a.getBlockType() == a2.field_180355_a.getBlockType()) {
            return true;
        }
        return false;
    }

    public BlockFlower$1(BlockFlower a) {
        BlockFlower$1 a2;
        a2.field_180355_a = a;
    }
}

