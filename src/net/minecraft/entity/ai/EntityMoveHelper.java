/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.MathHelper;

public class EntityMoveHelper {
    public double posX;
    public double posY;
    public boolean update;
    public EntityLiving entity;
    public double posZ;
    public double speed;

    public float limitAngle(float a, float a2, float a3) {
        float f;
        float f2;
        float a4 = MathHelper.sin(a2 - a);
        if (f2 > a3) {
            a4 = a3;
        }
        if (a4 < -a3) {
            a4 = -a3;
        }
        float a5 = a + a4;
        if (f < 0.0f) {
            return a5 += 360.0f;
        }
        if (a5 > 360.0f) {
            a5 -= 360.0f;
        }
        return a5;
    }

    public static String method2987(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (2 ^ 5);
        int cfr_ignored_0 = 5 << 3 ^ 5;
        int n5 = 5 << 4 ^ (2 << 2 ^ 3);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public double getSpeed() {
        EntityMoveHelper a;
        return a.posZ;
    }

    /*
     * WARNING - void declaration
     */
    public EntityMoveHelper(EntityLiving entityLiving) {
        void a;
        EntityMoveHelper a2;
        EntityMoveHelper entityMoveHelper = a2;
        void v1 = a;
        a2.entity = a;
        a2.posZ = (double)v1.bodyHelper;
        entityMoveHelper.speed = v1.entityLivingToAttack;
        entityMoveHelper.posY = entityLiving.limbSwingAmount;
    }

    /*
     * WARNING - void declaration
     */
    public void onUpdateMoveHelper() {
        EntityMoveHelper a;
        EntityMoveHelper entityMoveHelper = a;
        entityMoveHelper.entity.setMoveForward(0.0f);
        if (entityMoveHelper.update) {
            EntityMoveHelper entityMoveHelper2 = a;
            entityMoveHelper2.update = false;
            int a2 = MathHelper.floor_double(entityMoveHelper2.entity.getEntityBoundingBox().minZ + 0.5);
            double a3 = entityMoveHelper2.posZ - a.entity.bodyHelper;
            double a4 = entityMoveHelper2.posY - a.entity.limbSwingAmount;
            double a5 = entityMoveHelper2.speed - (double)a2;
            double d = a3;
            double d2 = a5;
            double d3 = a4;
            if (d * d + d2 * d2 + d3 * d3 >= 2.500000277905201E-7) {
                void a6;
                float f = (float)(MathHelper.abs_max(a4, a3) * 180.0 / Math.PI) - 90.0f;
                EntityMoveHelper entityMoveHelper3 = a;
                a.entity.prevDistanceWalkedModified = entityMoveHelper3.limitAngle(entityMoveHelper3.entity.prevDistanceWalkedModified, (float)a6, 30.0f);
                entityMoveHelper3.entity.setAIMoveSpeed((float)(a.posX * a.entity.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue()));
                if (a5 > 0.0) {
                    double d4 = a3;
                    double d5 = a4;
                    if (d4 * d4 + d5 * d5 < 1.0) {
                        a.entity.getJumpHelper().doJump();
                    }
                }
            }
        }
    }

    public double getX() {
        EntityMoveHelper a;
        return a.posY;
    }

    public double getY() {
        EntityMoveHelper a;
        return a.posX;
    }

    public boolean isUpdating() {
        EntityMoveHelper a;
        return a.update;
    }

    /*
     * WARNING - void declaration
     */
    public void setMoveTo(double d, double d2, double d3, double d4) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityMoveHelper a5;
        EntityMoveHelper entityMoveHelper = a5;
        EntityMoveHelper entityMoveHelper2 = a5;
        a5.posZ = a4;
        entityMoveHelper2.speed = a3;
        entityMoveHelper2.posY = a2;
        entityMoveHelper.posX = a;
        entityMoveHelper.update = true;
    }

    public double getZ() {
        EntityMoveHelper a;
        return a.speed;
    }
}

