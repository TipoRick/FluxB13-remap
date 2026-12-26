/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;

public class ChunkPrimer {
    private final IBlockState defaultState;
    private final short[] data = new short[65536];

    public void setBlockState(int a, int a2, int a3, IBlockState a4) {
        ChunkPrimer a5;
        int a6 = a << 12 | a3 << 8 | a2;
        a5.setBlockState(a6, a4);
    }

    public IBlockState getBlockState(int a, int a2, int a3) {
        ChunkPrimer a4;
        int a5 = a << 12 | a3 << 8 | a2;
        return a4.getBlockState(a5);
    }

    public IBlockState getBlockState(int a) {
        ChunkPrimer a2;
        if (a >= 0 && a < a2.data.length) {
            IBlockState a3 = (IBlockState)Block.BLOCK_STATE_IDS.getByValue(a2.data[a]);
            if (a3 != null) {
                return a3;
            }
            return a2.defaultState;
        }
        throw new IndexOutOfBoundsException("The coordinate is out of range");
    }

    public static String method3029(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 5 << 4 ^ 3;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ (2 << 2 ^ 3);
        int n5 = 4 << 4 ^ 1 << 1;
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

    public void setBlockState(int a, IBlockState a2) {
        ChunkPrimer a3;
        if (a >= 0 && a < a3.data.length) {
            a3.data[a] = (short)Block.BLOCK_STATE_IDS.get(a2);
            return;
        }
        throw new IndexOutOfBoundsException("The coordinate is out of range");
    }

    public ChunkPrimer() {
        ChunkPrimer a;
        a.defaultState = Blocks.obsidian.getDefaultState();
    }
}

