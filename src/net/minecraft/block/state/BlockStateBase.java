/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Function
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Iterables
 */
package net.minecraft.block.state;

import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.collect.Iterables;
import java.util.Collection;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.BlockStateBase$1;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;

public abstract class BlockStateBase
implements IBlockState {
    private int intValue;
    private int intValue2;
    private ResourceLocation resourceLocation;
    private static final Joiner COMMA_JOINER = Joiner.on((char)',');
    private static final Function MAP_ENTRY_TO_STRING = new BlockStateBase$1();
    private int intValue3;

    /*
     * WARNING - void declaration
     */
    @Override
    public IBlockState cycleProperty(IProperty iProperty) {
        void a;
        BlockStateBase a2;
        IProperty iProperty2 = iProperty;
        BlockStateBase blockStateBase = a2;
        return blockStateBase.withProperty(iProperty2, (Comparable)BlockStateBase.cyclePropertyValue(iProperty2.getAllowedValues(), blockStateBase.getValue((IProperty)a)));
    }

    public BlockStateBase() {
        BlockStateBase a;
        BlockStateBase blockStateBase = a;
        BlockStateBase blockStateBase2 = a;
        blockStateBase2.intValue2 = -1;
        blockStateBase2.intValue3 = -1;
        blockStateBase.intValue = -1;
        blockStateBase.resourceLocation = null;
    }

    public int method1945() {
        BlockStateBase a;
        if (a.intValue < 0) {
            a.intValue = a.getBlock().getStateId(a);
        }
        return a.intValue;
    }

    public int method1946() {
        BlockStateBase a;
        if (a.intValue3 < 0) {
            a.intValue3 = Block.getMetaFromState(a);
        }
        return a.intValue3;
    }

    public ResourceLocation method1947() {
        BlockStateBase a;
        if (a.resourceLocation == null) {
            a.resourceLocation = (ResourceLocation)Block.blockRegistry.getNameForObject(a.getBlock());
        }
        return a.resourceLocation;
    }

    public int method1948() {
        BlockStateBase a;
        if (a.intValue2 < 0) {
            a.intValue2 = Block.getIdFromBlock(a.getBlock());
        }
        return a.intValue2;
    }

    public static Object cyclePropertyValue(Collection a, Object a2) {
        Iterator a3 = a.iterator();
        while (a3.hasNext()) {
            if (!a3.next().equals(a2)) continue;
            if (a3.hasNext()) {
                return a3.next();
            }
            return a.iterator().next();
        }
        return a3.next();
    }

    public String toString() {
        BlockStateBase a;
        StringBuilder a2 = new StringBuilder();
        BlockStateBase blockStateBase = a;
        a2.append(Block.blockRegistry.getNameForObject(blockStateBase.getBlock()));
        if (!blockStateBase.getProperties().isEmpty()) {
            a2.append("[");
            COMMA_JOINER.appendTo(a2, Iterables.transform((Iterable)a.getProperties().entrySet(), (Function)MAP_ENTRY_TO_STRING));
            a2.append("]");
        }
        return a2.toString();
    }
}

