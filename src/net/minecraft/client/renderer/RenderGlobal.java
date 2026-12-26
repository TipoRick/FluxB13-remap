/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.util.vector.Matrix4f
 *  org.lwjgl.util.vector.Vector3f
 *  org.lwjgl.util.vector.Vector4f
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockChest;
import net.minecraft.block.BlockEnderChest;
import net.minecraft.block.BlockSign;
import net.minecraft.block.BlockSkull;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraft.client.renderer.ChunkRenderContainer;
import net.minecraft.client.renderer.DestroyBlockProgress;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal$1;
import net.minecraft.client.renderer.RenderGlobal$ContainerLocalRenderInformation;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.RenderList;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.VboRenderList;
import net.minecraft.client.renderer.ViewFrustum;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.chunk.ChunkRenderDispatcher;
import net.minecraft.client.renderer.chunk.CompiledChunk;
import net.minecraft.client.renderer.chunk.IRenderChunkFactory;
import net.minecraft.client.renderer.chunk.ListChunkFactory;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraft.client.renderer.chunk.VboChunkFactory;
import net.minecraft.client.renderer.chunk.VisGraph;
import net.minecraft.client.renderer.culling.ClippingHelper;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.vertex.VertexBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumType;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemRecord;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.util.Vec3i;
import net.minecraft.util.Vector3d;
import net.minecraft.world.IWorldAccess;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.chunk.Chunk;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.vector.Matrix4f;
import org.lwjgl.util.vector.Vector3f;
import org.lwjgl.util.vector.Vector4f;
import org.yaml.snakeyaml.introspector.PropertyUtils$1;
import today.flux.misc.Class1103;
import today.flux.misc.Class122;
import today.flux.misc.Class1305;
import today.flux.misc.Class1708;
import today.flux.misc.Class1893;
import today.flux.misc.Class609;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class RenderGlobal
implements IWorldAccess,
IResourceManagerReloadListener {
    private double frustumUpdatePosX;
    public boolean debugFixTerrainFrustum;
    private final RenderManager renderManager;
    private int starGLCallList;
    private VertexBuffer starVBO;
    private final Vector4f[] debugTerrainMatrix;
    private int glSkyList;
    private static final ResourceLocation locationMoonPhasesPng;
    private double frustumUpdatePosY;
    private List renderInfos;
    private static final Logger logger;
    private double frustumUpdatePosZ;
    public final Map damagedBlocks;
    private int glSkyList2;
    private int cloudTickCounter;
    private int frustumUpdatePosChunkX;
    private int frustumUpdatePosChunkY;
    private VertexBuffer skyVBO;
    private int frustumUpdatePosChunkZ;
    private int renderDistanceChunks;
    private int renderEntitiesStartupCounter;
    private Set chunksToUpdate;
    private final ChunkRenderDispatcher renderDispatcher;
    private final Vector3d debugTerrainFrustumPosition;
    private int countEntitiesTotal;
    public Entity entity;
    private double lastViewEntityX;
    public Set setTileEntities;
    private static final ResourceLocation locationSunPng;
    private int countEntitiesRendered;
    private boolean vboEnabled;
    private double lastViewEntityY;
    private ChunkRenderContainer renderContainer;
    public final Minecraft mc;
    private VertexBuffer sky2VBO;
    private double lastViewEntityZ;
    private double lastViewEntityPitch;
    private WorldClient theWorld;
    private boolean displayListEntitiesDirty;
    private List list;
    private final TextureManager renderEngine;
    private Class1708 class1708;
    private List list2;
    private int countEntitiesHidden;
    public IRenderChunkFactory renderChunkFactory;
    private static final Set set;
    private final Set set2;
    private static final ResourceLocation locationCloudsPng;
    private double lastViewEntityYaw;
    private static final ResourceLocation locationEndSkyPng;
    private Framebuffer entityOutlineFramebuffer;
    private VertexFormat vertexBufferFormat;
    private static final ResourceLocation locationForcefieldPng;
    private final TextureAtlasSprite[] destroyBlockIcons;
    private int intValue;
    private double prevRenderSortX;
    private ShaderGroup entityOutlineShader;
    private double prevRenderSortY;
    private ClippingHelper debugFixedClippingHelper;
    private ViewFrustum viewFrustum;
    private final Map mapSoundPositions;
    private double prevRenderSortZ;
    private Deque deque;
    public Set set3;
    private int intValue2;
    private int intValue3;

    public int method3264() {
        RenderGlobal a;
        return a.list2.size();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateDestroyBlockIcons() {
        RenderGlobal a;
        if (a.theWorld != null) {
            Entity a2;
            boolean bl;
            RenderGlobal renderGlobal = a;
            renderGlobal.debugFixTerrainFrustum = true;
            Blocks.leaves2.setGraphicsLevel(SystemInfo.method2484());
            Blocks.leaves.setGraphicsLevel(SystemInfo.method2484());
            BlockModelRenderer.<init>();
            renderGlobal.renderEntitiesStartupCounter = renderGlobal.mc.gameSettings.intValue10;
            renderGlobal.frustumUpdatePosChunkZ = renderGlobal.renderEntitiesStartupCounter * 16;
            renderGlobal.intValue2 = renderGlobal.frustumUpdatePosChunkZ * a.frustumUpdatePosChunkZ;
            boolean a3 = renderGlobal.vboEnabled;
            renderGlobal.vboEnabled = OpenGlHelper.areShadersSupported();
            if (a3 && !a.vboEnabled) {
                bl = a3;
                RenderGlobal renderGlobal2 = a;
                renderGlobal2.renderContainer = new RenderList();
                RenderGlobal renderGlobal3 = a;
                renderGlobal2.renderChunkFactory = new ListChunkFactory();
            } else {
                if (!a3 && a.vboEnabled) {
                    RenderGlobal renderGlobal4 = a;
                    renderGlobal4.renderContainer = new VboRenderList();
                    RenderGlobal renderGlobal5 = a;
                    renderGlobal4.renderChunkFactory = new VboChunkFactory();
                }
                bl = a3;
            }
            if (bl != a.vboEnabled) {
                RenderGlobal renderGlobal6 = a;
                renderGlobal6.stopChunkUpdates();
                renderGlobal6.renderEntityOutlineFramebuffer();
                renderGlobal6.preRenderDamagedBlocks();
            }
            if (a.viewFrustum != null) {
                a.viewFrustum.deleteGlResources();
            }
            RenderGlobal renderGlobal7 = a;
            renderGlobal7.method3268();
            Set a4 = renderGlobal7.set2;
            Set set = renderGlobal7.set2;
            synchronized (set) {
                a.set2.clear();
            }
            RenderGlobal renderGlobal8 = a;
            RenderGlobal renderGlobal9 = a;
            a.viewFrustum = new ViewFrustum(renderGlobal8.theWorld, renderGlobal8.mc.gameSettings.intValue10, renderGlobal9, renderGlobal9.renderChunkFactory);
            if (a.theWorld != null && (a2 = a.mc.getRenderViewEntity()) != null) {
                a.viewFrustum.updateChunkPositions(a2.lastTickPosX, a2.posZ);
            }
            a.intValue = 2;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderSky(float a, int a2) {
        Object a3;
        RenderGlobal a4;
        if (ReflectionUtil.class70843.method311()) {
            a3 = a4.mc.theWorld.provider;
            Object a5 = ReflectionUtil.method2673(a3, ReflectionUtil.class70843, new Object[0]);
            if (a5 != null) {
                Object[] objectArray = new Object[3];
                objectArray[0] = Float.valueOf(a);
                objectArray[1] = a4.theWorld;
                objectArray[2] = a4.mc;
                ReflectionUtil.method2665(a5, ReflectionUtil.class70853, objectArray);
                return;
            }
        }
        if (a4.mc.theWorld.provider.getAverageGroundLevel() == 1) {
            a4.generateSky2();
            return;
        }
        if (a4.mc.theWorld.provider.canRespawnHere()) {
            RenderGlobal renderGlobal;
            double d;
            float f;
            float a6;
            float a7;
            int a8;
            int a9;
            float a10;
            float a11;
            float a12;
            GlStateManager.enableRescaleNormal();
            RenderGlobal renderGlobal2 = a4;
            a3 = renderGlobal2.theWorld.getSkyColor(renderGlobal2.mc.getRenderViewEntity(), a);
            a3 = Class122.method78((Vec3)a3, a4.mc.theWorld, a4.mc.getRenderViewEntity().lastTickPosX, a4.mc.getRenderViewEntity().motionY + 1.0, a4.mc.getRenderViewEntity().posZ);
            float a13 = (float)((Vec3)a3).zCoord;
            float a14 = (float)((Vec3)a3).yCoord;
            float a15 = (float)((Vec3)a3).xCoord;
            if (a2 != 2) {
                float a16 = (a13 * 30.0f + a14 * 59.0f + a15 * 11.0f) / 100.0f;
                float a17 = (a13 * 30.0f + a14 * 70.0f) / 100.0f;
                float a18 = (a13 * 30.0f + a15 * 70.0f) / 100.0f;
                a13 = a16;
                a14 = a17;
                a15 = a18;
            }
            GlStateManager.color(a13, a14, a15);
            Tessellator a19 = Tessellator.getInstance();
            WorldRenderer a20 = a19.getWorldRenderer();
            GlStateManager.depthMask(false);
            GlStateManager.method3220();
            GlStateManager.color(a13, a14, a15);
            if (SystemInfo.method2526()) {
                RenderGlobal renderGlobal3 = a4;
                if (a4.vboEnabled) {
                    renderGlobal3.skyVBO.unbindBuffer();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    RenderGlobal renderGlobal4 = a4;
                    renderGlobal4.skyVBO.drawArrays(7);
                    renderGlobal4.skyVBO.deleteGlBuffers();
                    GL11.glDisableClientState((int)32884);
                } else {
                    GlStateManager.setFog(renderGlobal3.frustumUpdatePosChunkY);
                }
            }
            GlStateManager.disableCull();
            GlStateManager.enableTexture2D();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.<clinit>();
            float[] a21 = a4.theWorld.provider.calcSunriseSunsetColors(a4.theWorld.getCelestialAngleRadians(a), a);
            if (a21 != null && SystemInfo.method2534()) {
                GlStateManager.enableRescaleNormal();
                GlStateManager.colorLogicOp(7425);
                GlStateManager.disableRescaleNormal();
                GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                GlStateManager.clearColor(MathHelper.cos(a4.theWorld.getCelestialAngle(a)) < 0.0f ? 180.0f : 0.0f, 0.0f, 0.0f, 1.0f);
                GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
                a12 = a21[0];
                a11 = a21[1];
                float a22 = a21[2];
                if (a2 != 2) {
                    float a23 = (a12 * 30.0f + a11 * 59.0f + a22 * 11.0f) / 100.0f;
                    float a24 = (a12 * 30.0f + a11 * 70.0f) / 100.0f;
                    a10 = (a12 * 30.0f + a22 * 70.0f) / 100.0f;
                    a12 = a23;
                    a11 = a24;
                    a22 = a10;
                }
                a20.begin(6, DefaultVertexFormats.BLOCK);
                a20.pos(0.0, 100.0, 0.0).color(a12, a11, a22, a21[3]).noColor();
                a9 = 1;
                int n = a8 = 0;
                while (true) {
                    if (n > 16) break;
                    a10 = (float)a8 * (float)Math.PI * 2.0f / 16.0f;
                    a7 = MathHelper.cos(a10);
                    a6 = MathHelper.sqrt_float(a10);
                    a20.pos(a7 * 120.0f, a6 * 120.0f, -a6 * 40.0f * a21[3]).color(a21[0], a21[1], a21[2], 0.0f).noColor();
                    n = ++a8;
                }
                a19.<clinit>();
                GlStateManager.pushMatrix();
                GlStateManager.colorLogicOp(7424);
            }
            GlStateManager.disableNormalize();
            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            GlStateManager.disableRescaleNormal();
            a12 = 1.0f - a4.theWorld.getThunderStrength(a);
            GlStateManager.color(1.0f, 1.0f, 1.0f, a12);
            GlStateManager.clearColor(-90.0f, 0.0f, 1.0f, 0.0f);
            RenderGlobal renderGlobal5 = a4;
            RenderGlobal renderGlobal6 = a4;
            Class1103.method2324(renderGlobal5.theWorld, renderGlobal5.renderEngine, renderGlobal6.theWorld.getCelestialAngleRadians(a), a12);
            GlStateManager.clearColor(renderGlobal6.theWorld.getCelestialAngleRadians(a) * 360.0f, 1.0f, 0.0f, 0.0f);
            if (SystemInfo.method2534()) {
                void a25;
                a11 = 30.0f;
                RenderGlobal renderGlobal7 = a4;
                a4.renderEngine.deleteTexture(locationForcefieldPng);
                WorldRenderer worldRenderer = a20;
                float f2 = a11;
                a20.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
                a20.pos(-f2, 100.0, -a11).tex(0.0, 0.0).noColor();
                worldRenderer.pos(f2, 100.0, -a11).tex(1.0, 0.0).noColor();
                worldRenderer.pos(a11, 100.0, a11).tex(1.0, 1.0).noColor();
                worldRenderer.pos(-a11, 100.0, a11).tex(0.0, 1.0).noColor();
                a19.<clinit>();
                a11 = 20.0f;
                renderGlobal7.renderEngine.deleteTexture(locationSunPng);
                int a26 = renderGlobal7.theWorld.getActualHeight();
                a9 = a26 % 4;
                a8 = a26 / 4 % 2;
                a10 = (float)(a9 + 0) / 4.0f;
                a7 = (float)(a8 + 0) / 2.0f;
                a6 = (float)(a9 + 1) / 4.0f;
                float f3 = (float)(a8 + 1) / 2.0f;
                WorldRenderer worldRenderer2 = a20;
                float f4 = a11;
                WorldRenderer worldRenderer3 = a20;
                worldRenderer3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
                worldRenderer3.pos(-a11, -100.0, a11).tex(a6, (double)a25).noColor();
                a20.pos(f4, -100.0, a11).tex(a10, (double)a25).noColor();
                worldRenderer2.pos(f4, -100.0, -a11).tex(a10, a7).noColor();
                worldRenderer2.pos(-a11, -100.0, -a11).tex(a6, a7).noColor();
                a19.<clinit>();
            }
            GlStateManager.enableRescaleNormal();
            a11 = a4.theWorld.getSunBrightness(a) * a12;
            if (f > 0.0f && SystemInfo.method2496() && !Class1103.method2322(a4.theWorld)) {
                float f5 = a11;
                GlStateManager.color(f5, f5, f5, f5);
                RenderGlobal renderGlobal8 = a4;
                if (a4.vboEnabled) {
                    renderGlobal8.starVBO.unbindBuffer();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    RenderGlobal renderGlobal9 = a4;
                    renderGlobal9.starVBO.drawArrays(7);
                    renderGlobal9.starVBO.deleteGlBuffers();
                    GL11.glDisableClientState((int)32884);
                } else {
                    GlStateManager.setFog(renderGlobal8.countEntitiesRendered);
                }
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.<clinit>();
            GlStateManager.disableTexture2D();
            GlStateManager.method3220();
            GlStateManager.pushMatrix();
            GlStateManager.enableRescaleNormal();
            GlStateManager.color(0.0f, 0.0f, 0.0f);
            double a27 = a4.mc.thePlayer.getLook((float)a).yCoord - a4.theWorld.getHorizon();
            if (d < 0.0) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate(0.0f, 12.0f, 0.0f);
                RenderGlobal renderGlobal10 = a4;
                if (a4.vboEnabled) {
                    renderGlobal10.sky2VBO.unbindBuffer();
                    GL11.glEnableClientState((int)32884);
                    GL11.glVertexPointer((int)3, (int)5126, (int)12, (long)0L);
                    RenderGlobal renderGlobal11 = a4;
                    renderGlobal11.sky2VBO.drawArrays(7);
                    renderGlobal11.sky2VBO.deleteGlBuffers();
                    GL11.glDisableClientState((int)32884);
                } else {
                    GlStateManager.setFog(renderGlobal10.glSkyList);
                }
                GlStateManager.pushMatrix();
                float a28 = 1.0f;
                a10 = -((float)(a27 + 65.0));
                a7 = -1.0f;
                WorldRenderer worldRenderer = a20;
                WorldRenderer worldRenderer4 = a20;
                WorldRenderer worldRenderer5 = a20;
                WorldRenderer worldRenderer6 = a20;
                WorldRenderer worldRenderer7 = a20;
                WorldRenderer worldRenderer8 = a20;
                WorldRenderer worldRenderer9 = a20;
                WorldRenderer worldRenderer10 = a20;
                WorldRenderer worldRenderer11 = a20;
                WorldRenderer worldRenderer12 = a20;
                a20.begin(7, DefaultVertexFormats.BLOCK);
                worldRenderer12.pos(-1.0, a10, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer12.pos(1.0, a10, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer11.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer11.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer10.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer10.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer9.pos(1.0, a10, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer9.pos(-1.0, a10, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer8.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer8.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer7.pos(1.0, a10, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer7.pos(1.0, a10, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer6.pos(-1.0, a10, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer6.pos(-1.0, a10, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer5.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer5.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer4.pos(-1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                worldRenderer4.pos(-1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer.pos(1.0, -1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer.pos(1.0, -1.0, -1.0).color(0, 0, 0, 255).noColor();
                a19.<clinit>();
            }
            float f6 = a13;
            if (a4.theWorld.provider.getHasNoSky()) {
                GlStateManager.color(f6 * 0.2f + 0.04f, a14 * 0.2f + 0.04f, a15 * 0.6f + 0.1f);
                renderGlobal = a4;
            } else {
                GlStateManager.color(f6, a14, a15);
                renderGlobal = a4;
            }
            if (renderGlobal.mc.gameSettings.intValue10 <= 4) {
                GlStateManager.color(a4.mc.entityRenderer.smoothCamFilterX, a4.mc.entityRenderer.floatValue, a4.mc.entityRenderer.fogColorGreen);
            }
            GlStateManager.disableRescaleNormal();
            GlStateManager.translate(0.0f, -((float)(a27 - 16.0)), 0.0f);
            if (SystemInfo.method2526()) {
                GlStateManager.setFog(a4.glSkyList);
            }
            GlStateManager.pushMatrix();
            GlStateManager.disableNormalize();
            GlStateManager.depthMask(true);
        }
    }

    public void makeEntityOutlineShader() {
    }

    /*
     * WARNING - void declaration
     */
    public RenderGlobal(Minecraft minecraft) {
        VertexFormat vertexFormat;
        RenderGlobal renderGlobal;
        void a;
        ChunkRenderDispatcher chunkRenderDispatcher;
        RenderGlobal a2;
        RenderGlobal renderGlobal2 = a2;
        RenderGlobal renderGlobal3 = a2;
        RenderGlobal renderGlobal4 = a2;
        a2.chunksToUpdate = Sets.newLinkedHashSet();
        renderGlobal4.list2 = Lists.newArrayListWithCapacity((int)69696);
        renderGlobal4.set2 = Sets.newHashSet();
        renderGlobal4.countEntitiesRendered = -1;
        renderGlobal3.frustumUpdatePosChunkY = -1;
        renderGlobal3.glSkyList = -1;
        renderGlobal2.damagedBlocks = Maps.newHashMap();
        renderGlobal2.mapSoundPositions = Maps.newHashMap();
        renderGlobal2.destroyBlockIcons = new TextureAtlasSprite[10];
        RenderGlobal renderGlobal5 = a2;
        RenderGlobal renderGlobal6 = a2;
        RenderGlobal renderGlobal7 = a2;
        RenderGlobal renderGlobal8 = a2;
        RenderGlobal renderGlobal9 = a2;
        RenderGlobal renderGlobal10 = a2;
        RenderGlobal renderGlobal11 = a2;
        renderGlobal11.lastViewEntityZ = Double.MIN_VALUE;
        renderGlobal11.prevRenderSortX = Double.MIN_VALUE;
        renderGlobal10.frustumUpdatePosZ = Double.MIN_VALUE;
        renderGlobal10.intValue3 = Integer.MIN_VALUE;
        renderGlobal9.starGLCallList = Integer.MIN_VALUE;
        renderGlobal9.renderDistanceChunks = Integer.MIN_VALUE;
        renderGlobal8.frustumUpdatePosY = Double.MIN_VALUE;
        renderGlobal8.lastViewEntityY = Double.MIN_VALUE;
        renderGlobal7.lastViewEntityX = Double.MIN_VALUE;
        renderGlobal7.lastViewEntityYaw = Double.MIN_VALUE;
        a2.lastViewEntityPitch = Double.MIN_VALUE;
        RenderGlobal renderGlobal12 = a2;
        chunkRenderDispatcher.<clinit>();
        renderGlobal12.renderDispatcher = chunkRenderDispatcher;
        renderGlobal6.renderEntitiesStartupCounter = -1;
        renderGlobal6.intValue = 2;
        renderGlobal5.displayListEntitiesDirty = false;
        renderGlobal5.debugTerrainMatrix = new Vector4f[8];
        RenderGlobal renderGlobal13 = a2;
        RenderGlobal renderGlobal14 = a2;
        RenderGlobal renderGlobal15 = a2;
        RenderGlobal renderGlobal16 = a2;
        RenderGlobal renderGlobal17 = a2;
        RenderGlobal renderGlobal18 = a2;
        renderGlobal18.debugTerrainFrustumPosition = new Vector3d();
        renderGlobal17.vboEnabled = false;
        renderGlobal17.debugFixTerrainFrustum = true;
        RenderGlobal renderGlobal19 = a2;
        renderGlobal16.setTileEntities = new LinkedHashSet();
        RenderGlobal renderGlobal20 = a2;
        renderGlobal19.set3 = new LinkedHashSet();
        RenderGlobal renderGlobal21 = a2;
        renderGlobal16.deque = new ArrayDeque();
        RenderGlobal renderGlobal22 = a2;
        renderGlobal16.list = new ArrayList(1024);
        RenderGlobal renderGlobal23 = a2;
        renderGlobal16.renderInfos = new ArrayList(1024);
        renderGlobal15.frustumUpdatePosChunkZ = 0;
        renderGlobal15.intValue2 = 0;
        RenderGlobal renderGlobal24 = a2;
        renderGlobal15.class1708 = new Class1708((Minecraft)a);
        a2.mc = a;
        renderGlobal14.renderManager = a2.mc.getRenderManager();
        renderGlobal14.renderEngine = a.getTextureManager();
        a2.renderEngine.deleteTexture(locationCloudsPng);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10497);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10497);
        GlStateManager.disableLight(0);
        renderGlobal13.<clinit>();
        a2.vboEnabled = OpenGlHelper.areShadersSupported();
        if (renderGlobal13.vboEnabled) {
            RenderGlobal renderGlobal25 = a2;
            renderGlobal25.renderContainer = new VboRenderList();
            renderGlobal = a2;
            renderGlobal25.renderChunkFactory = new VboChunkFactory();
        } else {
            renderGlobal = a2;
            a2.renderContainer = new RenderList();
            RenderGlobal renderGlobal26 = a2;
            renderGlobal26.renderChunkFactory = new ListChunkFactory();
        }
        vertexFormat.clear();
        renderGlobal.vertexBufferFormat = vertexFormat;
        a2.vertexBufferFormat.addElement(new VertexFormatElement(0, VertexFormatElement$EnumType.BYTE, VertexFormatElement$EnumUsage.UV, 3));
        RenderGlobal renderGlobal27 = a2;
        renderGlobal27.stopChunkUpdates();
        renderGlobal27.renderEntityOutlineFramebuffer();
        renderGlobal27.preRenderDamagedBlocks();
    }

    private void renderEntityOutlineFramebuffer() {
        RenderGlobal a;
        Tessellator a2 = Tessellator.getInstance();
        WorldRenderer a3 = a2.getWorldRenderer();
        if (a.skyVBO != null) {
            a.skyVBO.bindBuffer();
        }
        if (a.frustumUpdatePosChunkY >= 0) {
            GLAllocation.deleteDisplayLists(a.frustumUpdatePosChunkY);
            a.frustumUpdatePosChunkY = -1;
        }
        if (a.vboEnabled) {
            WorldRenderer worldRenderer = a3;
            RenderGlobal renderGlobal = a;
            RenderGlobal renderGlobal2 = a;
            a.skyVBO = new VertexBuffer(a.vertexBufferFormat);
            renderGlobal.renderSky(a3, 16.0f, false);
            worldRenderer.nextVertexFormatIndex();
            worldRenderer.method161();
            renderGlobal.skyVBO.bufferData(a3.getByteBuffer());
            return;
        }
        a.frustumUpdatePosChunkY = GLAllocation.generateDisplayLists(1);
        GL11.glNewList((int)a.frustumUpdatePosChunkY, (int)4864);
        a.renderSky(a3, 16.0f, false);
        a2.<clinit>();
        GL11.glEndList();
    }

    private RenderChunk getRenderChunkOffset(BlockPos a, RenderChunk a2, EnumFacing a3) {
        BlockPos a4 = a2.method907(a3);
        if (a4.getX() >= 0) {
            if (a4.getX() < 256) {
                RenderGlobal a5;
                BlockPos blockPos = a;
                int a6 = MathHelper.abs_int(blockPos.getY() - a4.getY());
                int a7 = MathHelper.abs_int(blockPos.getZ() - a4.getZ());
                if (SystemInfo.method2504()) {
                    if (a6 > a5.frustumUpdatePosChunkZ || a7 > a5.frustumUpdatePosChunkZ) {
                        return null;
                    }
                } else {
                    int n = a6;
                    int n2 = a7;
                    if (n * n + n2 * n2 > a5.intValue2) {
                        return null;
                    }
                }
                return a5.viewFrustum.getRenderChunk(a4);
            }
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void markBlockForUpdate(BlockPos blockPos) {
        void a;
        void v0 = a;
        int a2 = v0.getY();
        int a3 = v0.getX();
        int a4 = v0.getZ();
        this.markBlocksForUpdate(a2 - 1, a3 - 1, a4 - 1, a2 + 1, a3 + 1, a4 + 1);
    }

    private void generateSky2() {
        if (SystemInfo.method2526()) {
            int a;
            RenderGlobal a2;
            GlStateManager.disableCull();
            GlStateManager.enableTexture2D();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.<clinit>();
            GlStateManager.depthMask(false);
            a2.renderEngine.deleteTexture(locationEndSkyPng);
            Tessellator a3 = Tessellator.getInstance();
            WorldRenderer a4 = a3.getWorldRenderer();
            int n = a = 0;
            while (true) {
                if (n >= 6) break;
                GlStateManager.disableRescaleNormal();
                if (a == 1) {
                    GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (a == 2) {
                    GlStateManager.clearColor(-90.0f, 1.0f, 0.0f, 0.0f);
                }
                if (a == 3) {
                    GlStateManager.clearColor(180.0f, 1.0f, 0.0f, 0.0f);
                }
                if (a == 4) {
                    GlStateManager.clearColor(90.0f, 0.0f, 0.0f, 1.0f);
                }
                if (a == 5) {
                    GlStateManager.clearColor(-90.0f, 0.0f, 0.0f, 1.0f);
                }
                WorldRenderer worldRenderer = a4;
                WorldRenderer worldRenderer2 = a4;
                worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer2.pos(-100.0, -100.0, -100.0).tex(0.0, 0.0).color(40, 40, 40, 255).noColor();
                worldRenderer.pos(-100.0, -100.0, 100.0).tex(0.0, 16.0).color(40, 40, 40, 255).noColor();
                worldRenderer.pos(100.0, -100.0, 100.0).tex(16.0, 16.0).color(40, 40, 40, 255).noColor();
                a4.pos(100.0, -100.0, -100.0).tex(16.0, 0.0).color(40, 40, 40, 255).noColor();
                a3.<clinit>();
                GlStateManager.pushMatrix();
                n = ++a;
            }
            GlStateManager.depthMask(true);
            GlStateManager.disableNormalize();
            GlStateManager.disableTexture2D();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void renderClouds(float a, int a2) {
        int a3;
        float a4;
        float a5;
        float a6;
        RenderGlobal a7;
        RenderGlobal renderGlobal = a7;
        RenderGlobal renderGlobal2 = a7;
        renderGlobal2.class1708.method1749(true, a7.cloudTickCounter, a);
        a = 0.0f;
        GlStateManager.enableDepth();
        float a8 = (float)(renderGlobal.mc.getRenderViewEntity().lastTickPosY + (a7.mc.getRenderViewEntity().motionY - a7.mc.getRenderViewEntity().lastTickPosY) * (double)a);
        Tessellator a9 = Tessellator.getInstance();
        WorldRenderer a10 = a9.getWorldRenderer();
        float a11 = 12.0f;
        float a12 = 4.0f;
        double a13 = (float)renderGlobal2.cloudTickCounter + a;
        double a14 = (renderGlobal.mc.getRenderViewEntity().posX + (a7.mc.getRenderViewEntity().lastTickPosX - a7.mc.getRenderViewEntity().posX) * (double)a + a13 * (double)0.03f) / 12.0;
        double a15 = (renderGlobal.mc.getRenderViewEntity().entityRiderYawDelta + (a7.mc.getRenderViewEntity().posZ - a7.mc.getRenderViewEntity().entityRiderYawDelta) * (double)a) / 12.0 + (double)0.33f;
        float a16 = renderGlobal.theWorld.provider.getCloudHeight() - a8 + 0.33f;
        a16 += a7.mc.gameSettings.streamMicVolume * 128.0f;
        int a17 = MathHelper.floor_double(a14 / 2048.0);
        int a18 = MathHelper.floor_double(a15 / 2048.0);
        a14 -= (double)(a17 * 2048);
        a15 -= (double)(a18 * 2048);
        renderGlobal.renderEngine.deleteTexture(locationMoonPhasesPng);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Vec3 vec3 = renderGlobal.theWorld.getFogColor(a);
        float a19 = (float)vec3.zCoord;
        float a20 = (float)vec3.yCoord;
        float a21 = (float)vec3.xCoord;
        if (a2 != 2) {
            a6 = (a19 * 30.0f + a20 * 59.0f + a21 * 11.0f) / 100.0f;
            a5 = (a19 * 30.0f + a20 * 70.0f) / 100.0f;
            a4 = (a19 * 30.0f + a21 * 70.0f) / 100.0f;
            a19 = a6;
            a20 = a5;
            a21 = a4;
        }
        a6 = a19 * 0.9f;
        a5 = a20 * 0.9f;
        a4 = a21 * 0.9f;
        float a22 = a19 * 0.7f;
        float a23 = a20 * 0.7f;
        float a24 = a21 * 0.7f;
        float a25 = a19 * 0.8f;
        float a26 = a20 * 0.8f;
        float a27 = a21 * 0.8f;
        float a28 = 0.00390625f;
        float a29 = (float)MathHelper.floor_double(a14) * 0.00390625f;
        float a30 = (float)MathHelper.floor_double(a15) * 0.00390625f;
        double d = a14;
        float a31 = (float)(d - (double)MathHelper.floor_double(d));
        double d2 = a15;
        float a32 = (float)(d2 - (double)MathHelper.floor_double(d2));
        boolean a33 = true;
        boolean a34 = true;
        float f = 9.765625E-4f;
        GlStateManager.scale(12.0f, 1.0f, 12.0f);
        int n = a3 = 0;
        while (n < 2) {
            RenderGlobal renderGlobal3;
            if (a3 == 0) {
                GlStateManager.colorMask(false, false, false, false);
                renderGlobal3 = a7;
            } else {
                switch (a2) {
                    case 0: {
                        GlStateManager.colorMask(false, true, true, true);
                        renderGlobal3 = a7;
                        break;
                    }
                    case 1: {
                        GlStateManager.colorMask(true, false, false, true);
                        renderGlobal3 = a7;
                        break;
                    }
                    case 2: {
                        GlStateManager.colorMask(true, true, true, true);
                    }
                    default: {
                        renderGlobal3 = a7;
                    }
                }
            }
            renderGlobal3.class1708.method1751();
            n = ++a3;
        }
        if (a7.class1708.method1754()) {
            a7.class1708.method1750();
            int n2 = a3 = -3;
            while (true) {
                int n3;
                int a35;
                if (n2 <= 4) {
                    n3 = a35 = -3;
                } else {
                    a7.class1708.method1753();
                    break;
                }
                while (n3 <= 4) {
                    int a36;
                    a10.begin(7, DefaultVertexFormats.POSITION_TEX_NORMAL);
                    float a37 = a3 * 8;
                    float a38 = a35 * 8;
                    float a39 = a37 - a31;
                    float a40 = a38 - a32;
                    if (a16 > -5.0f) {
                        WorldRenderer worldRenderer = a10;
                        float f2 = a39;
                        a10.pos(a39 + 0.0f, a16 + 0.0f, a40 + 8.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a22, a23, a24, 0.8f).normal(0.0f, -1.0f, 0.0f).noColor();
                        a10.pos(f2 + 8.0f, a16 + 0.0f, a40 + 8.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a22, a23, a24, 0.8f).normal(0.0f, -1.0f, 0.0f).noColor();
                        worldRenderer.pos(f2 + 8.0f, a16 + 0.0f, a40 + 0.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a22, a23, a24, 0.8f).normal(0.0f, -1.0f, 0.0f).noColor();
                        worldRenderer.pos(a39 + 0.0f, a16 + 0.0f, a40 + 0.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a22, a23, a24, 0.8f).normal(0.0f, -1.0f, 0.0f).noColor();
                    }
                    if (a16 <= 5.0f) {
                        WorldRenderer worldRenderer = a10;
                        float f3 = a39;
                        a10.pos(a39 + 0.0f, a16 + 4.0f - 9.765625E-4f, a40 + 8.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a19, a20, a21, 0.8f).normal(0.0f, 1.0f, 0.0f).noColor();
                        a10.pos(f3 + 8.0f, a16 + 4.0f - 9.765625E-4f, a40 + 8.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a19, a20, a21, 0.8f).normal(0.0f, 1.0f, 0.0f).noColor();
                        worldRenderer.pos(f3 + 8.0f, a16 + 4.0f - 9.765625E-4f, a40 + 0.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a19, a20, a21, 0.8f).normal(0.0f, 1.0f, 0.0f).noColor();
                        worldRenderer.pos(a39 + 0.0f, a16 + 4.0f - 9.765625E-4f, a40 + 0.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a19, a20, a21, 0.8f).normal(0.0f, 1.0f, 0.0f).noColor();
                    }
                    if (a3 > -1) {
                        int n4 = a36 = 0;
                        while (n4 < 8) {
                            WorldRenderer worldRenderer = a10;
                            float f4 = a39;
                            a10.pos(a39 + (float)a36 + 0.0f, a16 + 0.0f, a40 + 8.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(-1.0f, 0.0f, 0.0f).noColor();
                            a10.pos(f4 + (float)a36 + 0.0f, a16 + 4.0f, a40 + 8.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(-1.0f, 0.0f, 0.0f).noColor();
                            worldRenderer.pos(f4 + (float)a36 + 0.0f, a16 + 4.0f, a40 + 0.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(-1.0f, 0.0f, 0.0f).noColor();
                            WorldRenderer worldRenderer2 = worldRenderer.pos(a39 + (float)a36 + 0.0f, a16 + 0.0f, a40 + 0.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f);
                            worldRenderer2.normal(-1.0f, 0.0f, 0.0f).noColor();
                            n4 = ++a36;
                        }
                    }
                    if (a3 <= 1) {
                        int n5 = a36 = 0;
                        while (n5 < 8) {
                            WorldRenderer worldRenderer = a10;
                            float f5 = a39;
                            a10.pos(a39 + (float)a36 + 1.0f - 9.765625E-4f, a16 + 0.0f, a40 + 8.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(1.0f, 0.0f, 0.0f).noColor();
                            a10.pos(f5 + (float)a36 + 1.0f - 9.765625E-4f, a16 + 4.0f, a40 + 8.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 8.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(1.0f, 0.0f, 0.0f).noColor();
                            worldRenderer.pos(f5 + (float)a36 + 1.0f - 9.765625E-4f, a16 + 4.0f, a40 + 0.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f).normal(1.0f, 0.0f, 0.0f).noColor();
                            WorldRenderer worldRenderer3 = worldRenderer.pos(a39 + (float)a36 + 1.0f - 9.765625E-4f, a16 + 0.0f, a40 + 0.0f).tex((a37 + (float)a36 + 0.5f) * 0.00390625f + a29, (a38 + 0.0f) * 0.00390625f + a30).color(a6, a5, a4, 0.8f);
                            worldRenderer3.normal(1.0f, 0.0f, 0.0f).noColor();
                            n5 = ++a36;
                        }
                    }
                    if (a35 > -1) {
                        int n6 = a36 = 0;
                        while (n6 < 8) {
                            WorldRenderer worldRenderer = a10;
                            float f6 = a39;
                            a10.pos(a39 + 0.0f, a16 + 4.0f, a40 + (float)a36 + 0.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, -1.0f).noColor();
                            a10.pos(f6 + 8.0f, a16 + 4.0f, a40 + (float)a36 + 0.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, -1.0f).noColor();
                            worldRenderer.pos(f6 + 8.0f, a16 + 0.0f, a40 + (float)a36 + 0.0f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, -1.0f).noColor();
                            WorldRenderer worldRenderer4 = worldRenderer.pos(a39 + 0.0f, a16 + 0.0f, a40 + (float)a36 + 0.0f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f);
                            worldRenderer4.normal(0.0f, 0.0f, -1.0f).noColor();
                            n6 = ++a36;
                        }
                    }
                    if (a35 <= 1) {
                        int n7 = a36 = 0;
                        while (n7 < 8) {
                            WorldRenderer worldRenderer = a10;
                            float f7 = a39;
                            a10.pos(a39 + 0.0f, a16 + 4.0f, a40 + (float)a36 + 1.0f - 9.765625E-4f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, 1.0f).noColor();
                            a10.pos(f7 + 8.0f, a16 + 4.0f, a40 + (float)a36 + 1.0f - 9.765625E-4f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, 1.0f).noColor();
                            worldRenderer.pos(f7 + 8.0f, a16 + 0.0f, a40 + (float)a36 + 1.0f - 9.765625E-4f).tex((a37 + 8.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f).normal(0.0f, 0.0f, 1.0f).noColor();
                            WorldRenderer worldRenderer5 = worldRenderer.pos(a39 + 0.0f, a16 + 0.0f, a40 + (float)a36 + 1.0f - 9.765625E-4f).tex((a37 + 0.0f) * 0.00390625f + a29, (a38 + (float)a36 + 0.5f) * 0.00390625f + a30).color(a25, a26, a27, 0.8f);
                            worldRenderer5.normal(0.0f, 0.0f, 1.0f).noColor();
                            n7 = ++a36;
                        }
                    }
                    a9.<clinit>();
                    n3 = ++a35;
                }
                n2 = ++a3;
            }
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.<clinit>();
        GlStateManager.disableFog();
    }

    /*
     * WARNING - void declaration
     */
    private void fixTerrainFrustum(double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        RenderGlobal a5;
        ClippingHelperImpl clippingHelperImpl;
        clippingHelperImpl.<clinit>();
        a5.debugFixedClippingHelper = clippingHelperImpl;
        ((ClippingHelperImpl)a5.debugFixedClippingHelper)();
        net.minecraft.util.Matrix4f a6 = new net.minecraft.util.Matrix4f(a5.debugFixedClippingHelper.projectionMatrix);
        a6.transpose();
        net.minecraft.util.Matrix4f a7 = new net.minecraft.util.Matrix4f(a5.debugFixedClippingHelper.modelviewMatrix);
        a7.transpose();
        net.minecraft.util.Matrix4f a8 = new net.minecraft.util.Matrix4f();
        net.minecraft.util.Matrix4f.mul((Matrix4f)a7, (Matrix4f)a6, (Matrix4f)a8);
        a8.invert();
        RenderGlobal renderGlobal = a5;
        renderGlobal.debugTerrainFrustumPosition.z = a4;
        renderGlobal.debugTerrainFrustumPosition.y = a3;
        renderGlobal.debugTerrainFrustumPosition.x = a2;
        renderGlobal.debugTerrainMatrix[0] = new Vector4f(-1.0f, -1.0f, -1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[1] = new Vector4f(1.0f, -1.0f, -1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[2] = new Vector4f(1.0f, 1.0f, -1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[3] = new Vector4f(-1.0f, 1.0f, -1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[4] = new Vector4f(-1.0f, -1.0f, 1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[5] = new Vector4f(1.0f, -1.0f, 1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[6] = new Vector4f(1.0f, 1.0f, 1.0f, 1.0f);
        renderGlobal.debugTerrainMatrix[7] = new Vector4f(-1.0f, 1.0f, 1.0f, 1.0f);
        boolean bl = false;
        void v2 = a;
        while (true) {
            if (v2 >= 8) break;
            net.minecraft.util.Matrix4f.transform((Matrix4f)a8, (Vector4f)a5.debugTerrainMatrix[a], (Vector4f)a5.debugTerrainMatrix[a]);
            RenderGlobal renderGlobal2 = a5;
            renderGlobal2.debugTerrainMatrix[a].x /= a5.debugTerrainMatrix[a].w;
            RenderGlobal renderGlobal3 = a5;
            renderGlobal2.debugTerrainMatrix[a].y /= renderGlobal3.debugTerrainMatrix[a].w;
            renderGlobal3.debugTerrainMatrix[a].z /= a5.debugTerrainMatrix[a].w;
            renderGlobal2.debugTerrainMatrix[++a].w = 1.0f;
            v2 = a;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void spawnParticle(int a, boolean a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        RenderGlobal a10;
        try {
            a10.spawnEntityFX(a, a2, a3, a4, a5, a6, a7, a8, a9);
            return;
        }
        catch (Throwable a11) {
            void a12;
            CrashReport a13 = CrashReport.makeCrashReport(a11, "Exception while adding particle");
            CrashReportCategory crashReportCategory = a13.makeCategory("Particle being added");
            a12.addCrashSection("ID", a);
            if (a9 != null) {
                a12.addCrashSection("Parameters", a9);
            }
            a12.addCrashSectionCallable("Position", new RenderGlobal$1(a10, a3, a4, a5));
            throw new ReportedException(a13);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void notifyLightSet(BlockPos blockPos) {
        void a;
        void v0 = a;
        int a2 = v0.getY();
        int a3 = v0.getX();
        int a4 = v0.getZ();
        this.markBlocksForUpdate(a2 - 1, a3 - 1, a4 - 1, a2 + 1, a3 + 1, a4 + 1);
    }

    private void renderSky(WorldRenderer a, float a2, boolean a3) {
        int a4;
        boolean a5 = true;
        boolean bl = true;
        a.begin(7, DefaultVertexFormats.POSITION_TEX);
        int n = a4 = -384;
        while (true) {
            int a6;
            if (n > 384) break;
            int n2 = a6 = -384;
            while (true) {
                if (n2 > 384) break;
                float a7 = a4;
                float a8 = a4 + 64;
                if (a3) {
                    a8 = a4;
                    a7 = a4 + 64;
                }
                WorldRenderer worldRenderer = a;
                a.pos(a7, a2, a6).noColor();
                worldRenderer.pos(a8, a2, a6).noColor();
                worldRenderer.pos(a8, a2, a6 + 64).noColor();
                a6 += 64;
                a.pos(a7, a2, a6).noColor();
                n2 = a6;
            }
            n = a4 += 64;
        }
    }

    public void generateSky() {
        if (OpenGlHelper.shadersSupported) {
            RenderGlobal a;
            if (ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
                ShaderLinkHelper.setNewStaticShaderLinkHelper();
            }
            ResourceLocation a2 = new ResourceLocation("shaders/post/entity_outline.json");
            try {
                a.entityOutlineShader = new ShaderGroup(a.mc.getTextureManager(), a.mc.getResourceManager(), a.mc.getFramebuffer(), a2);
                RenderGlobal renderGlobal = a;
                a.entityOutlineShader.createBindFramebuffers(a.mc.leftClickCounter, renderGlobal.mc.tempDisplayHeight);
                a.entityOutlineFramebuffer = renderGlobal.entityOutlineShader.getFramebuffer("final");
                return;
            }
            catch (IOException a3) {
                logger.warn(new StringBuilder().insert(0, "Failed to load shader: ").append(a2).toString(), (Throwable)a3);
                RenderGlobal renderGlobal = a;
                renderGlobal.entityOutlineShader = null;
                renderGlobal.entityOutlineFramebuffer = null;
                return;
            }
            catch (JsonSyntaxException a4) {
                logger.warn(new StringBuilder().insert(0, "Failed to load shader: ").append(a2).toString(), (Throwable)a4);
                RenderGlobal renderGlobal = a;
                renderGlobal.entityOutlineShader = null;
                renderGlobal.entityOutlineFramebuffer = null;
                return;
            }
        }
        a.entityOutlineShader = null;
        a.entityOutlineFramebuffer = null;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void broadcastSound(int a, BlockPos a2, int a3) {
        double a4;
        double a5;
        double a6;
        RenderGlobal a7;
        switch (a) {
            case 1013: 
            case 1018: {
                if (a7.mc.getRenderViewEntity() == null) return;
                BlockPos blockPos = a2;
                double a8 = (double)blockPos.getY() - a7.mc.getRenderViewEntity().lastTickPosX;
                double a9 = (double)blockPos.getX() - a7.mc.getRenderViewEntity().motionY;
                RenderGlobal renderGlobal = a7;
                double a10 = (double)blockPos.getZ() - renderGlobal.mc.getRenderViewEntity().posZ;
                double d = a8;
                double d2 = a9;
                double d3 = a10;
                double a11 = Math.sqrt(d * d + d2 * d2 + d3 * d3);
                RenderGlobal renderGlobal2 = a7;
                a6 = renderGlobal2.mc.getRenderViewEntity().lastTickPosX;
                a5 = renderGlobal2.mc.getRenderViewEntity().motionY;
                a4 = renderGlobal.mc.getRenderViewEntity().posZ;
                if (a11 > 0.0) {
                    a6 += a8 / a11 * 2.0;
                    a5 += a9 / a11 * 2.0;
                    a4 += a10 / a11 * 2.0;
                }
                if (a == 1013) {
                    a7.theWorld.playSound(a6, a5, a4, "mob.wither.spawn", 1.0f, 1.0f, false);
                    return;
                }
            }
            a7.theWorld.playSound(a6, a5, a4, "mob.enderdragon.end", 5.0f, 1.0f, false);
            return;
        }
    }

    public void setWorldAndLoadRenderers(WorldClient a) {
        RenderGlobal a2;
        if (a2.theWorld != null) {
            a2.theWorld.addWorldAccess(a2);
        }
        RenderGlobal renderGlobal = a2;
        RenderGlobal renderGlobal2 = a2;
        RenderGlobal renderGlobal3 = a2;
        renderGlobal3.lastViewEntityZ = Double.MIN_VALUE;
        renderGlobal3.prevRenderSortX = Double.MIN_VALUE;
        renderGlobal2.frustumUpdatePosZ = Double.MIN_VALUE;
        renderGlobal2.intValue3 = Integer.MIN_VALUE;
        renderGlobal.starGLCallList = Integer.MIN_VALUE;
        renderGlobal.renderDistanceChunks = Integer.MIN_VALUE;
        WorldClient worldClient = a;
        a2.renderManager.set(worldClient);
        a2.theWorld = worldClient;
        if (a != null) {
            RenderGlobal renderGlobal4 = a2;
            a.removeWorldAccess(renderGlobal4);
            renderGlobal4.updateDestroyBlockIcons();
        }
    }

    private void markBlocksForUpdate(int a, int a2, int a3, int a4, int a5, int a6) {
        RenderGlobal a7;
        a7.viewFrustum.markBlocksForUpdate(a, a2, a3, a4, a5, a6);
    }

    public static void generateStars() {
        logger = LogManager.getLogger();
        locationSunPng = new ResourceLocation("textures/environment/moon_phases.png");
        locationForcefieldPng = new ResourceLocation("textures/environment/sun.png");
        locationMoonPhasesPng = new ResourceLocation("textures/environment/clouds.png");
        locationEndSkyPng = new ResourceLocation("textures/environment/end_sky.png");
        locationCloudsPng = new ResourceLocation("textures/misc/forcefield.png");
        set = Collections.unmodifiableSet(new HashSet<EnumFacing>(Arrays.asList(EnumFacing.array)));
    }

    public int getFrustumUpdatePosChunkX() {
        RenderGlobal a;
        return a.frustumUpdatePosChunkX;
    }

    public void loadRenderers() {
        a.debugFixTerrainFrustum = true;
    }

    public void renderCloudsFancy(float a, int a2) {
        if (!SystemInfo.method2501()) {
            RenderGlobal a3;
            if (ReflectionUtil.class70866.method311()) {
                WorldProvider a4 = a3.mc.theWorld.provider;
                Object a5 = ReflectionUtil.method2673(a4, ReflectionUtil.class70866, new Object[0]);
                if (a5 != null) {
                    Object[] objectArray = new Object[3];
                    objectArray[0] = Float.valueOf(a);
                    objectArray[1] = a3.theWorld;
                    objectArray[2] = a3.mc;
                    ReflectionUtil.method2665(a5, ReflectionUtil.class70853, objectArray);
                    return;
                }
            }
            if (a3.mc.theWorld.provider.canRespawnHere()) {
                if (SystemInfo.method2569()) {
                    a3.renderClouds(a, a2);
                    return;
                }
                RenderGlobal renderGlobal = a3;
                RenderGlobal renderGlobal2 = a3;
                renderGlobal2.class1708.method1749(false, a3.cloudTickCounter, a);
                a = 0.0f;
                GlStateManager.enableDepth();
                float a6 = (float)(renderGlobal.mc.getRenderViewEntity().lastTickPosY + (a3.mc.getRenderViewEntity().motionY - a3.mc.getRenderViewEntity().lastTickPosY) * (double)a);
                boolean a7 = true;
                boolean a8 = true;
                Tessellator a9 = Tessellator.getInstance();
                WorldRenderer a10 = a9.getWorldRenderer();
                renderGlobal2.renderEngine.deleteTexture(locationMoonPhasesPng);
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                if (renderGlobal.class1708.method1754()) {
                    int a11;
                    float a12;
                    RenderGlobal renderGlobal3 = a3;
                    renderGlobal3.class1708.method1750();
                    Vec3 vec3 = renderGlobal3.theWorld.getFogColor(a);
                    float a13 = (float)vec3.zCoord;
                    float a14 = (float)vec3.yCoord;
                    float a15 = (float)vec3.xCoord;
                    if (a2 != 2) {
                        a12 = (a13 * 30.0f + a14 * 59.0f + a15 * 11.0f) / 100.0f;
                        float a16 = (a13 * 30.0f + a14 * 70.0f) / 100.0f;
                        float a17 = (a13 * 30.0f + a15 * 70.0f) / 100.0f;
                        a13 = a12;
                        a14 = a16;
                        a15 = a17;
                    }
                    a12 = 4.8828125E-4f;
                    RenderGlobal renderGlobal4 = a3;
                    double a16 = (float)renderGlobal4.cloudTickCounter + a;
                    RenderGlobal renderGlobal5 = a3;
                    double a18 = renderGlobal4.mc.getRenderViewEntity().posX + (renderGlobal5.mc.getRenderViewEntity().lastTickPosX - a3.mc.getRenderViewEntity().posX) * (double)a + a16 * (double)0.03f;
                    double a19 = renderGlobal5.mc.getRenderViewEntity().entityRiderYawDelta + (a3.mc.getRenderViewEntity().posZ - a3.mc.getRenderViewEntity().entityRiderYawDelta) * (double)a;
                    int a20 = MathHelper.floor_double(a18 / 2048.0);
                    int a21 = MathHelper.floor_double(a19 / 2048.0);
                    float a22 = renderGlobal4.theWorld.provider.getCloudHeight() - a6 + 0.33f;
                    a22 += a3.mc.gameSettings.streamMicVolume * 128.0f;
                    float a23 = (float)((a18 -= (double)(a20 * 2048)) * 4.8828125E-4);
                    float a24 = (float)((a19 -= (double)(a21 * 2048)) * 4.8828125E-4);
                    a10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                    int n = a11 = -256;
                    while (true) {
                        int a25;
                        if (n >= 256) break;
                        int n2 = a25 = -256;
                        while (true) {
                            if (n2 >= 256) break;
                            WorldRenderer worldRenderer = a10;
                            WorldRenderer worldRenderer2 = a10;
                            int n3 = a11;
                            worldRenderer2.pos(a11 + 0, a22, a25 + 32).tex((float)(n3 + 0) * 4.8828125E-4f + a23, (float)(a25 + 32) * 4.8828125E-4f + a24).color(a13, a14, a15, 0.8f).noColor();
                            int n4 = a11;
                            worldRenderer2.pos(n3 + 32, a22, a25 + 32).tex((float)(n4 + 32) * 4.8828125E-4f + a23, (float)(a25 + 32) * 4.8828125E-4f + a24).color(a13, a14, a15, 0.8f).noColor();
                            worldRenderer.pos(n4 + 32, a22, a25 + 0).tex((float)(a11 + 32) * 4.8828125E-4f + a23, (float)(a25 + 0) * 4.8828125E-4f + a24).color(a13, a14, a15, 0.8f).noColor();
                            WorldRenderer worldRenderer3 = worldRenderer.pos(a11 + 0, a22, a25 + 0).tex((float)(a11 + 0) * 4.8828125E-4f + a23, (float)(a25 + 0) * 4.8828125E-4f + a24);
                            worldRenderer3.color(a13, a14, a15, 0.8f).noColor();
                            n2 = a25 += 32;
                        }
                        n = a11 += 32;
                    }
                    a9.<clinit>();
                    a3.class1708.method1753();
                }
                a3.class1708.method1751();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.<clinit>();
                GlStateManager.disableFog();
            }
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        RenderGlobal a2;
        a2.<clinit>();
    }

    public boolean hasCloudFog(double a, double a2, double a3, float a4) {
        return false;
    }

    private boolean isPositionInRenderChunk(BlockPos a, RenderChunk a2) {
        BlockPos a3 = a2.getPosition();
        if (MathHelper.abs_int(a.getY() - a3.getY()) > 16) {
            return false;
        }
        if (MathHelper.abs_int(a.getX() - a3.getX()) > 16) {
            return false;
        }
        if (MathHelper.abs_int(a.getZ() - a3.getZ()) <= 16) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void drawBlockDamageTexture(Tessellator tessellator, WorldRenderer worldRenderer, Entity entity, float f) {
        void a;
        void a2;
        Entity entity2 = entity;
        double a3 = entity2.motionX + (entity.lastTickPosX - entity.motionX) * (double)f;
        void v1 = a2;
        double a4 = entity2.lastTickPosY + (v1.motionY - a2.lastTickPosY) * (double)a;
        double a5 = v1.prevPosZ + (a2.posZ - a2.prevPosZ) * (double)a;
        if (!this.damagedBlocks.isEmpty()) {
            void a6;
            RenderGlobal a7;
            void a8;
            void v2 = a8;
            RenderGlobal renderGlobal = a7;
            a7.renderEngine.deleteTexture(TextureMap.locationBlocksTexture);
            renderGlobal.postRenderDamagedBlocks();
            a8.begin(7, DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL);
            v2.putPosition(-a3, -a4, -a5);
            v2.endVertex();
            Iterator a9 = renderGlobal.damagedBlocks.values().iterator();
            while (a9.hasNext()) {
                boolean bl;
                boolean a10;
                void a11;
                DestroyBlockProgress a12 = (DestroyBlockProgress)a9.next();
                BlockPos blockPos = a12.getPosition();
                void v4 = a11;
                double a13 = (double)v4.getY() - a3;
                double a14 = (double)v4.getX() - a4;
                double a15 = (double)v4.getZ() - a5;
                Block a16 = a7.theWorld.getBlockState((BlockPos)a11).getBlock();
                if (ReflectionUtil.class70835.method311()) {
                    TileEntity a17;
                    boolean a18 = a16 instanceof BlockChest || a16 instanceof BlockEnderChest || a16 instanceof BlockSign || a16 instanceof BlockSkull;
                    if (!a18 && (a17 = a7.theWorld.getTileEntity((BlockPos)a11)) != null) {
                        a18 = ReflectionUtil.method2674(a17, ReflectionUtil.class70835, new Object[0]);
                    }
                    boolean bl2 = !a18;
                    bl = a10;
                } else {
                    bl = a10 = !(a16 instanceof BlockChest || a16 instanceof BlockEnderChest || a16 instanceof BlockSign || a16 instanceof BlockSkull);
                }
                if (!bl) continue;
                double d = a13;
                double d2 = a14;
                double d3 = a15;
                if (d * d + d2 * d2 + d3 * d3 > 1024.0) {
                    a9.remove();
                    continue;
                }
                IBlockState a19 = a7.theWorld.getBlockState((BlockPos)a11);
                if (a19.getBlock().getMaterial() == Material.clay) continue;
                int a20 = a12.getPartialBlockDamage();
                TextureAtlasSprite a21 = a7.destroyBlockIcons[a20];
                a7.mc.getBlockRendererDispatcher().renderBlockDamage(a19, (BlockPos)a11, a21, a7.theWorld);
            }
            a6.<clinit>();
            a8.putPosition(0.0, 0.0, 0.0);
            a7.renderSkyEnd();
        }
    }

    public void drawSelectionBox(EntityPlayer a, MovingObjectPosition a2, int a3, float a4) {
        if (a3 == 0 && a2.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
            RenderGlobal a5;
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.color(0.0f, 0.0f, 0.0f, 0.4f);
            GL11.glLineWidth((float)2.0f);
            GlStateManager.enableRescaleNormal();
            GlStateManager.depthMask(false);
            float a6 = 0.002f;
            BlockPos a7 = a2.getBlockPos();
            Block a8 = a5.theWorld.getBlockState(a7).getBlock();
            if (a8.getMaterial() != Material.clay && a5.theWorld.getWorldBorder().contains(a7)) {
                Block block = a8;
                block.setBlockBoundsBasedOnState(a5.theWorld, a7);
                double a9 = a.prevCameraPitch + (a.movedDistance - a.prevCameraPitch) * (double)a4;
                EntityPlayer entityPlayer = a;
                double a10 = a.attributeMap + (entityPlayer.renderOffsetY - a.attributeMap) * (double)a4;
                reference var12_10 = entityPlayer.foodStats + (a.limbSwingAmount - a.foodStats) * (double)a4;
                RenderGlobal.drawSelectionBoundingBox(block.getSelectedBoundingBox(a5.theWorld, a7).offset(0.002f, 0.002f, 0.002f).expand(-a9, -a10, (double)(-var12_10)));
            }
            GlStateManager.depthMask(true);
            GlStateManager.disableNormalize();
            GlStateManager.<clinit>();
        }
    }

    private void stopChunkUpdates() {
        RenderGlobal a;
        Tessellator a2 = Tessellator.getInstance();
        WorldRenderer a3 = a2.getWorldRenderer();
        if (a.starVBO != null) {
            a.starVBO.bindBuffer();
        }
        if (a.countEntitiesRendered >= 0) {
            GLAllocation.deleteDisplayLists(a.countEntitiesRendered);
            a.countEntitiesRendered = -1;
        }
        if (a.vboEnabled) {
            WorldRenderer worldRenderer = a3;
            RenderGlobal renderGlobal = a;
            RenderGlobal renderGlobal2 = a;
            a.starVBO = new VertexBuffer(a.vertexBufferFormat);
            renderGlobal.renderStars(a3);
            worldRenderer.nextVertexFormatIndex();
            worldRenderer.method161();
            renderGlobal.starVBO.bufferData(a3.getByteBuffer());
            return;
        }
        a.countEntitiesRendered = GLAllocation.generateDisplayLists(1);
        GlStateManager.disableRescaleNormal();
        GL11.glNewList((int)a.countEntitiesRendered, (int)4864);
        a.renderStars(a3);
        a2.<clinit>();
        GL11.glEndList();
        GlStateManager.pushMatrix();
    }

    public void updateClouds() {
        RenderGlobal a;
        a.class1708.method1755();
    }

    private void renderSkyEnd() {
        GlStateManager.enableTexture2D();
        GlStateManager.doPolygonOffset(0.0f, 0.0f);
        GlStateManager.loadIdentity();
        GlStateManager.disableTexture2D();
        GlStateManager.depthMask(true);
        GlStateManager.pushMatrix();
    }

    public int getGlSkyList2() {
        RenderGlobal a;
        return a.glSkyList2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void updateTileEntities(Collection a, Collection a2) {
        RenderGlobal a3;
        RenderGlobal renderGlobal = a3;
        Set a4 = renderGlobal.set2;
        Set set = renderGlobal.set2;
        synchronized (set) {
            a3.set2.removeAll(a);
            a3.set2.addAll(a2);
            return;
        }
    }

    public String getDebugInfoRenders() {
        RenderGlobal a;
        RenderGlobal renderGlobal = a;
        return new StringBuilder().insert(0, "E: ").append(a.frustumUpdatePosChunkX).append("/").append(a.countEntitiesTotal).append(", B: ").append(a.countEntitiesHidden).append(", I: ").append(renderGlobal.countEntitiesTotal - renderGlobal.countEntitiesHidden - a.frustumUpdatePosChunkX).append(", ").append(SystemInfo.method2543()).toString();
    }

    private void spawnParticle(EnumParticleTypes a, double a2, double a3, double a4, double a5, double a6, double a7, int ... a8) {
        RenderGlobal a9;
        a9.spawnParticle(a.getArgumentCount(), a.hasArguments(), a2, a3, a4, a5, a6, a7, a8);
    }

    private void preRenderDamagedBlocks() {
        RenderGlobal a;
        Tessellator a2 = Tessellator.getInstance();
        WorldRenderer a3 = a2.getWorldRenderer();
        if (a.sky2VBO != null) {
            a.sky2VBO.bindBuffer();
        }
        if (a.glSkyList >= 0) {
            GLAllocation.deleteDisplayLists(a.glSkyList);
            a.glSkyList = -1;
        }
        if (a.vboEnabled) {
            WorldRenderer worldRenderer = a3;
            RenderGlobal renderGlobal = a;
            RenderGlobal renderGlobal2 = a;
            a.sky2VBO = new VertexBuffer(a.vertexBufferFormat);
            renderGlobal.renderSky(a3, -16.0f, true);
            worldRenderer.nextVertexFormatIndex();
            worldRenderer.method161();
            renderGlobal.sky2VBO.bufferData(a3.getByteBuffer());
            return;
        }
        a.glSkyList = GLAllocation.generateDisplayLists(1);
        GL11.glNewList((int)a.glSkyList, (int)4864);
        a.renderSky(a3, -16.0f, true);
        a2.<clinit>();
        GL11.glEndList();
    }

    @Override
    public void playSoundToNearExcept(EntityPlayer a, String a2, double a3, double a4, double a5, float a6, float a7) {
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    @Override
    public void playAuxSFX(EntityPlayer a, int a2, BlockPos a3, int a4) {
        RenderGlobal a5;
        Random a6 = a5.theWorld.rand;
        switch (a2) {
            case 1000: {
                a5.theWorld.playSoundAtPos(a3, "random.click", 1.0f, 1.0f, false);
                return;
            }
            case 1001: {
                a5.theWorld.playSoundAtPos(a3, "random.click", 1.0f, 1.2f, false);
                return;
            }
            case 1002: {
                a5.theWorld.playSoundAtPos(a3, "random.bow", 1.0f, 1.2f, false);
                return;
            }
            case 1003: {
                a5.theWorld.playSoundAtPos(a3, "random.door_open", 1.0f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                return;
            }
            case 1004: {
                a5.theWorld.playSoundAtPos(a3, "random.fizz", 0.5f, 2.6f + (a6.nextFloat() - a6.nextFloat()) * 0.8f, false);
                return;
            }
            case 1005: {
                RenderGlobal renderGlobal = a5;
                if (Item.getItemById(a4) instanceof ItemRecord) {
                    renderGlobal.theWorld.playRecord(a3, "records." + ((ItemRecord)Item.getItemById((int)a4)).recordName);
                    return;
                }
                renderGlobal.theWorld.playRecord(a3, null);
                return;
            }
            case 1006: {
                a5.theWorld.playSoundAtPos(a3, "random.door_close", 1.0f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                return;
            }
            case 1007: {
                a5.theWorld.playSoundAtPos(a3, "mob.ghast.charge", 10.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1008: {
                a5.theWorld.playSoundAtPos(a3, "mob.ghast.fireball", 10.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1009: {
                a5.theWorld.playSoundAtPos(a3, "mob.ghast.fireball", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1010: {
                a5.theWorld.playSoundAtPos(a3, "mob.zombie.wood", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1011: {
                a5.theWorld.playSoundAtPos(a3, "mob.zombie.metal", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1012: {
                a5.theWorld.playSoundAtPos(a3, "mob.zombie.woodbreak", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1014: {
                a5.theWorld.playSoundAtPos(a3, "mob.wither.shoot", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1015: {
                a5.theWorld.playSoundAtPos(a3, "mob.bat.takeoff", 0.05f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1016: {
                a5.theWorld.playSoundAtPos(a3, "mob.zombie.infect", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1017: {
                a5.theWorld.playSoundAtPos(a3, "mob.zombie.unfect", 2.0f, (a6.nextFloat() - a6.nextFloat()) * 0.2f + 1.0f, false);
                return;
            }
            case 1020: {
                a5.theWorld.playSoundAtPos(a3, "random.anvil_break", 1.0f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                return;
            }
            case 1021: {
                a5.theWorld.playSoundAtPos(a3, "random.anvil_use", 1.0f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                return;
            }
            case 1022: {
                a5.theWorld.playSoundAtPos(a3, "random.anvil_land", 0.3f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                return;
            }
            case 2000: {
                int a7;
                int a8 = a4 % 3 - 1;
                int a9 = a4 / 3 % 3 - 1;
                BlockPos blockPos = a3;
                double a10 = (double)blockPos.getY() + (double)a8 * 0.6 + 0.5;
                double a11 = (double)blockPos.getX() + 0.5;
                double a12 = (double)blockPos.getZ() + (double)a9 * 0.6 + 0.5;
                int n = a7 = 0;
                while (true) {
                    if (n >= 10) {
                        return;
                    }
                    double a13 = a6.nextDouble() * 0.2 + 0.01;
                    double a14 = a10 + (double)a8 * 0.01 + (a6.nextDouble() - 0.5) * (double)a9 * 0.5;
                    double a15 = a11 + (a6.nextDouble() - 0.5) * 0.5;
                    double a16 = a12 + (double)a9 * 0.01 + (a6.nextDouble() - 0.5) * (double)a8 * 0.5;
                    double a17 = (double)a8 * a13 + a6.nextGaussian() * 0.01;
                    double a18 = -0.03 + a6.nextGaussian() * 0.01;
                    double a19 = (double)a9 * a13 + a6.nextGaussian() * 0.01;
                    a5.spawnParticle(EnumParticleTypes.SLIME, a14, a15, a16, a17, a18, a19, new int[0]);
                    n = ++a7;
                }
            }
            case 2001: {
                Block a20 = Block.getBlockById(a4 & 0xFFF);
                if (a20.getMaterial() != Material.clay) {
                    a5.mc.getSoundHandler().stopSound(new PositionedSoundRecord(new ResourceLocation(a20.soundTypeCloth.getBreakSound()), (a20.soundTypeCloth.getVolume() + 1.0f) / 2.0f, a20.soundTypeCloth.getFrequency() * 0.8f, (float)a3.getY() + 0.5f, (float)a3.getX() + 0.5f, (float)a3.getZ() + 0.5f));
                }
                a5.mc.effectRenderer.addBlockDestroyEffects(a3, a20.getStateById(a4 >> 12 & 0xFF));
                return;
            }
            case 2002: {
                int a21;
                int a22;
                BlockPos blockPos = a3;
                double a23 = blockPos.getY();
                double a24 = blockPos.getX();
                double a25 = blockPos.getZ();
                int n = a22 = 0;
                while (n < 8) {
                    int[] nArray = new int[2];
                    nArray[0] = Item.getIdFromItem(Items.potionitem);
                    nArray[1] = a4;
                    a5.spawnParticle(EnumParticleTypes.WATER_WAKE, a23, a24, a25, a6.nextGaussian() * 0.15, a6.nextDouble() * 0.2, a6.nextGaussian() * 0.15, nArray);
                    n = ++a22;
                }
                a22 = Items.potionitem.getColorFromDamage(a4);
                float a26 = (float)(a22 >> 16 & 0xFF) / 255.0f;
                float a27 = (float)(a22 >> 8 & 0xFF) / 255.0f;
                float a28 = (float)(a22 >> 0 & 0xFF) / 255.0f;
                EnumParticleTypes a29 = EnumParticleTypes.SNOW_SHOVEL;
                if (Items.potionitem.isSplash(a4)) {
                    a29 = EnumParticleTypes.HEART;
                }
                int n2 = a21 = 0;
                while (true) {
                    if (n2 >= 100) {
                        a5.theWorld.playSoundAtPos(a3, "game.potion.smash", 1.0f, a5.theWorld.rand.nextFloat() * 0.1f + 0.9f, false);
                        return;
                    }
                    Random random = a6;
                    double a30 = random.nextDouble() * 4.0;
                    double a31 = random.nextDouble() * Math.PI * 2.0;
                    double a32 = Math.cos(a31) * a30;
                    double a33 = 0.01 + a6.nextDouble() * 0.5;
                    double a34 = Math.sin(a31) * a30;
                    EntityFX a35 = a5.spawnEntityFX(a29.getArgumentCount(), a29.hasArguments(), a23 + a32 * 0.1, a24 + 0.3, a25 + a34 * 0.1, a32, a33, a34, new int[0]);
                    if (a35 != null) {
                        void a36;
                        float f = 0.75f + a6.nextFloat() * 0.25f;
                        EntityFX entityFX = a35;
                        entityFX.setRBGColorF(a26 * a36, a27 * a36, a28 * a36);
                        entityFX.multiplyVelocity((float)a30);
                    }
                    n2 = ++a21;
                }
            }
            case 2003: {
                int a37;
                BlockPos blockPos = a3;
                double a38 = (double)blockPos.getY() + 0.5;
                double a39 = blockPos.getX();
                double a40 = (double)blockPos.getZ() + 0.5;
                int n = a37 = 0;
                while (n < 8) {
                    int[] nArray = new int[1];
                    nArray[0] = Item.getIdFromItem(Items.clay_ball);
                    a5.spawnParticle(EnumParticleTypes.WATER_WAKE, a38, a39, a40, a6.nextGaussian() * 0.15, a6.nextDouble() * 0.2, a6.nextGaussian() * 0.15, nArray);
                    n = ++a37;
                }
                double d = a = 0.0;
                while (true) {
                    if (!(d < Math.PI * 2)) {
                        return;
                    }
                    RenderGlobal renderGlobal = a5;
                    renderGlobal.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, a38 + Math.cos(a) * 5.0, a39 - 0.4, a40 + Math.sin(a) * 5.0, Math.cos(a) * -5.0, 0.0, Math.sin(a) * -5.0, new int[0]);
                    renderGlobal.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, a38 + Math.cos(a) * 5.0, a39 - 0.4, a40 + Math.sin(a) * 5.0, Math.cos(a) * -7.0, 0.0, Math.sin(a) * -7.0, new int[0]);
                    d = a + 0.15707963267948966;
                }
            }
            case 2004: {
                int a41;
                int n = a41 = 0;
                while (true) {
                    if (n >= 20) {
                        return;
                    }
                    BlockPos blockPos = a3;
                    double a42 = (double)blockPos.getY() + 0.5 + ((double)a5.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    double a43 = (double)blockPos.getX() + 0.5 + ((double)a5.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    RenderGlobal renderGlobal = a5;
                    double a44 = (double)blockPos.getZ() + 0.5 + ((double)renderGlobal.theWorld.rand.nextFloat() - 0.5) * 2.0;
                    a5.theWorld.spawnParticle(EnumParticleTypes.SLIME, a42, a43, a44, 0.0, 0.0, 0.0, new int[0]);
                    renderGlobal.theWorld.spawnParticle(EnumParticleTypes.BLOCK_DUST, a42, a43, a44, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a41;
                }
            }
            case 2005: {
                ItemDye.spawnBonemealParticles(a5.theWorld, a3, a4);
                return;
            }
        }
    }

    @Override
    public void playRecord(String a, BlockPos a2) {
        RenderGlobal a3;
        ISound a4 = (ISound)a3.mapSoundPositions.get(a2);
        if (a4 != null) {
            RenderGlobal renderGlobal = a3;
            renderGlobal.mc.getSoundHandler().playSound(a4);
            renderGlobal.mapSoundPositions.remove(a2);
        }
        if (a != null) {
            ItemRecord a5 = ItemRecord.getRecord(a);
            if (a5 != null) {
                a3.mc.ingameGUI.setRecordPlayingMessage(a5.getRecordNameLocal());
            }
            ResourceLocation a6 = null;
            if (ReflectionUtil.class70818.method311() && a5 != null) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a;
                a6 = (ResourceLocation)ReflectionUtil.method2673(a5, ReflectionUtil.class70818, objectArray);
            }
            if (a6 == null) {
                a6 = new ResourceLocation(a);
            }
            PositionedSoundRecord a7 = PositionedSoundRecord.create(a6, a2.getY(), a2.getX(), a2.getZ());
            a3.mapSoundPositions.put(a2, a7);
            a3.mc.getSoundHandler().stopSound(a7);
        }
    }

    @Override
    public void onEntityAdded(Entity a) {
    }

    private void cleanupDamagedBlocks(Iterator a) {
        while (a.hasNext()) {
            RenderGlobal a2;
            int a3 = ((DestroyBlockProgress)a.next()).getCreationCloudUpdateTick();
            if (a2.cloudTickCounter - a3 <= 400) continue;
            a.remove();
        }
    }

    private void postRenderDamagedBlocks() {
        GlStateManager.tryBlendFuncSeparate(774, 768, 1, 0);
        GlStateManager.enableFog();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 0.5f);
        GlStateManager.doPolygonOffset(-3.0f, -3.0f);
        GlStateManager.pushAttrib();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.disableTexture2D();
        GlStateManager.disableRescaleNormal();
    }

    /*
     * Enabled aggressive block sorting
     */
    private void renderBlockLayer(EnumWorldBlockLayer a) {
        RenderGlobal a2;
        a2.mc.entityRenderer.updateFovModifierHand();
        if (OpenGlHelper.areShadersSupported()) {
            GL11.glEnableClientState((int)32884);
            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB);
            GL11.glEnableClientState((int)32888);
            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
            GL11.glEnableClientState((int)32888);
            OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB);
            GL11.glEnableClientState((int)32886);
        }
        a2.renderContainer.renderChunkLayer(a);
        if (OpenGlHelper.areShadersSupported()) {
            for (VertexFormatElement vertexFormatElement : DefaultVertexFormats.OLDMODEL_POSITION_TEX_NORMAL.getElements()) {
                VertexFormatElement$EnumUsage a3 = vertexFormatElement.getUsage();
                int a4 = vertexFormatElement.getElementCount();
                switch (PropertyUtils$1.$SwitchMap$org$yaml$snakeyaml$introspector$BeanAccess[a3.ordinal()]) {
                    case 1: {
                        GL11.glDisableClientState((int)32884);
                        break;
                    }
                    case 2: {
                        OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB + a4);
                        GL11.glDisableClientState((int)32888);
                        OpenGlHelper.glDeleteBuffers(OpenGlHelper.GL_OPERAND2_RGB);
                        break;
                    }
                    case 3: {
                        GL11.glDisableClientState((int)32886);
                        GlStateManager.disableBlend();
                        break;
                    }
                }
            }
        }
        a2.mc.entityRenderer.activateNextShader();
    }

    public int method3267() {
        RenderGlobal a;
        return a.viewFrustum.renderChunks.length;
    }

    public void deleteAllDisplayLists() {
        RenderGlobal a;
        RenderGlobal renderGlobal = a;
        ++renderGlobal.cloudTickCounter;
        if (renderGlobal.cloudTickCounter % 20 == 0) {
            RenderGlobal renderGlobal2 = a;
            renderGlobal2.cleanupDamagedBlocks(renderGlobal2.damagedBlocks.values().iterator());
        }
    }

    public void renderWorldBorder(Entity a, float a2) {
        RenderGlobal a3;
        Tessellator a4 = Tessellator.getInstance();
        WorldRenderer a5 = a4.getWorldRenderer();
        RenderGlobal renderGlobal = a3;
        WorldBorder a6 = renderGlobal.theWorld.getWorldBorder();
        double a7 = renderGlobal.mc.gameSettings.intValue10 * 16;
        if (a.lastTickPosX >= a6.getCenterZ() - a7 || a.lastTickPosX <= a6.getTargetSize() + a7 || a.posZ >= a6.minZ() - a7 || a.posZ <= a6.minX() + a7) {
            float a8;
            double a9;
            double a10;
            float a11;
            double a12 = 1.0 - a6.getClosestDistance(a) / a7;
            a12 = Math.pow(a12, 4.0);
            Entity entity = a;
            double a13 = entity.motionX + (a.lastTickPosX - a.motionX) * (double)a2;
            Entity entity2 = a;
            double a14 = entity.lastTickPosY + (entity2.motionY - a.lastTickPosY) * (double)a2;
            double a15 = entity2.prevPosZ + (a.posZ - a.prevPosZ) * (double)a2;
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
            a3.renderEngine.deleteTexture(locationCloudsPng);
            GlStateManager.depthMask(false);
            GlStateManager.disableRescaleNormal();
            int a16 = a6.getStatus().getID();
            float a17 = (float)(a16 >> 16 & 0xFF) / 255.0f;
            float a18 = (float)(a16 >> 8 & 0xFF) / 255.0f;
            float a19 = (float)(a16 & 0xFF) / 255.0f;
            GlStateManager.color(a17, a18, a19, (float)a12);
            GlStateManager.doPolygonOffset(-3.0f, -3.0f);
            GlStateManager.pushAttrib();
            GlStateManager.alphaFunc(516, 0.1f);
            GlStateManager.disableTexture2D();
            GlStateManager.enableDepth();
            float a20 = (float)(Minecraft.getSystemTime() % 3000L) / 3000.0f;
            float a21 = 0.0f;
            float a22 = 0.0f;
            float f = 128.0f;
            WorldRenderer worldRenderer = a5;
            worldRenderer.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            worldRenderer.putPosition(-a13, -a14, -a15);
            double a23 = Math.max((double)MathHelper.floor_double(a15 - a7), a6.minX());
            double a24 = Math.min((double)MathHelper.ceiling_double_int(a15 + a7), a6.minZ());
            if (a13 > a6.getCenterZ() - a7) {
                a11 = 0.0f;
                double d = a10 = a23;
                while (d < a24) {
                    a9 = Math.min(1.0, a24 - a10);
                    float f2 = (float)a9 * 0.5f;
                    WorldRenderer worldRenderer2 = a5;
                    WorldBorder worldBorder = a6;
                    a5.pos(a6.getCenterZ(), 256.0, a10).tex(a20 + a11, a20 + 0.0f).noColor();
                    a5.pos(worldBorder.getCenterZ(), 256.0, a10 + a9).tex(a20 + a8 + a11, a20 + 0.0f).noColor();
                    worldRenderer2.pos(worldBorder.getCenterZ(), 0.0, a10 + a9).tex(a20 + a8 + a11, a20 + 128.0f).noColor();
                    worldRenderer2.pos(a6.getCenterZ(), 0.0, a10).tex(a20 + a11, a20 + 128.0f).noColor();
                    a11 += 0.5f;
                    d = a10 += 1.0;
                }
            }
            if (a13 < a6.getTargetSize() + a7) {
                a11 = 0.0f;
                double d = a10 = a23;
                while (d < a24) {
                    a9 = Math.min(1.0, a24 - a10);
                    a8 = (float)a9 * 0.5f;
                    WorldRenderer worldRenderer3 = a5;
                    WorldBorder worldBorder = a6;
                    a5.pos(a6.getTargetSize(), 256.0, a10).tex(a20 + a11, a20 + 0.0f).noColor();
                    a5.pos(worldBorder.getTargetSize(), 256.0, a10 + a9).tex(a20 + a8 + a11, a20 + 0.0f).noColor();
                    worldRenderer3.pos(worldBorder.getTargetSize(), 0.0, a10 + a9).tex(a20 + a8 + a11, a20 + 128.0f).noColor();
                    worldRenderer3.pos(a6.getTargetSize(), 0.0, a10).tex(a20 + a11, a20 + 128.0f).noColor();
                    a11 += 0.5f;
                    d = a10 += 1.0;
                }
            }
            a23 = Math.max((double)MathHelper.floor_double(a13 - a7), a6.getTargetSize());
            a24 = Math.min((double)MathHelper.ceiling_double_int(a13 + a7), a6.getCenterZ());
            if (a15 > a6.minZ() - a7) {
                a11 = 0.0f;
                double d = a10 = a23;
                while (d < a24) {
                    a9 = Math.min(1.0, a24 - a10);
                    a8 = (float)a9 * 0.5f;
                    double d2 = a10;
                    WorldRenderer worldRenderer4 = a5;
                    double d3 = a10;
                    a5.pos(d3, 256.0, a6.minZ()).tex(a20 + a11, a20 + 0.0f).noColor();
                    worldRenderer4.pos(d3 + a9, 256.0, a6.minZ()).tex(a20 + a8 + a11, a20 + 0.0f).noColor();
                    worldRenderer4.pos(a10 + a9, 0.0, a6.minZ()).tex(a20 + a8 + a11, a20 + 128.0f).noColor();
                    a5.pos(d2, 0.0, a6.minZ()).tex(a20 + a11, a20 + 128.0f).noColor();
                    a10 = d2 + 1.0;
                    a11 += 0.5f;
                    d = a10;
                }
            }
            if (a15 < a6.minX() + a7) {
                a11 = 0.0f;
                double d = a10 = a23;
                while (d < a24) {
                    a9 = Math.min(1.0, a24 - a10);
                    a8 = (float)a9 * 0.5f;
                    double d4 = a10;
                    WorldRenderer worldRenderer5 = a5;
                    double d5 = a10;
                    a5.pos(d5, 256.0, a6.minX()).tex(a20 + a11, a20 + 0.0f).noColor();
                    worldRenderer5.pos(d5 + a9, 256.0, a6.minX()).tex(a20 + a8 + a11, a20 + 0.0f).noColor();
                    worldRenderer5.pos(a10 + a9, 0.0, a6.minX()).tex(a20 + a8 + a11, a20 + 128.0f).noColor();
                    a5.pos(d4, 0.0, a6.minX()).tex(a20 + a11, a20 + 128.0f).noColor();
                    a10 = d4 + 1.0;
                    a11 += 0.5f;
                    d = a10;
                }
            }
            a4.<clinit>();
            a5.putPosition(0.0, 0.0, 0.0);
            GlStateManager.disableFog();
            GlStateManager.enableTexture2D();
            GlStateManager.doPolygonOffset(0.0f, 0.0f);
            GlStateManager.loadIdentity();
            GlStateManager.disableTexture2D();
            GlStateManager.<clinit>();
            GlStateManager.pushMatrix();
            GlStateManager.depthMask(true);
        }
    }

    @Override
    public void sendBlockBreakProgress(int a, BlockPos a2, int a3) {
        RenderGlobal a4;
        if (a3 >= 0) {
            if (a3 < 10) {
                DestroyBlockProgress a5 = (DestroyBlockProgress)a4.damagedBlocks.get(a);
                if (a5 == null || a5.getPosition().getY() != a2.getY() || a5.getPosition().getX() != a2.getX() || a5.getPosition().getZ() != a2.getZ()) {
                    a5 = new DestroyBlockProgress(a, a2);
                    a4.damagedBlocks.put(a, a5);
                }
                a5.setCloudUpdateTick(a3);
                a5.setPartialBlockDamage(a4.cloudTickCounter);
                return;
            }
        }
        a4.damagedBlocks.remove(a);
    }

    public void setupTerrain(Entity a, double a2, ICamera a3, int a4, boolean a5) {
        EnumFacing[] a6;
        Collection<RenderGlobal$ContainerLocalRenderInformation> a7;
        Object a8;
        RenderGlobal a9;
        block28: {
            block27: {
                if (a9.mc.gameSettings.intValue10 != a9.renderEntitiesStartupCounter) {
                    a9.updateDestroyBlockIcons();
                }
                a9.theWorld.theProfiler.endStartSection("camera");
                Entity entity = a;
                double a10 = entity.lastTickPosX - a9.lastViewEntityZ;
                double a11 = a.motionY - a9.prevRenderSortX;
                double a12 = entity.posZ - a9.frustumUpdatePosZ;
                if (a9.intValue3 != a.fireResistance || a9.starGLCallList != a.serverPosX || a9.renderDistanceChunks != a.chunkCoordX) break block27;
                double d = a10;
                double d2 = a11;
                double d3 = a12;
                if (!(d * d + d2 * d2 + d3 * d3 > 16.0)) break block28;
            }
            RenderGlobal renderGlobal = a9;
            Entity entity = a;
            RenderGlobal renderGlobal2 = a9;
            Entity entity2 = a;
            a9.lastViewEntityZ = entity2.lastTickPosX;
            renderGlobal2.prevRenderSortX = entity2.motionY;
            renderGlobal2.frustumUpdatePosZ = a.posZ;
            a9.intValue3 = entity.fireResistance;
            renderGlobal.starGLCallList = entity.serverPosX;
            renderGlobal.renderDistanceChunks = a.chunkCoordX;
            a9.viewFrustum.updateChunkPositions(a.lastTickPosX, a.posZ);
        }
        RenderGlobal renderGlobal = a9;
        Entity entity = a;
        RenderGlobal renderGlobal3 = a9;
        renderGlobal3.theWorld.theProfiler.startSection("renderlistcamera");
        double a13 = a.motionX + (a.lastTickPosX - a.motionX) * a2;
        double a14 = entity.lastTickPosY + (a.motionY - a.lastTickPosY) * a2;
        double a15 = entity.prevPosZ + (a.posZ - a.prevPosZ) * a2;
        renderGlobal3.renderContainer.initialize(a13, a14, a15);
        renderGlobal.theWorld.theProfiler.startSection("cull");
        if (renderGlobal.debugFixedClippingHelper != null) {
            a8 = new Frustum(a9.debugFixedClippingHelper);
            ((Frustum)a8).setPosition(a9.debugTerrainFrustumPosition.z, a9.debugTerrainFrustumPosition.y, a9.debugTerrainFrustumPosition.x);
            a3 = a8;
        }
        RenderGlobal renderGlobal4 = a9;
        renderGlobal4.mc.mcProfiler.startSection("culling");
        a8 = new BlockPos(a13, a14 + (double)a.getEyeHeight(), a15);
        RenderChunk a16 = renderGlobal4.viewFrustum.getRenderChunk((BlockPos)a8);
        BlockPos a17 = new BlockPos(MathHelper.floor_double(a13 / 16.0) * 16, MathHelper.floor_double(a14 / 16.0) * 16, MathHelper.floor_double(a15 / 16.0) * 16);
        renderGlobal4.debugFixTerrainFrustum = renderGlobal4.debugFixTerrainFrustum || !a9.chunksToUpdate.isEmpty() || a.lastTickPosX != a9.frustumUpdatePosY || a.motionY != a9.lastViewEntityY || a.posZ != a9.lastViewEntityX || (double)a.stepHeight != a9.lastViewEntityYaw || (double)a.prevDistanceWalkedModified != a9.lastViewEntityPitch;
        Entity entity3 = a;
        RenderGlobal renderGlobal5 = a9;
        renderGlobal5.frustumUpdatePosY = a.lastTickPosX;
        renderGlobal5.lastViewEntityY = a.motionY;
        a9.lastViewEntityX = entity3.posZ;
        a9.lastViewEntityYaw = entity3.stepHeight;
        a9.lastViewEntityPitch = a.prevDistanceWalkedModified;
        boolean a18 = a9.debugFixedClippingHelper != null;
        Class1305.class4712.method244();
        if (!a18 && a9.debugFixTerrainFrustum) {
            EnumFacing a19;
            RenderChunk a20;
            Object a21;
            int a22;
            RenderGlobal renderGlobal6 = a9;
            renderGlobal6.debugFixTerrainFrustum = false;
            renderGlobal6.list2.clear();
            renderGlobal6.list.clear();
            renderGlobal6.renderInfos.clear();
            renderGlobal6.deque.clear();
            a7 = renderGlobal6.deque;
            boolean a23 = renderGlobal6.mc.isRunningOnMac;
            if (a16 != null) {
                a22 = 0;
                RenderGlobal$ContainerLocalRenderInformation a24 = new RenderGlobal$ContainerLocalRenderInformation(a9, a16, null, 0, null);
                a21 = set;
                if (a21.size() == 1) {
                    a20 = a9.getViewVector(a, a2);
                    a19 = EnumFacing.getFacingFromVector(((Vector3f)a20).x, ((Vector3f)a20).y, ((Vector3f)a20).z).rotateX();
                    a21.remove(a19);
                }
                if (a21.isEmpty()) {
                    a22 = 1;
                }
                if (a22 != 0 && !a5) {
                    a9.list2.add(a24);
                } else {
                    if (a5 && a9.theWorld.getBlockState((BlockPos)a8).getBlock().requiresUpdates()) {
                        a23 = false;
                    }
                    a16.setFrameIndex(a4);
                    a7.add(a24);
                }
            } else {
                int a25;
                a22 = ((Vec3i)a8).getX() > 0 ? 248 : 8;
                int n = a25 = -a9.renderEntitiesStartupCounter;
                while (n <= a9.renderEntitiesStartupCounter) {
                    int n2 = -a9.renderEntitiesStartupCounter;
                    while (n2 <= a9.renderEntitiesStartupCounter) {
                        int a26;
                        a20 = a9.viewFrustum.getRenderChunk(new BlockPos((a25 << 4) + 8, a22, (a26 << 4) + 8));
                        if (a20 != null && a3.isBoundingBoxInFrustum(a20.boundingBox)) {
                            a20.setFrameIndex(a4);
                            a7.add(new RenderGlobal$ContainerLocalRenderInformation(a9, a20, null, 0, null));
                        }
                        n2 = ++a26;
                    }
                    n = ++a25;
                }
            }
            a6 = EnumFacing.array;
            int a27 = EnumFacing.array.length;
            while (!a7.isEmpty()) {
                int a28;
                a21 = (RenderGlobal$ContainerLocalRenderInformation)a7.poll();
                a20 = ((RenderGlobal$ContainerLocalRenderInformation)a21).renderChunk;
                a19 = ((RenderGlobal$ContainerLocalRenderInformation)a21).facing;
                RenderChunk renderChunk = a20;
                BlockPos a29 = renderChunk.getPosition();
                if (!renderChunk.compiledChunk.isEmpty() || a20.isNeedsUpdate()) {
                    a9.list2.add(a21);
                }
                if (Class609.method2191(a9.theWorld.getChunkFromBlockCoords(a29))) {
                    a9.list.add(a21);
                }
                if (a20.getCompiledChunk().getTileEntities().size() > 0) {
                    a9.renderInfos.add(a21);
                }
                int n = a28 = 0;
                while (n < a27) {
                    RenderChunk a30;
                    EnumFacing a31 = a6[a28];
                    if (!(a23 && ((RenderGlobal$ContainerLocalRenderInformation)a21).setFacing.contains(a31.rotateX()) || a23 && a19 != null && !a20.getCompiledChunk().isVisible(a19.rotateX(), a31) || (a30 = a9.getRenderChunkOffset((BlockPos)a8, a20, a31)) == null || !a30.setFrameIndex(a4) || !a3.isBoundingBoxInFrustum(a30.boundingBox))) {
                        RenderGlobal$ContainerLocalRenderInformation a32 = new RenderGlobal$ContainerLocalRenderInformation(a9, a30, a31, ((RenderGlobal$ContainerLocalRenderInformation)a21).counter + 1, null);
                        a32.setFacing.addAll(((RenderGlobal$ContainerLocalRenderInformation)a21).setFacing);
                        a32.setFacing.add(a31);
                        a7.add(a32);
                    }
                    n = ++a28;
                }
            }
        }
        if (a9.displayListEntitiesDirty) {
            a9.fixTerrainFrustum(a13, a14, a15);
            a9.displayListEntitiesDirty = false;
        }
        Class1305.class4712.method245();
        RenderGlobal renderGlobal7 = a9;
        renderGlobal7.renderDispatcher();
        a7 = renderGlobal7.chunksToUpdate;
        renderGlobal7.chunksToUpdate = Sets.newLinkedHashSet();
        Iterator a33 = renderGlobal7.list2.iterator();
        Class1305.class4715.method244();
        while (a33.hasNext()) {
            a6 = (EnumFacing[])a33.next();
            RenderChunk a34 = a6.renderChunk;
            if (!a34.isNeedsUpdate() && !a7.contains(a34)) continue;
            a9.debugFixTerrainFrustum = true;
            if (a9.isPositionInRenderChunk(a17, a6.renderChunk)) {
                RenderGlobal renderGlobal8 = a9;
                if (!SystemInfo.method2615()) {
                    renderGlobal8.set3.add(a34);
                    continue;
                }
                renderGlobal8.mc.mcProfiler.endStartSection("build near");
                a9.renderDispatcher.updateChunkLater(a34);
                a34.setNeedsUpdate(false);
                a9.mc.mcProfiler.<clinit>();
                continue;
            }
            a9.chunksToUpdate.add(a34);
        }
        Class1305.class4715.method245();
        a9.chunksToUpdate.addAll(a7);
        a9.mc.mcProfiler.<clinit>();
    }

    /*
     * WARNING - void declaration
     */
    public static void drawOutlinedBoundingBox(AxisAlignedBB a, int a2, int a3, int a4, int a5) {
        void a6;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a6;
        AxisAlignedBB axisAlignedBB = a;
        void v3 = a6;
        a6.begin(3, DefaultVertexFormats.BLOCK);
        v3.pos(a.maxZ, a.minZ, a.maxX).color(a2, a3, a4, a5).noColor();
        v3.pos(a.minX, a.minZ, a.maxX).color(a2, a3, a4, a5).noColor();
        a6.pos(axisAlignedBB.minX, a.minZ, a.maxY).color(a2, a3, a4, a5).noColor();
        v1.pos(axisAlignedBB.maxZ, a.minZ, a.maxY).color(a2, a3, a4, a5).noColor();
        v1.pos(a.maxZ, a.minZ, a.maxX).color(a2, a3, a4, a5).noColor();
        tessellator.<clinit>();
        void v4 = a6;
        AxisAlignedBB axisAlignedBB2 = a;
        void v6 = a6;
        a6.begin(3, DefaultVertexFormats.BLOCK);
        v6.pos(a.maxZ, a.minY, a.maxX).color(a2, a3, a4, a5).noColor();
        v6.pos(a.minX, a.minY, a.maxX).color(a2, a3, a4, a5).noColor();
        a6.pos(axisAlignedBB2.minX, a.minY, a.maxY).color(a2, a3, a4, a5).noColor();
        v4.pos(axisAlignedBB2.maxZ, a.minY, a.maxY).color(a2, a3, a4, a5).noColor();
        v4.pos(a.maxZ, a.minY, a.maxX).color(a2, a3, a4, a5).noColor();
        tessellator.<clinit>();
        void v7 = a6;
        AxisAlignedBB axisAlignedBB3 = a;
        void v9 = a6;
        AxisAlignedBB axisAlignedBB4 = a;
        void v11 = a6;
        a6.begin(1, DefaultVertexFormats.BLOCK);
        v11.pos(a.maxZ, a.minZ, a.maxX).color(a2, a3, a4, a5).noColor();
        v11.pos(a.maxZ, a.minY, a.maxX).color(a2, a3, a4, a5).noColor();
        a6.pos(axisAlignedBB4.minX, a.minZ, a.maxX).color(a2, a3, a4, a5).noColor();
        v9.pos(axisAlignedBB4.minX, a.minY, a.maxX).color(a2, a3, a4, a5).noColor();
        v9.pos(a.minX, a.minZ, a.maxY).color(a2, a3, a4, a5).noColor();
        a6.pos(axisAlignedBB3.minX, a.minY, a.maxY).color(a2, a3, a4, a5).noColor();
        v7.pos(axisAlignedBB3.maxZ, a.minZ, a.maxY).color(a2, a3, a4, a5).noColor();
        v7.pos(a.maxZ, a.minY, a.maxY).color(a2, a3, a4, a5).noColor();
        tessellator.<clinit>();
    }

    @Override
    public void onEntityRemoved(Entity a) {
        Class1893.method2458(a);
    }

    public void setDisplayListEntitiesDirty() {
        RenderGlobal a;
        if (a.isRenderEntityOutlines()) {
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            RenderGlobal renderGlobal = a;
            renderGlobal.entityOutlineFramebuffer.framebufferRenderExt(renderGlobal.mc.leftClickCounter, a.mc.tempDisplayHeight, false);
            GlStateManager.<clinit>();
        }
    }

    public boolean isRenderEntityOutlines() {
        RenderGlobal a;
        if (a.entityOutlineFramebuffer != null && a.entityOutlineShader != null && a.mc.thePlayer != null && a.mc.thePlayer.isSpectator() && a.mc.gameSettings.keyBindPlayerList.isKeyDown()) {
            return true;
        }
        return false;
    }

    public static void drawSelectionBoundingBox(AxisAlignedBB a) {
        WorldRenderer a2;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = a2 = tessellator.getWorldRenderer();
        AxisAlignedBB axisAlignedBB = a;
        WorldRenderer worldRenderer2 = a2;
        a2.begin(3, DefaultVertexFormats.POSITION_TEX);
        worldRenderer2.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer2.pos(a.minX, a.minZ, a.maxX).noColor();
        a2.pos(axisAlignedBB.minX, a.minZ, a.maxY).noColor();
        worldRenderer.pos(axisAlignedBB.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer.pos(a.maxZ, a.minZ, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer3 = a2;
        AxisAlignedBB axisAlignedBB2 = a;
        WorldRenderer worldRenderer4 = a2;
        a2.begin(3, DefaultVertexFormats.POSITION_TEX);
        worldRenderer4.pos(a.maxZ, a.minY, a.maxX).noColor();
        worldRenderer4.pos(a.minX, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB2.minX, a.minY, a.maxY).noColor();
        worldRenderer3.pos(axisAlignedBB2.maxZ, a.minY, a.maxY).noColor();
        worldRenderer3.pos(a.maxZ, a.minY, a.maxX).noColor();
        tessellator.<clinit>();
        WorldRenderer worldRenderer5 = a2;
        AxisAlignedBB axisAlignedBB3 = a;
        WorldRenderer worldRenderer6 = a2;
        AxisAlignedBB axisAlignedBB4 = a;
        WorldRenderer worldRenderer7 = a2;
        a2.begin(1, DefaultVertexFormats.POSITION_TEX);
        worldRenderer7.pos(a.maxZ, a.minZ, a.maxX).noColor();
        worldRenderer7.pos(a.maxZ, a.minY, a.maxX).noColor();
        a2.pos(axisAlignedBB4.minX, a.minZ, a.maxX).noColor();
        worldRenderer6.pos(axisAlignedBB4.minX, a.minY, a.maxX).noColor();
        worldRenderer6.pos(a.minX, a.minZ, a.maxY).noColor();
        a2.pos(axisAlignedBB3.minX, a.minY, a.maxY).noColor();
        worldRenderer5.pos(axisAlignedBB3.maxZ, a.minZ, a.maxY).noColor();
        worldRenderer5.pos(a.maxZ, a.minY, a.maxY).noColor();
        tessellator.<clinit>();
    }

    @Override
    public void markBlockRangeForRenderUpdate(int a, int a2, int a3, int a4, int a5, int a6) {
        RenderGlobal a7;
        a7.markBlocksForUpdate(a - 1, a2 - 1, a3 - 1, a4 + 1, a5 + 1, a6 + 1);
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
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

    /*
     * WARNING - void declaration
     */
    public Vector3f getViewVector(Entity entity, double d) {
        void a;
        void a2;
        void v0 = a2;
        float a3 = (float)((double)entity.entityCollisionReduction + (double)(v0.stepHeight - a2.entityCollisionReduction) * a);
        void v1 = a2;
        float a4 = (float)((double)v0.prevRotationYaw + (double)(v1.prevDistanceWalkedModified - v1.prevRotationYaw) * a);
        if (Minecraft.getMinecraft().gameSettings.intValue23 == 2) {
            a3 += 180.0f;
        }
        float a5 = MathHelper.sqrt_float(-a4 * ((float)Math.PI / 180) - (float)Math.PI);
        float a6 = MathHelper.cos(-a4 * ((float)Math.PI / 180) - (float)Math.PI);
        float a7 = -MathHelper.sqrt_float(-a3 * ((float)Math.PI / 180));
        float a8 = MathHelper.cos(-a3 * ((float)Math.PI / 180));
        return new Vector3f(a6 * a7, a8, a5 * a7);
    }

    public int renderBlockLayer(EnumWorldBlockLayer a, double a2, int a3, Entity a4) {
        int a5;
        int a6;
        RenderGlobal a7;
        RenderHelper.<clinit>();
        if (a == EnumWorldBlockLayer.TRANSLUCENT) {
            a7.mc.mcProfiler.endStartSection("translucent_sort");
            Entity entity = a4;
            double a8 = entity.lastTickPosX - a7.prevRenderSortZ;
            double a9 = a4.motionY - a7.prevRenderSortY;
            double a10 = entity.posZ - a7.frustumUpdatePosX;
            double d = a8;
            double d2 = a9;
            double d3 = a10;
            if (d * d + d2 * d2 + d3 * d3 > 1.0) {
                RenderGlobal renderGlobal = a7;
                Entity entity2 = a4;
                a7.prevRenderSortZ = a4.lastTickPosX;
                a7.prevRenderSortY = entity2.motionY;
                renderGlobal.frustumUpdatePosX = entity2.posZ;
                int a11 = 0;
                Iterator a12 = renderGlobal.list2.iterator();
                renderGlobal.setTileEntities.clear();
                while (a12.hasNext()) {
                    RenderGlobal$ContainerLocalRenderInformation a13 = (RenderGlobal$ContainerLocalRenderInformation)a12.next();
                    if (!a13.renderChunk.compiledChunk.isLayerStarted(a)) continue;
                    int n = a11++;
                    if (n >= 15) continue;
                    a7.setTileEntities.add(a13.renderChunk);
                }
            }
            a7.mc.mcProfiler.<clinit>();
        }
        a7.mc.mcProfiler.endStartSection("filterempty");
        int a14 = 0;
        boolean a15 = a == EnumWorldBlockLayer.TRANSLUCENT;
        int a16 = a15 ? a7.list2.size() - 1 : 0;
        int n = a15 ? -1 : (a6 = a7.list2.size());
        int a17 = a15 ? -1 : 1;
        int n2 = a5 = a16;
        while (n2 != a6) {
            RenderChunk a18 = ((RenderGlobal$ContainerLocalRenderInformation)a7.list2.get((int)a5)).renderChunk;
            if (!a18.getCompiledChunk().isLayerEmpty(a)) {
                ++a14;
                a7.renderContainer.addRenderChunk(a18, a);
            }
            n2 = a5 + a17;
        }
        if (a14 == 0) {
            return a14;
        }
        if (SystemInfo.method2504() && a7.mc.entityRenderer.flag) {
            GlStateManager.disableCull();
        }
        RenderGlobal renderGlobal = a7;
        renderGlobal.mc.mcProfiler.startSection(new StringBuilder().insert(0, "render_").append((Object)a).toString());
        renderGlobal.renderBlockLayer(a);
        a7.mc.mcProfiler.<clinit>();
        return a14;
    }

    @Override
    public void playSound(String a, double a2, double a3, double a4, float a5, float a6) {
    }

    public void createBindEntityOutlineFbs(int a, int a2) {
        RenderGlobal a3;
        if (OpenGlHelper.shadersSupported && a3.entityOutlineShader != null) {
            a3.entityOutlineShader.createBindFramebuffers(a, a2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void updateChunks(long l) {
        RenderGlobal renderGlobal;
        RenderChunk a;
        Iterator a2;
        RenderGlobal a3;
        block7: {
            void a4;
            RenderGlobal renderGlobal2 = a3;
            this.debugFixTerrainFrustum |= renderGlobal2.renderDispatcher.runChunkUploads((long)a4);
            if (renderGlobal2.set3.size() > 0) {
                Iterator iterator = a2 = a3.set3.iterator();
                while (iterator.hasNext()) {
                    a = (RenderChunk)a2.next();
                    if (!a3.renderDispatcher.updateTransparencyLater(a)) {
                        renderGlobal = a3;
                        break block7;
                    }
                    a.setNeedsUpdate(false);
                    Iterator iterator2 = a2;
                    iterator = iterator2;
                    iterator2.remove();
                    a3.chunksToUpdate.remove(a);
                    a3.setTileEntities.remove(a);
                }
            }
            renderGlobal = a3;
        }
        if (renderGlobal.setTileEntities.size() > 0 && (a2 = a3.setTileEntities.iterator()).hasNext() && a3.renderDispatcher.updateChunkNow(a = (RenderChunk)a2.next())) {
            a2.remove();
        }
        int a22 = 0;
        int a32 = SystemInfo.method2549();
        int a5 = a32 * 2;
        Iterator a6 = a3.chunksToUpdate.iterator();
        while (a6.hasNext()) {
            RenderChunk a7 = (RenderChunk)a6.next();
            if (!a3.renderDispatcher.updateTransparencyLater(a7)) {
                return;
            }
            a7.setNeedsUpdate(false);
            a6.remove();
            if (a7.getCompiledChunk().isEmpty() && a32 < a5) {
                ++a32;
            }
            if (++a22 < a32) continue;
            return;
        }
    }

    private EntityFX spawnEntityFX(int a, boolean a2, double a3, double a4, double a5, double a6, double a7, double a8, int ... a9) {
        RenderGlobal a10;
        if (a10.mc != null && a10.mc.getRenderViewEntity() != null && a10.mc.effectRenderer != null) {
            int a11 = a10.mc.gameSettings.streamChatUserFilter;
            if (a11 == 1) {
                if (a10.theWorld.rand.nextInt(3) == 0) {
                    a11 = 2;
                }
            }
            RenderGlobal renderGlobal = a10;
            double a12 = renderGlobal.mc.getRenderViewEntity().lastTickPosX - a3;
            double a13 = renderGlobal.mc.getRenderViewEntity().motionY - a4;
            double a14 = renderGlobal.mc.getRenderViewEntity().posZ - a5;
            if (a == EnumParticleTypes.LAVA.getArgumentCount() && !SystemInfo.method2475()) {
                return null;
            }
            if (a == EnumParticleTypes.EXPLOSION_NORMAL.getArgumentCount() && !SystemInfo.method2475()) {
                return null;
            }
            if (a == EnumParticleTypes.VILLAGER_ANGRY.getArgumentCount() && !SystemInfo.method2475()) {
                return null;
            }
            if (a == EnumParticleTypes.TOWN_AURA.getArgumentCount() && !SystemInfo.method2505()) {
                return null;
            }
            if (a == EnumParticleTypes.CRIT.getArgumentCount() && !SystemInfo.method2497()) {
                return null;
            }
            if (a == EnumParticleTypes.SLIME.getArgumentCount() && !SystemInfo.method2555()) {
                return null;
            }
            if (a == EnumParticleTypes.ITEM_CRACK.getArgumentCount() && !SystemInfo.method2555()) {
                return null;
            }
            if (a == EnumParticleTypes.SPELL_INSTANT.getArgumentCount() && !SystemInfo.method2599()) {
                return null;
            }
            if (a == EnumParticleTypes.SUSPENDED_DEPTH.getArgumentCount() && !SystemInfo.method2599()) {
                return null;
            }
            if (a == EnumParticleTypes.SNOW_SHOVEL.getArgumentCount() && !SystemInfo.method2599()) {
                return null;
            }
            if (a == EnumParticleTypes.HEART.getArgumentCount() && !SystemInfo.method2599()) {
                return null;
            }
            if (a == EnumParticleTypes.PORTAL.getArgumentCount() && !SystemInfo.method2599()) {
                return null;
            }
            if (a == EnumParticleTypes.FIREWORKS_SPARK.getArgumentCount() && !SystemInfo.method2611()) {
                return null;
            }
            if (a == EnumParticleTypes.BLOCK_DUST.getArgumentCount() && !SystemInfo.method2587()) {
                return null;
            }
            if (a == EnumParticleTypes.SMOKE_NORMAL.getArgumentCount() && !SystemInfo.method2500()) {
                return null;
            }
            if (a == EnumParticleTypes.BLOCK_CRACK.getArgumentCount() && !SystemInfo.method2502()) {
                return null;
            }
            if (a == EnumParticleTypes.SPELL_MOB.getArgumentCount() && !SystemInfo.method2502()) {
                return null;
            }
            if (a == EnumParticleTypes.WATER_BUBBLE.getArgumentCount() && !SystemInfo.method2554()) {
                return null;
            }
            if (a2) {
                return a10.mc.effectRenderer.spawnEffectParticle(a, a3, a4, a5, a6, a7, a8, a9);
            }
            double a15 = 16.0;
            double a16 = 256.0;
            if (a == EnumParticleTypes.BARRIER.getArgumentCount()) {
                a16 = 38416.0;
            }
            double d = a12;
            double d2 = a13;
            double d3 = a14;
            if (d * d + d2 * d2 + d3 * d3 > a16) {
                return null;
            }
            if (a11 > 1) {
                return null;
            }
            EntityFX a17 = a10.mc.effectRenderer.spawnEffectParticle(a, a3, a4, a5, a6, a7, a8, a9);
            if (a == EnumParticleTypes.ENCHANTMENT_TABLE.getArgumentCount()) {
                Class122.method77(a17, a10.theWorld, a3, a4, a5);
            }
            if (a == EnumParticleTypes.SPELL_MOB_AMBIENT.getArgumentCount()) {
                Class122.method77(a17, a10.theWorld, a3, a4, a5);
            }
            if (a == EnumParticleTypes.FOOTSTEP.getArgumentCount()) {
                Class122.method77(a17, a10.theWorld, a3, a4, a5);
            }
            if (a == EnumParticleTypes.EXPLOSION_HUGE.getArgumentCount()) {
                Class122.method83(a17);
            }
            if (a == EnumParticleTypes.FIREWORKS_SPARK.getArgumentCount()) {
                Class122.method99(a17);
            }
            if (a == EnumParticleTypes.SMOKE_NORMAL.getArgumentCount()) {
                Class122.method94(a17, a10.theWorld, a3, a4, a5);
            }
            return a17;
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    public void renderEntities(Entity a, ICamera a, float a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [5[DOLOOP]], but top level block is 7[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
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

    private void renderStars(WorldRenderer a) {
        int a2;
        Random a3 = new Random(10842L);
        a.begin(7, DefaultVertexFormats.POSITION_TEX);
        int n = a2 = 0;
        while (true) {
            double d;
            if (n >= 1500) break;
            Random random = a3;
            double a4 = random.nextFloat() * 2.0f - 1.0f;
            double a5 = random.nextFloat() * 2.0f - 1.0f;
            double a6 = random.nextFloat() * 2.0f - 1.0f;
            double a7 = 0.15f + a3.nextFloat() * 0.1f;
            double d2 = a4;
            double d3 = a5;
            double d4 = a6;
            double a8 = d2 * d2 + d3 * d3 + d4 * d4;
            if (d < 1.0 && a8 > 0.01) {
                int a9;
                a8 = 1.0 / Math.sqrt(a8);
                double a10 = (a4 *= a8) * 100.0;
                double a11 = (a5 *= a8) * 100.0;
                double a12 = (a6 *= a8) * 100.0;
                double a13 = Math.atan2(a4, a6);
                double a14 = Math.sin(a13);
                double a15 = Math.cos(a13);
                double d5 = a4;
                double d6 = a6;
                double a16 = Math.atan2(Math.sqrt(d5 * d5 + d6 * d6), a5);
                double a17 = Math.sin(a16);
                double a18 = Math.cos(a16);
                double a19 = a3.nextDouble() * Math.PI * 2.0;
                double a20 = Math.sin(a19);
                double a21 = Math.cos(a19);
                int n2 = a9 = 0;
                while (true) {
                    if (n2 >= 4) break;
                    double a22 = 0.0;
                    double a23 = (double)((a9 & 2) - 1) * a7;
                    double a24 = (double)((a9 + 1 & 2) - 1) * a7;
                    double a25 = 0.0;
                    double a26 = a23 * a21 - a24 * a20;
                    double a27 = a24 * a21 + a23 * a20;
                    double a28 = a26 * a17 + 0.0 * a18;
                    double a29 = 0.0 * a17 - a26 * a18;
                    double a30 = a29 * a14 - a27 * a15;
                    double a31 = a27 * a14 + a29 * a15;
                    a.pos(a10 + a30, a11 + a28, a12 + a31).noColor();
                    n2 = ++a9;
                }
            }
            n = ++a2;
        }
    }

    public void method3268() {
        RenderGlobal a;
        RenderGlobal renderGlobal = a;
        renderGlobal.chunksToUpdate.clear();
        renderGlobal.renderDispatcher.clearChunkUpdates();
    }

    private Set getVisibleFacings(BlockPos a) {
        RenderGlobal a2;
        VisGraph visGraph;
        visGraph.<clinit>();
        VisGraph a3 = visGraph;
        BlockPos a4 = new BlockPos(a.getY() >> 4 << 4, a.getX() >> 4 << 4, a.getZ() >> 4 << 4);
        Chunk a5 = a2.theWorld.getChunkFromBlockCoords(a4);
        BlockPos blockPos = a4;
        for (BlockPos$MutableBlockPos a6 : BlockPos.getAllInBox(blockPos, blockPos.add(15, 15, 15))) {
            if (!a5.getBlock(a6).requiresUpdates()) continue;
            a3.func_178606_a(a6);
        }
        return a3.func_178609_b(a);
    }

    public String getDebugInfoEntities() {
        RenderGlobal a;
        int a2 = a.viewFrustum.renderChunks.length;
        int a3 = 0;
        Iterator iterator = a.list2.iterator();
        while (iterator.hasNext()) {
            CompiledChunk a4 = ((RenderGlobal$ContainerLocalRenderInformation)iterator.next()).renderChunk.compiledChunk;
            if (a4 == CompiledChunk.DUMMY || a4.isEmpty()) continue;
            ++a3;
        }
        Object[] objectArray = new Object[5];
        objectArray[0] = a3;
        objectArray[1] = a2;
        objectArray[2] = a.mc.isRunningOnMac ? "(s) " : "";
        objectArray[3] = a.renderEntitiesStartupCounter;
        objectArray[4] = a.renderDispatcher.getDebugInfo();
        return String.format("C: %d/%d %sD: %d, %s", objectArray);
    }
}

