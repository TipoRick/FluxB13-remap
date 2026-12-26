/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1091;

public class StateMap
extends StateMapperBase {
    private final IProperty name;
    private final List ignored;
    private final String suffix;

    /*
     * WARNING - void declaration
     */
    private StateMap(IProperty iProperty, String string, List list) {
        void a;
        void a2;
        StateMap a3;
        StateMap stateMap = a3;
        a3.name = a2;
        stateMap.suffix = a;
        stateMap.ignored = list;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ModelResourceLocation getModelResourceLocation(IBlockState a) {
        Iterator iterator;
        StateMap stateMap;
        String a2;
        StateMap a3;
        LinkedHashMap a4 = Maps.newLinkedHashMap((Map)a.getProperties());
        if (a3.name == null) {
            a2 = ((ResourceLocation)Block.blockRegistry.getNameForObject(a.getBlock())).getResourcePath();
            stateMap = a3;
        } else {
            a2 = a3.name.getName((Comparable)a4.remove(a3.name));
            stateMap = a3;
        }
        if (stateMap.suffix != null) {
            a2 = new StringBuilder().insert(0, a2).append(a3.suffix).toString();
        }
        Iterator iterator2 = iterator = a3.ignored.iterator();
        while (iterator2.hasNext()) {
            void a5;
            IProperty iProperty = (IProperty)iterator.next();
            iterator2 = iterator;
            a4.remove(a5);
        }
        return new ModelResourceLocation(a2, a3.getPropertyString(a4));
    }

    public StateMap(IProperty a, String a2, List a3, Class1091 a4) {
        a5(a, a2, a3);
        StateMap a5;
    }
}

