/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 */
package net.minecraft.entity.ai.attributes;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.Collection;
import java.util.Map;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.server.management.LowerStringMap;

public abstract class BaseAttributeMap {
    public final Map attributes;
    public final Map attributesByName = Maps.newHashMap();
    public final Multimap field_180377_c;

    public IAttributeInstance getAttributeInstance(IAttribute a) {
        BaseAttributeMap a2;
        return (IAttributeInstance)a2.attributesByName.get(a);
    }

    public void removeAttributeModifiers(Multimap a) {
        for (Map.Entry a2 : a.entries()) {
            BaseAttributeMap a3;
            IAttributeInstance a4 = a3.getAttributeInstanceByName((String)a2.getKey());
            if (a4 == null) continue;
            a4.applyModifier((AttributeModifier)a2.getValue());
            a4.removeModifier((AttributeModifier)a2.getValue());
        }
    }

    public IAttributeInstance getAttributeInstanceByName(String a) {
        BaseAttributeMap a2;
        return (IAttributeInstance)a2.attributes.get(a);
    }

    public void applyAttributeModifiers(Multimap a) {
        for (Map.Entry a2 : a.entries()) {
            BaseAttributeMap a3;
            IAttributeInstance a4 = a3.getAttributeInstanceByName((String)a2.getKey());
            if (a4 == null) continue;
            a4.applyModifier((AttributeModifier)a2.getValue());
        }
    }

    public Collection getAllAttributes() {
        BaseAttributeMap a;
        return a.attributes.values();
    }

    public static String method2750(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 1 << 3 ^ 2;
        int n5 = 5 << 4 ^ (3 << 2 ^ 3);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public BaseAttributeMap() {
        BaseAttributeMap a;
        BaseAttributeMap baseAttributeMap = a;
        baseAttributeMap.attributes = new LowerStringMap();
        a.field_180377_c = HashMultimap.create();
    }

    public IAttributeInstance registerAttribute(IAttribute a) {
        BaseAttributeMap a2;
        if (a2.attributes.containsKey(a.getAttributeUnlocalizedName())) {
            throw new IllegalArgumentException("Attribute is already registered!");
        }
        BaseAttributeMap baseAttributeMap = a2;
        IAttributeInstance a3 = baseAttributeMap.func_180376_c(a);
        baseAttributeMap.attributes.put(a.getAttributeUnlocalizedName(), a3);
        a2.attributesByName.put(a, a3);
        IAttribute a4 = a.func_180372_d();
        IAttribute iAttribute = a4;
        while (iAttribute != null) {
            a2.field_180377_c.put((Object)a4, (Object)a);
            a4 = a4.func_180372_d();
            iAttribute = a4;
        }
        return a3;
    }

    public void func_180794_a(IAttributeInstance a) {
    }

    public abstract IAttributeInstance func_180376_c(IAttribute var1);
}

