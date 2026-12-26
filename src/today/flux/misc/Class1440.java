/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonArray
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 */
package today.flux.misc;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1075;
import today.flux.misc.Class1199;
import today.flux.misc.Class1967;
import today.flux.misc.Class202;
import today.flux.utility.SystemInfo;

public class Class1440 {
    public static final String text;
    public static final String text2;
    public static final String text3;
    public static final String text4;
    public static final String text5;
    public static final String text6;
    public static final String text7;
    public static final String text8;
    public static final String text9;
    public static final String text10;
    public static final String text11;
    public static final String text12;
    public static final String text13;
    public static final String text14;
    public static final String text15;
    public static final String text16;
    public static final String text17;
    public static final String text18;
    public static final String text19;
    public static final String text20;
    public static final String text21;
    public static final String text22;
    private static JsonParser jsonParser;

    /*
     * Unable to fully structure code
     */
    public static Class202 method1017(JsonObject a) {
        a = Class1967.method1836(a, "type");
        if (!SystemInfo.method2598(a, "PlayerItem")) {
            throw new JsonParseException(new StringBuilder().insert(0, "Unknown model type: ").append(a).toString());
        }
        v0 = a;
        a = Class1967.method1835(v0.get("textureSize"), 2);
        Class1440.method1019(a, "Missing texture size");
        a = new Dimension(a[0], a[1]);
        a = Class1967.method1831(v0, "usePlayerTexture", false);
        a = (JsonArray)v0.get("models");
        Class1440.method1019(a, "Missing elements");
        a = new HashMap<String, JsonObject>();
        a = new ArrayList<Class1199>();
        new ArrayList<E>();
        var8_8 = false;
        v1 = a;
        while (v1 < a.size()) {
            block8: {
                block6: {
                    block7: {
                        a = (JsonObject)a.get((int)a);
                        a = Class1967.method1836(a, "baseId");
                        if (a == null) break block6;
                        a = (JsonObject)a.get(a);
                        if (a != null) break block7;
                        SystemInfo.method2481(new StringBuilder().insert(0, "BaseID not found: ").append(a).toString());
                        break block8;
                    }
                    for (Map.Entry a : a.entrySet()) {
                        if (a.has((String)a.getKey())) continue;
                        a.add((String)a.getKey(), (JsonElement)a.getValue());
                    }
                }
                if ((a = Class1967.method1836(a, "id")) == null) ** GOTO lbl49
                if (!a.containsKey(a)) {
                    v2 = a;
                    v3 = v2;
                    a.put(a, v2);
                } else {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Duplicate model ID: ").append(a).toString());
lbl49:
                    // 2 sources

                    v3 = a;
                }
                a = Class1440.method1021(v3, a);
                if (a != null) {
                    a.add(a);
                }
            }
            v1 = ++a;
        }
        v4 = a;
        a = v4.toArray(new Class1199[v4.size()]);
        return new Class202(a, a, a);
    }

    private static ResourceLocation method1018(String a) {
        int a2 = a.indexOf(58);
        if (a2 < 0) {
            return new ResourceLocation(a);
        }
        String string = a;
        String a3 = string.substring(0, a2);
        String a4 = string.substring(a2 + 1);
        return new ResourceLocation(a3, a4);
    }

    private static void method1019(Object a, String a2) {
        if (a == null) {
            throw new JsonParseException(a2);
        }
    }

    public Class1440() {
        Class1440 a;
    }

    private static int method1020(String a) {
        if (a == null) {
            return 0;
        }
        if (a.equals("body")) {
            return 0;
        }
        if (a.equals("head")) {
            return 1;
        }
        if (a.equals("leftArm")) {
            return 2;
        }
        if (a.equals("rightArm")) {
            return 3;
        }
        if (a.equals("leftLeg")) {
            return 4;
        }
        if (a.equals("rightLeg")) {
            return 5;
        }
        if (a.equals("cape")) {
            return 6;
        }
        SystemInfo.method2481(new StringBuilder().insert(0, "Unknown attachModel: ").append(a).toString());
        return 0;
    }

    static {
        text13 = "type";
        text16 = "textureSize";
        text10 = "usePlayerTexture";
        text20 = "models";
        text8 = "id";
        text18 = "baseId";
        text22 = "type";
        text = "attachTo";
        text17 = "invertAxis";
        text12 = "mirrorTexture";
        text15 = "translate";
        text14 = "rotate";
        text3 = "scale";
        text7 = "boxes";
        text2 = "sprites";
        text6 = "submodel";
        text5 = "submodels";
        text9 = "textureOffset";
        text19 = "coordinates";
        text21 = "sizeAdd";
        text11 = "PlayerItem";
        text4 = "ModelBox";
        jsonParser = new JsonParser();
    }

    /*
     * WARNING - void declaration
     */
    private static Class1199 method1021(JsonObject a, Dimension a2) {
        void a3;
        String a4 = Class1967.method1836(a, "type");
        if (!SystemInfo.method2598(a4, "ModelBox")) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Unknown model type: ").append(a4).toString());
            return null;
        }
        JsonObject jsonObject = a;
        int a5 = Class1440.method1020(Class1967.method1836(jsonObject, "attachTo"));
        float a6 = Class1967.method1834(jsonObject, "scale", 1.0f);
        Class1075 class1075 = new Class1075();
        a3.textureWidth = a2.width;
        a3.textureHeight = a2.height;
        ModelRenderer a7 = Class1440.method1022(jsonObject, (ModelBase)a3);
        return new Class1199(a5, a6, a7);
    }

    private static ModelRenderer method1022(JsonObject a, ModelBase a2) {
        JsonObject a3;
        JsonArray a4;
        Object[] a5;
        Object a6;
        JsonArray a7;
        int a8;
        ModelRenderer a9 = new ModelRenderer(a2);
        JsonObject jsonObject = a;
        String string = Class1967.method1837(jsonObject, "invertAxis", "").toLowerCase();
        boolean a10 = string.contains("x");
        boolean a11 = string.contains("y");
        boolean a12 = string.contains("z");
        float[] a13 = Class1967.method1833(jsonObject.get("translate"), 3, new float[3]);
        if (a10) {
            a13[0] = -a13[0];
        }
        if (a11) {
            a13[1] = -a13[1];
        }
        if (a12) {
            a13[2] = -a13[2];
        }
        float[] a14 = Class1967.method1833(a.get("rotate"), 3, new float[3]);
        int n = a8 = 0;
        while (n < a14.length) {
            a14[++a8] = a14[a8] / 180.0f * (float)Math.PI;
            n = a8;
        }
        if (a10) {
            a14[0] = -a14[0];
        }
        if (a11) {
            a14[1] = -a14[1];
        }
        if (a12) {
            a14[2] = -a14[2];
        }
        a9.setRotationPoint(a13[0], a13[1], a13[2]);
        a9.offsetY = a14[0];
        a9.offsetZ = a14[1];
        a9.textureHeight = a14[2];
        String a22 = Class1967.method1837(a, "mirrorTexture", "").toLowerCase();
        boolean a15 = a22.contains("u");
        boolean a16 = a22.contains("v");
        if (a15) {
            a9.isHidden = true;
        }
        if (a16) {
            a9.showModel = true;
        }
        if ((a7 = a.getAsJsonArray("boxes")) != null) {
            int a17;
            int n2 = a17 = 0;
            while (n2 < a7.size()) {
                JsonObject a18 = a7.get(a17).getAsJsonObject();
                int[] nArray = Class1967.method1835(a18.get("textureOffset"), 2);
                a6 = nArray;
                if (nArray == null) {
                    throw new JsonParseException("Texture offset not specified");
                }
                float[] fArray = Class1967.method1838(a18.get("coordinates"), 6);
                a5 = fArray;
                if (fArray == null) {
                    throw new JsonParseException("Coordinates not specified");
                }
                if (a10) {
                    a5[0] = -a5[0] - a5[3];
                }
                if (a11) {
                    a5[1] = -a5[1] - a5[4];
                }
                if (a12) {
                    a5[2] = -a5[2] - a5[5];
                }
                float a19 = Class1967.method1834(a18, "sizeAdd", 0.0f);
                a9.setTextureSize((int)a6[0], (int)a6[1]);
                a9.method1829(a5[0], a5[1], a5[2], a5[3], a5[4], a5[5], a19);
                n2 = ++a17;
            }
        }
        if ((a4 = a.getAsJsonArray("sprites")) != null) {
            int a20;
            int n3 = a20 = 0;
            while (n3 < a4.size()) {
                a6 = a4.get(a20).getAsJsonObject();
                a5 = Class1967.method1835(a6.get("textureOffset"), 2);
                if (a5 == null) {
                    throw new JsonParseException("Texture offset not specified");
                }
                float[] a21 = Class1967.method1838(a6.get("coordinates"), 6);
                if (a21 == null) {
                    throw new JsonParseException("Coordinates not specified");
                }
                if (a10) {
                    a21[0] = -a21[0] - a21[3];
                }
                if (a11) {
                    a21[1] = -a21[1] - a21[4];
                }
                if (a12) {
                    a21[2] = -a21[2] - a21[5];
                }
                float a23 = Class1967.method1834((JsonObject)a6, "sizeAdd", 0.0f);
                a9.setTextureSize(a5[0], a5[1]);
                a9.addBox(a21[0], a21[1], a21[2], (int)a21[3], (int)a21[4], (int)a21[5], a23);
                n3 = ++a20;
            }
        }
        if ((a3 = (JsonObject)a.get("submodel")) != null) {
            a6 = Class1440.method1022(a3, a2);
            a9.addChild((ModelRenderer)a6);
        }
        if ((a6 = (JsonArray)a.get("submodels")) != null) {
            int a24;
            int n4 = a24 = 0;
            while (n4 < a6.size()) {
                JsonObject a25 = (JsonObject)a6.get(a24);
                ModelRenderer a23 = Class1440.method1022(a25, a2);
                a9.addChild(a23);
                n4 = ++a24;
            }
        }
        return a9;
    }
}

