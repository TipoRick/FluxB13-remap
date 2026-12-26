/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.GL11
 */
package today.flux.gui.altMgr;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.GL11;
import today.flux.utility.Resources;
import today.flux.utility.Wrapper;

public abstract class AltListBase {
    private long longValue;
    public int intValue;
    private float floatValue;
    private int intValue2;
    private int intValue3;
    public int intValue4;
    private int intValue5;
    private int intValue6;
    public int intValue7;
    private float floatValue2;
    public boolean flag;
    public int intValue8;
    public final int intValue9;
    private final Minecraft mc;
    private boolean flag2;
    public int intValue10;
    private float floatValue3;
    public int intValue11;
    private boolean flag3;
    public int intValue12;
    public int intValue13;
    private boolean flag4;

    public int method2699() {
        AltListBase a;
        return a.intValue8 / 2 + 134;
    }

    public abstract void method2700();

    public boolean method2701(int a) {
        AltListBase a2;
        if (a >= a2.intValue12 && a <= a2.intValue7) {
            return true;
        }
        return false;
    }

    public abstract boolean method2702(int var1);

    public void method2703(int a, int a2, int a3, int a4) {
        int a5;
        AltListBase a6;
        int a7 = a6.method2711();
        Tessellator a8 = Tessellator.getInstance();
        WorldRenderer a9 = a8.getWorldRenderer();
        int n = a5 = 0;
        while (n < a7) {
            int a10 = a2 + a5 * a6.intValue9 + a6.intValue11;
            int a11 = a6.intValue9 - 4;
            if (a10 <= a6.intValue7 && a10 + a11 >= a6.intValue12) {
                if (a6.flag2 && a6.method2702(a5)) {
                    AltListBase altListBase = a6;
                    int a12 = altListBase.intValue13 + altListBase.intValue8 / 2 - a6.method2706() / 2;
                    int a13 = altListBase.intValue13 + a6.intValue8 / 2 + a6.method2706() / 2;
                    GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
                    GL11.glDisable((int)3553);
                    WorldRenderer worldRenderer = a9;
                    int n2 = a13;
                    WorldRenderer worldRenderer2 = a9;
                    WorldRenderer worldRenderer3 = a9;
                    WorldRenderer worldRenderer4 = a9;
                    worldRenderer4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                    worldRenderer4.pos(a12, a10 + a11 + 2, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                    worldRenderer3.pos(a13, a10 + a11 + 2, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                    worldRenderer3.pos(a13, a10 - 2, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                    worldRenderer2.pos(a12, a10 - 2, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                    worldRenderer2.pos(a12 + 1, a10 + a11 + 1, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                    a9.pos(n2 - 1, a10 + a11 + 1, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                    worldRenderer.pos(n2 - 1, a10 - 1, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                    worldRenderer.pos(a12 + 1, a10 - 1, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                    a8.<clinit>();
                    GL11.glEnable((int)3553);
                }
                a6.method2726(a5, a, a10, a11, a3, a4);
            }
            n = ++a5;
        }
    }

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public int method2705() {
        AltListBase a;
        return a.method2711() * a.intValue9 + a.intValue11;
    }

    public int method2706() {
        return 250;
    }

    /*
     * WARNING - void declaration
     */
    public void method2707(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        AltListBase a5;
        AltListBase altListBase = a5;
        AltListBase altListBase2 = a5;
        AltListBase altListBase3 = a5;
        altListBase3.intValue8 = a4;
        altListBase3.intValue2 = a3;
        altListBase2.intValue12 = a2;
        altListBase2.intValue7 = a;
        altListBase.intValue13 = 0;
        altListBase.intValue = n;
    }

    public abstract void method2708(int var1, boolean var2, int var3, int var4);

    public void setFlag4(boolean a) {
        a.flag4 = a;
    }

    private void method2710() {
        AltListBase a;
        int a2 = a.method2720();
        if (a2 < 0) {
            a2 /= 2;
        }
        if (!a.flag && a2 < 0) {
            a2 = 0;
        }
        if (a.floatValue3 < 0.0f) {
            a.floatValue3 = 0.0f;
        }
        if (a.floatValue3 > (float)a2) {
            a.floatValue3 = a2;
        }
    }

    public abstract int method2711();

    public void method2712(int a, int a2) {
    }

    public int getIntValue9() {
        AltListBase a;
        return a.intValue9;
    }

    /*
     * WARNING - void declaration
     */
    public void method2714(int n) {
        void a;
        AltListBase a2;
        AltListBase altListBase = a2;
        altListBase.floatValue3 += (float)a;
        altListBase.method2710();
        altListBase.floatValue = -2.0f;
    }

    public void method2715(int a, int a2) {
    }

    /*
     * WARNING - void declaration
     */
    public AltListBase(Minecraft minecraft, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        AltListBase a7;
        AltListBase altListBase = a7;
        AltListBase altListBase2 = a7;
        AltListBase altListBase3 = a7;
        AltListBase altListBase4 = a7;
        AltListBase altListBase5 = a7;
        AltListBase altListBase6 = a7;
        a7.flag = true;
        altListBase6.floatValue = -2.0f;
        altListBase6.intValue5 = -1;
        altListBase5.flag2 = true;
        altListBase5.flag4 = true;
        altListBase4.mc = a6;
        altListBase4.intValue8 = a5;
        altListBase3.intValue2 = a4;
        altListBase3.intValue12 = a3;
        altListBase2.intValue7 = a2;
        altListBase2.intValue9 = a;
        altListBase.intValue13 = 0;
        altListBase.intValue = n;
    }

    public void method2716(int a, int a2, Tessellator a3) {
    }

    /*
     * WARNING - void declaration
     */
    public void method2717(int n, int n2) {
        void a;
        AltListBase a2;
        AltListBase altListBase = a2;
        altListBase.intValue6 = a;
        altListBase.intValue3 = n2;
    }

    public boolean isFlag4() {
        AltListBase a;
        return a.flag4;
    }

    public void method2719(GuiButton a) {
        if (a.enabled) {
            AltListBase a2;
            if (a.width == a2.intValue6) {
                AltListBase altListBase = a2;
                altListBase.floatValue3 -= (float)(a2.intValue9 * 2 / 3);
                altListBase.floatValue = -2.0f;
                altListBase.method2710();
                return;
            }
            if (a.width == a2.intValue3) {
                AltListBase altListBase = a2;
                altListBase.floatValue3 += (float)(a2.intValue9 * 2 / 3);
                altListBase.floatValue = -2.0f;
                altListBase.method2710();
            }
        }
    }

    public int method2720() {
        AltListBase a;
        AltListBase altListBase = a;
        return a.method2705() - (altListBase.intValue7 - altListBase.intValue12 - 4);
    }

    /*
     * WARNING - void declaration
     */
    public int method2721(int n, int n2) {
        void a;
        void a2;
        AltListBase a3;
        AltListBase altListBase = this;
        AltListBase altListBase2 = a3;
        int a4 = altListBase.intValue13 + altListBase.intValue8 / 2 - altListBase2.method2706() / 2;
        int a5 = altListBase2.intValue13 + a3.intValue8 / 2 + a3.method2706() / 2;
        void a6 = a2 - a3.intValue12 - a3.intValue11 + (int)a3.floatValue3 - 4;
        void a7 = a6 / a3.intValue9;
        if (a < a3.method2699() && a >= a4 && a <= a5 && a7 >= 0 && a6 >= 0 && a7 < a3.method2711()) {
            return (int)a7;
        }
        return -1;
    }

    /*
     * WARNING - void declaration
     */
    private void method2722(int a, int a2, int a3, int a4) {
        void a5;
        AltListBase a6;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a7 = tessellator.getWorldRenderer();
        a6.mc.getTextureManager().deleteTexture(Resources.resourceLocation);
        GL11.glColor4f((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        float f = 32.0f;
        WorldRenderer worldRenderer = a7;
        WorldRenderer worldRenderer2 = a7;
        AltListBase altListBase = a6;
        a7.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer2.pos(altListBase.intValue13, a2, 0.0).tex(0.0, (float)a2 / a5).color(64, 64, 64, a4).noColor();
        AltListBase altListBase2 = a6;
        worldRenderer2.pos(altListBase.intValue13 + altListBase2.intValue8, a2, 0.0).tex((float)a6.intValue8 / a5, (float)a2 / a5).color(64, 64, 64, a4).noColor();
        worldRenderer.pos(altListBase2.intValue13 + a6.intValue8, a, 0.0).tex((float)a6.intValue8 / a5, (float)a / a5).color(64, 64, 64, a3).noColor();
        worldRenderer.pos(a6.intValue13, a, 0.0).tex(0.0, (float)a / a5).color(64, 64, 64, a3).noColor();
        tessellator.<clinit>();
    }

    public void method2723(int a, int a2, float a3) {
        AltListBase altListBase;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        AltListBase a12;
        block25: {
            block22: {
                block23: {
                    block24: {
                        AltListBase altListBase2 = a12;
                        a12.intValue10 = a;
                        altListBase2.intValue4 = a2;
                        a12.method2700();
                        int a13 = altListBase2.method2711();
                        a11 = altListBase2.method2699();
                        a10 = a11 + 6;
                        if (a <= a12.intValue13 || a >= a12.intValue || a2 <= a12.intValue12 || a2 >= a12.intValue7) break block22;
                        if (!Mouse.isButtonDown((int)0) || !a12.isFlag4()) break block23;
                        if (a12.floatValue != -1.0f) break block24;
                        boolean a14 = true;
                        if (a2 >= a12.intValue12 && a2 <= a12.intValue7) {
                            boolean bl;
                            int n;
                            AltListBase altListBase3 = a12;
                            int a15 = a12.intValue8 / 2 - altListBase3.method2706() / 2;
                            a9 = altListBase3.intValue8 / 2 + a12.method2706() / 2;
                            a8 = a2 - a12.intValue12 - a12.intValue11 + (int)a12.floatValue3 - 4;
                            a7 = a8 / a12.intValue9;
                            if (a >= a15 && a <= a9 && a7 >= 0 && a8 >= 0 && a7 < a13) {
                                boolean bl2 = a7 == a12.intValue5 && Minecraft.getSystemTime() - a12.longValue < 250L;
                                n = a;
                                a12.method2708(a7, a6 != 0, a, a2);
                                a12.intValue5 = a7;
                                a12.longValue = Minecraft.getSystemTime();
                            } else {
                                if (a >= a15 && a <= a9 && a8 < 0) {
                                    AltListBase altListBase4 = a12;
                                    altListBase4.method2715(a - a15, a2 - altListBase4.intValue12 + (int)a12.floatValue3 - 4);
                                    a14 = false;
                                }
                                n = a;
                            }
                            if (n >= a11 && a <= a10) {
                                a12.floatValue2 = -1.0f;
                                a5 = a12.method2720();
                                if (a5 < 1) {
                                    a5 = 1;
                                }
                                AltListBase altListBase5 = a12;
                                AltListBase altListBase6 = a12;
                                a4 = (int)((float)((altListBase5.intValue7 - altListBase5.intValue12) * (altListBase6.intValue7 - altListBase6.intValue12)) / (float)a12.method2705());
                                if (a4 < 32) {
                                    a4 = 32;
                                }
                                AltListBase altListBase7 = a12;
                                if (a4 > altListBase7.intValue7 - altListBase7.intValue12 - 8) {
                                    AltListBase altListBase8 = a12;
                                    a4 = altListBase8.intValue7 - altListBase8.intValue12 - 8;
                                }
                                AltListBase altListBase9 = a12;
                                a12.floatValue2 /= (float)(altListBase9.intValue7 - altListBase9.intValue12 - a4) / (float)a5;
                                bl = a14;
                            } else {
                                a12.floatValue2 = 1.0f;
                                bl = a14;
                            }
                            a12.floatValue = bl ? (float)a2 : -2.0f;
                        } else {
                            a12.floatValue = -2.0f;
                        }
                        break block22;
                    }
                    if (!(a12.floatValue >= 0.0f)) break block22;
                    AltListBase altListBase10 = a12;
                    altListBase = altListBase10;
                    altListBase10.floatValue3 -= ((float)a2 - a12.floatValue) * a12.floatValue2;
                    altListBase10.floatValue = a2;
                    break block25;
                }
                try {
                    while (!a12.mc.gameSettings.flag21 && Mouse.next()) {
                        int a16 = Mouse.getEventDWheel();
                        if (a16 != 0) {
                            AltListBase altListBase11;
                            if (a16 > 0) {
                                a16 = -1;
                                altListBase11 = a12;
                            } else {
                                if (a16 < 0) {
                                    a16 = 1;
                                }
                                altListBase11 = a12;
                            }
                            altListBase11.floatValue3 += (float)(a16 * a12.intValue9 / 2);
                        }
                        a12.mc.currentScreen.handleKeyboardInput();
                    }
                }
                catch (IOException a17) {
                    a17.printStackTrace();
                }
                a12.floatValue = -1.0f;
            }
            altListBase = a12;
        }
        altListBase.method2710();
        GL11.glDisable((int)2896);
        GL11.glDisable((int)2912);
        Tessellator a18 = Tessellator.getInstance();
        WorldRenderer a19 = a18.getWorldRenderer();
        Wrapper.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
        AltListBase altListBase12 = a12;
        AltListBase altListBase13 = a12;
        Gui.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, altListBase12.intValue13, altListBase12.intValue12, altListBase13.intValue13, altListBase13.intValue12, a12.intValue13, a12.intValue12);
        AltListBase altListBase14 = a12;
        AltListBase altListBase15 = a12;
        a9 = altListBase14.intValue13 + altListBase15.intValue8 / 2 - a12.method2706() / 2 + 2;
        a8 = altListBase14.intValue12 + 4 - (int)a12.floatValue3;
        if (altListBase15.flag3) {
            a12.method2716(a9, a8, Tessellator.getInstance());
        }
        AltListBase altListBase16 = a12;
        AltListBase altListBase17 = a12;
        altListBase17.method2703(a9, a8, a, a2);
        GL11.glDisable((int)2929);
        a7 = 4;
        altListBase16.method2722(0, a12.intValue12, 255, 255);
        altListBase16.method2722(altListBase17.intValue7, a12.intValue2, 255, 255);
        GL11.glEnable((int)3042);
        OpenGlHelper.glBlendFunc(770, 771, 0, 1);
        GL11.glDisable((int)3008);
        GL11.glShadeModel((int)7425);
        GL11.glDisable((int)3553);
        WorldRenderer worldRenderer = a19;
        AltListBase altListBase18 = a12;
        WorldRenderer worldRenderer2 = a19;
        WorldRenderer worldRenderer3 = a19;
        AltListBase altListBase19 = a12;
        WorldRenderer worldRenderer4 = a19;
        worldRenderer4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer4.pos(a12.intValue13, a12.intValue12 + a7, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).noColor();
        a19.pos(altListBase19.intValue, a12.intValue12 + a7, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).noColor();
        worldRenderer3.pos(altListBase19.intValue, a12.intValue12, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
        worldRenderer3.pos(a12.intValue13, a12.intValue12, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
        a18.<clinit>();
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer2.pos(a12.intValue13, a12.intValue7, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
        a19.pos(altListBase18.intValue, a12.intValue7, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
        worldRenderer.pos(altListBase18.intValue, a12.intValue7 - a7, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).noColor();
        worldRenderer.pos(a12.intValue13, a12.intValue7 - a7, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).noColor();
        a18.<clinit>();
        a5 = a12.method2720();
        if (a5 > 0) {
            AltListBase altListBase20 = a12;
            AltListBase altListBase21 = a12;
            a4 = (altListBase20.intValue7 - altListBase20.intValue12) * (altListBase21.intValue7 - altListBase21.intValue12) / a12.method2705();
            if (a4 < 32) {
                a4 = 32;
            }
            AltListBase altListBase22 = a12;
            if (a4 > altListBase22.intValue7 - altListBase22.intValue12 - 8) {
                AltListBase altListBase23 = a12;
                a4 = altListBase23.intValue7 - altListBase23.intValue12 - 8;
            }
            AltListBase altListBase24 = a12;
            a6 = (int)a12.floatValue3 * (altListBase24.intValue7 - altListBase24.intValue12 - a4) / a5 + a12.intValue12;
            if (a6 < a12.intValue12) {
                a6 = a12.intValue12;
            }
            WorldRenderer worldRenderer5 = a19;
            WorldRenderer worldRenderer6 = a19;
            WorldRenderer worldRenderer7 = a19;
            int n = a10;
            WorldRenderer worldRenderer8 = a19;
            WorldRenderer worldRenderer9 = a19;
            int n2 = a10;
            WorldRenderer worldRenderer10 = a19;
            worldRenderer10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer10.pos(a11, a12.intValue7, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
            a19.pos(n2, a12.intValue7, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
            worldRenderer9.pos(n2, a12.intValue12, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
            worldRenderer9.pos(a11, a12.intValue12, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
            a18.<clinit>();
            worldRenderer8.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer8.pos(a11, a6 + a4, 0.0).tex(0.0, 1.0).color(80, 80, 80, 255).noColor();
            a19.pos(n, a6 + a4, 0.0).tex(1.0, 1.0).color(80, 80, 80, 255).noColor();
            worldRenderer7.pos(n, a6, 0.0).tex(1.0, 0.0).color(80, 80, 80, 255).noColor();
            worldRenderer7.pos(a11, a6, 0.0).tex(0.0, 0.0).color(80, 80, 80, 255).noColor();
            a18.<clinit>();
            worldRenderer6.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer6.pos(a11, a6 + a4 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).noColor();
            worldRenderer5.pos(a10 - 1, a6 + a4 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).noColor();
            worldRenderer5.pos(a10 - 1, a6, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).noColor();
            a19.pos(a11, a6, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).noColor();
            a18.<clinit>();
        }
        a12.method2712(a, a2);
        GL11.glEnable((int)3553);
        GL11.glShadeModel((int)7424);
        GL11.glEnable((int)3008);
        GL11.glDisable((int)3042);
    }

    /*
     * WARNING - void declaration
     */
    public void method2724(boolean bl, int n) {
        void a;
        void a2;
        AltListBase a3;
        AltListBase altListBase = a3;
        altListBase.flag3 = a2;
        altListBase.intValue11 = a;
        if (!bl) {
            a3.intValue11 = 0;
        }
    }

    public static String method2725(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int n4 = n2;
        int n5 = 2 << 3 ^ 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public abstract void method2726(int var1, int var2, int var3, int var4, int var5, int var6);

    public int method2727() {
        AltListBase a;
        return (int)a.floatValue3;
    }

    public void method2728(int n) {
        AltListBase a;
        this.intValue13 = n;
        a.intValue = this.intValue13 + a.intValue8;
    }
}

