/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.resources.model;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.client.resources.model.WeightedBakedModel$MyWeighedRandomItem;

public class WeightedBakedModel$Builder {
    private List listItems = Lists.newArrayList();

    public IBakedModel first() {
        WeightedBakedModel$Builder a;
        return ((WeightedBakedModel$MyWeighedRandomItem)a.listItems.get((int)0)).model;
    }

    public WeightedBakedModel build() {
        WeightedBakedModel$Builder a;
        Collections.sort(a.listItems);
        return new WeightedBakedModel(a.listItems);
    }

    public WeightedBakedModel$Builder add(IBakedModel a, int a2) {
        WeightedBakedModel$Builder a3;
        WeightedBakedModel$Builder weightedBakedModel$Builder = a3;
        weightedBakedModel$Builder.listItems.add(new WeightedBakedModel$MyWeighedRandomItem(a, a2));
        return weightedBakedModel$Builder;
    }

    public WeightedBakedModel$Builder() {
        WeightedBakedModel$Builder a;
    }
}

