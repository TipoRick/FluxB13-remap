/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.pathfinding;

import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.Path;
import net.minecraft.pathfinding.PathEntity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.pathfinder.NodeProcessor;

public class PathFinder {
    private NodeProcessor nodeProcessor;
    private PathPoint[] pathOptions;
    private Path path;

    public PathEntity createEntityPathTo(IBlockAccess a, Entity a2, BlockPos a3, float a4) {
        PathFinder a5;
        return a5.createEntityPathTo(a, a2, (float)a3.getY() + 0.5f, (float)a3.getX() + 0.5f, (float)a3.getZ() + 0.5f, a4);
    }

    /*
     * WARNING - void declaration
     */
    private PathEntity addToPath(Entity entity, PathPoint pathPoint, PathPoint pathPoint2, float f) {
        PathPoint a;
        PathFinder a2;
        void a3;
        void a4;
        PathFinder pathFinder = this;
        void v1 = a4;
        void v2 = a4;
        v2.totalPathDistance = 0.0f;
        v2.distanceToNext = v1.distanceTo((PathPoint)a3);
        v1.distanceToTarget = v1.distanceToNext;
        pathFinder.path();
        pathFinder.path.addPoint((PathPoint)a4);
        void var5_5 = a4;
        while (!a2.path.isPathEmpty()) {
            int a5;
            void a6;
            void a7;
            PathPoint a8 = a2.path.dequeue();
            if (a8.equals(a3)) {
                return a2.createEntityPath((PathPoint)a4, (PathPoint)a3);
            }
            if (a8.distanceTo((PathPoint)a3) < a.distanceTo((PathPoint)a3)) {
                a = a8;
            }
            a8.visited = true;
            PathFinder pathFinder2 = a2;
            int a9 = pathFinder2.nodeProcessor.findPathOptions(pathFinder2.pathOptions, (Entity)a7, a8, (PathPoint)a3, (float)a6);
            int n = a5 = 0;
            while (n < a9) {
                float f2;
                PathPoint a10 = a2.pathOptions[a5];
                float a11 = a8.totalPathDistance + a8.distanceTo(a10);
                if (f2 < a6 * 2.0f && (!a10.isAssigned() || a11 < a10.totalPathDistance)) {
                    PathPoint pathPoint3 = a10;
                    PathPoint pathPoint4 = a10;
                    a10.previous = a8;
                    pathPoint4.totalPathDistance = a11;
                    pathPoint4.distanceToNext = pathPoint3.distanceTo((PathPoint)a3);
                    if (pathPoint3.isAssigned()) {
                        PathPoint pathPoint5 = a10;
                        a2.path.changeDistance(pathPoint5, a10.totalPathDistance + pathPoint5.distanceToNext);
                    } else {
                        PathPoint pathPoint6 = a10;
                        pathPoint6.distanceToTarget = pathPoint6.totalPathDistance + pathPoint6.distanceToNext;
                        a2.path.addPoint(a10);
                    }
                }
                n = ++a5;
            }
        }
        if (a == a4) {
            return null;
        }
        return a2.createEntityPath((PathPoint)a4, a);
    }

    private PathEntity createEntityPath(PathPoint a, PathPoint a2) {
        Object a3;
        PathPoint[] a4;
        int a5 = 1;
        PathPoint[] pathPointArray = a4 = a2;
        while (pathPointArray.previous != null) {
            pathPointArray = a4.previous;
            ++a5;
        }
        PathPoint[] pathPointArray2 = new PathPoint[a5];
        a4 = pathPointArray2;
        PathPoint[] pathPointArray3 = a3 = a2;
        a4[--a5] = a2;
        while (pathPointArray3.previous != null) {
            pathPointArray3 = a4[--a5] = (a3 = a3.previous);
        }
        return new PathEntity(a4);
    }

    /*
     * WARNING - void declaration
     */
    public PathFinder(NodeProcessor nodeProcessor) {
        void a;
        Path path;
        PathFinder a2;
        PathFinder pathFinder = a2;
        path.clearPath();
        a2.path = path;
        a2.pathOptions = new PathPoint[32];
        a2.nodeProcessor = a;
    }

    private PathEntity createEntityPathTo(IBlockAccess a, Entity a2, double a3, double a4, double a5, float a6) {
        PathFinder a7;
        PathFinder pathFinder = a7;
        pathFinder.path();
        pathFinder.nodeProcessor.initProcessor(a, a2);
        PathPoint a8 = pathFinder.nodeProcessor.getPathPointTo(a2);
        PathPoint a9 = pathFinder.nodeProcessor.getPathPointToCoords(a2, a3, a4, a5);
        PathEntity a10 = pathFinder.addToPath(a2, a8, a9, a6);
        pathFinder.nodeProcessor.postProcess();
        return a10;
    }

    public PathEntity createEntityPathTo(IBlockAccess a, Entity a2, Entity a3, float a4) {
        PathFinder a5;
        return a5.createEntityPathTo(a, a2, a3.lastTickPosX, a3.getEntityBoundingBox().minZ, a3.posZ, a4);
    }

    public static String method2177(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ (3 << 2 ^ 3);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = 4 << 4 ^ 3;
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

