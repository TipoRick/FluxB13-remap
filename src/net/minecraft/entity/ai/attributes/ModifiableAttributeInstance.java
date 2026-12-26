/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;

public class ModifiableAttributeInstance
implements IAttributeInstance {
    private final Map mapByOperation;
    private final Map mapByName;
    private double baseValue;
    private final BaseAttributeMap attributeMap;
    private double cachedValue;
    private final IAttribute genericAttribute;
    private boolean needsUpdate;
    private final Map mapByUUID;

    @Override
    public double getBaseValue() {
        ModifiableAttributeInstance a;
        if (a.needsUpdate) {
            a.cachedValue = a.getAttributeValue();
            a.needsUpdate = false;
        }
        return a.cachedValue;
    }

    @Override
    public boolean hasModifier(AttributeModifier a) {
        ModifiableAttributeInstance a2;
        if (a2.mapByOperation.get(a.getID()) != null) {
            return true;
        }
        return false;
    }

    @Override
    private double getAttributeValue() {
        AttributeModifier a;
        Iterator iterator;
        Iterator iterator2;
        ModifiableAttributeInstance a2;
        ModifiableAttributeInstance modifiableAttributeInstance = a2;
        double a3 = modifiableAttributeInstance.computeValue();
        Iterator iterator3 = iterator2 = modifiableAttributeInstance.func_180375_b(0).iterator();
        while (iterator3.hasNext()) {
            AttributeModifier a4 = (AttributeModifier)iterator2.next();
            a3 += a4.getAmount();
            iterator3 = iterator2;
        }
        double a5 = a3;
        Iterator iterator4 = iterator = a2.func_180375_b(1).iterator();
        while (iterator4.hasNext()) {
            a = (AttributeModifier)iterator.next();
            a5 += a3 * a.getAmount();
            iterator4 = iterator;
        }
        iterator = a2.func_180375_b(2).iterator();
        Iterator iterator5 = iterator;
        while (iterator5.hasNext()) {
            a = (AttributeModifier)iterator.next();
            a5 *= 1.0 + a.getAmount();
            iterator5 = iterator;
        }
        return a2.genericAttribute.clampValue(a5);
    }

    @Override
    public void applyModifier(AttributeModifier a) {
        ModifiableAttributeInstance a2;
        int a3;
        int n = a3 = 0;
        while (true) {
            if (n >= 3) break;
            Object v = a2.mapByUUID.get(a3);
            ((Set)v).remove(a);
            n = ++a3;
        }
        Set a22 = (Set)a2.mapByName.get(a.toString());
        if (a22 != null) {
            Set set = a22;
            set.remove(a);
            if (set.isEmpty()) {
                a2.mapByName.remove(a.toString());
            }
        }
        a2.mapByOperation.remove(a.getID());
        a2.flagForUpdate();
    }

    @Override
    public void removeModifier(AttributeModifier a) {
        ModifiableAttributeInstance a2;
        if (a2.getModifier(a.getID()) != null) {
            throw new IllegalArgumentException("Modifier is already applied on this attribute!");
        }
        Set a3 = (Set)a2.mapByName.get(a.toString());
        if (a3 == null) {
            a3 = Sets.newHashSet();
            a2.mapByName.put(a.toString(), a3);
        }
        ((Set)a2.mapByUUID.get(a.hashCode())).add(a);
        a3.add(a);
        a2.mapByOperation.put(a.getID(), a);
        a2.flagForUpdate();
    }

    @Override
    public AttributeModifier getModifier(UUID a) {
        ModifiableAttributeInstance a2;
        return (AttributeModifier)a2.mapByOperation.get(a);
    }

    @Override
    public Collection getModifiersByOperation(int a) {
        ModifiableAttributeInstance a2;
        return (Collection)a2.mapByUUID.get(a);
    }

    public double computeValue() {
        ModifiableAttributeInstance a;
        return a.baseValue;
    }

    public void flagForUpdate() {
        ModifiableAttributeInstance a;
        a.needsUpdate = true;
        a.attributeMap.func_180794_a(a);
    }

    @Override
    public Collection func_111122_c() {
        int a;
        HashSet a2 = Sets.newHashSet();
        int n = a = 0;
        while (true) {
            ModifiableAttributeInstance a3;
            if (n >= 3) break;
            a2.addAll(a3.getModifiersByOperation(a++));
            n = a;
        }
        return a2;
    }

    @Override
    public void removeAllModifiers() {
        ModifiableAttributeInstance a;
        Collection a2 = a.func_111122_c();
        if (a2 != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = Lists.newArrayList((Iterable)a2).iterator();
            while (iterator2.hasNext()) {
                AttributeModifier a3 = (AttributeModifier)iterator.next();
                iterator2 = iterator;
                a.applyModifier(a3);
            }
        }
    }

    @Override
    public void setBaseValue(double a) {
        ModifiableAttributeInstance a2;
        if (a != a2.computeValue()) {
            a2.baseValue = a;
            a2.flagForUpdate();
        }
    }

    @Override
    public IAttribute getAttribute() {
        ModifiableAttributeInstance a;
        return a.genericAttribute;
    }

    private Collection func_180375_b(int a) {
        IAttribute a2;
        ModifiableAttributeInstance a3;
        ModifiableAttributeInstance modifiableAttributeInstance = a3;
        HashSet a4 = Sets.newHashSet((Iterable)modifiableAttributeInstance.getModifiersByOperation(a));
        IAttribute iAttribute = a2 = modifiableAttributeInstance.genericAttribute.func_180372_d();
        while (iAttribute != null) {
            IAttributeInstance a5 = a3.attributeMap.getAttributeInstance(a2);
            if (a5 != null) {
                a4.addAll(a5.getModifiersByOperation(a));
            }
            iAttribute = a2.func_180372_d();
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    public ModifiableAttributeInstance(BaseAttributeMap baseAttributeMap, IAttribute iAttribute) {
        int a;
        void a2;
        void a3;
        ModifiableAttributeInstance a4;
        ModifiableAttributeInstance modifiableAttributeInstance = a4;
        ModifiableAttributeInstance modifiableAttributeInstance2 = a4;
        a4.mapByUUID = Maps.newHashMap();
        a4.mapByName = Maps.newHashMap();
        a4.mapByOperation = Maps.newHashMap();
        modifiableAttributeInstance2.needsUpdate = true;
        modifiableAttributeInstance2.attributeMap = a3;
        modifiableAttributeInstance.genericAttribute = a2;
        modifiableAttributeInstance.baseValue = a2.getDefaultValue();
        int n = a = 0;
        while (true) {
            if (n >= 3) break;
            a4.mapByUUID.put(a++, Sets.newHashSet());
            n = a;
        }
    }
}

