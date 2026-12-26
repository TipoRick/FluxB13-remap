/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.gui.altMgr;

import java.awt.Color;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;
import today.flux.gui.Class1783;
import today.flux.gui.altMgr.AltListBase;
import today.flux.misc.Class2422;
import today.flux.misc.Class483;

public class AltManagerScreen
extends AltListBase {
    private int intValue;
    public static int intValue2;
    public static int intValue3;
    public static ArrayList list;
    private Class1783 class1783;

    static {
        list = new ArrayList();
    }

    public boolean method276(int a) {
        AltManagerScreen a2;
        if (a2.intValue == a) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void method277(int a, int a2, int a3, int a4, int a5, int a6) {
        String a7;
        Class483 a8 = (Class483)list.get(a);
        GL11.glDisable((int)3553);
        GL11.glDisable((int)2884);
        GL11.glEnable((int)3042);
        if (Minecraft.getMinecraft().getSession().getUsername().equals(a8.getText())) {
            void a9;
            float f = 0.3f - MathHelper.wrapAngleTo180_float(MathHelper.cos((float)(Minecraft.getSystemTime() % 10000L) / 10000.0f * (float)Math.PI * 2.0f) * 0.15f);
            GL11.glColor4f((float)0.0f, (float)1.0f, (float)0.0f, (float)a9);
            GL11.glBegin((int)7);
            GL11.glVertex2d((double)(a2 - 2), (double)(a3 - 2));
            GL11.glVertex2d((double)(a2 - 2 + 220), (double)(a3 - 2));
            GL11.glVertex2d((double)(a2 - 2 + 220), (double)(a3 - 2 + 30));
            GL11.glVertex2d((double)(a2 - 2), (double)(a3 - 2 + 30));
            GL11.glEnd();
        }
        GL11.glEnable((int)3553);
        GL11.glEnable((int)2884);
        GL11.glDisable((int)3042);
        Class2422.method1925(a8.method2140(), a2 + 1, a3 + 1, 24, 24, Class1783.altManagerScreen.method276(list.indexOf(a8)));
        Class483 class483 = a8;
        Minecraft.getMinecraft().standardGalacticFontRenderer.drawString(new StringBuilder().insert(0, "Name: ").append(class483.method2140()).toString(), a2 + 31, a3 + 3, new Color(0xF8FF00).getRGB());
        String string = a7 = class483.isFlag2() ? "\u00a78Cracked" : "\u00a72Premium";
        if (a8.isFlag3()) {
            a7 = new StringBuilder().insert(0, a7).append("\u00a7r, \u00a7eStarred").toString();
        }
        if (a8.isFlag()) {
            a7 = new StringBuilder().insert(0, a7).append("\u00a7r, \u00a7cUnchecked").toString();
        }
        Minecraft.getMinecraft().standardGalacticFontRenderer.drawString(a7, a2 + 31, a3 + 15, new Color(0xF8FF00).getRGB());
    }

    public static void method278() {
        int a;
        ArrayList a2 = new ArrayList();
        intValue3 = 0;
        intValue2 = 0;
        int n = a = 0;
        while (n < list.size()) {
            if (((Class483)list.get(a)).isFlag3()) {
                a2.add(list.get(a));
            }
            n = ++a;
        }
        int n2 = a = 0;
        while (n2 < list.size()) {
            if (!((Class483)list.get(a)).isFlag2() && !((Class483)list.get(a)).isFlag3()) {
                a2.add(list.get(a));
            }
            n2 = ++a;
        }
        int n3 = a = 0;
        while (n3 < list.size()) {
            if (((Class483)list.get(a)).isFlag2() && !((Class483)list.get(a)).isFlag3()) {
                a2.add(list.get(a));
            }
            n3 = ++a;
        }
        int n4 = a = 0;
        while (n4 < a2.size()) {
            int a3;
            int n5 = a3 = 0;
            while (n5 < a2.size()) {
                if (a != a3 && ((Class483)a2.get(a)).getText3().equals(((Class483)a2.get(a3)).getText3()) && ((Class483)a2.get(a)).isFlag2() == ((Class483)a2.get(a3)).isFlag2()) {
                    a2.remove(a3);
                }
                n5 = ++a3;
            }
            n4 = ++a;
        }
        int n6 = a = 0;
        while (n6 < a2.size()) {
            if (((Class483)a2.get(a)).isFlag2()) {
                ++intValue2;
            } else {
                ++intValue3;
            }
            n6 = ++a;
        }
        list = a2;
    }

    public int method279() {
        AltManagerScreen a;
        if (a.intValue > list.size()) {
            a.intValue = list.size();
        }
        return a.intValue;
    }

    public int method280() {
        return list.size();
    }

    /*
     * WARNING - void declaration
     */
    public AltManagerScreen(Minecraft minecraft, Class1783 class1783) {
        void a;
        AltManagerScreen a2;
        void a3;
        void v0 = a3;
        super((Minecraft)a, v0.eventButton, v0.width, 36, a3.width - 56, 30);
        a2.class1783 = class1783;
    }

    public void method281() {
    }

    /*
     * WARNING - void declaration
     */
    public void method282(int n, boolean bl, int n2, int n3) {
        void a;
        a2.intValue = a;
        if (bl) {
            AltManagerScreen a2;
            a2.class1783.method2410(new GuiButton(0, 0, 0, null));
        }
    }
}

