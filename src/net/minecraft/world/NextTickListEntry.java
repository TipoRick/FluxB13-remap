/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world;

import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;

public class NextTickListEntry
implements Comparable {
    public final BlockPos position;
    private long nextTickEntryID;
    public long scheduledTime;
    private static long tickEntryID;
    public int priority;
    private final Block block;

    public int hashCode() {
        NextTickListEntry a;
        return a.position.hashCode();
    }

    public boolean equals(Object a) {
        NextTickListEntry a2;
        if (!(a instanceof NextTickListEntry)) {
            return false;
        }
        NextTickListEntry a3 = (NextTickListEntry)a;
        if (a2.position.equals(a3.position) && Block.isEqualTo(a2.block, a3.block)) {
            return true;
        }
        return false;
    }

    public void setPriority(int a) {
        a.priority = a;
    }

    public int compareTo(NextTickListEntry a) {
        NextTickListEntry a2;
        if (a2.scheduledTime < a.scheduledTime) {
            return -1;
        }
        if (a2.scheduledTime > a.scheduledTime) {
            return 1;
        }
        if (a2.priority != a.priority) {
            return a2.priority - a.priority;
        }
        if (a2.nextTickEntryID < a.nextTickEntryID) {
            return -1;
        }
        if (a2.nextTickEntryID > a.nextTickEntryID) {
            return 1;
        }
        return 0;
    }

    public Block getBlock() {
        NextTickListEntry a;
        return a.block;
    }

    public NextTickListEntry setScheduledTime(long a) {
        NextTickListEntry a2;
        a2.scheduledTime = a;
        return a2;
    }

    public static String method1396(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 5 << 1;
        int cfr_ignored_0 = 4 << 3 ^ 1;
        int n5 = 1 << 3 ^ 4;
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

    public String toString() {
        NextTickListEntry a;
        return Block.getIdFromBlock(a.block) + ": " + a.position + ", " + a.scheduledTime + ", " + a.priority + ", " + a.nextTickEntryID;
    }

    /*
     * WARNING - void declaration
     */
    public NextTickListEntry(BlockPos blockPos, Block block) {
        void a;
        NextTickListEntry a2;
        NextTickListEntry nextTickListEntry = a2;
        a2.nextTickEntryID = tickEntryID++;
        nextTickListEntry.position = a;
        nextTickListEntry.block = block;
    }
}

