/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$1;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;

public class Class2573
extends BlockPos {
    private boolean flag;
    private int intValue;
    private int intValue2;
    private int intValue3;
    private int intValue4;
    private Class2573[] array;

    public int getIntValue2() {
        Class2573 a;
        return a.intValue2;
    }

    public BlockPos method2941(EnumFacing a, int a2) {
        Class2573 a3;
        if (a2 == 1) {
            return a3.method2942(a);
        }
        return super.offset(a, a2);
    }

    public BlockPos method2942(EnumFacing a) {
        int a2;
        Class2573 a3;
        Class2573 a4;
        if (a4.intValue4 <= 0) {
            return super.offset(a, 1);
        }
        if (a4.array == null) {
            a4.array = new Class2573[EnumFacing.array.length];
        }
        if (a4.flag) {
            a4.method2943();
        }
        if ((a3 = a4.array[a2 = a.getFrontOffsetY()]) == null) {
            Class2573 class2573 = a4;
            int a5 = class2573.intValue + a.getHorizontalIndex();
            int a6 = class2573.intValue3 + a.getFrontOffsetX();
            int a7 = class2573.intValue2 + a.getFrontOffsetZ();
            class2573.array[a2] = a3 = new Class2573(a5, a6, a7, a4.intValue4 - 1);
        }
        return a3;
    }

    public Class2573(double a, double a2, double a3) {
        a4(MathHelper.floor_double(a), MathHelper.floor_double(a2), MathHelper.floor_double(a3));
        Class2573 a4;
    }

    /*
     * WARNING - void declaration
     */
    public Class2573(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        Class2573 a4;
        Class2573 class2573 = a4;
        Class2573 class25732 = a4;
        super(0, 0, 0);
        class25732.intValue = a3;
        class25732.intValue3 = a2;
        class2573.intValue2 = a;
        class2573.intValue4 = n4;
    }

    private void method2943() {
        int a;
        int n = a = 0;
        while (true) {
            Class2573 a2;
            if (n >= 6) break;
            Class2573 a3 = a2.array[a];
            if (a3 != null) {
                EnumFacing a4 = EnumFacing.array[a];
                Class2573 class2573 = a2;
                int a5 = class2573.intValue + a4.getHorizontalIndex();
                int a6 = class2573.intValue3 + a4.getFrontOffsetX();
                int a7 = class2573.intValue2 + a4.getFrontOffsetZ();
                a3.method2947(a5, a6, a7);
            }
            n = ++a;
        }
        a2.flag = false;
    }

    public void method2944(double a, double a2, double a3) {
        Class2573 a4;
        a4.method2947(MathHelper.floor_double(a), MathHelper.floor_double(a2), MathHelper.floor_double(a3));
    }

    public static Iterable method2945(BlockPos a, BlockPos a2) {
        BlockPos a3 = new BlockPos(Math.min(a.getY(), a2.getY()), Math.min(a.getX(), a2.getX()), Math.min(a.getZ(), a2.getZ()));
        BlockPos a4 = new BlockPos(Math.max(a.getY(), a2.getY()), Math.max(a.getX(), a2.getX()), Math.max(a.getZ(), a2.getZ()));
        return new BlockPos$1(a3, a4);
    }

    public Class2573(int a, int a2, int a3) {
        a4(a, a2, a3, 0);
        Class2573 a4;
    }

    public int getIntValue3() {
        Class2573 a;
        return a.intValue3;
    }

    /*
     * WARNING - void declaration
     */
    public void method2947(int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        Class2573 a4;
        Class2573 class2573 = a4;
        Class2573 class25732 = a4;
        class25732.intValue = a3;
        class25732.intValue3 = a2;
        class2573.intValue2 = a;
        class2573.flag = true;
    }

    public int getIntValue() {
        Class2573 a;
        return a.intValue;
    }
}

