/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer.entity;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.block.BlockBed;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.model.ModelChicken;
import net.minecraft.client.model.ModelCow;
import net.minecraft.client.model.ModelHorse;
import net.minecraft.client.model.ModelOcelot;
import net.minecraft.client.model.ModelPig;
import net.minecraft.client.model.ModelRabbit;
import net.minecraft.client.model.ModelSheep2;
import net.minecraft.client.model.ModelSlime;
import net.minecraft.client.model.ModelSquid;
import net.minecraft.client.model.ModelWolf;
import net.minecraft.client.model.ModelZombie;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.culling.ICamera;
import net.minecraft.client.renderer.entity.ArmorStandRenderer;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderArrow;
import net.minecraft.client.renderer.entity.RenderBat;
import net.minecraft.client.renderer.entity.RenderBlaze;
import net.minecraft.client.renderer.entity.RenderBoat;
import net.minecraft.client.renderer.entity.RenderCaveSpider;
import net.minecraft.client.renderer.entity.RenderChicken;
import net.minecraft.client.renderer.entity.RenderCow;
import net.minecraft.client.renderer.entity.RenderCreeper;
import net.minecraft.client.renderer.entity.RenderDragon;
import net.minecraft.client.renderer.entity.RenderEnderman;
import net.minecraft.client.renderer.entity.RenderEndermite;
import net.minecraft.client.renderer.entity.RenderEntity;
import net.minecraft.client.renderer.entity.RenderEntityItem;
import net.minecraft.client.renderer.entity.RenderFallingBlock;
import net.minecraft.client.renderer.entity.RenderFireball;
import net.minecraft.client.renderer.entity.RenderFish;
import net.minecraft.client.renderer.entity.RenderGhast;
import net.minecraft.client.renderer.entity.RenderGiantZombie;
import net.minecraft.client.renderer.entity.RenderGuardian;
import net.minecraft.client.renderer.entity.RenderHorse;
import net.minecraft.client.renderer.entity.RenderIronGolem;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.entity.RenderLeashKnot;
import net.minecraft.client.renderer.entity.RenderLightningBolt;
import net.minecraft.client.renderer.entity.RenderMagmaCube;
import net.minecraft.client.renderer.entity.RenderMinecart;
import net.minecraft.client.renderer.entity.RenderMinecartMobSpawner;
import net.minecraft.client.renderer.entity.RenderMooshroom;
import net.minecraft.client.renderer.entity.RenderOcelot;
import net.minecraft.client.renderer.entity.RenderPainting;
import net.minecraft.client.renderer.entity.RenderPig;
import net.minecraft.client.renderer.entity.RenderPigZombie;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.renderer.entity.RenderPotion;
import net.minecraft.client.renderer.entity.RenderRabbit;
import net.minecraft.client.renderer.entity.RenderSheep;
import net.minecraft.client.renderer.entity.RenderSilverfish;
import net.minecraft.client.renderer.entity.RenderSkeleton;
import net.minecraft.client.renderer.entity.RenderSlime;
import net.minecraft.client.renderer.entity.RenderSnowMan;
import net.minecraft.client.renderer.entity.RenderSnowball;
import net.minecraft.client.renderer.entity.RenderSpider;
import net.minecraft.client.renderer.entity.RenderSquid;
import net.minecraft.client.renderer.entity.RenderTNTPrimed;
import net.minecraft.client.renderer.entity.RenderTntMinecart;
import net.minecraft.client.renderer.entity.RenderVillager;
import net.minecraft.client.renderer.entity.RenderWitch;
import net.minecraft.client.renderer.entity.RenderWither;
import net.minecraft.client.renderer.entity.RenderWolf;
import net.minecraft.client.renderer.entity.RenderXPOrb;
import net.minecraft.client.renderer.entity.RenderZombie;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.tileentity.RenderEnderCrystal;
import net.minecraft.client.renderer.tileentity.RenderItemFrame;
import net.minecraft.client.renderer.tileentity.RenderWitherSkull;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class RenderManager {
    private FontRenderer textRenderer;
    private Map entityRenderMap;
    private double renderPosX;
    public float playerViewY;
    public TextureManager renderEngine;
    public World worldObj;
    private boolean renderOutlines;
    public Entity livingPlayer;
    private double renderPosY;
    private RenderPlayer playerRenderer;
    public double renderPosZ;
    private double viewerPosX;
    private boolean renderShadow;
    public GameSettings options;
    public double viewerPosY;
    public Entity pointedEntity;
    private boolean debugBoundingBox;
    public float playerViewX;
    public double viewerPosZ;
    private Map skinMap;

    /*
     * Exception decompiling
     */
    public boolean doRenderEntity(Entity a, double a, double a, double a, float a, float a, boolean a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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

    public boolean isRenderShadow() {
        RenderManager a;
        return a.renderOutlines;
    }

    public void setPlayerViewY(float a) {
        a.playerViewX = a;
    }

    /*
     * WARNING - void declaration
     */
    public void renderWitherSkull(Entity entity, float f) {
        RenderManager a;
        void a2;
        void a3;
        Entity entity2 = entity;
        double a4 = entity2.motionX + (entity.lastTickPosX - entity.motionX) * (double)f;
        void v1 = a3;
        double a5 = entity2.lastTickPosY + (v1.motionY - a3.lastTickPosY) * (double)a2;
        double a6 = v1.prevPosZ + (a3.posZ - a3.prevPosZ) * (double)a2;
        Render a7 = this.getEntityRenderObject((Entity)a3);
        if (a7 != null && a.renderEngine != null) {
            int a8 = a3.getBrightnessForRender((float)a2);
            int a9 = a8 % 65536;
            int a10 = a8 / 65536;
            OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a9 / 1.0f, (float)a10 / 1.0f);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            a7.renderName((Entity)a3, a4 - a.renderPosY, a5 - a.renderPosX, a6 - a.viewerPosX);
        }
    }

    public double getDistanceToCamera(double a, double a2, double a3) {
        RenderManager a4;
        double a5 = a - a4.viewerPosZ;
        double a6 = a2 - a4.viewerPosY;
        double a7 = a3 - a4.renderPosZ;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return d * d + d2 * d2 + d3 * d3;
    }

    /*
     * WARNING - void declaration
     */
    private void renderDebugBoundingBox(Entity a, double a2, double a3, double a4, float a5, float a6) {
        void a7;
        GlStateManager.depthMask(false);
        GlStateManager.enableRescaleNormal();
        GlStateManager.disableAlpha();
        GlStateManager.enableDepth();
        GlStateManager.<clinit>();
        Entity entity = a;
        float a8 = entity.fallDistance / 2.0f;
        AxisAlignedBB a9 = entity.getEntityBoundingBox();
        RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(a9.maxZ - a.lastTickPosX + a2, a9.minZ - a.motionY + a3, a9.maxX - a.posZ + a4, a9.minX - a.lastTickPosX + a2, a9.minY - a.motionY + a3, a9.maxY - a.posZ + a4), 255, 255, 255, 255);
        if (entity instanceof EntityLivingBase) {
            float a10 = 0.01f;
            RenderGlobal.drawOutlinedBoundingBox(new AxisAlignedBB(a2 - (double)a8, a3 + (double)a.getEyeHeight() - (double)0.01f, a4 - (double)a8, a2 + (double)a8, a3 + (double)a.getEyeHeight() + (double)0.01f, a4 + (double)a8), 255, 0, 0, 255);
        }
        Tessellator a11 = Tessellator.getInstance();
        WorldRenderer a12 = a11.getWorldRenderer();
        Vec3 vec3 = a.getPositionEyes(a6);
        WorldRenderer worldRenderer = a12;
        a12.begin(3, DefaultVertexFormats.BLOCK);
        worldRenderer.pos(a2, a3 + (double)a.getEyeHeight(), a4).color(0, 0, 255, 255).noColor();
        worldRenderer.pos(a2 + a7.zCoord * 2.0, a3 + (double)a.getEyeHeight() + a7.yCoord * 2.0, a4 + a7.xCoord * 2.0).color(0, 0, 255, 255).noColor();
        a11.<clinit>();
        GlStateManager.disableNormalize();
        GlStateManager.enableColorLogic();
        GlStateManager.disableFog();
        GlStateManager.<clinit>();
        GlStateManager.depthMask(true);
    }

    public FontRenderer getFontRenderer() {
        RenderManager a;
        return a.textRenderer;
    }

    public boolean renderEntitySimple(Entity a, float a2) {
        RenderManager a3;
        return a3.renderEntityStatic(a, a2, false);
    }

    public boolean renderEntityWithPosYaw(Entity a, double a2, double a3, double a4, float a5, float a6) {
        RenderManager a7;
        return a7.doRenderEntity(a, a2, a3, a4, a5, a6, false);
    }

    /*
     * WARNING - void declaration
     */
    public RenderManager(TextureManager textureManager, RenderItem renderItem) {
        void a;
        RenderManager a2;
        RenderManager renderManager = a2;
        a2.entityRenderMap = Maps.newHashMap();
        a2.skinMap = Maps.newHashMap();
        renderManager.renderShadow = false;
        renderManager.debugBoundingBox = true;
        a2.renderOutlines = false;
        a2.renderEngine = textureManager;
        a2.entityRenderMap.put(EntityCaveSpider.class, new RenderCaveSpider(a2));
        a2.entityRenderMap.put(EntitySpider.class, new RenderSpider(a2));
        a2.entityRenderMap.put(EntityPig.class, new RenderPig(a2, new ModelPig(), 0.7f));
        a2.entityRenderMap.put(EntitySheep.class, new RenderSheep(a2, new ModelSheep2(), 0.7f));
        a2.entityRenderMap.put(EntityCow.class, new RenderCow(a2, new ModelCow(), 0.7f));
        a2.entityRenderMap.put(EntityMooshroom.class, new RenderMooshroom(a2, new ModelCow(), 0.7f));
        a2.entityRenderMap.put(EntityWolf.class, new RenderWolf(a2, new ModelWolf(), 0.5f));
        a2.entityRenderMap.put(EntityChicken.class, new RenderChicken(a2, new ModelChicken(), 0.3f));
        a2.entityRenderMap.put(EntityOcelot.class, new RenderOcelot(a2, new ModelOcelot(), 0.4f));
        a2.entityRenderMap.put(EntityRabbit.class, new RenderRabbit(a2, new ModelRabbit(), 0.3f));
        a2.entityRenderMap.put(EntitySilverfish.class, new RenderSilverfish(a2));
        a2.entityRenderMap.put(EntityEndermite.class, new RenderEndermite(a2));
        a2.entityRenderMap.put(EntityCreeper.class, new RenderCreeper(a2));
        a2.entityRenderMap.put(EntityEnderman.class, new RenderEnderman(a2));
        a2.entityRenderMap.put(EntitySnowman.class, new RenderSnowMan(a2));
        a2.entityRenderMap.put(EntitySkeleton.class, new RenderSkeleton(a2));
        a2.entityRenderMap.put(EntityWitch.class, new RenderWitch(a2));
        a2.entityRenderMap.put(EntityBlaze.class, new RenderBlaze(a2));
        a2.entityRenderMap.put(EntityPigZombie.class, new RenderPigZombie(a2));
        a2.entityRenderMap.put(EntityZombie.class, new RenderZombie(a2));
        a2.entityRenderMap.put(EntitySlime.class, new RenderSlime(a2, new ModelSlime(16), 0.25f));
        a2.entityRenderMap.put(EntityMagmaCube.class, new RenderMagmaCube(a2));
        a2.entityRenderMap.put(EntityGiantZombie.class, new RenderGiantZombie(a2, new ModelZombie(), 0.5f, 6.0f));
        a2.entityRenderMap.put(EntityGhast.class, new RenderGhast(a2));
        a2.entityRenderMap.put(EntitySquid.class, new RenderSquid(a2, new ModelSquid(), 0.7f));
        a2.entityRenderMap.put(EntityVillager.class, new RenderVillager(a2));
        a2.entityRenderMap.put(EntityIronGolem.class, new RenderIronGolem(a2));
        a2.entityRenderMap.put(EntityBat.class, new RenderBat(a2));
        a2.entityRenderMap.put(EntityGuardian.class, new RenderGuardian(a2));
        a2.entityRenderMap.put(EntityDragon.class, new RenderDragon(a2));
        a2.entityRenderMap.put(EntityEnderCrystal.class, new RenderEnderCrystal(a2));
        a2.entityRenderMap.put(EntityWither.class, new RenderWither(a2));
        a2.entityRenderMap.put(Entity.class, new RenderEntity(a2));
        a2.entityRenderMap.put(EntityPainting.class, new RenderPainting(a2));
        a2.entityRenderMap.put(EntityItemFrame.class, new RenderItemFrame(a2, (RenderItem)a));
        a2.entityRenderMap.put(EntityLeashKnot.class, new RenderLeashKnot(a2));
        a2.entityRenderMap.put(EntityArrow.class, new RenderArrow(a2));
        a2.entityRenderMap.put(EntitySnowball.class, new RenderSnowball(a2, Items.stone_hoe, (RenderItem)a));
        a2.entityRenderMap.put(EntityEnderPearl.class, new RenderSnowball(a2, Items.wooden_pickaxe, (RenderItem)a));
        a2.entityRenderMap.put(EntityEnderEye.class, new RenderSnowball(a2, Items.clay_ball, (RenderItem)a));
        a2.entityRenderMap.put(EntityEgg.class, new RenderSnowball(a2, Items.experience_bottle, (RenderItem)a));
        a2.entityRenderMap.put(EntityPotion.class, new RenderPotion(a2, (RenderItem)a));
        a2.entityRenderMap.put(EntityExpBottle.class, new RenderSnowball(a2, Items.rabbit_stew, (RenderItem)a));
        a2.entityRenderMap.put(EntityFireworkRocket.class, new RenderSnowball(a2, Items.record_stal, (RenderItem)a));
        a2.entityRenderMap.put(EntityLargeFireball.class, new RenderFireball(a2, 2.0f));
        a2.entityRenderMap.put(EntitySmallFireball.class, new RenderFireball(a2, 0.5f));
        a2.entityRenderMap.put(EntityWitherSkull.class, new RenderWitherSkull(a2));
        a2.entityRenderMap.put(EntityItem.class, new RenderEntityItem(a2, (RenderItem)a));
        a2.entityRenderMap.put(EntityXPOrb.class, new RenderXPOrb(a2));
        a2.entityRenderMap.put(EntityTNTPrimed.class, new RenderTNTPrimed(a2));
        a2.entityRenderMap.put(EntityFallingBlock.class, new RenderFallingBlock(a2));
        a2.entityRenderMap.put(EntityArmorStand.class, new ArmorStandRenderer(a2));
        a2.entityRenderMap.put(EntityMinecartTNT.class, new RenderTntMinecart(a2));
        a2.entityRenderMap.put(EntityMinecartMobSpawner.class, new RenderMinecartMobSpawner(a2));
        a2.entityRenderMap.put(EntityMinecart.class, new RenderMinecart(a2));
        a2.entityRenderMap.put(EntityBoat.class, new RenderBoat(a2));
        a2.entityRenderMap.put(EntityFishHook.class, new RenderFish(a2));
        a2.entityRenderMap.put(EntityHorse.class, new RenderHorse(a2, new ModelHorse(), 0.75f));
        a2.entityRenderMap.put(EntityLightningBolt.class, new RenderLightningBolt(a2));
        a2.playerRenderer = new RenderPlayer(a2);
        a2.skinMap.put("default", a2.playerRenderer);
        a2.skinMap.put("slim", new RenderPlayer(a2, true));
    }

    public boolean shouldRender(Entity a, ICamera a2, double a3, double a4, double a5) {
        RenderManager a6;
        Render a7 = a6.getEntityRenderObject(a);
        if (a7 != null && a7.shouldRender(a, a2, a3, a4, a5)) {
            return true;
        }
        return false;
    }

    public Render getEntityClassRenderObject(Class a) {
        RenderManager a2;
        Render a3 = (Render)a2.entityRenderMap.get(a);
        if (a3 == null && a != Entity.class) {
            RenderManager renderManager = a2;
            a3 = renderManager.getEntityClassRenderObject(a.getSuperclass());
            renderManager.entityRenderMap.put(a, a3);
        }
        return a3;
    }

    public double getRenderPosY() {
        RenderManager a;
        return a.renderPosY;
    }

    public void setRenderShadow(boolean a) {
        a.renderOutlines = a;
    }

    public boolean renderEntityStatic(Entity a, float a2, boolean a3) {
        RenderManager a4;
        if (a.chunkCoordY == 0) {
            Entity entity = a;
            entity.motionX = entity.lastTickPosX;
            entity.lastTickPosY = entity.motionY;
            entity.prevPosZ = entity.posZ;
        }
        Entity entity = a;
        double a5 = entity.motionX + (a.lastTickPosX - a.motionX) * (double)a2;
        Entity entity2 = a;
        double a6 = entity.lastTickPosY + (entity2.motionY - a.lastTickPosY) * (double)a2;
        double a7 = entity2.prevPosZ + (a.posZ - a.prevPosZ) * (double)a2;
        Entity entity3 = a;
        float a8 = entity.prevRotationYaw + (entity3.prevDistanceWalkedModified - entity3.prevRotationYaw) * a2;
        int a9 = entity.getBrightnessForRender(a2);
        if (entity.getAlwaysRenderNameTag()) {
            a9 = 0xF000F0;
        }
        int a10 = a9 % 65536;
        int a11 = a9 / 65536;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a10 / 1.0f, (float)a11 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        return a4.doRenderEntity(a, a5 - a4.renderPosY, a6 - a4.renderPosX, a7 - a4.viewerPosX, a8, a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public void setRenderPosition(double d, double d2, double d3) {
        void a;
        void a2;
        RenderManager a3;
        RenderManager renderManager = a3;
        a3.renderPosY = a2;
        renderManager.renderPosX = a;
        renderManager.viewerPosX = d3;
    }

    public boolean isDebugBoundingBox() {
        RenderManager a;
        return a.debugBoundingBox;
    }

    public Render getEntityRenderObject(Entity a) {
        RenderManager a2;
        if (a instanceof AbstractClientPlayer) {
            String a3 = ((AbstractClientPlayer)a).getSkinType();
            RenderPlayer a4 = (RenderPlayer)a2.skinMap.get(a3);
            if (a4 != null) {
                return a4;
            }
            return a2.playerRenderer;
        }
        return a2.getEntityClassRenderObject(a.getClass());
    }

    public void setDebugBoundingBox(boolean a) {
        a.debugBoundingBox = a;
    }

    public double getRenderPosX() {
        RenderManager a;
        return a.renderPosX;
    }

    public void setRenderOutlines(boolean a) {
        a.renderShadow = a;
    }

    public static String method2921(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (3 ^ 5) << 4 ^ 1 << 1;
        int cfr_ignored_0 = (3 ^ 5) << 4 ^ 2 << 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ (3 ^ 5);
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

    public void set(World a) {
        a.worldObj = a;
    }

    public double getViewerPosX() {
        RenderManager a;
        return a.viewerPosX;
    }

    /*
     * WARNING - void declaration
     */
    public void cacheActiveRenderInfo(World world, FontRenderer fontRenderer, Entity entity, Entity entity2, GameSettings gameSettings, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        RenderManager a7;
        RenderManager renderManager = a7;
        RenderManager renderManager2 = a7;
        a7.worldObj = a6;
        renderManager2.options = a5;
        renderManager2.pointedEntity = a4;
        renderManager.livingPlayer = a3;
        renderManager.textRenderer = a2;
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)a4).canBeCollidedWith()) {
            IBlockState a8 = a6.getBlockState(new BlockPos((Entity)a4));
            if (a8.getBlock() == Blocks.diamond_ore) {
                void a9;
                int n = ((EnumFacing)((Object)a8.getValue(BlockBed.PART))).getIndex();
                RenderManager renderManager3 = a7;
                renderManager3.playerViewX = (float)(a9 * 90 + 180);
                renderManager3.playerViewY = 0.0f;
            }
        } else {
            RenderManager renderManager4 = a7;
            void v4 = a4;
            renderManager4.playerViewX = a4.prevRotationYaw + (v4.prevDistanceWalkedModified - a4.prevRotationYaw) * a;
            void v5 = a4;
            renderManager4.playerViewY = v4.entityCollisionReduction + (v5.stepHeight - v5.entityCollisionReduction) * a;
        }
        if (a5.intValue23 == 2) {
            a7.playerViewX += 180.0f;
        }
        RenderManager renderManager5 = a7;
        void v7 = a4;
        a7.viewerPosZ = a4.motionX + (a4.lastTickPosX - a4.motionX) * (double)a;
        renderManager5.viewerPosY = v7.lastTickPosY + (a4.motionY - a4.lastTickPosY) * (double)a;
        renderManager5.renderPosZ = v7.prevPosZ + (a4.posZ - a4.prevPosZ) * (double)a;
    }
}

