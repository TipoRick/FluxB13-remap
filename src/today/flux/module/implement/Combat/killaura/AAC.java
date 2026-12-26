/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package today.flux.module.implement.Combat.killaura;

import com.darkmagician6.eventapi.EventTarget;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.renderer.EntityRenderer$1;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C02PacketUseEntity$Action;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C07PacketPlayerDigging$Action;
import net.minecraft.network.play.client.C0APacketAnimation;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import today.flux.Flux;
import today.flux.event.Event365;
import today.flux.event.LoopEvent;
import today.flux.event.PreUpdateEvent;
import today.flux.event.RespawnEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1339;
import today.flux.misc.Class1452;
import today.flux.misc.Class1454;
import today.flux.misc.Class1528;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.SubModule;
import today.flux.module.implement.Combat.Criticals;
import today.flux.module.implement.Combat.KillAura;
import today.flux.utility.ChatUtils;

public class AAC
extends SubModule {
    private float floatValue;
    private int intValue;
    private Class1528 class1528;
    private float floatValue2;
    public List list;
    private float floatValue3;
    private static EntityLivingBase entityLivingBase;
    private Class1528 class15282;
    private boolean flag;
    private float floatValue4;
    private Class1528 class15283;
    private float floatValue5;
    private int intValue2;
    private int intValue3;
    private PreUpdateEvent event2047;
    private boolean flag2;
    private int intValue4;
    private boolean flag3;

    public boolean method2871(EntityLivingBase a, boolean a2) {
        AAC a3;
        float a4;
        if (a == null || a.prevMovedDistance != false || a.getSoundPitch() <= 0.0f) {
            return false;
        }
        float f = a4 = a3.intValue4.thePlayer.canEntityBeSeen(a) ? 4.0f : 0.0f;
        if (!a2) {
            AAC aAC = a3;
            ++aAC.intValue2;
            if (aAC.intValue2 > 1) {
                a3.intValue2 = 0;
            }
            a4 = 4 + a3.intValue2;
        }
        if (!Class1454.method1094(a, a4)) {
            return false;
        }
        if (a instanceof EntityArmorStand) {
            return false;
        }
        if (a.isInvisible()) {
            return false;
        }
        if (a instanceof EntityPlayer && Flux.fluxClient.getClass1452().method1087(a.getSplashSound())) {
            return false;
        }
        if (KillAura.team.getValue().booleanValue() && a instanceof EntityPlayer && Class1452.method1086((EntityPlayer)a)) {
            return false;
        }
        if (Class2798.antiBots.isEnabled() && Class2798.antiBots.method7(a)) {
            return false;
        }
        return true;
    }

    private float method2872(float a, float a2, float a3) {
        float f;
        float a4 = MathHelper.sin(a2 - a);
        if (f > a3) {
            a4 = a3;
        }
        if (a4 < -a3) {
            a4 = -a3;
        }
        return a + a4;
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        if (KillAura.autoDisable.getValue().booleanValue()) {
            AAC a2;
            a2.setEnabled(false);
            NotificationManager.method2308(new StringBuilder().insert(0, a2.getName()).append((Object)EnumChatFormatting.RED).append(" Disabled ").append((Object)EnumChatFormatting.BOLD).append(" (Auto)").toString());
        }
    }

    private boolean method2874(EntityLivingBase a) {
        AAC a2;
        return a2.method2871(a, false);
    }

    @EventTarget
    private void onEvent2897(WorldRenderEvent a) {
        AAC a2;
        if (a2.event2047 == null) {
            return;
        }
        AAC aAC = a2;
        AAC aAC2 = a2;
        Vec3 a3 = aAC.method2886(aAC.event2047.getFloatValue2(), aAC2.event2047.getFloatValue());
        int n = aAC2.intValue4.thePlayer.sprintToggleTimer + a3.zCoord * 4.0 + (a2.intValue4.thePlayer.statWriter + a3.zCoord * 4.0 - (a2.intValue4.thePlayer.sprintToggleTimer + a3.zCoord * 4.0)) * (double)a.getFloatValue() - a2.intValue4.getRenderManager().getRenderPosY();
        reference var5_4 = aAC.intValue4.thePlayer.movementInput + (double)a2.intValue4.thePlayer.getAbsorptionAmount() + a3.yCoord * 4.0 + (a2.intValue4.thePlayer.renderOffsetY + (double)a2.intValue4.thePlayer.getAbsorptionAmount() + a3.yCoord * 4.0 - (a2.intValue4.thePlayer.movementInput + (double)a2.intValue4.thePlayer.getAbsorptionAmount() + a3.yCoord * 4.0)) * (double)a.getFloatValue() - a2.intValue4.getRenderManager().getRenderPosX();
        double a6 = aAC.intValue4.thePlayer.foodStats + a3.xCoord * 4.0 + (a2.intValue4.thePlayer.limbSwingAmount + a3.xCoord * 4.0 - (a2.intValue4.thePlayer.foodStats + a3.xCoord * 4.0)) * (double)a.getFloatValue() - a2.intValue4.getRenderManager().getViewerPosX();
    }

    public void method2876() {
        AAC a;
        super.unregister();
        entityLivingBase = null;
    }

    @EventTarget
    public void onEvent787(LoopEvent a) {
        AAC a2;
        block7: {
            block6: {
                if (Criticals.method2254()) {
                    return;
                }
                if (!a2.method2871(entityLivingBase, false)) break block6;
                AAC aAC = a2;
                if (aAC.class1528.method1328(aAC.floatValue3)) break block7;
            }
            return;
        }
        if (Class1339.method788().getItem() == Items.fishing_rod) {
            return;
        }
        AAC aAC = a2;
        aAC.method2890(aAC.method2885(true));
        aAC.class1528.method1330();
        aAC.method2887();
        if (aAC.class15283.method1328(5000.0)) {
            a2.method2878(true);
        }
    }

    private void method2878(boolean a) {
        AAC a2;
        if (a2.list == null || a2.list.size() == 0) {
            entityLivingBase = null;
            return;
        }
        if (a) {
            if (a2.list.size() > 1) {
                AAC aAC;
                AAC aAC2 = a2;
                if (aAC2.intValue >= aAC2.list.size() - 1) {
                    aAC = a2;
                    a2.intValue = 0;
                } else {
                    AAC aAC3 = a2;
                    aAC = aAC3;
                    ++aAC3.intValue;
                }
                if (aAC.list.get(a2.intValue) != entityLivingBase) {
                    a2.class15283.method1330();
                }
                AAC aAC4 = a2;
                entityLivingBase = (EntityLivingBase)aAC4.list.get(aAC4.intValue);
                return;
            }
        }
        entityLivingBase = (EntityLivingBase)a2.list.get(0);
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        AAC a2;
        AAC aAC = a2;
        if (aAC.class15282.method1328(aAC.intValue3)) {
            AAC aAC2 = a2;
            aAC2.intValue4 = 10 + new Random().nextInt(3);
            aAC2.method2880();
            aAC2.class15282.method1330();
        }
    }

    public AAC() {
        super("AAC", "KillAura");
        AAC a;
        AAC aAC = a;
        a.list = new ArrayList();
        AAC aAC2 = a;
        aAC.class15283 = new Class1528();
        AAC aAC3 = a;
        a.class1528 = new Class1528();
        AAC aAC4 = a;
        a.class15282 = new Class1528();
    }

    private void method2880() {
        a.intValue3 = 300 + new Random().nextInt(100);
    }

    private float[] method2881(Entity a, float a2, float a3, boolean a4) {
        Object a5;
        Object a6;
        AAC a7;
        Entity entity = a;
        double a8 = entity.lastTickPosX - a7.intValue4.thePlayer.statWriter;
        double a9 = entity.posZ - a7.intValue4.thePlayer.limbSwingAmount;
        if (entity instanceof EntityLivingBase) {
            a6 = (EntityLivingBase)a;
            a5 = ((EntityLivingBase)a6).entityLivingToAttack + (double)((Entity)a6).getEyeHeight() - (a7.intValue4.thePlayer.renderOffsetY + (double)a7.intValue4.thePlayer.getAbsorptionAmount());
        } else {
            a5 = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0 - (a7.intValue4.thePlayer.renderOffsetY + (double)a7.intValue4.thePlayer.getAbsorptionAmount());
        }
        a6 = new Random();
        float a10 = a4 ? (float)((Random)a6).nextInt(15) * 0.25f + 5.0f : 0.0f;
        double d = a8;
        double d2 = a9;
        double a11 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a12 = (float)(Math.atan2(a9 + (double)a10, a8) * 180.0 / Math.PI) - 90.0f;
        float a13 = (float)(-(Math.atan2((double)(a5 - (double)(a instanceof EntityPlayer ? 0.5f : 0.0f) + (double)a10), a11) * 180.0 / Math.PI));
        AAC aAC = a7;
        float a14 = aAC.method2872(aAC.floatValue5, a13, a3);
        float a15 = aAC.method2872(aAC.floatValue2, a12, a2);
        float[] fArray = new float[2];
        fArray[0] = a15;
        fArray[1] = a14;
        return fArray;
    }

    /*
     * WARNING - void declaration
     */
    @EventTarget
    public void onEvent2047(PreUpdateEvent preUpdateEvent) {
        void a;
        AAC a2;
        a2.event2047 = null;
        a2.list = a2.method2884();
        if (preUpdateEvent.isFlag2()) {
            return;
        }
        if (!a2.method2871(entityLivingBase, false)) {
            a2.method2878(false);
        }
        if (!a2.method2871(entityLivingBase, false)) {
            AAC aAC = a2;
            aAC.floatValue2 = (float)aAC.intValue4.thePlayer.clientBrand;
            aAC.floatValue5 = aAC.intValue4.thePlayer.isJumping;
            return;
        }
        if (a2.method2885(false) != entityLivingBase) {
            AAC aAC = a2;
            ChatUtils.method1047(aAC.method2889(aAC.floatValue2, entityLivingBase));
            AAC aAC2 = a2;
            float[] a3 = aAC2.method2881(entityLivingBase, Math.max(10.0f, aAC2.method2889(a2.floatValue2, entityLivingBase) * 0.8f), 10 + new Random().nextInt(30), false);
            aAC.floatValue2 = a3[0];
            aAC.floatValue5 = a3[1];
        }
        void v3 = a;
        AAC aAC = a2;
        v3.method1852(aAC.floatValue2);
        v3.method1850(aAC.floatValue5);
        if (a2.floatValue4 > 6.0f && a2.flag3) {
            a2.flag3 = false;
        }
        if (a2.floatValue4 < -6.0f && !a2.flag3) {
            a2.flag3 = true;
        }
        if (a2.floatValue > 3.0f && a2.flag) {
            a2.flag = false;
        }
        if (a2.floatValue < -3.0f && !a2.flag) {
            a2.flag = true;
        }
        a2.floatValue4 = a2.floatValue4 + (a2.flag3 ? 1.0f : -1.0f);
        a2.floatValue = a2.floatValue + (a2.flag ? 1.0f : -1.0f);
        if (a2.method2885(false) == entityLivingBase) {
            void v5 = a;
            AAC aAC3 = a2;
            v5.method1850(aAC3.floatValue5 + aAC3.floatValue4);
            v5.method1852(a2.floatValue2 + a2.floatValue);
        }
        a2.event2047 = a;
    }

    public void method2883() {
        AAC a;
        AAC aAC = a;
        AAC aAC2 = a;
        super.register();
        aAC2.floatValue5 = aAC2.intValue4.thePlayer.isJumping;
        aAC2.floatValue2 = (float)aAC2.intValue4.thePlayer.clientBrand;
        aAC.floatValue4 = 0.0f;
        aAC.floatValue = 0.0f;
        a.flag = false;
        a.flag3 = false;
        a.method2887();
        a.method2880();
        ChatUtils.method1044((Object)((Object)EnumChatFormatting.RED) + "Caution!" + (Object)((Object)EnumChatFormatting.DARK_RED) + " AAC mode is still in beta.");
    }

    private List method2884() {
        AAC a;
        return Class1671.method1622().stream().filter(a::method2874).collect(Collectors.toList());
    }

    private EntityLivingBase method2885(boolean a) {
        AAC a2;
        EntityOtherPlayerMP a3 = new EntityOtherPlayerMP(a2.intValue4.theWorld, a2.intValue4.thePlayer.getGameProfile());
        AAC aAC = a2;
        float a4 = aAC.intValue4.getRenderViewEntity().prevDistanceWalkedModified;
        float a5 = aAC.intValue4.getRenderViewEntity().stepHeight;
        aAC.intValue4.getRenderViewEntity().prevDistanceWalkedModified = a2.floatValue2;
        aAC.intValue4.getRenderViewEntity().stepHeight = a2.floatValue5;
        EntityOtherPlayerMP entityOtherPlayerMP = a3;
        ((Entity)entityOtherPlayerMP).mountEntity(a2.intValue4.getRenderViewEntity());
        entityOtherPlayerMP.applyEntityCollision(a2.intValue4.getRenderViewEntity());
        a2.intValue4.getRenderViewEntity().stepHeight = a5;
        a2.intValue4.getRenderViewEntity().prevDistanceWalkedModified = a4;
        return a2.method2888(a3, 1.0f, 4.0, a3.rayTrace(4.0, 1.0f), !a);
    }

    private Vec3 method2886(float a, float a2) {
        float a3 = MathHelper.sqrt_float(-a2 * ((float)Math.PI / 180) - (float)Math.PI);
        float a4 = MathHelper.cos(-a2 * ((float)Math.PI / 180) - (float)Math.PI);
        float a5 = -MathHelper.sqrt_float(-a * ((float)Math.PI / 180));
        float a6 = MathHelper.cos(-a * ((float)Math.PI / 180));
        return new Vec3(a4 * a5, a6, a3 * a5);
    }

    private void method2887() {
        AAC a;
        a.floatValue3 = (int)(1000.0 / (double)a.intValue4) - new Random().nextInt(20);
    }

    private EntityLivingBase method2888(Entity a, float a2, double a3, MovingObjectPosition a4, boolean a5) {
        int a6;
        AAC a7;
        Entity a8 = null;
        Entity entity = a;
        Vec3 a9 = entity.getLook(a2);
        Vec3 a10 = entity.getPositionEyes(a2);
        Vec3 a11 = a9.subtract(a10.zCoord * a3, a10.yCoord * a3, a10.xCoord * a3);
        float a12 = 1.0f;
        Entity entity2 = a;
        List a13 = a7.intValue4.theWorld.getEntitiesInAABBexcluding(entity2, entity2.getEntityBoundingBox().contract(a10.zCoord * a3, a10.yCoord * a3, a10.xCoord * a3).offset(a12, a12, a12), Predicates.and((Predicate)EntitySelectors.NOT_SPECTATING, (Predicate)new EntityRenderer$1(a7.intValue4.entityRenderer)));
        double a14 = a4 != null ? a4.hitVec.distanceTo(a9) : a3;
        int n = a6 = 0;
        while (n < a13.size()) {
            Entity a15 = (Entity)a13.get(a6);
            if (a15 != a7.intValue4.thePlayer) {
                double a16;
                float a17 = a5 ? -0.1f : a15.getRotationYawHead();
                AxisAlignedBB axisAlignedBB = a15.getEntityBoundingBox().offset(a17, a17, a17);
                MovingObjectPosition a18 = axisAlignedBB.calculateIntercept(a9, a11);
                if (axisAlignedBB.isVecInside(a9)) {
                    if (a14 >= 0.0) {
                        a8 = a15;
                        a14 = 0.0;
                    }
                } else if (a18 != null && ((a16 = a9.distanceTo(a18.hitVec)) < a14 || a14 == 0.0)) {
                    if (a15 == a.riddenByEntity) {
                        if (a14 == 0.0) {
                            a8 = a15;
                        }
                    } else {
                        a8 = a15;
                        a14 = a16;
                    }
                }
            }
            n = ++a6;
        }
        return (EntityLivingBase)a8;
    }

    private float method2889(float a, Entity a2) {
        if (Math.abs(Class1454.method1102(a2)[0] - a) % 360.0f > 180.0f) {
            return 360.0f - Math.abs(Class1454.method1102(a2)[0] - a) % 360.0f;
        }
        return Math.abs(Class1454.method1102(a2)[0] - a) % 360.0f;
    }

    private void method2890(EntityLivingBase a) {
        AAC a2;
        if (a2.intValue4.thePlayer.sendCommandFeedback()) {
            a2.intValue4.thePlayer.sendQueue.addToSendQueue(new C07PacketPlayerDigging(C07PacketPlayerDigging$Action.ABORT_DESTROY_BLOCK, BlockPos.ORIGIN, EnumFacing.SOUTH));
        }
        if (a != null && a.getDistanceToEntity(a2.intValue4.thePlayer) <= 4.0f) {
            AAC aAC = a2;
            AAC aAC2 = a2;
            aAC2.intValue4.thePlayer.closeScreenAndDropStack();
            aAC2.intValue4.thePlayer.sendQueue.addToSendQueue(new C02PacketUseEntity((Entity)a, C02PacketUseEntity$Action.INTERACT));
            aAC.intValue4.thePlayer.mountEntity(a);
            aAC.intValue4.thePlayer.mountEntity(a);
            aAC.flag2 = true;
            return;
        }
        a2.intValue4.thePlayer.sendQueue.addToSendQueue(new C0APacketAnimation());
        a2.flag2 = false;
    }
}

