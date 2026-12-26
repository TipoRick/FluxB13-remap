/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.Random;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import today.flux.misc.Class1475;
import today.flux.utility.Wrapper;

public class Class1454 {
    public static float[] method1092(BlockPos a, EnumFacing a2) {
        return Class1454.method1104(a.getY(), a.getX(), a.getZ(), a2);
    }

    public static float method1093(Entity a) {
        Entity entity = a;
        double a2 = entity.lastTickPosX - Wrapper.mc.thePlayer.statWriter;
        double a3 = entity.posZ - Wrapper.mc.thePlayer.limbSwingAmount;
        double a4 = entity.motionY - 1.6 + (double)a.getEyeHeight() - Wrapper.mc.thePlayer.renderOffsetY;
        double d = a2;
        double d2 = a3;
        double a5 = MathHelper.sqrt_double(d * d + d2 * d2);
        double a6 = -Math.toDegrees(Math.atan(a4 / a5));
        return -MathHelper.sin(Wrapper.mc.thePlayer.isJumping - (float)a6);
    }

    /*
     * WARNING - void declaration
     */
    public static boolean method1094(Entity a, double a2) {
        double a3;
        if (a == null || Wrapper.mc.thePlayer == null) {
            return false;
        }
        Class1475 a4 = new Class1475(a.lastTickPosX, a.motionY, a.posZ);
        Class1475 a5 = new Class1475((double)Wrapper.mc.thePlayer.statWriter, Wrapper.mc.thePlayer.renderOffsetY, Wrapper.mc.thePlayer.limbSwingAmount);
        double d = a instanceof EntityLivingBase ? (double)a.getEyeHeight() : 1.75;
        double a6 = a5.getDoubleValue() + (double)Wrapper.mc.thePlayer.getAbsorptionAmount();
        if (!(a6 <= (a3 = a4.getDoubleValue()))) {
            void a7;
            Class1475 class1475 = a4;
            if (a6 >= a3 + a7) {
                class1475.method1166(a3 + a7);
            } else {
                class1475.method1166(a6);
            }
        }
        Vec3 a8 = new Vec3(a5.getDoubleValue3(), a6, a5.getDoubleValue2());
        if (a4.method1180().crossProduct(a8).lengthVector() - a2 > 0.0) {
            return false;
        }
        return true;
    }

    public static String method1095(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 3 << 3 ^ 1;
        int n5 = 3 << 3;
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

    public static boolean method1096(Entity a, float a2) {
        float f;
        float f2;
        if (Math.abs(Class1454.method1102(a)[0] - Wrapper.mc.thePlayer.clientBrand) % 360.0f > 180.0f) {
            f2 = 360.0f - Math.abs(Class1454.method1102(a)[0] - Wrapper.mc.thePlayer.clientBrand) % 360.0f;
            f = a2;
        } else {
            f2 = Math.abs(Class1454.method1102(a)[0] - Wrapper.mc.thePlayer.clientBrand) % 360.0f;
            f = a2;
        }
        if (f2 <= f) {
            return true;
        }
        return false;
    }

    public static float method1097(Entity a) {
        Entity entity = a;
        double a2 = entity.lastTickPosX - Wrapper.mc.thePlayer.statWriter;
        double a3 = entity.posZ - Wrapper.mc.thePlayer.limbSwingAmount;
        double a4 = 0.0;
        if (a3 < 0.0 && a2 < 0.0) {
            a4 = 90.0 + Math.toDegrees(Math.atan(a3 / a2));
        } else if (a3 < 0.0 && a2 > 0.0) {
            double d = -90.0 + Math.toDegrees(Math.atan(a3 / a2));
        } else {
            Math.toDegrees(-Math.atan(a2 / a3));
        }
        return MathHelper.sin((float)(-(Wrapper.mc.thePlayer.clientBrand - (float)a4)));
    }

    public static float[] method1098(float[] a) {
        float a2 = MathHelper.sin((float)(Wrapper.mc.thePlayer.clientBrand - a[0]));
        float a3 = MathHelper.sin(Wrapper.mc.thePlayer.isJumping - a[1]);
        float[] fArray = new float[2];
        fArray[0] = a2 + a[0];
        fArray[1] = a3 + a[1];
        return fArray;
    }

    public static float method1099(float a, float a2, float a3) {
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

    public static float[] method1100(EntityLivingBase a, double a2, double a3, double a4) {
        EntityLivingBase entityLivingBase = a;
        float a5 = entityLivingBase.movedDistance;
        float a6 = entityLivingBase.limbSwingAmount;
        reference var11_6 = entityLivingBase.entityLivingToAttack + (double)(a.getEyeHeight() / 2.0f);
        float a8 = a5 - a2;
        float a9 = a6 - a4;
        reference var17_9 = var11_6 - a3 - 0.6;
        float f = a8;
        float f2 = a9;
        double a11 = MathHelper.sqrt_double(f * f + f2 * f2);
        float a12 = (float)(Math.atan2(a9, a8) * 180.0 / Math.PI) - 90.0f;
        float a13 = (float)(-(Math.atan2((double)var17_9, a11) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a12;
        fArray[1] = a13;
        return fArray;
    }

    public static double method1101(double a, double a2) {
        return ((a - a2) % 360.0 + 540.0) % 360.0 - 180.0;
    }

    public static float[] method1102(Entity a) {
        double d;
        Object object;
        if (a == null) {
            return null;
        }
        Entity entity = a;
        double a3 = entity.lastTickPosX - Wrapper.method2415().statWriter;
        double a4 = entity.posZ - Wrapper.method2415().limbSwingAmount;
        if (entity instanceof EntityLivingBase) {
            EntityLivingBase a5 = (EntityLivingBase)a;
            object = a5.entityLivingToAttack + (double)a5.getEyeHeight() - (Wrapper.method2415().renderOffsetY + (double)Wrapper.method2415().getAbsorptionAmount());
            d = a3;
        } else {
            object = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0 - (Wrapper.method2415().renderOffsetY + (double)Wrapper.method2415().getAbsorptionAmount());
            d = a3;
        }
        double d2 = a4;
        double a6 = MathHelper.sqrt_double(d * a3 + d2 * d2);
        float a7 = (float)(Math.atan2(a4, a3) * 180.0 / Math.PI) - 90.0f;
        float a8 = (float)(-(Math.atan2((double)object, a6) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a7;
        fArray[1] = a8;
        return fArray;
    }

    public static float[] method1103(double a, double a2, double a3) {
        double a4 = a - Wrapper.method2415().statWriter;
        double a5 = a3 - Wrapper.method2415().limbSwingAmount;
        double a6 = a2 - (Wrapper.method2415().renderOffsetY + (double)Wrapper.method2415().getAbsorptionAmount());
        double d = a4;
        double d2 = a5;
        double a7 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a8 = (float)(Math.atan2(a5, a4) * 180.0 / Math.PI) - 90.0f;
        float a9 = (float)(-(Math.atan2(a6, a7) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a8;
        fArray[1] = a9;
        return fArray;
    }

    public static float[] method1104(double a, double a2, double a3, EnumFacing a4) {
        EntityPig a5;
        EntityPig entityPig = a5 = new EntityPig(Wrapper.mc.theWorld);
        a5.bodyHelper = a + 0.5;
        entityPig.entityLivingToAttack = a2 + 0.5;
        entityPig.limbSwingAmount = a3 + 0.5;
        a5.bodyHelper += (double)a4.getDirectionVec().getY() * 0.5;
        a5.entityLivingToAttack += (double)a4.getDirectionVec().getX() * 0.5;
        a5.limbSwingAmount += (double)a4.getDirectionVec().getZ() * 0.5;
        return Class1454.method1102(a5);
    }

    public static float method1105(float a, float a2, float a3) {
        float a4 = 0.006f;
        float f = a3;
        float f2 = a4;
        float f3 = a;
        float f4 = a3;
        float a5 = f * f * a3 * a3 - f2 * (f2 * (f3 * f3) + 2.0f * a2 * (f4 * f4));
        float f5 = a3;
        return (float)Math.toDegrees(Math.atan(((double)(f5 * f5) - Math.sqrt(a5)) / (double)(a4 * a)));
    }

    public static float[] method1106(EntityLivingBase a) {
        EntityLivingBase entityLivingBase = a;
        float a2 = entityLivingBase.movedDistance - Wrapper.mc.thePlayer.statWriter;
        float a3 = entityLivingBase.limbSwingAmount - Wrapper.mc.thePlayer.limbSwingAmount;
        reference var5_3 = entityLivingBase.entityLivingToAttack + (double)a.getEyeHeight() - (Wrapper.mc.thePlayer.renderOffsetY + (double)Wrapper.mc.thePlayer.getAbsorptionAmount());
        float f = a2;
        float f2 = a3;
        double a5 = MathHelper.sqrt_double(f * f + f2 * f2);
        float a6 = (float)(Math.atan2(a3, a2) * 180.0 / Math.PI) - 90.0f;
        float a7 = (float)(-(Math.atan2((double)var5_3, a5) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a6;
        fArray[1] = a7;
        return fArray;
    }

    private static double method1107(double a, double a2, double a3, double a4, double a5, double a6, double a7, double a8, double a9, double a10, double a11, double a12) {
        double d;
        double d2 = a4;
        double d3 = a5;
        double d4 = a6;
        double a13 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
        if (a13 == 0.0) {
            a13 = 1.0;
        }
        double a14 = a7 - a;
        double a15 = a8 - a2;
        double a16 = a9 - a3;
        double d5 = a14;
        double d6 = a15;
        double d7 = a16;
        double a17 = Math.sqrt(d5 * d5 + d6 * d6 + d7 * d7);
        double a18 = a17 * a4 / a13;
        double a19 = a17 * a5 / a13;
        double a20 = a17 * a6 / a13;
        double a21 = 0.0;
        a21 = 0.0 + Math.max(Math.abs(a14 - a18) - (a10 / 2.0 + a12), 0.0);
        a21 += Math.max(Math.abs(a16 - a20) - (a10 / 2.0 + a12), 0.0);
        a21 += Math.max(Math.abs(a15 - a19) - (a11 / 2.0 + a12), 0.0);
        if (d > 1.0) {
            a21 = Math.sqrt(a21);
        }
        return a21;
    }

    public static float[] method1108(Entity a, float a2, float a3, boolean a4) {
        Object a5;
        Entity entity = a;
        double a6 = entity.lastTickPosX - Wrapper.method2415().statWriter;
        double a7 = entity.posZ - Wrapper.method2415().limbSwingAmount;
        if (entity instanceof EntityLivingBase) {
            a5 = (EntityLivingBase)a;
            a6 = (double)(((EntityLivingBase)a5).entityLivingToAttack + (double)((Entity)a5).getEyeHeight() - (Wrapper.method2415().renderOffsetY + (double)Wrapper.method2415().getAbsorptionAmount()));
        } else {
            a6 = (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0 - (Wrapper.method2415().renderOffsetY + (double)Wrapper.method2415().getAbsorptionAmount());
        }
        a5 = new Random();
        float a8 = a4 ? (float)((Random)a5).nextInt(15) * 0.25f + 5.0f : 0.0f;
        double d = a6;
        double d2 = a7;
        double a9 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a10 = (float)(Math.atan2(a7 + (double)a8, a6) * 180.0 / Math.PI) - 90.0f;
        float a11 = (float)(-(Math.atan2(a6 - (double)(a instanceof EntityPlayer ? 0.5f : 0.0f) + (double)a8, a9) * 180.0 / Math.PI));
        float a12 = Class1454.method1099(Wrapper.method2415().isJumping, a11, a3);
        float a13 = Class1454.method1099((float)Wrapper.method2415().clientBrand, a10, a2);
        float[] fArray = new float[2];
        fArray[0] = a13;
        fArray[1] = a12;
        return fArray;
    }

    public static double[] method1109(Entity a) {
        double a2 = Wrapper.timer.elapsedPartialTicks;
        double[] dArray = new double[3];
        dArray[0] = a.motionX + (a.lastTickPosX - a.motionX) * a2;
        dArray[1] = a.lastTickPosY + (a.motionY - a.lastTickPosY) * a2;
        dArray[2] = a.prevPosZ + (a.posZ - a.prevPosZ) * a2;
        return dArray;
    }

    public Class1454() {
        Class1454 a;
    }

    public static float[] method1110(Vec3 a) {
        Vec3 vec3 = a;
        double a2 = vec3.zCoord - Wrapper.mc.thePlayer.statWriter;
        double a3 = vec3.yCoord - (Wrapper.mc.thePlayer.renderOffsetY + (double)Wrapper.mc.thePlayer.getAbsorptionAmount());
        double a4 = vec3.xCoord - Wrapper.mc.thePlayer.limbSwingAmount;
        double d = a2;
        double d2 = a4;
        double a5 = MathHelper.sqrt_double(d * d + d2 * d2);
        float a6 = (float)(Math.atan2(a4, a2) * 180.0 / Math.PI) - 90.0f;
        float a7 = (float)(-(Math.atan2(a3, a5) * 180.0 / Math.PI));
        float[] fArray = new float[2];
        fArray[0] = a6;
        fArray[1] = a7;
        return fArray;
    }

    public static Vec3 method1111(float a, float a2) {
        float a3 = MathHelper.sqrt_float(-a * ((float)Math.PI / 180) - (float)Math.PI);
        float a4 = MathHelper.cos(-a * ((float)Math.PI / 180) - (float)Math.PI);
        float a5 = -MathHelper.sqrt_float(-a2 * ((float)Math.PI / 180));
        float a6 = MathHelper.cos(-a2 * ((float)Math.PI / 180));
        return new Vec3(a4 * a5, a6, a3 * a5);
    }
}

