/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.BitSet;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.BlockModelRenderer$EnumNeighborInfo;
import net.minecraft.client.renderer.BlockModelRenderer$VertexTranslations;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;

public class BlockModelRenderer$AmbientOcclusionFace {
    private final int[] vertexBrightness;
    private final float[] vertexColorMultiplier;

    public static float[] access$100(BlockModelRenderer$AmbientOcclusionFace a) {
        return a.vertexColorMultiplier;
    }

    public BlockModelRenderer$AmbientOcclusionFace(BlockModelRenderer blockModelRenderer) {
        BlockModelRenderer$AmbientOcclusionFace a;
        BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a;
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier = new float[4];
        blockModelRenderer$AmbientOcclusionFace.vertexBrightness = new int[4];
    }

    public static int[] access$000(BlockModelRenderer$AmbientOcclusionFace a) {
        return a.vertexBrightness;
    }

    private int getVertexBrightness(int a, int a2, int a3, int a4, float a5, float a6, float a7, float a8) {
        int a9 = (int)((float)(a >> 16 & 0xFF) * a5 + (float)(a2 >> 16 & 0xFF) * a6 + (float)(a3 >> 16 & 0xFF) * a7 + (float)(a4 >> 16 & 0xFF) * a8) & 0xFF;
        int a10 = (int)((float)(a & 0xFF) * a5 + (float)(a2 & 0xFF) * a6 + (float)(a3 & 0xFF) * a7 + (float)(a4 & 0xFF) * a8) & 0xFF;
        return a9 << 16 | a10;
    }

    /*
     * WARNING - void declaration
     */
    public void updateVertexBrightness(IBlockAccess a, Block a2, BlockPos a3, EnumFacing a4, float[] a5, BitSet a6) {
        void a7;
        BlockModelRenderer$AmbientOcclusionFace a8;
        int a9;
        Block block;
        float a10;
        int a11;
        boolean bl;
        float a12;
        int a13;
        boolean bl2;
        float a14;
        int a15;
        boolean bl3;
        float a16;
        BlockPos a17 = a6.get(0) ? a3.offset(a4) : a3;
        BlockModelRenderer$EnumNeighborInfo a18 = BlockModelRenderer$EnumNeighborInfo.getNeighbourInfo(a4);
        BlockPos blockPos = a17;
        BlockPos a19 = blockPos.offset(a18.field_178276_g[0]);
        BlockPos a20 = blockPos.offset(a18.field_178276_g[1]);
        BlockPos a21 = blockPos.offset(a18.field_178276_g[2]);
        BlockPos a22 = blockPos.offset(a18.field_178276_g[3]);
        Block block2 = a2;
        IBlockAccess iBlockAccess = a;
        Block block3 = a2;
        int a23 = block3.colorMultiplier(a, a19);
        int a24 = block3.colorMultiplier(a, a20);
        int a25 = block2.colorMultiplier(iBlockAccess, a21);
        int n = block2.colorMultiplier(iBlockAccess, a22);
        IBlockAccess iBlockAccess2 = a;
        IBlockAccess iBlockAccess3 = a;
        IBlockAccess iBlockAccess4 = a;
        IBlockAccess iBlockAccess5 = a;
        float a26 = BlockModelRenderer.method372(iBlockAccess5.getBlockState(a19).getBlock().getAmbientOcclusionLightValue());
        float a27 = BlockModelRenderer.method372(iBlockAccess5.getBlockState(a20).getBlock().getAmbientOcclusionLightValue());
        float a28 = BlockModelRenderer.method372(iBlockAccess4.getBlockState(a21).getBlock().getAmbientOcclusionLightValue());
        float a29 = BlockModelRenderer.method372(iBlockAccess4.getBlockState(a22).getBlock().getAmbientOcclusionLightValue());
        boolean a30 = iBlockAccess3.getBlockState(a19.offset(a4)).getBlock().getTickRandomly();
        boolean a31 = iBlockAccess3.getBlockState(a20.offset(a4)).getBlock().getTickRandomly();
        boolean a32 = iBlockAccess2.getBlockState(a21.offset(a4)).getBlock().getTickRandomly();
        boolean a33 = iBlockAccess2.getBlockState(a22.offset(a4)).getBlock().getTickRandomly();
        if (!a32 && !a30) {
            a16 = a26;
            int n2 = a23;
            bl3 = a33;
        } else {
            void a34;
            BlockPos blockPos2 = a19.offset(a18.field_178276_g[2]);
            a16 = BlockModelRenderer.method372(a.getBlockState((BlockPos)a34).getBlock().getAmbientOcclusionLightValue());
            a15 = a2.colorMultiplier(a, (BlockPos)a34);
            bl3 = a33;
        }
        if (!bl3 && !a30) {
            a14 = a26;
            int n3 = a23;
            bl2 = a32;
        } else {
            void a35;
            BlockPos blockPos3 = a19.offset(a18.field_178276_g[3]);
            a14 = BlockModelRenderer.method372(a.getBlockState((BlockPos)a35).getBlock().getAmbientOcclusionLightValue());
            a13 = a2.colorMultiplier(a, (BlockPos)a35);
            bl2 = a32;
        }
        if (!bl2 && !a31) {
            a12 = a27;
            int n4 = a24;
            bl = a33;
        } else {
            void a36;
            BlockPos blockPos4 = a20.offset(a18.field_178276_g[2]);
            a12 = BlockModelRenderer.method372(a.getBlockState((BlockPos)a36).getBlock().getAmbientOcclusionLightValue());
            a11 = a2.colorMultiplier(a, (BlockPos)a36);
            bl = a33;
        }
        if (!bl && !a31) {
            a10 = a27;
            int n5 = a24;
            block = a2;
        } else {
            void a37;
            BlockPos blockPos5 = a20.offset(a18.field_178276_g[3]);
            block = a2;
            a10 = BlockModelRenderer.method372(a.getBlockState((BlockPos)a37).getBlock().getAmbientOcclusionLightValue());
            a9 = a2.colorMultiplier(a, (BlockPos)a37);
        }
        int a38 = block.colorMultiplier(a, a3);
        if (a6.get(0) || !a.getBlockState(a3.offset(a4)).getBlock().requiresUpdates()) {
            a38 = a2.colorMultiplier(a, a3.offset(a4));
        }
        IBlockAccess iBlockAccess6 = a;
        float a39 = a6.get(0) ? iBlockAccess6.getBlockState(a17).getBlock().getAmbientOcclusionLightValue() : iBlockAccess6.getBlockState(a3).getBlock().getAmbientOcclusionLightValue();
        a39 = BlockModelRenderer.method372(a39);
        BlockModelRenderer$VertexTranslations a40 = BlockModelRenderer$VertexTranslations.getVertexTranslations(a4);
        if (a6.get(1) && a18.field_178289_i) {
            float a41 = (a29 + a26 + a14 + a39) * 0.25f;
            float a42 = (a28 + a26 + a16 + a39) * 0.25f;
            float a43 = (a28 + a27 + a12 + a39) * 0.25f;
            float a44 = (a29 + a27 + a10 + a39) * 0.25f;
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo = a18;
            float a45 = a5[a18.field_178287_k[0].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo.field_178287_k[1].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo2 = a18;
            float a46 = a5[blockModelRenderer$EnumNeighborInfo.field_178287_k[2].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo2.field_178287_k[3].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo3 = a18;
            float a47 = a5[blockModelRenderer$EnumNeighborInfo2.field_178287_k[4].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo3.field_178287_k[5].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo4 = a18;
            float a48 = a5[blockModelRenderer$EnumNeighborInfo3.field_178287_k[6].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo4.field_178287_k[7].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo5 = a18;
            float a49 = a5[blockModelRenderer$EnumNeighborInfo4.field_178285_m[0].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo5.field_178285_m[1].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo6 = a18;
            float a50 = a5[blockModelRenderer$EnumNeighborInfo5.field_178285_m[2].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo6.field_178285_m[3].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo7 = a18;
            float a51 = a5[blockModelRenderer$EnumNeighborInfo6.field_178285_m[4].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo7.field_178285_m[5].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo8 = a18;
            float a52 = a5[blockModelRenderer$EnumNeighborInfo7.field_178285_m[6].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo8.field_178285_m[7].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo9 = a18;
            float a53 = a5[blockModelRenderer$EnumNeighborInfo8.field_178286_j[0].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo9.field_178286_j[1].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo10 = a18;
            float a54 = a5[blockModelRenderer$EnumNeighborInfo9.field_178286_j[2].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo10.field_178286_j[3].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo11 = a18;
            float a55 = a5[blockModelRenderer$EnumNeighborInfo10.field_178286_j[4].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo11.field_178286_j[5].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo12 = a18;
            float a56 = a5[blockModelRenderer$EnumNeighborInfo11.field_178286_j[6].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo12.field_178286_j[7].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo13 = a18;
            float a57 = a5[blockModelRenderer$EnumNeighborInfo12.field_178284_l[0].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo13.field_178284_l[1].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo14 = a18;
            float a58 = a5[blockModelRenderer$EnumNeighborInfo13.field_178284_l[2].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo14.field_178284_l[3].field_178229_m];
            BlockModelRenderer$EnumNeighborInfo blockModelRenderer$EnumNeighborInfo15 = a18;
            float a59 = a5[blockModelRenderer$EnumNeighborInfo14.field_178284_l[4].field_178229_m] * a5[blockModelRenderer$EnumNeighborInfo15.field_178284_l[5].field_178229_m];
            float a60 = a5[blockModelRenderer$EnumNeighborInfo15.field_178284_l[6].field_178229_m] * a5[a18.field_178284_l[7].field_178229_m];
            BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a8;
            BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace2 = a8;
            BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace3 = a8;
            BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace4 = a8;
            blockModelRenderer$AmbientOcclusionFace4.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$300((BlockModelRenderer$VertexTranslations)a40)] = a41 * a45 + a42 * a46 + a43 * a47 + a44 * a48;
            blockModelRenderer$AmbientOcclusionFace4.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$200((BlockModelRenderer$VertexTranslations)a40)] = a41 * a49 + a42 * a50 + a43 * a51 + a44 * a52;
            blockModelRenderer$AmbientOcclusionFace4.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$500((BlockModelRenderer$VertexTranslations)a40)] = a41 * a53 + a42 * a54 + a43 * a55 + a44 * a56;
            blockModelRenderer$AmbientOcclusionFace3.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$400((BlockModelRenderer$VertexTranslations)a40)] = a41 * a57 + a42 * a58 + a43 * a59 + a44 * a60;
            int a61 = blockModelRenderer$AmbientOcclusionFace2.getAoBrightness((int)a7, a23, a13, a38);
            int a62 = blockModelRenderer$AmbientOcclusionFace3.getAoBrightness(a25, a23, a15, a38);
            int a63 = blockModelRenderer$AmbientOcclusionFace2.getAoBrightness(a25, a24, a11, a38);
            int a64 = blockModelRenderer$AmbientOcclusionFace2.getAoBrightness((int)a7, a24, a9, a38);
            blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$300((BlockModelRenderer$VertexTranslations)a40)] = a8.getVertexBrightness(a61, a62, a63, a64, a45, a46, a47, a48);
            blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$200((BlockModelRenderer$VertexTranslations)a40)] = a8.getVertexBrightness(a61, a62, a63, a64, a49, a50, a51, a52);
            blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$500((BlockModelRenderer$VertexTranslations)a40)] = a8.getVertexBrightness(a61, a62, a63, a64, a53, a54, a55, a56);
            blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$400((BlockModelRenderer$VertexTranslations)a40)] = a8.getVertexBrightness(a61, a62, a63, a64, a57, a58, a59, a60);
            return;
        }
        float a65 = (a29 + a26 + a14 + a39) * 0.25f;
        float a66 = (a28 + a26 + a16 + a39) * 0.25f;
        float a67 = (a28 + a27 + a12 + a39) * 0.25f;
        float a68 = (a29 + a27 + a10 + a39) * 0.25f;
        BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a8;
        blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$300((BlockModelRenderer$VertexTranslations)a40)] = a8.getAoBrightness((int)a7, a23, a13, a38);
        BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace5 = a8;
        blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$200((BlockModelRenderer$VertexTranslations)a40)] = blockModelRenderer$AmbientOcclusionFace5.getAoBrightness(a25, a23, a15, a38);
        blockModelRenderer$AmbientOcclusionFace5.vertexBrightness[BlockModelRenderer$VertexTranslations.access$500((BlockModelRenderer$VertexTranslations)a40)] = a8.getAoBrightness(a25, a24, a11, a38);
        blockModelRenderer$AmbientOcclusionFace.vertexBrightness[BlockModelRenderer$VertexTranslations.access$400((BlockModelRenderer$VertexTranslations)a40)] = a8.getAoBrightness((int)a7, a24, a9, a38);
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$300((BlockModelRenderer$VertexTranslations)a40)] = a65;
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$200((BlockModelRenderer$VertexTranslations)a40)] = a66;
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$500((BlockModelRenderer$VertexTranslations)a40)] = a67;
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier[BlockModelRenderer$VertexTranslations.access$400((BlockModelRenderer$VertexTranslations)a40)] = a68;
    }

    private int getAoBrightness(int a, int a2, int a3, int a4) {
        if (a == 0) {
            a = a4;
        }
        if (a2 == 0) {
            a2 = a4;
        }
        if (a3 == 0) {
            a3 = a4;
        }
        return a + a2 + a3 + a4 >> 2 & 0xFF00FF;
    }

    public BlockModelRenderer$AmbientOcclusionFace() {
        BlockModelRenderer$AmbientOcclusionFace a;
        BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a;
        blockModelRenderer$AmbientOcclusionFace.vertexColorMultiplier = new float[4];
        blockModelRenderer$AmbientOcclusionFace.vertexBrightness = new int[4];
    }
}

