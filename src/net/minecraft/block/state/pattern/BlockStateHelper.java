/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Maps
 */
package net.minecraft.block.state.pattern;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState;
import net.minecraft.block.state.IBlockState;

public class BlockStateHelper
implements Predicate {
    private final Map propertyPredicates = Maps.newHashMap();
    private final BlockState blockstate;

    public BlockStateHelper where(IProperty a, Predicate a2) {
        BlockStateHelper a3;
        if (!a3.blockstate.getProperties().contains(a)) {
            throw new IllegalArgumentException(a3.blockstate + " cannot support property " + a);
        }
        BlockStateHelper blockStateHelper = a3;
        blockStateHelper.propertyPredicates.put(a, a2);
        return blockStateHelper;
    }

    private BlockStateHelper(BlockState blockState) {
        BlockStateHelper a;
        a.blockstate = blockState;
    }

    public boolean apply(IBlockState a) {
        BlockStateHelper a2;
        if (a != null && a.getBlock().equals(a2.blockstate.getBlock())) {
            for (Map.Entry a3 : a2.propertyPredicates.entrySet()) {
                Comparable a4 = a.getValue((IProperty)a3.getKey());
                if (((Predicate)a3.getValue()).apply((Object)a4)) continue;
                return false;
            }
            return true;
        }
        return false;
    }

    public static BlockStateHelper forBlock(Block a) {
        return new BlockStateHelper(a.createBlockState());
    }
}

