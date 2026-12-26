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
import today.flux.misc.Class969;
import today.flux.module.Module;
import today.flux.module.implement.Render.Hud;
import today.flux.utility.Fonts;

public class Class2843
implements Resolver$1 {
    private static Float method3198(Module a) {
        return Float.valueOf(Fonts.fontRenderer3.method2695(a.getFormattedName()));
    }

    public String method3199() {
        return "Color";
    }

    private static boolean method3200(Module a) {
        if (!Class969.method2290().contains(a.getClass()) && a.isEnabled() && a.getClass() != Hud.class) {
            return true;
        }
        return false;
    }

    public Class2843() {
        Class2843 a;
    }

    /*
     * WARNING - void declaration
     */
    public void method3201() {
        Iterator iterator;
        void a;
        GL11.glPushMatrix();
        List list = Flux.fluxClient.getClass2798().getList().stream().filter(Class2843::method3200).sorted(Comparator.comparing(Class2843::method3198)).collect(Collectors.toList());
        void v0 = a;
        Collections.reverse(v0);
        float a2 = 4.0f;
        Iterator iterator2 = iterator = v0.iterator();
        while (iterator2.hasNext()) {
            Module a3 = (Module)iterator.next();
            String a4 = a3.getDisplayName();
            if (a3.getDisplayName().equals(a3.getName()) && a3.isRegistered()) {
                a4 = new StringBuilder().insert(0, a3.getName()).append(" ").append((Object)EnumChatFormatting.DARK_RED).append(a3.getModeName()).toString();
            }
            Color a5 = Color.getHSBColor(Hud.hue.getFloatValue().floatValue(), Hud.saturation.getFloatValue().floatValue(), Hud.brightness.getFloatValue().floatValue());
            float a6 = (float)RenderUtil.method599().getScaledWidth() - Fonts.fontRenderer3.method2695(a4) - 4.5f;
            float a7 = 3.0f;
            RenderUtil.method622(a6 - 3.0f + 0.5f, (double)a2 - 1.0, a6 + Fonts.fontRenderer3.method2695(a4) + 3.0f + 5.0f, (double)(a2 + Fonts.fontRenderer3.method2696(a4)) + 1.0, new Color(0, 0, 0, 130));
            RenderUtil.method622((double)RenderUtil.method599().getScaledWidth() - 1.5, (double)a2 - 1.0, RenderUtil.method599().getScaledWidth(), (double)(a2 + Fonts.fontRenderer3.method2696(a4)) + 1.0, a5);
            Fonts.fontRenderer3.method2690(a4, a6, a2, a5.getRGB());
            a2 += Fonts.fontRenderer3.method2696(a4) + 2.0f;
            iterator2 = iterator;
        }
        GL11.glPopMatrix();
    }

    public void method3202() {
        Fonts.fontRenderer2.method2693("Flux", 3.0f, 2.0f, Color.getHSBColor(Hud.hue.getFloatValue().floatValue(), Hud.saturation.getFloatValue().floatValue(), Hud.brightness.getFloatValue().floatValue()).getRGB());
    }
}

