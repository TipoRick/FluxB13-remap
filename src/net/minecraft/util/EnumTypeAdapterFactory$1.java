/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.TypeAdapter
 *  com.google.gson.stream.JsonReader
 *  com.google.gson.stream.JsonToken
 *  com.google.gson.stream.JsonWriter
 */
package net.minecraft.util;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.Map;
import net.minecraft.util.EnumTypeAdapterFactory;

public class EnumTypeAdapterFactory$1
extends TypeAdapter {
    public final EnumTypeAdapterFactory field_151230_b;
    public final Map field_151231_a;

    public void write(JsonWriter a, Object a2) throws IOException {
        EnumTypeAdapterFactory$1 a3;
        if (a2 == null) {
            a.nullValue();
            return;
        }
        a.value(EnumTypeAdapterFactory.access$000(a3.field_151230_b, a2));
    }

    public Object read(JsonReader a) throws IOException {
        EnumTypeAdapterFactory$1 a2;
        if (a.peek() == JsonToken.NULL) {
            a.nextNull();
            return null;
        }
        return a2.field_151231_a.get(a.nextString());
    }

    /*
     * WARNING - void declaration
     */
    public EnumTypeAdapterFactory$1(EnumTypeAdapterFactory enumTypeAdapterFactory, Map map) {
        EnumTypeAdapterFactory$1 a;
        void a2;
        a.field_151230_b = a2;
        a.field_151231_a = map;
    }
}

