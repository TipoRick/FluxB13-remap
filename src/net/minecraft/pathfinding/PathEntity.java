/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.Vec3;

public class PathEntity {
    private int currentPathIndex;
    private final PathPoint[] points;
    private int pathLength;

    public boolean isFinished() {
        PathEntity a;
        PathEntity pathEntity = a;
        if (pathEntity.currentPathIndex >= pathEntity.pathLength) {
            return true;
        }
        return false;
    }

    public void setCurrentPathLength(int a) {
        a.currentPathIndex = a;
    }

    /*
     * WARNING - void declaration
     */
    public PathEntity(PathPoint[] pathPointArray) {
        void a;
        PathEntity a2;
        PathEntity pathEntity = a2;
        pathEntity.points = a;
        pathEntity.pathLength = pathPointArray.length;
    }

    public Vec3 getPosition(Entity entity) {
        PathEntity a;
        PathEntity pathEntity = a;
        return pathEntity.getVectorFromIndex(entity, pathEntity.currentPathIndex);
    }

    public PathPoint getFinalPathPoint() {
        PathEntity a;
        if (a.pathLength > 0) {
            PathEntity pathEntity = a;
            return pathEntity.points[pathEntity.pathLength - 1];
        }
        return null;
    }

    public boolean isSamePath(PathEntity a) {
        int a2;
        PathEntity a3;
        if (a == null) {
            return false;
        }
        if (a.points.length != a3.points.length) {
            return false;
        }
        int n = a2 = 0;
        while (n < a3.points.length) {
            if (a3.points[a2].xCoord != a.points[a2].xCoord || a3.points[a2].hash != a.points[a2].hash || a3.points[a2].zCoord != a.points[a2].zCoord) {
                return false;
            }
            n = ++a2;
        }
        return true;
    }

    public int getCurrentPathLength() {
        PathEntity a;
        return a.currentPathIndex;
    }

    public static String method3210(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = 5 << 4 ^ 3 << 1;
        int n4 = n2;
        int n5 = (2 ^ 5) << 4 ^ 1;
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

    public boolean isDestinationSame(Vec3 a) {
        PathEntity a2;
        PathPoint a3 = a2.getFinalPathPoint();
        if (a3 == null) {
            return false;
        }
        if (a3.xCoord == (int)a.zCoord && a3.zCoord == (int)a.xCoord) {
            return true;
        }
        return false;
    }

    public void setCurrentPathIndex(int a) {
        a.pathLength = a;
    }

    public PathPoint getPathPointFromIndex(int a) {
        PathEntity a2;
        return a2.points[a];
    }

    public void incrementPathIndex() {
        PathEntity a;
        ++a.currentPathIndex;
    }

    public int getCurrentPathIndex() {
        PathEntity a;
        return a.pathLength;
    }

    public Vec3 getVectorFromIndex(Entity a, int a2) {
        PathEntity a3;
        PathEntity pathEntity = a3;
        double a4 = (double)pathEntity.points[a2].xCoord + (double)((int)(a.fallDistance + 1.0f)) * 0.5;
        double a5 = pathEntity.points[a2].hash;
        double a6 = (double)pathEntity.points[a2].zCoord + (double)((int)(a.fallDistance + 1.0f)) * 0.5;
        return new Vec3(a4, a5, a6);
    }
}

