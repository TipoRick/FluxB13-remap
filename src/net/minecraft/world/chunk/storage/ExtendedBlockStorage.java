/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.chunk.storage;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.world.chunk.NibbleArray;

public class ExtendedBlockStorage {
    private NibbleArray blocklightArray;
    private NibbleArray skylightArray;
    private int yBase;
    private int blockRefCount;
    private char[] data;
    private int tickRefCount;

    public Block getBlockByExtId(int a, int a2, int a3) {
        ExtendedBlockStorage a4;
        return a4.get(a, a2, a3).getBlock();
    }

    public IBlockState get(int a, int a2, int a3) {
        ExtendedBlockStorage a4;
        IBlockState a5 = (IBlockState)Block.BLOCK_STATE_IDS.getByValue(a4.data[a2 << 8 | a3 << 4 | a]);
        if (a5 != null) {
            return a5;
        }
        return Blocks.obsidian.getDefaultState();
    }

    public static String method2440(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 5 << 4 ^ 4 << 1;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 5;
        int n4 = n2;
        int n5 = 1 << 3 ^ 5;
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

    public void set(int a, int a2, int a3, IBlockState a4) {
        ExtendedBlockStorage a5;
        Block a6 = a5.get(a, a2, a3).getBlock();
        Block a7 = a4.getBlock();
        if (a6 != Blocks.obsidian) {
            --a5.blockRefCount;
            if (a6.isBlockNormalCube()) {
                --a5.yBase;
            }
        }
        if (a7 != Blocks.obsidian) {
            ++a5.blockRefCount;
            if (a7.isBlockNormalCube()) {
                ++a5.yBase;
            }
        }
        a5.data[a2 << 8 | a3 << 4 | a] = (char)Block.BLOCK_STATE_IDS.get(a4);
    }

    /*
     * WARNING - void declaration
     */
    public ExtendedBlockStorage(int n, boolean bl) {
        void a;
        ExtendedBlockStorage a2;
        ExtendedBlockStorage extendedBlockStorage = a2;
        extendedBlockStorage.tickRefCount = a;
        extendedBlockStorage.data = new char[4096];
        ExtendedBlockStorage extendedBlockStorage2 = a2;
        extendedBlockStorage.skylightArray = new NibbleArray();
        if (bl) {
            ExtendedBlockStorage extendedBlockStorage3 = a2;
            extendedBlockStorage3.blocklightArray = new NibbleArray();
        }
    }

    public NibbleArray getBlocklightArray() {
        ExtendedBlockStorage a;
        return a.blocklightArray;
    }

    public void removeInvalidBlocks() {
        int a;
        List a2 = Block.BLOCK_STATE_IDS.getObjectList();
        int a3 = a2.size();
        int a4 = 0;
        int a5 = 0;
        int n = a = 0;
        while (true) {
            int a6;
            if (n >= 16) break;
            int a7 = a << 8;
            int n2 = a6 = 0;
            while (true) {
                int a8;
                if (n2 >= 16) break;
                int a9 = a7 | a6 << 4;
                int n3 = a8 = 0;
                while (true) {
                    ExtendedBlockStorage a10;
                    if (n3 >= 16) break;
                    char a11 = a10.data[a9 | a8];
                    if (a11 > '\u0000') {
                        IBlockState a12;
                        ++a4;
                        if (a11 < a3 && (a12 = (IBlockState)a2.get(a11)) != null && a12.getBlock().isBlockNormalCube()) {
                            ++a5;
                        }
                    }
                    n3 = ++a8;
                }
                n2 = ++a6;
            }
            n = ++a;
        }
        a10.blockRefCount = a4;
        a10.yBase = a5;
    }

    public int getExtBlockMetadata(int a, int a2, int a3) {
        ExtendedBlockStorage a4;
        return a4.skylightArray.get(a, a2, a3);
    }

    public void setBlocklightArray(NibbleArray a) {
        a.blocklightArray = a;
    }

    public int getYLocation() {
        ExtendedBlockStorage a;
        return a.tickRefCount;
    }

    public char[] getData() {
        ExtendedBlockStorage a;
        return a.data;
    }

    public void setExtSkylightValue(int a, int a2, int a3, int a4) {
        ExtendedBlockStorage a5;
        a5.skylightArray.set(a, a2, a3, a4);
    }

    public int getExtSkylightValue(int a, int a2, int a3) {
        ExtendedBlockStorage a4;
        return a4.blocklightArray.get(a, a2, a3);
    }

    public boolean isEmpty() {
        ExtendedBlockStorage a;
        if (a.yBase > 0) {
            return true;
        }
        return false;
    }

    public NibbleArray getSkylightArray() {
        ExtendedBlockStorage a;
        return a.skylightArray;
    }

    public void setExtBlocklightValue(int a, int a2, int a3, int a4) {
        ExtendedBlockStorage a5;
        a5.blocklightArray.set(a, a2, a3, a4);
    }

    public boolean getNeedsRandomTick() {
        ExtendedBlockStorage a;
        if (a.blockRefCount == 0) {
            return true;
        }
        return false;
    }

    public void setSkylightArray(NibbleArray a) {
        a.skylightArray = a;
    }

    public void setData(char[] a) {
        a.data = a;
    }

    public int getExtBlocklightValue(int a, int a2, int a3) {
        ExtendedBlockStorage a4;
        IBlockState a5 = a4.get(a, a2, a3);
        return a5.getBlock().getStateId(a5);
    }
}

