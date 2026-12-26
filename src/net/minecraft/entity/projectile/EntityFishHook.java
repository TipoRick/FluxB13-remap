/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.projectile;

import java.util.Arrays;
import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.ItemFishFood$FishType;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.StatList;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.WeightedRandom;
import net.minecraft.util.WeightedRandomFishable;
import net.minecraft.world.World;

public class EntityFishHook
extends Entity {
    private int xTile;
    private double fishX;
    private Block inTile;
    private double fishY;
    private int yTile;
    private int zTile;
    private boolean inGround;
    private int shake;
    private static final List JUNK;
    private static final List TREASURE;
    private int ticksInGround;
    private double fishZ;
    private double fishYaw;
    private int ticksInAir;
    private double fishPitch;
    private double clientMotionX;
    private int ticksCatchable;
    public EntityPlayer angler;
    private double clientMotionY;
    private static final List FISH;
    private float fishApproachAngle;
    public int ticksCaughtDelay;
    private int ticksCatchableDelay;
    private int fishPosRotationIncrements;
    private double clientMotionZ;
    public Entity caughtEntity;

    public static void entityInit() {
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3;
        ItemStack itemStack4;
        ItemStack itemStack5;
        ItemStack itemStack6;
        ItemStack itemStack7;
        ItemStack itemStack8;
        ItemStack itemStack9;
        ItemStack itemStack10;
        ItemStack itemStack11;
        ItemStack itemStack12;
        ItemStack itemStack13;
        ItemStack itemStack14;
        WeightedRandomFishable[] weightedRandomFishableArray = new WeightedRandomFishable[11];
        itemStack14.setItem(Items.golden_helmet);
        weightedRandomFishableArray[0] = new WeightedRandomFishable(itemStack14, 10).setMaxDamagePercent(0.9f);
        itemStack13.setItem(Items.nether_star);
        weightedRandomFishableArray[1] = new WeightedRandomFishable(itemStack13, 10);
        itemStack12.setItem(Items.boat);
        weightedRandomFishableArray[2] = new WeightedRandomFishable(itemStack12, 10);
        itemStack11.setItem(Items.potionitem);
        weightedRandomFishableArray[3] = new WeightedRandomFishable(itemStack11, 10);
        itemStack10.setItem(Items.acacia_door);
        weightedRandomFishableArray[4] = new WeightedRandomFishable(itemStack10, 5);
        itemStack9.setItem(Items.fishing_rod);
        weightedRandomFishableArray[5] = new WeightedRandomFishable(itemStack9, 2).setMaxDamagePercent(0.9f);
        itemStack8.setItem(Items.bed);
        weightedRandomFishableArray[6] = new WeightedRandomFishable(itemStack8, 10);
        itemStack7.setItem(Items.golden_carrot);
        weightedRandomFishableArray[7] = new WeightedRandomFishable(itemStack7, 5);
        weightedRandomFishableArray[8] = new WeightedRandomFishable(new ItemStack(Items.flint_and_steel, 10, EnumDyeColor.SILVER.getDyeDamage()), 1);
        weightedRandomFishableArray[9] = new WeightedRandomFishable(new ItemStack(Blocks.tripwire_hook), 10);
        itemStack6.setItem(Items.chicken);
        weightedRandomFishableArray[10] = new WeightedRandomFishable(itemStack6, 10);
        TREASURE = Arrays.asList(weightedRandomFishableArray);
        WeightedRandomFishable[] weightedRandomFishableArray2 = new WeightedRandomFishable[6];
        weightedRandomFishableArray2[0] = new WeightedRandomFishable(new ItemStack(Blocks.sapling), 1);
        itemStack5.setItem(Items.fish);
        weightedRandomFishableArray2[1] = new WeightedRandomFishable(itemStack5, 1);
        itemStack4.setItem(Items.oak_door);
        weightedRandomFishableArray2[2] = new WeightedRandomFishable(itemStack4, 1);
        itemStack3.setItem(Items.bow);
        weightedRandomFishableArray2[3] = new WeightedRandomFishable(itemStack3, 1).setMaxDamagePercent(0.25f).setEnchantable();
        itemStack2.setItem(Items.fishing_rod);
        weightedRandomFishableArray2[4] = new WeightedRandomFishable(itemStack2, 1).setMaxDamagePercent(0.25f).setEnchantable();
        itemStack.setItem(Items.iron_axe);
        weightedRandomFishableArray2[5] = new WeightedRandomFishable(itemStack, 1).setEnchantable();
        JUNK = Arrays.asList(weightedRandomFishableArray2);
        WeightedRandomFishable[] weightedRandomFishableArray3 = new WeightedRandomFishable[4];
        weightedRandomFishableArray3[0] = new WeightedRandomFishable(new ItemStack(Items.brick, 1, ItemFishFood$FishType.COD.getUncookedHealAmount()), 60);
        weightedRandomFishableArray3[1] = new WeightedRandomFishable(new ItemStack(Items.brick, 1, ItemFishFood$FishType.SALMON.getUncookedHealAmount()), 25);
        weightedRandomFishableArray3[2] = new WeightedRandomFishable(new ItemStack(Items.brick, 1, ItemFishFood$FishType.CLOWNFISH.getUncookedHealAmount()), 2);
        weightedRandomFishableArray3[3] = new WeightedRandomFishable(new ItemStack(Items.brick, 1, ItemFishFood$FishType.PUFFERFISH.getUncookedHealAmount()), 13);
        FISH = Arrays.asList(weightedRandomFishableArray3);
    }

    /*
     * WARNING - void declaration
     */
    public EntityFishHook(World world) {
        void a;
        EntityFishHook a2;
        EntityFishHook entityFishHook = a2;
        super.setWorld((World)a);
        a2.yTile = -1;
        entityFishHook.zTile = -1;
        entityFishHook.ticksInGround = -1;
        a2.setAngles(0.25f, 0.25f);
        a2.isOutsideBorder = true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityFishHook a;
        void a2;
        void v0 = a2;
        a2.setShort("xTile", (short)a.yTile);
        v0.setShort("yTile", (short)a.zTile);
        v0.setShort("zTile", (short)a.ticksInGround);
        ResourceLocation a3 = (ResourceLocation)Block.blockRegistry.getNameForObject(a.inTile);
        a2.setString("inTile", a3 == null ? "" : a3.getResourcePath());
        void v1 = a2;
        v1.setByte("shake", (byte)a.ticksCaughtDelay);
        v1.setByte("inGround", (byte)(a.inGround ? 1 : 0));
    }

    public EntityFishHook(World a, double a2, double a3, double a4, EntityPlayer a5) {
        a6(a);
        EntityFishHook a6;
        a6.setPosition(a2, a3, a4);
        a6.isOutsideBorder = true;
        a6.angler = a5;
        a5.fishEntity = a6;
    }

    @Override
    public void setPositionAndRotation2(double a, double a2, double a3, float a4, float a5, int a6, boolean a7) {
        EntityFishHook a8;
        EntityFishHook entityFishHook = a8;
        EntityFishHook entityFishHook2 = a8;
        EntityFishHook entityFishHook3 = a8;
        entityFishHook3.fishZ = a;
        entityFishHook3.clientMotionZ = a2;
        entityFishHook2.fishY = a3;
        entityFishHook2.fishX = a4;
        a8.fishPitch = a5;
        entityFishHook.ticksInAir = a6;
        entityFishHook.posY = a8.clientMotionY;
        entityFishHook.inTile = (Block)entityFishHook.clientMotionX;
        entityFishHook.prevPosX = entityFishHook.fishYaw;
    }

    private ItemStack getFishingResult() {
        float f;
        EntityFishHook a;
        EntityFishHook entityFishHook = a;
        float a2 = entityFishHook.worldObj.rand.nextFloat();
        int a3 = EnchantmentHelper.getLuckOfSeaModifier(entityFishHook.angler);
        int a4 = EnchantmentHelper.getLureModifier(entityFishHook.angler);
        float a5 = 0.1f - (float)a3 * 0.025f - (float)a4 * 0.01f;
        float a6 = 0.05f + (float)a3 * 0.01f - (float)a4 * 0.01f;
        a5 = MathHelper.clamp_float(a5, 0.0f, 1.0f);
        a6 = MathHelper.clamp_float(a6, 0.0f, 1.0f);
        if (a2 < a5) {
            EntityFishHook entityFishHook2 = a;
            entityFishHook2.angler.triggerAchievement(StatList.minutesPlayedStat);
            return ((WeightedRandomFishable)WeightedRandom.getRandomItem((Random)entityFishHook2.ticksInAir, TREASURE)).getItemStack((Random)a.ticksInAir);
        }
        a2 -= a5;
        if (f < a6) {
            EntityFishHook entityFishHook3 = a;
            entityFishHook3.angler.triggerAchievement(StatList.dropStat);
            return ((WeightedRandomFishable)WeightedRandom.getRandomItem((Random)entityFishHook3.ticksInAir, JUNK)).getItemStack((Random)a.ticksInAir);
        }
        float a7 = a2 - a6;
        EntityFishHook entityFishHook4 = a;
        entityFishHook4.angler.triggerAchievement(StatList.field_181733_Q);
        return ((WeightedRandomFishable)WeightedRandom.getRandomItem((Random)entityFishHook4.ticksInAir, FISH)).getItemStack((Random)a.ticksInAir);
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        EntityFishHook a2;
        double a3 = a2.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(a3)) {
            a3 = 4.0;
        }
        double d = a3 *= 64.0;
        if (a < d * d) {
            return true;
        }
        return false;
    }

    @Override
    public void onUpdate() {
        EntityFishHook a;
        EntityFishHook entityFishHook = a;
        super.preparePlayerToSpawn();
        if (entityFishHook.angler != null) {
            a.angler.fishEntity = null;
        }
    }

    public EntityFishHook(World a, EntityPlayer a2) {
        EntityFishHook a3;
        EntityFishHook entityFishHook = a3;
        EntityFishHook entityFishHook2 = a3;
        EntityFishHook entityFishHook3 = a3;
        EntityFishHook entityFishHook4 = a3;
        EntityFishHook entityFishHook5 = a3;
        EntityFishHook entityFishHook6 = a3;
        super.setWorld(a);
        a3.yTile = -1;
        entityFishHook6.zTile = -1;
        entityFishHook6.ticksInGround = -1;
        entityFishHook5.isOutsideBorder = true;
        entityFishHook5.angler = a2;
        entityFishHook5.angler.fishEntity = a3;
        entityFishHook4.setAngles(0.25f, 0.25f);
        EntityPlayer entityPlayer = a2;
        entityFishHook3.setLocationAndAngles(a2.movedDistance, a2.renderOffsetY + (double)a2.getAbsorptionAmount(), a2.limbSwingAmount, entityPlayer.experienceTotal, entityPlayer.isJumping);
        entityFishHook4.shake -= (double)(MathHelper.sqrt_float(a3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityFishHook3.motionY -= (double)0.1f;
        entityFishHook3.posZ -= (double)(MathHelper.cos(a3.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * 0.16f);
        entityFishHook2.setPosition(entityFishHook2.shake, a3.motionY, a3.posZ);
        float a4 = 0.4f;
        EntityFishHook entityFishHook7 = a3;
        entityFishHook.posY = -MathHelper.cos(entityFishHook2.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float((float)(entityFishHook7.angler / 180.0f * (float)Math.PI)) * a4;
        entityFishHook.prevPosX = MathHelper.sqrt_float(entityFishHook7.prevDistanceWalkedModified / 180.0f * (float)Math.PI) * MathHelper.sqrt_float((float)(a3.angler / 180.0f * (float)Math.PI)) * a4;
        entityFishHook.inTile = (Block)((double)(-MathHelper.cos((float)(entityFishHook.angler / 180.0f * (float)Math.PI)) * a4));
        entityFishHook.handleHookCasting(entityFishHook.posY, (double)a3.inTile, a3.prevPosX, 1.5f, 1.0f);
    }

    public void setDead() {
    }

    public static List func_174855_j() {
        return FISH;
    }

    @Override
    public void setVelocity(double a, double a2, double a3) {
        EntityFishHook a4;
        EntityFishHook entityFishHook = a4;
        entityFishHook.clientMotionY = entityFishHook.posY = a;
        EntityFishHook entityFishHook2 = a4;
        double d = a2;
        entityFishHook2.inTile = (Block)d;
        entityFishHook2.clientMotionX = d;
        EntityFishHook entityFishHook3 = a4;
        entityFishHook3.fishYaw = entityFishHook3.prevPosX = a3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityFishHook entityFishHook;
        EntityFishHook a;
        void a2;
        void v0 = a2;
        EntityFishHook entityFishHook2 = a;
        entityFishHook2.yTile = a2.getShort("xTile");
        entityFishHook2.zTile = a2.getShort("yTile");
        a.ticksInGround = v0.getShort("zTile");
        if (v0.hasKey("inTile", 8)) {
            entityFishHook = a;
            a.inTile = Block.getBlockFromName(a2.getString("inTile"));
        } else {
            entityFishHook = a;
            a.inTile = Block.getBlockById(a2.getByte("inTile") & 0xFF);
        }
        entityFishHook.ticksCaughtDelay = a2.getByte("shake") & 0xFF;
        a.inGround = a2.getByte("inGround") == 1;
    }

    public int handleHookRetraction() {
        EntityFishHook entityFishHook;
        EntityFishHook a;
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            return 0;
        }
        int a2 = 0;
        if (a.caughtEntity != null) {
            EntityFishHook entityFishHook2 = a;
            entityFishHook = entityFishHook2;
            double a3 = entityFishHook2.angler.movedDistance - a.shake;
            EntityFishHook entityFishHook3 = a;
            float a4 = entityFishHook2.angler.renderOffsetY - entityFishHook3.motionY;
            double a5 = entityFishHook3.angler.limbSwingAmount - a.posZ;
            double d = a3;
            float f = a4;
            double d2 = a5;
            double a6 = MathHelper.sqrt_double(d * d + f * f + d2 * d2);
            double a7 = 0.1;
            entityFishHook2.caughtEntity.posY += a3 * a7;
            entityFishHook2.caughtEntity.motionZ += a4 * a7 + (double)MathHelper.sqrt_double(a6) * 0.08;
            entityFishHook2.caughtEntity.prevPosX += a5 * a7;
            a2 = 3;
        } else {
            if (a.ticksCatchable > 0) {
                EntityFishHook entityFishHook4 = a;
                EntityItem a8 = new EntityItem(entityFishHook4.worldObj, entityFishHook4.shake, a.motionY, a.posZ, a.getFishingResult());
                EntityFishHook entityFishHook5 = a;
                double a9 = a.angler.movedDistance - a.shake;
                float a10 = entityFishHook5.angler.renderOffsetY - a.motionY;
                double a11 = entityFishHook5.angler.limbSwingAmount - a.posZ;
                double d = a9;
                float f = a10;
                double d3 = a11;
                double a12 = MathHelper.sqrt_double(d * d + f * f + d3 * d3);
                double a13 = 0.1;
                EntityItem entityItem = a8;
                entityItem.posY = a9 * a13;
                entityItem.motionZ = a10 * a13 + (double)MathHelper.sqrt_double(a12) * 0.08;
                new EntityItem(entityFishHook4.worldObj, entityFishHook4.shake, a.motionY, a.posZ, a.getFishingResult()).prevPosX = a11 * a13;
                entityFishHook5.worldObj.spawnEntityInWorld(a8);
                a.angler.worldObj.spawnEntityInWorld(new EntityXPOrb(a.angler.worldObj, a.angler.movedDistance, a.angler.renderOffsetY + 0.5, a.angler.limbSwingAmount + 0.5, a.ticksInAir.nextInt(6) + 1));
                a2 = 1;
            }
            entityFishHook = a;
        }
        if (entityFishHook.inGround) {
            a2 = 2;
        }
        a.onUpdate();
        a.angler.fishEntity = null;
        return a2;
    }

    public void handleHookCasting(double a, double a2, double a3, float a4, float a5) {
        EntityFishHook a6;
        double d = a;
        double d2 = a2;
        double d3 = a3;
        float a7 = MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
        a /= (double)a7;
        a2 /= (double)a7;
        a3 /= (double)a7;
        a += a6.ticksInAir.nextGaussian() * (double)0.0075f * (double)a5;
        a2 += a6.ticksInAir.nextGaussian() * (double)0.0075f * (double)a5;
        a3 += a6.ticksInAir.nextGaussian() * (double)0.0075f * (double)a5;
        EntityFishHook entityFishHook = a6;
        EntityFishHook entityFishHook2 = a6;
        entityFishHook2.posY = a *= (double)a4;
        entityFishHook2.inTile = (Block)(a2 *= (double)a4);
        entityFishHook.prevPosX = a3 *= (double)a4;
        double d4 = a3;
        float a8 = MathHelper.sqrt_double(a * a + d4 * d4);
        entityFishHook.prevRotationYaw = entityFishHook.prevDistanceWalkedModified = (float)(MathHelper.abs_max(a, a3) * 180.0 / Math.PI);
        EntityFishHook entityFishHook3 = a6;
        float f = (float)(MathHelper.abs_max(a2, a8) * 180.0 / Math.PI);
        entityFishHook3.angler = (EntityPlayer)f;
        entityFishHook3.FISH = (List)f;
        a6.fishPosRotationIncrements = 0;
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
}

