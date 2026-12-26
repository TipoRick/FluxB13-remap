/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package today.flux.misc;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.input.Mouse;
import today.flux.Flux;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.gui.clickgui.classic.component.PresetList;
import today.flux.misc.Class1566;
import today.flux.misc.Class1582;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class Class3076 {
    private boolean flag;
    public String text;
    private boolean flag2;
    public List list;
    public float floatValue;
    public int intValue;
    public int intValue2;
    private boolean flag3;
    public float floatValue2;
    private int intValue3;
    private float floatValue3;
    public String text2;
    public int intValue4;
    public float floatValue4;
    private int intValue5;
    public int intValue6;
    public int intValue7;
    public boolean flag4;
    private boolean flag5;
    public boolean flag6;
    private int intValue8;
    public Class1566 class1566;
    public float floatValue5;
    private int intValue9;

    public int getIntValue2() {
        Class3076 a;
        return a.intValue2;
    }

    private static void method3270(int a, int a2, PresetList a3) {
        a3.method2811(a, a2, Mouse.getEventDWheel());
    }

    public void method3271() {
        Component a;
        Class3076 a2;
        Iterator a3;
        int a4 = 0;
        int a5 = Class359.intValue2;
        Iterator iterator = a3 = a2.list.iterator();
        while (iterator.hasNext()) {
            a = (Component)a3.next();
            ((Component)a3.next()).intValue4 = a5;
            a5 = ((Component)a3.next()).intValue4 + (a.isFlag4() ? a.intValue6 : 0);
            a4 = Math.max(a4, a.intValue5);
            iterator = a3;
        }
        a2.intValue6 = Math.max(Class359.intValue11, a4);
        a3 = a2.list.iterator();
        Iterator iterator2 = a3;
        while (iterator2.hasNext()) {
            a = (Component)a3.next();
            iterator2 = a3;
            a.intValue5 = a2.intValue6;
        }
        Class3076 class3076 = a2;
        class3076.intValue2 = Math.min(Class359.intValue12, a5);
        class3076.intValue9 = a5 - Class359.intValue2;
        if (a2.intValue3 > a2.intValue9 - (Class359.intValue12 - Class359.intValue2)) {
            a2.intValue3 = a2.intValue9 - (Class359.intValue12 - Class359.intValue2);
        }
        if (a2.intValue3 < 0) {
            a2.intValue3 = 0;
        }
    }

    public void method3272() {
        Class3076 a;
        a.flag2 = false;
        a.flag = false;
        a.list.stream().filter(Class3076::method3277).forEach(Component::method3000);
    }

    public void method3273() {
        Class3076 a;
        ArrayList<Class3076> a2 = new ArrayList<Class3076>();
        a2.addAll(Flux.fluxClient.getClass359().list);
        a2.remove(a);
        a2.add(0, a);
        Flux.fluxClient.getClass359().list = a2;
    }

    public void method3274(int a, int a2, boolean a3) {
        Class3076 a4;
        if (a4.method3275(a, a2)) {
            int a5 = Mouse.getEventDWheel();
            if (a5 != 0) {
                Class3076 class3076;
                if (a5 > 0) {
                    a5 = -1;
                    class3076 = a4;
                } else {
                    if (a5 < 0) {
                        a5 = 1;
                    }
                    class3076 = a4;
                }
                class3076.intValue3 += a5 * Class359.intValue2;
                Class3076 class30762 = a4;
                if (class30762.intValue3 > class30762.intValue9 - (Class359.intValue12 - Class359.intValue2)) {
                    a4.intValue3 = a4.intValue9 - (Class359.intValue12 - Class359.intValue2);
                }
                if (a4.intValue3 < 0) {
                    a4.intValue3 = 0;
                }
            }
            a4.list.stream().filter(Class3076::method3283).map(Class3076::method3279).forEach(arg_0 -> Class3076.method3270(a, a2, arg_0));
        }
    }

    public boolean method3275(int a, int a2) {
        Class3076 a3;
        Class3076 a4 = null;
        for (Class3076 a5 : Flux.fluxClient.getClass359().list) {
            if (!a5.flag6 || !a5.method3281(a, a2)) continue;
            a4 = a5;
        }
        if (a4 != null && a4.text2.equals(a3.text2)) {
            return true;
        }
        return false;
    }

    public void method3276() {
    }

    private static boolean method3277(Component a) {
        if (a.isFlag5() && a.isFlag4()) {
            return true;
        }
        return false;
    }

    public int getIntValue6() {
        Class3076 a;
        return a.intValue6;
    }

    public Class3076(String a, int a2, int a3) {
        Class3076 a4;
        Class3076 class3076 = a4;
        Class3076 class30762 = a4;
        Class3076 class30763 = a4;
        Class3076 class30764 = a4;
        a4.list = new ArrayList();
        Class3076 class30765 = a4;
        class30764.class1566 = new Class1566(20);
        class30763.intValue = a2;
        class30763.intValue4 = a3;
        class30762.text = a;
        class3076.text2 = a;
        class30762.intValue6 = Class359.intValue11;
        class3076.intValue2 = Class359.intValue2;
    }

    private static PresetList method3279(Component a) {
        return (PresetList)a;
    }

    public void method3280(int a, int a2) {
        Class3076 a3;
        if (a3.flag) {
            if (a3.class1566.method1401() > 0.5) {
                a3.class1566.method1398(false);
            }
        } else if (a3.class1566.method1401() < 1.0) {
            a3.class1566.method1398(true);
        }
        Color a4 = new Color(Class359.intValue3);
        int a5 = new Color(a4.getRed(), a4.getGreen(), a4.getBlue(), (int)(a3.class1566.method1401() * 255.0)).getRGB();
        int a6 = Class359.intValue2;
        float f = 1.5f;
        Class3076 class3076 = a3;
        GLUtils.method3117((float)a3.intValue - 1.5f, class3076.intValue4, (float)a3.intValue6 + 3.0f, a6, a5);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableTexture2D();
        Class3076 class30762 = a3;
        Fonts.fontRenderer.method2687(class30762.text, class30762.intValue + (int)((double)(a3.intValue6 - 2) / 2.0), (float)(a3.intValue4 + a6 / 2) - Fonts.fontRenderer.method2696(a3.text) / 2.0f, 0xFFFFFF);
        int a7 = 0;
        for (Component a8 : class3076.list) {
            if (!a8.isFlag5() || !a8.isFlag4()) continue;
            a7 += a8.intValue6;
        }
        if (a3.flag4) {
            a7 = Class359.intValue12 - Class359.intValue2;
        }
        Class3076 class30763 = a3;
        Class3076 class30764 = a3;
        GLUtils.method3117(class30763.intValue, class30764.intValue4 + a6, a3.intValue6, a7, Class359.intValue5);
        GlStateManager.enableTexture2D();
        GLUtils.method3098(class30763.intValue, (float)a3.intValue4 + (float)((double)(a3.intValue2 - Class359.intValue2)) + (float)Class359.intValue2, a3.intValue6, a3.intValue2 - Class359.intValue2);
        class30763.floatValue4 = class30764.intValue;
        class30763.floatValue2 = (float)class30763.intValue4 + (float)((double)(a3.intValue2 - Class359.intValue2)) + (float)Class359.intValue2;
        class30763.floatValue5 = class30763.intValue6;
        class30763.floatValue = class30763.intValue2 - Class359.intValue2;
        for (Component a8 : class30763.list) {
            if (!a8.isFlag5()) continue;
            a8.method3001(a, a2);
        }
        if (a3.flag4) {
            Class3076 class30765 = a3;
            int a9 = (int)Class1582.method1487(a3.floatValue3, 0.0f, 1.0f, 1.0f, (float)(Class359.intValue12 - Class359.intValue2 - Class359.intValue10) - 1.0f) + class30765.intValue4 + Class359.intValue2;
            GLUtils.method3117(class30765.intValue + a3.intValue6 - Class359.intValue9 - 1, a9, Class359.intValue9, Class359.intValue10, Class359.intValue);
        }
        GLUtils.method3131();
    }

    public boolean method3281(int a, int a2) {
        Class3076 a3;
        Class3076 class3076 = a3;
        Class3076 class30762 = a3;
        return Class1582.method1488(a, a2, a3.intValue, a3.intValue4, class3076.intValue + class3076.intValue6, class30762.intValue4 + class30762.intValue2);
    }

    public boolean method3282(int a, int a2) {
        Class3076 a3;
        if (a3.flag4 && a3.method3275(a, a2)) {
            Class3076 class3076 = a3;
            Class3076 class30762 = a3;
            Class3076 class30763 = a3;
            if (Class1582.method1488(a, a2, class3076.intValue + class3076.intValue6 - Class359.intValue9, a3.intValue4 + Class359.intValue2, class30762.intValue + class30762.intValue6, class30763.intValue4 + class30763.intValue2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean method3283(Component a) {
        return a instanceof PresetList;
    }

    /*
     * Exception decompiling
     */
    public void method3284(int a, int a, boolean a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[DOLOOP]], but top level block is 1[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void method3285() {
        Class3076 a;
        Class3076 class3076 = a;
        class3076.intValue = Math.max(class3076.intValue, 0);
        class3076.intValue4 = Math.max(class3076.intValue4, 0);
        class3076.intValue = Math.min(class3076.intValue, GLUtils.method3122() - Class359.intValue11);
        class3076.intValue4 = Math.min(class3076.intValue4, GLUtils.method3100() - Class359.intValue2);
    }

    public void method3286(int a, int a2) {
        Iterator iterator;
        Class3076 a3;
        if (!a3.flag6) {
            a3.class1566.method1398(false);
        }
        if (a3.flag) {
            a3.intValue = a - a3.intValue5;
            a3.intValue4 = a2 - a3.intValue8;
        }
        a3.flag4 = a3.intValue9 + Class359.intValue2 > Class359.intValue12;
        Iterator iterator2 = iterator = a3.list.iterator();
        while (iterator2.hasNext()) {
            ((Component)iterator.next()).method2998(a, a2);
            iterator2 = iterator;
        }
        if (a3.flag4 && a3.flag3) {
            Class3076 class3076 = a3;
            class3076.floatValue3 = Class1582.method1487(a2 - class3076.intValue4, (float)(Class359.intValue2 + 3) + (float)Class359.intValue10 / 2.0f, (float)(Class359.intValue12 - 3) - (float)Class359.intValue10 / 2.0f, 0.0f, 1.0f);
            if (class3076.floatValue3 > 1.0f) {
                a3.floatValue3 = 1.0f;
            }
            if (a3.floatValue3 < 0.0f) {
                a3.floatValue3 = 0.0f;
            }
            Class3076 class30762 = a3;
            a3.intValue7 = (int)(a3.floatValue3 * (float)(class30762.intValue9 - (Class359.intValue12 - Class359.intValue2)));
            a3.intValue3 = class30762.intValue7;
        }
        Class3076 class3076 = a3;
        if (Math.abs(class3076.intValue3 - class3076.intValue7) < 4) {
            Class3076 class30763 = a3;
            class30763.intValue7 = class30763.intValue3;
            class30763.floatValue3 = (float)class30763.intValue7 / (float)(a3.intValue9 - (Class359.intValue12 - Class359.intValue2));
            return;
        }
        Class3076 class30764 = a3;
        if (class30764.intValue7 > class30764.intValue3) {
            Class3076 class30765 = a3;
            class30765.intValue7 -= 4;
            a3.floatValue3 = (float)class30765.intValue7 / (float)(a3.intValue9 - (Class359.intValue12 - Class359.intValue2));
            return;
        }
        Class3076 class30766 = a3;
        if (class30766.intValue7 < class30766.intValue3) {
            Class3076 class30767 = a3;
            class30767.intValue7 += 4;
            a3.floatValue3 = (float)class30767.intValue7 / (float)(a3.intValue9 - (Class359.intValue12 - Class359.intValue2));
        }
    }

    public static String method3287(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = 4 << 3 ^ 2;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 3;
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
}

