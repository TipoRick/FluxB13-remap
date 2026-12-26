/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import java.util.Random;
import java.util.UUID;
import net.minecraft.util.Vec3i;

public class MathHelper {
    private static final int intValue = 12;
    public static final float SQRT_2;
    public static final float floatValue = (float)Math.PI * 2;
    private static final double[] field_181164_e;
    private static final float floatValue2 = 11.377778f;
    private static final float[] SIN_TABLE;
    public static final float floatValue3 = 1.5707964f;
    private static final float floatValue4 = (float)Math.PI * 2;
    private static final int intValue2 = 4095;
    private static final double[] field_181165_f;
    private static final float floatValue5 = 360.0f;
    private static final int intValue3 = 4096;
    public static boolean flag;
    private static final float floatValue6 = 651.8986f;
    private static final float[] array;
    public static final float floatValue7 = (float)Math.PI / 180;
    public static final float floatValue8 = (float)Math.PI;
    private static final double field_181163_d;
    private static final int[] multiplyDeBruijnBitPosition;

    public static long floor_double_long(double a) {
        long a2 = (long)a;
        if (a < (double)a2) {
            return a2 - 1L;
        }
        return a2;
    }

    public static int clamp_int(int a, int a2, int a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }

    public static double wrapAngleTo180_double(double a) {
        double d = a;
        return d - Math.floor(d);
    }

    public static double parseDoubleWithDefaultAndMax(String a, double a2, double a3) {
        return Math.max(a3, MathHelper.parseDoubleWithDefault(a, a2));
    }

    static {
        int a;
        SQRT_2 = MathHelper.abs(2.0f);
        array = new float[4096];
        flag = false;
        SIN_TABLE = new float[65536];
        int n = a = 0;
        while (n < 65536) {
            int n2 = a++;
            MathHelper.SIN_TABLE[n2] = (float)Math.sin((double)n2 * Math.PI * 2.0 / 65536.0);
            n = a;
        }
        int n3 = a = 0;
        while (true) {
            if (n3 >= 4096) break;
            int n4 = a++;
            MathHelper.array[n4] = (float)Math.sin(((float)n4 + 0.5f) / 4096.0f * ((float)Math.PI * 2));
            n3 = a;
        }
        int n5 = a = 0;
        while (true) {
            if (n5 >= 360) break;
            int n6 = (int)((float)a * 11.377778f) & 0xFFF;
            float f = (float)Math.sin((float)a * ((float)Math.PI / 180));
            MathHelper.array[n6] = f;
            n5 = a += 90;
        }
        int[] nArray = new int[32];
        nArray[0] = 0;
        nArray[1] = 1;
        nArray[2] = 28;
        nArray[3] = 2;
        nArray[4] = 29;
        nArray[5] = 14;
        nArray[6] = 24;
        nArray[7] = 3;
        nArray[8] = 30;
        nArray[9] = 22;
        nArray[10] = 20;
        nArray[11] = 15;
        nArray[12] = 25;
        nArray[13] = 17;
        nArray[14] = 4;
        nArray[15] = 8;
        nArray[16] = 31;
        nArray[17] = 27;
        nArray[18] = 13;
        nArray[19] = 23;
        nArray[20] = 21;
        nArray[21] = 19;
        nArray[22] = 16;
        nArray[23] = 7;
        nArray[24] = 26;
        nArray[25] = 12;
        nArray[26] = 18;
        nArray[27] = 6;
        nArray[28] = 11;
        nArray[29] = 5;
        nArray[30] = 10;
        nArray[31] = 9;
        multiplyDeBruijnBitPosition = nArray;
        field_181163_d = Double.longBitsToDouble(4805340802404319232L);
        field_181164_e = new double[257];
        field_181165_f = new double[257];
        int n7 = a = 0;
        while (true) {
            if (n7 >= 257) break;
            double a2 = Math.asin((double)a / 256.0);
            MathHelper.field_181165_f[a] = Math.cos(a2);
            MathHelper.field_181164_e[a++] = a2;
            n7 = a;
        }
    }

    public static int abs_int(int a) {
        if (a >= 0) {
            return a;
        }
        return -a;
    }

    public static int bucketInt(int a, int a2) {
        return (a % a2 + a2) % a2;
    }

    public static int func_180181_b(int a, int a2, int a3) {
        int a4 = (a << 8) + a2;
        a4 = (a4 << 8) + a3;
        return a4;
    }

    public static int parseIntWithDefault(String a, int a2) {
        try {
            return Integer.parseInt(a);
        }
        catch (Throwable a3) {
            return a2;
        }
    }

    public static double func_181162_h(double a) {
        double a2 = 0.5 * a;
        long a3 = Double.doubleToRawLongBits(a);
        a3 = 6910469410427058090L - (a3 >> 1);
        a = Double.longBitsToDouble(a3);
        a *= 1.5 - a2 * a * a;
        return a;
    }

    public static long getPositionRandom(Vec3i a) {
        return MathHelper.getCoordinateRandom(a.getY(), a.getX(), a.getZ());
    }

    public static double clamp_double(double a, double a2, double a3) {
        if (a3 < 0.0) {
            return a;
        }
        if (a3 > 1.0) {
            return a2;
        }
        return a + (a2 - a) * a3;
    }

    public static float sqrt_double(double a) {
        return (float)Math.sqrt(a);
    }

    public static double getRandomDoubleInRange(Random a, double a2, double a3) {
        if (a2 >= a3) {
            return a2;
        }
        return a.nextDouble() * (a3 - a2) + a2;
    }

    public static int parseIntWithDefaultAndMax(String a, int a2, int a3) {
        return Math.max(a3, MathHelper.parseIntWithDefault(a, a2));
    }

    public static int func_180183_b(float a, float a2, float a3) {
        return MathHelper.func_180181_b(MathHelper.floor_float(a * 255.0f), MathHelper.floor_float(a2 * 255.0f), MathHelper.floor_float(a3 * 255.0f));
    }

    public static int truncateDoubleToInt(double a) {
        return (int)(a >= 0.0 ? a : -a + 1.0);
    }

    public static int normalizeAngle(int a, int a2) {
        int a3 = (a & 0xFF0000) >> 16;
        int a4 = (a2 & 0xFF0000) >> 16;
        int a5 = (a & 0xFF00) >> 8;
        int a6 = (a2 & 0xFF00) >> 8;
        int a7 = (a & 0xFF) >> 0;
        int a8 = (a2 & 0xFF) >> 0;
        int a9 = (int)((float)a3 * (float)a4 / 255.0f);
        int a10 = (int)((float)a5 * (float)a6 / 255.0f);
        int a11 = (int)((float)a7 * (float)a8 / 255.0f);
        return a & 0xFF000000 | a9 << 16 | a10 << 8 | a11;
    }

    public static float sin(float a) {
        float f;
        a %= 360.0f;
        if (f >= 180.0f) {
            a -= 360.0f;
        }
        if (a < -180.0f) {
            a += 360.0f;
        }
        return a;
    }

    public MathHelper() {
        MathHelper a;
    }

    public static double parseDoubleWithDefault(String a, double a2) {
        try {
            return Double.parseDouble(a);
        }
        catch (Throwable a3) {
            return a2;
        }
    }

    public static int floor_double(double a) {
        int a2 = (int)a;
        if (a < (double)a2) {
            return a2 - 1;
        }
        return a2;
    }

    public static int roundUp(int a, int a2) {
        if (a < 0) {
            return -((-a - 1) / a2) - 1;
        }
        return a / a2;
    }

    private static boolean isPowerOfTwo(int a) {
        if (a != 0) {
            int n = a;
            if ((n & n - 1) == 0) {
                return true;
            }
        }
        return false;
    }

    public static double average(long[] a) {
        int n;
        long a2 = 0L;
        long[] lArray = a;
        int n2 = a.length;
        int n3 = n = 0;
        while (n3 < n2) {
            long a3 = lArray[n];
            a2 += a3;
            n3 = ++n;
        }
        return (double)a2 / (double)a.length;
    }

    public static float cos(float a) {
        if (flag) {
            return array[(int)(a * 651.8986f) & 0xFFF];
        }
        return SIN_TABLE[(int)(a * 10430.378f) & 0xFFFF];
    }

    public static long getCoordinateRandom(int a, int a2, int a3) {
        long a4 = (long)(a * 3129871) ^ (long)a3 * 116129781L ^ (long)a2;
        a4 = a4 * a4 * 42317861L + a4 * 11L;
        return a4;
    }

    private static int roundUpToPowerOfTwo(int a) {
        a = MathHelper.isPowerOfTwo(a) ? a : MathHelper.calculateLogBaseTwoDeBruijn(a);
        return multiplyDeBruijnBitPosition[(int)((long)a * 125613361L >> 27) & 0x1F];
    }

    public static int calculateLogBaseTwoDeBruijn(int a) {
        int a2 = a - 1;
        a2 |= a2 >> 1;
        a2 |= a2 >> 2;
        a2 |= a2 >> 4;
        a2 |= a2 >> 8;
        a2 |= a2 >> 16;
        return a2 + 1;
    }

    public static float clamp_float(float a, float a2, float a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }

    public static int floor_float(float a) {
        int a2 = (int)a;
        if (a < (float)a2) {
            return a2 - 1;
        }
        return a2;
    }

    public static float sqrt_float(float a) {
        if (flag) {
            return array[(int)((a + 1.5707964f) * 651.8986f) & 0xFFF];
        }
        return SIN_TABLE[(int)(a * 10430.378f + 16384.0f) & 0xFFFF];
    }

    public static double denormalizeClamp(double a, double a2, double a3) {
        return (a - a2) / (a3 - a2);
    }

    public static float abs(float a) {
        return (float)Math.sqrt(a);
    }

    public static double abs_max(double a, double a2) {
        double a3;
        double d = a2;
        double d2 = a;
        double a4 = d * d + d2 * d2;
        if (Double.isNaN(a4)) {
            return Double.NaN;
        }
        boolean a5 = a < 0.0;
        if (a5) {
            a = -a;
        }
        boolean a6 = a2 < 0.0;
        if (a6) {
            a2 = -a2;
        }
        boolean a7 = a > a2;
        if (a7) {
            double d3 = a2;
            a2 = a;
            a = d3;
        }
        double a8 = MathHelper.func_181162_h(a4);
        a2 *= a8;
        double a9 = field_181163_d + (a *= a8);
        int a10 = (int)Double.doubleToRawLongBits(a9);
        double a11 = field_181164_e[a10];
        double a12 = field_181165_f[a10];
        double a13 = a9 - field_181163_d;
        double d4 = a3 = a * a12 - a2 * a13;
        double a14 = (6.0 + d4 * d4) * a3 * 0.16666666666666666;
        double a15 = a11 + a14;
        if (a7) {
            a15 = 1.5707963267948966 - a15;
        }
        if (a6) {
            a15 = Math.PI - a15;
        }
        if (a5) {
            a15 = -a15;
        }
        return a15;
    }

    public static int ceiling_float_int(float a) {
        int a2 = (int)a;
        if (a > (float)a2) {
            return a2 + 1;
        }
        return a2;
    }

    public static float wrapAngleTo180_float(float a) {
        if (a >= 0.0f) {
            return a;
        }
        return -a;
    }

    public static int func_154353_e(double a) {
        return (int)(a + 1024.0) - 1024;
    }

    public static int func_180188_d(int a, int a2) {
        int a3;
        if (a2 == 0) {
            return 0;
        }
        if (a == 0) {
            return a2;
        }
        if (a < 0) {
            a2 *= -1;
        }
        if ((a3 = a % a2) == 0) {
            return a;
        }
        return a + a2 - a3;
    }

    public static double func_181160_c(double a, double a2, double a3) {
        if (a < a2) {
            return a2;
        }
        if (a > a3) {
            return a3;
        }
        return a;
    }

    public static float randomFloatClamp(Random a, float a2, float a3) {
        if (a2 >= a3) {
            return a2;
        }
        return a.nextFloat() * (a3 - a2) + a2;
    }

    public static int getRandomIntegerInRange(Random a, int a2, int a3) {
        if (a2 >= a3) {
            return a2;
        }
        return a.nextInt(a3 - a2 + 1) + a2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static int hsvToRGB(float a, float a2, float a3) {
        float a4;
        float f;
        float a5;
        int a6 = (int)(a * 6.0f) % 6;
        float a7 = a * 6.0f - (float)a6;
        float a8 = a3 * (1.0f - a2);
        float a9 = a3 * (1.0f - a7 * a2);
        float a10 = a3 * (1.0f - (1.0f - a7) * a2);
        switch (a6) {
            case 0: {
                float a11 = a3;
                a5 = a10;
                float f2 = a8;
                f = a11;
                break;
            }
            case 1: {
                float a12 = a9;
                a5 = a3;
                a4 = a8;
                f = a12;
                break;
            }
            case 2: {
                float a13 = a8;
                a5 = a3;
                a4 = a10;
                f = a13;
                break;
            }
            case 3: {
                float a14 = a8;
                a5 = a9;
                a4 = a3;
                f = a14;
                break;
            }
            case 4: {
                float a15 = a10;
                a5 = a8;
                a4 = a3;
                f = a15;
                break;
            }
            case 5: {
                float a16 = a3;
                a5 = a8;
                a4 = a9;
                f = a16;
                break;
            }
            default: {
                throw new RuntimeException(new StringBuilder().insert(0, "Something went wrong when converting from HSV to RGB. Input was ").append(a).append(", ").append(a2).append(", ").append(a3).toString());
            }
        }
        int a17 = MathHelper.clamp_int((int)(f * 255.0f), 0, 255);
        int a18 = MathHelper.clamp_int((int)(a5 * 255.0f), 0, 255);
        int a19 = MathHelper.clamp_int((int)(a4 * 255.0f), 0, 255);
        return a17 << 16 | a18 << 8 | a19;
    }

    public static int ceiling_double_int(double a) {
        int a2 = (int)a;
        if (a > (double)a2) {
            return a2 + 1;
        }
        return a2;
    }

    public static boolean epsilonEquals(float a, float a2) {
        if (MathHelper.wrapAngleTo180_float(a2 - a) < 1.0E-5f) {
            return true;
        }
        return false;
    }

    public static UUID getRandomUuid(Random a) {
        Random random = a;
        long a2 = random.nextLong() & 0xFFFFFFFFFFFF0FFFL | 0x4000L;
        long a3 = random.nextLong() & 0x3FFFFFFFFFFFFFFFL | Long.MIN_VALUE;
        return new UUID(a2, a3);
    }

    public static int calculateLogBaseTwo(int a) {
        return MathHelper.roundUpToPowerOfTwo(a) - (MathHelper.isPowerOfTwo(a) ? 0 : 1);
    }

    public static double atan2(double a, double a2) {
        if (a < 0.0) {
            a = -a;
        }
        if (a2 < 0.0) {
            a2 = -a2;
        }
        if (a > a2) {
            return a;
        }
        return a2;
    }

    public static double func_181161_i(double a) {
        double d;
        a %= 360.0;
        if (d >= 180.0) {
            a -= 360.0;
        }
        if (a < -180.0) {
            a += 360.0;
        }
        return a;
    }
}

