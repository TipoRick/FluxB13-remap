/*
 * Decompiled with CFR 0.152.
 */
package today.flux.gui.clickgui.classic.component;

import java.awt.Color;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.util.EnumChatFormatting;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import today.flux.Flux;
import today.flux.gui.Class359;
import today.flux.gui.Class793;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.misc.Class1576;
import today.flux.misc.Class1582;
import today.flux.misc.Class2438;
import today.flux.misc.Class3076;
import today.flux.utility.ChatUtils;
import today.flux.utility.Fonts;
import today.flux.utility.GLUtils;
import today.flux.utility.Wrapper;

public class PresetList
extends Component {
    private Class2438 class2438;
    private Class2438 class24382;
    private Class2438 class24383;
    private boolean flag;
    private int intValue;
    private boolean flag2;
    private float floatValue;
    private boolean flag3;
    private Class2438 class24384;
    private boolean flag4;

    private void method2808(int a) {
        Class1576 a2;
        PresetList a3;
        if (a3.flag2) {
            PresetList presetList = a3;
            presetList.intValue = (int)((float)a - a3.floatValue - a3.class2438.getFloatValue3()) / (int)(Fonts.fontRenderer5.method2691() + 2.0f);
            presetList.intValue = Math.max(0, a3.intValue);
            presetList.intValue = Math.min(Emitter$ExpectBlockMappingValue.method1416().size() - 1, a3.intValue);
        }
        if (a3.flag) {
            if (Emitter$ExpectBlockMappingValue.method1416().size() - 1 < a3.intValue) {
                return;
            }
            a2 = (Class1576)Emitter$ExpectBlockMappingValue.method1416().get(a3.intValue);
            Emitter$ExpectBlockMappingValue.method1410(a2);
            ChatUtils.method1044(new StringBuilder().insert(0, "Loaded preset ").append((Object)EnumChatFormatting.DARK_GRAY).append(a2.getText()).append(a3.method2812(a2)).toString());
        }
        if (a3.flag4) {
            Wrapper.mc.displayGuiScreen(new Class793(Flux.fluxClient.getClass359()));
        }
        if (a3.flag3 && a3.method2814()) {
            if (Emitter$ExpectBlockMappingValue.method1416().size() - 1 < a3.intValue) {
                return;
            }
            a2 = (Class1576)Emitter$ExpectBlockMappingValue.method1416().get(a3.intValue);
            Wrapper.mc.displayGuiScreen(new GuiYesNo((arg_0, arg_1) -> PresetList.method2813(a2, arg_0, arg_1), new StringBuilder().insert(0, "Are you sure you want to remove the preset? ").append((Object)EnumChatFormatting.DARK_GRAY).append(a2.getText()).toString(), "", 0));
        }
    }

    public void method2809() {
        PresetList a;
        PresetList presetList = a;
        PresetList presetList2 = a;
        a.flag3 = false;
        presetList2.flag2 = false;
        presetList2.flag = false;
        presetList.flag4 = false;
        presetList.flag3 = false;
    }

    public void method2810(int a, int a2, boolean a3) {
        PresetList a4;
        a4.flag3 = a4.method3007(a, a2) && a4.flag4.method3275(a, a2);
        a4.flag2 = Class1582.method1479(a, a2, a4.class2438) && a4.flag3;
        a4.flag = Class1582.method1479(a, a2, a4.class24382) && a4.flag3;
        a4.flag4 = Class1582.method1479(a, a2, a4.class24384) && a4.flag3;
        a4.flag3 = Class1582.method1479(a, a2, a4.class24383) && a4.flag3 && a4.method2814();
        if (a3 && !a4.flag2) {
            a4.method2808(a2);
        }
        a4.flag2 = a3;
    }

    public void method2811(int a, int a2, int a3) {
        PresetList a4;
        if (a3 == 0 || !Class1582.method1479(a, a2, a4.class2438)) {
            return;
        }
        a3 = a3 > 0 ? (int)(Fonts.fontRenderer5.method2691() + 2.0f) : -((int)(Fonts.fontRenderer5.method2691() + 2.0f));
        a4.floatValue += (float)a3;
        a4.floatValue = Math.max(a4.floatValue, (float)((int)((float)Emitter$ExpectBlockMappingValue.method1416().size() * -(Fonts.fontRenderer5.method2691() + 2.0f)) + (a4.class24384 - 19)));
        a4.floatValue = Math.min(0.0f, a4.floatValue);
    }

    private String method2812(Class1576 a) {
        String a2;
        String string = (Object)((Object)EnumChatFormatting.DARK_RED) + (a.getList().size() > 0 ? "Modules, " : "") + (a.getList2().size() > 0 ? "Settings, " : "") + (a.getMap().size() > 0 ? "Binds, " : "");
        void v0 = a2;
        a2 = v0.substring(0, v0.length() - 2);
        return (Object)((Object)EnumChatFormatting.GOLD) + " (" + a2 + (Object)((Object)EnumChatFormatting.GOLD) + ")";
    }

    private static void method2813(Class1576 a, boolean a2, int a3) {
        if (a2) {
            Emitter$ExpectBlockMappingValue.method1419(a.getText());
        }
        Wrapper.mc.displayGuiScreen(Flux.fluxClient.getClass359());
    }

    private boolean method2814() {
        PresetList a;
        if (Emitter$ExpectBlockMappingValue.method1416().size() - 1 < a.intValue) {
            return false;
        }
        if (!((Class1576)Emitter$ExpectBlockMappingValue.method1416().get(a.intValue)).getText().startsWith("#")) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public PresetList(Class3076 class3076, int n, int n2) {
        void a;
        void a2;
        void a3;
        PresetList a4;
        PresetList presetList = a4;
        super((Class3076)a3, (int)a2, (int)a, "PresetList");
        PresetList presetList2 = a4;
        a4.class2438 = new Class2438();
        PresetList presetList3 = a4;
        presetList2.class24382 = new Class2438();
        PresetList presetList4 = a4;
        a4.class24384 = new Class2438();
        PresetList presetList5 = a4;
        a4.class24383 = new Class2438();
        a4.flag3 = Class359.intValue7;
        presetList.class24384 = (Class2438)96;
        presetList.class24383 = "PresetList";
    }

    public void method2815(int a, int a2) {
        int a3;
        PresetList a4;
        PresetList presetList = a4;
        float a5 = presetList.intValue2 + 2;
        float a6 = presetList.intValue + 2;
        float a7 = 2.0f;
        GLUtils.method3121((float)presetList.intValue2 + a7, a6, (float)a4.flag3 - a7 * 2.0f, (float)(a4.class24384 - 18), 0.5f, new Color(0, 0, 0, 1).getRGB(), new Color(175, 175, 175, 220).getRGB());
        PresetList presetList2 = a4;
        presetList.class2438 = new Class2438((float)a4.intValue2 + a7, a6, (float)a4.flag3 - a7 * 2.0f, (float)(a4.class24384 - 18));
        GLUtils.method3099((float)presetList.intValue2 + a7, a6 + (float)(a4.class24384 - 18) - 0.5f, (float)a4.flag3 - a7 * 2.0f, (float)(a4.class24384 - 18) - 1.0f);
        int n = a3 = 0;
        while (n < Emitter$ExpectBlockMappingValue.method1416().size()) {
            Class1576 a8 = (Class1576)Emitter$ExpectBlockMappingValue.method1416().get(a3);
            if (a3 == a4.intValue) {
                GLUtils.method3117(a5 + 0.5f, a6 + 0.5f + a4.floatValue, (float)a4.flag3 - a7 * 2.0f - 1.0f, Fonts.fontRenderer5.method2696(a8.getText()) + 2.0f, new Color(0, 112, 255, 200).getRGB());
            }
            Fonts.fontRenderer5.method2690(a8.getText(), a5 + 2.0f, a6 + 2.0f + a4.floatValue, new Color(0xD5D5D5).getRGB());
            a6 += Fonts.fontRenderer5.method2696(a8.getText()) + 2.0f;
            n = ++a3;
        }
        GLUtils.method3131();
        PresetList presetList3 = a4;
        a6 = presetList3.intValue + presetList3.class24384 - 14;
        GLUtils.method3121(a5, a6, 24.0f, 12.0f, 0.5f, a4.flag ? GLUtils.method3101(Class359.intValue3, -30) : Class359.intValue3, new Color(14000830).getRGB());
        Fonts.fontRenderer5.method2690("Load", a5 + 4.0f, a6 + 2.0f, new Color(0xF8F8F8).getRGB());
        a4.class24382 = new Class2438(a5, a6, 24.0f, 12.0f);
        a5 = a4.intValue2 + 56;
        GLUtils.method3121(a5, a6, 12.0f, 12.0f, 0.5f, a4.flag4 ? GLUtils.method3101(Class359.intValue3, -30) : Class359.intValue3, new Color(14000830).getRGB());
        Fonts.fontRenderer5.method2690("+", a5 + 4.0f, a6 + 2.0f, new Color(0xF8F8F8).getRGB());
        a4.class24384 = new Class2438(a5, a6, 12.0f, 12.0f);
        a5 = a4.intValue2 + 42;
        if (a4.method2814()) {
            GLUtils.method3121(a5, a6, 12.0f, 12.0f, 0.5f, a4.flag3 ? GLUtils.method3101(Class359.intValue3, -30) : Class359.intValue3, new Color(14000830).getRGB());
            Fonts.fontRenderer5.method2690("-", a5 + 5.0f, a6 + 2.0f, new Color(0xF8F8F8).getRGB());
            PresetList presetList4 = a4;
            presetList4.class24383 = new Class2438(a5, a6, 12.0f, 12.0f);
        }
    }
}

