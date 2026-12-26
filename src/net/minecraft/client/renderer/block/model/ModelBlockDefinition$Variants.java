/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import java.util.List;

public class ModelBlockDefinition$Variants {
    private final String name;
    private final List listVariants;

    public static String access$000(ModelBlockDefinition$Variants a) {
        return a.name;
    }

    public int hashCode() {
        ModelBlockDefinition$Variants a;
        int a2 = a.name.hashCode();
        a2 = 31 * a2 + a.listVariants.hashCode();
        return a2;
    }

    public List getVariants() {
        ModelBlockDefinition$Variants a;
        return a.listVariants;
    }

    public boolean equals(Object a) {
        ModelBlockDefinition$Variants a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ModelBlockDefinition$Variants)) {
            return false;
        }
        ModelBlockDefinition$Variants a3 = (ModelBlockDefinition$Variants)a;
        if (!a2.name.equals(a3.name)) {
            return false;
        }
        return a2.listVariants.equals(a3.listVariants);
    }

    /*
     * WARNING - void declaration
     */
    public ModelBlockDefinition$Variants(String string, List list) {
        void a;
        ModelBlockDefinition$Variants a2;
        ModelBlockDefinition$Variants modelBlockDefinition$Variants = a2;
        modelBlockDefinition$Variants.name = a;
        modelBlockDefinition$Variants.listVariants = list;
    }
}

