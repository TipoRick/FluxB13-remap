/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 *  org.lwjgl.opengl.GL14
 */
package net.minecraft.client.util;

import com.google.gson.JsonObject;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.JsonUtils;
import org.lwjgl.opengl.GL14;

public class JsonBlendingMode {
    private static JsonBlendingMode field_148118_a = null;
    private final boolean field_148113_g;
    private final int field_148116_b;
    private final int field_148117_c;
    private final int field_148114_d;
    private final int field_148115_e;
    private final int field_148112_f;
    private final boolean field_148119_h;

    public boolean equals(Object a) {
        JsonBlendingMode a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof JsonBlendingMode)) {
            return false;
        }
        JsonBlendingMode a3 = (JsonBlendingMode)a;
        if (a2.field_148116_b != a3.field_148116_b) {
            return false;
        }
        if (a2.field_148117_c != a3.field_148117_c) {
            return false;
        }
        if (a2.field_148115_e != a3.field_148115_e) {
            return false;
        }
        if (a2.field_148119_h != a3.field_148119_h) {
            return false;
        }
        if (a2.field_148113_g != a3.field_148113_g) {
            return false;
        }
        if (a2.field_148112_f != a3.field_148112_f) {
            return false;
        }
        if (a2.field_148114_d == a3.field_148114_d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        JsonBlendingMode a;
        int a2 = a.field_148114_d;
        a2 = 31 * a2 + a.field_148112_f;
        a2 = 31 * a2 + a.field_148115_e;
        a2 = 31 * a2 + a.field_148117_c;
        a2 = 31 * a2 + a.field_148116_b;
        a2 = 31 * a2 + (a.field_148113_g ? 1 : 0);
        a2 = 31 * a2 + (a.field_148119_h ? 1 : 0);
        return a2;
    }

    public JsonBlendingMode(int a, int a2, int a3) {
        JsonBlendingMode a4;
        int n = a;
        a4(false, false, n, a2, n, a2, a3);
    }

    public JsonBlendingMode(int a, int a2, int a3, int a4, int a5) {
        a6(true, false, a, a2, a3, a4, a5);
        JsonBlendingMode a6;
    }

    public JsonBlendingMode() {
        a(0 != 0, 1 != 0, 1, 0, 1, 0, 32774);
        JsonBlendingMode a;
    }

    public void func_148109_a() {
        JsonBlendingMode a;
        if (!a.equals(field_148118_a)) {
            if (field_148118_a == null || a.field_148119_h != field_148118_a.func_148111_b()) {
                field_148118_a = a;
                if (JsonBlendingMode.field_148118_a.field_148119_h) {
                    GlStateManager.<clinit>();
                    return;
                }
                GlStateManager.enableFog();
            }
            JsonBlendingMode jsonBlendingMode = a;
            GL14.glBlendEquation((int)jsonBlendingMode.field_148116_b);
            if (jsonBlendingMode.field_148113_g) {
                JsonBlendingMode jsonBlendingMode2 = a;
                JsonBlendingMode jsonBlendingMode3 = a;
                GlStateManager.tryBlendFuncSeparate(jsonBlendingMode2.field_148114_d, jsonBlendingMode2.field_148115_e, jsonBlendingMode3.field_148112_f, jsonBlendingMode3.field_148117_c);
                return;
            }
            JsonBlendingMode jsonBlendingMode4 = a;
            GlStateManager.blendFunc(jsonBlendingMode4.field_148114_d, jsonBlendingMode4.field_148115_e);
        }
    }

    public static JsonBlendingMode func_148110_a(JsonObject a) {
        JsonBlendingMode jsonBlendingMode;
        if (a == null) {
            return new JsonBlendingMode();
        }
        int a2 = 32774;
        int a3 = 1;
        int a4 = 0;
        int a5 = 1;
        int a6 = 0;
        boolean a7 = true;
        boolean a8 = false;
        if (JsonUtils.isJsonArray(a, "func") && (a2 = JsonBlendingMode.func_148107_b(a.get("func").getAsString())) != 32774) {
            a7 = false;
        }
        if (JsonUtils.isJsonArray(a, "srcrgb")) {
            a3 = JsonBlendingMode.func_148108_a(a.get("srcrgb").getAsString());
            if (a3 != 1) {
                a7 = false;
            }
        }
        if (JsonUtils.isJsonArray(a, "dstrgb") && (a4 = JsonBlendingMode.func_148108_a(a.get("dstrgb").getAsString())) != 0) {
            a7 = false;
        }
        if (JsonUtils.isJsonArray(a, "srcalpha")) {
            a5 = JsonBlendingMode.func_148108_a(a.get("srcalpha").getAsString());
            if (a5 != 1) {
                a7 = false;
            }
            a8 = true;
        }
        if (JsonUtils.isJsonArray(a, "dstalpha")) {
            a6 = JsonBlendingMode.func_148108_a(a.get("dstalpha").getAsString());
            if (a6 != 0) {
                a7 = false;
            }
            a8 = true;
        }
        if (a7) {
            return new JsonBlendingMode();
        }
        if (a8) {
            jsonBlendingMode = new JsonBlendingMode(a3, a4, a5, a6, a2);
            return jsonBlendingMode;
        }
        jsonBlendingMode = new JsonBlendingMode(a3, a4, a2);
        return jsonBlendingMode;
    }

    private static int func_148108_a(String a) {
        String a2 = a.trim().toLowerCase();
        a2 = a2.replaceAll("_", "");
        a2 = a2.replaceAll("one", "1");
        a2 = a2.replaceAll("zero", "0");
        if ((a2 = a2.replaceAll("minus", "-")).equals("0")) {
            return 0;
        }
        if (a2.equals("1")) {
            return 1;
        }
        if (a2.equals("srccolor")) {
            return 768;
        }
        if (a2.equals("1-srccolor")) {
            return 769;
        }
        if (a2.equals("dstcolor")) {
            return 774;
        }
        if (a2.equals("1-dstcolor")) {
            return 775;
        }
        if (a2.equals("srcalpha")) {
            return 770;
        }
        if (a2.equals("1-srcalpha")) {
            return 771;
        }
        if (a2.equals("dstalpha")) {
            return 772;
        }
        if (a2.equals("1-dstalpha")) {
            return 773;
        }
        return -1;
    }

    public boolean func_148111_b() {
        JsonBlendingMode a;
        return a.field_148119_h;
    }

    /*
     * WARNING - void declaration
     */
    private JsonBlendingMode(boolean bl, boolean bl2, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        JsonBlendingMode a7;
        JsonBlendingMode jsonBlendingMode = a7;
        JsonBlendingMode jsonBlendingMode2 = a7;
        JsonBlendingMode jsonBlendingMode3 = a7;
        a7.field_148113_g = a6;
        jsonBlendingMode3.field_148114_d = a5;
        jsonBlendingMode3.field_148115_e = a4;
        jsonBlendingMode2.field_148112_f = a3;
        jsonBlendingMode2.field_148117_c = a2;
        jsonBlendingMode.field_148119_h = a;
        jsonBlendingMode.field_148116_b = n5;
    }

    private static int func_148107_b(String a) {
        String a2 = a.trim().toLowerCase();
        if (a2.equals("add")) {
            return 32774;
        }
        if (a2.equals("subtract")) {
            return 32778;
        }
        if (a2.equals("reversesubtract")) {
            return 32779;
        }
        if (a2.equals("reverse_subtract")) {
            return 32779;
        }
        if (a2.equals("min")) {
            return 32775;
        }
        if (a2.equals("max")) {
            return 32776;
        }
        return 32774;
    }
}

