/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 */
package net.minecraft.util;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.IObjectIntIterable;
import net.minecraft.util.ObjectIntIdentityMap;
import net.minecraft.util.RegistrySimple;

public class RegistryNamespaced
extends RegistrySimple
implements IObjectIntIterable {
    public final Map inverseObjectRegistry;
    public final ObjectIntIdentityMap underlyingIntegerMap = new ObjectIntIdentityMap();

    public int getIDForObject(Object a) {
        RegistryNamespaced a2;
        return a2.underlyingIntegerMap.get(a);
    }

    /*
     * WARNING - void declaration
     */
    public void register(int n, Object object, Object object2) {
        void a;
        void a2;
        RegistryNamespaced a3;
        RegistryNamespaced registryNamespaced = a3;
        registryNamespaced.underlyingIntegerMap.put(a2, (int)a);
        registryNamespaced.putObject(object, a2);
    }

    @Override
    public boolean containsKey(Object a) {
        RegistryNamespaced a2;
        return super.containsKey(a);
    }

    @Override
    public Iterator iterator() {
        RegistryNamespaced a;
        return a.underlyingIntegerMap.iterator();
    }

    @Override
    public Object getObject(Object a) {
        RegistryNamespaced a2;
        return super.getObject(a);
    }

    public RegistryNamespaced() {
        RegistryNamespaced a;
        a.inverseObjectRegistry = ((BiMap)a.registryObjects).inverse();
    }

    public Object getNameForObject(Object a) {
        RegistryNamespaced a2;
        return a2.inverseObjectRegistry.get(a);
    }

    public Object getObjectById(int a) {
        RegistryNamespaced a2;
        return a2.underlyingIntegerMap.getByValue(a);
    }

    @Override
    public Map createUnderlyingMap() {
        return HashBiMap.create();
    }
}

