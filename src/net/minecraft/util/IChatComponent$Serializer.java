/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 *  com.google.gson.TypeAdapterFactory
 */
package net.minecraft.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.TypeAdapterFactory;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.ChatComponentScore;
import net.minecraft.util.ChatComponentSelector;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.ChatStyle$Serializer;
import net.minecraft.util.EnumTypeAdapterFactory;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.JsonUtils;

public class IChatComponent$Serializer
implements JsonDeserializer,
JsonSerializer {
    private static final Gson GSON;

    private void serializeChatStyle(ChatStyle a, JsonObject a2, JsonSerializationContext a3) {
        JsonElement a4 = a3.serialize((Object)a);
        if (a4.isJsonObject()) {
            Iterator iterator;
            Iterator iterator2 = iterator = ((JsonObject)a4).entrySet().iterator();
            while (iterator2.hasNext()) {
                Map.Entry a5 = (Map.Entry)iterator.next();
                a2.add((String)a5.getKey(), (JsonElement)a5.getValue());
                iterator2 = iterator;
            }
        }
    }

    public static String componentToJson(IChatComponent a) {
        return GSON.toJson((Object)a);
    }

    public static IChatComponent$Serializer() {
        IChatComponent$Serializer iChatComponent$Serializer;
        GsonBuilder a = new GsonBuilder();
        iChatComponent$Serializer.<clinit>();
        a.registerTypeHierarchyAdapter(IChatComponent.class, (Object)iChatComponent$Serializer);
        a.registerTypeHierarchyAdapter(ChatStyle.class, (Object)new ChatStyle$Serializer());
        a.registerTypeAdapterFactory((TypeAdapterFactory)new EnumTypeAdapterFactory());
        GSON = a.create();
    }

    public static IChatComponent jsonToComponent(String a) {
        return (IChatComponent)GSON.fromJson(a, IChatComponent.class);
    }

    public IChatComponent deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        String a4;
        JsonObject jsonObject;
        ChatComponentStyle a52;
        IChatComponent$Serializer a6;
        if (a.isJsonPrimitive()) {
            return new ChatComponentText(a.getAsString());
        }
        if (!a.isJsonObject()) {
            if (a.isJsonArray()) {
                JsonArray a7 = a.getAsJsonArray();
                Object a52 = null;
                Iterator iterator = a7.iterator();
                while (iterator.hasNext()) {
                    JsonElement a8;
                    JsonElement jsonElement = a8 = (JsonElement)iterator.next();
                    Object a9 = a6.deserialize(jsonElement, jsonElement.getClass(), a3);
                    if (a52 == null) {
                        a52 = a9;
                        continue;
                    }
                    a52.appendSibling((IChatComponent)a9);
                }
                return a52;
            }
            throw new JsonParseException(new StringBuilder().insert(0, "Don't know how to turn ").append(a.toString()).append(" into a GuiComponent").toString());
        }
        JsonObject a10 = a.getAsJsonObject();
        if (a10.has("text")) {
            a52 = new ChatComponentText(a10.get("text").getAsString());
            jsonObject = a10;
        } else {
            if (a10.has("translate")) {
                JsonObject jsonObject2 = a10;
                a4 = jsonObject2.get("translate").getAsString();
                if (jsonObject2.has("with")) {
                    int a11;
                    JsonArray a12 = a10.getAsJsonArray("with");
                    Object[] a13 = new Object[a12.size()];
                    int n = a11 = 0;
                    while (n < a13.length) {
                        ChatComponentText a14;
                        int n2 = a11;
                        a13[n2] = a6.deserialize(a12.get(n2), a2, a3);
                        if (a13[a11] instanceof ChatComponentText && (a14 = (ChatComponentText)a13[a11]).getChatStyle().getItalic() && a14.getSiblings().isEmpty()) {
                            a13[a11] = a14.toString();
                        }
                        n = ++a11;
                    }
                    a52 = new ChatComponentTranslation(a4, a13);
                } else {
                    a52 = new ChatComponentTranslation(a4, new Object[0]);
                }
            } else if (a10.has("score")) {
                a4 = a10.getAsJsonObject("score");
                if (!a4.has("name") || !a4.has("objective")) {
                    throw new JsonParseException("A score component needs a least a name and an objective");
                }
                a52 = new ChatComponentScore(JsonUtils.getString((JsonObject)a4, "name"), JsonUtils.getString((JsonObject)a4, "objective"));
                if (a4.has("value")) {
                    ((ChatComponentScore)a52).setValue(JsonUtils.getString((JsonObject)a4, "value"));
                }
            } else {
                if (!a10.has("selector")) {
                    throw new JsonParseException(new StringBuilder().insert(0, "Don't know how to turn ").append(a.toString()).append(" into a GuiComponent").toString());
                }
                a52 = new ChatComponentSelector(JsonUtils.getString(a10, "selector"));
            }
            jsonObject = a10;
        }
        if (jsonObject.has("extra")) {
            int a15;
            a4 = a10.getAsJsonArray("extra");
            if (a4.size() <= 0) {
                throw new JsonParseException("Unexpected empty array of components");
            }
            int n = a15 = 0;
            while (n < a4.size()) {
                JsonElement jsonElement = a4.get(a15);
                a52.appendSibling((IChatComponent)a6.deserialize(jsonElement, a2, a3));
                n = ++a15;
            }
        }
        a52.setChatStyle((ChatStyle)a3.deserialize(a, ChatStyle.class));
        return a52;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     */
    public JsonElement serialize(IChatComponent a, Type a2, JsonSerializationContext a3) {
        JsonObject a4;
        Object[] objectArray;
        Object a5;
        IChatComponent$Serializer a6;
        if (a instanceof ChatComponentText && a.getChatStyle().getItalic() && a.getSiblings().isEmpty()) {
            return new JsonPrimitive(((ChatComponentText)a).toString());
        }
        JsonObject a7 = new JsonObject();
        if (!a.getChatStyle().getItalic()) {
            a6.serializeChatStyle(a.getChatStyle(), a7, a3);
        }
        if (!a.getSiblings().isEmpty()) {
            Iterator iterator;
            a5 = new JsonArray();
            Iterator iterator2 = iterator = a.getSiblings().iterator();
            while (iterator2.hasNext()) {
                void a8;
                objectArray = (Object[])iterator.next();
                iterator2 = iterator;
                void v1 = a8;
                a5.add(a6.serialize((IChatComponent)v1, v1.getClass(), a3));
            }
            a7.add("extra", (JsonElement)a5);
        }
        if (a instanceof ChatComponentText) {
            a7.addProperty("text", ((ChatComponentText)a).toString());
            return a7;
        }
        if (a instanceof ChatComponentTranslation) {
            Object object = a5 = (ChatComponentTranslation)a;
            a7.addProperty("translate", ((ChatComponentTranslation)object).toString());
            if (((ChatComponentTranslation)object).getFormatArgs() != null && ((ChatComponentTranslation)a5).getFormatArgs().length > 0) {
                int n;
                a4 = new JsonArray();
                objectArray = ((ChatComponentTranslation)a5).getFormatArgs();
                int n2 = objectArray.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    Object a9 = objectArray[n];
                    JsonObject jsonObject = a4;
                    if (a9 instanceof IChatComponent) {
                        jsonObject.add(a6.serialize((IChatComponent)a9, a9.getClass(), a3));
                    } else {
                        jsonObject.add((JsonElement)new JsonPrimitive(String.valueOf(a9)));
                    }
                    n3 = ++n;
                }
                a7.add("with", (JsonElement)a4);
            }
        } else {
            IChatComponent iChatComponent = a;
            if (a instanceof ChatComponentScore) {
                a5 = (ChatComponentScore)iChatComponent;
                a4 = new JsonObject();
                JsonObject jsonObject = a7;
                JsonObject jsonObject2 = a4;
                a4.addProperty("name", ((ChatComponentScore)a5).getUnformattedTextForChat());
                jsonObject2.addProperty("objective", ((ChatComponentScore)a5).getObjective());
                jsonObject2.addProperty("value", ((ChatComponentScore)a5).toString());
                jsonObject.add("score", (JsonElement)a4);
                return jsonObject;
            }
            if (!(iChatComponent instanceof ChatComponentSelector)) {
                throw new IllegalArgumentException(new StringBuilder().insert(0, "Don't know how to serialize ").append(a).append(" as a GuiComponent").toString());
            }
            a5 = (ChatComponentSelector)a;
            a7.addProperty("selector", ((ChatComponentSelector)a5).getSelector());
        }
        return a7;
    }
}

