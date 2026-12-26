/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.ai;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class EntityLookHelper {
    private boolean isLooking;
    private double posX;
    private float deltaLookYaw;
    private double posY;
    private EntityLiving entity;
    private float deltaLookPitch;
    private double posZ;

    public double getLookPosX() {
        EntityLookHelper a;
        return a.posZ;
    }

    private float updateRotation(float a, float a2, float a3) {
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

    public double getLookPosY() {
        EntityLookHelper a;
        return a.posX;
    }

    public boolean getIsLooking() {
        EntityLookHelper a;
        return a.isLooking;
    }

    public static String method2388(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (3 ^ 5) << 4 ^ 2 << 1;
        int cfr_ignored_0 = 2 << 3 ^ (3 ^ 5);
        int n5 = (3 ^ 5) << 4;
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

    public EntityLookHelper(EntityLiving entityLiving) {
        EntityLookHelper a;
        a.entity = entityLiving;
    }

    public double getLookPosZ() {
        EntityLookHelper a;
        return a.posY;
    }

    /*
     * WARNING - void declaration
     */
    public void setLookPosition(double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityLookHelper a6;
        EntityLookHelper entityLookHelper = a6;
        EntityLookHelper entityLookHelper2 = a6;
        EntityLookHelper entityLookHelper3 = a6;
        entityLookHelper3.posY = a5;
        entityLookHelper3.posZ = a4;
        entityLookHelper2.posX = a3;
        entityLookHelper2.deltaLookYaw = a2;
        entityLookHelper.deltaLookPitch = a;
        entityLookHelper.isLooking = true;
    }

    public void setLookPositionWithEntity(Entity a, float a2, float a3) {
        EntityLookHelper entityLookHelper;
        EntityLookHelper a4;
        Entity entity = a;
        a4.posY = entity.lastTickPosX;
        if (entity instanceof EntityLivingBase) {
            entityLookHelper = a4;
            a4.posZ = a.motionY + (double)a.getEyeHeight();
        } else {
            entityLookHelper = a4;
            a4.posZ = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0;
        }
        entityLookHelper.posX = a.posZ;
        EntityLookHelper entityLookHelper2 = a4;
        a4.deltaLookYaw = a2;
        entityLookHelper2.deltaLookPitch = a3;
        entityLookHelper2.isLooking = true;
    }

    public void onUpdateLook() {
        EntityLookHelper entityLookHelper;
        EntityLookHelper a;
        a.entity.blockPos = (BlockPos)0.0f;
        if (a.isLooking) {
            EntityLookHelper entityLookHelper2 = a;
            entityLookHelper = entityLookHelper2;
            entityLookHelper2.isLooking = false;
            EntityLookHelper entityLookHelper3 = a;
            double a2 = entityLookHelper2.posY - entityLookHelper3.entity.bodyHelper;
            double a3 = entityLookHelper3.posZ - (a.entity.entityLivingToAttack + (double)a.entity.getEyeHeight());
            double a4 = entityLookHelper2.posX - a.entity.limbSwingAmount;
            double d = a2;
            double d2 = a4;
            double a5 = MathHelper.sqrt_double(d * d + d2 * d2);
            float a6 = (float)(MathHelper.abs_max(a4, a2) * 180.0 / Math.PI) - 90.0f;
            float a7 = (float)(-(MathHelper.abs_max(a3, a5) * 180.0 / Math.PI));
            EntityLookHelper entityLookHelper4 = a;
            entityLookHelper2.entity.blockPos = (BlockPos)entityLookHelper4.updateRotation((float)a.entity.blockPos, a7, entityLookHelper4.deltaLookPitch);
            EntityLookHelper entityLookHelper5 = a;
            entityLookHelper2.entity.equipment = (ItemStack[])entityLookHelper5.updateRotation((float)a.entity.equipment, a6, entityLookHelper5.deltaLookYaw);
        } else {
            EntityLookHelper entityLookHelper6 = a;
            entityLookHelper = entityLookHelper6;
            EntityLookHelper entityLookHelper7 = a;
            entityLookHelper6.entity.equipment = (ItemStack[])entityLookHelper7.updateRotation((float)entityLookHelper6.entity.equipment, entityLookHelper7.entity.cameraPitch, 10.0f);
        }
        float a8 = MathHelper.sin((float)(entityLookHelper.entity.equipment - a.entity.cameraPitch));
        if (!a.entity.getNavigator().canNavigate()) {
            if (a8 < -75.0f) {
                a.entity.equipment = (ItemStack[])(a.entity.cameraPitch - 75.0f);
            }
            if (a8 > 75.0f) {
                a.entity.equipment = (ItemStack[])(a.entity.cameraPitch + 75.0f);
            }
        }
    }
}

