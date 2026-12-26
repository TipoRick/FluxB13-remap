/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.Block$EnumOffsetType;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockModelRenderer$AmbientOcclusionFace;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ReportedException;
import net.minecraft.util.Vec3i;
import net.minecraft.world.IBlockAccess;
import org.yaml.snakeyaml.Yaml$2;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.EventRenderBlock;
import today.flux.misc.Class122;
import today.flux.misc.Class1940;
import today.flux.misc.Class1986;
import today.flux.misc.Class2798;
import today.flux.misc.Class2827;
import today.flux.misc.Class635;
import today.flux.module.implement.Render.XRay;
import today.flux.utility.SystemInfo;

public class BlockModelRenderer {
    private static float floatValue = 0.2f;

    public static float method372(float a) {
        if (a == 0.2f) {
            return floatValue;
        }
        return a;
    }

    public static BlockModelRenderer() {
        floatValue = 1.0f - SystemInfo.method2480() * 0.8f;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void fillQuadBounds(Block a, int[] a2, EnumFacing a3, float[] a4, BitSet a5) {
        float a6;
        int a7;
        float a8 = 32.0f;
        float a9 = 32.0f;
        float a10 = 32.0f;
        float a11 = -32.0f;
        float a12 = -32.0f;
        float a13 = -32.0f;
        int n = a7 = 0;
        while (n < 4) {
            a6 = Float.intBitsToFloat(a2[a7 * 7]);
            float a14 = Float.intBitsToFloat(a2[a7 * 7 + 1]);
            float a15 = Float.intBitsToFloat(a2[a7 * 7 + 2]);
            a8 = Math.min(a8, a6);
            a9 = Math.min(a9, a14);
            a10 = Math.min(a10, a15);
            a11 = Math.max(a11, a6);
            a12 = Math.max(a12, a14);
            a13 = Math.max(a13, a15);
            n = ++a7;
        }
        if (a4 != null) {
            float[] fArray = a4;
            float[] fArray2 = a4;
            fArray[EnumFacing.UP.getFrontOffsetY()] = a8;
            fArray2[EnumFacing.EAST.getFrontOffsetY()] = a11;
            fArray[EnumFacing.SOUTH.getFrontOffsetY()] = a9;
            fArray2[EnumFacing.DOWN.getFrontOffsetY()] = a12;
            fArray[EnumFacing.WEST.getFrontOffsetY()] = a10;
            fArray2[EnumFacing.NORTH.getFrontOffsetY()] = a13;
            fArray[EnumFacing.UP.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a8;
            a4[EnumFacing.EAST.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a11;
            a4[EnumFacing.SOUTH.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a9;
            a4[EnumFacing.DOWN.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a12;
            a4[EnumFacing.WEST.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a10;
            a4[EnumFacing.NORTH.getFrontOffsetY() + EnumFacing.array.length] = 1.0f - a13;
        }
        float a22 = 1.0E-4f;
        a6 = 0.9999f;
        switch (a3) {
            case SOUTH: {
                a5.set(1, a8 >= 1.0E-4f || a10 >= 1.0E-4f || a11 <= 0.9999f || a13 <= 0.9999f);
                a5.set(0, (a9 < 1.0E-4f || a.isOpaqueCube()) && a9 == a12);
                return;
            }
            case DOWN: {
                a5.set(1, a8 >= 1.0E-4f || a10 >= 1.0E-4f || a11 <= 0.9999f || a13 <= 0.9999f);
                a5.set(0, (a12 > 0.9999f || a.isOpaqueCube()) && a9 == a12);
                return;
            }
            case WEST: {
                a5.set(1, a8 >= 1.0E-4f || a9 >= 1.0E-4f || a11 <= 0.9999f || a12 <= 0.9999f);
                a5.set(0, (a10 < 1.0E-4f || a.isOpaqueCube()) && a10 == a13);
                return;
            }
            case NORTH: {
                a5.set(1, a8 >= 1.0E-4f || a9 >= 1.0E-4f || a11 <= 0.9999f || a12 <= 0.9999f);
                a5.set(0, (a13 > 0.9999f || a.isOpaqueCube()) && a10 == a13);
                return;
            }
            case UP: {
                a5.set(1, a9 >= 1.0E-4f || a10 >= 1.0E-4f || a12 <= 0.9999f || a13 <= 0.9999f);
                a5.set(0, (a8 < 1.0E-4f || a.isOpaqueCube()) && a8 == a11);
                return;
            }
            case EAST: {
                a5.set(1, a9 >= 1.0E-4f || a10 >= 1.0E-4f || a12 <= 0.9999f || a13 <= 0.9999f);
                a5.set(0, (a11 > 0.9999f || a.isOpaqueCube()) && a8 == a11);
                return;
            }
        }
    }

    public BlockModelRenderer() {
        BlockModelRenderer a;
    }

    /*
     * WARNING - void declaration
     */
    public boolean renderModel(IBlockAccess a, IBakedModel a2, IBlockState a3, BlockPos a4, WorldRenderer a5, boolean a6) {
        if (!XRay.flag && Class2798.xRay.isEnabled() && !XRay.method1525(a3.getBlock())) {
            return false;
        }
        SafeRepresenter$RepresentEnum.method238(new EventRenderBlock(a3.getBlock(), a4));
        boolean a7 = Minecraft.isSingleplayer() && a3.getBlock().getMobilityFlag() == 0 && a2.isAmbientOcclusion();
        try {
            BlockModelRenderer a8;
            Block a9 = a3.getBlock();
            BlockModelRenderer blockModelRenderer = a8;
            if (a7) {
                return blockModelRenderer.method376(a, a2, a9, a3, a4, a5, a6);
            }
            return blockModelRenderer.method374(a, a2, a9, a3, a4, a5, a6);
        }
        catch (Throwable a10) {
            void a11;
            CrashReport a12 = CrashReport.makeCrashReport(a10, "Tesselating block model");
            CrashReportCategory crashReportCategory = a12.makeCategory("Block model being tesselated");
            void v1 = a11;
            CrashReportCategory.addBlockInfo((CrashReportCategory)v1, a4, a3);
            v1.addCrashSection("Using AO", a7);
            throw new ReportedException(a12);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void renderModelBrightnessColorQuads(float a, float a2, float a3, float a4, List a5) {
        Iterator iterator;
        Tessellator a6 = Tessellator.getInstance();
        WorldRenderer a7 = a6.getWorldRenderer();
        Iterator iterator2 = iterator = a5.iterator();
        while (iterator2.hasNext()) {
            void a8;
            BakedQuad bakedQuad;
            BakedQuad a9;
            BakedQuad bakedQuad2 = a9 = (BakedQuad)iterator.next();
            a7.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
            a7.addVertexData(bakedQuad2.getVertexData());
            if (bakedQuad2.hasTintIndex()) {
                bakedQuad = a9;
                a7.putColorRGB_F4(a2 * a, a3 * a, a4 * a);
            } else {
                float f = a;
                a7.putColorRGB_F4(f, f, f);
                bakedQuad = a9;
            }
            Vec3i vec3i = bakedQuad.getFace().getDirectionVec();
            iterator2 = iterator;
            a7.putNormal(a8.getY(), a8.getX(), a8.getZ());
            a6.<clinit>();
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean renderModel(IBlockAccess iBlockAccess, IBakedModel iBakedModel, IBlockState iBlockState, BlockPos blockPos, WorldRenderer worldRenderer) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void v0 = a5;
        a4.getBlock().setBlockBoundsBasedOnState((IBlockAccess)v0, (BlockPos)a3);
        return this.renderModel((IBlockAccess)v0, (IBakedModel)a2, (IBlockState)a4, (BlockPos)a3, (WorldRenderer)a, true);
    }

    /*
     * WARNING - void declaration
     */
    private void method373(IBlockAccess a, Block a2, BlockPos a3, EnumFacing a4, int a5, boolean a6, WorldRenderer a7, List a8, Yaml$2 a9) {
        Iterator a102;
        Yaml$2 yaml$2 = a9;
        BitSet a11 = yaml$2.getBitSet();
        IBlockState iBlockState = yaml$2.getIBlockState();
        BlockPos blockPos = a3;
        double a12 = blockPos.getY();
        double a13 = blockPos.getX();
        double a14 = blockPos.getZ();
        Block$EnumOffsetType a15 = a2.getOffsetType();
        if (a15 != Block$EnumOffsetType.XZ) {
            BlockPos blockPos2 = a3;
            int a102 = blockPos2.getY();
            int a16 = blockPos2.getZ();
            long a17 = (long)(a102 * 3129871) ^ (long)a16 * 116129781L;
            a17 = a17 * a17 * 42317861L + a17 * 11L;
            a12 += ((double)((float)(a17 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            a14 += ((double)((float)(a17 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (a15 == Block$EnumOffsetType.XYZ) {
                a13 += ((double)((float)(a17 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        Iterator iterator = a102 = a8.iterator();
        while (iterator.hasNext()) {
            WorldRenderer worldRenderer;
            void var19_17;
            Object a18 = var19_17.next();
            BakedQuad a19 = (BakedQuad)a18;
            if (a19.getTextureAtlasSprite() != null) {
                BakedQuad a20 = a19;
                if (SystemInfo.method2573()) {
                    void a21;
                    a19 = Class635.method2225(a, (IBlockState)a21, a3, a19, a9);
                }
                if (a19 == a20 && SystemInfo.method2563()) {
                    a19 = Class2827.method1999(a3, a19);
                }
            }
            if (a6) {
                BlockModelRenderer a22;
                a22.fillQuadBounds(a2, a19.getVertexData(), a19.getFace(), null, a11);
                int n = a5 = a11.get(0) ? a2.colorMultiplier(a, a3.offset(a19.getFace())) : a2.colorMultiplier(a, a3);
            }
            if (a7.method155()) {
                WorldRenderer worldRenderer2 = a7;
                worldRenderer = worldRenderer2;
                worldRenderer2.addVertexData(a19.method144());
                worldRenderer2.method156(a19.getTextureAtlasSprite());
            } else {
                WorldRenderer worldRenderer3 = a7;
                worldRenderer = worldRenderer3;
                worldRenderer3.addVertexData(a19.getVertexData());
            }
            int n = a5;
            worldRenderer.putBrightness4(n, n, n, n);
            BakedQuad bakedQuad = a19;
            int a23 = Class122.method92(bakedQuad, a2, a, a3, a9);
            if (bakedQuad.hasTintIndex() || a23 >= 0) {
                void a24;
                int a25 = a23 >= 0 ? a23 : a2.colorMultiplier(a, a3, a19.getTintIndex());
                if (EntityRenderer.debugView) {
                    a25 = TextureUtil.anaglyphColor(a25);
                }
                float a26 = (float)(a25 >> 16 & 0xFF) / 255.0f;
                float a27 = (float)(a25 >> 8 & 0xFF) / 255.0f;
                float f = (float)(a25 & 0xFF) / 255.0f;
                WorldRenderer worldRenderer4 = a7;
                float f2 = a26;
                a7.putColorRGB_F(a26, a27, (float)a24, 4);
                a7.putColorRGB_F(f2, a27, (float)a24, 3);
                worldRenderer4.putColorRGB_F(f2, a27, (float)a24, 2);
                worldRenderer4.putColorRGB_F(a26, a27, (float)a24, 1);
            }
            a7.setTranslation(a12, a13, a14);
            iterator = var19_17;
        }
    }

    public boolean renderModelAmbientOcclusion(IBlockAccess a, IBakedModel a2, Block a3, BlockPos a4, WorldRenderer a5, boolean a6) {
        BlockModelRenderer a7;
        IBlockAccess iBlockAccess = a;
        return a7.method374(iBlockAccess, a2, a3, iBlockAccess.getBlockState(a4), a4, a5, a6);
    }

    /*
     * WARNING - void declaration
     */
    public boolean method374(IBlockAccess a, IBakedModel a2, Block a3, IBlockState a4, BlockPos a5, WorldRenderer a6, boolean a7) {
        BlockModelRenderer a8;
        int n;
        boolean a9 = false;
        Yaml$2 a10 = null;
        EnumFacing[] enumFacingArray = EnumFacing.array;
        int n2 = EnumFacing.array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a11 = enumFacingArray[n];
            List a12 = a2.getFaceQuads(a11);
            if (!a12.isEmpty()) {
                BlockPos a13 = a5.offset(a11);
                if (!a7 || a3.shouldSideBeRendered(a, a13, a11)) {
                    void a14;
                    if (a10 == null) {
                        a10 = Yaml$2.method1866(a, a4, a5);
                    }
                    if (!a10.method1868(a12) && SystemInfo.method2473()) {
                        a12 = Class1986.method2642(a, a3, a5, a11, a12);
                    }
                    int n4 = a3.colorMultiplier(a, a13);
                    a8.method373(a, a3, a5, a11, (int)a14, false, a6, a12, a10);
                    a9 = true;
                }
            }
            n3 = ++n;
        }
        List a15 = a2.getGeneralQuads();
        if (a15.size() > 0) {
            if (a10 == null) {
                a10 = Yaml$2.method1866(a, a4, a5);
            }
            a8.method373(a, a3, a5, null, -1, true, a6, a15, a10);
            a9 = true;
        }
        if (a10 != null && SystemInfo.method2517() && !a10.method1877() && Class1940.method2623(a, a3, a4, a5) && Class1940.method2623(a, a3, a4, a5)) {
            IBakedModel a16 = Class1940.method2622();
            IBlockState a17 = Class1940.method2621();
            a8.method374(a, a16, a17.getBlock(), a17, a5, a6, true);
        }
        return a9;
    }

    /*
     * WARNING - void declaration
     */
    private void method375(IBlockAccess a, Block a2, BlockPos a3, WorldRenderer a4, List a5, Yaml$2 a6) {
        Iterator a72;
        Yaml$2 yaml$2 = a6;
        float[] a8 = yaml$2.getArray2();
        BitSet a9 = yaml$2.getBitSet();
        BlockModelRenderer$AmbientOcclusionFace a10 = yaml$2.getBlockModelRenderer$AmbientOcclusionFace();
        IBlockState iBlockState = yaml$2.getIBlockState();
        BlockPos blockPos = a3;
        double a11 = blockPos.getY();
        double a12 = blockPos.getX();
        double a13 = blockPos.getZ();
        Block$EnumOffsetType a14 = a2.getOffsetType();
        if (a14 != Block$EnumOffsetType.XZ) {
            long a72 = MathHelper.getPositionRandom(a3);
            a11 += ((double)((float)(a72 >> 16 & 0xFL) / 15.0f) - 0.5) * 0.5;
            a13 += ((double)((float)(a72 >> 24 & 0xFL) / 15.0f) - 0.5) * 0.5;
            if (a14 == Block$EnumOffsetType.XYZ) {
                a12 += ((double)((float)(a72 >> 20 & 0xFL) / 15.0f) - 1.0) * 0.2;
            }
        }
        Iterator iterator = a72 = a5.iterator();
        while (iterator.hasNext()) {
            WorldRenderer worldRenderer;
            WorldRenderer worldRenderer2;
            BlockModelRenderer a15;
            void var18_16;
            BakedQuad a16 = (BakedQuad)var18_16.next();
            if (a16.getTextureAtlasSprite() != null) {
                BakedQuad a17 = a16;
                if (SystemInfo.method2573()) {
                    void a18;
                    a16 = Class635.method2225(a, (IBlockState)a18, a3, a16, a6);
                }
                if (a16 == a17 && SystemInfo.method2563()) {
                    a16 = Class2827.method1999(a3, a16);
                }
            }
            a15.fillQuadBounds(a2, a16.getVertexData(), a16.getFace(), a8, a9);
            a10.updateVertexBrightness(a, a2, a3, a16.getFace(), a8, a9);
            if (a4.method155()) {
                WorldRenderer worldRenderer3 = a4;
                worldRenderer2 = worldRenderer3;
                worldRenderer3.addVertexData(a16.method144());
                worldRenderer3.method156(a16.getTextureAtlasSprite());
            } else {
                WorldRenderer worldRenderer4 = a4;
                worldRenderer2 = worldRenderer4;
                worldRenderer4.addVertexData(a16.getVertexData());
            }
            worldRenderer2.putBrightness4(BlockModelRenderer$AmbientOcclusionFace.access$000(a10)[0], BlockModelRenderer$AmbientOcclusionFace.access$000(a10)[1], BlockModelRenderer$AmbientOcclusionFace.access$000(a10)[2], BlockModelRenderer$AmbientOcclusionFace.access$000(a10)[3]);
            BakedQuad bakedQuad = a16;
            int a19 = Class122.method92(bakedQuad, a2, a, a3, a6);
            if (!bakedQuad.hasTintIndex() && a19 < 0) {
                WorldRenderer worldRenderer5 = a4;
                worldRenderer = worldRenderer5;
                WorldRenderer worldRenderer6 = a4;
                BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a10;
                worldRenderer6.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[0], BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace)[0], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[0], 4);
                BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace2 = a10;
                worldRenderer6.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace)[1], BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace2)[1], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[1], 3);
                worldRenderer5.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace2)[2], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[2], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[2], 2);
                worldRenderer5.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3], BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3], 1);
            } else {
                void a20;
                int a21 = a19 >= 0 ? a19 : a2.colorMultiplier(a, a3, a16.getTintIndex());
                if (EntityRenderer.debugView) {
                    a21 = TextureUtil.anaglyphColor(a21);
                }
                float a22 = (float)(a21 >> 16 & 0xFF) / 255.0f;
                float a23 = (float)(a21 >> 8 & 0xFF) / 255.0f;
                float f = (float)(a21 & 0xFF) / 255.0f;
                WorldRenderer worldRenderer7 = a4;
                worldRenderer = worldRenderer7;
                WorldRenderer worldRenderer8 = a4;
                BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace = a10;
                worldRenderer8.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[0] * a22, BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace)[0] * a23, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[0] * a20, 4);
                BlockModelRenderer$AmbientOcclusionFace blockModelRenderer$AmbientOcclusionFace3 = a10;
                worldRenderer8.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace)[1] * a22, BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace3)[1] * a23, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[1] * a20, 3);
                worldRenderer7.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(blockModelRenderer$AmbientOcclusionFace3)[2] * a22, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[2] * a23, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[2] * a20, 2);
                worldRenderer7.putColorRGB_F(BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3] * a22, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3] * a23, BlockModelRenderer$AmbientOcclusionFace.access$100(a10)[3] * a20, 1);
            }
            worldRenderer.setTranslation(a11, a12, a13);
            iterator = var18_16;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderModelBrightness(IBakedModel a, IBlockState a2, float a3, boolean a4) {
        BlockModelRenderer a5;
        void a6;
        Block block = a2.getBlock();
        void v0 = a6;
        v0.setBlockBoundsForItemRender();
        GlStateManager.clearColor(90.0f, 0.0f, 1.0f, 0.0f);
        int a7 = v0.damageDropped(v0.getStateForEntityRender(a2));
        if (EntityRenderer.debugView) {
            a7 = TextureUtil.anaglyphColor(a7);
        }
        float a8 = (float)(a7 >> 16 & 0xFF) / 255.0f;
        float a9 = (float)(a7 >> 8 & 0xFF) / 255.0f;
        float a10 = (float)(a7 & 0xFF) / 255.0f;
        if (!a4) {
            float f = a3;
            GlStateManager.color(f, f, f, 1.0f);
        }
        a5.renderModelBrightnessColor(a, a3, a8, a9, a10);
    }

    public boolean method376(IBlockAccess a, IBakedModel a2, Block a3, IBlockState a4, BlockPos a5, WorldRenderer a6, boolean a7) {
        BlockModelRenderer a8;
        int n;
        boolean a9 = false;
        Yaml$2 a10 = null;
        EnumFacing[] enumFacingArray = EnumFacing.array;
        int n2 = EnumFacing.array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a11 = enumFacingArray[n];
            List a12 = a2.getFaceQuads(a11);
            if (!a12.isEmpty()) {
                BlockPos a13 = a5.offset(a11);
                if (!a7 || a3.shouldSideBeRendered(a, a13, a11)) {
                    if (a10 == null) {
                        a10 = Yaml$2.method1866(a, a4, a5);
                    }
                    if (!a10.method1868(a12) && SystemInfo.method2473()) {
                        a12 = Class1986.method2642(a, a3, a5, a11, a12);
                    }
                    a8.method375(a, a3, a5, a6, a12, a10);
                    a9 = true;
                }
            }
            n3 = ++n;
        }
        List a14 = a2.getGeneralQuads();
        if (a14.size() > 0) {
            if (a10 == null) {
                a10 = Yaml$2.method1866(a, a4, a5);
            }
            a8.method375(a, a3, a5, a6, a14, a10);
            a9 = true;
        }
        if (a10 != null && SystemInfo.method2517() && !a10.method1877() && Class1940.method2623(a, a3, a4, a5)) {
            IBakedModel a15 = Class1940.method2622();
            IBlockState a16 = Class1940.method2621();
            a8.method376(a, a15, a16.getBlock(), a16, a5, a6, true);
        }
        return a9;
    }

    public boolean renderModelStandard(IBlockAccess a, IBakedModel a2, Block a3, BlockPos a4, WorldRenderer a5, boolean a6) {
        BlockModelRenderer a7;
        IBlockAccess iBlockAccess = a;
        return a7.method376(iBlockAccess, a2, a3, iBlockAccess.getBlockState(a4), a4, a5, a6);
    }

    public void renderModelBrightnessColor(IBakedModel a, float a2, float a3, float a4, float a5) {
        BlockModelRenderer a6;
        int n;
        EnumFacing[] enumFacingArray = EnumFacing.array;
        int n2 = EnumFacing.array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a7 = enumFacingArray[n];
            a6.renderModelBrightnessColorQuads(a2, a3, a4, a5, a.getFaceQuads(a7));
            n3 = ++n;
        }
        a6.renderModelBrightnessColorQuads(a2, a3, a4, a5, a.getGeneralQuads());
    }
}

