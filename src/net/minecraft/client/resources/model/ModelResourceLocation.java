/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.client.resources.model;

import net.minecraft.util.ResourceLocation;
import org.apache.commons.lang3.StringUtils;

public class ModelResourceLocation
extends ResourceLocation {
    private final String variant;

    public String getVariant() {
        ModelResourceLocation a;
        return a.variant;
    }

    public ModelResourceLocation(String a, String a2) {
        a3(0, ModelResourceLocation.parsePathString(new StringBuilder().insert(0, a).append('#').append(a2 == null ? "normal" : a2).toString()));
        ModelResourceLocation a3;
    }

    public ModelResourceLocation(int a, String ... a2) {
        ModelResourceLocation a3;
        String[] stringArray = new String[2];
        stringArray[0] = a2[0];
        stringArray[1] = a2[1];
        super(0, stringArray);
        a3.variant = StringUtils.isEmpty((CharSequence)a2[2]) ? "normal" : a2[2].toLowerCase();
    }

    @Override
    public int hashCode() {
        ModelResourceLocation a;
        return 31 * super.hashCode() + a.variant.hashCode();
    }

    public ModelResourceLocation(ResourceLocation a, String a2) {
        a3(a.getResourcePath(), a2);
        ModelResourceLocation a3;
    }

    @Override
    public String toString() {
        ModelResourceLocation a;
        return new StringBuilder().insert(0, super.getResourcePath()).append('#').append(a.variant).toString();
    }

    public ModelResourceLocation(String a) {
        a2(0, ModelResourceLocation.parsePathString(a));
        ModelResourceLocation a2;
    }

    public static String[] parsePathString(String a) {
        String[] stringArray = new String[3];
        stringArray[0] = null;
        stringArray[1] = a;
        stringArray[2] = null;
        String[] a2 = stringArray;
        String string = a;
        int a3 = string.indexOf(35);
        String a4 = string;
        if (a3 >= 0) {
            int n = a3;
            String string2 = a;
            a2[2] = string2.substring(n + 1, string2.length());
            if (n > 1) {
                a4 = a.substring(0, a3);
            }
        }
        System.arraycopy(ResourceLocation.splitObjectName(a4), 0, a2, 0, 2);
        return a2;
    }

    @Override
    public boolean equals(Object a) {
        ModelResourceLocation a2;
        if (a2 == a) {
            return true;
        }
        if (a instanceof ModelResourceLocation && super.equals(a)) {
            ModelResourceLocation a3 = (ModelResourceLocation)a;
            return a2.variant.equals(a3.variant);
        }
        return false;
    }
}

