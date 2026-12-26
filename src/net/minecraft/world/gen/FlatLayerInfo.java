/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.ResourceLocation;

public class FlatLayerInfo {
    private int field_175902_a;
    private IBlockState field_175901_b;
    private final int layerCount;
    private int layerMinimumY;

    private int getLayerCount() {
        FlatLayerInfo a;
        return a.field_175901_b.getBlock().getStateId(a.field_175901_b);
    }

    public void setMinY(int a) {
        a.layerMinimumY = a;
    }

    /*
     * WARNING - void declaration
     */
    public FlatLayerInfo(int n, int n2, Block block) {
        void a;
        void a2;
        FlatLayerInfo a3;
        FlatLayerInfo flatLayerInfo = a3;
        FlatLayerInfo flatLayerInfo2 = a3;
        flatLayerInfo2.field_175902_a = 1;
        flatLayerInfo2.layerCount = a2;
        flatLayerInfo.field_175902_a = a;
        flatLayerInfo.field_175901_b = block.getDefaultState();
    }

    /*
     * WARNING - void declaration
     */
    public FlatLayerInfo(int n, int n2, Block block, int n3) {
        a5((int)a4, (int)a3, (Block)a2);
        void a;
        void a2;
        void a3;
        void a4;
        FlatLayerInfo a5;
        a5.field_175901_b = block.getStateById((int)a);
    }

    public String toString() {
        int a;
        String a2;
        FlatLayerInfo a3;
        if (a3.layerCount >= 3) {
            ResourceLocation a4 = (ResourceLocation)Block.blockRegistry.getNameForObject(a3.func_151536_b());
            a2 = a4 == null ? "null" : a4.getResourcePath();
            if (a3.field_175902_a > 1) {
                a2 = a3.field_175902_a + "*" + a2;
            }
        } else {
            FlatLayerInfo flatLayerInfo = a3;
            a2 = Integer.toString(Block.getIdFromBlock(flatLayerInfo.func_151536_b()));
            if (flatLayerInfo.field_175902_a > 1) {
                a2 = a3.field_175902_a + "x" + a2;
            }
        }
        if ((a = a3.getLayerCount()) > 0) {
            a2 = new StringBuilder().insert(0, a2).append(":").append(a).toString();
        }
        return a2;
    }

    private Block func_151536_b() {
        FlatLayerInfo a;
        return a.field_175901_b.getBlock();
    }

    public int getFillBlockMeta() {
        FlatLayerInfo a;
        return a.layerMinimumY;
    }

    public int getMinY() {
        FlatLayerInfo a;
        return a.field_175902_a;
    }

    public IBlockState func_175900_c() {
        FlatLayerInfo a;
        return a.field_175901_b;
    }

    public static String method2243(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 4 << 3 ^ 1;
        int cfr_ignored_0 = 5 << 3 ^ 5;
        int n4 = n2;
        int n5 = 1 << 3 ^ 3;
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

    public FlatLayerInfo(int a, Block a2) {
        a3(3, a, a2);
        FlatLayerInfo a3;
    }
}

