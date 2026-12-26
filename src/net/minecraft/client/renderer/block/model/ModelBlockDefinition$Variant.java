/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.util.ResourceLocation;

public class ModelBlockDefinition$Variant {
    private final boolean uvLock;
    private final int weight;
    private final ResourceLocation modelLocation;
    private final ModelRotation modelRotation;

    public int getWeight() {
        ModelBlockDefinition$Variant a;
        int a2 = a.modelLocation.hashCode();
        a2 = 31 * a2 + (a.modelRotation != null ? a.modelRotation.hashCode() : 0);
        a2 = 31 * a2 + (a.uvLock ? 1 : 0);
        return a2;
    }

    public int hashCode() {
        ModelBlockDefinition$Variant a;
        return a.weight;
    }

    public ResourceLocation getModelLocation() {
        ModelBlockDefinition$Variant a;
        return a.modelLocation;
    }

    /*
     * WARNING - void declaration
     */
    public ModelBlockDefinition$Variant(ResourceLocation resourceLocation, ModelRotation modelRotation, boolean bl, int n) {
        void a;
        void a2;
        void a3;
        ModelBlockDefinition$Variant a4;
        ModelBlockDefinition$Variant modelBlockDefinition$Variant = a4;
        ModelBlockDefinition$Variant modelBlockDefinition$Variant2 = a4;
        modelBlockDefinition$Variant2.modelLocation = a3;
        modelBlockDefinition$Variant2.modelRotation = a2;
        modelBlockDefinition$Variant.uvLock = a;
        modelBlockDefinition$Variant.weight = n;
    }

    public boolean isUvLocked() {
        ModelBlockDefinition$Variant a;
        return a.uvLock;
    }

    public ModelRotation getRotation() {
        ModelBlockDefinition$Variant a;
        return a.modelRotation;
    }

    public boolean equals(Object a) {
        ModelBlockDefinition$Variant a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ModelBlockDefinition$Variant)) {
            return false;
        }
        ModelBlockDefinition$Variant a3 = (ModelBlockDefinition$Variant)a;
        if (a2.modelLocation.equals(a3.modelLocation) && a2.modelRotation == a3.modelRotation && a2.uvLock == a3.uvLock) {
            return true;
        }
        return false;
    }
}

