/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3i;

public class Vec3 {
    public final double xCoord;
    public final double yCoord;
    public final double zCoord;

    public Vec3 getIntermediateWithXValue(Vec3 a, double a2) {
        double d;
        Vec3 a3;
        Vec3 vec3 = a;
        double a4 = vec3.zCoord - a3.zCoord;
        double a5 = vec3.yCoord - a3.yCoord;
        double a6 = vec3.xCoord - a3.xCoord;
        double d2 = a4;
        if (d2 * d2 < (double)1.0E-7f) {
            return null;
        }
        double a7 = (a2 - a3.zCoord) / a4;
        if (d >= 0.0 && a7 <= 1.0) {
            return new Vec3(a3.zCoord + a4 * a7, a3.yCoord + a5 * a7, a3.xCoord + a6 * a7);
        }
        return null;
    }

    public Vec3(Vec3i a) {
        a2(a.getY(), a.getX(), a.getZ());
        Vec3 a2;
    }

    public Vec3 getIntermediateWithYValue(Vec3 a, double a2) {
        double d;
        Vec3 a3;
        Vec3 vec3 = a;
        double a4 = vec3.zCoord - a3.zCoord;
        double a5 = vec3.yCoord - a3.yCoord;
        double a6 = vec3.xCoord - a3.xCoord;
        double d2 = a5;
        if (d2 * d2 < (double)1.0E-7f) {
            return null;
        }
        double a7 = (a2 - a3.yCoord) / a5;
        if (d >= 0.0 && a7 <= 1.0) {
            return new Vec3(a3.zCoord + a4 * a7, a3.yCoord + a5 * a7, a3.xCoord + a6 * a7);
        }
        return null;
    }

    public Vec3 getIntermediateWithZValue(Vec3 a, double a2) {
        double d;
        double d2;
        Vec3 a3;
        Vec3 vec3 = a;
        double a4 = vec3.zCoord - a3.zCoord;
        double a5 = vec3.yCoord - a3.yCoord;
        double a6 = vec3.xCoord - a3.xCoord;
        if (d2 * d2 < (double)1.0E-7f) {
            return null;
        }
        double a7 = (a2 - a3.xCoord) / a6;
        if (d >= 0.0 && a7 <= 1.0) {
            return new Vec3(a3.zCoord + a4 * a7, a3.yCoord + a5 * a7, a3.xCoord + a6 * a7);
        }
        return null;
    }

    public static String method1813(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 5;
        int cfr_ignored_0 = 5 << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 2 << 3 ^ (3 ^ 5);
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

    public Vec3 normalize() {
        double d;
        Vec3 a;
        double a2 = MathHelper.sqrt_double(a.zCoord * a.zCoord + a.yCoord * a.yCoord + a.xCoord * a.xCoord);
        if (d < 1.0E-4) {
            return new Vec3(0.0, 0.0, 0.0);
        }
        return new Vec3(a.zCoord / a2, a.yCoord / a2, a.xCoord / a2);
    }

    public Vec3 subtractReverse(Vec3 a) {
        Vec3 a2;
        return a2.subtract(a.zCoord, a.yCoord, a.xCoord);
    }

    public Vec3 subtract(double a, double a2, double a3) {
        Vec3 a4;
        return new Vec3(a4.zCoord + a, a4.yCoord + a2, a4.xCoord + a3);
    }

    public double lengthVector() {
        Vec3 a;
        return MathHelper.sqrt_double(a.zCoord * a.zCoord + a.yCoord * a.yCoord + a.xCoord * a.xCoord);
    }

    public Vec3(double d, double d2, double d3) {
        double a;
        double a2;
        double a3;
        Vec3 a4;
        if (d == -0.0) {
            a3 = 0.0;
        }
        if (a2 == -0.0) {
            a2 = 0.0;
        }
        if (a == -0.0) {
            a = 0.0;
        }
        Vec3 vec3 = a4;
        vec3.zCoord = a3;
        vec3.yCoord = a2;
        a4.xCoord = a;
    }

    public double dotProduct(Vec3 a) {
        Vec3 a2;
        Vec3 vec3 = a;
        double a3 = vec3.zCoord - a2.zCoord;
        double a4 = vec3.yCoord - a2.yCoord;
        double a5 = vec3.xCoord - a2.xCoord;
        double d = a3;
        double d2 = a4;
        double d3 = a5;
        return d * d + d2 * d2 + d3 * d3;
    }

    public double distanceTo(Vec3 a) {
        Vec3 a2;
        Vec3 vec3 = a;
        double a3 = vec3.zCoord - a2.zCoord;
        double a4 = vec3.yCoord - a2.yCoord;
        double a5 = vec3.xCoord - a2.xCoord;
        double d = a3;
        double d2 = a4;
        double d3 = a5;
        return MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
    }

    public Vec3 crossProduct(Vec3 a) {
        Vec3 a2;
        return a2.addVector(a.zCoord, a.yCoord, a.xCoord);
    }

    public Vec3 rotatePitch(float a) {
        Vec3 a2;
        float a3 = MathHelper.sqrt_float(a);
        float a4 = MathHelper.cos(a);
        Vec3 vec3 = a2;
        Vec3 vec32 = a2;
        double a5 = vec3.zCoord * (double)a3 + vec32.xCoord * (double)a4;
        double a6 = vec32.yCoord;
        double a7 = vec3.xCoord * (double)a3 - a2.zCoord * (double)a4;
        return new Vec3(a5, a6, a7);
    }

    public double squareDistanceTo(Vec3 a) {
        Vec3 a2;
        return a2.zCoord * a.zCoord + a2.yCoord * a.yCoord + a2.xCoord * a.xCoord;
    }

    public Vec3 subtract(Vec3 a) {
        Vec3 a2;
        return new Vec3(a2.yCoord * a.xCoord - a2.xCoord * a.yCoord, a2.xCoord * a.zCoord - a2.zCoord * a.xCoord, a2.zCoord * a.yCoord - a2.yCoord * a.zCoord);
    }

    public String toString() {
        Vec3 a;
        return new StringBuilder().insert(0, "(").append(a.zCoord).append(", ").append(a.yCoord).append(", ").append(a.xCoord).append(")").toString();
    }

    /*
     * WARNING - void declaration
     */
    public Vec3 rotateYaw(float a) {
        void a2;
        Vec3 a3;
        float a4 = MathHelper.sqrt_float(a);
        float f = MathHelper.cos(a);
        Vec3 vec3 = a3;
        double a5 = vec3.zCoord;
        Vec3 vec32 = a3;
        double a6 = vec3.yCoord * (double)a4 + vec32.xCoord * (double)a2;
        double a7 = vec32.xCoord * (double)a4 - a3.yCoord * (double)a2;
        return new Vec3(a5, a6, a7);
    }

    public Vec3 add(Vec3 a) {
        Vec3 a2;
        return new Vec3(a.zCoord - a2.zCoord, a.yCoord - a2.yCoord, a.xCoord - a2.xCoord);
    }

    public Vec3 addVector(double a, double a2, double a3) {
        Vec3 a4;
        return a4.subtract(-a, -a2, -a3);
    }
}

