/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package today.flux.misc;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.ChatAllowedCharacters;
import net.minecraft.util.MathHelper;

public class Class2588
extends Gui {
    private int intValue;
    private int intValue2;
    private GuiPageButtonList$GuiResponder guiPageButtonList$GuiResponder;
    private int intValue3;
    private boolean flag;
    private boolean flag2;
    private final int intValue4;
    private Predicate predicate;
    private final int intValue5;
    private int intValue6;
    private final FontRenderer fontRenderer;
    private String text;
    private boolean flag3;
    private final int intValue7;
    public int intValue8;
    private int intValue9;
    private int intValue10;
    private boolean flag4;
    public int intValue11;
    private int intValue12;
    private boolean flag5;

    public int getIntValue() {
        Class2588 a;
        return a.intValue;
    }

    public void setGuiPageButtonList$GuiResponder(GuiPageButtonList$GuiResponder a) {
        a.guiPageButtonList$GuiResponder = a;
    }

    public void method2952() {
        Class2588 a;
        a.method2959(0);
    }

    public String getText() {
        Class2588 a;
        return a.text;
    }

    public int method2954(int a, int a2) {
        Class2588 a3;
        return a3.method2958(a, a2, true);
    }

    public int method2955(int n) {
        Class2588 a;
        Class2588 class2588 = a;
        return class2588.method2954(n, class2588.getIntValue10());
    }

    public void setFlag5(boolean a) {
        a.flag5 = a;
    }

    public boolean method2957(char a, int a2) {
        Class2588 a3;
        if (!a3.flag3) {
            return false;
        }
        if (GuiScreen.isKeyComboCtrlV(a2)) {
            Class2588 class2588 = a3;
            class2588.method2985();
            class2588.method2978(0);
            return true;
        }
        if (GuiScreen.isKeyComboCtrlX(a2)) {
            GuiScreen.sendChatMessage(a3.method2966());
            return true;
        }
        if (GuiScreen.isKeyComboCtrlA(a2)) {
            if (a3.flag) {
                a3.method2975(GuiScreen.getClipboardString());
            }
            return true;
        }
        if (GuiScreen.isKeyComboCtrlC(a2)) {
            Class2588 class2588 = a3;
            GuiScreen.sendChatMessage(class2588.method2966());
            if (class2588.flag) {
                a3.method2975("");
            }
            return true;
        }
        switch (a2) {
            case 14: {
                boolean bl = GuiScreen.isAltKeyDown();
                while (false) {
                }
                if (bl) {
                    if (a3.flag) {
                        a3.method2972(-1);
                    }
                } else if (a3.flag) {
                    a3.method2964(-1);
                }
                return true;
            }
            case 199: {
                Class2588 class2588 = a3;
                if (GuiScreen.doesGuiPauseGame()) {
                    class2588.method2978(0);
                } else {
                    class2588.method2952();
                }
                return true;
            }
            case 203: {
                if (GuiScreen.doesGuiPauseGame()) {
                    Class2588 class2588 = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        Class2588 class25882 = a3;
                        class2588.method2978(class25882.method2954(-1, class25882.getIntValue3()));
                    } else {
                        class2588.method2978(a3.getIntValue3() - 1);
                    }
                } else {
                    Class2588 class2588 = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        class2588.method2959(a3.method2955(-1));
                    } else {
                        class2588.method2976(-1);
                    }
                }
                return true;
            }
            case 205: {
                if (GuiScreen.doesGuiPauseGame()) {
                    Class2588 class2588 = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        Class2588 class25883 = a3;
                        class2588.method2978(class25883.method2954(1, class25883.getIntValue3()));
                    } else {
                        class2588.method2978(a3.getIntValue3() + 1);
                    }
                } else {
                    Class2588 class2588 = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        class2588.method2959(a3.method2955(1));
                    } else {
                        class2588.method2976(1);
                    }
                }
                return true;
            }
            case 207: {
                Class2588 class2588 = a3;
                if (GuiScreen.doesGuiPauseGame()) {
                    class2588.method2978(a3.text.length());
                } else {
                    class2588.method2985();
                }
                return true;
            }
            case 211: {
                if (GuiScreen.isAltKeyDown()) {
                    if (a3.flag) {
                        a3.method2972(1);
                    }
                } else if (a3.flag) {
                    a3.method2964(1);
                }
                return true;
            }
        }
        if (ChatAllowedCharacters.isAllowedCharacter(a)) {
            if (a3.flag) {
                a3.method2975(Character.toString(a));
            }
            return true;
        }
        return false;
    }

    public int method2958(int a, int a2, boolean a3) {
        int a4;
        int a5 = a2;
        boolean a6 = a < 0;
        int a7 = Math.abs(a);
        int n = a4 = 0;
        while (n < a7) {
            Class2588 a8;
            if (a6) {
                boolean bl = a3;
                while (bl && a5 > 0) {
                    if (a8.text.charAt(a5 - 1) != ' ') break;
                    bl = a3;
                    --a5;
                }
                int n2 = a5;
                while (n2 > 0) {
                    if (a8.text.charAt(a5 - 1) != ' ') {
                        n2 = --a5;
                        continue;
                    }
                    break;
                }
            } else {
                int a9 = a8.text.length();
                if (a5 == -1) {
                    a5 = a9;
                } else {
                    boolean bl = a3;
                    for (a5 = (v1603244).text.indexOf(32, a5); bl && a5 < a9; ++a5) {
                        if (a8.text.charAt(a5) == ' ') {
                            bl = a3;
                            continue;
                        }
                        break;
                    }
                }
            }
            n = ++a4;
        }
        return a5;
    }

    public void method2959(int a) {
        Class2588 a2;
        Class2588 class2588 = a2;
        class2588.intValue10 = a;
        int a3 = class2588.text.length();
        class2588.intValue10 = MathHelper.clamp_int(class2588.intValue10, 0, a3);
        class2588.method2978(class2588.intValue10);
    }

    private void method2960(int a, int a2, int a3, int a4) {
        Class2588 a5;
        if (a < a3) {
            int n = a;
            a = a3;
            a3 = n;
        }
        if (a2 < a4) {
            int n = a2;
            a2 = a4;
            a4 = n;
        }
        Class2588 class2588 = a5;
        if (a3 > class2588.intValue11 + class2588.intValue5) {
            Class2588 class25882 = a5;
            a3 = class25882.intValue11 + class25882.intValue5;
        }
        Class2588 class25883 = a5;
        if (a > class25883.intValue11 + class25883.intValue5) {
            Class2588 class25884 = a5;
            a = class25884.intValue11 + class25884.intValue5;
        }
        Tessellator a6 = Tessellator.getInstance();
        WorldRenderer a7 = a6.getWorldRenderer();
        GlStateManager.color(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableNormalize();
        GlStateManager.depthFunc(5387);
        WorldRenderer worldRenderer = a7;
        worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer.pos(a, a4, 0.0);
        a7.pos(a3, a4, 0.0);
        a7.pos(a3, a2, 0.0);
        a7.pos(a, a2, 0.0);
        a6.<clinit>();
        GlStateManager.enableLighting();
        GlStateManager.disableNormalize();
    }

    public void setFlag2(boolean a) {
        a.flag2 = a;
    }

    public void method2962(int a) {
        Class2588 a2;
        a2.intValue = a;
        if (a2.text.length() > a) {
            a2.text = a2.text.substring(0, a);
        }
    }

    public int getIntValue10() {
        Class2588 a;
        return a.intValue10;
    }

    public void method2964(int a) {
        Class2588 a2;
        if (a2.text.length() != 0) {
            Class2588 class2588 = a2;
            if (class2588.intValue3 != class2588.intValue10) {
                a2.method2975("");
                return;
            }
            boolean a3 = a < 0;
            Class2588 class25882 = a2;
            int a4 = a3 ? class25882.intValue10 + a : class25882.intValue10;
            Class2588 class25883 = a2;
            int a5 = a3 ? class25883.intValue10 : class25883.intValue10 + a;
            String a6 = "";
            if (a4 >= 0) {
                a6 = a2.text.substring(0, a4);
            }
            if (a5 < a2.text.length()) {
                a6 = new StringBuilder().insert(0, a6).append(a2.text.substring(a5)).toString();
            }
            a2.text = a6;
            if (a3) {
                a2.method2976(a);
            }
            if (a2.guiPageButtonList$GuiResponder != null) {
                Class2588 class25884 = a2;
                class25884.guiPageButtonList$GuiResponder.func_175319_a(class25884.intValue4, a2.text);
            }
        }
    }

    public void method2965(boolean a) {
        Class2588 a2;
        if (a && !a2.flag3) {
            a2.intValue6 = 0;
        }
        a2.flag3 = a;
    }

    public String method2966() {
        Class2588 a;
        Class2588 class2588 = a;
        int a2 = class2588.intValue10 < class2588.intValue3 ? a.intValue10 : a.intValue3;
        Class2588 class25882 = a;
        int a3 = class25882.intValue10 < class25882.intValue3 ? a.intValue3 : a.intValue10;
        return a.text.substring(a2, a3);
    }

    /*
     * Unable to fully structure code
     */
    public void method2967(int a, int a, int a) {
        if (a < a.intValue11) ** GOTO lbl-1000
        v0 = a;
        if (a >= v0.intValue11 + v0.intValue5 || a < a.intValue8) ** GOTO lbl-1000
        v1 = a;
        if (a < v1.intValue8 + v1.intValue7) {
            v2 = true;
        } else lbl-1000:
        // 3 sources

        {
            v2 = false;
        }
        a = v2;
        if (a.flag4) {
            a.method2965(a);
        }
        if (a.flag3 && a && a == 0) {
            a = a - a.intValue11;
            if (a.flag2) {
                a -= 4;
            }
            v3 = a;
            v4 = a;
            a = v3.fontRenderer.wrapFormattedStringToWidth(v3.text.substring(v4.intValue12), a.method2977());
            v3.method2959(v4.fontRenderer.wrapFormattedStringToWidth(a, a).length() + a.intValue12);
        }
    }

    public void method2968() {
        Class2588 a;
        ++a.intValue6;
    }

    public void setFlag(boolean a) {
        a.flag = a;
    }

    public boolean isFlag2() {
        Class2588 a;
        return a.flag2;
    }

    public void setIntValue2(int a) {
        a.intValue2 = a;
    }

    public void method2972(int a) {
        Class2588 a2;
        if (a2.text.length() != 0) {
            Class2588 class2588 = a2;
            if (class2588.intValue3 != class2588.intValue10) {
                a2.method2975("");
                return;
            }
            Class2588 class25882 = a2;
            class25882.method2964(class25882.method2955(a) - a2.intValue10);
        }
    }

    public void setIntValue9(int a) {
        a.intValue9 = a;
    }

    /*
     * Unable to fully structure code
     */
    public void method2974() {
        block12: {
            if (!a.isFlag5()) break block12;
            if (a.isFlag2()) {
                v0 = a;
                v1 = a;
                Class2588.drawRect(a.intValue11 - 1, a.intValue8 - 1, v0.intValue11 + a.intValue5 + 1, v1.intValue8 + v1.intValue7 + 1, -6250336);
                v2 = a;
                v3 = a;
                Class2588.drawRect(v0.intValue11, v2.intValue8, v2.intValue11 + a.intValue5, v3.intValue8 + v3.intValue7, -16777216);
            }
            var1_1 = a.flag != false ? a.intValue2 : a.intValue9;
            v4 = a;
            v5 = a;
            a = v4.intValue10 - v5.intValue12;
            a = v4.intValue3 - a.intValue12;
            v6 = a;
            a = v5.fontRenderer.wrapFormattedStringToWidth(v6.text.substring(v6.intValue12), a.method2977());
            a = a >= 0 && a <= a.length();
            if (!a.flag3) ** GOTO lbl-1000
            if (a.intValue6 / 6 % 2 == 0 && a) {
                v7 = true;
            } else lbl-1000:
            // 2 sources

            {
                v7 = false;
            }
            a = v7;
            v8 = a;
            a = a.flag2 ? v8.intValue11 + 4 : v8.intValue11;
            v9 = a;
            a = a.flag2 ? v9.intValue8 + (a.intValue7 - 8) / 2 : v9.intValue8;
            a = a;
            if (a > a.length()) {
                a = a.length();
            }
            if (a.length() > 0) {
                a = a ? a.substring(0, a) : a;
                a = a.fontRenderer.drawStringWithShadow(a, a, a, (int)a);
            }
            v10 = a;
            a = v10.intValue10 < v10.text.length() || a.text.length() >= a.getIntValue();
            a = a;
            if (!a) {
                a = a > 0 ? a + a.intValue5 : a;
                v11 = a;
            } else {
                if (a) {
                    v12 = a--;
                    a = v12 - 1;
                }
                v11 = a;
            }
            if (v11.length() > 0 && a && a < a.length()) {
                a = a.fontRenderer.drawStringWithShadow(a.substring(a), a, a, (int)a);
            }
            if (!a) ** GOTO lbl78
            if (a) {
                v13 = a;
                Gui.drawRect(v13, a - 1, v13 + 1, a + 1 + a.fontRenderer.FONT_HEIGHT, -3092272);
                v14 = a;
            } else {
                a.fontRenderer.drawStringWithShadow("_", a, a, (int)a);
lbl78:
                // 2 sources

                v14 = a;
            }
            if (v14 != a) {
                a = a + a.fontRenderer.getStringWidth(a.substring(0, a));
                a.method2960(a, a - 1, a - 1, a + 1 + a.fontRenderer.FONT_HEIGHT);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void method2975(String a) {
        int a2;
        Class2588 class2588;
        void a3;
        Class2588 a4;
        String a5 = "";
        String a6 = ChatAllowedCharacters.filterAllowedCharacters(a);
        Class2588 class25882 = a4;
        int a7 = class25882.intValue10 < class25882.intValue3 ? a4.intValue10 : a4.intValue3;
        Class2588 class25883 = a4;
        int n = class25883.intValue10 < class25883.intValue3 ? a4.intValue3 : a4.intValue10;
        Class2588 class25884 = a4;
        int a8 = a4.intValue - class25884.text.length() - (a7 - a3);
        if (class25884.text.length() > 0) {
            a5 = new StringBuilder().insert(0, a5).append(a4.text.substring(0, a7)).toString();
        }
        if (a8 < a6.length()) {
            a5 = new StringBuilder().insert(0, a5).append(a6.substring(0, a8)).toString();
            int n2 = a8;
            class2588 = a4;
        } else {
            a5 = new StringBuilder().insert(0, a5).append(a6).toString();
            class2588 = a4;
            a2 = a6.length();
        }
        if (class2588.text.length() > 0 && a3 < a4.text.length()) {
            a5 = new StringBuilder().insert(0, a5).append(a4.text.substring((int)a3)).toString();
        }
        if (a4.predicate.apply((Object)a5)) {
            Class2588 class25885 = a4;
            class25885.text = a5;
            class25885.method2976(a7 - a4.intValue3 + a2);
            if (class25885.guiPageButtonList$GuiResponder != null) {
                Class2588 class25886 = a4;
                class25886.guiPageButtonList$GuiResponder.func_175319_a(class25886.intValue4, a4.text);
            }
        }
    }

    public void method2976(int a) {
        Class2588 a2;
        Class2588 class2588 = a2;
        class2588.method2959(class2588.intValue3 + a);
    }

    public int method2977() {
        Class2588 a;
        if (a.isFlag2()) {
            return a.intValue5 - 8;
        }
        return a.intValue5;
    }

    public void method2978(int a) {
        Class2588 a2;
        int a3 = a2.text.length();
        if (a > a3) {
            a = a3;
        }
        if (a < 0) {
            a = 0;
        }
        a2.intValue3 = a;
        if (a2.fontRenderer != null) {
            Class2588 class2588;
            if (a2.intValue12 > a3) {
                a2.intValue12 = a3;
            }
            Class2588 class25882 = a2;
            int a4 = class25882.method2977();
            Class2588 class25883 = a2;
            int a5 = class25882.fontRenderer.wrapFormattedStringToWidth(class25883.text.substring(class25883.intValue12), a4).length() + a2.intValue12;
            if (a == a2.intValue12) {
                Class2588 class25884 = a2;
                a2.intValue12 -= class25884.fontRenderer.trimStringToWidth(class25884.text, a4, true).length();
            }
            if (a > a5) {
                Class2588 class25885 = a2;
                class2588 = class25885;
                class25885.intValue12 += a - a5;
            } else {
                if (a <= a2.intValue12) {
                    a2.intValue12 -= a2.intValue12 - a;
                }
                class2588 = a2;
            }
            class2588.intValue12 = MathHelper.clamp_int(a2.intValue12, 0, a3);
        }
    }

    public int getIntValue3() {
        Class2588 a;
        return a.intValue3;
    }

    public boolean isFlag5() {
        Class2588 a;
        return a.flag5;
    }

    public boolean isFlag3() {
        Class2588 a;
        return a.flag3;
    }

    public void method2982(String a) {
        Class2588 a2;
        if (a2.predicate.apply((Object)a)) {
            Class2588 class2588;
            if (a.length() > a2.intValue) {
                Class2588 class25882 = a2;
                class2588 = class25882;
                class25882.text = a.substring(0, class25882.intValue);
            } else {
                class2588 = a2;
                a2.text = a;
            }
            class2588.method2985();
        }
    }

    /*
     * WARNING - void declaration
     */
    public Class2588(int n, FontRenderer fontRenderer, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        Class2588 a6;
        Class2588 class2588 = a6;
        Class2588 class25882 = a6;
        Class2588 class25883 = a6;
        Class2588 class25884 = a6;
        Class2588 class25885 = a6;
        Class2588 class25886 = a6;
        Class2588 class25887 = a6;
        class25887.text = "";
        class25887.intValue = 32;
        class25886.flag2 = true;
        class25886.flag4 = true;
        class25885.flag = true;
        class25885.intValue2 = 0xE0E0E0;
        class25884.intValue9 = 0x707070;
        class25884.flag5 = true;
        class25884.predicate = Predicates.alwaysTrue();
        class25883.intValue4 = a5;
        class25883.fontRenderer = a4;
        class25882.intValue11 = a3;
        class25882.intValue8 = a2;
        class2588.intValue5 = a;
        class2588.intValue7 = n5;
    }

    public void setPredicate(Predicate a) {
        a.predicate = a;
    }

    public void setFlag4(boolean a) {
        a.flag4 = a;
    }

    public void method2985() {
        Class2588 a;
        Class2588 class2588 = a;
        class2588.method2959(class2588.text.length());
    }

    public int getIntValue4() {
        Class2588 a;
        return a.intValue4;
    }
}

