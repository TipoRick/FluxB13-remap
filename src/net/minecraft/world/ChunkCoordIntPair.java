/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.util.BlockPos;

public class ChunkCoordIntPair {
    public final int chunkXPos;
    public final int chunkZPos;
    private int intValue;

    public boolean equals(Object a) {
        ChunkCoordIntPair a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChunkCoordIntPair)) {
            return false;
        }
        ChunkCoordIntPair a3 = (ChunkCoordIntPair)a;
        if (a2.chunkXPos == a3.chunkXPos && a2.chunkZPos == a3.chunkZPos) {
            return true;
        }
        return false;
    }

    public static String method2685(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3;
        int cfr_ignored_0 = 4 << 4 ^ 1 << 1;
        int n5 = 4 << 4 ^ 5 << 1;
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

    public int getCenterXPos() {
        ChunkCoordIntPair a;
        return a.chunkXPos << 4;
    }

    public int getCenterZPosition() {
        ChunkCoordIntPair a;
        return (a.chunkZPos << 4) + 15;
    }

    public int getXStart() {
        ChunkCoordIntPair a;
        return (a.chunkXPos << 4) + 15;
    }

    public int getZStart() {
        ChunkCoordIntPair a;
        return (a.chunkXPos << 4) + 8;
    }

    public static long chunkXZ2Int(int a, int a2) {
        return (long)a & 0xFFFFFFFFL | ((long)a2 & 0xFFFFFFFFL) << 32;
    }

    public BlockPos getCenterBlock(int a) {
        ChunkCoordIntPair a2;
        return new BlockPos(a2.getZStart(), a, a2.getZEnd());
    }

    public int getXEnd() {
        ChunkCoordIntPair a;
        return a.chunkZPos << 4;
    }

    public int getZEnd() {
        ChunkCoordIntPair a;
        return (a.chunkZPos << 4) + 8;
    }

    /*
     * WARNING - void declaration
     */
    public ChunkCoordIntPair(int n, int n2) {
        void a;
        ChunkCoordIntPair a2;
        ChunkCoordIntPair chunkCoordIntPair = a2;
        a2.intValue = 0;
        chunkCoordIntPair.chunkXPos = a;
        chunkCoordIntPair.chunkZPos = n2;
    }

    public String toString() {
        ChunkCoordIntPair a;
        return new StringBuilder().insert(0, "[").append(a.chunkXPos).append(", ").append(a.chunkZPos).append("]").toString();
    }

    public BlockPos getBlock(int a, int a2, int a3) {
        ChunkCoordIntPair a4;
        return new BlockPos((a4.chunkXPos << 4) + a, a2, (a4.chunkZPos << 4) + a3);
    }

    public int hashCode() {
        ChunkCoordIntPair a;
        if (a.intValue == 0) {
            int a2 = 1664525 * a.chunkXPos + 1013904223;
            int a3 = 1664525 * (a.chunkZPos ^ 0xDEADBEEF) + 1013904223;
            a.intValue = a2 ^ a3;
        }
        return a.intValue;
    }
}

