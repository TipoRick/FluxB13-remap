/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1671;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class ItemESP
extends Module {
    @EventTarget
    public void onEvent2897(WorldRenderEvent a) {
        Iterator iterator;
        Iterator iterator2 = iterator = Class1671.method1625().iterator();
        while (iterator2.hasNext()) {
            ItemESP a2;
            Entity a3 = (Entity)iterator.next();
            if (!(a3 instanceof EntityItem)) {
                iterator2 = iterator;
                continue;
            }
            Entity entity = a3;
            Entity entity2 = a3;
            double a4 = entity.motionX - 0.2 + (entity2.lastTickPosX - 0.2 - (a3.motionX - 0.2)) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosY();
            double a5 = entity2.lastTickPosY + (a3.motionY - a3.lastTickPosY) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosX();
            double a6 = entity.prevPosZ - 0.2 + (a3.posZ - 0.2 - (a3.prevPosZ - 0.2)) * (double)a.getFloatValue() - a2.mc.getRenderManager().getViewerPosX();
            GL11.glPushMatrix();
            GL11.glColor4d((double)1.0, (double)1.0, (double)1.0, (double)0.0);
            RenderUtil.method651(new AxisAlignedBB(a4, a5, a6, a4 + 0.4, a5 + 0.4, a6 + 0.4));
            RenderUtil.method606();
            RenderUtil.method651(new AxisAlignedBB(a4, a5, a6, a4 + 0.4, a5 + 0.4, a6 + 0.4));
            RenderUtil.method616();
            RenderUtil.method651(new AxisAlignedBB(a4, a5, a6, a4 + 0.4, a5 + 0.4, a6 + 0.4));
            RenderUtil.method628();
            RenderUtil.method617(new Color(11404799).getRGB());
            RenderUtil.method651(new AxisAlignedBB(a4, a5, a6, a4 + 0.4, a5 + 0.4, a6 + 0.4));
            RenderUtil.method661();
            GL11.glColor4d((double)1.0, (double)1.0, (double)1.0, (double)1.0);
            GL11.glPopMatrix();
            iterator2 = iterator;
        }
    }

    public ItemESP() {
        super("ItemESP", Category.category5, false, new SubModule[0]);
        ItemESP a;
    }
}

