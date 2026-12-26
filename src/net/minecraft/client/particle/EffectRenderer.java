/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.particle;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.particle.Barrier$Factory;
import net.minecraft.client.particle.EffectRenderer$1;
import net.minecraft.client.particle.EffectRenderer$2;
import net.minecraft.client.particle.EffectRenderer$4;
import net.minecraft.client.particle.EntityAuraFX$Factory;
import net.minecraft.client.particle.EntityAuraFX$HappyVillagerFactory;
import net.minecraft.client.particle.EntityBlockDustFX$Factory;
import net.minecraft.client.particle.EntityBreakingFX$Factory;
import net.minecraft.client.particle.EntityBreakingFX$SlimeFactory;
import net.minecraft.client.particle.EntityBreakingFX$SnowballFactory;
import net.minecraft.client.particle.EntityBubbleFX$Factory;
import net.minecraft.client.particle.EntityCloudFX$Factory;
import net.minecraft.client.particle.EntityCrit2FX$Factory;
import net.minecraft.client.particle.EntityCrit2FX$MagicFactory;
import net.minecraft.client.particle.EntityCritFX$Factory;
import net.minecraft.client.particle.EntityDiggingFX;
import net.minecraft.client.particle.EntityDiggingFX$Factory;
import net.minecraft.client.particle.EntityDropParticleFX$LavaFactory;
import net.minecraft.client.particle.EntityDropParticleFX$WaterFactory;
import net.minecraft.client.particle.EntityEnchantmentTableParticleFX$EnchantmentTable;
import net.minecraft.client.particle.EntityExplodeFX$Factory;
import net.minecraft.client.particle.EntityFX;
import net.minecraft.client.particle.EntityFirework$Factory;
import net.minecraft.client.particle.EntityFirework$SparkFX;
import net.minecraft.client.particle.EntityFishWakeFX$Factory;
import net.minecraft.client.particle.EntityFlameFX$Factory;
import net.minecraft.client.particle.EntityFootStepFX$Factory;
import net.minecraft.client.particle.EntityHeartFX$AngryVillagerFactory;
import net.minecraft.client.particle.EntityHeartFX$Factory;
import net.minecraft.client.particle.EntityHugeExplodeFX$Factory;
import net.minecraft.client.particle.EntityLargeExplodeFX$Factory;
import net.minecraft.client.particle.EntityLavaFX$Factory;
import net.minecraft.client.particle.EntityNoteFX$Factory;
import net.minecraft.client.particle.EntityParticleEmitter;
import net.minecraft.client.particle.EntityPortalFX$Factory;
import net.minecraft.client.particle.EntityRainFX$Factory;
import net.minecraft.client.particle.EntityReddustFX$Factory;
import net.minecraft.client.particle.EntitySmokeFX$Factory;
import net.minecraft.client.particle.EntitySnowShovelFX$Factory;
import net.minecraft.client.particle.EntitySpellParticleFX$AmbientMobFactory;
import net.minecraft.client.particle.EntitySpellParticleFX$Factory;
import net.minecraft.client.particle.EntitySpellParticleFX$InstantFactory;
import net.minecraft.client.particle.EntitySpellParticleFX$MobFactory;
import net.minecraft.client.particle.EntitySpellParticleFX$WitchFactory;
import net.minecraft.client.particle.EntitySplashFX$Factory;
import net.minecraft.client.particle.EntitySuspendFX$Factory;
import net.minecraft.client.particle.IParticleFactory;
import net.minecraft.client.particle.MobAppearance$Factory;
import net.minecraft.client.renderer.ActiveRenderInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureMap$1;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovementInput;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.SystemInfo;

public class EffectRenderer {
    private static final ResourceLocation particleTextures;
    private TextureManager renderer;
    private List particleEmitters;
    public World worldObj;
    private Map particleTypes;
    private Random rand;
    private List[][] fxLayers = new List[4][];

    private void updateEffectLayer(int a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            EffectRenderer a3;
            if (n >= 2) break;
            EffectRenderer effectRenderer = a3;
            effectRenderer.updateEffectAlphaLayer(effectRenderer.fxLayers[a][a2++]);
            n = a2;
        }
    }

    private void registerVanillaParticles() {
        EffectRenderer a;
        EffectRenderer effectRenderer = a;
        effectRenderer.registerParticle(EnumParticleTypes.VILLAGER_ANGRY.getArgumentCount(), new EntityExplodeFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.ENCHANTMENT_TABLE.getArgumentCount(), new EntityBubbleFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SPELL_MOB_AMBIENT.getArgumentCount(), new EntitySplashFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.DRIP_WATER.getArgumentCount(), new EntityFishWakeFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.FOOTSTEP.getArgumentCount(), new EntityRainFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.TOWN_AURA.getArgumentCount(), new EntitySuspendFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.CRIT.getArgumentCount(), new EntityAuraFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.BARRIER.getArgumentCount(), new EntityCrit2FX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SPELL_WITCH.getArgumentCount(), new EntityCrit2FX$MagicFactory());
        effectRenderer.registerParticle(EnumParticleTypes.SLIME.getArgumentCount(), new EntitySmokeFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.ITEM_CRACK.getArgumentCount(), new EntityCritFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SNOW_SHOVEL.getArgumentCount(), new EntitySpellParticleFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.HEART.getArgumentCount(), new EntitySpellParticleFX$InstantFactory());
        effectRenderer.registerParticle(EnumParticleTypes.SPELL_INSTANT.getArgumentCount(), new EntitySpellParticleFX$MobFactory());
        effectRenderer.registerParticle(EnumParticleTypes.SUSPENDED_DEPTH.getArgumentCount(), new EntitySpellParticleFX$AmbientMobFactory());
        effectRenderer.registerParticle(EnumParticleTypes.PORTAL.getArgumentCount(), new EntitySpellParticleFX$WitchFactory());
        effectRenderer.registerParticle(EnumParticleTypes.BLOCK_CRACK.getArgumentCount(), new EntityDropParticleFX$WaterFactory());
        effectRenderer.registerParticle(EnumParticleTypes.SPELL_MOB.getArgumentCount(), new EntityDropParticleFX$LavaFactory());
        effectRenderer.registerParticle(EnumParticleTypes.NOTE.getArgumentCount(), new EntityHeartFX$AngryVillagerFactory());
        effectRenderer.registerParticle(EnumParticleTypes.MOB_APPEARANCE.getArgumentCount(), new EntityAuraFX$HappyVillagerFactory());
        effectRenderer.registerParticle(EnumParticleTypes.EXPLOSION_HUGE.getArgumentCount(), new EntityAuraFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SNOWBALL.getArgumentCount(), new EntityNoteFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.FIREWORKS_SPARK.getArgumentCount(), new EntityPortalFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.CLOUD.getArgumentCount(), new EntityEnchantmentTableParticleFX$EnchantmentTable());
        effectRenderer.registerParticle(EnumParticleTypes.BLOCK_DUST.getArgumentCount(), new EntityFlameFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.EXPLOSION_LARGE.getArgumentCount(), new EntityLavaFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SUSPENDED.getArgumentCount(), new EntityFootStepFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SMOKE_LARGE.getArgumentCount(), new EntityCloudFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.SMOKE_NORMAL.getArgumentCount(), new EntityReddustFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.FLAME.getArgumentCount(), new EntityBreakingFX$SnowballFactory());
        effectRenderer.registerParticle(EnumParticleTypes.WATER_SPLASH.getArgumentCount(), new EntitySnowShovelFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.VILLAGER_HAPPY.getArgumentCount(), new EntityBreakingFX$SlimeFactory());
        effectRenderer.registerParticle(EnumParticleTypes.SPELL.getArgumentCount(), new EntityHeartFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.WATER_DROP.getArgumentCount(), new Barrier$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.WATER_WAKE.getArgumentCount(), new EntityBreakingFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.REDSTONE.getArgumentCount(), new EntityDiggingFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.ITEM_TAKE.getArgumentCount(), new EntityBlockDustFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.LAVA.getArgumentCount(), new EntityHugeExplodeFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.EXPLOSION_NORMAL.getArgumentCount(), new EntityLargeExplodeFX$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.WATER_BUBBLE.getArgumentCount(), new EntityFirework$Factory());
        effectRenderer.registerParticle(EnumParticleTypes.DRIP_LAVA.getArgumentCount(), new MobAppearance$Factory());
    }

    public void registerParticle(int a, IParticleFactory a2) {
        EffectRenderer a3;
        a3.particleTypes.put(a, a2);
    }

    public void addEffect(EntityFX a) {
        EffectRenderer a2;
        a2.moveToLayer(a, 1, 0);
    }

    private void updateEffectAlphaLayer(List a) {
        int a2;
        ArrayList a3 = Lists.newArrayList();
        int n = a2 = 0;
        while (n < a.size()) {
            EffectRenderer a4;
            EntityFX a5;
            EntityFX entityFX = a5 = (EntityFX)a.get(a2);
            a4.moveToNoAlphaLayer(entityFX);
            if (entityFX.particleScale != false) {
                a3.add(a5);
            }
            n = ++a2;
        }
        a.removeAll(a3);
    }

    /*
     * WARNING - void declaration
     */
    public void clearEffects(World world) {
        EffectRenderer a;
        int a2;
        void a3;
        a.worldObj = a3;
        int n = a2 = 0;
        while (true) {
            int a4;
            if (n >= 4) break;
            int n2 = a4 = 0;
            while (true) {
                if (n2 >= 2) break;
                a.fxLayers[a2][a4++].clear();
                n2 = a4;
            }
            n = ++a2;
        }
        a.particleEmitters.clear();
    }

    public void tickParticle(EntityFX a) {
        EffectRenderer a2;
        a2.moveToLayer(a, 0, 1);
    }

    public static void updateEffects() {
        particleTextures = new ResourceLocation("textures/particle/particles.png");
    }

    public void method1841(BlockPos a, MovingObjectPosition a2) {
        EffectRenderer a3;
        Block a4 = a3.worldObj.getBlockState(a).getBlock();
        Object[] objectArray = new Object[3];
        objectArray[0] = a3.worldObj;
        objectArray[1] = a2;
        objectArray[2] = a3;
        boolean a5 = ReflectionUtil.method2674(a4, ReflectionUtil.class70829, objectArray);
        if (a4 != null && !a5) {
            a3.addBlockHitEffects(a, a2.sideHit);
        }
    }

    public String getStatistics() {
        int a;
        int a2 = 0;
        int n = a = 0;
        while (true) {
            int a3;
            if (n >= 4) break;
            int n2 = a3 = 0;
            while (true) {
                EffectRenderer a4;
                if (n2 >= 2) break;
                List list = a4.fxLayers[a][a3];
                a2 += list.size();
                n2 = ++a3;
            }
            n = ++a;
        }
        return new StringBuilder().insert(0, "").append(a2).toString();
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

    public void moveToAlphaLayer(EntityFX a) {
        if (a != null && (!(a instanceof EntityFirework$SparkFX) || SystemInfo.method2554())) {
            EffectRenderer a2;
            EntityFX entityFX = a;
            int a3 = entityFX.getFXLayer();
            int a4 = entityFX.getGreenColorF() != 1.0f ? 0 : 1;
            if (a2.fxLayers[a3][a4].size() >= 4000) {
                a2.fxLayers[a3][a4].remove(0);
            }
            a2.fxLayers[a3][a4].add(a);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void moveToNoAlphaLayer(EntityFX a) {
        try {
            a.onUpdate();
            return;
        }
        catch (Throwable a2) {
            void a3;
            EffectRenderer a4;
            CrashReport a5 = CrashReport.makeCrashReport(a2, MovementInput.method163("5o\u0002m\bh\u0006&1g\u0013r\be\rc"));
            CrashReportCategory a6 = a5.makeCategory("Particle being ticked");
            int n = a.getFXLayer();
            CrashReportCategory crashReportCategory = a6;
            crashReportCategory.addCrashSectionCallable(MovementInput.method163("1g\u0013r\be\rc"), new EffectRenderer$1(a4, a));
            crashReportCategory.addCrashSectionCallable("Particle Type", new EffectRenderer$4(a4, (int)a3));
            throw new ReportedException(a5);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void renderParticles(Entity a, float a2) {
        int a3;
        float a4 = ActiveRenderInfo.getRotationX();
        float a5 = ActiveRenderInfo.getRotationYZ();
        float a6 = ActiveRenderInfo.getRotationZ();
        float a7 = ActiveRenderInfo.getRotationXY();
        float f = ActiveRenderInfo.getRotationXZ();
        Entity entity = a;
        EntityFX.interpPosZ = entity.motionX + (a.lastTickPosX - a.motionX) * (double)a2;
        Entity entity2 = a;
        EntityFX.interpPosY = entity.lastTickPosY + (entity2.motionY - a.lastTickPosY) * (double)a2;
        EntityFX.interpPosX = entity2.prevPosZ + (a.posZ - a.prevPosZ) * (double)a2;
        GlStateManager.enableFog();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.alphaFunc(516, 0.003921569f);
        int n = a3 = 0;
        block9: while (true) {
            int a8;
            if (n >= 3) {
                GlStateManager.depthMask(true);
                GlStateManager.<clinit>();
                GlStateManager.alphaFunc(516, 0.1f);
                return;
            }
            int a9 = a3;
            int n2 = a8 = 0;
            while (true) {
                block14: {
                    int n3;
                    int a10;
                    void a11;
                    Tessellator a12;
                    EffectRenderer a13;
                    block15: {
                        block13: {
                            int n4;
                            if (n2 >= 2) break block13;
                            if (a13.fxLayers[a9][a8].isEmpty()) break block14;
                            switch (a8) {
                                case 0: {
                                    GlStateManager.depthMask(false);
                                    n4 = a9;
                                    break;
                                }
                                case 1: {
                                    GlStateManager.depthMask(true);
                                }
                                default: {
                                    n4 = a9;
                                }
                            }
                            switch (n4) {
                                default: {
                                    a13.renderer.deleteTexture(particleTextures);
                                    break;
                                }
                                case 1: {
                                    a13.renderer.deleteTexture(TextureMap.locationBlocksTexture);
                                }
                            }
                            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                            a12 = Tessellator.getInstance();
                            WorldRenderer worldRenderer = a12.getWorldRenderer();
                            a11.begin(7, DefaultVertexFormats.POSITION_TEX_LMAP_COLOR);
                            n3 = a10 = 0;
                            break block15;
                        }
                        n = ++a3;
                        continue block9;
                    }
                    while (n3 < a13.fxLayers[a9][a8].size()) {
                        EntityFX a14 = (EntityFX)a13.fxLayers[a9][a8].get(a10);
                        try {
                            void a15;
                            a14.renderParticle((WorldRenderer)a11, a, a2, a4, (float)a15, a5, a6, a7);
                        }
                        catch (Throwable a16) {
                            void a17;
                            CrashReport a18 = CrashReport.makeCrashReport(a16, MovementInput.method163("3c\u000fb\u0004t\bh\u0006&1g\u0013r\be\rc"));
                            CrashReportCategory crashReportCategory = a18.makeCategory("Particle being rendered");
                            void v6 = a17;
                            v6.addCrashSectionCallable(MovementInput.method163("1g\u0013r\be\rc"), new TextureMap$1(a13, a14));
                            v6.addCrashSectionCallable("Particle Type", new EffectRenderer$2(a13, a9));
                            throw new ReportedException(a18);
                        }
                        n3 = ++a10;
                    }
                    a12.<clinit>();
                }
                n2 = ++a8;
            }
            break;
        }
    }

    public EntityFX spawnEffectParticle(int a, double a2, double a3, double a4, double a5, double a6, double a7, int ... a8) {
        EntityFX a9;
        EffectRenderer a10;
        IParticleFactory a11 = (IParticleFactory)a10.particleTypes.get(a);
        if (a11 != null && (a9 = a11.getEntityFX(a, a10.worldObj, a2, a3, a4, a5, a6, a7, a8)) != null) {
            EntityFX entityFX = a9;
            a10.moveToAlphaLayer(entityFX);
            return entityFX;
        }
        return null;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void addBlockDestroyEffects(BlockPos a, IBlockState a2) {
        int a3;
        boolean bl;
        boolean a4;
        EffectRenderer a5;
        if (ReflectionUtil.class70821.method311() && ReflectionUtil.class70813.method311()) {
            Block a6 = a2.getBlock();
            Object[] objectArray = new Object[2];
            objectArray[0] = a5.worldObj;
            objectArray[1] = a;
            ReflectionUtil.method2674(a6, ReflectionUtil.class70813, objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[0] = a5.worldObj;
            objectArray2[1] = a;
            if (ReflectionUtil.method2674(a6, ReflectionUtil.class70813, objectArray2)) return;
            Object[] objectArray3 = new Object[3];
            objectArray3[0] = a5.worldObj;
            objectArray3[1] = a;
            objectArray3[2] = a5;
            if (ReflectionUtil.method2674(a6, ReflectionUtil.class70821, objectArray3)) return;
            boolean bl2 = true;
            bl = a4 = bl2;
        } else {
            if (a2.getBlock().getMaterial() == Material.clay) return;
            boolean bl3 = true;
            bl = a4 = bl3;
        }
        if (!bl) return;
        a2 = a2.getBlock().getActualState(a2, a5.worldObj, a);
        int a7 = 4;
        int n = a3 = 0;
        while (n < a7) {
            int a8;
            int n2 = a8 = 0;
            while (n2 < a7) {
                int a9;
                int n3 = a9 = 0;
                while (n3 < a7) {
                    void a10;
                    BlockPos blockPos = a;
                    double a11 = (double)blockPos.getY() + ((double)a3 + 0.5) / (double)a7;
                    double a12 = (double)blockPos.getX() + ((double)a8 + 0.5) / (double)a7;
                    double d = (double)blockPos.getZ() + ((double)a9 + 0.5) / (double)a7;
                    EffectRenderer effectRenderer = a5;
                    EffectRenderer effectRenderer2 = a5;
                    effectRenderer2.moveToAlphaLayer(new EntityDiggingFX(effectRenderer2.worldObj, a11, a12, (double)a10, a11 - (double)a.getY() - 0.5, a12 - (double)a.getX() - 0.5, (double)(a10 - (double)a.getZ() - 0.5), a2).func_174846_a(a));
                    n3 = ++a9;
                }
                n2 = ++a8;
            }
            n = ++a3;
        }
    }

    public void renderLitParticles(Entity a, float a2) {
        int a3;
        float f = (float)Math.PI / 180;
        Entity entity = a;
        float a4 = MathHelper.sqrt_float(entity.prevDistanceWalkedModified * ((float)Math.PI / 180));
        float a5 = MathHelper.cos(entity.prevDistanceWalkedModified * ((float)Math.PI / 180));
        float a6 = -a5 * MathHelper.cos(a.stepHeight * ((float)Math.PI / 180));
        Entity entity2 = a;
        float a7 = a4 * MathHelper.cos(entity2.stepHeight * ((float)Math.PI / 180));
        float a8 = MathHelper.sqrt_float(entity2.stepHeight * ((float)Math.PI / 180));
        int n = a3 = 0;
        while (true) {
            EffectRenderer a9;
            if (n >= 2) break;
            List a10 = a9.fxLayers[3][a3];
            if (!a10.isEmpty()) {
                int a11;
                WorldRenderer a12 = Tessellator.getInstance().getWorldRenderer();
                int n2 = a11 = 0;
                while (n2 < a10.size()) {
                    EntityFX entityFX = (EntityFX)a10.get(a11);
                    entityFX.renderParticle(a12, a, a2, a4, a8, a5, a6, a7);
                    n2 = ++a11;
                }
            }
            n = ++a3;
        }
    }

    public void addBlockHitEffects(BlockPos a, EnumFacing a2) {
        EffectRenderer a3;
        IBlockState a4 = a3.worldObj.getBlockState(a);
        Block a5 = a4.getBlock();
        if (a5.getLightValue() != -1) {
            BlockPos blockPos = a;
            int a6 = blockPos.getY();
            int a7 = blockPos.getX();
            int a8 = blockPos.getZ();
            float a9 = 0.1f;
            double a10 = (double)a6 + a3.rand.nextDouble() * (a5.getBlockBoundsMaxY() - a5.getBlockBoundsMaxZ() - (double)(a9 * 2.0f)) + (double)a9 + a5.getBlockBoundsMaxZ();
            double a11 = (double)a7 + a3.rand.nextDouble() * (a5.getBlockBoundsMinY() - a5.getBlockBoundsMinZ() - (double)(a9 * 2.0f)) + (double)a9 + a5.getBlockBoundsMinZ();
            double a12 = (double)a8 + a3.rand.nextDouble() * (a5.getBlockBoundsMaxX() - a5.getBlockBoundsMinX() - (double)(a9 * 2.0f)) + (double)a9 + a5.getBlockBoundsMinX();
            if (a2 == EnumFacing.SOUTH) {
                a11 = (double)a7 + a5.getBlockBoundsMinZ() - (double)a9;
            }
            if (a2 == EnumFacing.DOWN) {
                a11 = (double)a7 + a5.getBlockBoundsMinY() + (double)a9;
            }
            if (a2 == EnumFacing.WEST) {
                a12 = (double)a8 + a5.getBlockBoundsMinX() - (double)a9;
            }
            if (a2 == EnumFacing.NORTH) {
                a12 = (double)a8 + a5.getBlockBoundsMaxX() + (double)a9;
            }
            if (a2 == EnumFacing.UP) {
                a10 = (double)a6 + a5.getBlockBoundsMaxZ() - (double)a9;
            }
            if (a2 == EnumFacing.EAST) {
                a10 = (double)a6 + a5.getBlockBoundsMaxY() + (double)a9;
            }
            a3.moveToAlphaLayer(new EntityDiggingFX(a3.worldObj, a10, a11, a12, 0.0, 0.0, 0.0, a4).func_174846_a(a).multiplyVelocity(0.2f).multipleParticleScaleBy(0.6f));
        }
    }

    /*
     * WARNING - void declaration
     */
    public EffectRenderer(World world, TextureManager textureManager) {
        int a;
        void a2;
        void a3;
        EffectRenderer a4;
        EffectRenderer effectRenderer = a4;
        EffectRenderer effectRenderer2 = a4;
        effectRenderer2.particleEmitters = Lists.newArrayList();
        EffectRenderer effectRenderer3 = a4;
        effectRenderer2.rand = new Random();
        effectRenderer3.particleTypes = Maps.newHashMap();
        effectRenderer.worldObj = a3;
        effectRenderer.renderer = a2;
        int n = a = 0;
        while (true) {
            int a5;
            if (n >= 4) break;
            a4.fxLayers[a] = new List[2];
            int n2 = a5 = 0;
            while (true) {
                if (n2 >= 2) break;
                a4.fxLayers[a][a5++] = Lists.newArrayList();
                n2 = a5;
            }
            n = ++a;
        }
        a4.registerVanillaParticles();
    }

    private void moveToLayer(EntityFX a, int a2, int a3) {
        int a4;
        int n = a4 = 0;
        while (true) {
            EffectRenderer a5;
            if (n >= 4) break;
            if (a5.fxLayers[a4][a2].contains(a)) {
                a5.fxLayers[a4][a2].remove(a);
                a5.fxLayers[a4][a3].add(a);
            }
            n = ++a4;
        }
    }

    public void emitParticleAtEntity(Entity a, EnumParticleTypes a2) {
        EffectRenderer a3;
        a3.particleEmitters.add(new EntityParticleEmitter(a3.worldObj, a, a2));
    }
}

