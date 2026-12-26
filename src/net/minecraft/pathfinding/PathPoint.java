/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.util.MathHelper;

public class PathPoint {
    public boolean visited;
    public final int xCoord;
    public float totalPathDistance;
    public int yCoord;
    public PathPoint previous;
    public float distanceToNext;
    public final int zCoord;
    public float distanceToTarget;
    public final int hash;
    private final int index;

    public boolean equals(Object a) {
        PathPoint a2;
        if (!(a instanceof PathPoint)) {
            return false;
        }
        PathPoint a3 = (PathPoint)a;
        if (a2.index == a3.index && a2.xCoord == a3.xCoord && a2.hash == a3.hash && a2.zCoord == a3.zCoord) {
            return true;
        }
        return false;
    }

    public static int makeHash(int a, int a2, int a3) {
        return a2 & 0xFF | (a & Short.MAX_VALUE) << 8 | (a3 & Short.MAX_VALUE) << 24 | (a < 0 ? Integer.MIN_VALUE : 0) | (a3 < 0 ? 32768 : 0);
    }

    public float distanceTo(PathPoint a) {
        PathPoint a2;
        PathPoint pathPoint = a;
        float a3 = pathPoint.xCoord - a2.xCoord;
        float a4 = pathPoint.hash - a2.hash;
        float a5 = pathPoint.zCoord - a2.zCoord;
        float f = a3;
        float f2 = a4;
        float f3 = a5;
        return f * f + f2 * f2 + f3 * f3;
    }

    public int hashCode() {
        PathPoint a;
        return a.index;
    }

    public String toString() {
        PathPoint a;
        return a.xCoord + ", " + a.hash + ", " + a.zCoord;
    }

    public boolean isAssigned() {
        PathPoint a;
        if (a.yCoord >= 0) {
            return true;
        }
        return false;
    }

    public static String method1865(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 5;
        int cfr_ignored_0 = 4 << 4 ^ (2 << 2 ^ 1);
        int n4 = n2;
        int n5 = 5 << 4 ^ 5;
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

    public float distanceToSquared(PathPoint a) {
        PathPoint a2;
        PathPoint pathPoint = a;
        float a3 = pathPoint.xCoord - a2.xCoord;
        float a4 = pathPoint.hash - a2.hash;
        float a5 = pathPoint.zCoord - a2.zCoord;
        float f = a3;
        float f2 = a4;
        float f3 = a5;
        return MathHelper.abs(f * f + f2 * f2 + f3 * f3);
    }

    /*
     * WARNING - void declaration
     */
    public PathPoint(int n, int n2, int n3) {
        void a;
        void a2;
        void a3;
        PathPoint a4;
        PathPoint pathPoint = a4;
        PathPoint pathPoint2 = a4;
        a4.yCoord = -1;
        pathPoint2.xCoord = a3;
        pathPoint2.hash = a2;
        pathPoint.zCoord = a;
        pathPoint.index = PathPoint.makeHash(n, (int)a2, (int)a);
    }
}

