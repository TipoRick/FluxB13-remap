/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.block.model;

import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.util.EnumFacing;

public class BlockPartFace {
    public final String texture;
    public static final EnumFacing FACING_DEFAULT = null;
    public final EnumFacing cullFace;
    public final int tintIndex;
    public final BlockFaceUV blockFaceUV;

    /*
     * WARNING - void declaration
     */
    public BlockPartFace(EnumFacing enumFacing, int n, String string, BlockFaceUV blockFaceUV) {
        void a;
        void a2;
        void a3;
        BlockPartFace a4;
        BlockPartFace blockPartFace = a4;
        BlockPartFace blockPartFace2 = a4;
        blockPartFace2.cullFace = a3;
        blockPartFace2.tintIndex = a2;
        blockPartFace.texture = a;
        blockPartFace.blockFaceUV = blockFaceUV;
    }
}

