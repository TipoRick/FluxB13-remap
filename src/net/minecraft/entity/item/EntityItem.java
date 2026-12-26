/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity.item;

import java.util.Iterator;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityItem
extends Entity {
    private static final Logger logger;
    private int age;
    private String thrower;
    private String owner;
    public float hoverStart;
    private int delayBeforeCanPickup;
    private int health;

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityItem a;
        void a2;
        void v0 = a2;
        v0.setShort("Health", (byte)a.age);
        v0.setShort("Age", (short)a.delayBeforeCanPickup);
        EntityItem entityItem = a;
        v0.setShort("PickupDelay", (short)entityItem.health);
        if (entityItem.getName() != null) {
            a2.setString("Thrower", a.thrower);
        }
        if (a.getThrower() != null) {
            a2.setString("Owner", a.owner);
        }
        if (a.getEntityItem() != null) {
            a2.setTag("Item", a.getEntityItem().writeToNBT(new NBTTagCompound()));
        }
    }

    @Override
    public void entityInit() {
        EntityItem a;
        block14: {
            block13: {
                if (a.getEntityItem() == null) {
                    a.preparePlayerToSpawn();
                    return;
                }
                EntityItem entityItem = a;
                super.onKillCommand();
                if (entityItem.health > 0) {
                    if (a.health != Short.MAX_VALUE) {
                        --a.health;
                    }
                }
                EntityItem entityItem2 = a;
                entityItem2.posX = entityItem2.lastTickPosX;
                entityItem2.logger = (Logger)entityItem2.motionY;
                entityItem2.hoverStart = (float)entityItem2.posZ;
                entityItem2.motionZ -= (double)0.04f;
                entityItem2.ignoreFrustumCheck = entityItem2.isOffsetPositionInLiquid(entityItem2.lastTickPosX, (a.getEntityBoundingBox().minZ + a.getEntityBoundingBox().minY) / 2.0, a.posZ);
                entityItem2.setPositionAndUpdate(entityItem2.posY, a.motionZ, a.prevPosX);
                boolean a2 = (int)entityItem2.posX != (int)a.lastTickPosX || (int)a.logger != (int)a.motionY || (int)a.hoverStart != (int)a.posZ;
                if (a2) break block13;
                if (a.chunkCoordY % 25 != 0) break block14;
            }
            if (a.worldObj.getBlockState(new BlockPos(a)).getBlock().getMaterial() == Material.carpet) {
                EntityItem entityItem = a;
                a.motionZ = 0.2f;
                a.posY = (a.rand.nextFloat() - a.rand.nextFloat()) * 0.2f;
                entityItem.prevPosX = (entityItem.rand.nextFloat() - a.rand.nextFloat()) * 0.2f;
                entityItem.playSound("random.fizz", 0.4f, 2.0f + a.rand.nextFloat() * 0.4f);
            }
            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                a.setAgeToCreativeDespawnTime();
            }
        }
        float a3 = 0.98f;
        if (a.isCollidedHorizontally) {
            a3 = a.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a.lastTickPosX), (int)(MathHelper.floor_double((double)a.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a.posZ))).getBlock().blockParticleGravity * 0.98f;
        }
        EntityItem entityItem = a;
        entityItem.posY *= (double)a3;
        entityItem.motionZ *= (double)0.98f;
        entityItem.prevPosX *= (double)a3;
        if (entityItem.isCollidedHorizontally) {
            a.motionZ *= -0.5;
        }
        if (a.delayBeforeCanPickup != Short.MIN_VALUE) {
            ++a.delayBeforeCanPickup;
        }
        EntityItem entityItem3 = a;
        entityItem3.canTriggerWalking();
        if (!entityItem3.worldObj.scheduledUpdatesAreImmediate) {
            if (a.delayBeforeCanPickup >= 6000) {
                a.preparePlayerToSpawn();
            }
        }
    }

    @Override
    public void onCollideWithPlayer(EntityPlayer a) {
        block12: {
            int a2;
            ItemStack a3;
            EntityItem a4;
            block13: {
                if (a4.worldObj.scheduledUpdatesAreImmediate) break block12;
                EntityItem entityItem = a4;
                a3 = entityItem.getEntityItem();
                a2 = a3.itemDamage;
                if (entityItem.health != 0) break block12;
                if (a4.owner == null) break block13;
                if (6000 - a4.delayBeforeCanPickup > 200 && !a4.owner.equals(a.getName())) break block12;
            }
            if (a.inventory.addItemStackToInventory(a3)) {
                EntityPlayer a5;
                if (a3.getItem() == Item.getItemFromBlock(Blocks.mossy_cobblestone)) {
                    a.triggerAchievement(AchievementList.mineWood);
                }
                if (a3.getItem() == Item.getItemFromBlock(Blocks.spruce_fence_gate)) {
                    a.triggerAchievement(AchievementList.mineWood);
                }
                if (a3.getItem() == Items.nether_star) {
                    a.triggerAchievement(AchievementList.bakeCake);
                }
                if (a3.getItem() == Items.blaze_powder) {
                    a.triggerAchievement(AchievementList.onARail);
                }
                if (a3.getItem() == Items.bucket) {
                    a.triggerAchievement(AchievementList.buildWorkBench);
                }
                if (a3.getItem() == Items.blaze_powder && a4.getName() != null && (a5 = a4.worldObj.getPlayerEntityByName(a4.getName())) != null && a5 != a) {
                    a5.triggerAchievement(AchievementList.snipeSkeleton);
                }
                if (!a4.isSprinting()) {
                    a4.worldObj.playSoundAtEntity(a, "random.pop", 0.2f, ((a4.rand.nextFloat() - a4.rand.nextFloat()) * 0.7f + 1.0f) * 2.0f);
                }
                a.onItemPickup(a4, a2);
                if (a3.itemDamage <= 0) {
                    a4.preparePlayerToSpawn();
                }
            }
        }
    }

    @Override
    public void onUpdate() {
        a.health = 10;
    }

    @Override
    public String getName() {
        EntityItem a;
        return a.thrower;
    }

    public static void searchForOtherItemsNearby() {
        logger = LogManager.getLogger();
    }

    public int getAge() {
        EntityItem a;
        return a.delayBeforeCanPickup;
    }

    private void setAgeToCreativeDespawnTime() {
        EntityItem a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.worldObj.getEntitiesWithinAABB(EntityItem.class, a.getEntityBoundingBox().offset(0.5, 0.0, 0.5)).iterator();
        while (iterator2.hasNext()) {
            EntityItem a2 = (EntityItem)iterator.next();
            iterator2 = iterator;
            a.combineItems(a2);
        }
    }

    public void setDefaultPickupDelay() {
        a.delayBeforeCanPickup = 4800;
    }

    @Override
    public boolean canTriggerWalking() {
        EntityItem entityItem;
        EntityItem a;
        if (a.worldObj.handleMaterialAcceleration(a.getEntityBoundingBox(), Material.coral, a)) {
            if (!a.isCollidedVertically && !a.isInWeb) {
                a.updateRidden();
            }
            entityItem = a;
            a.isCollidedVertically = true;
        } else {
            entityItem = a;
            a.isCollidedVertically = false;
        }
        return entityItem.isCollidedVertically;
    }

    @Override
    public void dealFireDamage(int a) {
        EntityItem a2;
        EntityItem entityItem = a2;
        super.dealFireDamage(a);
        if (!entityItem.worldObj.scheduledUpdatesAreImmediate) {
            a2.setAgeToCreativeDespawnTime();
        }
    }

    public String getOwner() {
        EntityItem a;
        if (a.shouldSetPosAfterLoading()) {
            return a.getEntityString();
        }
        return StatCollector.translateToLocal(new StringBuilder().insert(0, "item.").append(a.getEntityItem().toString()).toString());
    }

    private boolean combineItems(EntityItem a) {
        EntityItem a2;
        if (a == a2) {
            return false;
        }
        if (a.doesEntityNotTriggerPressurePlate() && a2.doesEntityNotTriggerPressurePlate()) {
            EntityItem entityItem = a2;
            ItemStack a3 = entityItem.getEntityItem();
            ItemStack a4 = a.getEntityItem();
            if (entityItem.health != Short.MAX_VALUE) {
                if (a.health != Short.MAX_VALUE) {
                    if (a2.delayBeforeCanPickup != Short.MIN_VALUE) {
                        if (a.delayBeforeCanPickup != Short.MIN_VALUE) {
                            if (a4.getItem() != a3.getItem()) {
                                return false;
                            }
                            if (a4.isItemEnchantable() ^ a3.isItemEnchantable()) {
                                return false;
                            }
                            if (a4.isItemEnchantable() && !a4.getTagCompound().equals(a3.getTagCompound())) {
                                return false;
                            }
                            if (a4.getItem() == null) {
                                return false;
                            }
                            if (a4.getItem().getShareTag() && a4.getMetadata() != a3.getMetadata()) {
                                return false;
                            }
                            if (a4.itemDamage < a3.itemDamage) {
                                return a.combineItems(a2);
                            }
                            if (a4.itemDamage + a3.itemDamage > a4.getMaxDamage()) {
                                return false;
                            }
                            a4.itemDamage += a3.itemDamage;
                            EntityItem entityItem2 = a;
                            a.health = Math.max(a.health, a2.health);
                            entityItem2.delayBeforeCanPickup = Math.min(entityItem2.delayBeforeCanPickup, a2.delayBeforeCanPickup);
                            entityItem2.setEntityItemStack(a4);
                            a2.preparePlayerToSpawn();
                            return true;
                        }
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem(World world) {
        void a;
        EntityItem a2;
        EntityItem entityItem = a2;
        super.setWorld((World)a);
        a2.age = 5;
        entityItem.hoverStart = (float)(Math.random() * Math.PI * 2.0);
        entityItem.setAngles(0.25f, 0.25f);
        EntityItem entityItem2 = a2;
        entityItem.setEntityItemStack(new ItemStack(Blocks.obsidian, 0));
    }

    @Override
    public boolean handleWaterMovement() {
        return false;
    }

    public void setNoPickupDelay() {
        EntityItem a;
        a.getDataWatcher().addObjectByDataType(10, 5);
    }

    public void setInfinitePickupDelay() {
        a.health = Short.MAX_VALUE;
    }

    public void setOwner(String a) {
        a.owner = a;
    }

    public void setNoDespawn() {
        a.health = 0;
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityItem a5;
        EntityItem entityItem = a5;
        EntityItem entityItem2 = a5;
        super.setWorld((World)a4);
        a5.age = 5;
        a5.hoverStart = (float)(Math.random() * Math.PI * 2.0);
        entityItem2.setAngles(0.25f, 0.25f);
        entityItem2.setPosition((double)a3, (double)a2, (double)a);
        entityItem2.prevDistanceWalkedModified = (float)(Math.random() * 360.0);
        entityItem.posY = (float)(Math.random() * (double)0.2f - (double)0.1f);
        entityItem.motionZ = 0.2f;
        entityItem.prevPosX = (float)(Math.random() * (double)0.2f - (double)0.1f);
    }

    public void setThrower(String a) {
        a.thrower = a;
    }

    @Override
    public void travelToDimension(int a) {
        EntityItem a2;
        a2.attackEntityFrom(DamageSource.generic, a);
    }

    @Override
    public boolean canAttackWithItem() {
        EntityItem a;
        if (a.health > 0) {
            return true;
        }
        return false;
    }

    public ItemStack getEntityItem() {
        EntityItem a;
        ItemStack a2 = a.getDataWatcher().getWatchableObjectItemStack(10);
        if (a2 == null) {
            if (a.worldObj != null) {
                logger.error(new StringBuilder().insert(0, "Item entity ").append(a.getPortalCooldown()).append(" has no item?!").toString());
            }
            return new ItemStack(Blocks.torch);
        }
        return a2;
    }

    public void func_174870_v() {
        EntityItem a;
        a.setInfinitePickupDelay();
        a.delayBeforeCanPickup = 5999;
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

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityItem a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (a3.getEntityItem() != null && a3.getEntityItem().getItem() == Items.wooden_sword && a.canHarmInCreative()) {
            return false;
        }
        EntityItem entityItem = a3;
        entityItem.setOnFireFromLava();
        entityItem.age = (int)((float)entityItem.age - a2);
        if (entityItem.age <= 0) {
            a3.preparePlayerToSpawn();
        }
        return false;
    }

    public boolean cannotPickup() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityItem a;
        void a2;
        void v0 = a2;
        a.age = a2.getShort("Health") & 0xFF;
        a.delayBeforeCanPickup = v0.getShort("Age");
        if (v0.hasKey("PickupDelay")) {
            a.health = a2.getShort("PickupDelay");
        }
        if (a2.hasKey("Owner")) {
            a.owner = a2.getString("Owner");
        }
        if (a2.hasKey("Thrower")) {
            a.thrower = a2.getString("Thrower");
        }
        NBTTagCompound a3 = a2.getCompoundTag("Item");
        EntityItem entityItem = a;
        entityItem.setEntityItemStack(ItemStack.loadItemStackFromNBT(a3));
        if (entityItem.getEntityItem() == null) {
            a.preparePlayerToSpawn();
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem(World world, double d, double d2, double d3, ItemStack itemStack) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityItem a5;
        EntityItem entityItem = a5;
        entityItem((World)a4, (double)a3, (double)a2, (double)a);
        entityItem.setEntityItemStack(itemStack);
    }

    public void setPickupDelay(int a) {
        a.health = a;
    }

    public void setEntityItemStack(ItemStack a) {
        EntityItem a2;
        EntityItem entityItem = a2;
        entityItem.getDataWatcher().addObject(10, a);
        entityItem.getDataWatcher().setObjectWatched(10);
    }

    public String getThrower() {
        EntityItem a;
        return a.owner;
    }
}

