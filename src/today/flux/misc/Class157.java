/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 */
package today.flux.misc;

import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import today.flux.misc.Class1081;
import today.flux.misc.Class3089;
import today.flux.misc.Class545;
import today.flux.misc.Class855;

public class Class157
implements Class545 {
    private String text;

    public Class157(String string) {
        Class157 a;
        Class157 class157 = a;
        class157.text = null;
        class157.text = string;
    }

    public void method2084(String a, byte[] a2, Throwable a3) {
        if (a2 != null) {
            try {
                Class157 a4;
                String a5 = new String(a2, "ASCII");
                JsonElement a6 = new JsonParser().parse(a5);
                Class3089 a7 = new Class1081(a4.text).method2301(a6);
                if (a7 != null) {
                    a7.setFlag(true);
                    Class855.method2268(a4.text, a7);
                    return;
                }
            }
            catch (Exception a8) {
                a8.printStackTrace();
            }
        }
    }
}

