/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.base.Objects
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockState$1;
import net.minecraft.block.state.BlockState$2;
import net.minecraft.block.state.BlockState$StateImplementation;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.Cartesian;
import net.minecraft.util.MapPopulator;

public class BlockState {
    private final Block block;
    private static final Joiner COMMA_JOINER = Joiner.on((String)", ");
    private static final Function GET_NAME_FUNC = new BlockState$1();
    private final ImmutableList properties;
    private final ImmutableList validStates;

    /*
     * WARNING - void declaration
     */
    public BlockState(Block block, IProperty ... iPropertyArray) {
        Object a;
        void a2;
        void a3;
        BlockState a4;
        a4.block = a3;
        void v0 = a2;
        Arrays.sort(iPropertyArray, new BlockState$2(a4));
        a4.properties = ImmutableList.copyOf((Object[])iPropertyArray);
        LinkedHashMap a5 = Maps.newLinkedHashMap();
        ArrayList a6 = Lists.newArrayList();
        Iterator<Object> iterator = Cartesian.arraysAsLists(a4.getAllowedValues()).iterator();
        Iterator<Object> iterator2 = iterator;
        while (iterator2.hasNext()) {
            void a7;
            a = (List)iterator.next();
            Map a8 = MapPopulator.createMap((Iterable)a4.properties, (Iterable)a);
            BlockState$StateImplementation blockState$StateImplementation = new BlockState$StateImplementation((Block)a3, ImmutableMap.copyOf((Map)a8), null);
            iterator2 = iterator;
            a5.put(a8, a7);
            a6.add(a7);
        }
        iterator = a6.iterator();
        Iterator<Object> iterator3 = iterator;
        while (iterator3.hasNext()) {
            a = (BlockState$StateImplementation)iterator.next();
            iterator3 = iterator;
            ((BlockState$StateImplementation)a).buildPropertyValueTable(a5);
        }
        a4.validStates = ImmutableList.copyOf((Collection)a6);
    }

    private List getAllowedValues() {
        BlockState a;
        int a2;
        ArrayList a3 = Lists.newArrayList();
        int n = a2 = 0;
        while (n < a.properties.size()) {
            Object object = a.properties.get(a2);
            a3.add(((IProperty)object).getAllowedValues());
            n = ++a2;
        }
        return a3;
    }

    public String toString() {
        BlockState a;
        return Objects.toStringHelper((Object)a).add("block", Block.blockRegistry.getNameForObject(a.block)).add("properties", (Object)Iterables.transform((Iterable)a.properties, (Function)GET_NAME_FUNC)).toString();
    }

    public Block getBlock() {
        BlockState a;
        return a.block;
    }

    public IBlockState getBaseState() {
        BlockState a;
        return (IBlockState)a.validStates.get(0);
    }

    public ImmutableList getValidStates() {
        BlockState a;
        return a.validStates;
    }

    public Collection getProperties() {
        BlockState a;
        return a.properties;
    }
}

