/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.entity.ai.attributes;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.ModifiableAttributeInstance;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.server.management.LowerStringMap;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ServersideAttributeMap
extends BaseAttributeMap {
    public final Map descriptionToAttributeInstanceMap;
    private final Set attributeInstanceSet = Sets.newHashSet();

    @Override
    public IAttributeInstance registerAttribute(IAttribute a) {
        ServersideAttributeMap a2;
        IAttributeInstance a3 = super.registerAttribute(a);
        if (a instanceof RangedAttribute && ((RangedAttribute)a).getDescription() != null) {
            a2.descriptionToAttributeInstanceMap.put(((RangedAttribute)a).getDescription(), a3);
        }
        return a3;
    }

    public Set getAttributeInstanceSet() {
        ServersideAttributeMap a;
        return a.attributeInstanceSet;
    }

    @Override
    public void func_180794_a(IAttributeInstance a) {
        ServersideAttributeMap a2;
        if (a.getAttribute().getShouldWatch()) {
            a2.attributeInstanceSet.add(a);
        }
        for (IAttribute a3 : a2.attributeInstanceSet.get(a.getAttribute())) {
            IAttributeInstance a4 = a2.getAttributeInstance(a3);
            if (a4 == null) continue;
            ((ModifiableAttributeInstance)a4).flagForUpdate();
        }
    }

    @Override
    public IAttributeInstance getAttributeInstance(IAttribute a) {
        ServersideAttributeMap a2;
        return new ModifiableAttributeInstance(a2, a);
    }

    public ServersideAttributeMap() {
        ServersideAttributeMap a;
        ServersideAttributeMap serversideAttributeMap = a;
        serversideAttributeMap.descriptionToAttributeInstanceMap = new LowerStringMap();
    }

    public Collection getWatchedAttributes() {
        ServersideAttributeMap a;
        HashSet a2 = Sets.newHashSet();
        for (IAttributeInstance a3 : a.getAllAttributes()) {
            if (!a3.getAttribute().getShouldWatch()) continue;
            a2.add(a3);
        }
        return a2;
    }

    @Override
    public ModifiableAttributeInstance getAttributeInstanceByName(String a) {
        ServersideAttributeMap a2;
        IAttributeInstance a3 = super.getAttributeInstanceByName(a);
        if (a3 == null) {
            a3 = (IAttributeInstance)a2.descriptionToAttributeInstanceMap.get(a);
        }
        return (ModifiableAttributeInstance)a3;
    }

    @Override
    public ModifiableAttributeInstance getAttributeInstance(IAttribute a) {
        ServersideAttributeMap a2;
        return (ModifiableAttributeInstance)super.getAttributeInstance(a);
    }
}

