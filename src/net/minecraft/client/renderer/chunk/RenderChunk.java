/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.client.renderer.chunk;

import com.google.common.collect.Sets;
import java.nio.FloatBuffer;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockCactus;
import net.minecraft.block.BlockRedstoneWire;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockRendererDispatcher;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RegionRenderCache;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Status;
import net.minecraft.client.renderer.chunk.ChunkCompileTaskGenerator$Type;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.Vec3i;
import net.minecraft.world.World;
import today.flux.misc.Class2573;
import today.flux.utility.ReflectionUtil;

public class RenderChunk {
    public static int renderChunksUpdated;
    private final int index;
    private EnumMap mapEnumFacing;
    private static EnumWorldBlockLayer[] array;
    private BlockPos position;
    private int frameIndex;
    private final FloatBuffer modelviewMatrix;
    private World world;
    private final ReentrantLock lockCompileTask;
    private BlockPos[] array2;
    private boolean needsUpdate;
    private final ReentrantLock lockCompiledChunk;
    private final Set setTileEntities;
    public CompiledChunk compiledChunk;
    public AxisAlignedBB boundingBox;
    private final RenderGlobal renderGlobal;
    private EnumWorldBlockLayer[] array3;
    private final VertexBuffer[] vertexBuffers;
    private ChunkCompileTaskGenerator compileTask;

    public void finishCompileTask() {
        RenderChunk a;
        a.lockCompileTask.lock();
        try {
            if (a.compileTask != null && a.compileTask.getStatus() != ChunkCompileTaskGenerator$Status.PENDING) {
                a.compileTask.finish();
                a.compileTask = null;
            }
            return;
        }
        finally {
            a.lockCompileTask.unlock();
        }
    }

    public void setNeedsUpdate(boolean a) {
        a.needsUpdate = a;
    }

    public BlockPos getBlockPosOffset16(EnumFacing a) {
        RenderChunk a2;
        return a2.method907(a);
    }

    private void initModelviewMatrix() {
        RenderChunk a;
        GlStateManager.disableRescaleNormal();
        GlStateManager.enablePolygonOffset();
        float a2 = 1.000001f;
        GlStateManager.translate(-8.0f, -8.0f, -8.0f);
        float f = a2;
        GlStateManager.scale(f, f, f);
        GlStateManager.translate(8.0f, 8.0f, 8.0f);
        GlStateManager.getFloat(2982, a.modelviewMatrix);
        GlStateManager.pushMatrix();
    }

    /*
     * WARNING - void declaration
     */
    public RenderChunk(World world, RenderGlobal renderGlobal, BlockPos blockPos, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        RenderChunk a5;
        RenderChunk renderChunk = a5;
        RenderChunk renderChunk2 = a5;
        a5.compiledChunk = CompiledChunk.DUMMY;
        RenderChunk renderChunk3 = a5;
        renderChunk2.lockCompileTask = new ReentrantLock();
        RenderChunk renderChunk4 = a5;
        renderChunk2.lockCompiledChunk = new ReentrantLock();
        renderChunk2.compileTask = null;
        renderChunk.setTileEntities = Sets.newHashSet();
        renderChunk.modelviewMatrix = GLAllocation.createDirectFloatBuffer(16);
        renderChunk.vertexBuffers = new VertexBuffer[EnumWorldBlockLayer.values().length];
        RenderChunk renderChunk5 = a5;
        renderChunk5.frameIndex = -1;
        renderChunk5.needsUpdate = true;
        renderChunk5.array2 = new BlockPos[EnumFacing.array.length];
        a5.array3 = new EnumWorldBlockLayer[1];
        a5.world = a4;
        a5.renderGlobal = a3;
        a5.index = a2;
        if (!a.equals(a5.getPosition())) {
            a5.setPosition((BlockPos)a);
        }
        if (OpenGlHelper.areShadersSupported()) {
            int a6;
            int n2 = a6 = 0;
            while (n2 < EnumWorldBlockLayer.values().length) {
                a5.vertexBuffers[a6++] = new VertexBuffer(DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
                n2 = a6;
            }
        }
    }

    public VertexBuffer getVertexBufferByLayer(int a) {
        RenderChunk a2;
        return a2.vertexBuffers[a];
    }

    /*
     * WARNING - void declaration
     */
    public BlockPos method907(EnumFacing enumFacing) {
        void a;
        int a2 = a.getFrontOffsetY();
        BlockPos a3 = this.array2[a2];
        if (a3 == null) {
            RenderChunk a4;
            RenderChunk renderChunk = a4;
            renderChunk.array2[a2] = a3 = renderChunk.getPosition().offset((EnumFacing)a, 16);
        }
        return a3;
    }

    private EnumWorldBlockLayer method908(Block a, EnumWorldBlockLayer a2) {
        if (a2 == EnumWorldBlockLayer.SOLID) {
            if (a instanceof BlockRedstoneWire) {
                return a2;
            }
            if (a instanceof BlockCactus) {
                return a2;
            }
            return EnumWorldBlockLayer.CUTOUT_MIPPED;
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public void setPosition(BlockPos blockPos) {
        int a;
        void a2;
        RenderChunk a3;
        a3.deleteGlResources();
        a3.position = blockPos;
        RenderChunk renderChunk = a3;
        void v1 = a2;
        a3.boundingBox = new AxisAlignedBB((BlockPos)v1, v1.add(16, 16, 16));
        int a4 = EnumFacing.values().length;
        a3.initModelviewMatrix();
        int n = a = 0;
        while (n < a3.array2.length) {
            a3.array2[a++] = null;
            n = a;
        }
    }

    public static void multModelviewMatrix() {
        array = EnumWorldBlockLayer.values();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public ChunkCompileTaskGenerator makeCompileTaskChunk() {
        RenderChunk a;
        a.lockCompileTask.lock();
        try {
            ChunkCompileTaskGenerator a2;
            if (a.compileTask != null && a.compileTask.getStatus() == ChunkCompileTaskGenerator$Status.UPLOADING) {
                ChunkCompileTaskGenerator a3 = null;
                ChunkCompileTaskGenerator chunkCompileTaskGenerator = null;
                return chunkCompileTaskGenerator;
            }
            if (a.compileTask != null && a.compileTask.getStatus() != ChunkCompileTaskGenerator$Status.PENDING) {
                a.compileTask.finish();
                a.compileTask = null;
            }
            RenderChunk renderChunk = a;
            a.compileTask = new ChunkCompileTaskGenerator(a, ChunkCompileTaskGenerator$Type.REBUILD_CHUNK);
            renderChunk.compileTask.setCompiledChunk(a.compiledChunk);
            ChunkCompileTaskGenerator a4 = a2 = renderChunk.compileTask;
            return a4;
        }
        finally {
            a.lockCompileTask.unlock();
        }
    }

    public ReentrantLock getLockCompileTask() {
        RenderChunk a;
        return a.lockCompileTask;
    }

    public void stopCompileTask() {
        RenderChunk a;
        GlStateManager.multMatrix(a.modelviewMatrix);
    }

    private void postRenderBlocks(EnumWorldBlockLayer a, float a2, float a3, float a4, WorldRenderer a5, CompiledChunk a6) {
        if (a == EnumWorldBlockLayer.TRANSLUCENT && !a6.isLayerEmpty(a)) {
            WorldRenderer worldRenderer = a5;
            worldRenderer.sortVertexData(a2, a3, a4);
            a6.setState(worldRenderer.getVertexState());
        }
        a5.nextVertexFormatIndex();
    }

    public BlockPos getPosition() {
        RenderChunk a;
        return a.position;
    }

    public void setCompiledChunk(CompiledChunk a) {
        RenderChunk a2;
        a2.lockCompiledChunk.lock();
        try {
            a2.compiledChunk = a;
            return;
        }
        finally {
            a2.lockCompiledChunk.unlock();
        }
    }

    public boolean isNeedsUpdate() {
        RenderChunk a;
        return a.needsUpdate;
    }

    public void deleteGlResources() {
        RenderChunk a;
        a.finishCompileTask();
        a.compiledChunk = CompiledChunk.DUMMY;
    }

    public CompiledChunk getCompiledChunk() {
        RenderChunk a;
        return a.compiledChunk;
    }

    public void method909() {
        int a;
        RenderChunk a2;
        a2.deleteGlResources();
        a2.world = null;
        int n = a = 0;
        while (n < EnumWorldBlockLayer.values().length) {
            if (a2.vertexBuffers[a] != null) {
                a2.vertexBuffers[a].bindBuffer();
            }
            n = ++a;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    public void resortTransparency(float a, float a2, float a3, ChunkCompileTaskGenerator a4) {
        Object a5;
        Object a6;
        HashSet a7;
        VisGraph a8;
        RenderChunk a9;
        CompiledChunk a10;
        block30: {
            int n;
            Object a11;
            VisGraph visGraph;
            RegionRenderCache a12;
            CompiledChunk compiledChunk;
            compiledChunk.<clinit>();
            a10 = compiledChunk;
            boolean a13 = true;
            BlockPos a14 = a9.position;
            BlockPos a15 = a14.add(15, 15, 15);
            a4.getLock().lock();
            try {
                if (a4.getStatus() != ChunkCompileTaskGenerator$Status.COMPILING) {
                    return;
                }
                if (a9.world == null) {
                    return;
                }
                a12 = new RegionRenderCache(a9.world, a14.add(-1, -1, -1), a15.add(1, 1, 1), 1);
                a4.setCompiledChunk(a10);
            }
            finally {
                a4.getLock().unlock();
            }
            visGraph.<clinit>();
            a8 = visGraph;
            a7 = Sets.newHashSet();
            if (a12.extendedLevelsInChunkCache()) break block30;
            ++renderChunksUpdated;
            a6 = new boolean[EnumWorldBlockLayer.values().length];
            a5 = Minecraft.getMinecraft().getBlockRendererDispatcher();
            Iterator a16 = Class2573.method2945(a14, a15).iterator();
            boolean a17 = ReflectionUtil.class70814.method311();
            boolean a18 = ReflectionUtil.class7086.method311();
            boolean a19 = ReflectionUtil.class70861.method311();
            while (a16.hasNext()) {
                int a20;
                Object a21;
                boolean bl;
                a11 = (Class2573)a16.next();
                IBlockState a22 = a12.getBlockStateRaw((BlockPos)a11);
                Block a23 = a22.getBlock();
                if (a23.requiresUpdates()) {
                    a8.func_178606_a((BlockPos)a11);
                }
                if (a17) {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = a5;
                    bl = ReflectionUtil.method2674(a16, ReflectionUtil.class70814, objectArray);
                } else {
                    bl = a23.hasTileEntity();
                }
                if (bl) {
                    a21 = a12.getTileEntity(new BlockPos((Vec3i)a11));
                    TileEntitySpecialRenderer a24 = TileEntityRendererDispatcher.instance.getSpecialRenderer((TileEntity)a21);
                    if (a21 != null && a24 != null) {
                        a10.addTileEntity((TileEntity)a21);
                        if (a24.func_181055_a()) {
                            a7.add(a21);
                        }
                    }
                }
                if (a18) {
                    a21 = array;
                } else {
                    a21 = a9.array3;
                    a9.array3[0] = a23.getBlockLayer();
                }
                int n2 = a20 = 0;
                while (n2 < ((EnumWorldBlockLayer[])a21).length) {
                    block32: {
                        int a25;
                        EnumWorldBlockLayer a26;
                        block31: {
                            a26 = a21[a20];
                            if (!a18) break block31;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = a26;
                            boolean bl2 = ReflectionUtil.method2674(a23, ReflectionUtil.class7086, objectArray);
                            a25 = bl2 ? 1 : 0;
                            if (!bl2) break block32;
                        }
                        a26 = a9.method908(a23, a26);
                        if (a19) {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = a26;
                            ReflectionUtil.method2660(ReflectionUtil.class70861, objectArray);
                        }
                        a25 = a26.ordinal();
                        if (a23.getLightValue() != -1) {
                            void a27;
                            WorldRenderer worldRenderer = a4.getRegionRenderCacheBuilder().getWorldRendererByLayerId(a25);
                            EnumWorldBlockLayer enumWorldBlockLayer = a26;
                            a27.setEnumWorldBlockLayer(enumWorldBlockLayer);
                            if (!a10.isLayerStarted(enumWorldBlockLayer)) {
                                a10.setLayerUsed(a26);
                                a9.preRenderBlocks((WorldRenderer)a27, a14);
                            }
                            Object object = a6;
                            int n3 = a25;
                            object[n3] = object[n3] | ((BlockRendererDispatcher)a5).renderBlock(a22, (BlockPos)a11, a12, (WorldRenderer)a27);
                        }
                    }
                    n2 = ++a20;
                }
            }
            a11 = EnumWorldBlockLayer.values();
            int n4 = ((EnumWorldBlockLayer[])a11).length;
            int n5 = n = 0;
            while (n5 < n4) {
                void var18_19;
                void a28 = var18_19[n];
                if (a6[a28.ordinal()] != false) {
                    a10.setLayerStarted((EnumWorldBlockLayer)a28);
                }
                if (a10.isLayerStarted((EnumWorldBlockLayer)a28)) {
                    a9.postRenderBlocks((EnumWorldBlockLayer)a28, a, a2, a3, a4.getRegionRenderCacheBuilder().getWorldRendererByLayer((EnumWorldBlockLayer)a28), a10);
                }
                n5 = ++n;
            }
        }
        a10.setVisibility(a8.computeVisibility());
        a9.lockCompileTask.lock();
        try {
            a6 = Sets.newHashSet((Iterable)a7);
            a5 = Sets.newHashSet((Iterable)a9.setTileEntities);
            boolean bl = ((AbstractSet)a6).removeAll(a9.setTileEntities);
            RenderChunk renderChunk = a9;
            ((AbstractSet)a5).removeAll(a7);
            a9.setTileEntities.clear();
            renderChunk.setTileEntities.addAll(a7);
            renderChunk.renderGlobal.updateTileEntities((Collection)a5, (Collection)a6);
            return;
        }
        finally {
            a9.lockCompileTask.unlock();
        }
    }

    public boolean setFrameIndex(int a) {
        RenderChunk a2;
        if (a2.frameIndex == a) {
            return false;
        }
        a2.frameIndex = a;
        return true;
    }

    /*
     * WARNING - void declaration
     */
    private void preRenderBlocks(WorldRenderer worldRenderer, BlockPos blockPos) {
        void a;
        void a2;
        void v0 = a2;
        v0.begin(7, DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
        v0.putPosition(-blockPos.getY(), -a.getX(), -a.getZ());
    }

    public ChunkCompileTaskGenerator makeCompileTaskTransparency() {
        RenderChunk a;
        a.lockCompileTask.lock();
        try {
            RenderChunk renderChunk = a;
            renderChunk.finishCompileTask();
            RenderChunk renderChunk2 = a;
            a.compileTask = new ChunkCompileTaskGenerator(a, ChunkCompileTaskGenerator$Type.RESORT_TRANSPARENCY);
            ChunkCompileTaskGenerator a2 = renderChunk.compileTask;
            return a2;
        }
        finally {
            a.lockCompileTask.unlock();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void rebuildChunk(float a, float a2, float a3, ChunkCompileTaskGenerator a4) {
        CompiledChunk a5 = a4.getCompiledChunk();
        if (a5.getState() != null && !a5.isLayerEmpty(EnumWorldBlockLayer.TRANSLUCENT)) {
            void a6;
            RenderChunk a7;
            WorldRenderer worldRenderer = a4.getRegionRenderCacheBuilder().getWorldRendererByLayer(EnumWorldBlockLayer.TRANSLUCENT);
            RenderChunk renderChunk = a7;
            renderChunk.preRenderBlocks((WorldRenderer)a6, a7.position);
            worldRenderer.setVertexState(a5.getState());
            renderChunk.postRenderBlocks(EnumWorldBlockLayer.TRANSLUCENT, a, a2, a3, (WorldRenderer)a6, a5);
        }
    }
}

