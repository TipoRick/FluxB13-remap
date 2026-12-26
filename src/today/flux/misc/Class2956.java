/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import java.awt.Color;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.util.EnumChatFormatting;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.resolver.Resolver$1;
import today.flux.Flux;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1528;
import today.flux.misc.Class969;
import today.flux.module.Module;
import today.flux.module.implement.Render.Hud;
import today.flux.utility.Fonts;

public class Class2956
implements Resolver$1 {
    private float floatValue;
    private Class1528 class1528;
    public int intValue = 500;

    public void method2029() {
        Iterator iterator;
        List a;
        Class2956 a2;
        if (a2.floatValue > 1.0f) {
            a2.floatValue = 0.0f;
        }
        Class2956 class2956 = a2;
        class2956.floatValue += 0.001f * ((float)a2.class1528.method1329() * 0.4f);
        class2956.class1528.method1330();
        GL11.glPushMatrix();
        Flux.color = Color.getHSBColor(class2956.floatValue, 0.5f, 1.0f);
        List list = a = Flux.fluxClient.getClass2798().getList().stream().filter(Class2956::method2031).sorted(Comparator.comparing(Class2956::method2030)).collect(Collectors.toList());
        Collections.reverse(list);
        float a3 = a2.floatValue;
        float a4 = 4.0f;
        Iterator iterator2 = iterator = list.iterator();
        while (iterator2.hasNext()) {
            Module a5 = (Module)iterator.next();
            String a6 = a5.getDisplayName();
            if (a5.getDisplayName().equals(a5.getName()) && a5.isRegistered()) {
                a6 = new StringBuilder().insert(0, a5.getName()).append(" ").append((Object)EnumChatFormatting.DARK_RED).append(a5.getModeName()).toString();
            }
            if (a3 > 1.0f) {
                a3 -= 1.0f;
            }
            Color a7 = Color.getHSBColor(a3, 0.5f, 1.0f);
            a3 += 0.04f;
            float a8 = (float)RenderUtil.method599().getScaledWidth() - Fonts.fontRenderer3.method2695(a6) - 4.5f;
            float a9 = 3.0f;
            RenderUtil.method622(a8 - 3.0f + 0.5f, (double)a4 - 1.0, a8 + Fonts.fontRenderer3.method2695(a6) + 3.0f + 5.0f, (double)(a4 + Fonts.fontRenderer3.method2696(a6)) + 1.0, new Color(0, 0, 0, 130));
            RenderUtil.method622((double)RenderUtil.method599().getScaledWidth() - 1.5, (double)a4 - 1.0, RenderUtil.method599().getScaledWidth(), (double)(a4 + Fonts.fontRenderer3.method2696(a6)) + 1.0, a7);
            Fonts.fontRenderer3.method2690(a6, a8, a4, a7.getRGB());
            a4 += Fonts.fontRenderer3.method2696(a6) + 2.0f;
            iterator2 = iterator;
        }
        GL11.glPopMatrix();
    }

    private static Float method2030(Module a) {
        return Float.valueOf(Fonts.fontRenderer3.method2695(a.getFormattedName()));
    }

    private static boolean method2031(Module a) {
        if (!Class969.method2290().contains(a.getClass()) && a.isEnabled() && a.getClass() != Hud.class) {
            return true;
        }
        return false;
    }

    public void method2032() {
        Class2956 a;
        Fonts.fontRenderer2.method2693("Flux", 3.0f, 2.0f, Color.getHSBColor(a.floatValue, 0.5f, 1.0f).getRGB());
    }

    public String method2033() {
        return "Default";
    }

    public Class2956() {
        Class2956 a;
        Class2956 class2956 = a;
        a.class1528 = new Class1528();
    }
}

