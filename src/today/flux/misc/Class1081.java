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
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1440;
import today.flux.misc.Class1601;
import today.flux.misc.Class1967;
import today.flux.misc.Class202;
import today.flux.misc.Class3089;
import today.flux.utility.SystemInfo;

public class Class1081 {
    public static final String text;
    public static final String text2;
    public static final String text3;
    private String text4;

    public Class1081(String string) {
        Class1081 a;
        Class1081 class1081 = a;
        class1081.text4 = null;
        class1081.text4 = string;
    }

    private BufferedImage method2300(String a) {
        String a2 = new StringBuilder().insert(0, "http://s.optifine.net/").append(a).toString();
        try {
            BufferedImage a3 = ImageIO.read(new URL(a2));
            return a3;
        }
        catch (IOException a4) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Error loading item texture ").append(a).append(": ").append(a4.getClass().getName()).append(": ").append(a4.getMessage()).toString());
            return null;
        }
    }

    public Class3089 method2301(JsonElement a) {
        Class3089 a2;
        block7: {
            int a3;
            Class1081 a4;
            if (a == null) {
                throw new JsonParseException(new StringBuilder().insert(0, "JSON object is null, player: ").append(a4.text4).toString());
            }
            JsonObject a5 = (JsonObject)a;
            a2 = new Class3089();
            JsonArray a6 = (JsonArray)a5.get("items");
            if (a6 == null) break block7;
            int n = a3 = 0;
            while (n < a6.size()) {
                block8: {
                    Class202 a7;
                    block10: {
                        BufferedImage a8;
                        String a9;
                        JsonObject a10;
                        block9: {
                            a10 = (JsonObject)a6.get(a3);
                            if (!Class1967.method1831(a10, "active", true)) break block8;
                            a9 = Class1967.method1836(a10, "type");
                            if (a9 != null) break block9;
                            SystemInfo.method2481(new StringBuilder().insert(0, "Item type is null, player: ").append(a4.text4).toString());
                            break block8;
                        }
                        String a11 = Class1967.method1836(a10, "model");
                        if (a11 == null) {
                            a11 = new StringBuilder().insert(0, "items/").append(a9).append("/model.cfg").toString();
                        }
                        if ((a7 = a4.method2302(a11)) == null) break block8;
                        if (a7.isFlag()) break block10;
                        String a12 = Class1967.method1836(a10, "texture");
                        if (a12 == null) {
                            a12 = new StringBuilder().insert(0, "items/").append(a9).append("/users/").append(a4.text4).append(".png").toString();
                        }
                        if ((a8 = a4.method2300(a12)) == null) break block8;
                        Class202 class202 = a7;
                        class202.setBufferedImage(a8);
                        class202.setResourceLocation(new ResourceLocation("optifine.net", a12));
                    }
                    a2.method3292(a7);
                }
                n = ++a3;
            }
        }
        return a2;
    }

    static {
        text3 = "items";
        text = "type";
        text2 = "active";
    }

    private Class202 method2302(String a) {
        String a2 = new StringBuilder().insert(0, "http://s.optifine.net/").append(a).toString();
        try {
            byte[] a3 = Class1601.method1513(a2);
            String a4 = new String(a3, "ASCII");
            JsonObject a5 = (JsonObject)new JsonParser().parse(a4);
            Class1440 a6 = new Class1440();
            Class202 a7 = Class1440.method1017(a5);
            return a7;
        }
        catch (Exception a8) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Error loading item model ").append(a).append(": ").append(a8.getClass().getName()).append(": ").append(a8.getMessage()).toString());
            return null;
        }
    }
}

