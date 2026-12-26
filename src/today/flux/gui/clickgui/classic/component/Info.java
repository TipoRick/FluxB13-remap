/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import net.minecraft.client.Minecraft;
import today.flux.gui.Class359;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class3076;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;

public class Info
extends Component {
    public boolean flag;

    public void method1928(int a, int a2, boolean a3) {
    }

    /*
     * WARNING - void declaration
     */
    public Info(Class3076 class3076, int n, int n2, String string) {
        void a;
        void a2;
        void a3;
        void a4;
        Info a5;
        Info info = a5;
        Info info2 = a5;
        super((Class3076)a4, (int)a3, (int)a2, (String)a);
        info2.flag = false;
        a5.intValue5 = Math.max(Class359.intValue11, a4.intValue6);
        info2.intValue6 = Class359.intValue11;
        info.text3 = "Info";
        info.flag = false;
    }

    /*
     * WARNING - void declaration
     */
    public void method1929(int a, int a2) {
        void a3;
        Info a4;
        float f = Fonts.fontRenderer3.method2696(a4.text2);
        Info info = a4;
        int a5 = info.intValue;
        String a6 = new StringBuilder().insert(0, "X:").append((int)Minecraft.getMinecraft().thePlayer.statWriter).append(" Y:").append((int)Minecraft.getMinecraft().thePlayer.renderOffsetY).append(" Z:").append((int)Minecraft.getMinecraft().thePlayer.limbSwingAmount).toString();
        Info info2 = a4;
        GLUtils.method3117(info.intValue2, a5, info2.intValue5, 14.0f, Class359.intValue5);
        float f2 = a5 + 7;
        a5 += 14;
        Fonts.fontRenderer3.method2690(a6, a4.intValue2 + 2, f2 - a3 / 2.0f, 0xFFFFFF);
        a4.intValue6 = (a5 += 14) - a4.intValue;
        if (!info2.flag) {
            a4.flag = true;
            a4.flag.method3271();
        }
    }
}

