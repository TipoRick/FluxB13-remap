/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package today.flux.misc;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Mouse;
import today.flux.utility.Resources;

public abstract class Class2325 {
    public int intValue;
    public boolean flag;
    public float floatValue;
    public int intValue2;
    public boolean flag2;
    public int intValue3;
    public final int intValue4;
    public float floatValue2;
    private int intValue5;
    public int intValue6;
    private boolean flag3;
    private int intValue7;
    public float floatValue3;
    public int intValue8;
    public boolean flag4;
    public long longValue;
    public int intValue9;
    public int intValue10;
    public boolean flag5;
    public int intValue11;
    public int intValue12;
    public final Minecraft mc;
    public int intValue13;

    /*
     * WARNING - void declaration
     */
    public void method2820(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        Class2325 a5;
        Class2325 class2325 = a5;
        Class2325 class23252 = a5;
        Class2325 class23253 = a5;
        class23253.intValue9 = a4;
        class23253.intValue13 = a3;
        class23252.intValue2 = a2;
        class23252.intValue6 = a;
        class2325.intValue = 0;
        class2325.intValue8 = n;
    }

    public void method2821(int a, int a2, int a3, int a4) {
        Class2325 a5;
        Class2325 class2325 = a5;
        class2325.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
        int a6 = class2325.intValue;
        float a7 = 0.0f;
        float a8 = a;
        int a9 = class2325.intValue9;
        float a10 = class2325.intValue9;
        float a11 = class2325.intValue13;
        Gui.drawModalRectWithCustomSizedTexture(a6, a, a7, a8, a5.intValue9, a2, a10, a11);
    }

    public int method2822() {
        Class2325 a;
        return (int)a.floatValue2;
    }

    public void method2823(int a, int a2) {
    }

    public int method2824() {
        Class2325 a;
        return a.intValue9 / 2 + 124;
    }

    /*
     * WARNING - void declaration
     */
    public void method2825(int n, int n2) {
        void a;
        Class2325 a2;
        Class2325 class2325 = a2;
        class2325.intValue5 = a;
        class2325.intValue7 = n2;
    }

    public abstract void method2826(int var1, boolean var2, int var3, int var4);

    public boolean method2827(int a) {
        Class2325 a2;
        if (a >= a2.intValue2 && a <= a2.intValue6) {
            Class2325 class2325 = a2;
            if (class2325.intValue10 >= class2325.intValue) {
                Class2325 class23252 = a2;
                if (class23252.intValue10 <= class23252.intValue8) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public Class2325(Minecraft minecraft, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        Class2325 a7;
        Class2325 class2325 = a7;
        Class2325 class23252 = a7;
        Class2325 class23253 = a7;
        Class2325 class23254 = a7;
        Class2325 class23255 = a7;
        Class2325 class23256 = a7;
        Class2325 class23257 = a7;
        class23257.flag5 = true;
        class23257.floatValue = -2.0f;
        class23256.intValue11 = -1;
        class23256.flag4 = true;
        class23255.flag2 = true;
        class23255.flag3 = true;
        class23254.mc = a6;
        class23254.intValue9 = a5;
        class23253.intValue13 = a4;
        class23253.intValue2 = a3;
        class23252.intValue6 = a2;
        class23252.intValue4 = a;
        class2325.intValue = 0;
        class2325.intValue8 = n;
    }

    public int method2828() {
        Class2325 a;
        Class2325 class2325 = a;
        return Math.max(0, a.method2845() - (class2325.intValue6 - class2325.intValue2 - 4));
    }

    public void method2829(int a, int a2, float a3) {
        Class2325 a4;
        a4.method2831(a, a2, a3, false);
    }

    /*
     * WARNING - void declaration
     */
    public int method2830(int n, int n2) {
        void a;
        void a2;
        Class2325 a3;
        Class2325 class2325 = this;
        Class2325 class23252 = a3;
        int a4 = class2325.intValue + class2325.intValue9 / 2 - class23252.method2839() / 2;
        int a5 = class23252.intValue + a3.intValue9 / 2 + a3.method2839() / 2;
        void a6 = a2 - a3.intValue2 - a3.intValue12 + (int)a3.floatValue2 - 4;
        void a7 = a6 / a3.intValue4;
        if (a < a3.method2824() && a >= a4 && a <= a5 && a7 >= 0 && a6 >= 0 && a7 < a3.method2848()) {
            return (int)a7;
        }
        return -1;
    }

    /*
     * WARNING - void declaration
     */
    public void method2831(int a, int a2, float a3, boolean a4) {
        Class2325 a5;
        if (a5.flag4) {
            void a6;
            void a7;
            Class2325 class2325 = a5;
            a5.intValue10 = a;
            class2325.intValue3 = a2;
            a5.method2833();
            int a8 = class2325.method2824();
            int a9 = a8 + 6;
            class2325.method2837();
            if (a4) {
                a5.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
                Class2325 class23252 = a5;
                Class2325 class23253 = a5;
                Gui.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, class23252.intValue9, class23252.intValue13, class23253.intValue9, class23253.intValue13, a5.intValue9, a5.intValue13);
            }
            Tessellator a10 = Tessellator.getInstance();
            WorldRenderer a11 = a10.getWorldRenderer();
            GlStateManager.enableFog();
            GlStateManager.enableTexture2D();
            GlStateManager.enableRescaleNormal();
            int n = 5;
            Class2325 class23254 = a5;
            int a12 = class23254.intValue + (a5.intValue9 / 2 - (305 + a7) / 2);
            int a13 = class23254.intValue + a5.intValue9 / 2 + (305 + a7) / 2;
            a11.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            a11.color(0, 0, 0, 160);
            WorldRenderer worldRenderer = a11;
            a11.pos(a12, a5.intValue6, 0.0).tex(0.0, 1.0).noColor();
            worldRenderer.pos(a13, a5.intValue6, 0.0).tex(1.0, 1.0).noColor();
            worldRenderer.color(0, 0, 0, 120);
            WorldRenderer worldRenderer2 = a11;
            worldRenderer2.pos(a13, a5.intValue2, 0.0).tex(1.0, 0.0).noColor();
            worldRenderer2.pos(a12, a5.intValue2, 0.0).tex(0.0, 0.0).noColor();
            a10.<clinit>();
            GlStateManager.disableNormalize();
            GlStateManager.disableTexture2D();
            GlStateManager.<clinit>();
            Class2325 class23255 = a5;
            int a14 = a5.intValue + a5.intValue9 / 2 - class23255.method2839() / 2 + 2;
            int a15 = class23255.intValue2 + 4 - (int)a5.floatValue2;
            if (class23254.flag) {
                a5.method2841(a14, a15, a10);
            }
            Class2325 class23256 = a5;
            Class2325 class23257 = a5;
            class23257.method2849(a14, a15, a, a2);
            GlStateManager.enableColorMaterial();
            int a16 = 1;
            class23256.method2821(0, a5.intValue2, 255, 255);
            class23256.method2821(class23257.intValue6, a5.intValue13, 255, 255);
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.enableTexture2D();
            GlStateManager.colorLogicOp(7425);
            GlStateManager.enableRescaleNormal();
            WorldRenderer worldRenderer3 = a11;
            worldRenderer3.begin(7, DefaultVertexFormats.BLOCK);
            worldRenderer3.color(0, 0, 0, 255);
            WorldRenderer worldRenderer4 = a11;
            Class2325 class23258 = a5;
            a11.pos(class23258.intValue, a5.intValue2 + a16, 0.0).noColor();
            worldRenderer4.pos(class23258.intValue8, a5.intValue2 + a16, 0.0).noColor();
            worldRenderer4.color(0, 0, 0, 255);
            WorldRenderer worldRenderer5 = a11;
            WorldRenderer worldRenderer6 = a11;
            worldRenderer6.pos(a5.intValue8, a5.intValue2, 0.0).noColor();
            worldRenderer6.pos(a5.intValue, a5.intValue2, 0.0).noColor();
            a10.<clinit>();
            worldRenderer5.begin(7, DefaultVertexFormats.BLOCK);
            worldRenderer5.color(0, 0, 0, 255);
            WorldRenderer worldRenderer7 = a11;
            Class2325 class23259 = a5;
            a11.pos(class23259.intValue, a5.intValue6, 0.0).noColor();
            worldRenderer7.pos(class23259.intValue8, a5.intValue6, 0.0).noColor();
            worldRenderer7.color(0, 0, 0, 255);
            Class2325 class232510 = a5;
            a11.pos(a5.intValue8, a5.intValue6 - a16, 0.0).noColor();
            a11.pos(class232510.intValue, a5.intValue6 - a16, 0.0).noColor();
            a10.<clinit>();
            int n2 = class232510.method2828();
            if (a6 > 0) {
                Class2325 class232511 = a5;
                Class2325 class232512 = a5;
                int a17 = (class232511.intValue6 - class232511.intValue2) * (a5.intValue6 - class232512.intValue2) / a5.method2845();
                Class2325 class232513 = a5;
                a17 = MathHelper.clamp_int(a17, 32, class232513.intValue6 - class232513.intValue2 - 8);
                Class2325 class232514 = a5;
                int a18 = (int)class232512.floatValue2 * (class232514.intValue6 - class232514.intValue2 - a17) / a6 + a5.intValue2;
                if (a18 < a5.intValue2) {
                    a18 = a5.intValue2;
                }
                WorldRenderer worldRenderer8 = a11;
                WorldRenderer worldRenderer9 = a11;
                WorldRenderer worldRenderer10 = a11;
                int n3 = a9;
                WorldRenderer worldRenderer11 = a11;
                WorldRenderer worldRenderer12 = a11;
                int n4 = a9;
                WorldRenderer worldRenderer13 = a11;
                worldRenderer13.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer13.pos(a8, (double)a5.intValue6 - 1.0, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                a11.pos(n4, (double)a5.intValue6 - 1.0, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer12.pos(n4, (double)a5.intValue2 + 1.0, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                worldRenderer12.pos(a8, (double)a5.intValue2 + 1.0, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                a10.<clinit>();
                worldRenderer11.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer11.pos(a8, a18 + a17 - 1, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                a11.pos(n3, a18 + a17 - 1, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                worldRenderer10.pos(n3, (double)a18 + 1.0, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                worldRenderer10.pos(a8, (double)a18 + 1.0, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                a10.<clinit>();
                worldRenderer9.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer9.pos(a8, a18 + a17 - 1 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer8.pos(a9 - 1, a18 + a17 - 1 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer8.pos(a9 - 1, (double)a18 + 1.0, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).noColor();
                a11.pos(a8, (double)a18 + 1.0, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).noColor();
                a10.<clinit>();
            }
            a5.method2823(a, a2);
            GlStateManager.disableNormalize();
            GlStateManager.colorLogicOp(7424);
            GlStateManager.disableTexture2D();
            GlStateManager.<clinit>();
        }
    }

    public void setFlag3(boolean a) {
        a.flag3 = a;
    }

    public abstract void method2833();

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public void method2835(int a, int a2, int a3) {
    }

    public void method2836(int a, int a2) {
    }

    public void method2837() {
        Class2325 a;
        int a2 = a.method2828();
        if (a2 < 0) {
            a2 /= 2;
        }
        if (!a.flag5 && a2 < 0) {
            a2 = 0;
        }
        a.floatValue2 = MathHelper.clamp_float(a.floatValue2, 0.0f, a2);
    }

    public abstract void method2838(int var1, int var2, int var3, int var4, int var5, int var6);

    public int method2839() {
        return 220;
    }

    /*
     * WARNING - void declaration
     */
    public void method2840(boolean bl, int n) {
        void a;
        void a2;
        Class2325 a3;
        Class2325 class2325 = a3;
        class2325.flag = a2;
        class2325.intValue12 = a;
        if (!bl) {
            a3.intValue12 = 0;
        }
    }

    public void method2841(int a, int a2, Tessellator a3) {
    }

    public boolean isFlag3() {
        Class2325 a;
        return a.flag3;
    }

    public int getIntValue4() {
        Class2325 a;
        return a.intValue4;
    }

    public static String method2844(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 << 3 ^ 3;
        int cfr_ignored_0 = 2 << 3 ^ (3 ^ 5);
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ 1 << 1;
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

    public int method2845() {
        Class2325 a;
        return a.method2848() * a.intValue4 + a.intValue12;
    }

    /*
     * Unable to fully structure code
     */
    public void method2846() {
        block13: {
            block16: {
                block14: {
                    block15: {
                        v0 = a;
                        if (!v0.method2827(v0.intValue3)) break block13;
                        if (!Mouse.isButtonDown((int)0) || !a.isFlag3()) break block14;
                        if (a.floatValue != -1.0f) break block15;
                        a = 1;
                        v1 = a;
                        if (v1.intValue3 < v1.intValue2) ** GOTO lbl-1000
                        v2 = a;
                        if (v2.intValue3 <= v2.intValue6) {
                            v3 = a;
                            v4 = a;
                            a = v3.intValue9 / 2 - v4.method2839() / 2;
                            a = v3.intValue9 / 2 + a.method2839() / 2;
                            a = v4.intValue3 - a.intValue2 - a.intValue12 + (int)a.floatValue2 - 4;
                            a = a / a.intValue4;
                            if (v3.intValue10 >= a && a.intValue10 <= a && a >= 0 && a >= 0 && a < a.method2848()) {
                                a = a == a.intValue11 && Minecraft.getSystemTime() - a.longValue < 250L ? 1 : 0;
                                v5 = a;
                                v6 = a;
                                a.method2826(a, (boolean)a, v6.intValue10, v6.intValue3);
                                a.intValue11 = a;
                                a.longValue = Minecraft.getSystemTime();
                            } else {
                                if (a.intValue10 >= a && a.intValue10 <= a && a < 0) {
                                    v7 = a;
                                    v7.method2836(a.intValue10 - a, a.intValue3 - v7.intValue2 + (int)a.floatValue2 - 4);
                                    a = 0;
                                }
                                v5 = a;
                            }
                            a = v5.method2824();
                            a = a + 6;
                            if (a.intValue10 >= a && a.intValue10 <= a) {
                                a.floatValue3 = -1.0f;
                                a = a.method2828();
                                if (a < 1) {
                                    a = 1;
                                }
                                v8 = a;
                                v9 = a;
                                a = (int)((float)((v8.intValue6 - v8.intValue2) * (v9.intValue6 - v9.intValue2)) / (float)a.method2845());
                                v10 = a;
                                a = MathHelper.clamp_int(a, 32, v10.intValue6 - v10.intValue2 - 8);
                                v11 = a;
                                v8.floatValue3 /= (float)(v11.intValue6 - v11.intValue2 - a) / (float)a;
                                v12 = a;
                            } else {
                                a.floatValue3 = 1.0f;
                                v12 = a;
                            }
                            a.floatValue = v12 != 0 ? (float)a.intValue3 : -2.0f;
                        } else lbl-1000:
                        // 2 sources

                        {
                            a.floatValue = -2.0f;
                        }
                        break block16;
                    }
                    if (a.floatValue >= 0.0f) {
                        v13 = a;
                        a.floatValue2 -= ((float)v13.intValue3 - a.floatValue) * a.floatValue3;
                        a.floatValue = v13.intValue3;
                    }
                    break block16;
                }
                a.floatValue = -1.0f;
            }
            a = Mouse.getEventDWheel();
            if (a != 0) {
                if (a > 0) {
                    a = -1;
                    v14 = a;
                } else {
                    if (a < 0) {
                        a = 1;
                    }
                    v14 = a;
                }
                v14.floatValue2 += (float)(a * a.intValue4 / 2);
            }
        }
    }

    public void method2847(int n) {
        Class2325 a;
        this.intValue = n;
        a.intValue8 = this.intValue + a.intValue9;
    }

    public abstract int method2848();

    public void method2849(int a, int a2, int a3, int a4) {
        int a5;
        Class2325 a6;
        int a7 = a6.method2848();
        Tessellator a8 = Tessellator.getInstance();
        WorldRenderer a9 = a8.getWorldRenderer();
        int n = a5 = 0;
        while (n < a7) {
            int a10 = a2 + a5 * a6.intValue4 + a6.intValue12;
            int a11 = a6.intValue4 - 4;
            if (a10 > a6.intValue6 || a10 + a11 < a6.intValue2) {
                a6.method2835(a5, a, a10);
            }
            if (a6.flag2 && a6.method2852(a5)) {
                Class2325 class2325 = a6;
                int a12 = class2325.intValue + (class2325.intValue9 / 2 - a6.method2839() / 2);
                int a13 = class2325.intValue + a6.intValue9 / 2 + a6.method2839() / 2;
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.enableRescaleNormal();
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
                GlStateManager.disableNormalize();
            }
            a6.method2838(a5++, a, a10, a11, a3, a4);
            n = a5;
        }
    }

    public void method2850(GuiButton a) {
        if (a.enabled) {
            Class2325 a2;
            if (a.width == a2.intValue5) {
                Class2325 class2325 = a2;
                class2325.floatValue2 -= (float)(a2.intValue4 * 2 / 3);
                class2325.floatValue = -2.0f;
                class2325.method2837();
                return;
            }
            if (a.width == a2.intValue7) {
                Class2325 class2325 = a2;
                class2325.floatValue2 += (float)(a2.intValue4 * 2 / 3);
                class2325.floatValue = -2.0f;
                class2325.method2837();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void method2851(int n) {
        void a;
        Class2325 a2;
        Class2325 class2325 = a2;
        class2325.floatValue2 += (float)a;
        class2325.method2837();
        class2325.floatValue = -2.0f;
    }

    public abstract boolean method2852(int var1);
}

