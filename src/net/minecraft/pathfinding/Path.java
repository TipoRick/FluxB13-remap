/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.pathfinding.PathPoint;

public class Path {
    private int count = 0;
    private PathPoint[] pathPoints;

    public PathPoint dequeue() {
        Path a;
        Path path = a;
        PathPoint a2 = path.pathPoints[0];
        path.pathPoints[0] = a.pathPoints[--a.count];
        Path path2 = a;
        a.pathPoints[path2.count] = null;
        if (path2.count > 0) {
            a.sortForward(0);
        }
        a2.yCoord = -1;
        return a2;
    }

    public PathPoint addPoint(PathPoint a) {
        Path a2;
        if (a.yCoord >= 0) {
            throw new IllegalStateException("OW KNOWS!");
        }
        Path path = a2;
        if (path.count == path.pathPoints.length) {
            PathPoint[] a3 = new PathPoint[a2.count << 1];
            System.arraycopy(a2.pathPoints, 0, a3, 0, a2.count);
            a2.pathPoints = a3;
        }
        Path path2 = a2;
        path2.pathPoints[a2.count] = a;
        a.yCoord = path2.count;
        int n = path2.count;
        path2.count = n + 1;
        a2.sortBack(n);
        return a;
    }

    public static String method351(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 2 << 3 ^ 5;
        int cfr_ignored_0 = 4 << 4 ^ (2 ^ 5) << 1;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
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

    private void sortBack(int a) {
        PathPoint a2;
        block2: {
            Path path;
            Path a3;
            a2 = a3.pathPoints[a];
            float a4 = a2.distanceToTarget;
            int n = a;
            while (n > 0) {
                int a5 = a - 1 >> 1;
                PathPoint a6 = a3.pathPoints[a5];
                if (a4 >= a6.distanceToTarget) {
                    path = a3;
                    break block2;
                }
                a3.pathPoints[a] = a6;
                a6.yCoord = a;
                n = a5;
            }
            path = a3;
        }
        path.pathPoints[a] = a2;
        a2.yCoord = a;
    }

    public void changeDistance(PathPoint a, float a2) {
        Path a3;
        float a4 = a.distanceToTarget;
        a.distanceToTarget = a2;
        if (a2 < a4) {
            a3.sortBack(a.yCoord);
            return;
        }
        a3.sortForward(a.yCoord);
    }

    public void clearPath() {
        Path a;
        ((Object)a)();
        a.pathPoints = new PathPoint[1024];
    }

    public boolean isPathEmpty() {
        Path a;
        if (a.count == 0) {
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void sortForward(int a) {
        Path a2;
        PathPoint a3 = a2.pathPoints[a];
        float a4 = a3.distanceToTarget;
        while (true) {
            float a5;
            float f;
            PathPoint a6;
            Path path;
            int a7 = 1 + (a << 1);
            int a8 = a7 + 1;
            if (a7 >= a2.count) {
                path = a2;
                break;
            }
            PathPoint a9 = a2.pathPoints[a7];
            float a10 = a9.distanceToTarget;
            if (a8 >= a2.count) {
                a6 = null;
                float f2 = Float.POSITIVE_INFINITY;
                f = a10;
            } else {
                a6 = a2.pathPoints[a8];
                a5 = a6.distanceToTarget;
                f = a10;
            }
            if (f < a5) {
                if (a10 >= a4) {
                    path = a2;
                    break;
                }
                a2.pathPoints[a] = a9;
                a9.yCoord = a;
                a = a7;
                continue;
            }
            if (a5 >= a4) {
                path = a2;
                break;
            }
            a2.pathPoints[a] = a6;
            a6.yCoord = a;
            a = a8;
        }
        path.pathPoints[a] = a3;
        a3.yCoord = a;
    }
}

