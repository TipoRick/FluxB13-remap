/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.EntityLivingBase;
import org.lwjgl.opengl.GL11;
import today.flux.Flux;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.KillAura;
import today.flux.module.implement.Render.ESP;

public class Tracers
extends Module {
    @EventTarget(\ue680=3)
    public void onEvent2897(WorldRenderEvent a) {
        Iterator iterator;
        Iterator iterator2 = iterator = Class1671.method1628().iterator();
        while (iterator2.hasNext()) {
            Tracers a2;
            EntityLivingBase a3 = (EntityLivingBase)iterator.next();
            if (!ESP.method1014(a3)) {
                iterator2 = iterator;
                continue;
            }
            Tracers tracers = a2;
            Tracers tracers2 = a2;
            EntityLivingBase entityLivingBase = a3;
            double a4 = a2.method681(entityLivingBase.prevCameraPitch, a3.movedDistance, a.getFloatValue(), a2.mc.getRenderManager().getRenderPosY());
            double a5 = tracers2.method681((double)entityLivingBase.attributeMap, (double)a3.entityLivingToAttack, a.getFloatValue(), a2.mc.getRenderManager().getRenderPosX());
            double a6 = tracers.method681(a3.prevPosZ, a3.limbSwingAmount, a.getFloatValue(), a2.mc.getRenderManager().getViewerPosX());
            GL11.glLoadIdentity();
            tracers2.mc.entityRenderer.renderRainSnow(a.getFloatValue());
            RenderUtil.method601(2.0f);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            float a7 = tracers.mc.thePlayer.getDistanceToEntity(a3);
            if (Flux.fluxClient.getClass1452().method1087(a3.getSplashSound())) {
                GlStateManager.color(0.3f, 0.3f, 1.0f, 0.7f);
            } else if (Class2798.killAura.isEnabled() && KillAura.entityLivingBase == a3) {
                GlStateManager.color(1.0f, 1.0f, 0.0f, 1.0f);
            } else if (a7 <= 32.0f) {
                GlStateManager.color(1.0f, a7 / 32.0f, a7 / 32.0f, 0.7f);
            } else {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 0.7f);
            }
            GL11.glBegin((int)1);
            GL11.glVertex3d((double)0.0, (double)Minecraft.getMinecraft().thePlayer.getAbsorptionAmount(), (double)0.0);
            GL11.glVertex3d((double)a4, (double)(a5 + 1.0), (double)a6);
            GL11.glEnd();
            RenderUtil.method641();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    private double method681(double d, double d2, float f, double d3) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        return (double)(v0 + (d2 - v0) * (double)a2 - a);
    }

    public Tracers() {
        super("Tracers", Category.category5, false, new SubModule[0]);
        Tracers a;
    }
}

