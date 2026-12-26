/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.block;

import com.google.common.base.Predicate;
import net.minecraft.block.BlockRedstoneComparator;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumFacing;

public class BlockRedstoneComparator$1
implements Predicate {
    public final BlockRedstoneComparator field_180417_b;
    public final EnumFacing field_180418_a;

    public boolean apply(Entity a) {
        BlockRedstoneComparator$1 a2;
        if (a != null && a.getHorizontalFacing() == a2.field_180418_a) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public BlockRedstoneComparator$1(BlockRedstoneComparator blockRedstoneComparator, EnumFacing enumFacing) {
        BlockRedstoneComparator$1 a;
        void a2;
        a.field_180417_b = a2;
        a.field_180418_a = enumFacing;
    }
}

