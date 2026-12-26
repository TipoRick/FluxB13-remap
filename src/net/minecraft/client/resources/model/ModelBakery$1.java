/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.Comparator;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.client.resources.model.ModelResourceLocation;

public class ModelBakery$1
implements Comparator {
    public final ModelBakery field_177506_a;

    public ModelBakery$1(ModelBakery a) {
        ModelBakery$1 a2;
        a2.field_177506_a = a;
    }

    public int compare(ModelResourceLocation a, ModelResourceLocation a2) {
        return a.toString().compareTo(a2.toString());
    }
}

