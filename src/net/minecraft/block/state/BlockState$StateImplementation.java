/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableTable
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Table
 */
package net.minecraft.block.state;

import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableTable;
import com.google.common.collect.Maps;
import com.google.common.collect.Table;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState$1;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.MovementInput;

public class BlockState$StateImplementation
extends BlockStateBase {
    private ImmutableTable propertyValueTable;
    private final ImmutableMap properties;
    private final Block block;

    @Override
    public Comparable getValue(IProperty a) {
        BlockState$StateImplementation a2;
        if (!a2.properties.containsKey((Object)a)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, MovementInput.method163("\"g\u000fh\u000erAa\u0004rAv\u0013i\u0011c\u0013r\u0018&")).append(a).append(" as it does not exist in ").append(a2.block.createBlockState()).toString());
        }
        return (Comparable)a.getValueClass().cast(a2.properties.get((Object)a));
    }

    @Override
    public ImmutableMap getProperties() {
        BlockState$StateImplementation a;
        return a.properties;
    }

    public boolean equals(Object a) {
        BlockState$StateImplementation a2;
        if (a2 == a) {
            return true;
        }
        return false;
    }

    public BlockState$StateImplementation(Block a, ImmutableMap a2, BlockState.1 a3) {
        a4(a, a2);
        BlockState$StateImplementation a4;
    }

    @Override
    public Collection getPropertyNames() {
        BlockState$StateImplementation a;
        return Collections.unmodifiableCollection(a.properties.keySet());
    }

    @Override
    public Block getBlock() {
        BlockState$StateImplementation a;
        return a.block;
    }

    private Map getPropertiesWithValue(IProperty a, Comparable a2) {
        BlockState$StateImplementation a3;
        HashMap hashMap = Maps.newHashMap((Map)a3.properties);
        hashMap.put(a, a2);
        return hashMap;
    }

    public void buildPropertyValueTable(Map a) {
        BlockState$StateImplementation a2;
        if (a2.propertyValueTable != null) {
            throw new IllegalStateException();
        }
        HashBasedTable a3 = HashBasedTable.create();
        for (IProperty a4 : a2.properties.keySet()) {
            for (Comparable a5 : a4.getAllowedValues()) {
                if (a5 == a2.properties.get((Object)a4)) continue;
                a3.put((Object)a4, (Object)a5, a.get(a2.getPropertiesWithValue(a4, a5)));
            }
        }
        a2.propertyValueTable = ImmutableTable.copyOf((Table)a3);
    }

    public int hashCode() {
        BlockState$StateImplementation a;
        return a.properties.hashCode();
    }

    @Override
    public IBlockState withProperty(IProperty a, Comparable a2) {
        BlockState$StateImplementation a3;
        if (!a3.properties.containsKey((Object)a)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, MovementInput.method163("\"g\u000fh\u000erAu\u0004rAv\u0013i\u0011c\u0013r\u0018&")).append(a).append(" as it does not exist in ").append(a3.block.createBlockState()).toString());
        }
        if (!a.getAllowedValues().contains(a2)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, MovementInput.method163("\"g\u000fh\u000erAu\u0004rAv\u0013i\u0011c\u0013r\u0018&")).append(a).append(" to ").append(a2).append(MovementInput.method163("Ai\u000f&\u0003j\u000ee\n&")).append(Block.blockRegistry.getNameForObject(a3.block)).append(", it is not an allowed value").toString());
        }
        if (a3.properties.get((Object)a) == a2) {
            return a3;
        }
        return (IBlockState)a3.propertyValueTable.get((Object)a, (Object)a2);
    }

    /*
     * WARNING - void declaration
     */
    private BlockState$StateImplementation(Block block, ImmutableMap immutableMap) {
        void a;
        BlockState$StateImplementation a2;
        BlockState$StateImplementation blockState$StateImplementation = a2;
        blockState$StateImplementation.block = a;
        blockState$StateImplementation.properties = immutableMap;
    }
}

