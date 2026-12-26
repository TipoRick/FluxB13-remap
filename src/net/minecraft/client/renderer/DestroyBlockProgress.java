/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.util.BlockPos;

public class DestroyBlockProgress {
    private int miningPlayerEntId;
    private final int partialBlockProgress;
    private int createdAtCloudUpdateTick;
    private final BlockPos position;

    public int getPartialBlockDamage() {
        DestroyBlockProgress a;
        return a.createdAtCloudUpdateTick;
    }

    public static String method1910(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 3;
        int cfr_ignored_0 = (3 ^ 5) << 3 ^ 4;
        int n4 = n2;
        int n5 = (3 ^ 5) << 4 ^ (3 << 2 ^ 1);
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

    public BlockPos getPosition() {
        DestroyBlockProgress a;
        return a.position;
    }

    public void setPartialBlockDamage(int a) {
        a.miningPlayerEntId = a;
    }

    public int getCreationCloudUpdateTick() {
        DestroyBlockProgress a;
        return a.miningPlayerEntId;
    }

    public void setCloudUpdateTick(int a) {
        if (a > 10) {
            a = 10;
        }
        a.createdAtCloudUpdateTick = a;
    }

    /*
     * WARNING - void declaration
     */
    public DestroyBlockProgress(int n, BlockPos blockPos) {
        void a;
        DestroyBlockProgress a2;
        DestroyBlockProgress destroyBlockProgress = a2;
        destroyBlockProgress.partialBlockProgress = a;
        destroyBlockProgress.position = blockPos;
    }
}

