/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package today.flux.misc;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.List;
import net.minecraft.client.entity.EntityOtherPlayerMP;
import net.minecraft.client.renderer.EntityRenderer$1;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import today.flux.utility.Wrapper;

public class Class1652 {
    public static EntityLivingBase method1577(float a, float a2, float a3) {
        EntityOtherPlayerMP a4 = new EntityOtherPlayerMP(Wrapper.mc.theWorld, Wrapper.mc.thePlayer.getGameProfile());
        float a5 = Wrapper.mc.getRenderViewEntity().prevDistanceWalkedModified;
        float a6 = Wrapper.mc.getRenderViewEntity().stepHeight;
        Wrapper.mc.getRenderViewEntity().prevDistanceWalkedModified = a;
        Wrapper.mc.getRenderViewEntity().stepHeight = a2;
        EntityOtherPlayerMP entityOtherPlayerMP = a4;
        ((Entity)entityOtherPlayerMP).mountEntity(Wrapper.mc.getRenderViewEntity());
        entityOtherPlayerMP.applyEntityCollision(Wrapper.mc.getRenderViewEntity());
        Wrapper.mc.getRenderViewEntity().stepHeight = a6;
        Wrapper.mc.getRenderViewEntity().prevDistanceWalkedModified = a5;
        return Class1652.method1579(entityOtherPlayerMP, 1.0f, a3);
    }

    public static String method1578(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 4 ^ 1;
        int cfr_ignored_0 = 5 << 4 ^ (3 << 2 ^ 3);
        int n4 = n2;
        int n5 = (2 ^ 5) << 4;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public Class1652() {
        Class1652 a;
    }

    private static EntityLivingBase method1579(Entity a, float a2, double a3) {
        int a4;
        Entity a5 = null;
        Entity entity = a;
        Vec3 a6 = entity.getLook(a2);
        Vec3 a7 = entity.getPositionEyes(a2);
        Vec3 a8 = a6.subtract(a7.zCoord * a3, a7.yCoord * a3, a7.xCoord * a3);
        float a9 = 1.0f;
        Entity entity2 = a;
        List a10 = Wrapper.mc.theWorld.getEntitiesInAABBexcluding(entity2, entity2.getEntityBoundingBox().contract(a7.zCoord * a3, a7.yCoord * a3, a7.xCoord * a3).offset(a9, a9, a9), Predicates.and((Predicate)EntitySelectors.NOT_SPECTATING, (Predicate)new EntityRenderer$1(Wrapper.mc.entityRenderer)));
        double a11 = a3;
        int n = a4 = 0;
        while (n < a10.size()) {
            Entity a12 = (Entity)a10.get(a4);
            if (a12 != Wrapper.mc.thePlayer) {
                double a13;
                Entity entity3 = a12;
                float a14 = entity3.getRotationYawHead();
                AxisAlignedBB axisAlignedBB = entity3.getEntityBoundingBox().offset(a14, a14, a14);
                MovingObjectPosition a15 = axisAlignedBB.calculateIntercept(a6, a8);
                if (axisAlignedBB.isVecInside(a6)) {
                    if (a11 >= 0.0) {
                        a5 = a12;
                        a11 = 0.0;
                    }
                } else if (a15 != null && ((a13 = a6.distanceTo(a15.hitVec)) < a11 || a11 == 0.0)) {
                    if (a12 == a.riddenByEntity) {
                        if (a11 == 0.0) {
                            a5 = a12;
                        }
                    } else {
                        a5 = a12;
                        a11 = a13;
                    }
                }
            }
            n = ++a4;
        }
        return (EntityLivingBase)a5;
    }
}

