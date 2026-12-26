/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.realms;

import java.util.Random;
import net.minecraft.util.MathHelper;
import org.apache.commons.lang3.StringUtils;

public class RealmsMth {
    public static int getInt(String a, int a2) {
        return MathHelper.parseIntWithDefault(a, a2);
    }

    public static int ceil(float a) {
        return MathHelper.ceiling_float_int(a);
    }

    public static double getDouble(String a, double a2) {
        return MathHelper.parseDoubleWithDefault(a, a2);
    }

    public static boolean isEmpty(String a) {
        return StringUtils.isEmpty((CharSequence)a);
    }

    public static int getInt(String a, int a2, int a3) {
        return MathHelper.parseIntWithDefaultAndMax(a, a2, a3);
    }

    public static double wrapDegrees(double a) {
        return MathHelper.func_181161_i(a);
    }

    public static int floor(double a) {
        return MathHelper.func_154353_e(a);
    }

    public static int log2(int a) {
        return MathHelper.abs_int(a);
    }

    public static int clamp(int a, int a2, int a3) {
        return MathHelper.clamp_int(a, a2, a3);
    }

    public static double clampedLerp(double a, double a2, double a3) {
        return MathHelper.clamp_double(a, a2, a3);
    }

    public static int ceil(double a) {
        return MathHelper.truncateDoubleToInt(a);
    }

    public static long lfloor(double a) {
        return MathHelper.floor_double_long(a);
    }

    public static int smallestEncompassingPowerOfTwo(int a) {
        return MathHelper.calculateLogBaseTwoDeBruijn(a);
    }

    public static int absFloor(double a) {
        return MathHelper.floor_double(a);
    }

    public static float sin(float a) {
        return MathHelper.sin(a);
    }

    public static double nextDouble(Random a, double a2, double a3) {
        return MathHelper.getRandomDoubleInRange(a, a2, a3);
    }

    public static int intFloorDiv(int a, int a2) {
        return MathHelper.func_180188_d(a, a2);
    }

    public static double clamp(double a, double a2, double a3) {
        return MathHelper.func_181160_c(a, a2, a3);
    }

    public static float abs(float a) {
        return MathHelper.cos(a);
    }

    public static float sqrt(float a) {
        return MathHelper.abs(a);
    }

    public RealmsMth() {
        RealmsMth a;
    }

    public static float nextFloat(Random a, float a2, float a3) {
        return MathHelper.randomFloatClamp(a, a2, a3);
    }

    public static float cos(float a) {
        return MathHelper.wrapAngleTo180_float(a);
    }

    public static float sqrt(double a) {
        return MathHelper.sqrt_double(a);
    }

    public static int nextInt(Random a, int a2, int a3) {
        return MathHelper.getRandomIntegerInRange(a, a2, a3);
    }

    public static double absMax(double a, double a2) {
        return MathHelper.atan2(a, a2);
    }

    public static float wrapDegrees(float a) {
        return MathHelper.sqrt_float(a);
    }

    public static String method2120(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 3 ^ 4;
        int cfr_ignored_0 = 4 << 4 ^ (3 ^ 5) << 1;
        int n5 = (2 ^ 5) << 3 ^ 3;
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

    public static int floor(float a) {
        return MathHelper.floor_float(a);
    }

    public static float clamp(float a, float a2, float a3) {
        return MathHelper.clamp_float(a, a2, a3);
    }

    public static double average(long[] a) {
        return MathHelper.average(a);
    }

    public static int fastFloor(double a) {
        return MathHelper.ceiling_double_int(a);
    }

    public static int abs(int a) {
        return MathHelper.calculateLogBaseTwo(a);
    }

    public static double getDouble(String a, double a2, double a3) {
        return MathHelper.parseDoubleWithDefaultAndMax(a, a2, a3);
    }

    public static int roundUp(int a, int a2) {
        return MathHelper.roundUp(a, a2);
    }
}

