/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonPrimitive
 *  com.google.gson.JsonSyntaxException
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.util;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import org.apache.commons.lang3.StringUtils;

public class JsonUtils {
    public static JsonObject getJsonObject(JsonElement a, String a2) {
        if (a.isJsonObject()) {
            return a.getAsJsonObject();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a JsonObject, was ").append(JsonUtils.toString(a)).toString());
    }

    public static boolean isString(JsonObject a, String a2) {
        if (!JsonUtils.isJsonPrimitive(a, a2)) {
            return false;
        }
        return a.get(a2).isJsonArray();
    }

    public static boolean isString(JsonElement a) {
        if (!a.isJsonPrimitive()) {
            return false;
        }
        return a.getAsJsonPrimitive().isString();
    }

    public static String getString(JsonObject a, String a2, String a3) {
        if (a.has(a2)) {
            return JsonUtils.getString(a.get(a2), a2);
        }
        return a3;
    }

    public static int getInt(JsonElement a, String a2) {
        if (a.isJsonPrimitive() && a.getAsJsonPrimitive().isNumber()) {
            return a.getAsInt();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a Int, was ").append(JsonUtils.toString(a)).toString());
    }

    public static float getFloat(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getFloat(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a Float").toString());
    }

    public static JsonArray getJsonArray(JsonObject a, String a2, JsonArray a3) {
        if (a.has(a2)) {
            return JsonUtils.getJsonArray(a.get(a2), a2);
        }
        return a3;
    }

    public static String method2118(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 3;
        int cfr_ignored_0 = 5 << 3 ^ (3 ^ 5);
        int n5 = 3 << 3 ^ (2 ^ 5);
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

    public static boolean isBoolean(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getBoolean(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a Boolean").toString());
    }

    public static boolean getBoolean(JsonElement a, String a2) {
        if (a.isJsonPrimitive()) {
            return a.getAsBoolean();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a Boolean, was ").append(JsonUtils.toString(a)).toString());
    }

    public static JsonArray getJsonArray(JsonElement a, String a2) {
        if (a.isJsonArray()) {
            return a.getAsJsonArray();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a JsonArray, was ").append(JsonUtils.toString(a)).toString());
    }

    public static JsonObject getJsonObject(JsonObject a, String a2, JsonObject a3) {
        if (a.has(a2)) {
            return JsonUtils.getJsonObject(a.get(a2), a2);
        }
        return a3;
    }

    public static float getFloat(JsonElement a, String a2) {
        if (a.isJsonPrimitive() && a.getAsJsonPrimitive().isNumber()) {
            return a.getAsFloat();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a Float, was ").append(JsonUtils.toString(a)).toString());
    }

    public static String getString(JsonElement a, String a2) {
        if (a.isJsonPrimitive()) {
            return a.getAsString();
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Expected ").append(a2).append(" to be a string, was ").append(JsonUtils.toString(a)).toString());
    }

    public static JsonArray getJsonArray(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getJsonArray(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a JsonArray").toString());
    }

    public static int getInt(JsonObject a, String a2, int a3) {
        if (a.has(a2)) {
            return JsonUtils.getInt(a.get(a2), a2);
        }
        return a3;
    }

    public static boolean isJsonArray(JsonObject a, String a2) {
        if (!JsonUtils.getBoolean(a, a2)) {
            return false;
        }
        return a.getAsJsonPrimitive(a2).isString();
    }

    public static boolean isJsonPrimitive(JsonObject a, String a2) {
        if (a == null) {
            return false;
        }
        if (a.get(a2) != null) {
            return true;
        }
        return false;
    }

    public static boolean getBoolean(JsonObject a, String a2, boolean a3) {
        if (a.has(a2)) {
            return JsonUtils.getBoolean(a.get(a2), a2);
        }
        return a3;
    }

    public static float getFloat(JsonObject a, String a2, float a3) {
        if (a.has(a2)) {
            return JsonUtils.getFloat(a.get(a2), a2);
        }
        return a3;
    }

    public static boolean hasField(JsonObject a, String a2) {
        if (!JsonUtils.getBoolean(a, a2)) {
            return false;
        }
        return a.getAsJsonPrimitive(a2).isBoolean();
    }

    public JsonUtils() {
        JsonUtils a;
    }

    public static JsonObject getJsonObject(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getJsonObject(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a JsonObject").toString());
    }

    public static String getString(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getString(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a string").toString());
    }

    public static String toString(JsonElement a) {
        JsonElement jsonElement = a;
        String a2 = StringUtils.abbreviateMiddle((String)String.valueOf(jsonElement), (String)"...", (int)10);
        if (jsonElement == null) {
            return "null (missing)";
        }
        if (a.isJsonNull()) {
            return "null (json)";
        }
        if (a.isJsonArray()) {
            return new StringBuilder().insert(0, "an array (").append(a2).append(")").toString();
        }
        if (a.isJsonObject()) {
            return new StringBuilder().insert(0, "an object (").append(a2).append(")").toString();
        }
        if (a.isJsonPrimitive()) {
            JsonPrimitive a3 = a.getAsJsonPrimitive();
            if (a3.isNumber()) {
                return new StringBuilder().insert(0, "a number (").append(a2).append(")").toString();
            }
            if (a3.isBoolean()) {
                return new StringBuilder().insert(0, "a boolean (").append(a2).append(")").toString();
            }
        }
        return a2;
    }

    public static int getInt(JsonObject a, String a2) {
        if (a.has(a2)) {
            return JsonUtils.getInt(a.get(a2), a2);
        }
        throw new JsonSyntaxException(new StringBuilder().insert(0, "Missing ").append(a2).append(", expected to find a Int").toString());
    }

    public static boolean getBoolean(JsonObject a, String a2) {
        if (!JsonUtils.isJsonPrimitive(a, a2)) {
            return false;
        }
        return a.get(a2).isJsonPrimitive();
    }
}

