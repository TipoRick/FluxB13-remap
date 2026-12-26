/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package net.minecraft.client.renderer.block.model;

import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Deserializer;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$MissingVariantException;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant$Deserializer;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variants;

public class ModelBlockDefinition {
    public static final Gson GSON = new GsonBuilder().registerTypeAdapter(ModelBlockDefinition.class, (Object)new ModelBlockDefinition$Deserializer()).registerTypeAdapter(Variant.class, (Object)new ModelBlockDefinition$Variant$Deserializer()).create();
    private final Map mapVariants = Maps.newHashMap();

    public boolean equals(Object a) {
        ModelBlockDefinition a2;
        if (a2 == a) {
            return true;
        }
        if (a instanceof ModelBlockDefinition) {
            ModelBlockDefinition a3 = (ModelBlockDefinition)a;
            return a2.mapVariants.equals(a3.mapVariants);
        }
        return false;
    }

    public ModelBlockDefinition(List list) {
        Iterator iterator;
        ModelBlockDefinition a;
        Iterator iterator2 = iterator = list.iterator();
        while (iterator2.hasNext()) {
            ModelBlockDefinition a2 = (ModelBlockDefinition)iterator.next();
            iterator2 = iterator;
            a.mapVariants.putAll(a2.mapVariants);
        }
    }

    public ModelBlockDefinition$Variants getVariants(String a) {
        ModelBlockDefinition a2;
        ModelBlockDefinition$Variants a3 = (ModelBlockDefinition$Variants)a2.mapVariants.get(a);
        if (a3 == null) {
            throw new ModelBlockDefinition$MissingVariantException(a2);
        }
        return a3;
    }

    public int hashCode() {
        ModelBlockDefinition a;
        return a.mapVariants.hashCode();
    }

    public ModelBlockDefinition(Collection collection) {
        Iterator iterator;
        ModelBlockDefinition a;
        Iterator iterator2 = iterator = collection.iterator();
        while (iterator2.hasNext()) {
            ModelBlockDefinition$Variants a2 = (ModelBlockDefinition$Variants)iterator.next();
            iterator2 = iterator;
            a.mapVariants.put(ModelBlockDefinition$Variants.access$000(a2), a2);
        }
    }

    public static ModelBlockDefinition parseFromReader(Reader a) {
        return (ModelBlockDefinition)GSON.fromJson(a, ModelBlockDefinition.class);
    }
}

