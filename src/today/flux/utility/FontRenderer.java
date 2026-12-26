/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.utility;

import java.awt.Color;
import java.awt.Font;
import java.io.InputStream;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import org.lwjgl.opengl.GL11;
import today.flux.misc.Class230;

public class FontRenderer {
    private final int[] array;
    private float floatValue;
    private final Class230 class230;

    /*
     * WARNING - void declaration
     */
    public void method2687(String string, float f, float f2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        fontRenderer.method2689(StringUtils.stripControlCodes((String)a4), (float)(a3 + 0.5f), (float)(a2 + 0.5f), 0);
        fontRenderer.method2689(string, (float)a3, (float)a2, (int)a);
    }

    private Font method2688(String a, int a2, int a3) {
        Font a4 = null;
        try {
            InputStream a5 = Minecraft.getMinecraft().getResourceManager().getResource(new ResourceLocation(new StringBuilder().insert(0, "flux/").append(a).append(".ttf").toString())).getInputStream();
            a4 = Font.createFont(0, a5);
            a4 = a4.deriveFont(a2, a3);
            return a4;
        }
        catch (Exception a5) {
            a5.printStackTrace();
            System.err.println("Failed to load custom font");
            return a4;
        }
    }

    public FontRenderer(String a, int a2, int a3) {
        a4(a, a2, a3, 0);
        FontRenderer a4;
    }

    /*
     * WARNING - void declaration
     */
    public void method2689(String string, float f, float f2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        fontRenderer.method2690(string, (float)(a4 - (float)((int)fontRenderer.method2695((String)a3) / 2)), (float)a2, (int)a);
    }

    public int method2690(String a, float a2, float a3, int a4) {
        int n;
        a3 *= 2.0f;
        float a5 = a2 *= 2.0f;
        GL11.glPushMatrix();
        GL11.glScaled((double)0.5, (double)0.5, (double)0.5);
        boolean a6 = GL11.glGetBoolean((int)3042);
        GlStateManager.disableTexture2D();
        GL11.glEnable((int)3042);
        GL11.glBlendFunc((int)770, (int)771);
        GL11.glEnable((int)3553);
        int a7 = a4;
        char[] a8 = a.toCharArray();
        int a9 = 0;
        char[] cArray = a8;
        int n2 = a8.length;
        int n3 = n = 0;
        while (n3 < n2) {
            block14: {
                block12: {
                    FontRenderer a10;
                    char a11;
                    block13: {
                        block10: {
                            block11: {
                                a11 = cArray[n];
                                if (a11 == '\r') {
                                    a2 = a5;
                                }
                                if (a11 == '\n') {
                                    a3 += a10.method2696(Character.toString(a11)) * 2.0f;
                                }
                                if (a11 == '\u00a7') break block10;
                                if (a9 == 0) break block11;
                                if (a9 == a8.length - 1) break block11;
                                if (a8[a9 - 1] == '\u00a7') break block10;
                            }
                            GL11.glPushMatrix();
                            float f = a2;
                            a10.class230.method108(Character.toString(a11), f, a3, new Color(a7), false);
                            GL11.glPopMatrix();
                            a2 = f + a10.method2695(Character.toString(a11)) * 2.0f;
                            break block12;
                        }
                        if (a11 != ' ') break block13;
                        a2 += (float)a10.class230.method110(" ");
                        break block12;
                    }
                    if (a11 != '\u00a7') break block12;
                    if (a9 == a8.length - 1) break block12;
                    int a12 = "0123456789abcdefklmnor".indexOf(a.charAt(a9 + 1));
                    if (a12 < 0) break block14;
                    if (a12 < 16) {
                        a7 = a10.array[a12];
                    } else if (a12 == 21) {
                        a7 = Color.WHITE.getRGB();
                    }
                }
                ++a9;
            }
            n3 = ++n;
        }
        if (!a6) {
            GL11.glDisable((int)3042);
        }
        GL11.glPopMatrix();
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        return (int)a2;
    }

    public float method2691() {
        FontRenderer a;
        return (float)a.class230.method107("FluxClientIsThatBestClarinet.") / 2.0f;
    }

    /*
     * WARNING - void declaration
     */
    public FontRenderer(String string, int n, int n2, int n3) {
        int a;
        void a2;
        void a3;
        void a4;
        void a5;
        FontRenderer a6;
        FontRenderer fontRenderer = a6;
        fontRenderer.array = new int[32];
        FontRenderer fontRenderer2 = a6;
        fontRenderer.class230 = new Class230(a6.method2688((String)a5, (int)a4, (int)a3), true, (int)a2);
        fontRenderer.floatValue = 0.0f;
        int n4 = a = 0;
        while (true) {
            if (n4 >= 32) break;
            int a7 = (a >> 3 & 1) * 85;
            int a8 = (a >> 2 & 1) * 170 + a7;
            int a9 = (a >> 1 & 1) * 170 + a7;
            int a10 = (a & 1) * 170 + a7;
            if (a == 6) {
                a8 += 85;
            }
            if (a >= 16) {
                a8 /= 4;
                a9 /= 4;
                a10 /= 4;
            }
            a6.array[a++] = (a8 & 0xFF) << 16 | (a9 & 0xFF) << 8 | a10 & 0xFF;
            n4 = a;
        }
    }

    public static String method2692(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 3 ^ 1;
        int cfr_ignored_0 = 5 << 4 ^ (3 << 2 ^ 3);
        int n5 = 1 << 3;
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
    public int method2693(String string, float f, float f2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        fontRenderer.method2690(StringUtils.stripControlCodes((String)a4), (float)(a3 + 0.8f), (float)(a2 + 0.8f), 0);
        return fontRenderer.method2690(string, (float)a3, (float)a2, (int)a);
    }

    /*
     * WARNING - void declaration
     */
    public int method2694(String string, float f, float f2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        FontRenderer a5;
        FontRenderer fontRenderer = a5;
        fontRenderer.method2690(StringUtils.stripControlCodes((String)a4), (float)(a3 + 0.5f), (float)(a2 + 0.5f), 0);
        return fontRenderer.method2690(string, (float)a3, (float)a2, (int)a);
    }

    public float method2695(String a) {
        int n;
        float a2 = 0.0f;
        char[] cArray = StringUtils.stripControlCodes(a).toCharArray();
        int n2 = cArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            FontRenderer a3;
            char a4 = cArray[n];
            a2 += (float)a3.class230.method110(Character.toString(a4)) + a3.floatValue;
            n3 = ++n;
        }
        return a2 / 2.0f;
    }

    public float method2696(String a) {
        FontRenderer a2;
        return (float)a2.class230.method107(a) / 2.0f;
    }

    public float method2697(char a) {
        FontRenderer a2;
        return a2.class230.method110(String.valueOf(a));
    }

    public Class230 getClass230() {
        FontRenderer a;
        return a.class230;
    }
}

