/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.util.BlockPos;

public final class BlockPos$MutableBlockPos
extends BlockPos {
    private int x;
    private int y;
    private int z;

    public static int access$002(BlockPos$MutableBlockPos a, int a2) {
        a.z = a2;
        return a.z;
    }

    @Override
    public int getX() {
        BlockPos$MutableBlockPos a;
        return a.z;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos$MutableBlockPos set(int n, int n2, int n3) {
        BlockPos$MutableBlockPos a;
        void a2;
        void a3;
        a.x = a3;
        a.z = a2;
        a.y = n3;
        return a;
    }

    public static int access$102(BlockPos$MutableBlockPos a, int a2) {
        a.x = a2;
        return a.x;
    }

    @Override
    public int getY() {
        BlockPos$MutableBlockPos a;
        return a.x;
    }

    public BlockPos$MutableBlockPos() {
        a(0, 0, 0);
        BlockPos$MutableBlockPos a;
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos$MutableBlockPos(int n, int n2, int n3) {
        void a;
        void a2;
        BlockPos$MutableBlockPos a3;
        BlockPos$MutableBlockPos blockPos$MutableBlockPos = a3;
        super(0, 0, 0);
        a3.x = a2;
        blockPos$MutableBlockPos.z = a;
        blockPos$MutableBlockPos.y = n3;
    }

    @Override
    public int getZ() {
        BlockPos$MutableBlockPos a;
        return a.y;
    }

    public static int access$202(BlockPos$MutableBlockPos a, int a2) {
        a.y = a2;
        return a.y;
    }
}

