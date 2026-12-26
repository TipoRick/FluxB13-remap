/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.block;

import net.minecraft.block.Block;
import net.minecraft.util.BlockPos;

public class BlockEventData {
    private int eventID;
    private BlockPos position;
    private Block blockType;
    private int eventParameter;

    public int getEventID() {
        BlockEventData a;
        return a.eventID;
    }

    /*
     * WARNING - void declaration
     */
    public BlockEventData(BlockPos blockPos, Block block, int n, int n2) {
        void a;
        void a2;
        void a3;
        BlockEventData a4;
        BlockEventData blockEventData = a4;
        BlockEventData blockEventData2 = a4;
        blockEventData2.position = a3;
        blockEventData2.eventID = a2;
        blockEventData.eventParameter = a;
        blockEventData.blockType = block;
    }

    public String toString() {
        BlockEventData a;
        return new StringBuilder().insert(0, "TE(").append(a.position).append("),").append(a.eventID).append(",").append(a.eventParameter).append(",").append(a.blockType).toString();
    }

    public int getEventParameter() {
        BlockEventData a;
        return a.eventParameter;
    }

    public boolean equals(Object a) {
        BlockEventData a2;
        if (!(a instanceof BlockEventData)) {
            return false;
        }
        BlockEventData a3 = (BlockEventData)a;
        if (a2.position.equals(a3.position) && a2.eventID == a3.eventID && a2.eventParameter == a3.eventParameter && a2.blockType == a3.blockType) {
            return true;
        }
        return false;
    }

    public BlockPos getPosition() {
        BlockEventData a;
        return a.position;
    }

    public static String method3172(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ (3 ^ 5);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int n4 = n2;
        int n5 = 3 << 3 ^ 4;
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

    public Block getBlock() {
        BlockEventData a;
        return a.blockType;
    }
}

