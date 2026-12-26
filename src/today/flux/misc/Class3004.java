/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.nio.ByteBuffer;
import java.util.Properties;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class1466;
import today.flux.misc.Class655;
import today.flux.utility.SystemInfo;

public class Class3004 {
    private int intValue;
    private int intValue2;
    private int intValue3;
    private String text;
    private ByteBuffer byteBuffer;
    public byte[] array;
    private int intValue4;
    private int intValue5;
    private Class1466[] array2;
    private int intValue6;
    private String text2;
    public ResourceLocation resourceLocation;

    public int method3227() {
        Class3004 a;
        if (a.array2.length <= 0) {
            return 0;
        }
        Class3004 class3004 = a;
        if (class3004.intValue4 >= class3004.array2.length) {
            a.intValue4 = 0;
        }
        Class3004 class30042 = a;
        return class30042.array2[class30042.intValue4].intValue3;
    }

    public static String method3228(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 4;
        int cfr_ignored_0 = 5 << 4 ^ 1;
        int n5 = (2 ^ 5) << 3 ^ 4;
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

    /*
     * WARNING - void declaration
     */
    public Class3004(String string, byte[] byArray, String string2, ResourceLocation resourceLocation, int n, int n2, int n3, int n4, Properties properties, int n5) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        void a10;
        void a11;
        Class3004 a12;
        Class3004 class3004 = a12;
        Class3004 class30042 = a12;
        Class3004 class30043 = a12;
        Class3004 class30044 = a12;
        Class3004 class30045 = a12;
        Class3004 class30046 = a12;
        Class3004 class30047 = a12;
        Class3004 class30048 = a12;
        Class3004 class30049 = a12;
        a12.text = null;
        class30049.text2 = null;
        class30049.resourceLocation = null;
        class30048.intValue3 = -1;
        class30048.intValue5 = 0;
        class30047.intValue = 0;
        class30047.intValue6 = 0;
        class30046.intValue2 = 0;
        class30046.array2 = null;
        class30045.intValue4 = 0;
        class30045.array = null;
        class30044.byteBuffer = null;
        class30044.text = a11;
        class30043.text2 = a10;
        class30043.resourceLocation = a9;
        class30042.intValue5 = a8;
        class30042.intValue = a7;
        class3004.intValue6 = a6;
        class3004.intValue2 = a5;
        int a13 = n3 * a5 * 4;
        if (byArray.length % a13 != 0) {
            SystemInfo.method2481(new StringBuilder().insert(0, "Invalid animated texture length: ").append(((void)a4).length).append(", frameWidth: ").append((int)a6).append(", frameHeight: ").append((int)a5).toString());
        }
        a12.array = a4;
        int a14 = ((void)a4).length / a13;
        if (a3.get("tile.0") != null) {
            int a15 = 0;
            void v9 = a3;
            while (v9.get(new StringBuilder().insert(0, "tile.").append(a15).toString()) != null) {
                int n6 = a15++;
                a14 = n6 + 1;
                v9 = a3;
            }
        }
        String a15 = (String)a3.get("duration");
        int a16 = SystemInfo.method2578(a15, (int)a2);
        a12.array2 = new Class1466[a14];
        int n7 = a = 0;
        while (n7 < a12.array2.length) {
            void a17;
            int n8 = SystemInfo.method2578((String)a3.get("tile." + a), a);
            int a18 = SystemInfo.method2578((String)a3.get("duration." + a), a16);
            Class1466 a19 = new Class1466((int)a17, a18);
            a12.array2[a++] = a19;
            n7 = a;
        }
    }

    public String getText2() {
        Class3004 a;
        return a.text2;
    }

    public int method3230() {
        Class3004 a;
        return a.array2.length;
    }

    public ResourceLocation getResourceLocation() {
        Class3004 a;
        return a.resourceLocation;
    }

    public boolean method3232() {
        Class3004 a;
        if (a.array2.length <= 0) {
            return false;
        }
        Class3004 class3004 = a;
        if (class3004.intValue4 >= class3004.array2.length) {
            a.intValue4 = 0;
        }
        Class3004 class30042 = a;
        Class1466 a2 = class30042.array2[class30042.intValue4];
        ++a2.intValue2;
        if (a2.intValue2 < a2.intValue) {
            return false;
        }
        a2.intValue2 = 0;
        Class3004 class30043 = a;
        ++class30043.intValue4;
        if (class30043.intValue4 >= a.array2.length) {
            a.intValue4 = 0;
        }
        return true;
    }

    public boolean method3233() {
        Class3004 a;
        if (a.intValue3 < 0) {
            ITextureObject a2 = Class655.method271(a.resourceLocation);
            if (a2 == null) {
                return false;
            }
            a.intValue3 = a2.getGlTextureId();
        }
        if (a.byteBuffer == null) {
            a.byteBuffer = GLAllocation.createDirectByteBuffer(a.array.length);
            Class3004 class3004 = a;
            class3004.byteBuffer.put(class3004.array);
            a.array = null;
        }
        if (!a.method3232()) {
            return false;
        }
        Class3004 class3004 = a;
        int a3 = class3004.intValue6 * class3004.intValue2 * 4;
        int a4 = class3004.method3227();
        int a5 = a3 * a4;
        if (a5 + a3 > a.byteBuffer.capacity()) {
            return false;
        }
        a.byteBuffer.position(a5);
        GlStateManager.disableLight(a.intValue3);
        Class3004 class30042 = a;
        Class3004 class30043 = a;
        GL11.glTexSubImage2D((int)3553, (int)0, (int)class30042.intValue5, (int)class30042.intValue, (int)class30043.intValue6, (int)class30043.intValue2, (int)6408, (int)5121, (ByteBuffer)a.byteBuffer);
        return true;
    }

    public String getText() {
        Class3004 a;
        return a.text;
    }
}

