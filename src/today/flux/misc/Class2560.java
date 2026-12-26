/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.lang.reflect.Field;
import java.util.Map;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.entity.EntityLivingBase;
import today.flux.misc.Class855;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class Class2560
extends RenderPlayer {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Map method2923(RenderManager a) {
        try {
            int a2;
            Field[] a3 = ReflectionUtil.method2659(RenderManager.class, Map.class);
            int n = a2 = 0;
            while (n < a3.length) {
                Map a4 = (Map)a3[a2].get(a);
                if (a4 != null && a4.get("default") instanceof RenderPlayer) {
                    return a4;
                }
                n = ++a2;
            }
            return null;
        }
        catch (Exception a5) {
            SystemInfo.method2481("Error getting RenderManager.mapRenderTypes");
            SystemInfo.method2481(new StringBuilder().insert(0, a5.getClass().getName()).append(": ").append(a5.getMessage()).toString());
            return null;
        }
    }

    public Class2560(RenderManager a, boolean a2) {
        super(a, a2);
        Class2560 a3;
    }

    /*
     * WARNING - void declaration
     */
    public void method2925(AbstractClientPlayer abstractClientPlayer, float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        Class2560 a9;
        Class2560 class2560 = a9;
        super.renderLayers((EntityLivingBase)a8, (float)a7, (float)a6, (float)a5, (float)a4, (float)a3, (float)a2, (float)a);
        class2560.method2926(abstractClientPlayer, (float)a, (float)a5);
    }

    public void method2926(EntityLivingBase a, float a2, float a3) {
        if (a instanceof AbstractClientPlayer) {
            Class2560 a4;
            AbstractClientPlayer a5 = (AbstractClientPlayer)a;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.enableCull();
            Class855.method2266((ModelBiped)a4.smallArms, a5, a2, a3);
        }
    }

    public static void method2927() {
        RenderManager a = SystemInfo.method2588().getRenderManager();
        Map a2 = Class2560.method2923(a);
        if (a2 == null) {
            SystemInfo.method2481("RenderPlayerOF init() failed: RenderManager.MapRenderTypes not found");
            return;
        }
        a2.put("default", new Class2560(a, false));
        a2.put("slim", new Class2560(a, true));
    }
}

