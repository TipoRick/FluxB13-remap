/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.BlockFluidRenderer;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.ChestRenderer;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel$Builder;
import net.minecraft.client.resources.model.WeightedBakedModel;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.WorldType;

public class BlockRendererDispatcher
implements IResourceManagerReloadListener {
    private final BlockFluidRenderer fluidRenderer;
    private BlockModelShapes blockModelShapes;
    private final GameSettings gameSettings;
    private final BlockModelRenderer blockModelRenderer;
    private final ChestRenderer chestRenderer;

    private IBakedModel getBakedModel(IBlockState a, BlockPos a2) {
        BlockRendererDispatcher a3;
        IBakedModel a4 = a3.blockModelShapes.getModelForState(a);
        if (a2 != null && a3.gameSettings.showDebugInfo && a4 instanceof WeightedBakedModel) {
            a4 = ((WeightedBakedModel)a4).getAlternativeModel(MathHelper.getPositionRandom(a2));
        }
        return a4;
    }

    public BlockModelShapes getBlockModelShapes() {
        BlockRendererDispatcher a;
        return a.blockModelShapes;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void renderBlockBrightness(IBlockState a, float a2) {
        int a3 = a.getBlock().getLightValue();
        if (a3 != -1) {
            BlockRendererDispatcher a4;
            switch (a3) {
                default: {
                    return;
                }
                case 2: {
                    a4.chestRenderer.renderChestBrightness(a.getBlock(), a2);
                    return;
                }
                case 3: 
            }
            IBakedModel a5 = a4.getBakedModel(a, null);
            a4.blockModelRenderer.renderModelBrightness(a5, a, a2, true);
        }
    }

    /*
     * WARNING - void declaration
     */
    public BlockRendererDispatcher(BlockModelShapes blockModelShapes, GameSettings gameSettings) {
        void a;
        BlockRendererDispatcher a2;
        BlockRendererDispatcher blockRendererDispatcher = a2;
        BlockRendererDispatcher blockRendererDispatcher2 = a2;
        a2.blockModelRenderer = new BlockModelRenderer();
        BlockRendererDispatcher blockRendererDispatcher3 = a2;
        blockRendererDispatcher2.chestRenderer = new ChestRenderer();
        BlockRendererDispatcher blockRendererDispatcher4 = a2;
        a2.fluidRenderer = new BlockFluidRenderer();
        blockRendererDispatcher.blockModelShapes = a;
        blockRendererDispatcher.gameSettings = gameSettings;
    }

    public BlockModelRenderer getBlockModelRenderer() {
        BlockRendererDispatcher a;
        return a.blockModelRenderer;
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        BlockRendererDispatcher a2;
        a2.fluidRenderer.initAtlasSprites();
    }

    public IBakedModel getModelFromBlockState(IBlockState a, IBlockAccess a2, BlockPos a3) {
        BlockRendererDispatcher blockRendererDispatcher;
        BlockRendererDispatcher a4;
        block4: {
            Block a5 = a.getBlock();
            if (a2.getWorldType() != WorldType.LARGE_BIOMES) {
                try {
                    a = a5.getActualState(a, a2, a3);
                    blockRendererDispatcher = a4;
                    break block4;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            blockRendererDispatcher = a4;
        }
        IBakedModel a6 = blockRendererDispatcher.blockModelShapes.getModelForState(a);
        if (a3 != null && a4.gameSettings.showDebugInfo && a6 instanceof WeightedBakedModel) {
            a6 = ((WeightedBakedModel)a6).getAlternativeModel(MathHelper.getPositionRandom(a3));
        }
        return a6;
    }

    public boolean isRenderTypeChest(Block a, int a2) {
        if (a == null) {
            return false;
        }
        int a3 = a.getLightValue();
        if (a3 == 3) {
            return false;
        }
        if (a3 == 2) {
            return true;
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    public boolean renderBlock(IBlockState a, BlockPos a, IBlockAccess a, WorldRenderer a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public void renderBlockDamage(IBlockState a, BlockPos a2, TextureAtlasSprite a3, IBlockAccess a4) {
        Block a5 = a.getBlock();
        if (a5.getLightValue() == 3) {
            SimpleBakedModel$Builder simpleBakedModel$Builder;
            BlockRendererDispatcher a6;
            a = a5.getActualState(a, a4, a2);
            BlockRendererDispatcher blockRendererDispatcher = a6;
            IBakedModel a7 = blockRendererDispatcher.blockModelShapes.getModelForState(a);
            simpleBakedModel$Builder.addGeneralBreakingFours(a7, a3);
            IBakedModel a8 = simpleBakedModel$Builder.makeBakedModel();
            blockRendererDispatcher.blockModelRenderer.renderModel(a4, a8, a, a2, Tessellator.getInstance().getWorldRenderer());
        }
    }
}

