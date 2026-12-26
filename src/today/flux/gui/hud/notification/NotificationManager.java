/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.hud.notification;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.EnumChatFormatting;
import today.flux.event.Event365;
import today.flux.misc.Class1528;
import today.flux.misc.Class734;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class NotificationManager {
    private static float floatValue;
    private static Class1528 class1528;
    private static List list;
    private boolean flag = true;

    static {
        list = new ArrayList();
        class1528 = new Class1528();
    }

    public static void method2305(String a) {
        if (list.stream().noneMatch(arg_0 -> NotificationManager.method2312(a, arg_0))) {
            list.add(new Class734(a, 1));
        }
    }

    public NotificationManager() {
        NotificationManager a;
    }

    public static void method2306() {
        list.forEach(Class734::method317);
    }

    private static boolean method2307(String a, Class734 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    public static void method2308(String a) {
        if (list.stream().noneMatch(arg_0 -> NotificationManager.method2307(a, arg_0))) {
            list.add(new Class734(a, 0));
        }
    }

    public static void method2309() {
        int a;
        int n = a = 0;
        while (n < list.size()) {
            Class734 a2 = (Class734)list.get(a);
            a2.getClass1566().method1398(a2.getIntValue2() > 0);
            float a3 = 140.0f;
            float a4 = 25.0f;
            float a5 = (float)(GLUtils.method3100() - 50) - (float)a * (a4 + 5.0f) - floatValue;
            float a6 = (float)((double)GLUtils.method3122() - a2.getClass1566().method1401() * (double)a3);
            Color a7 = a2.getIntValue() == 0 ? new Color(200, 200, 200, 200) : new Color(255, 33, 45, 225);
            GLUtils.method3107(a6, a5, a3 + 5.0f, a4, 0.5f, new Color(0, 0, 0, 150), a7);
            Fonts.fontRenderer3.method2690(a2.getText(), a6 + 8.0f, a5 + 8.0f, new Color(255, 255, 255).getRGB());
            n = ++a;
        }
        if (list.removeIf(NotificationManager::method2311)) {
            floatValue += 30.0f;
        }
        if (floatValue > 0.0f && class1528.method1328(10.0)) {
            floatValue -= 3.0f;
            class1528.method1330();
        }
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        NotificationManager a2;
        if (a2.flag && (double)(Wrapper.mc.thePlayer.getSoundPitch() / Wrapper.mc.thePlayer.getAIMoveSpeed()) <= 0.3 && Wrapper.mc.thePlayer.getLastAttackerTime() > 0) {
            a2.flag = false;
            NotificationManager.method2305((Object)((Object)EnumChatFormatting.RED) + "YOUR HP IS LOW!");
            return;
        }
        if ((double)(Wrapper.mc.thePlayer.getSoundPitch() / Wrapper.mc.thePlayer.getAIMoveSpeed()) > 0.3) {
            a2.flag = true;
        }
    }

    private static boolean method2311(Class734 a) {
        if (a.getIntValue2() <= 0 && a.getClass1566().method1401() == 0.0) {
            return true;
        }
        return false;
    }

    private static boolean method2312(String a, Class734 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }
}

