/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.gson.JsonSyntaxException
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 *  org.lwjgl.opengl.GLContext
 *  org.lwjgl.util.glu.GLU
 *  org.lwjgl.util.glu.Project
 */
package net.minecraft.client.renderer;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBed;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.GuiDownloadTerrain;
import net.minecraft.client.gui.GuiMainMenu;
import net.minecraft.client.gui.MapItemRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.particle.EffectRenderer;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.EntityRenderer$1;
import net.minecraft.client.renderer.EntityRenderer$2;
import net.minecraft.client.renderer.EntityRenderer$3;
import net.minecraft.client.renderer.EntityRenderer$4;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemRenderer;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ClippingHelperImpl;
import net.minecraft.client.renderer.culling.Frustum;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.shader.ShaderGroup;
import net.minecraft.client.shader.ShaderLinkHelper;
import net.minecraft.crash.CrashReport;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.BossStatus;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.server.integrated.IntegratedServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.EnumWorldBlockLayer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MouseFilter;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.WorldSettings$GameType;
import net.minecraft.world.biome.BiomeGenBase;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GLContext;
import org.lwjgl.util.glu.GLU;
import org.lwjgl.util.glu.Project;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.event.WorldRenderEvent;
import today.flux.misc.Class122;
import today.flux.misc.Class1305;
import today.flux.misc.Class2798;
import today.flux.module.implement.Combat.Reach;
import today.flux.module.implement.Render.XRay;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;
import today.flux.utility.Wrapper;

public class EntityRenderer
implements IResourceManagerReloadListener {
    private Minecraft mc;
    private int anaglyphField;
    private boolean anaglyphEnable;
    private float farPlaneDistance;
    private ShaderGroup theShaderGroup;
    private boolean cloudFog;
    private boolean renderHand;
    private double cameraZoom;
    private final ResourceLocation locationRainPng;
    private int rendererUpdateCount;
    private float thirdPersonDistance;
    private double cameraYaw;
    private float thirdPersonDistanceTemp;
    private final IResourceManager resourceManager;
    private long prevFrameTime;
    private int rainSoundCounter;
    private static final ResourceLocation[] shaderResourceLocations;
    private static final Logger logger;
    private float smoothCamYaw;
    private int debugViewDirection;
    private boolean drawBlockOutline;
    public static int shaderCount;
    private FloatBuffer fogColorBuffer;
    private float smoothCamPitch;
    public float smoothCamFilterX;
    private float smoothCamFilterY;
    private boolean lightmapUpdateNeeded;
    public static boolean debugView;
    private float smoothCamPartialTicks;
    private float[] rainXCoords;
    private double cameraPitch;
    private boolean useShader;
    private long renderEndNanoTime;
    private float fovModifierHand;
    private float fovModifierHandPrev;
    private float bossColorModifier;
    private final MapItemRenderer theMapItemRenderer;
    private MouseFilter mouseFilterXAxis;
    public boolean flag;
    private int shaderIndex;
    private Random random;
    private float bossColorModifierPrev;
    private boolean flag2;
    private int frameCount;
    private static final ResourceLocation locationSnowPng;
    private MouseFilter mouseFilterYAxis;
    private float torchFlickerX;
    private float[] rainYCoords;
    public ItemRenderer itemRenderer;
    private World world;
    private float torchFlickerDX;
    private float fogColorRed;
    private int intValue;
    private final DynamicTexture lightmapTexture;
    private long longValue;
    public float fogColorGreen;
    private static final ResourceLocation locationLightMap;
    private int intValue2;
    private float fogColorBlue;
    private float fogColor2;
    private float fogColor1;
    public float floatValue;
    private long longValue2;
    private boolean flag3;
    public static final int intValue3;
    private float floatValue2;
    private float floatValue3;
    private Entity pointedEntity;
    private final int[] lightmapColors;

    public void stopUseShader() {
        EntityRenderer a;
        a.flag3 = !a.flag3;
    }

    public void getMouseOver(float a) {
        EntityRenderer a2;
        EntityRenderer entityRenderer = a2;
        entityRenderer.disableLightmap();
        entityRenderer.mc.ingameGUI.renderPlayerStats(new ScaledResolution(a2.mc));
    }

    private void hurtCameraEffect(float a) {
        EntityRenderer a2;
        if (a2.mc.gameSettings.flag10 && !a2.mc.gameSettings.fullScreen && !a2.mc.thePlayer.isAllowEdit() && !a2.mc.gameSettings.flag7) {
            EntityRenderer entityRenderer = a2;
            Entity a3 = entityRenderer.mc.getRenderViewEntity();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GL11.glLineWidth((float)1.0f);
            GlStateManager.enableRescaleNormal();
            GlStateManager.depthMask(false);
            GlStateManager.disableRescaleNormal();
            GlStateManager.matrixMode(5888);
            GlStateManager.enablePolygonOffset();
            entityRenderer.renderRainSnow(a);
            GlStateManager.translate(0.0f, a3.getEyeHeight(), 0.0f);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 0.005, 1.0E-4, 1.0E-4), 255, 0, 0, 255);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 1.0E-4, 0.005), 0, 0, 255, 255);
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(0.0, 0.0, 0.0, 1.0E-4, 0.0033, 1.0E-4), 0, 255, 0, 255);
            GlStateManager.pushMatrix();
            GlStateManager.depthMask(true);
            GlStateManager.disableNormalize();
            GlStateManager.<clinit>();
        }
    }

    public void updateShaderGroupSize(int a, int a2) {
        if (OpenGlHelper.shadersSupported) {
            EntityRenderer a3;
            if (a3.theShaderGroup != null) {
                a3.theShaderGroup.createBindFramebuffers(a, a2);
            }
            a3.mc.renderGlobal.createBindEntityOutlineFbs(a, a2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void setupViewBobbing(float a) {
        float f;
        Object a2;
        EntityRenderer a3;
        if (ReflectionUtil.class70842.method311()) {
            WorldProvider a4 = a3.mc.theWorld.provider;
            a2 = ReflectionUtil.method2673(a4, ReflectionUtil.class70842, new Object[0]);
            if (a2 != null) {
                Object[] objectArray = new Object[3];
                objectArray[0] = Float.valueOf(a);
                objectArray[1] = a3.mc.theWorld;
                objectArray[2] = a3.mc;
                ReflectionUtil.method2665(a2, ReflectionUtil.class70853, objectArray);
                return;
            }
        }
        float a5 = a3.mc.theWorld.getThunderStrength(a);
        if (f > 0.0f) {
            int a6;
            int a7;
            if (SystemInfo.method2486()) {
                return;
            }
            EntityRenderer entityRenderer = a3;
            entityRenderer.updateFovModifierHand();
            a2 = entityRenderer.mc.getRenderViewEntity();
            WorldClient a8 = entityRenderer.mc.theWorld;
            Object object = a2;
            int a9 = MathHelper.floor_double(((Entity)object).lastTickPosX);
            int a10 = MathHelper.floor_double(((Entity)object).motionY);
            int a11 = MathHelper.floor_double(((Entity)object).posZ);
            Tessellator a12 = Tessellator.getInstance();
            WorldRenderer a13 = a12.getWorldRenderer();
            GlStateManager.enableDepth();
            GL11.glNormal3f((float)0.0f, (float)1.0f, (float)0.0f);
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            GlStateManager.alphaFunc(516, 0.1f);
            double a14 = ((Entity)object).motionX + (((Entity)a2).lastTickPosX - ((Entity)a2).motionX) * (double)a;
            double a15 = ((Entity)object).lastTickPosY + (((Entity)a2).motionY - ((Entity)a2).lastTickPosY) * (double)a;
            double a16 = ((Entity)object).prevPosZ + (((Entity)a2).posZ - ((Entity)a2).prevPosZ) * (double)a;
            int a17 = MathHelper.floor_double(a15);
            int a18 = 5;
            if (SystemInfo.method2540()) {
                a18 = 10;
            }
            int n = -1;
            float a19 = (float)a3.shaderIndex + a;
            a13.putPosition(-a14, -a15, -a16);
            if (SystemInfo.method2540()) {
                a18 = 10;
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            BlockPos$MutableBlockPos a20 = new BlockPos$MutableBlockPos();
            int n2 = a7 = a11 - a18;
            while (n2 <= a11 + a18) {
                int n3 = a9 - a18;
                while (n3 <= a9 + a18) {
                    void a21;
                    void a22;
                    int a23;
                    int n4 = (a7 - a11 + 16) * 32 + a23 - a9 + 16;
                    EntityRenderer entityRenderer2 = a3;
                    double a24 = (double)entityRenderer2.rainXCoords[a22] * 0.5;
                    double a25 = (double)entityRenderer2.rainYCoords[a22] * 0.5;
                    a20.set(a23, 0, a7);
                    BiomeGenBase biomeGenBase = a8.getBiomeGenForCoords(a20);
                    if (a21.canSpawnLightningBolt() || a21.getEnableSnow()) {
                        int a26 = a8.getPrecipitationHeight(a20).getX();
                        int a27 = a10 - a18;
                        int a28 = a10 + a18;
                        if (a27 < a26) {
                            a27 = a26;
                        }
                        if (a28 < a26) {
                            a28 = a26;
                        }
                        int a29 = a26;
                        if (a26 < a17) {
                            a29 = a17;
                        }
                        if (a27 != a28) {
                            double a30;
                            double a31;
                            double a32;
                            int n5 = a23;
                            int n6 = a7;
                            a3.random.setSeed(n5 * n5 * 3121 + a23 * 45238971 ^ n6 * n6 * 418711 + a7 * 13761);
                            a20.set(n5, a27, a7);
                            float a33 = a21.getFloatTemperature(a20);
                            if (a8.getWorldChunkManager().getTemperatureAtHeight(a33, a26) >= 0.15f) {
                                void a34;
                                float a35;
                                if (a6) {
                                    if (a6 >= 0) {
                                        a12.<clinit>();
                                    }
                                    a6 = 0;
                                    a3.mc.getTextureManager().deleteTexture(locationSnowPng);
                                    a13.begin(7, DefaultVertexFormats.POSITION_TEX_LMAP_COLOR);
                                }
                                int n7 = a23;
                                int n8 = a7;
                                a32 = ((double)(a3.shaderIndex + n7 * n7 * 3121 + a23 * 45238971 + n8 * n8 * 418711 + a7 * 13761 & 0x1F) + (double)a) / 32.0 * (3.0 + a3.random.nextDouble());
                                a31 = (double)((float)a23 + 0.5f) - ((Entity)a2).lastTickPosX;
                                a30 = (double)((float)a7 + 0.5f) - ((Entity)a2).posZ;
                                double d = a31;
                                double d2 = a30;
                                float f2 = a35 = MathHelper.sqrt_double(d * d + d2 * d2) / (float)a18;
                                float a36 = ((1.0f - f2 * f2) * 0.5f + 0.5f) * a5;
                                a20.set(a23, a29, a7);
                                int a37 = a8.getCombinedLight(a20, 0);
                                int a38 = a37 >> 16 & 0xFFFF;
                                int n9 = a37 & 0xFFFF;
                                WorldRenderer worldRenderer = a13;
                                int n10 = a23;
                                a13.pos((double)a23 - a24 + 0.5, a27, (double)a7 - a25 + 0.5).tex(0.0, (double)a27 * 0.25 + a32).color(1.0f, 1.0f, 1.0f, a36).lightmap(a38, (int)a34).noColor();
                                a13.pos((double)n10 + a24 + 0.5, a27, (double)a7 + a25 + 0.5).tex(1.0, (double)a27 * 0.25 + a32).color(1.0f, 1.0f, 1.0f, a36).lightmap(a38, (int)a34).noColor();
                                worldRenderer.pos((double)n10 + a24 + 0.5, a28, (double)a7 + a25 + 0.5).tex(1.0, (double)a28 * 0.25 + a32).color(1.0f, 1.0f, 1.0f, a36).lightmap(a38, (int)a34).noColor();
                                worldRenderer.pos((double)a23 - a24 + 0.5, a28, (double)a7 - a25 + 0.5).tex(0.0, (double)a28 * 0.25 + a32).color(1.0f, 1.0f, 1.0f, a36).lightmap(a38, (int)a34).noColor();
                            } else {
                                void a39;
                                float a40;
                                if (!a6) {
                                    if (a6 >= 0) {
                                        a12.<clinit>();
                                    }
                                    a6 = 1;
                                    a3.mc.getTextureManager().deleteTexture(locationLightMap);
                                    a13.begin(7, DefaultVertexFormats.POSITION_TEX_LMAP_COLOR);
                                }
                                EntityRenderer entityRenderer3 = a3;
                                a32 = ((float)(entityRenderer3.shaderIndex & 0x1FF) + a) / 512.0f;
                                a31 = entityRenderer3.random.nextDouble() + (double)a19 * 0.01 * (double)((float)a3.random.nextGaussian());
                                a30 = entityRenderer3.random.nextDouble() + (double)(a19 * (float)a3.random.nextGaussian()) * 0.001;
                                double a41 = (double)((float)a23 + 0.5f) - ((Entity)a2).lastTickPosX;
                                double a42 = (double)((float)a7 + 0.5f) - ((Entity)a2).posZ;
                                double d = a41;
                                double d3 = a42;
                                float f3 = a40 = MathHelper.sqrt_double(d * d + d3 * d3) / (float)a18;
                                float a43 = ((1.0f - f3 * f3) * 0.3f + 0.5f) * a5;
                                a20.set(a23, a29, a7);
                                int a44 = (a8.getCombinedLight(a20, 0) * 3 + 0xF000F0) / 4;
                                int a45 = a44 >> 16 & 0xFFFF;
                                int n11 = a44 & 0xFFFF;
                                WorldRenderer worldRenderer = a13;
                                int n12 = a23;
                                a13.pos((double)a23 - a24 + 0.5, a27, (double)a7 - a25 + 0.5).tex(0.0 + a31, (double)a27 * 0.25 + a32 + a30).color(1.0f, 1.0f, 1.0f, a43).lightmap(a45, (int)a39).noColor();
                                a13.pos((double)n12 + a24 + 0.5, a27, (double)a7 + a25 + 0.5).tex(1.0 + a31, (double)a27 * 0.25 + a32 + a30).color(1.0f, 1.0f, 1.0f, a43).lightmap(a45, (int)a39).noColor();
                                worldRenderer.pos((double)n12 + a24 + 0.5, a28, (double)a7 + a25 + 0.5).tex(1.0 + a31, (double)a28 * 0.25 + a32 + a30).color(1.0f, 1.0f, 1.0f, a43).lightmap(a45, (int)a39).noColor();
                                worldRenderer.pos((double)a23 - a24 + 0.5, a28, (double)a7 - a25 + 0.5).tex(0.0 + a31, (double)a28 * 0.25 + a32 + a30).color(1.0f, 1.0f, 1.0f, a43).lightmap(a45, (int)a39).noColor();
                            }
                        }
                    }
                    n3 = ++a23;
                }
                n2 = ++a7;
            }
            if (a6 >= 0) {
                a12.<clinit>();
            }
            a13.putPosition(0.0, 0.0, 0.0);
            GlStateManager.disableFog();
            GlStateManager.<clinit>();
            GlStateManager.alphaFunc(516, 0.1f);
            a3.activateNextShader();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void switchUseShader() {
        a2.intValue = 0;
        if (SystemInfo.method2577() && SystemInfo.method2483()) {
            IntegratedServer a;
            EntityRenderer a2;
            if (!a2.mc.isCallingFromMinecraftThread() || (a = a2.mc.getIntegratedServer()) == null) return;
            if (!a2.mc.isAmbientOcclusionEnabled() && !(a2.mc.currentScreen instanceof GuiDownloadTerrain)) {
                if (a2.anaglyphField > 0) {
                    Class1305.class471.method244();
                    EntityRenderer entityRenderer = a2;
                    SystemInfo.method2567(entityRenderer.anaglyphField);
                    Class1305.class471.method245();
                    entityRenderer.intValue = entityRenderer.anaglyphField;
                }
                long a3 = System.nanoTime() / 1000000L;
                if (a2.longValue != 0L && a2.rainSoundCounter != 0) {
                    long a4 = a3 - a2.longValue;
                    if (a4 < 0L) {
                        a2.longValue = a3;
                        a4 = 0L;
                    }
                    if (a4 < 50L) return;
                    a2.longValue = a3;
                    int a5 = a.aA();
                    int a6 = a5 - a2.rainSoundCounter;
                    if (a6 < 0) {
                        a2.rainSoundCounter = a5;
                        a6 = 0;
                    }
                    if (a6 < 1) {
                        if (a2.anaglyphField < 100) {
                            a2.anaglyphField += 2;
                        }
                    }
                    if (a6 > 1 && a2.anaglyphField > 0) {
                        --a2.anaglyphField;
                    }
                    a2.rainSoundCounter = a5;
                    return;
                }
                EntityRenderer entityRenderer = a2;
                a2.longValue = a3;
                entityRenderer.rainSoundCounter = a.aA();
                entityRenderer.smoothCamFilterY = 1.0f;
                a2.farPlaneDistance = 50.0f;
                return;
            }
            if (a2.mc.currentScreen instanceof GuiDownloadTerrain) {
                SystemInfo.method2567(20L);
            }
            a2.longValue = 0L;
            a2.rainSoundCounter = 0;
            return;
        }
        a2.longValue = 0L;
        a2.rainSoundCounter = 0;
    }

    public void activateNextShader() {
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.enableRescaleNormal();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
    }

    public static Minecraft access$000(EntityRenderer a) {
        return a.mc;
    }

    private void orientCamera(float a) {
        EntityRenderer a2;
        if (Class2798.noHurtCam.isEnabled()) {
            return;
        }
        if (a2.mc.getRenderViewEntity() instanceof EntityLivingBase) {
            float a3;
            EntityLivingBase entityLivingBase;
            EntityLivingBase a4 = (EntityLivingBase)a2.mc.getRenderViewEntity();
            float a5 = (float)a4.jumpTicks - a;
            if (entityLivingBase.getSoundPitch() <= 0.0f) {
                a3 = (float)a4.maxHurtTime + a;
                GlStateManager.clearColor(40.0f - 8000.0f / (a3 + 200.0f), 0.0f, 0.0f, 1.0f);
            }
            if (a5 < 0.0f) {
                return;
            }
            a5 /= (float)a4.hurtTime;
            a5 = MathHelper.cos(a5 * a5 * a5 * a5 * (float)Math.PI);
            a3 = a4.prevOnGroundSpeedFactor;
            GlStateManager.clearColor(-a3, 0.0f, 1.0f, 0.0f);
            GlStateManager.clearColor(-a5 * 14.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.clearColor(a3, 0.0f, 1.0f, 0.0f);
        }
    }

    private void updateRenderer() {
        long a;
        EntityRenderer a2;
        if (a2.mc.theWorld != null && (a = System.currentTimeMillis()) > a2.prevFrameTime + 10000L) {
            a2.prevFrameTime = a;
            int a3 = GL11.glGetError();
            if (a3 != 0) {
                String a4 = GLU.gluErrorString((int)a3);
                ChatComponentText a5 = new ChatComponentText(new StringBuilder().insert(0, "\u00a7eOpenGL Error\u00a7f: ").append(a3).append(" (").append(a4).append(")").toString());
                a2.mc.ingameGUI.getChatGUI().printChatMessage(a5);
            }
        }
    }

    public void updateCameraAndRender(float a, long a2) {
        EntityRenderer entityRenderer;
        EntityRenderer a3;
        EntityRenderer entityRenderer2 = a3;
        entityRenderer2.renderWorldDirections(a);
        if (entityRenderer2.mc.getRenderViewEntity() == null) {
            EntityRenderer entityRenderer3 = a3;
            entityRenderer3.mc.setRenderViewEntity(entityRenderer3.mc.thePlayer);
        }
        EntityRenderer entityRenderer4 = a3;
        entityRenderer4.updateLightmap(a);
        GlStateManager.disableLighting();
        GlStateManager.disableTexture2D();
        GlStateManager.alphaFunc(516, 0.1f);
        entityRenderer4.mc.mcProfiler.endStartSection("center");
        if (a3.mc.gameSettings.flag9) {
            shaderCount = 0;
            GlStateManager.colorMask(false, true, true, false);
            EntityRenderer entityRenderer5 = a3;
            entityRenderer = entityRenderer5;
            a3.renderWorldPass(0, a, a2);
            shaderCount = 1;
            GlStateManager.colorMask(true, false, false, false);
            entityRenderer5.renderWorldPass(1, a, a2);
            GlStateManager.colorMask(true, true, true, false);
        } else {
            EntityRenderer entityRenderer6 = a3;
            entityRenderer = entityRenderer6;
            entityRenderer6.renderWorldPass(2, a, a2);
        }
        entityRenderer.mc.mcProfiler.<clinit>();
    }

    public void updateFovModifierHand() {
        EntityRenderer a;
        GlStateManager.shadeModel(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER);
        GlStateManager.matrixMode(5890);
        GlStateManager.enablePolygonOffset();
        GlStateManager.scale(0.00390625f, 0.00390625f, 0.00390625f);
        GlStateManager.translate(8.0f, 8.0f, 8.0f);
        GlStateManager.matrixMode(5888);
        a.mc.getTextureManager().deleteTexture(a.locationRainPng);
        GL11.glTexParameteri((int)3553, (int)10241, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10240, (int)9729);
        GL11.glTexParameteri((int)3553, (int)10242, (int)10496);
        GL11.glTexParameteri((int)3553, (int)10243, (int)10496);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableNormalize();
        GlStateManager.shadeModel(OpenGlHelper.GL_OPERAND2_RGB);
    }

    public ShaderGroup getShaderGroup() {
        EntityRenderer a;
        return a.theShaderGroup;
    }

    /*
     * WARNING - void declaration
     */
    public void updateLightmap(float a) {
        EntityRenderer a2;
        Entity a3 = a2.mc.getRenderViewEntity();
        if (a3 != null && a2.mc.theWorld != null) {
            int a4;
            EntityRenderer entityRenderer;
            EntityRenderer entityRenderer2 = a2;
            a2.mc.mcProfiler.endStartSection("pick");
            a2.mc.pointedEntity = null;
            double a5 = entityRenderer2.mc.playerController.getBlockReachDistance();
            entityRenderer2.mc.objectMouseOver = a3.rayTrace(a5, a);
            double a6 = a5;
            Vec3 a7 = a3.getLook(a);
            boolean a8 = false;
            boolean a9 = true;
            if (entityRenderer2.mc.playerController.extendedReach()) {
                a5 = 6.0;
                a6 = 6.0;
                entityRenderer = a2;
            } else if (Class2798.reach.isEnabled()) {
                a5 = a6 = (double)Reach.range.getFloatValue().floatValue();
                entityRenderer = a2;
            } else {
                if (a5 > 3.0) {
                    a8 = true;
                }
                entityRenderer = a2;
            }
            if (entityRenderer.mc.objectMouseOver != null) {
                a6 = a2.mc.objectMouseOver.hitVec.distanceTo(a7);
            }
            Vec3 a10 = a3.getPositionEyes(a);
            Vec3 vec3 = a7.subtract(a10.zCoord * a5, a10.yCoord * a5, a10.xCoord * a5);
            a2.pointedEntity = null;
            Vec3 a11 = null;
            float a12 = 1.0f;
            Entity entity = a3;
            List a13 = a2.mc.theWorld.getEntitiesInAABBexcluding(entity, entity.getEntityBoundingBox().contract(a10.zCoord * a5, a10.yCoord * a5, a10.xCoord * a5).offset(a12, a12, a12), Predicates.and((Predicate)EntitySelectors.NOT_SPECTATING, (Predicate)new EntityRenderer$1(a2)));
            double a14 = a6;
            int n = a4 = 0;
            while (n < a13.size()) {
                double a15;
                void a16;
                Entity a17 = (Entity)a13.get(a4);
                float a18 = a17.getRotationYawHead();
                AxisAlignedBB axisAlignedBB = a17.getEntityBoundingBox().offset(a18, a18, a18);
                MovingObjectPosition a19 = axisAlignedBB.calculateIntercept(a7, (Vec3)a16);
                if (axisAlignedBB.isVecInside(a7)) {
                    if (a14 >= 0.0) {
                        a2.pointedEntity = a17;
                        a11 = a19 == null ? a7 : a19.hitVec;
                        a14 = 0.0;
                    }
                } else if (a19 != null && ((a15 = a7.distanceTo(a19.hitVec)) < a14 || a14 == 0.0)) {
                    boolean a20 = false;
                    if (ReflectionUtil.class70830.method311()) {
                        a20 = ReflectionUtil.method2674(a17, ReflectionUtil.class70830, new Object[0]);
                    }
                    if (a17 == a3.riddenByEntity && !a20) {
                        if (a14 == 0.0) {
                            a2.pointedEntity = a17;
                            a11 = a19.hitVec;
                        }
                    } else {
                        a2.pointedEntity = a17;
                        a11 = a19.hitVec;
                        a14 = a15;
                    }
                }
                n = ++a4;
            }
            if (a2.pointedEntity != null && a8 && a7.distanceTo(a11) > 3.0) {
                EntityRenderer entityRenderer3 = a2;
                entityRenderer3.pointedEntity = null;
                entityRenderer3.mc.objectMouseOver = new MovingObjectPosition(MovingObjectPosition$MovingObjectType.BLOCK, a11, null, new BlockPos(a11));
            }
            if (a2.pointedEntity != null && (a14 < a6 || a2.mc.objectMouseOver == null)) {
                a2.mc.objectMouseOver = new MovingObjectPosition(a2.pointedEntity, a11);
                if (a2.pointedEntity instanceof EntityLivingBase || a2.pointedEntity instanceof EntityItemFrame) {
                    a2.mc.pointedEntity = a2.pointedEntity;
                }
            }
            a2.mc.mcProfiler.<clinit>();
        }
    }

    public void loadEntityShader(Entity a) {
        if (OpenGlHelper.shadersSupported) {
            EntityRenderer a2;
            if (a2.theShaderGroup != null) {
                a2.theShaderGroup.resetProjectionMatrix();
            }
            a2.theShaderGroup = null;
            if (a instanceof EntityCreeper) {
                a2.loadShader(new ResourceLocation("shaders/post/creeper.json"));
                return;
            }
            if (a instanceof EntitySpider) {
                a2.loadShader(new ResourceLocation("shaders/post/spider.json"));
                return;
            }
            if (a instanceof EntityEnderman) {
                a2.loadShader(new ResourceLocation("shaders/post/invert.json"));
            }
        }
    }

    private void renderCloudsCheck(RenderGlobal a, float a2, int a3) {
        EntityRenderer a4;
        if (a4.mc.gameSettings.intValue10 >= 4 && !SystemInfo.method2501()) {
            EntityRenderer entityRenderer = a4;
            EntityRenderer entityRenderer2 = a4;
            entityRenderer2.mc.mcProfiler.startSection("clouds");
            GlStateManager.matrixMode(5889);
            GlStateManager.enablePolygonOffset();
            Project.gluPerspective((float)entityRenderer2.getFOVModifier(a2, true), (float)((float)a4.mc.leftClickCounter / (float)a4.mc.tempDisplayHeight), (float)0.05f, (float)(a4.thirdPersonDistanceTemp * 4.0f));
            GlStateManager.matrixMode(5888);
            GlStateManager.disableRescaleNormal();
            float f = a2;
            entityRenderer.setupFog(0, f);
            a.renderCloudsFancy(f, a3);
            GlStateManager.disableCull();
            GlStateManager.pushMatrix();
            GlStateManager.matrixMode(5889);
            GlStateManager.enablePolygonOffset();
            Project.gluPerspective((float)entityRenderer.getFOVModifier(a2, true), (float)((float)a4.mc.leftClickCounter / (float)a4.mc.tempDisplayHeight), (float)0.05f, (float)a4.thirdPersonDistanceTemp);
            GlStateManager.matrixMode(5888);
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private void renderStreamIndicator(float a) {
        v0 = a;
        a = v0.mc.theWorld;
        a = v0.mc.getRenderViewEntity();
        a = 0.25f + 0.75f * (float)a.mc.gameSettings.intValue10 / 32.0f;
        a = 1.0f - (float)Math.pow(a, 0.25);
        a = a.getSkyColor(a.mc.getRenderViewEntity(), a);
        v1 = a;
        a = Class122.method71(a, v1, a.mc.getRenderViewEntity(), a);
        a = (float)a.zCoord;
        a = (float)a.yCoord;
        a = (float)a.xCoord;
        a = v1.getCloudColour(a);
        a = Class122.method84(a, a, a.mc.getRenderViewEntity(), a);
        a.smoothCamFilterX = (float)a.zCoord;
        v0.floatValue = (float)a.yCoord;
        v0.fogColorGreen = (float)a.xCoord;
        if (v0.mc.gameSettings.intValue10 >= 4) {
            a = -1.0;
            a = MathHelper.cos(a.getCelestialAngle(a)) > 0.0f ? new Vec3(a, 0.0, 0.0) : new Vec3(1.0, 0.0, 0.0);
            a = (float)a.getPositionEyes(a).squareDistanceTo((Vec3)a);
            if (v2 < 0.0f) {
                a = 0.0f;
            }
            if (a > 0.0f && (a /* !! */  = a.provider.calcSunriseSunsetColors(a.getCelestialAngleRadians(a), a)) != null) {
                v3 = a;
                v3.smoothCamFilterX = v3.smoothCamFilterX * (1.0f - (a *= a /* !! */ [3])) + a /* !! */ [0] * a;
                v3.floatValue = v3.floatValue * (1.0f - a) + a /* !! */ [1] * a;
                v3.fogColorGreen = v3.fogColorGreen * (1.0f - a) + a /* !! */ [2] * a;
            }
        }
        v4 = a;
        v4.smoothCamFilterX += (a - a.smoothCamFilterX) * a;
        v4.floatValue += (a - a.floatValue) * a;
        v4.fogColorGreen += (a - a.fogColorGreen) * a;
        a = a.getThunderStrength(a);
        if (v5 > 0.0f) {
            a = 1.0f - a * 0.5f;
            a = 1.0f - a * 0.4f;
            v6 = a;
            v6.smoothCamFilterX *= a;
            v6.floatValue *= a;
            v6.fogColorGreen *= a;
        }
        a = a.getStarBrightness(a);
        if (v7 > 0.0f) {
            a = 1.0f - a * 0.5f;
            v8 = a;
            v8.smoothCamFilterX *= a;
            v8.floatValue *= a;
            v8.fogColorGreen *= a;
        }
        v9 = a;
        a = ActiveRenderInfo.getBlockAtEntityViewpoint(v9.mc.theWorld, a, a);
        if (v9.useShader) {
            a = a.getFogColor(a);
            v10 = a;
            v11 = a;
            a.smoothCamFilterX = (float)v11.zCoord;
            a.floatValue = (float)v11.yCoord;
            a.fogColorGreen = (float)a.xCoord;
        } else {
            if (a.getMaterial() == Material.coral) {
                v12 = a;
                a = (float)EnchantmentHelper.getDepthStriderModifier(v12) * 0.2f;
                if (v12 instanceof EntityLivingBase && ((EntityLivingBase)a).isPotionActive(Potion.invisibility)) {
                    a = a * 0.3f + 0.6f;
                }
                v13 = a;
                a.smoothCamFilterX = 0.02f + a;
                v13.floatValue = 0.02f + a;
                v13.fogColorGreen = 0.2f + a;
                v14 = Class122.method88(a.mc.theWorld, a.mc.getRenderViewEntity().lastTickPosX, a.mc.getRenderViewEntity().motionY + 1.0, a.mc.getRenderViewEntity().posZ);
                a /* !! */  = (float[])v14;
                if (v14 != null) {
                    v15 = a;
                    a.smoothCamFilterX = (float)a /* !! */ .zCoord;
                    v15.floatValue = (float)a /* !! */ .yCoord;
                    v15.fogColorGreen = (float)a /* !! */ .xCoord;
                }
            } else if (a.getMaterial() == Material.carpet) {
                v16 = a;
                a.smoothCamFilterX = 0.6f;
                v16.floatValue = 0.1f;
                v16.fogColorGreen = 0.0f;
            }
            v10 = a;
        }
        v17 = a;
        a = v10.torchFlickerX + (v17.fogColorBlue - v17.torchFlickerX) * a;
        v18 = a;
        v18.smoothCamFilterX *= a;
        v18.floatValue *= a;
        v18.fogColorGreen *= a;
        a = a.provider.getVoidFogYFactor();
        v19 = a;
        a = (a.lastTickPosY + (v19.motionY - a.lastTickPosY) * (double)a) * a;
        if (!(v19 instanceof EntityLivingBase) || !((EntityLivingBase)a).isPotionActive(Potion.blindness)) ** GOTO lbl107
        a = ((EntityLivingBase)a).getActivePotionEffect(Potion.blindness).getPotionID();
        if (a < 20) {
            v20 = a = a * (double)(1.0f - (float)a / 20.0f);
        } else {
            a = 0.0;
lbl107:
            // 2 sources

            v20 = a;
        }
        if (v20 < 1.0) {
            if (a < 0.0) {
                a = 0.0;
            }
            v21 = a;
            a = v21 * v21;
            v22 = a;
            v22.smoothCamFilterX = (float)((double)v22.smoothCamFilterX * a);
            v22.floatValue = (float)((double)v22.floatValue * a);
            v22.fogColorGreen = (float)((double)v22.fogColorGreen * a);
        }
        if (a.fogColorRed > 0.0f) {
            v23 = a;
            a = v23.fogColor2 + (a.fogColorRed - a.fogColor2) * a;
            a.smoothCamFilterX = v23.smoothCamFilterX * (1.0f - a) + a.smoothCamFilterX * 0.7f * a;
            v23.floatValue = v23.floatValue * (1.0f - a) + a.floatValue * 0.6f * a;
            v23.fogColorGreen = v23.fogColorGreen * (1.0f - a) + a.fogColorGreen * 0.6f * a;
        }
        if (a instanceof EntityLivingBase && ((EntityLivingBase)a).isPotionActive(Potion.jump)) {
            a = a.getNightVisionBrightness((EntityLivingBase)a, a);
            a = 1.0f / a.smoothCamFilterX;
            if (v24 > 1.0f / a.floatValue) {
                a = 1.0f / a.floatValue;
            }
            if (a > 1.0f / a.fogColorGreen) {
                a = 1.0f / a.fogColorGreen;
            }
            v25 = a;
            v26 = a;
            v25.smoothCamFilterX = v25.smoothCamFilterX * (1.0f - a) + v26.smoothCamFilterX * a * a;
            v25.floatValue = v26.floatValue * (1.0f - a) + a.floatValue * a * a;
            v25.fogColorGreen = v25.fogColorGreen * (1.0f - a) + a.fogColorGreen * a * a;
        }
        if (a.mc.gameSettings.flag9) {
            v27 = a;
            v28 = a;
            a = (v27.smoothCamFilterX * 30.0f + v28.floatValue * 59.0f + a.fogColorGreen * 11.0f) / 100.0f;
            a = (v27.smoothCamFilterX * 30.0f + a.floatValue * 70.0f) / 100.0f;
            a = (v28.smoothCamFilterX * 30.0f + a.fogColorGreen * 70.0f) / 100.0f;
            v27.smoothCamFilterX = a;
            v27.floatValue = a;
            v27.fogColorGreen = a;
        }
        if (ReflectionUtil.class21776.method1903()) {
            v29 = new Object[7];
            v29[0] = a;
            v29[1] = a;
            v29[2] = a;
            v29[3] = Float.valueOf(a);
            v29[4] = Float.valueOf(a.smoothCamFilterX);
            v29[5] = Float.valueOf(a.floatValue);
            v29[6] = Float.valueOf(a.fogColorGreen);
            a = ReflectionUtil.method2657(ReflectionUtil.class21776, v29);
            ReflectionUtil.method2670(a);
            v30 = a;
            a.smoothCamFilterX = ReflectionUtil.method2663(v30, ReflectionUtil.class4919, a.smoothCamFilterX);
            a.floatValue = ReflectionUtil.method2663(v30, ReflectionUtil.class4915, a.floatValue);
            a.fogColorGreen = ReflectionUtil.method2663(v30, ReflectionUtil.class4916, a.fogColorGreen);
        }
        v31 = a;
        GlStateManager.rotate(v31.smoothCamFilterX, v31.floatValue, a.fogColorGreen, 0.0f);
    }

    public void disableLightmap() {
        EntityRenderer a;
        ScaledResolution a2 = new ScaledResolution(a.mc);
        GlStateManager.deleteTexture(256);
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        GlStateManager.ortho(0.0, a2.getScaledWidth_double(), a2.getScaledHeight_double(), 0.0, 1000.0, 3000.0);
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        GlStateManager.translate(0.0f, 0.0f, -2000.0f);
    }

    public void enableLightmap() {
        EntityRenderer a;
        if (a.theShaderGroup != null) {
            a.theShaderGroup.resetProjectionMatrix();
        }
        EntityRenderer entityRenderer = a;
        entityRenderer.theShaderGroup = null;
        entityRenderer.debugViewDirection = intValue3;
    }

    private float getFOVModifier(float a, boolean a2) {
        Entity entity;
        Object a3;
        float a4;
        Entity a5;
        EntityRenderer a6;
        block9: {
            block8: {
                block7: {
                    if (a6.cloudFog) {
                        return 90.0f;
                    }
                    a5 = a6.mc.getRenderViewEntity();
                    a4 = 70.0f;
                    if (a2) {
                        a4 = a6.mc.gameSettings.floatValue3;
                        EntityRenderer entityRenderer = a6;
                        a4 *= entityRenderer.fogColor1 + (entityRenderer.thirdPersonDistance - a6.fogColor1) * a;
                    }
                    boolean a7 = false;
                    if (a6.mc.currentScreen == null) {
                        EntityRenderer entityRenderer = a6;
                        a3 = entityRenderer.mc.gameSettings;
                        a7 = GameSettings.isKeyDown(entityRenderer.mc.gameSettings.keyBindForward);
                    }
                    if (!a7) break block7;
                    if (!SystemInfo.flag6) {
                        SystemInfo.flag6 = true;
                        a6.mc.gameSettings.flag25 = true;
                    }
                    if (!SystemInfo.flag6) break block8;
                    a4 /= 4.0f;
                    entity = a5;
                    break block9;
                }
                if (SystemInfo.flag6) {
                    SystemInfo.flag6 = false;
                    EntityRenderer entityRenderer = a6;
                    entityRenderer.mc.gameSettings.flag25 = false;
                    EntityRenderer entityRenderer2 = a6;
                    entityRenderer.mouseFilterXAxis = new MouseFilter();
                    EntityRenderer entityRenderer3 = a6;
                    entityRenderer2.mouseFilterYAxis = new MouseFilter();
                    entityRenderer.mc.renderGlobal.debugFixTerrainFrustum = true;
                }
            }
            entity = a5;
        }
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)a5).getSoundPitch() <= 0.0f) {
            float a8 = (float)((EntityLivingBase)a5).maxHurtTime + a;
            a4 /= (1.0f - 500.0f / (a8 + 500.0f)) * 2.0f + 1.0f;
        }
        if (((Block)(a3 = ActiveRenderInfo.getBlockAtEntityViewpoint(a6.mc.theWorld, a5, a))).getMaterial() == Material.coral) {
            a4 = a4 * 60.0f / 70.0f;
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    private void renderWorldPass(int a, float a2, long a3) {
        void a4;
        Frustum a5;
        EffectRenderer a6;
        RenderGlobal a7;
        EntityRenderer a8;
        block27: {
            block29: {
                EntityPlayer a9;
                block28: {
                    boolean a10;
                    boolean a11;
                    block24: {
                        block26: {
                            block25: {
                                block23: {
                                    block22: {
                                        EntityRenderer entityRenderer;
                                        Entity entity;
                                        EntityRenderer entityRenderer2 = a8;
                                        a7 = entityRenderer2.mc.renderGlobal;
                                        a6 = entityRenderer2.mc.effectRenderer;
                                        a11 = entityRenderer2.isShaderActive();
                                        GlStateManager.disableFog();
                                        entityRenderer2.mc.mcProfiler.startSection("clear");
                                        GlStateManager.viewport(0, 0, a8.mc.leftClickCounter, a8.mc.tempDisplayHeight);
                                        entityRenderer2.renderStreamIndicator(a2);
                                        GlStateManager.deleteTexture(16640);
                                        entityRenderer2.mc.mcProfiler.startSection("camera");
                                        entityRenderer2.renderHand(a2, a);
                                        ActiveRenderInfo.updateRenderInfo(entityRenderer2.mc.thePlayer, a8.mc.gameSettings.intValue23 == 2);
                                        a8.mc.mcProfiler.startSection("frustum");
                                        ClippingHelperImpl.getInstance();
                                        EntityRenderer entityRenderer3 = a8;
                                        entityRenderer3.mc.mcProfiler.startSection("culling");
                                        a5 = new Frustum();
                                        Entity entity2 = entity = entityRenderer3.mc.getRenderViewEntity();
                                        double a12 = entity2.motionX + (entity.lastTickPosX - entity.motionX) * (double)a2;
                                        void v3 = a4;
                                        double a13 = entity2.lastTickPosY + (v3.motionY - a4.lastTickPosY) * (double)a2;
                                        double a14 = v3.prevPosZ + (a4.posZ - a4.prevPosZ) * (double)a2;
                                        a5.setPosition(a12, a13, a14);
                                        if (!(SystemInfo.method2526() || SystemInfo.method2534() || SystemInfo.method2496())) {
                                            GlStateManager.<clinit>();
                                            entityRenderer = a8;
                                        } else {
                                            entityRenderer = a8;
                                            EntityRenderer entityRenderer4 = a8;
                                            entityRenderer4.setupFog(-1, a2);
                                            entityRenderer4.mc.mcProfiler.startSection("sky");
                                            GlStateManager.matrixMode(5889);
                                            GlStateManager.enablePolygonOffset();
                                            Project.gluPerspective((float)entityRenderer4.getFOVModifier(a2, true), (float)((float)a8.mc.leftClickCounter / (float)a8.mc.tempDisplayHeight), (float)0.05f, (float)a8.thirdPersonDistanceTemp);
                                            GlStateManager.matrixMode(5888);
                                            a7.renderSky(a2, a);
                                            GlStateManager.matrixMode(5889);
                                            GlStateManager.enablePolygonOffset();
                                            Project.gluPerspective((float)a8.getFOVModifier(a2, true), (float)((float)a8.mc.leftClickCounter / (float)a8.mc.tempDisplayHeight), (float)0.05f, (float)a8.thirdPersonDistanceTemp);
                                            GlStateManager.matrixMode(5888);
                                        }
                                        entityRenderer.setupFog(0, a2);
                                        GlStateManager.colorLogicOp(7425);
                                        if (a4.motionY + (double)a4.getEyeHeight() < 128.0 + (double)(a8.mc.gameSettings.streamMicVolume * 128.0f)) {
                                            a8.renderCloudsCheck(a7, a2, a);
                                        }
                                        EntityRenderer entityRenderer5 = a8;
                                        EntityRenderer entityRenderer6 = a8;
                                        entityRenderer6.mc.mcProfiler.startSection("prepareterrain");
                                        entityRenderer5.setupFog(0, a2);
                                        entityRenderer6.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
                                        RenderHelper.<clinit>();
                                        entityRenderer5.mc.mcProfiler.startSection("terrain_setup");
                                        int n = a8.frameCount;
                                        a8.frameCount = n + 1;
                                        a7.setupTerrain((Entity)a4, a2, a5, n, a8.mc.thePlayer.isSpectator());
                                        if (a == 0) break block22;
                                        if (a != 2) break block23;
                                    }
                                    EntityRenderer entityRenderer = a8;
                                    entityRenderer.mc.mcProfiler.startSection("updatechunks");
                                    Class1305.class4714.method244();
                                    entityRenderer.mc.renderGlobal.updateChunks(a3);
                                    Class1305.class4714.method245();
                                }
                                EntityRenderer entityRenderer = a8;
                                entityRenderer.mc.mcProfiler.startSection("terrain");
                                Class1305.class4716.method244();
                                if (entityRenderer.mc.gameSettings.streamSendMetadata && a > 0) {
                                    GL11.glFinish();
                                }
                                GlStateManager.matrixMode(5888);
                                GlStateManager.disableRescaleNormal();
                                GlStateManager.enableTexture2D();
                                a7.renderBlockLayer(EnumWorldBlockLayer.CUTOUT, a2, a, (Entity)a4);
                                GlStateManager.disableTexture2D();
                                a7.renderBlockLayer(EnumWorldBlockLayer.CUTOUT_MIPPED, a2, a, (Entity)a4);
                                a8.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
                                a7.renderBlockLayer(EnumWorldBlockLayer.SOLID, a2, a, (Entity)a4);
                                a8.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
                                Class1305.class4716.method245();
                                GlStateManager.colorLogicOp(7424);
                                GlStateManager.alphaFunc(516, 0.1f);
                                if (a8.cloudFog) break block24;
                                GlStateManager.matrixMode(5888);
                                GlStateManager.pushMatrix();
                                GlStateManager.disableRescaleNormal();
                                RenderHelper.enableGUIStandardItemLighting();
                                a8.mc.mcProfiler.startSection("entities");
                                if (ReflectionUtil.class70833.method311()) {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = 0;
                                    ReflectionUtil.method2660(ReflectionUtil.class70833, objectArray);
                                }
                                a7.renderEntities((Entity)a4, a5, a2);
                                if (ReflectionUtil.class70833.method311()) {
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = -1;
                                    ReflectionUtil.method2660(ReflectionUtil.class70833, objectArray);
                                }
                                RenderHelper.<clinit>();
                                EntityRenderer entityRenderer7 = a8;
                                entityRenderer7.activateNextShader();
                                GlStateManager.matrixMode(5888);
                                GlStateManager.pushMatrix();
                                GlStateManager.disableRescaleNormal();
                                if (entityRenderer7.mc.objectMouseOver == null || !a4.isInsideOfMaterial(Material.coral) || !a11) break block24;
                                a9 = (EntityPlayer)a4;
                                GlStateManager.enableTexture2D();
                                a8.mc.mcProfiler.startSection("outline");
                                a10 = ReflectionUtil.class70816.method311();
                                if (!a10) break block25;
                                Object[] objectArray = new Object[6];
                                objectArray[0] = a7;
                                objectArray[1] = a9;
                                objectArray[2] = a8.mc.objectMouseOver;
                                objectArray[3] = 0;
                                objectArray[4] = a9.getHeldItem();
                                objectArray[5] = Float.valueOf(a2);
                                if (ReflectionUtil.method2658(ReflectionUtil.class70816, objectArray)) break block26;
                            }
                            if (!a8.mc.gameSettings.fullScreen) {
                                a7.drawSelectionBox(a9, a8.mc.objectMouseOver, 0, a2);
                            }
                        }
                        GlStateManager.disableTexture2D();
                    }
                    GlStateManager.matrixMode(5888);
                    GlStateManager.pushMatrix();
                    if (!a11 || a8.mc.objectMouseOver == null || a4.isInsideOfMaterial(Material.coral)) break block27;
                    a9 = (EntityPlayer)a4;
                    GlStateManager.enableTexture2D();
                    a8.mc.mcProfiler.startSection("outline");
                    a10 = ReflectionUtil.class70816.method311();
                    if (!a10) break block28;
                    Object[] objectArray = new Object[6];
                    objectArray[0] = a7;
                    objectArray[1] = a9;
                    objectArray[2] = a8.mc.objectMouseOver;
                    objectArray[3] = 0;
                    objectArray[4] = a9.getHeldItem();
                    objectArray[5] = Float.valueOf(a2);
                    if (ReflectionUtil.method2658(ReflectionUtil.class70816, objectArray)) break block29;
                }
                if (!a8.mc.gameSettings.fullScreen) {
                    a7.drawSelectionBox(a9, a8.mc.objectMouseOver, 0, a2);
                }
            }
            GlStateManager.disableTexture2D();
        }
        EntityRenderer entityRenderer = a8;
        a8.mc.mcProfiler.startSection("destroyProgress");
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 1, 1, 0);
        entityRenderer.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        a7.drawBlockDamageTexture(Tessellator.getInstance(), Tessellator.getInstance().getWorldRenderer(), (Entity)a4, a2);
        entityRenderer.mc.getTextureManager().getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
        GlStateManager.<clinit>();
        if (!a8.cloudFog) {
            EntityRenderer entityRenderer8 = a8;
            EntityRenderer entityRenderer9 = a8;
            entityRenderer9.updateFovModifierHand();
            entityRenderer9.mc.mcProfiler.startSection("litParticles");
            a6.renderLitParticles((Entity)a4, a2);
            RenderHelper.<clinit>();
            a8.setupFog(0, a2);
            entityRenderer8.mc.mcProfiler.startSection("particles");
            a6.renderParticles((Entity)a4, a2);
            entityRenderer8.activateNextShader();
        }
        GlStateManager.depthMask(false);
        GlStateManager.disableFog();
        EntityRenderer entityRenderer10 = a8;
        EntityRenderer entityRenderer11 = a8;
        entityRenderer11.mc.mcProfiler.startSection("weather");
        entityRenderer11.setupViewBobbing(a2);
        GlStateManager.depthMask(true);
        a7.renderWorldBorder((Entity)a4, a2);
        GlStateManager.<clinit>();
        GlStateManager.disableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.alphaFunc(516, 0.1f);
        a8.setupFog(0, a2);
        GlStateManager.enableFog();
        GlStateManager.depthMask(false);
        entityRenderer10.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
        GlStateManager.colorLogicOp(7425);
        entityRenderer10.mc.mcProfiler.startSection("translucent");
        a7.renderBlockLayer(EnumWorldBlockLayer.TRANSLUCENT, a2, a, (Entity)a4);
        if (ReflectionUtil.class70833.method311() && !a8.cloudFog) {
            RenderHelper.enableGUIStandardItemLighting();
            a8.mc.mcProfiler.startSection("entities");
            Object[] objectArray = new Object[1];
            objectArray[0] = 1;
            ReflectionUtil.method2660(ReflectionUtil.class70833, objectArray);
            a8.mc.renderGlobal.renderEntities((Entity)a4, a5, a2);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = -1;
            ReflectionUtil.method2660(ReflectionUtil.class70833, objectArray2);
            RenderHelper.<clinit>();
        }
        GlStateManager.colorLogicOp(7424);
        GlStateManager.depthMask(true);
        GlStateManager.disableFog();
        GlStateManager.<clinit>();
        GlStateManager.disableCull();
        if (a4.motionY + (double)a4.getEyeHeight() >= 128.0 + (double)(a8.mc.gameSettings.streamMicVolume * 128.0f)) {
            EntityRenderer entityRenderer12 = a8;
            entityRenderer12.mc.mcProfiler.startSection("aboveClouds");
            entityRenderer12.renderCloudsCheck(a7, a2, a);
        }
        if (ReflectionUtil.class70849.method311()) {
            a8.mc.mcProfiler.startSection("forge_render_last");
            Object[] objectArray = new Object[2];
            objectArray[0] = a7;
            objectArray[1] = Float.valueOf(a2);
            ReflectionUtil.method2660(ReflectionUtil.class70849, objectArray);
        }
        a8.mc.mcProfiler.startSection("hand");
        Object[] objectArray = new Object[3];
        objectArray[0] = a8.mc.renderGlobal;
        objectArray[1] = Float.valueOf(a2);
        objectArray[2] = a;
        boolean a15 = ReflectionUtil.method2658(ReflectionUtil.class70826, objectArray);
        WorldRenderEvent a10 = new WorldRenderEvent(a2);
        SafeRepresenter$RepresentEnum.method238(a10);
        if (!a15 && a8.renderHand) {
            GlStateManager.deleteTexture(256);
            EntityRenderer entityRenderer13 = a8;
            entityRenderer13.setupCameraTransform(a2, a);
            entityRenderer13.hurtCameraEffect(a2);
        }
    }

    public void setTheShaderGroup(ShaderGroup a) {
        a.theShaderGroup = a;
    }

    private void updateTorchFlicker() {
        EntityRenderer a;
        float a2 = 1.0f;
        if (a.mc.getRenderViewEntity() instanceof AbstractClientPlayer) {
            a2 = ((AbstractClientPlayer)a.mc.getRenderViewEntity()).getFovModifier();
        }
        EntityRenderer entityRenderer = a;
        entityRenderer.fogColor1 = entityRenderer.thirdPersonDistance;
        entityRenderer.thirdPersonDistance += (a2 - a.thirdPersonDistance) * 0.5f;
        if (entityRenderer.thirdPersonDistance > 1.5f) {
            a.thirdPersonDistance = 1.5f;
        }
        if (a.thirdPersonDistance < 0.1f) {
            a.thirdPersonDistance = 0.1f;
        }
        if (Class2798.noFOV.isEnabled()) {
            a.thirdPersonDistance = 1.0f;
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityRenderer(Minecraft minecraft, IResourceManager iResourceManager) {
        int a;
        void a2;
        void a3;
        EntityRenderer a4;
        EntityRenderer entityRenderer = a4;
        EntityRenderer entityRenderer2 = a4;
        EntityRenderer entityRenderer3 = a4;
        EntityRenderer entityRenderer4 = a4;
        EntityRenderer entityRenderer5 = a4;
        EntityRenderer entityRenderer6 = a4;
        EntityRenderer entityRenderer7 = a4;
        EntityRenderer entityRenderer8 = a4;
        EntityRenderer entityRenderer9 = a4;
        EntityRenderer entityRenderer10 = a4;
        EntityRenderer entityRenderer11 = a4;
        EntityRenderer entityRenderer12 = a4;
        EntityRenderer entityRenderer13 = a4;
        EntityRenderer entityRenderer14 = a4;
        EntityRenderer entityRenderer15 = a4;
        EntityRenderer entityRenderer16 = a4;
        entityRenderer16.random = new Random();
        EntityRenderer entityRenderer17 = a4;
        entityRenderer15.mouseFilterXAxis = new MouseFilter();
        EntityRenderer entityRenderer18 = a4;
        entityRenderer15.mouseFilterYAxis = new MouseFilter();
        entityRenderer15.smoothCamPitch = 4.0f;
        entityRenderer14.smoothCamPartialTicks = 4.0f;
        entityRenderer14.renderHand = true;
        entityRenderer13.lightmapUpdateNeeded = true;
        entityRenderer13.longValue2 = Minecraft.getSystemTime();
        entityRenderer13.rainXCoords = new float[1024];
        entityRenderer12.rainYCoords = new float[1024];
        entityRenderer12.fogColorBuffer = GLAllocation.createDirectFloatBuffer(16);
        entityRenderer11.rendererUpdateCount = 0;
        entityRenderer11.cloudFog = false;
        entityRenderer10.cameraPitch = 1.0;
        entityRenderer10.flag2 = false;
        entityRenderer9.world = null;
        entityRenderer9.drawBlockOutline = false;
        entityRenderer8.flag = false;
        entityRenderer8.thirdPersonDistanceTemp = 128.0f;
        entityRenderer7.longValue = 0L;
        entityRenderer7.rainSoundCounter = 0;
        entityRenderer6.anaglyphField = 0;
        entityRenderer6.intValue = 0;
        entityRenderer5.farPlaneDistance = 0.0f;
        entityRenderer5.smoothCamFilterY = 0.0f;
        entityRenderer4.prevFrameTime = 0L;
        entityRenderer4.debugViewDirection = intValue3;
        entityRenderer4.flag3 = false;
        entityRenderer3.frameCount = 0;
        entityRenderer3.mc = a3;
        entityRenderer2.resourceManager = a2;
        entityRenderer2.itemRenderer = a3.getItemRenderer();
        EntityRenderer entityRenderer19 = a4;
        entityRenderer.theMapItemRenderer = new MapItemRenderer(a3.getTextureManager());
        EntityRenderer entityRenderer20 = a4;
        entityRenderer.lightmapTexture = new DynamicTexture(16, 16);
        entityRenderer.locationRainPng = a3.getTextureManager().getDynamicTextureLocation("lightMap", a4.lightmapTexture);
        a4.lightmapColors = a4.lightmapTexture.getTextureData();
        a4.theShaderGroup = null;
        int n = a = 0;
        while (true) {
            int a5;
            if (n >= 32) break;
            int n2 = a5 = 0;
            while (true) {
                if (n2 >= 32) break;
                float a6 = a5 - 16;
                float a7 = a - 16;
                float f = a6;
                float f2 = a7;
                float a8 = MathHelper.abs(f * f + f2 * f2);
                EntityRenderer entityRenderer21 = a4;
                entityRenderer21.rainXCoords[a << 5 | a5] = -a7 / a8;
                int n3 = a << 5 | a5;
                entityRenderer21.rainYCoords[n3] = a6 / a8;
                n2 = ++a5;
            }
            n = ++a;
        }
    }

    private boolean isShaderActive() {
        EntityRenderer a;
        if (!a.lightmapUpdateNeeded) {
            return false;
        }
        Entity a2 = a.mc.getRenderViewEntity();
        boolean a3 = a2 instanceof EntityPlayer && !a.mc.gameSettings.fullScreen;
        if (a3 && !((EntityPlayer)a2).capabilities.allowEdit) {
            ItemStack a4 = ((EntityPlayer)a2).getItemInUse();
            if (a.mc.objectMouseOver != null && a.mc.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
                EntityRenderer entityRenderer = a;
                BlockPos a5 = entityRenderer.mc.objectMouseOver.getBlockPos();
                Block a6 = entityRenderer.mc.theWorld.getBlockState(a5).getBlock();
                if (entityRenderer.mc.playerController.getCurrentGameType() == WorldSettings$GameType.SPECTATOR) {
                    boolean bl;
                    if (ReflectionUtil.class70814.method311()) {
                        boolean a7;
                        IBlockState a8 = a.mc.theWorld.getBlockState(a5);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a8;
                        bl = a7 = ReflectionUtil.method2674(a6, ReflectionUtil.class70814, objectArray);
                    } else {
                        boolean a9;
                        bl = a9 = a6.hasTileEntity();
                    }
                    a3 = bl && a.mc.theWorld.getTileEntity(a5) instanceof IInventory;
                    return a3;
                }
                a3 = a4 != null && (a4.canHarvestBlock(a6) || a4.canDestroy(a6));
            }
        }
        return a3;
    }

    private void setupCameraTransform(float a, int a2) {
        EntityRenderer a3;
        if (!a3.cloudFog && !a3.mc.gameSettings.keyBindInventory.pressed) {
            GlStateManager.matrixMode(5889);
            GlStateManager.enablePolygonOffset();
            float a4 = 0.07f;
            if (a3.mc.gameSettings.flag9) {
                GlStateManager.translate((float)(-(a2 * 2 - 1)) * a4, 0.0f, 0.0f);
            }
            Project.gluPerspective((float)a3.getFOVModifier(a, false), (float)((float)a3.mc.leftClickCounter / (float)a3.mc.tempDisplayHeight), (float)0.05f, (float)(a3.fovModifierHandPrev * 2.0f));
            GlStateManager.matrixMode(5888);
            GlStateManager.enablePolygonOffset();
            if (a3.mc.gameSettings.flag9) {
                GlStateManager.translate((float)(a2 * 2 - 1) * 0.1f, 0.0f, 0.0f);
            }
            GlStateManager.disableRescaleNormal();
            EntityRenderer entityRenderer = a3;
            entityRenderer.orientCamera(a);
            if (entityRenderer.mc.gameSettings.flag18) {
                a3.updateFogColor(a);
            }
            boolean a5 = a3.mc.getRenderViewEntity() instanceof EntityLivingBase && ((EntityLivingBase)a3.mc.getRenderViewEntity()).canBeCollidedWith();
            if (!(a3.mc.gameSettings.intValue23 != 0 || a5 || a3.mc.gameSettings.fullScreen || a3.mc.playerController.isNotCreative())) {
                EntityRenderer entityRenderer2 = a3;
                entityRenderer2.updateFovModifierHand();
                entityRenderer2.itemRenderer.renderItemInFirstPerson(a);
                entityRenderer2.activateNextShader();
            }
            GlStateManager.pushMatrix();
            if (a3.mc.gameSettings.intValue23 == 0 && !a5) {
                EntityRenderer entityRenderer3 = a3;
                entityRenderer3.itemRenderer.renderFireInFirstPerson(a);
                entityRenderer3.orientCamera(a);
            }
            if (a3.mc.gameSettings.flag18) {
                a3.updateFogColor(a);
            }
        }
    }

    public void addRainParticles() {
        EntityRenderer a;
        if (OpenGlHelper.shadersSupported && a.mc.getRenderViewEntity() instanceof EntityPlayer) {
            if (a.theShaderGroup != null) {
                a.theShaderGroup.resetProjectionMatrix();
            }
            a.debugViewDirection = (a.debugViewDirection + 1) % (shaderResourceLocations.length + 1);
            if (a.debugViewDirection != intValue3) {
                EntityRenderer entityRenderer = a;
                entityRenderer.loadShader(shaderResourceLocations[entityRenderer.debugViewDirection]);
                return;
            }
            a.theShaderGroup = null;
        }
    }

    private void renderWorldDirections(float a) {
        EntityRenderer a2;
        if (a2.anaglyphEnable) {
            EntityRenderer entityRenderer = a2;
            entityRenderer.mc.mcProfiler.endStartSection("lightTex");
            WorldClient a3 = entityRenderer.mc.theWorld;
            if (a3 != null) {
                int a4;
                if (Class2798.fullBright.isEnabled() || Class2798.xRay.isEnabled() && !XRay.flag) {
                    int a5;
                    int n = a5 = 0;
                    while (true) {
                        if (n >= 256) break;
                        a2.lightmapColors[a5++] = -1;
                        n = a5;
                    }
                    a2.lightmapTexture.updateDynamicTexture();
                    a2.anaglyphEnable = false;
                    a2.mc.mcProfiler.<clinit>();
                    return;
                }
                EntityRenderer entityRenderer2 = a2;
                if (Class122.method68(a3, entityRenderer2.torchFlickerDX, entityRenderer2.lightmapColors, a2.mc.thePlayer.isPotionActive(Potion.jump))) {
                    EntityRenderer entityRenderer3 = a2;
                    entityRenderer3.lightmapTexture.updateDynamicTexture();
                    entityRenderer3.anaglyphEnable = false;
                    entityRenderer3.mc.mcProfiler.<clinit>();
                    return;
                }
                float a6 = a3.getRainStrength(1.0f);
                float a7 = a6 * 0.95f + 0.05f;
                int n = a4 = 0;
                while (true) {
                    float a8;
                    float a9;
                    if (n >= 256) break;
                    WorldClient worldClient = a3;
                    float a10 = worldClient.provider.getLightBrightnessTable()[a4 / 16] * a7;
                    float a11 = worldClient.provider.getLightBrightnessTable()[a4 % 16] * (a2.torchFlickerDX * 0.1f + 1.5f);
                    if (worldClient.getHeight() > 0) {
                        a10 = a3.provider.getLightBrightnessTable()[a4 / 16];
                    }
                    float a12 = a10 * (a6 * 0.65f + 0.35f);
                    float a13 = a10 * (a6 * 0.65f + 0.35f);
                    float f = a11;
                    float a14 = f * ((f * 0.6f + 0.4f) * 0.6f + 0.4f);
                    float f2 = a11;
                    float a15 = f2 * (f2 * f2 * 0.6f + 0.4f);
                    float a16 = a12 + a11;
                    float a17 = a13 + a14;
                    float a18 = a10 + a15;
                    a16 = a16 * 0.96f + 0.03f;
                    a17 = a17 * 0.96f + 0.03f;
                    a18 = a18 * 0.96f + 0.03f;
                    if (a2.fogColorRed > 0.0f) {
                        EntityRenderer entityRenderer4 = a2;
                        a9 = entityRenderer4.fogColor2 + (entityRenderer4.fogColorRed - a2.fogColor2) * a;
                        a16 = a16 * (1.0f - a9) + a16 * 0.7f * a9;
                        a17 = a17 * (1.0f - a9) + a17 * 0.6f * a9;
                        a18 = a18 * (1.0f - a9) + a18 * 0.6f * a9;
                    }
                    if (a3.provider.getAverageGroundLevel() == 1) {
                        a16 = 0.22f + a11 * 0.75f;
                        a17 = 0.28f + a14 * 0.75f;
                        a18 = 0.25f + a15 * 0.75f;
                    }
                    if (a2.mc.thePlayer.isPotionActive(Potion.jump)) {
                        float f3;
                        EntityRenderer entityRenderer5 = a2;
                        a9 = entityRenderer5.getNightVisionBrightness(entityRenderer5.mc.thePlayer, a);
                        a8 = 1.0f / a16;
                        if (f3 > 1.0f / a17) {
                            a8 = 1.0f / a17;
                        }
                        if (a8 > 1.0f / a18) {
                            a8 = 1.0f / a18;
                        }
                        a16 = a16 * (1.0f - a9) + a16 * a8 * a9;
                        a17 = a17 * (1.0f - a9) + a17 * a8 * a9;
                        a18 = a18 * (1.0f - a9) + a18 * a8 * a9;
                    }
                    if (a16 > 1.0f) {
                        a16 = 1.0f;
                    }
                    if (a17 > 1.0f) {
                        a17 = 1.0f;
                    }
                    if (a18 > 1.0f) {
                        a18 = 1.0f;
                    }
                    a9 = a2.mc.gameSettings.mouseSensitivity;
                    a8 = 1.0f - a16;
                    float a19 = 1.0f - a17;
                    float a20 = 1.0f - a18;
                    float f4 = a8;
                    a8 = 1.0f - f4 * f4 * a8 * a8;
                    float f5 = a19;
                    a19 = 1.0f - f5 * f5 * a19 * a19;
                    float f6 = a20;
                    a20 = 1.0f - f6 * f6 * a20 * a20;
                    a16 = a16 * (1.0f - a9) + a8 * a9;
                    a17 = a17 * (1.0f - a9) + a19 * a9;
                    a18 = a18 * (1.0f - a9) + a20 * a9;
                    a16 = a16 * 0.96f + 0.03f;
                    a17 = a17 * 0.96f + 0.03f;
                    a18 = a18 * 0.96f + 0.03f;
                    if (a16 > 1.0f) {
                        a16 = 1.0f;
                    }
                    if (a17 > 1.0f) {
                        a17 = 1.0f;
                    }
                    if (a18 > 1.0f) {
                        a18 = 1.0f;
                    }
                    if (a16 < 0.0f) {
                        a16 = 0.0f;
                    }
                    if (a17 < 0.0f) {
                        a17 = 0.0f;
                    }
                    if (a18 < 0.0f) {
                        a18 = 0.0f;
                    }
                    int a21 = 255;
                    int a22 = (int)(a16 * 255.0f);
                    int a23 = (int)(a17 * 255.0f);
                    int a24 = (int)(a18 * 255.0f);
                    a2.lightmapColors[a4++] = a21 << 24 | a22 << 16 | a23 << 8 | a24;
                    n = a4;
                }
                a2.lightmapTexture.updateDynamicTexture();
                a2.anaglyphEnable = false;
                a2.mc.mcProfiler.<clinit>();
            }
        }
    }

    public static void setupOverlayRendering() {
        logger = LogManager.getLogger();
        locationSnowPng = new ResourceLocation("textures/environment/rain.png");
        locationLightMap = new ResourceLocation("textures/environment/snow.png");
        ResourceLocation[] resourceLocationArray = new ResourceLocation[24];
        resourceLocationArray[0] = new ResourceLocation("shaders/post/notch.json");
        resourceLocationArray[1] = new ResourceLocation("shaders/post/fxaa.json");
        resourceLocationArray[2] = new ResourceLocation("shaders/post/art.json");
        resourceLocationArray[3] = new ResourceLocation("shaders/post/bumpy.json");
        resourceLocationArray[4] = new ResourceLocation("shaders/post/blobs2.json");
        resourceLocationArray[5] = new ResourceLocation("shaders/post/pencil.json");
        resourceLocationArray[6] = new ResourceLocation("shaders/post/color_convolve.json");
        resourceLocationArray[7] = new ResourceLocation("shaders/post/deconverge.json");
        resourceLocationArray[8] = new ResourceLocation("shaders/post/flip.json");
        resourceLocationArray[9] = new ResourceLocation("shaders/post/invert.json");
        resourceLocationArray[10] = new ResourceLocation("shaders/post/ntsc.json");
        resourceLocationArray[11] = new ResourceLocation("shaders/post/outline.json");
        resourceLocationArray[12] = new ResourceLocation("shaders/post/phosphor.json");
        resourceLocationArray[13] = new ResourceLocation("shaders/post/scan_pincushion.json");
        resourceLocationArray[14] = new ResourceLocation("shaders/post/sobel.json");
        resourceLocationArray[15] = new ResourceLocation("shaders/post/bits.json");
        resourceLocationArray[16] = new ResourceLocation("shaders/post/desaturate.json");
        resourceLocationArray[17] = new ResourceLocation("shaders/post/green.json");
        resourceLocationArray[18] = new ResourceLocation("shaders/post/blur.json");
        resourceLocationArray[19] = new ResourceLocation("shaders/post/wobble.json");
        resourceLocationArray[20] = new ResourceLocation("shaders/post/blobs.json");
        resourceLocationArray[21] = new ResourceLocation("shaders/post/antialias.json");
        resourceLocationArray[22] = new ResourceLocation("shaders/post/creeper.json");
        resourceLocationArray[23] = new ResourceLocation("shaders/post/spider.json");
        shaderResourceLocations = resourceLocationArray;
        intValue3 = shaderResourceLocations.length;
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

    public ShaderGroup getTheShaderGroup() {
        EntityRenderer a;
        return a.theShaderGroup;
    }

    public boolean isDrawBlockOutline() {
        EntityRenderer a;
        if (OpenGlHelper.shadersSupported && a.theShaderGroup != null) {
            return true;
        }
        return false;
    }

    public void loadShader(ResourceLocation a) {
        EntityRenderer a2;
        try {
            EntityRenderer entityRenderer = a2;
            EntityRenderer entityRenderer2 = a2;
            entityRenderer.theShaderGroup = new ShaderGroup(entityRenderer.mc.getTextureManager(), entityRenderer2.resourceManager, entityRenderer2.mc.getFramebuffer(), a);
            entityRenderer.theShaderGroup.createBindFramebuffers(a2.mc.leftClickCounter, a2.mc.tempDisplayHeight);
            a2.flag3 = true;
            return;
        }
        catch (IOException a3) {
            logger.warn(new StringBuilder().insert(0, "Failed to load shader: ").append(a).toString(), (Throwable)a3);
            EntityRenderer entityRenderer = a2;
            entityRenderer.debugViewDirection = intValue3;
            entityRenderer.flag3 = false;
            return;
        }
        catch (JsonSyntaxException a4) {
            logger.warn(new StringBuilder().insert(0, "Failed to load shader: ").append(a).toString(), (Throwable)a4);
            EntityRenderer entityRenderer = a2;
            entityRenderer.debugViewDirection = intValue3;
            entityRenderer.flag3 = false;
            return;
        }
    }

    public void method19() {
        float a;
        float a2;
        EntityRenderer entityRenderer;
        EntityRenderer a3;
        if (OpenGlHelper.shadersSupported && ShaderLinkHelper.getStaticShaderLinkHelper() == null) {
            ShaderLinkHelper.setNewStaticShaderLinkHelper();
        }
        EntityRenderer entityRenderer2 = a3;
        entityRenderer2.updateTorchFlicker();
        entityRenderer2.method22();
        entityRenderer2.torchFlickerX = entityRenderer2.fogColorBlue;
        entityRenderer2.smoothCamPartialTicks = entityRenderer2.smoothCamPitch;
        if (entityRenderer2.mc.gameSettings.flag25) {
            EntityRenderer entityRenderer3 = a3;
            entityRenderer = entityRenderer3;
            a2 = entityRenderer3.mc.gameSettings.chatOpacity * 0.6f + 0.2f;
            a = a2 * a2 * a2 * 8.0f;
            a3.fovModifierHand = entityRenderer3.mouseFilterXAxis.smooth(a3.bossColorModifierPrev, 0.05f * a);
            entityRenderer3.smoothCamYaw = entityRenderer3.mouseFilterYAxis.smooth(a3.floatValue2, 0.05f * a);
            entityRenderer3.bossColorModifier = 0.0f;
            entityRenderer3.bossColorModifierPrev = 0.0f;
            entityRenderer3.floatValue2 = 0.0f;
        } else {
            EntityRenderer entityRenderer4 = a3;
            entityRenderer = entityRenderer4;
            a3.fovModifierHand = 0.0f;
            entityRenderer4.smoothCamYaw = 0.0f;
            a3.mouseFilterXAxis.reset();
            entityRenderer4.mouseFilterYAxis.reset();
        }
        if (entityRenderer.mc.getRenderViewEntity() == null) {
            EntityRenderer entityRenderer5 = a3;
            entityRenderer5.mc.setRenderViewEntity(entityRenderer5.mc.thePlayer);
        }
        EntityRenderer entityRenderer6 = a3;
        a2 = entityRenderer6.mc.theWorld.getLightBrightness(new BlockPos(a3.mc.getRenderViewEntity()));
        a = (float)entityRenderer6.mc.gameSettings.intValue10 / 32.0f;
        float a4 = a2 * (1.0f - a) + a;
        entityRenderer6.fogColorBlue += (a4 - a3.fogColorBlue) * 0.1f;
        ++entityRenderer6.shaderIndex;
        entityRenderer6.itemRenderer.updateEquippedItem();
        entityRenderer6.method21();
        entityRenderer6.fogColor2 = entityRenderer6.fogColorRed;
        if (BossStatus.hasColorModifier) {
            EntityRenderer entityRenderer7 = a3;
            entityRenderer7.fogColorRed += 0.05f;
            if (entityRenderer7.fogColorRed > 1.0f) {
                a3.fogColorRed = 1.0f;
            }
            BossStatus.hasColorModifier = false;
            return;
        }
        if (a3.fogColorRed > 0.0f) {
            a3.fogColorRed -= 0.0125f;
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        EntityRenderer a2;
        if (a2.theShaderGroup != null) {
            a2.theShaderGroup.resetProjectionMatrix();
        }
        a2.theShaderGroup = null;
        if (a2.debugViewDirection != intValue3) {
            EntityRenderer entityRenderer = a2;
            entityRenderer.loadShader(shaderResourceLocations[entityRenderer.debugViewDirection]);
            return;
        }
        EntityRenderer entityRenderer = a2;
        entityRenderer.loadEntityShader(entityRenderer.mc.getRenderViewEntity());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method20(GuiMainMenu a) {
        try {
            Calendar a2;
            String a3 = null;
            Calendar calendar = a2 = Calendar.getInstance();
            Calendar calendar2 = a2;
            calendar.setTime(new Date());
            int a4 = calendar.get(5);
            int a5 = calendar.get(2) + 1;
            if (a4 == 8) {
                if (a5 == 4) {
                    a3 = "Happy birthday, OptiFine!";
                }
            }
            if (a4 == 14) {
                if (a5 == 8) {
                    a3 = "Happy birthday, sp614x!";
                }
            }
            if (a3 == null) {
                return;
            }
        }
        catch (Throwable a3) {
            // empty catch block
            return;
        }
        {
            Field[] a6 = GuiMainMenu.class.getDeclaredFields();
            for (int a7 = 0; a7 < a6.length; ++a7) {
                if (a6[a7].getType() != String.class) continue;
                a6[a7].setAccessible(true);
                a6[a7].set(a, a3);
                return;
            }
        }
    }

    private float getNightVisionBrightness(EntityLivingBase a, float a2) {
        int a3 = a.getActivePotionEffect(Potion.jump).getPotionID();
        if (a3 > 200) {
            return 1.0f;
        }
        return 0.7f + MathHelper.cos(((float)a3 - a2) * (float)Math.PI * 0.2f) * 0.3f;
    }

    public void renderRainSnow(float a) {
        EntityRenderer entityRenderer;
        Object a2;
        double a3;
        double a4;
        double a5;
        float a6;
        Entity a7;
        EntityRenderer a8;
        block19: {
            block18: {
                block17: {
                    Entity entity;
                    a7 = a8.mc.getRenderViewEntity();
                    a6 = a7.getEyeHeight();
                    Entity entity2 = a7;
                    a5 = a7.posX + (entity2.lastTickPosX - a7.posX) * (double)a;
                    a4 = entity2.entityRiderPitchDelta + (a7.motionY - a7.entityRiderPitchDelta) * (double)a + (double)a6;
                    a3 = a7.entityRiderYawDelta + (a7.posZ - a7.entityRiderYawDelta) * (double)a;
                    if (!(a7 instanceof EntityLivingBase) || !((EntityLivingBase)a7).canBeCollidedWith()) break block17;
                    a6 = (float)((double)a6 + 1.0);
                    GlStateManager.translate(0.0f, 0.3f, 0.0f);
                    if (a8.mc.gameSettings.useVbo) break block18;
                    a2 = new BlockPos(a7);
                    IBlockState a9 = a8.mc.theWorld.getBlockState((BlockPos)a2);
                    Block a10 = a9.getBlock();
                    if (ReflectionUtil.class70858.method311()) {
                        Object[] objectArray = new Object[4];
                        objectArray[0] = a8.mc.theWorld;
                        objectArray[1] = a2;
                        objectArray[2] = a9;
                        objectArray[3] = a7;
                        ReflectionUtil.method2660(ReflectionUtil.class70858, objectArray);
                        entity = a7;
                    } else {
                        if (a10 == Blocks.diamond_ore) {
                            int a11 = ((EnumFacing)((Object)a9.getValue(BlockBed.PART))).getIndex();
                            GlStateManager.clearColor(a11 * 90, 0.0f, 1.0f, 0.0f);
                        }
                        entity = a7;
                    }
                    Entity entity3 = a7;
                    GlStateManager.clearColor(entity.prevRotationYaw + (entity3.prevDistanceWalkedModified - entity3.prevRotationYaw) * a + 180.0f, 0.0f, -1.0f, 0.0f);
                    entityRenderer = a8;
                    Entity entity4 = a7;
                    GlStateManager.clearColor(entity4.entityCollisionReduction + (entity4.stepHeight - a7.entityCollisionReduction) * a, -1.0f, 0.0f, 0.0f);
                    break block19;
                }
                if (a8.mc.gameSettings.intValue23 > 0) {
                    EntityRenderer entityRenderer2 = a8;
                    EntityRenderer entityRenderer3 = a8;
                    double a12 = entityRenderer2.smoothCamPartialTicks + (entityRenderer2.smoothCamPitch - entityRenderer3.smoothCamPartialTicks) * a;
                    if (entityRenderer3.mc.gameSettings.useVbo) {
                        GlStateManager.translate(0.0f, 0.0f, (float)(-a12));
                    } else {
                        int a13;
                        Entity entity = a7;
                        float a14 = entity.prevDistanceWalkedModified;
                        float a15 = entity.stepHeight;
                        if (a8.mc.gameSettings.intValue23 == 2) {
                            a15 += 180.0f;
                        }
                        double a16 = (double)(-MathHelper.cos(a14 / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(a15 / 180.0f * (float)Math.PI)) * a12;
                        double a17 = (double)(MathHelper.sqrt_float(a14 / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(a15 / 180.0f * (float)Math.PI)) * a12;
                        double a18 = (double)(-MathHelper.cos(a15 / 180.0f * (float)Math.PI)) * a12;
                        int n = a13 = 0;
                        while (true) {
                            MovingObjectPosition a19;
                            if (n >= 8) break;
                            float a20 = (a13 & 1) * 2 - 1;
                            float a21 = (a13 >> 1 & 1) * 2 - 1;
                            float a22 = (a13 >> 2 & 1) * 2 - 1;
                            if ((a19 = a8.mc.theWorld.rayTraceBlocks(new Vec3(a5 + (double)(a20 *= 0.1f), a4 + (double)(a21 *= 0.1f), a3 + (double)(a22 *= 0.1f)), new Vec3(a5 - a16 + (double)a20 + (double)a22, a4 - a18 + (double)a21, a3 - a17 + (double)a22))) != null) {
                                double d;
                                double a23 = a19.hitVec.distanceTo(new Vec3(a5, a4, a3));
                                if (d < a12 && !Class2798.viewClip.isEnabled()) {
                                    a12 = a23;
                                }
                            }
                            n = ++a13;
                        }
                        if (a8.mc.gameSettings.intValue23 == 2) {
                            GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
                        }
                        Entity entity5 = a7;
                        GlStateManager.clearColor(entity5.stepHeight - a15, 1.0f, 0.0f, 0.0f);
                        GlStateManager.clearColor(entity5.prevDistanceWalkedModified - a14, 0.0f, 1.0f, 0.0f);
                        GlStateManager.translate(0.0f, 0.0f, (float)(-a12));
                        GlStateManager.clearColor(a14 - a7.prevDistanceWalkedModified, 0.0f, 1.0f, 0.0f);
                        GlStateManager.clearColor(a15 - a7.stepHeight, 1.0f, 0.0f, 0.0f);
                    }
                } else {
                    GlStateManager.translate(0.0f, 0.0f, -0.1f);
                }
            }
            entityRenderer = a8;
        }
        if (!entityRenderer.mc.gameSettings.useVbo) {
            Entity entity = a7;
            Entity entity6 = a7;
            GlStateManager.clearColor(entity.entityCollisionReduction + (entity.stepHeight - entity6.entityCollisionReduction) * a, 1.0f, 0.0f, 0.0f);
            if (entity6 instanceof EntityAnimal) {
                a2 = (EntityAnimal)a7;
                GlStateManager.clearColor(((EntityAnimal)a2).limbSwing + (((EntityAnimal)a2).FLEEING_SPEED_MODIFIER - ((EntityAnimal)a2).limbSwing) * a + 180.0f, 0.0f, 1.0f, 0.0f);
            } else {
                Entity entity7 = a7;
                if (Wrapper.mc.gameSettings.keyBindInventory.pressed) {
                    Entity entity8 = a7;
                    GlStateManager.clearColor(entity7.prevRotationYaw + (entity8.prevDistanceWalkedModified - entity8.prevRotationYaw) * a, 0.0f, 1.0f, 0.0f);
                } else {
                    Entity entity9 = a7;
                    GlStateManager.clearColor(entity7.prevRotationYaw + (entity9.prevDistanceWalkedModified - entity9.prevRotationYaw) * a + 180.0f, 0.0f, 1.0f, 0.0f);
                }
            }
        }
        GlStateManager.translate(0.0f, -a6, 0.0f);
        Entity entity = a7;
        a5 = entity.posX + (a7.lastTickPosX - a7.posX) * (double)a;
        Entity entity10 = a7;
        a4 = entity.entityRiderPitchDelta + (entity10.motionY - a7.entityRiderPitchDelta) * (double)a + (double)a6;
        a3 = entity10.entityRiderYawDelta + (a7.posZ - a7.entityRiderYawDelta) * (double)a;
        a8.useShader = a8.mc.renderGlobal.hasCloudFog(a5, a4, a3, a);
    }

    private FloatBuffer setFogColorBuffer(float f, float f2, float f3, float f4) {
        EntityRenderer a;
        Buffer buffer = this.fogColorBuffer.clear();
        EntityRenderer entityRenderer = a;
        this.fogColorBuffer.put(f).put(f2).put(f3).put(f4);
        entityRenderer.fogColorBuffer.flip();
        return entityRenderer.fogColorBuffer;
    }

    private void method21() {
        EntityRenderer a;
        float a2 = a.mc.theWorld.getThunderStrength(1.0f);
        if (!SystemInfo.method2540()) {
            a2 /= 2.0f;
        }
        if (a2 != 0.0f && SystemInfo.method2572()) {
            int a3;
            EntityRenderer entityRenderer = a;
            EntityRenderer entityRenderer2 = a;
            entityRenderer.random.setSeed((long)entityRenderer2.shaderIndex * 312987231L);
            Entity a4 = entityRenderer.mc.getRenderViewEntity();
            WorldClient a5 = entityRenderer2.mc.theWorld;
            BlockPos a6 = new BlockPos(a4);
            int a7 = 10;
            double a8 = 0.0;
            double a9 = 0.0;
            double a10 = 0.0;
            int a11 = 0;
            int a12 = (int)(100.0f * a2 * a2);
            if (entityRenderer.mc.gameSettings.streamChatUserFilter == 1) {
                a12 >>= 1;
            } else if (a.mc.gameSettings.streamChatUserFilter == 2) {
                a12 = 0;
            }
            int n = a3 = 0;
            while (n < a12) {
                WorldClient worldClient = a5;
                BlockPos a13 = worldClient.getPrecipitationHeight(a6.add(a.random.nextInt(a7) - a.random.nextInt(a7), 0, a.random.nextInt(a7) - a.random.nextInt(a7)));
                BiomeGenBase a14 = worldClient.getBiomeGenForCoords(a13);
                BlockPos a15 = a13.up();
                Block a16 = worldClient.getBlockState(a15).getBlock();
                if (a13.getX() <= a6.getX() + a7 && a13.getX() >= a6.getX() - a7 && a14.canSpawnLightningBolt() && a14.getFloatTemperature(a13) >= 0.15f) {
                    EntityRenderer entityRenderer3 = a;
                    double a17 = entityRenderer3.random.nextDouble();
                    double a18 = entityRenderer3.random.nextDouble();
                    if (a16.getMaterial() == Material.carpet) {
                        a.mc.theWorld.spawnParticle(EnumParticleTypes.SLIME, (double)a13.getY() + a17, (double)((float)a13.getX() + 0.1f) - a16.getBlockBoundsMinZ(), (double)a13.getZ() + a18, 0.0, 0.0, 0.0, new int[0]);
                    } else if (a16.getMaterial() != Material.clay) {
                        a16.setBlockBoundsBasedOnState(a5, a15);
                        if (a.random.nextInt(++a11) == 0) {
                            BlockPos blockPos = a15;
                            a8 = (double)blockPos.getY() + a17;
                            a9 = (double)((float)blockPos.getX() + 0.1f) + a16.getBlockBoundsMinY() - 1.0;
                            a10 = (double)blockPos.getZ() + a18;
                        }
                        a.mc.theWorld.spawnParticle(EnumParticleTypes.FOOTSTEP, (double)a15.getY() + a17, (double)((float)a15.getX() + 0.1f) + a16.getBlockBoundsMinY(), (double)a15.getZ() + a18, 0.0, 0.0, 0.0, new int[0]);
                    }
                }
                n = ++a3;
            }
            if (a11 > 0) {
                int n2 = a.intValue2;
                a.intValue2 = n2 + 1;
                if (a.random.nextInt(3) < n2) {
                    a.intValue2 = 0;
                    if (a9 > (double)(a6.getX() + 1) && a5.getPrecipitationHeight(a6).getX() > MathHelper.floor_float(a6.getX())) {
                        a.mc.theWorld.playSound(a8, a9, a10, "ambient.weather.rain", 0.1f, 0.5f, false);
                        return;
                    }
                    a.mc.theWorld.playSound(a8, a9, a10, "ambient.weather.rain", 0.2f, 1.0f, false);
                }
            }
        }
    }

    private void setupFog(int a, float a2) {
        EntityRenderer a3;
        Entity a4 = a3.mc.getRenderViewEntity();
        boolean a5 = false;
        a3.flag = false;
        if (a4 instanceof EntityPlayer) {
            a5 = ((EntityPlayer)a4).capabilities.isCreativeMode;
        }
        EntityRenderer entityRenderer = a3;
        EntityRenderer entityRenderer2 = a3;
        GL11.glFog((int)2918, (FloatBuffer)entityRenderer2.setFogColorBuffer(entityRenderer.smoothCamFilterX, entityRenderer.floatValue, entityRenderer2.fogColorGreen, 1.0f));
        GL11.glNormal3f((float)0.0f, (float)-1.0f, (float)0.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        Block a6 = ActiveRenderInfo.getBlockAtEntityViewpoint(a3.mc.theWorld, a4, a2);
        Object[] objectArray = new Object[5];
        objectArray[0] = a3;
        objectArray[1] = a4;
        objectArray[2] = a6;
        objectArray[3] = Float.valueOf(a2);
        objectArray[4] = Float.valueOf(0.1f);
        Object a7 = ReflectionUtil.method2657(ReflectionUtil.class21772, objectArray);
        if (ReflectionUtil.method2670(a7)) {
            float a8 = ReflectionUtil.method2663(a7, ReflectionUtil.class4912, 0.0f);
            GL11.glFogf((int)2914, (float)a8);
        } else if (a4 instanceof EntityLivingBase && ((EntityLivingBase)a4).isPotionActive(Potion.blindness)) {
            float a9 = 5.0f;
            int a10 = ((EntityLivingBase)a4).getActivePotionEffect(Potion.blindness).getPotionID();
            if (a10 < 20) {
                a9 = 5.0f + (a3.fovModifierHandPrev - 5.0f) * (1.0f - (float)a10 / 20.0f);
            }
            GlStateManager.setActiveTexture(9729);
            if (a == -1) {
                GlStateManager.setFogStart(0.0f);
                GlStateManager.setFogEnd(a9 * 0.8f);
            } else {
                GlStateManager.setFogStart(a9 * 0.25f);
                GlStateManager.setFogEnd(a9);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance && SystemInfo.method2616()) {
                GL11.glFogi((int)34138, (int)34139);
            }
        } else if (a3.useShader) {
            GlStateManager.setActiveTexture(2048);
            GlStateManager.setFogDensity(0.1f);
        } else if (a6.getMaterial() == Material.coral) {
            GlStateManager.setActiveTexture(2048);
            if (a4 instanceof EntityLivingBase && ((EntityLivingBase)a4).isPotionActive(Potion.invisibility)) {
                GlStateManager.setFogDensity(0.01f);
            } else {
                GlStateManager.setFogDensity(0.1f - (float)EnchantmentHelper.getDepthStriderModifier(a4) * 0.03f);
            }
            if (SystemInfo.method2494()) {
                GL11.glFogf((int)2914, (float)0.02f);
            }
        } else if (a6.getMaterial() == Material.carpet) {
            GlStateManager.setActiveTexture(2048);
            GlStateManager.setFogDensity(2.0f);
        } else {
            float a11 = a3.fovModifierHandPrev;
            a3.flag = true;
            GlStateManager.setActiveTexture(9729);
            if (a == -1) {
                GlStateManager.setFogStart(0.0f);
                GlStateManager.setFogEnd(a11);
            } else {
                GlStateManager.setFogStart(a11 * SystemInfo.method2593());
                GlStateManager.setFogEnd(a11);
            }
            if (GLContext.getCapabilities().GL_NV_fog_distance) {
                if (SystemInfo.method2616()) {
                    GL11.glFogi((int)34138, (int)34139);
                }
                if (SystemInfo.method2591()) {
                    GL11.glFogi((int)34138, (int)34140);
                }
            }
            if (a3.mc.theWorld.provider.doesXZShowFog((int)a4.lastTickPosX, (int)a4.posZ)) {
                GlStateManager.setFogStart(a11 * 0.05f);
                GlStateManager.setFogEnd(a11);
            }
            if (ReflectionUtil.class70838.method311()) {
                Object[] objectArray2 = new Object[6];
                objectArray2[0] = a3;
                objectArray2[1] = a4;
                objectArray2[2] = a6;
                objectArray2[3] = Float.valueOf(a2);
                objectArray2[4] = a;
                objectArray2[5] = Float.valueOf(a11);
                ReflectionUtil.method2660(ReflectionUtil.class70838, objectArray2);
            }
        }
        GlStateManager.disableColorLogic();
        GlStateManager.method3220();
        GlStateManager.colorMaterial(1028, 4608);
    }

    /*
     * Unable to fully structure code
     */
    public void renderWorld(float a, long a) {
        block21: {
            block20: {
                block18: {
                    block19: {
                        a.<clinit>();
                        a = Display.isActive();
                        if (a || !a.mc.gameSettings.showDebugProfilerChart) break block18;
                        if (!a.mc.gameSettings.flag21) break block19;
                        if (Mouse.isButtonDown((int)1)) break block18;
                    }
                    if (Minecraft.getSystemTime() - a.longValue2 <= 500L) break block20;
                    v0 = a;
                    v1 = v0;
                    v0.mc.setIngameFocus();
                    break block21;
                }
                a.longValue2 = Minecraft.getSystemTime();
            }
            v1 = a;
        }
        v1.mc.mcProfiler.endStartSection("mouse");
        if (a && Minecraft.inGameHasFocus && a.mc.skipRenderWorld && !Mouse.isInsideWindow()) {
            Mouse.setGrabbed((boolean)false);
            Mouse.setCursorPosition((int)(Display.getWidth() / 2), (int)(Display.getHeight() / 2));
            Mouse.setGrabbed((boolean)true);
        }
        if (!a.mc.skipRenderWorld || !a) ** GOTO lbl62
        v2 = a;
        v2.mc.mouseHelper.grabMouseCursor();
        a = v2.mc.gameSettings.chatOpacity * 0.6f + 0.2f;
        a = a * a * a * 8.0f;
        a = (float)v2.mc.mouseHelper.deltaX * a;
        a = (float)v2.mc.mouseHelper.deltaY * a;
        a = 1;
        if (v2.mc.gameSettings.flag39) {
            a = -1;
        }
        if (a.mc.gameSettings.flag25) {
            v3 = a;
            v4 = v3;
            v5 = a;
            a.bossColorModifierPrev += a;
            v5.floatValue2 += a;
            a = a - a.bossColorModifier;
            v3.bossColorModifier = a;
            a = v5.fovModifierHand * a;
            a = v3.smoothCamYaw * a;
            v3.mc.thePlayer.setSize(a, a * (float)a);
        } else {
            v6 = a;
            v6.bossColorModifierPrev = 0.0f;
            v6.floatValue2 = 0.0f;
            a.mc.thePlayer.setSize(a, a * (float)a);
lbl62:
            // 2 sources

            v4 = a;
        }
        v4.mc.mcProfiler.<clinit>();
        if (!a.mc.integratedServerIsRunning) {
            v7 = a;
            EntityRenderer.debugView = v7.mc.gameSettings.flag9;
            a = new ScaledResolution(a.mc);
            a = a.getScaledWidth();
            a = a.getScaleFactor();
            v8 = a;
            a = Mouse.getX() * a / v8.mc.leftClickCounter;
            v9 = a;
            a = v9 - Mouse.getY() * v9 / a.mc.tempDisplayHeight - 1;
            a = v7.mc.gameSettings.intValue5;
            if (v8.mc.theWorld != null) {
                v10 = a;
                v10.mc.mcProfiler.endStartSection("level");
                a = Math.min(Minecraft.method2804(), a);
                a = Math.max(a, 60);
                a = System.nanoTime() - a;
                a = Math.max((long)(1000000000 / a / 4) - a, 0L);
                v10.updateCameraAndRender(a, System.nanoTime() + a);
                if (OpenGlHelper.shadersSupported) {
                    v11 = a;
                    v11.mc.renderGlobal.setDisplayListEntitiesDirty();
                    if (v11.theShaderGroup != null && a.flag3) {
                        GlStateManager.matrixMode(5890);
                        GlStateManager.disableRescaleNormal();
                        GlStateManager.enablePolygonOffset();
                        a.theShaderGroup.loadShaderGroup(a);
                        GlStateManager.pushMatrix();
                    }
                    a.mc.getFramebuffer().bindFramebuffer(true);
                }
                v12 = a;
                v12.renderEndNanoTime = System.nanoTime();
                v12.mc.mcProfiler.startSection("gui");
                if (!v12.mc.gameSettings.fullScreen || a.mc.currentScreen != null) {
                    GlStateManager.alphaFunc(516, 0.1f);
                    v13 = a;
                    v13.mc.ingameGUI.renderGameOverlay(a);
                    if (v13.mc.gameSettings.fboEnable && !a.mc.gameSettings.flag10) {
                        SystemInfo.method2602();
                    }
                    if (a.mc.gameSettings.flag10) {
                        Class1305.method2370(a);
                    }
                }
                v14 = a;
                v15 = v14;
                v14.mc.mcProfiler.<clinit>();
            } else {
                GlStateManager.viewport(0, 0, a.mc.leftClickCounter, a.mc.tempDisplayHeight);
                GlStateManager.matrixMode(5889);
                GlStateManager.enablePolygonOffset();
                GlStateManager.matrixMode(5888);
                GlStateManager.enablePolygonOffset();
                v16 = a;
                v15 = v16;
                v16.disableLightmap();
                v16.renderEndNanoTime = System.nanoTime();
            }
            if (v15.mc.currentScreen != null) {
                GlStateManager.deleteTexture(256);
                try {
                    if (ReflectionUtil.class7089.method311()) {
                        v17 = new Object[4];
                        v17[0] = a.mc.currentScreen;
                        v17[1] = a;
                        v17[2] = a;
                        v17[3] = Float.valueOf(a);
                        ReflectionUtil.method2660(ReflectionUtil.class7089, v17);
                    } else {
                        a.mc.currentScreen.drawScreen(a, a, a);
                    }
                }
                catch (Throwable a) {
                    a = CrashReport.makeCrashReport(a, "Rendering screen");
                    var13_20 = a.makeCategory("Screen render details");
                    v18 = a;
                    a.addCrashSectionCallable("Screen name", new EntityRenderer$2(a));
                    v18.addCrashSectionCallable("Mouse location", new EntityRenderer$3(a, a, a));
                    v18.addCrashSectionCallable("Screen size", new EntityRenderer$4(a, a));
                    throw new ReportedException(a);
                }
            }
        }
        v19 = a;
        v19.updateRenderer();
        v19.switchUseShader();
        Class1305.method2374();
        if (v19.mc.gameSettings.invertMouse) {
            a.mc.gameSettings.useNativeTransport = true;
        }
    }

    public MapItemRenderer getMapItemRenderer() {
        EntityRenderer a;
        return a.theMapItemRenderer;
    }

    private void updateFogColor(float a) {
        EntityRenderer a2;
        if (a2.mc.getRenderViewEntity() instanceof EntityPlayer) {
            EntityPlayer a3;
            EntityPlayer entityPlayer = a3 = (EntityPlayer)a2.mc.getRenderViewEntity();
            float a4 = a3.isSwingInProgress - entityPlayer.rotationYaw;
            float a5 = -(a3.isSwingInProgress + a4 * a);
            EntityPlayer entityPlayer2 = a3;
            float a6 = entityPlayer.renderOffsetX + (entityPlayer2.prevCameraYaw - entityPlayer2.renderOffsetX) * a;
            EntityPlayer entityPlayer3 = a3;
            int a7 = a3.lastXPSound + (entityPlayer3.prevRenderYawOffset - entityPlayer3.lastXPSound) * a;
            if (!Flux.realbobbing.getValue().booleanValue()) {
                GlStateManager.translate(MathHelper.cos(a5 * (float)Math.PI) * a6 * 0.5f, -Math.abs(MathHelper.sqrt_float(a5 * (float)Math.PI) * a6), 0.0f);
            }
            GlStateManager.clearColor(MathHelper.cos(a5 * (float)Math.PI) * a6 * 3.0f, 0.0f, 0.0f, 1.0f);
            GlStateManager.clearColor(Math.abs(MathHelper.sqrt_float(a5 * (float)Math.PI - 0.2f) * a6) * 5.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(a7, 1.0f, 0.0f, 0.0f);
        }
    }

    private void method22() {
        EntityRenderer a;
        EntityRenderer entityRenderer = a;
        entityRenderer.floatValue3 = (float)((double)entityRenderer.floatValue3 + (Math.random() - Math.random()) * Math.random() * Math.random());
        a.floatValue3 = (float)((double)entityRenderer.floatValue3 * 0.9);
        EntityRenderer entityRenderer2 = a;
        a.torchFlickerDX += (entityRenderer2.floatValue3 - entityRenderer2.torchFlickerDX) * 1.0f;
        a.anaglyphEnable = true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public void renderHand(float a, int a2) {
        float f;
        EntityRenderer a3;
        a3.fovModifierHandPrev = a3.mc.gameSettings.intValue10 * 16;
        if (SystemInfo.method2616()) {
            a3.fovModifierHandPrev *= 0.95f;
        }
        if (SystemInfo.method2591()) {
            a3.fovModifierHandPrev *= 0.83f;
        }
        GlStateManager.matrixMode(5889);
        GlStateManager.enablePolygonOffset();
        float a4 = 0.07f;
        if (a3.mc.gameSettings.flag9) {
            GlStateManager.translate((float)(-(a2 * 2 - 1)) * a4, 0.0f, 0.0f);
        }
        EntityRenderer entityRenderer = a3;
        entityRenderer.thirdPersonDistanceTemp = entityRenderer.fovModifierHandPrev * 2.0f;
        if (entityRenderer.thirdPersonDistanceTemp < 173.0f) {
            a3.thirdPersonDistanceTemp = 173.0f;
        }
        if (a3.mc.theWorld.provider.getAverageGroundLevel() == 1) {
            a3.thirdPersonDistanceTemp = 256.0f;
        }
        if (a3.cameraPitch != 1.0) {
            EntityRenderer entityRenderer2 = a3;
            GlStateManager.translate((float)a3.cameraZoom, (float)(-entityRenderer2.cameraYaw), 0.0f);
            GlStateManager.translate(entityRenderer2.cameraPitch, a3.cameraPitch, 1.0);
        }
        Project.gluPerspective((float)a3.getFOVModifier(a, true), (float)((float)a3.mc.leftClickCounter / (float)a3.mc.tempDisplayHeight), (float)0.05f, (float)a3.thirdPersonDistanceTemp);
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        if (a3.mc.gameSettings.flag9) {
            GlStateManager.translate((float)(a2 * 2 - 1) * 0.1f, 0.0f, 0.0f);
        }
        EntityRenderer entityRenderer3 = a3;
        entityRenderer3.orientCamera(a);
        if (entityRenderer3.mc.gameSettings.flag18) {
            a3.updateFogColor(a);
        }
        float a5 = a3.mc.thePlayer.prevTimeInPortal + (a3.mc.thePlayer.lastReportedPitch - a3.mc.thePlayer.prevTimeInPortal) * a;
        if (f > 0.0f) {
            int a6 = 20;
            if (a3.mc.thePlayer.isPotionActive(Potion.field_180148_B)) {
                a6 = 7;
            }
            float f2 = a5;
            float a7 = 5.0f / (f2 * f2 + 5.0f) - a5 * 0.04f;
            a7 *= a7;
            EntityRenderer entityRenderer4 = a3;
            GlStateManager.clearColor(((float)entityRenderer4.shaderIndex + a) * (float)a6, 0.0f, 1.0f, 1.0f);
            GlStateManager.scale(1.0f / a7, 1.0f, 1.0f);
            GlStateManager.clearColor(-((float)entityRenderer4.shaderIndex + a) * (float)a6, 0.0f, 1.0f, 1.0f);
        }
        EntityRenderer entityRenderer5 = a3;
        entityRenderer5.renderRainSnow(a);
        if (!entityRenderer5.cloudFog) return;
        switch (a3.rendererUpdateCount) {
            case 0: {
                GlStateManager.clearColor(90.0f, 0.0f, 1.0f, 0.0f);
                return;
            }
            case 1: {
                GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
                return;
            }
            case 2: {
                GlStateManager.clearColor(-90.0f, 0.0f, 1.0f, 0.0f);
                return;
            }
            case 3: {
                GlStateManager.clearColor(90.0f, 1.0f, 0.0f, 0.0f);
                return;
            }
            case 4: {
                GlStateManager.clearColor(-90.0f, 1.0f, 0.0f, 0.0f);
                return;
            }
        }
    }
}

