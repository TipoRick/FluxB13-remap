/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
package net.minecraft.block.properties;

import com.google.common.base.Objects;
import net.minecraft.block.properties.IProperty;

public abstract class PropertyHelper
implements IProperty {
    private final Class valueClass;
    private final String name;

    public int hashCode() {
        PropertyHelper a;
        return 31 * a.valueClass.hashCode() + a.name.hashCode();
    }

    public boolean equals(Object a) {
        PropertyHelper a2;
        if (a2 == a) {
            return true;
        }
        if (a != null && a2.getClass() == a.getClass()) {
            PropertyHelper a3 = (PropertyHelper)a;
            if (a2.valueClass.equals(a3.valueClass) && a2.name.equals(a3.name)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public String getName() {
        PropertyHelper a;
        return Objects.toStringHelper((Object)a).add("name", (Object)a.name).add("clazz", (Object)a.valueClass).add("values", (Object)a.getAllowedValues()).toString();
    }

    /*
     * WARNING - void declaration
     */
    public PropertyHelper(String string, Class clazz) {
        void a;
        PropertyHelper a2;
        PropertyHelper propertyHelper = a2;
        propertyHelper.valueClass = a;
        propertyHelper.name = string;
    }

    @Override
    public Class getValueClass() {
        PropertyHelper a;
        return a.valueClass;
    }

    public String toString() {
        PropertyHelper a;
        return a.name;
    }
}

