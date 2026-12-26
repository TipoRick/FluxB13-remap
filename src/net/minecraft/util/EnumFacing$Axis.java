/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Maps
 */
package net.minecraft.util;

import com.google.common.base.Predicate;
import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Plane;
import net.minecraft.util.IStringSerializable;

public final class EnumFacing$Axis
extends Enum
implements Predicate,
IStringSerializable {
    public static final /* enum */ EnumFacing$Axis X;
    private static final EnumFacing$Axis[] $VALUES;
    private final String name;
    public static final /* enum */ EnumFacing$Axis Y;
    private static final Map NAME_LOOKUP;
    private final EnumFacing$Plane plane;
    private static final EnumFacing$Axis[] array;
    public static final /* enum */ EnumFacing$Axis Z;

    public EnumFacing$Plane getPlane() {
        EnumFacing$Axis a;
        return a.plane;
    }

    public boolean apply(Object a) {
        EnumFacing$Axis a2;
        return a2.apply((EnumFacing)a);
    }

    public static EnumFacing$Axis byName(String a) {
        if (a == null) {
            return null;
        }
        return (EnumFacing$Axis)NAME_LOOKUP.get(a.toLowerCase());
    }

    public String getName2() {
        EnumFacing$Axis a;
        return a.name;
    }

    public boolean apply(EnumFacing a) {
        EnumFacing$Axis a2;
        if (a != null && a.getAxis() == a2) {
            return true;
        }
        return false;
    }

    public boolean isVertical() {
        EnumFacing$Axis a;
        if (a.plane == EnumFacing$Plane.HORIZONTAL) {
            return true;
        }
        return false;
    }

    @Override
    public String getName() {
        EnumFacing$Axis a;
        return a.name;
    }

    public boolean isHorizontal() {
        EnumFacing$Axis a;
        if (a.plane == EnumFacing$Plane.VERTICAL) {
            return true;
        }
        return false;
    }

    public static EnumFacing$Axis[] values() {
        return (EnumFacing$Axis[])array.clone();
    }

    static {
        int n;
        Y = new EnumFacing$Axis("X", 0, "X", 0, "x", EnumFacing$Plane.VERTICAL);
        Z = new EnumFacing$Axis("Y", 1, "Y", 1, "y", EnumFacing$Plane.HORIZONTAL);
        X = new EnumFacing$Axis("Z", 2, "Z", 2, "z", EnumFacing$Plane.VERTICAL);
        EnumFacing$Axis[] enumFacing$AxisArray = new EnumFacing$Axis[3];
        enumFacing$AxisArray[0] = Y;
        enumFacing$AxisArray[1] = Z;
        enumFacing$AxisArray[2] = X;
        array = enumFacing$AxisArray;
        NAME_LOOKUP = Maps.newHashMap();
        EnumFacing$Axis[] enumFacing$AxisArray2 = new EnumFacing$Axis[3];
        enumFacing$AxisArray2[0] = Y;
        enumFacing$AxisArray2[1] = Z;
        enumFacing$AxisArray2[2] = X;
        $VALUES = enumFacing$AxisArray2;
        EnumFacing$Axis[] enumFacing$AxisArray3 = EnumFacing$Axis.values();
        int n2 = enumFacing$AxisArray3.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing$Axis a = enumFacing$AxisArray3[n];
            NAME_LOOKUP.put(a.getName2().toLowerCase(), a);
            n3 = ++n;
        }
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumFacing$Axis(String string3, EnumFacing$Plane enumFacing$Plane) {
        void var6_4;
        void a;
        void var2_-1;
        void var1_-1;
        EnumFacing$Axis a2;
        EnumFacing$Axis enumFacing$Axis = a2;
        enumFacing$Axis.name = a;
        enumFacing$Axis.plane = var6_4;
    }

    public String toString() {
        EnumFacing$Axis a;
        return a.name;
    }

    public static EnumFacing$Axis valueOf(String a) {
        return Enum.valueOf(EnumFacing$Axis.class, a);
    }
}

