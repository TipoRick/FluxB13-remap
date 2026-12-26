/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 */
package net.minecraft.client.stream;

import com.google.common.base.Objects;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import java.util.Map;

public class Metadata {
    private String name;
    private Map payload;
    private final String description;
    private static final Gson field_152811_a = new Gson();

    public String func_152809_a() {
        Metadata a;
        if (a.name == null) {
            return a.description;
        }
        return a.name;
    }

    /*
     * WARNING - void declaration
     */
    public Metadata(String string, String string2) {
        void a;
        Metadata a2;
        Metadata metadata = a2;
        metadata.description = a;
        metadata.name = string2;
    }

    public String func_152806_b() {
        Metadata a;
        return a.description;
    }

    public Metadata(String a) {
        a.name = a;
    }

    public void func_152808_a(String a, String a2) {
        Metadata a3;
        if (a3.payload == null) {
            a3.payload = Maps.newHashMap();
        }
        if (a3.payload.size() > 50) {
            throw new IllegalArgumentException("Metadata payload is full, cannot add more to it!");
        }
        if (a == null) {
            throw new IllegalArgumentException("Metadata payload key cannot be null!");
        }
        if (a.length() > 255) {
            throw new IllegalArgumentException("Metadata payload key is too long!");
        }
        if (a2 == null) {
            throw new IllegalArgumentException("Metadata payload value cannot be null!");
        }
        if (a2.length() > 255) {
            throw new IllegalArgumentException("Metadata payload value is too long!");
        }
        a3.payload.put(a, a2);
    }

    public String func_152810_c() {
        Metadata a;
        return Objects.toStringHelper((Object)a).add("name", (Object)a.description).add("description", (Object)a.name).add("data", (Object)a.toString()).toString();
    }

    public void func_152807_a(String a) {
        Metadata a2;
        a2(a, null);
    }

    public String toString() {
        Metadata a;
        if (a.payload != null && !a.payload.isEmpty()) {
            return field_152811_a.toJson((Object)a.payload);
        }
        return null;
    }
}

