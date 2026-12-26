/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonDeserializationContext
 *  com.google.gson.JsonDeserializer
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSerializationContext
 *  com.google.gson.JsonSerializer
 */
package net.minecraft.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class ChatStyle$Serializer
implements JsonDeserializer,
JsonSerializer {
    public JsonElement serialize(ChatStyle a, Type a2, JsonSerializationContext a3) {
        JsonObject a4;
        if (a.getItalic()) {
            return null;
        }
        JsonObject a5 = new JsonObject();
        if (ChatStyle.access$100(a) != null) {
            a5.addProperty("bold", ChatStyle.access$100(a));
        }
        if (ChatStyle.access$400(a) != null) {
            a5.addProperty("italic", ChatStyle.access$400(a));
        }
        if (ChatStyle.access$300(a) != null) {
            a5.addProperty("underlined", ChatStyle.access$300(a));
        }
        if (ChatStyle.access$200(a) != null) {
            a5.addProperty("strikethrough", ChatStyle.access$200(a));
        }
        if (ChatStyle.access$000(a) != null) {
            a5.addProperty("obfuscated", ChatStyle.access$000(a));
        }
        if (ChatStyle.access$500(a) != null) {
            a5.add("color", a3.serialize((Object)ChatStyle.access$500(a)));
        }
        if (ChatStyle.access$600(a) != null) {
            a5.add("insertion", a3.serialize((Object)ChatStyle.access$600(a)));
        }
        if (ChatStyle.access$700(a) != null) {
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = a4;
            jsonObject2.addProperty("action", ChatStyle.access$700(a).getAction().getCanonicalName());
            jsonObject2.addProperty("value", ChatStyle.access$700(a).toString());
            a5.add("clickEvent", (JsonElement)a4);
        }
        if (ChatStyle.access$800(a) != null) {
            JsonObject jsonObject = a4 = new JsonObject();
            jsonObject.addProperty("action", ChatStyle.access$800(a).getAction().getCanonicalName());
            jsonObject.add("value", a3.serialize((Object)ChatStyle.access$800(a).getValue()));
            a5.add("hoverEvent", (JsonElement)a4);
        }
        return a5;
    }

    public ChatStyle deserialize(JsonElement a, Type a2, JsonDeserializationContext a3) throws JsonParseException {
        if (a.isJsonObject()) {
            Object a4;
            ClickEvent$Action a5;
            JsonPrimitive a6;
            JsonObject a7;
            ChatStyle a8 = new ChatStyle();
            JsonObject a9 = a.getAsJsonObject();
            if (a9 == null) {
                return null;
            }
            if (a9.has("bold")) {
                ChatStyle.access$002(a8, a9.get("bold").getAsBoolean());
            }
            if (a9.has("italic")) {
                ChatStyle.access$102(a8, a9.get("italic").getAsBoolean());
            }
            if (a9.has("underlined")) {
                ChatStyle.access$202(a8, a9.get("underlined").getAsBoolean());
            }
            if (a9.has("strikethrough")) {
                ChatStyle.access$402(a8, a9.get("strikethrough").getAsBoolean());
            }
            if (a9.has("obfuscated")) {
                ChatStyle.access$302(a8, a9.get("obfuscated").getAsBoolean());
            }
            if (a9.has("color")) {
                ChatStyle.access$502(a8, (EnumChatFormatting)((Object)a3.deserialize(a9.get("color"), EnumChatFormatting.class)));
            }
            if (a9.has("insertion")) {
                ChatStyle.access$602(a8, a9.get("insertion").getAsString());
            }
            if (a9.has("clickEvent") && (a7 = a9.getAsJsonObject("clickEvent")) != null) {
                String a10;
                a6 = a7.getAsJsonPrimitive("action");
                a5 = a6 == null ? null : ClickEvent$Action.getValueByCanonicalName(a6.getAsString());
                a4 = a7.getAsJsonPrimitive("value");
                String string = a10 = a4 == null ? null : a4.getAsString();
                if (a5 != null && a10 != null && a5.shouldAllowInChat()) {
                    ChatStyle.access$702(a8, new ClickEvent(a5, a10));
                }
            }
            if (a9.has("hoverEvent") && (a7 = a9.getAsJsonObject("hoverEvent")) != null) {
                a6 = a7.getAsJsonPrimitive("action");
                a5 = a6 == null ? null : HoverEvent$Action.getValueByCanonicalName(a6.getAsString());
                a4 = (IChatComponent)a3.deserialize(a7.get("value"), IChatComponent.class);
                if (a5 != null && a4 != null && ((HoverEvent$Action)((Object)a5)).shouldAllowInChat()) {
                    ChatStyle.access$802(a8, new HoverEvent((HoverEvent$Action)((Object)a5), (IChatComponent)a4));
                }
            }
            return a8;
        }
        return null;
    }

    public ChatStyle$Serializer() {
        ChatStyle$Serializer a;
    }
}

