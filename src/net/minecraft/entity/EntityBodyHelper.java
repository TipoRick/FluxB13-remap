/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.MathHelper;

public class EntityBodyHelper {
    private EntityLivingBase theLiving;
    private float prevRenderYawHead;
    private int rotationTickCounter;

    public void updateRenderAngles() {
        EntityBodyHelper entityBodyHelper;
        EntityBodyHelper a;
        EntityBodyHelper entityBodyHelper2 = a;
        float a2 = this.theLiving.movedDistance - entityBodyHelper2.theLiving.posX;
        float a3 = entityBodyHelper2.theLiving.limbSwingAmount - a.theLiving.landMovementFactor;
        float f = a2;
        float f2 = a3;
        if (f * f + f2 * f2 > 2.500000277905201E-7) {
            a.theLiving.cameraPitch = a.theLiving.prevDistanceWalkedModified;
            EntityBodyHelper entityBodyHelper3 = a;
            a.prevRenderYawHead = a.theLiving.lastDamage = entityBodyHelper3.computeAngleWithBound(a.theLiving.cameraPitch, entityBodyHelper3.theLiving.lastDamage, 75.0f);
            a.rotationTickCounter = 0;
            return;
        }
        float a4 = 75.0f;
        if (Math.abs(a.theLiving.lastDamage - a.prevRenderYawHead) > 15.0f) {
            EntityBodyHelper entityBodyHelper4 = a;
            entityBodyHelper = entityBodyHelper4;
            entityBodyHelper4.rotationTickCounter = 0;
            entityBodyHelper4.prevRenderYawHead = entityBodyHelper4.theLiving.lastDamage;
        } else {
            ++a.rotationTickCounter;
            int a5 = 10;
            if (a.rotationTickCounter > 10) {
                a4 = Math.max(1.0f - (float)(a.rotationTickCounter - 10) / 10.0f, 0.0f) * 75.0f;
            }
            entityBodyHelper = a;
        }
        EntityBodyHelper entityBodyHelper5 = a;
        entityBodyHelper.theLiving.cameraPitch = entityBodyHelper5.computeAngleWithBound(a.theLiving.lastDamage, entityBodyHelper5.theLiving.cameraPitch, a4);
    }

    public EntityBodyHelper(EntityLivingBase entityLivingBase) {
        EntityBodyHelper a;
        a.theLiving = entityLivingBase;
    }

    private float computeAngleWithBound(float a, float a2, float a3) {
        float f;
        float a4 = MathHelper.sin(a - a2);
        if (f < -a3) {
            a4 = -a3;
        }
        if (a4 >= a3) {
            a4 = a3;
        }
        return a - a4;
    }

    public static String method2434(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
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
}

