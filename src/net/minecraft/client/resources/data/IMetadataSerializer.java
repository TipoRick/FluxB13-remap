/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.TypeAdapterFactory
 */
package net.minecraft.client.resources.data;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapterFactory;
import java.lang.reflect.Type;
import net.minecraft.client.resources.data.IMetadataSectionSerializer;
import net.minecraft.client.resources.data.IMetadataSerializer$1;
import net.minecraft.client.resources.data.IMetadataSerializer$Registration;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.ChatStyle$Serializer;
import net.minecraft.util.EnumTypeAdapterFactory;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;

public class IMetadataSerializer {
    private final IRegistry metadataSectionSerializerRegistry;
    private Gson gson;
    private final GsonBuilder gsonBuilder;

    public IMetadataSerializer$1 method1856(String a, JsonObject a2) {
        IMetadataSerializer a3;
        if (a == null) {
            throw new IllegalArgumentException("Metadata section name cannot be null");
        }
        if (!a2.has(a)) {
            return null;
        }
        if (!a2.get(a).isJsonObject()) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Invalid metadata for '").append(a).append("' - expected object, found ").append(a2.get(a)).toString());
        }
        IMetadataSerializer$Registration a4 = (IMetadataSerializer$Registration)a3.metadataSectionSerializerRegistry.getObject(a);
        if (a4 == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Don't know how to handle metadata section '").append(a).append("'").toString());
        }
        return (IMetadataSerializer$1)a3.getGson().fromJson((JsonElement)a2.getAsJsonObject(a), a4.field_110500_b);
    }

    public void registerMetadataSectionType(IMetadataSectionSerializer a, Class a2) {
        IMetadataSerializer a3;
        IMetadataSerializer iMetadataSerializer = a3;
        iMetadataSerializer.metadataSectionSerializerRegistry.putObject(a.getSectionName(), new IMetadataSerializer$Registration(a3, a, a2, null));
        iMetadataSerializer.gsonBuilder.registerTypeAdapter((Type)a2, (Object)a);
        a3.gson = null;
    }

    public IMetadataSerializer() {
        IChatComponent$Serializer iChatComponent$Serializer;
        RegistrySimple registrySimple;
        IMetadataSerializer a;
        IMetadataSerializer iMetadataSerializer = a;
        IMetadataSerializer iMetadataSerializer2 = a;
        registrySimple.<clinit>();
        iMetadataSerializer.metadataSectionSerializerRegistry = registrySimple;
        IMetadataSerializer iMetadataSerializer3 = a;
        iMetadataSerializer2.gsonBuilder = new GsonBuilder();
        GsonBuilder gsonBuilder = iMetadataSerializer.gsonBuilder;
        iChatComponent$Serializer.<clinit>();
        gsonBuilder.registerTypeHierarchyAdapter(IChatComponent.class, (Object)iChatComponent$Serializer);
        a.gsonBuilder.registerTypeHierarchyAdapter(ChatStyle.class, (Object)new ChatStyle$Serializer());
        a.gsonBuilder.registerTypeAdapterFactory((TypeAdapterFactory)new EnumTypeAdapterFactory());
    }

    public static String method1857(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ (2 ^ 5) << 1;
        int cfr_ignored_0 = 5 << 4 ^ (2 << 2 ^ 1);
        int n5 = 4 << 3;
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

    private Gson getGson() {
        IMetadataSerializer a;
        if (a.gson == null) {
            a.gson = a.gsonBuilder.create();
        }
        return a.gson;
    }
}

