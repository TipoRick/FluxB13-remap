/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import today.flux.misc.Class1393;
import today.flux.utility.Wrapper;

public class Class1419 {
    public static String method929(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ (3 << 2 ^ 1);
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int n4 = n2;
        int n5 = 5 << 3 ^ 3;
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

    public static boolean method930() {
        int a;
        int n = a = 9;
        while (true) {
            if (n > 44) break;
            if (Wrapper.mc.thePlayer.openContainer.getSlot(a).getStack() == null) {
                return false;
            }
            n = ++a;
        }
        return true;
    }

    public static float[] method931(double a, double a2, double a3) {
        double a4 = a - Wrapper.mc.thePlayer.statWriter;
        double a5 = a2 - Wrapper.mc.thePlayer.renderOffsetY;
        double a6 = a3 - Wrapper.mc.thePlayer.limbSwingAmount;
        double d = a4;
        double d2 = a6;
        double a7 = MathHelper.sqrt_double(d * d + d2 * d2);
        float[] fArray = new float[2];
        fArray[0] = (float)(Math.atan2(a6, a4) * 180.0 / Math.PI) - 90.0f;
        fArray[1] = (float)(-(Math.atan2(a5, a7) * 180.0 / Math.PI));
        return fArray;
    }

    public Class1419() {
        Class1419 a;
    }

    public static boolean method932() {
        if (Wrapper.mc.thePlayer.landMovementFactor == 0.0f && Wrapper.mc.thePlayer.chasingPosX == 0.0f) {
            return true;
        }
        return false;
    }

    public static float[] method933(double a, double a2, double a3, EnumFacing a4) {
        EntitySnowball a5;
        EntitySnowball entitySnowball = a5 = new EntitySnowball(Wrapper.mc.theWorld);
        a5.lastTickPosX = a + 0.5;
        entitySnowball.motionY = a2 + 0.5;
        entitySnowball.posZ = a3 + 0.5;
        a5.lastTickPosX += (double)a4.getDirectionVec().getY() * 0.25;
        a5.motionY += (double)a4.getDirectionVec().getX() * 0.25;
        a5.posZ += (double)a4.getDirectionVec().getZ() * 0.25;
        return Class1419.method931(a5.lastTickPosX, a5.motionY, a5.posZ);
    }

    public static double method934() {
        double a;
        double a2 = 0.0;
        double d = a = Wrapper.mc.thePlayer.renderOffsetY;
        while (d > 0.0) {
            Block a3 = Class1393.method867(new BlockPos((double)Wrapper.mc.thePlayer.statWriter, a, Wrapper.mc.thePlayer.limbSwingAmount));
            if (a3.getMaterial() != Material.clay && a3.getEnableStats() && a3.hasComparatorInputOverride()) {
                a2 = a;
                break;
            }
            if (a < 0.0) break;
            d = a - 1.0;
        }
        a = Wrapper.mc.thePlayer.renderOffsetY - a2 - 1.0;
        return a;
    }
}

