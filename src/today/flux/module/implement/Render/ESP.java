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
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAmbientCreature;
import net.minecraft.entity.passive.EntityWaterMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.AxisAlignedBB;
import org.lwjgl.opengl.GL11;
import today.flux.event.Event365;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1671;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.ModeValue;

public class ESP
extends Module {
    public static BooleanValue mob;
    public static BooleanValue player;
    public static ModeValue mode;
    public static BooleanValue invisible;

    public static boolean method1014(EntityLivingBase a) {
        if (a == null) {
            return false;
        }
        if (a instanceof EntitySlime) {
            return false;
        }
        if (a.prevMovedDistance != false || a.lastAttackerTime != 0) {
            return false;
        }
        if (a.isInvisible() && !invisible.getValue().booleanValue()) {
            return false;
        }
        if (a instanceof EntityPlayer && !player.getValue().booleanValue()) {
            return false;
        }
        if ((a instanceof EntityMob || a instanceof EntityWaterMob || a instanceof EntityCreature || a instanceof EntityAmbientCreature || a instanceof EntityArmorStand || a instanceof EntityGhast) && !mob.getValue().booleanValue()) {
            return false;
        }
        return true;
    }

    static {
        String[] stringArray = new String[4];
        stringArray[0] = "Outline";
        stringArray[1] = "2DBox";
        stringArray[2] = "3DBox";
        stringArray[3] = "Cylinder";
        mode = new ModeValue("ESP", "Mode", "2DBox", stringArray);
        invisible = new BooleanValue("ESP", "Invisible", false);
        player = new BooleanValue("ESP", "Player", true);
        mob = new BooleanValue("ESP", "Mob", false);
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    private void onEvent2897(WorldRenderEvent a) {
        block11: {
            Iterator iterator;
            ESP a2;
            block12: {
                Iterator iterator2;
                if (!mode.getValue().equals("3DBox")) break block12;
                Iterator iterator3 = iterator2 = Class1671.method1622().iterator();
                while (iterator3.hasNext()) {
                    EntityLivingBase a3 = (EntityLivingBase)iterator2.next();
                    if (!ESP.method1014(a3)) {
                        iterator3 = iterator2;
                        continue;
                    }
                    EntityLivingBase entityLivingBase = a3;
                    EntityLivingBase entityLivingBase2 = a3;
                    float a4 = entityLivingBase.prevCameraPitch + (entityLivingBase2.movedDistance - a3.prevCameraPitch) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosY();
                    reference var6_12 = entityLivingBase2.attributeMap + (a3.entityLivingToAttack - a3.attributeMap) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosX();
                    double a6 = entityLivingBase.prevPosZ + (a3.limbSwingAmount - a3.prevPosZ) * (double)a.getFloatValue() - a2.mc.getRenderManager().getViewerPosX();
                    RenderUtil.method643(a4, (double)var6_12, a6, 0.4, a3.getEntityBoundingBox().minY - a3.getEntityBoundingBox().minZ, 1.0f, 1.0f, 0.2f, 1.0f);
                    iterator3 = iterator2;
                }
                break block11;
            }
            if (mode.getValue().equals("2DBox")) {
                Iterator iterator4 = Class1671.method1622().iterator();
                block4: while (true) {
                    Iterator iterator5 = iterator4;
                    while (iterator5.hasNext()) {
                        EntityLivingBase a7;
                        block10: {
                            a7 = (EntityLivingBase)iterator4.next();
                            if (ESP.method1014(a7)) break block10;
                            iterator5 = iterator4;
                            continue;
                        }
                        try {
                            EntityLivingBase entityLivingBase = a7;
                            float a8 = entityLivingBase.prevCameraPitch + (a7.movedDistance - a7.prevCameraPitch) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosY();
                            EntityLivingBase entityLivingBase3 = a7;
                            reference var6_13 = entityLivingBase.attributeMap + (entityLivingBase3.entityLivingToAttack - a7.attributeMap) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosX();
                            double a10 = entityLivingBase3.prevPosZ + (a7.limbSwingAmount - a7.prevPosZ) * (double)a.getFloatValue() - a2.mc.getRenderManager().getViewerPosX();
                            GL11.glPushMatrix();
                            GL11.glColor4d((double)1.0, (double)1.0, (double)1.0, (double)0.0);
                            double a11 = 0.25;
                            double a12 = entityLivingBase.getEntityBoundingBox().minY - a7.getEntityBoundingBox().minZ;
                            RenderUtil.method651(new AxisAlignedBB(a8 - a11, (double)var6_13, a10 - a11, a8 + a11, (double)(var6_13 + a12), a10 + a11));
                            RenderUtil.method606();
                            RenderUtil.method651(new AxisAlignedBB(a8 - a11, (double)var6_13, a10 - a11, a8 + a11, (double)(var6_13 + a12), a10 + a11));
                            RenderUtil.method616();
                            RenderUtil.method651(new AxisAlignedBB(a8 - a11, (double)var6_13, a10 - a11, a8 + a11, (double)(var6_13 + a12), a10 + a11));
                            RenderUtil.method628();
                            RenderUtil.method608(entityLivingBase);
                            RenderUtil.method651(new AxisAlignedBB(a8 - a11, (double)var6_13, a10 - a11, a8 + a11, (double)(var6_13 + a12), a10 + a11));
                            RenderUtil.method661();
                            GL11.glColor4d((double)1.0, (double)1.0, (double)1.0, (double)1.0);
                            GL11.glPopMatrix();
                        }
                        catch (Exception a13) {
                            a13.printStackTrace();
                        }
                        continue block4;
                    }
                    break block11;
                    break;
                }
            }
            if (!mode.getValue().equals("Cylinder")) break block11;
            Iterator iterator6 = iterator = Class1671.method1622().iterator();
            while (iterator6.hasNext()) {
                void a3;
                EntityLivingBase a14 = (EntityLivingBase)iterator.next();
                if (!ESP.method1014(a14)) {
                    iterator6 = iterator;
                    continue;
                }
                EntityLivingBase entityLivingBase = a14;
                float a13 = entityLivingBase.prevCameraPitch + (a14.movedDistance - a14.prevCameraPitch) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosY();
                EntityLivingBase entityLivingBase4 = a14;
                reference var6_14 = entityLivingBase.attributeMap + (entityLivingBase4.entityLivingToAttack - a14.attributeMap) * (double)a.getFloatValue() - a2.mc.getRenderManager().getRenderPosX();
                double a16 = entityLivingBase4.prevPosZ + (a14.limbSwingAmount - a14.prevPosZ) * (double)a.getFloatValue() - a2.mc.getRenderManager().getViewerPosX();
                EntityLivingBase entityLivingBase5 = a14;
                RenderUtil.method637(entityLivingBase, new Color(45055).getRGB(), (double)a3, (double)var6_14, a16);
                iterator6 = iterator;
            }
        }
    }

    @EventTarget
    public void onEvent365(Event365 event365) {
        ESP a;
        ESP eSP = this;
        ESP eSP2 = a;
        eSP2.setDisplayName(eSP2.getName() + " \u00a7f" + mode.getValue());
    }

    public ESP() {
        super("ESP", Category.category5, mode);
        ESP a;
    }
}

