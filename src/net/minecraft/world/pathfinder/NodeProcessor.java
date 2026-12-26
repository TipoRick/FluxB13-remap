/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.pathfinder;

import net.minecraft.entity.Entity;
import net.minecraft.pathfinding.PathPoint;
import net.minecraft.util.IntHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;

public abstract class NodeProcessor {
    public IntHashMap pointMap;
    public IBlockAccess blockaccess;
    public int entitySizeX;
    public int entitySizeY;
    public int entitySizeZ;

    public NodeProcessor() {
        NodeProcessor a;
        NodeProcessor nodeProcessor = a;
        nodeProcessor.pointMap = new IntHashMap();
    }

    public abstract PathPoint getPathPointToCoords(Entity var1, double var2, double var4, double var6);

    public abstract PathPoint getPathPointTo(Entity var1);

    public void postProcess() {
    }

    public PathPoint openPoint(int a, int a2, int a3) {
        NodeProcessor a4;
        int a5 = PathPoint.makeHash(a, a2, a3);
        PathPoint a6 = (PathPoint)a4.pointMap.lookup(a5);
        if (a6 == null) {
            a6 = new PathPoint(a, a2, a3);
            a4.pointMap.addKey(a5, a6);
        }
        return a6;
    }

    public abstract int findPathOptions(PathPoint[] var1, Entity var2, PathPoint var3, PathPoint var4, float var5);

    public static String method2900(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 1 << 1;
        int cfr_ignored_0 = 4 << 4 ^ (3 ^ 5) << 1;
        int n5 = 1 << 3 ^ 1;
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

    /*
     * WARNING - void declaration
     */
    public void initProcessor(IBlockAccess iBlockAccess, Entity entity) {
        void a;
        void a2;
        NodeProcessor a3;
        NodeProcessor nodeProcessor = a3;
        void v1 = a2;
        a3.blockaccess = a;
        a3.pointMap.clearMap();
        a3.entitySizeY = MathHelper.floor_float(v1.fallDistance + 1.0f);
        nodeProcessor.entitySizeZ = MathHelper.floor_float(v1.width + 1.0f);
        nodeProcessor.entitySizeX = MathHelper.floor_float(entity.fallDistance + 1.0f);
    }
}

