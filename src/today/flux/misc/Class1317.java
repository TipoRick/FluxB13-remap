/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Iterator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.play.client.C03PacketPlayer$C04PacketPlayerPosition;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import today.flux.Flux;
import today.flux.utility.Wrapper;

public class Class1317 {
    public static Minecraft mc = Minecraft.getMinecraft();

    /*
     * Unable to fully structure code
     */
    public static void method762(double[] a, BlockPos a, double a, double[] a) {
        a = a[0];
        a = a[1];
        a = a[2];
        v0 = a;
        a = v0.getY();
        a = v0.getX();
        a = v0.getZ();
        a = Math.abs(a - a) + Math.abs(a - a) + Math.abs(a - a);
        a = 0;
        v1 = a;
        while (v1 > a) {
            a = Math.abs(a - a) + Math.abs(a - a) + Math.abs(a - a);
            if (a > 120) {
                return;
            }
            a = false;
            a = a - a;
            a = a - a;
            a = a - a;
            v2 = (a & 1) == 0 ? a[0] : (a = a[1]);
            if (!(a < 0.0)) ** GOTO lbl38
            if (Math.abs(a) > a) {
                a += a;
                v3 = a;
            } else {
                a += Math.abs(a);
lbl38:
                // 2 sources

                v3 = a;
            }
            if (!(v3 > 0.0)) ** GOTO lbl45
            if (Math.abs(a) > a) {
                a -= a;
                v4 = a;
            } else {
                a -= Math.abs(a);
lbl45:
                // 2 sources

                v4 = a;
            }
            if (!(v4 < 0.0)) ** GOTO lbl52
            if (Math.abs(a) > 0.25) {
                a += 0.25;
                v5 = a;
            } else {
                a += Math.abs(a);
lbl52:
                // 2 sources

                v5 = a;
            }
            if (!(v5 > 0.0)) ** GOTO lbl59
            if (Math.abs(a) > 0.25) {
                a -= 0.25;
                v6 = a;
            } else {
                a -= Math.abs(a);
lbl59:
                // 2 sources

                v6 = a;
            }
            if (!(v6 < 0.0)) ** GOTO lbl66
            if (Math.abs(a) > a) {
                a += a;
                v7 = a;
            } else {
                a += Math.abs(a);
lbl66:
                // 2 sources

                v7 = a;
            }
            if (v7 > 0.0) {
                a = Math.abs(a) > a ? (a -= a) : (a -= Math.abs(a));
            }
            ++a;
            Wrapper.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition(a, a, a, true));
            v1 = a;
        }
    }

    public static boolean method763(EntityLivingBase a) {
        if (a != null && a != Class1317.mc.thePlayer && a.getDistanceToEntity(Class1317.mc.thePlayer) <= 10000.0f && a.isPlayerSleeping() && (!a.isInvisible() || a.getRevengeTimer() != 0) && !Flux.fluxClient.getClass1452().method1087(a.getSplashSound())) {
            return true;
        }
        return false;
    }

    public static float[] method764(Entity a) {
        Entity entity = a;
        double a2 = entity.lastTickPosX - Wrapper.mc.thePlayer.statWriter;
        double a3 = entity.posZ - Wrapper.mc.thePlayer.limbSwingAmount;
        double a4 = entity.motionY + (double)a.getEyeHeight() / 1.3 - (Wrapper.mc.thePlayer.renderOffsetY + (double)Wrapper.mc.thePlayer.getAbsorptionAmount());
        double d = a2;
        double d2 = a3;
        double a5 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a6 = (float)(Math.atan2(a3, a2) * 180.0 / Math.PI) - 90.0f;
        float a7 = (float)(-(Math.atan2(a4, a5) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a6;
        fArray[1] = a7;
        return fArray;
    }

    public static void method765(int a) {
        int a2;
        int n = a2 = 0;
        while (n < a) {
            Class1317.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)Class1317.mc.thePlayer.statWriter, Class1317.mc.thePlayer.renderOffsetY + 0.06, Class1317.mc.thePlayer.limbSwingAmount, false));
            Class1317.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)Class1317.mc.thePlayer.statWriter, Class1317.mc.thePlayer.renderOffsetY, Class1317.mc.thePlayer.limbSwingAmount, false));
            n = ++a2;
        }
        Class1317.mc.thePlayer.sendQueue.addToSendQueue(new C03PacketPlayer$C04PacketPlayerPosition((double)Class1317.mc.thePlayer.statWriter, Class1317.mc.thePlayer.renderOffsetY + 0.1, Class1317.mc.thePlayer.limbSwingAmount, false));
    }

    public static EntityLivingBase method766() {
        double a = Double.MAX_VALUE;
        EntityLivingBase a2 = null;
        Iterator iterator = Class1317.mc.theWorld.playerEntities.iterator();
        block0: while (true) {
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                EntityLivingBase a3;
                Object a4 = iterator.next();
                if (!(a4 instanceof EntityLivingBase) || (double)(a3 = (EntityLivingBase)a4).getDistanceToEntity(Class1317.mc.thePlayer) >= a) continue block0;
                if (!Class1317.method763(a3)) {
                    iterator2 = iterator;
                    continue;
                }
                a2 = a3;
                a = a2.getDistanceToEntity(Class1317.mc.thePlayer);
                continue block0;
            }
            break;
        }
        return a2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean method767(EntityLivingBase a) {
        PotionEffect a2;
        Iterator iterator = a.getActivePotionEffects().iterator();
        block0: do {
            Iterator iterator2 = iterator;
            while (true) {
                if (!iterator2.hasNext()) {
                    return false;
                }
                a2 = (PotionEffect)iterator.next();
                if (a2.getDuration() > 0) continue block0;
                iterator2 = iterator;
            }
        } while (a2.getDuration() != Potion.resistance.getLiquidColor() || a2.getIsShowParticles());
        return true;
    }

    public Class1317() {
        Class1317 a;
    }

    public static final float method768(float a, float a2, float a3) {
        float f;
        float f2;
        float a4 = a2 - a;
        if (f2 > a3) {
            a4 = a3;
            f = a;
        } else {
            if (a4 < -a3) {
                a4 = -a3;
            }
            f = a;
        }
        return f + a4;
    }

    public static double[] method769(Entity a) {
        double a2 = Wrapper.timer.elapsedPartialTicks;
        double[] dArray = new double[3];
        dArray[0] = a.motionX + (a.lastTickPosX - a.motionX) * a2;
        dArray[1] = a.lastTickPosY + (a.motionY - a.lastTickPosY) * a2;
        dArray[2] = a.prevPosZ + (a.posZ - a.prevPosZ) * a2;
        return dArray;
    }
}

