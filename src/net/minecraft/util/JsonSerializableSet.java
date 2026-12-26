/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ForwardingSet
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonPrimitive
 */
package net.minecraft.util;

import com.google.common.collect.ForwardingSet;
import com.google.common.collect.Sets;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.util.IJsonSerializable;

public class JsonSerializableSet
extends ForwardingSet
implements IJsonSerializable {
    private final Set underlyingSet = Sets.newHashSet();

    public JsonSerializableSet() {
        JsonSerializableSet a;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public JsonElement getSerializableElement() {
        JsonSerializableSet a;
        Iterator iterator;
        JsonArray a2 = new JsonArray();
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            void a3;
            String string = (String)iterator.next();
            iterator2 = iterator;
            a2.add((JsonElement)new JsonPrimitive((String)a3));
        }
        return a2;
    }

    @Override
    public void fromJson(JsonElement a) {
        if (a.isJsonArray()) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.getAsJsonArray().iterator();
            while (iterator2.hasNext()) {
                JsonSerializableSet a2;
                JsonElement a3 = (JsonElement)iterator.next();
                iterator2 = iterator;
                a2.add(a3.getAsString());
            }
        }
    }

    public Set delegate() {
        JsonSerializableSet a;
        return a.underlyingSet;
    }
}

