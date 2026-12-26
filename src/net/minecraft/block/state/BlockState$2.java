/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block.state;

import java.util.Comparator;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;

public class BlockState$2
implements Comparator {
    public final BlockState field_177549_a;

    public int compare(IProperty a, IProperty a2) {
        return a.getName().compareTo(a2.getName());
    }

    public BlockState$2(BlockState a) {
        BlockState$2 a2;
        a2.field_177549_a = a;
    }
}

