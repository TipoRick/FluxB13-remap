/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.block.Block;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;
import today.flux.utility.Wrapper;

public class Class1475 {
    private double doubleValue;
    private double doubleValue2;
    private float floatValue;
    private float floatValue2;
    private double doubleValue3;

    /*
     * WARNING - void declaration
     */
    public Class1475(EntityLivingBase entityLivingBase) {
        void a;
        Class1475 a2;
        Class1475 class1475 = a2;
        Class1475 class14752 = a2;
        void v2 = a;
        a2.doubleValue3 = v2.movedDistance;
        class14752.doubleValue = (double)v2.entityLivingToAttack;
        class14752.doubleValue2 = a.limbSwingAmount;
        class1475.floatValue2 = 0.0f;
        class1475.floatValue = 0.0f;
    }

    public float getFloatValue2() {
        Class1475 a;
        return a.floatValue2;
    }

    /*
     * WARNING - void declaration
     */
    public Class1475(double d, double d2, double d3, float f, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        Class1475 a5;
        Class1475 class1475 = a5;
        Class1475 class14752 = a5;
        a5.doubleValue3 = a4;
        class14752.doubleValue = a3;
        class14752.doubleValue2 = a2;
        class1475.floatValue2 = a;
        class1475.floatValue = f2;
    }

    public Class1475 method1162(double a) {
        Class1475 a2;
        a2.doubleValue2 = a;
        return a2;
    }

    public Class1475 method1163(float a) {
        Class1475 a2;
        a2.floatValue = a;
        return a2;
    }

    public Class1475 method1164(double a) {
        Class1475 a2;
        a2.doubleValue3 = a;
        return a2;
    }

    public double getDoubleValue3() {
        Class1475 a;
        return a.doubleValue3;
    }

    public Class1475 method1166(double a) {
        Class1475 a2;
        a2.doubleValue = a;
        return a2;
    }

    public double getDoubleValue() {
        Class1475 a;
        return a.doubleValue;
    }

    public BlockPos method1168() {
        Class1475 a;
        return new BlockPos(a.getDoubleValue3(), a.getDoubleValue(), a.getDoubleValue2());
    }

    public Class1475 method1169(int a, int a2, int a3) {
        Class1475 a4;
        Class1475 class1475 = a4;
        class1475.doubleValue3 -= (double)a;
        class1475.doubleValue -= (double)a2;
        class1475.doubleValue2 -= (double)a3;
        return class1475;
    }

    public Class1475 method1170(int a, int a2, int a3) {
        Class1475 a4;
        Class1475 class1475 = a4;
        class1475.doubleValue3 += (double)a;
        class1475.doubleValue += (double)a2;
        class1475.doubleValue2 += (double)a3;
        return class1475;
    }

    /*
     * WARNING - void declaration
     */
    public Class1475(double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        Class1475 a4;
        Class1475 class1475 = a4;
        Class1475 class14752 = a4;
        a4.doubleValue3 = a3;
        class14752.doubleValue = a2;
        class14752.doubleValue2 = a;
        class1475.floatValue2 = 0.0f;
        class1475.floatValue = 0.0f;
    }

    public static Class1475 method1171(BlockPos a) {
        return new Class1475(a.getY(), a.getX(), a.getZ());
    }

    public double method1172(Class1475 a) {
        Class1475 a2;
        Class1475 class1475 = a;
        double a3 = class1475.doubleValue3 - a2.doubleValue3;
        double a4 = class1475.doubleValue2 - a2.doubleValue2;
        double a5 = class1475.doubleValue - a2.doubleValue;
        double d = a3;
        double d2 = a5;
        double d3 = a4;
        return Math.sqrt(d * d + d2 * d2 + d3 * d3);
    }

    public Class1475 method1173(float a) {
        Class1475 a2;
        a2.floatValue2 = a;
        return a2;
    }

    public Class1475 method1174(double a, double a2, double a3) {
        Class1475 a4;
        Class1475 class1475 = a4;
        class1475.doubleValue3 -= a;
        class1475.doubleValue -= a2;
        class1475.doubleValue2 -= a3;
        return class1475;
    }

    public double method1175(Class1475 a) {
        Class1475 a2;
        double d = a.doubleValue - a2.doubleValue;
        return Math.sqrt(d * d);
    }

    public float getFloatValue() {
        Class1475 a;
        return a.floatValue;
    }

    public double getDoubleValue2() {
        Class1475 a;
        return a.doubleValue2;
    }

    /*
     * WARNING - void declaration
     */
    public Class1475(BlockPos blockPos) {
        void a;
        Class1475 a2;
        Class1475 class1475 = a2;
        Class1475 class14752 = a2;
        void v2 = a;
        a2.doubleValue3 = v2.getY();
        class14752.doubleValue = v2.getX();
        class14752.doubleValue2 = a.getZ();
        class1475.floatValue2 = 0.0f;
        class1475.floatValue = 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public Class1475(int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        Class1475 a4;
        Class1475 class1475 = a4;
        Class1475 class14752 = a4;
        a4.doubleValue3 = (double)a3;
        class14752.doubleValue = (double)a2;
        class14752.doubleValue2 = (double)a;
        class1475.floatValue2 = 0.0f;
        class1475.floatValue = 0.0f;
    }

    public double method1178(Class1475 a) {
        Class1475 a2;
        Class1475 class1475 = a;
        double a3 = class1475.doubleValue3 - a2.doubleValue3;
        double a4 = class1475.doubleValue2 - a2.doubleValue2;
        double d = a3;
        double d2 = a4;
        return Math.sqrt(d * d + d2 * d2);
    }

    public Class1475 method1179(double a, double a2, double a3) {
        Class1475 a4;
        Class1475 class1475 = a4;
        class1475.doubleValue3 += a;
        class1475.doubleValue += a2;
        class1475.doubleValue2 += a3;
        return class1475;
    }

    public Vec3 method1180() {
        Class1475 a;
        return new Vec3(a.doubleValue3, a.doubleValue, a.doubleValue2);
    }

    public Block method1181() {
        Class1475 a;
        return Wrapper.method2414().getBlockState(a.method1168()).getBlock();
    }

    public static String method1182(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ (2 ^ 5);
        int n4 = n2;
        int n5 = 1 << 3 ^ 4;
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

