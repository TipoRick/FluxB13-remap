/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MovementInput;
import org.lwjgl.opengl.GL11;
import today.flux.event.OldUIRenderEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class Class1609
extends Module {
    public Class1609() {
        super(MovementInput.method163("'V2N\u0014t\u0015E\u0000k"), Category.category5, false, new SubModule[0]);
        Class1609 a;
    }

    /*
     * WARNING - void declaration
     */
    private void method1540() {
        void a;
        Class1609 a2;
        if (a2.mc.gameSettings.intValue23 != 0) {
            return;
        }
        GlStateManager.enableColorMaterial();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);
        int a3 = (int)(a2.mc.thePlayer.getSoundPitch() / a2.mc.thePlayer.getAIMoveSpeed() * 100.0f);
        if (a3 <= 10) {
            GL11.glColor4f((float)0.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        } else if (a3 <= 20) {
            GL11.glColor4f((float)0.0f, (float)0.8f, (float)0.8f, (float)1.0f);
        } else if (a3 <= 50) {
            GL11.glColor4f((float)0.0f, (float)0.5f, (float)0.5f, (float)1.0f);
        } else {
            GL11.glColor4f((float)0.0f, (float)0.0f, (float)0.0f, (float)0.0f);
        }
        ScaledResolution a4 = new ScaledResolution(Minecraft.getMinecraft());
        a2.mc.getTextureManager().deleteTexture(GuiIngame.vignetteTexPath);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a;
        ScaledResolution scaledResolution = a4;
        void v3 = a;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(0.0, a4.getScaleFactor(), -90.0).tex(0.0, 1.0).noColor();
        a.pos(scaledResolution.getScaledWidth(), a4.getScaleFactor(), -90.0).tex(1.0, 1.0).noColor();
        v1.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).noColor();
        v1.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).noColor();
        tessellator.<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.disableLighting();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
    }

    @EventTarget
    private void onEvent1010(OldUIRenderEvent a) {
        Class1609 a2;
        a2.method1540();
    }
}

