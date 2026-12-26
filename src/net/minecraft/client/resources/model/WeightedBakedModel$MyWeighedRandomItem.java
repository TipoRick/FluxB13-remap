/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ComparisonChain
 */
package net.minecraft.client.resources.model;

import com.google.common.collect.ComparisonChain;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandom$Item;

public class WeightedBakedModel$MyWeighedRandomItem
extends WeightedRandom$Item
implements Comparable {
    public final IBakedModel model;

    public int compareTo(WeightedBakedModel$MyWeighedRandomItem a) {
        WeightedBakedModel$MyWeighedRandomItem a2;
        return ComparisonChain.start().compare((int)a.model, (int)a2.model).compare(a2.getCountQuads(), a.getCountQuads()).result();
    }

    public String toString() {
        WeightedBakedModel$MyWeighedRandomItem a;
        return new StringBuilder().insert(0, "MyWeighedRandomItem{weight=").append((int)a.model).append(", model=").append(a.model).append('}').toString();
    }

    /*
     * WARNING - void declaration
     */
    public WeightedBakedModel$MyWeighedRandomItem(IBakedModel iBakedModel, int n) {
        super((int)a);
        void a;
        WeightedBakedModel$MyWeighedRandomItem a2;
        a2.model = iBakedModel;
    }

    public int getCountQuads() {
        int n;
        WeightedBakedModel$MyWeighedRandomItem a;
        int a2 = a.model.getGeneralQuads().size();
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a3 = enumFacingArray[n];
            a2 += a.model.getFaceQuads(a3).size();
            n3 = ++n;
        }
        return a2;
    }
}

