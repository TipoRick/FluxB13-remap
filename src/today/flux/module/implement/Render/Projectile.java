/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.glu.Cylinder
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSnowball;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;
import today.flux.event.WorldRenderEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.GLUtils;

public class Projectile
extends Module {
    private List method924(AxisAlignedBB a) {
        int a2;
        ArrayList a3 = new ArrayList();
        AxisAlignedBB axisAlignedBB = a;
        int a4 = MathHelper.floor_double((axisAlignedBB.maxZ - 2.0) / 16.0);
        int a5 = MathHelper.floor_double((axisAlignedBB.minX + 2.0) / 16.0);
        int a6 = MathHelper.floor_double((axisAlignedBB.maxX - 2.0) / 16.0);
        int a7 = MathHelper.floor_double((axisAlignedBB.maxY + 2.0) / 16.0);
        int n = a2 = a4;
        while (n <= a5) {
            int n2 = a6;
            while (n2 <= a7) {
                int a8;
                Projectile a9;
                if (a9.mc.theWorld.createChunkProvider().chunkExists(a2, a8)) {
                    a9.mc.theWorld.getChunkFromChunkCoords(a2, a8).getEntitiesWithinAABBForEntity(a9.mc.thePlayer, a, a3, EntitySelectors.IS_STANDALONE);
                }
                n2 = ++a8;
            }
            n = ++a2;
        }
        return a3;
    }

    private void method925() {
        GL11.glBegin((int)1);
        GL11.glVertex3d((double)-0.5, (double)0.0, (double)0.0);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)0.0);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)-0.5);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)0.0);
        GL11.glVertex3d((double)0.5, (double)0.0, (double)0.0);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)0.0);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)0.5);
        GL11.glVertex3d((double)0.0, (double)0.0, (double)0.0);
        GL11.glEnd();
        Cylinder a = new Cylinder();
        GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
        Cylinder cylinder = a;
        cylinder.setDrawStyle(100011);
        cylinder.draw(0.5f, 0.5f, 0.0f, 256, 27);
    }

    public Projectile() {
        super("Projectile", Category.category5, false, new SubModule[0]);
        Projectile a;
    }

    /*
     * Unable to fully structure code
     */
    @EventTarget
    public void onEvent2897(WorldRenderEvent a) {
        block24: {
            a = false;
            a = 0.0f;
            a = 1.5f;
            a = 0.99f;
            if (a.mc.thePlayer.getItemInUse() == null) break block24;
            a = a.mc.thePlayer.getItemInUse().getItem();
            if (a instanceof ItemBow) {
                a = true;
                a = 0.05f;
                a = 0.3f;
                a = (float)a.mc.thePlayer.xpBarCap() / 20.0f;
                a = (a * a + a * 2.0f) / 3.0f;
                if ((double)v0 < 0.1) {
                    return;
                }
                if (a > 1.0f) {
                    a = 1.0f;
                }
                a = a * 3.0f;
                v1 = a;
            } else if (a instanceof ItemFishingRod) {
                a = 0.04f;
                a = 0.25f;
                a = 0.92f;
                v1 = a;
            } else if (ItemPotion.isEffectInstant(a.mc.thePlayer.getItemInUse().getMetadata())) {
                a = 0.05f;
                a = 0.25f;
                a = -20.0f;
                a = 0.5f;
                v1 = a;
            } else {
                if (!(a instanceof ItemSnowball || a instanceof ItemEnderPearl || a instanceof ItemEgg)) {
                    return;
                }
                a = 0.03f;
                a = 0.25f;
                v1 = a;
            }
            a = v1.mc.getRenderManager().getRenderPosY() - (double)(MathHelper.sqrt_float((float)(a.mc.thePlayer.clientBrand / 180.0f * 3.1415927f)) * 0.16f);
            v2 = a;
            a = v2.mc.getRenderManager().getRenderPosX() + (double)a.mc.thePlayer.getAbsorptionAmount() - 0.10000000149011612;
            v3 = a;
            a = v2.mc.getRenderManager().getViewerPosX() - (double)(MathHelper.cos((float)(v3.mc.thePlayer.clientBrand / 180.0f * 3.1415927f)) * 0.16f);
            a = (double)(-MathHelper.cos((float)(v3.mc.thePlayer.clientBrand / 180.0f * 3.1415927f)) * MathHelper.sqrt_float(a.mc.thePlayer.isJumping / 180.0f * 3.1415927f)) * (a != false ? 1.0 : 0.4);
            a = (double)(-MathHelper.cos((a.mc.thePlayer.isJumping + a) / 180.0f * 3.1415927f)) * (a != false ? 1.0 : 0.4);
            a = (double)(MathHelper.sqrt_float((float)(a.mc.thePlayer.clientBrand / 180.0f * 3.1415927f)) * MathHelper.sqrt_float(a.mc.thePlayer.isJumping / 180.0f * 3.1415927f)) * (a != false ? 1.0 : 0.4);
            v4 = a;
            v5 = a;
            v6 = a;
            a = MathHelper.sqrt_double(v4 * v4 + v5 * v5 + v6 * v6);
            a /= (double)a;
            a /= (double)a;
            a /= (double)a;
            a *= (double)a;
            a *= (double)a;
            a *= (double)a;
            a = null;
            a = false;
            a = false;
            GLUtils.method3108(true);
            GLUtils.method3123(new Color(206, 89, 255, 255).getRGB());
            GL11.glLineWidth((float)2.0f);
            GL11.glBegin((int)3);
            v7 = a;
            while (!v7 && a > 0.0) {
                a = new Vec3(a, a, a);
                a = new Vec3(a + a, a + a, a + a);
                a = a.mc.theWorld.rayTraceBlocks(a, a, false, true, false);
                a = new Vec3(a, a, a);
                a = new Vec3(a + a, a + a, a + a);
                if (a != null) {
                    a = true;
                    a = new Vec3(a.hitVec.zCoord, a.hitVec.yCoord, a.hitVec.xCoord);
                }
                a = new AxisAlignedBB(a - (double)a, a - (double)a, a - (double)a, a + (double)a, a + (double)a, a + (double)a);
                a = a.method924(a.contract(a, a, a).offset(1.0, 1.0, 1.0));
                v8 = a = 0;
                while (v8 < a.size()) {
                    a = (Entity)a.get(a);
                    if (a.isImmuneToExplosions() && a != a.mc.thePlayer && (a = a.getEntityBoundingBox().offset(a, a, a).calculateIntercept(a, a)) != null) {
                        a = true;
                        a = true;
                        a = a;
                    }
                    v8 = ++a;
                }
                a = new BlockPos(a += a, a += a, a += a);
                a = a.mc.theWorld.getBlockState(a).getBlock();
                if (a.getMaterial() == Material.coral) {
                    a *= 0.6;
                    a *= 0.6;
                    v9 = a *= 0.6;
                } else {
                    a *= (double)a;
                    a *= (double)a;
                    v9 = a *= (double)a;
                }
                a = v9 - (double)a;
                GL11.glVertex3d((double)(a - a.mc.getRenderManager().getRenderPosY()), (double)(a - a.mc.getRenderManager().getRenderPosX()), (double)(a - a.mc.getRenderManager().getViewerPosX()));
                v7 = a;
            }
            GL11.glEnd();
            GL11.glPushMatrix();
            GL11.glTranslated((double)(a - a.mc.getRenderManager().getRenderPosY()), (double)(a - a.mc.getRenderManager().getRenderPosX()), (double)(a - a.mc.getRenderManager().getViewerPosX()));
            if (a == null) ** GOTO lbl165
            a = a.sideHit.getFrontOffsetY();
            if (a == 1 && a instanceof ItemEnderPearl) {
                GLUtils.method3123(new Color(255, 248, 0, 255).getRGB());
                v10 = a;
            } else if (a == 2) {
                GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                v10 = a;
            } else if (a == 3) {
                GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                v10 = a;
            } else if (a == 4) {
                GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
                v10 = a;
            } else {
                if (a == 5) {
                    GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
                }
lbl165:
                // 4 sources

                v10 = a;
            }
            v10.method925();
            GL11.glPopMatrix();
            GLUtils.method3102(true);
        }
    }
}

