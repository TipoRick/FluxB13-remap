/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.UnmodifiableIterator
 */
package net.minecraft.client.renderer.block.statemap;

import com.google.common.collect.Maps;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.resources.model.ModelResourceLocation;

public abstract class StateMapperBase
implements IStateMapper {
    public Map mapStateModelLocations = Maps.newLinkedHashMap();

    /*
     * WARNING - void declaration
     */
    public String getPropertyString(Map a) {
        Iterator iterator;
        StringBuilder a2 = new StringBuilder();
        Iterator iterator2 = iterator = a.entrySet().iterator();
        while (iterator2.hasNext()) {
            void a3;
            Map.Entry a4 = iterator.next();
            if (a2.length() != 0) {
                a2.append(",");
            }
            IProperty a5 = (IProperty)a4.getKey();
            Comparable comparable = (Comparable)a4.getValue();
            iterator2 = iterator;
            a2.append(a5.getName());
            a2.append("=");
            a2.append(a5.getName((Comparable)a3));
        }
        if (a2.length() == 0) {
            a2.append("normal");
        }
        return a2.toString();
    }

    @Override
    public Map putStateModelLocations(Block a) {
        StateMapperBase a2;
        UnmodifiableIterator unmodifiableIterator;
        UnmodifiableIterator unmodifiableIterator2 = unmodifiableIterator = a.createBlockState().getValidStates().iterator();
        while (unmodifiableIterator2.hasNext()) {
            IBlockState a3 = (IBlockState)unmodifiableIterator.next();
            unmodifiableIterator2 = unmodifiableIterator;
            IBlockState iBlockState = a3;
            a2.mapStateModelLocations.put(iBlockState, a2.getModelResourceLocation(iBlockState));
        }
        return a2.mapStateModelLocations;
    }

    public abstract ModelResourceLocation getModelResourceLocation(IBlockState var1);

    public StateMapperBase() {
        StateMapperBase a;
    }
}

