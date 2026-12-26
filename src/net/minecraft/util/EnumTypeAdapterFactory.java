/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 *  com.google.gson.TypeAdapter
 *  com.google.gson.TypeAdapterFactory
 *  com.google.gson.reflect.TypeToken
 */
package net.minecraft.util;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Locale;
import net.minecraft.util.EnumTypeAdapterFactory$1;

public class EnumTypeAdapterFactory
implements TypeAdapterFactory {
    public TypeAdapter create(Gson a, TypeToken a2) {
        EnumTypeAdapterFactory a3;
        int n;
        Class a4 = a2.getRawType();
        if (!a4.isEnum()) {
            return null;
        }
        HashMap a5 = Maps.newHashMap();
        T[] TArray = a4.getEnumConstants();
        int n2 = TArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Object a6 = TArray[n];
            a5.put(a3.func_151232_a(a6), a6);
            n3 = ++n;
        }
        return new EnumTypeAdapterFactory$1(a3, a5);
    }

    private String func_151232_a(Object a) {
        if (a instanceof Enum) {
            return ((Enum)a).name().toLowerCase(Locale.US);
        }
        return a.toString().toLowerCase(Locale.US);
    }

    public static String access$000(EnumTypeAdapterFactory a, Object a2) {
        return a.func_151232_a(a2);
    }

    public EnumTypeAdapterFactory() {
        EnumTypeAdapterFactory a;
    }
}

