/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.entity.player;

import com.google.common.base.Charsets;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.BlockBanner$1;
import net.minecraft.block.BlockBed;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.command.server.CommandBlockLogic;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityList$EntityEggInfo;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IEntityMultiPart;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.boss.EntityDragonPart;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.player.EntityPlayer$EnumStatus;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.PlayerCapabilities;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.InventoryEnderChest;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.IScoreObjectiveCriteria;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.server.MinecraftServer;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.IInteractionObject;
import net.minecraft.world.LockCode;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings$GameType;
import today.flux.misc.Class2798;
import today.flux.utility.Wrapper;

public abstract class EntityPlayer
extends EntityLivingBase {
    public FoodStats foodStats;
    public Container inventoryContainer;
    public int flyToggleTimer;
    public double prevChasingPosX;
    public int xpCooldown;
    public float prevCameraYaw;
    public boolean sleeping;
    private int sleepTimer;
    public double prevChasingPosY;
    public int experienceLevel;
    public float cameraYaw;
    public int experienceTotal;
    public float renderOffsetX;
    public double prevChasingPosZ;
    public double chasingPosX;
    public Container openContainer;
    private ItemStack itemInUse;
    public EntityFishHook fishEntity;
    public PlayerCapabilities capabilities;
    public float renderOffsetY;
    private BlockPos playerLocation;
    private int xpSeed;
    private int itemInUseCount;
    private boolean spawnForced;
    public BlockPos spawnChunk;
    public double chasingPosY;
    private final GameProfile gameProfile;
    public double chasingPosZ;
    private BlockPos startMinecartRidingCoordinate;
    private InventoryEnderChest theInventoryEnderChest;
    private int lastXPSound;
    public InventoryPlayer inventory;
    private boolean hasReducedDebug;
    public float renderOffsetZ;
    public float experience;
    public float speedOnGround;
    public float speedInAir;

    @Override
    public ItemStack getCurrentArmor(int a) {
        EntityPlayer a2;
        if (a == 0) {
            return a2.inventory.getItemStack();
        }
        return a2.inventory.armorInventory[a - 1];
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        super.writeEntityToNBT(a);
        a2.prevSwingProgress = EntityPlayer.getUUID(entityPlayer.gameProfile);
        NBTTagList a3 = a.getTagList("Inventory", 10);
        a2.inventory.readFromNBT(a3);
        a2.inventory.currentItem = a.getInteger("SelectedItemSlot");
        a2.sleeping = a.getBoolean("Sleeping");
        a2.xpSeed = a.getShort("SleepTimer");
        a2.renderOffsetZ = a.getFloat("XpP");
        a2.flyToggleTimer = a.getInteger("XpLevel");
        a2.experienceTotal = a.getInteger("XpTotal");
        a2.itemInUseCount = a.getInteger("XpSeed");
        if (a2.itemInUseCount == 0) {
            a2.itemInUseCount = a2.lastXPSound.nextInt();
        }
        EntityPlayer entityPlayer2 = a2;
        entityPlayer2.setScore(a.getInteger("Score"));
        if (entityPlayer2.sleeping) {
            EntityPlayer entityPlayer3 = a2;
            a2.spawnChunk = new BlockPos(a2);
            a2.wakeUpPlayer(true, true, false);
        }
        if (a.hasKey("SpawnX", 99)) {
            if (a.hasKey("SpawnY", 99)) {
                if (a.hasKey("SpawnZ", 99)) {
                    EntityPlayer entityPlayer4 = a2;
                    EntityPlayer entityPlayer5 = a2;
                    entityPlayer4.startMinecartRidingCoordinate = new BlockPos(a.getInteger("SpawnX"), a.getInteger("SpawnY"), a.getInteger("SpawnZ"));
                    entityPlayer4.spawnForced = a.getBoolean("SpawnForced");
                }
            }
        }
        EntityPlayer entityPlayer6 = a2;
        entityPlayer6.foodStats.writeNBT(a);
        entityPlayer6.capabilities.writeCapabilitiesToNBT(a);
        if (a.hasKey("EnderItems", 9)) {
            NBTTagList a4 = a.getTagList("EnderItems", 10);
            a2.theInventoryEnderChest.loadInventoryFromNBT(a4);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public EntityPlayer$EnumStatus trySleep(BlockPos a) {
        EntityPlayer entityPlayer;
        EntityPlayer a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            if (a2.canTriggerWalking() || !a2.isPlayerSleeping()) {
                return EntityPlayer$EnumStatus.OTHER_PROBLEM;
            }
            if (!a2.worldObj.provider.canRespawnHere()) {
                return EntityPlayer$EnumStatus.OK;
            }
            if (a2.worldObj.isDaytime()) {
                return EntityPlayer$EnumStatus.NOT_POSSIBLE_HERE;
            }
            if (Math.abs(a2.movedDistance - (double)a.getY()) > 3.0 || Math.abs((double)(a2.renderOffsetY - (double)a.getX())) > 2.0 || Math.abs(a2.limbSwingAmount - (double)a.getZ()) > 3.0) {
                return EntityPlayer$EnumStatus.NOT_SAFE;
            }
            double a3 = 8.0;
            double a4 = 5.0;
            if (!a2.worldObj.getEntitiesWithinAABB(EntityMob.class, new AxisAlignedBB((double)a.getY() - a3, (double)a.getX() - a4, (double)a.getZ() - a3, (double)a.getY() + a3, (double)a.getX() + a4, (double)a.getZ() + a3)).isEmpty()) {
                return EntityPlayer$EnumStatus.NOT_POSSIBLE_NOW;
            }
        }
        if (a2.isPushedByWater()) {
            a2.collideWithEntity(null);
        }
        EntityPlayer entityPlayer2 = a2;
        entityPlayer2.setAngles(0.2f, 0.2f);
        if (entityPlayer2.worldObj.isWater(a)) {
            EntityPlayer entityPlayer3;
            EnumFacing a5 = (EnumFacing)((Object)a2.worldObj.getBlockState(a).getValue(BlockDirectional.FACING));
            float a6 = 0.5f;
            float a7 = 0.5f;
            switch (a5) {
                case NORTH: {
                    a7 = 0.9f;
                    entityPlayer3 = a2;
                    break;
                }
                case WEST: {
                    a7 = 0.1f;
                    entityPlayer3 = a2;
                    break;
                }
                case UP: {
                    a6 = 0.1f;
                    entityPlayer3 = a2;
                    break;
                }
                case EAST: {
                    a6 = 0.9f;
                }
                default: {
                    entityPlayer3 = a2;
                }
            }
            entityPlayer3.func_175139_a(a5);
            EntityPlayer entityPlayer4 = a2;
            entityPlayer = entityPlayer4;
            entityPlayer4.setPosition((float)a.getY() + a6, (float)a.getX() + 0.6875f, (float)a.getZ() + a7);
        } else {
            EntityPlayer entityPlayer5 = a2;
            entityPlayer = entityPlayer5;
            entityPlayer5.setPosition((float)a.getY() + 0.5f, (float)a.getX() + 0.6875f, (float)a.getZ() + 0.5f);
        }
        entityPlayer.sleeping = true;
        EntityPlayer entityPlayer6 = a2;
        EntityPlayer entityPlayer7 = a2;
        a2.xpSeed = 0;
        entityPlayer7.spawnChunk = a;
        entityPlayer7.itemInUseCount = (int)0.0;
        entityPlayer6.prevPosX = 0.0;
        entityPlayer6.flyToggleTimer = (int)0.0;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            a2.worldObj.sendQuittingDisconnectingPacket();
        }
        return EntityPlayer$EnumStatus.TOO_FAR_AWAY;
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityPlayer a2;
        if (a == 9) {
            a2.onLivingUpdate();
            return;
        }
        if (a == 23) {
            a2.hasReducedDebug = false;
            return;
        }
        if (a == 22) {
            a2.hasReducedDebug = true;
            return;
        }
        super.handleStatusUpdate(a);
    }

    public void openEditCommandBlock(CommandBlockLogic a) {
    }

    @Override
    public void applyEntityAttributes() {
        EntityPlayer a;
        if (a.experienceLevel > 0) {
            --a.experienceLevel;
        }
        if (a.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL && a.worldObj.getGameRules().getBoolean("naturalRegeneration")) {
            if (a.getSoundPitch() < a.getAIMoveSpeed()) {
                if (a.capabilities % 20 == false) {
                    a.damageArmor(1.0f);
                }
            }
            if (a.foodStats.needFood()) {
                if (a.capabilities % 10 == false) {
                    EntityPlayer entityPlayer = a;
                    entityPlayer.foodStats.setFoodLevel(entityPlayer.foodStats.getPrevFoodLevel() + 1);
                }
            }
        }
        EntityPlayer entityPlayer = a;
        entityPlayer.inventory.dropAllItems();
        entityPlayer.renderOffsetX = entityPlayer.prevCameraYaw;
        super.updateEntityActionState();
        IAttributeInstance a2 = entityPlayer.getEntityAttribute(SharedMonsterAttributes.knockbackResistance);
        if (!entityPlayer.worldObj.scheduledUpdatesAreImmediate) {
            a2.setBaseValue(a.capabilities.getWalkSpeed());
        }
        EntityPlayer entityPlayer2 = a;
        entityPlayer2.absorptionAmount = entityPlayer2.cameraYaw;
        if (entityPlayer2.sendCommandFeedback()) {
            a.absorptionAmount = (float)((double)a.absorptionAmount + (double)a.cameraYaw * 0.3);
        }
        EntityPlayer entityPlayer3 = a;
        entityPlayer3.func_181013_g((float)a2.getAttributeValue());
        float a3 = MathHelper.sqrt_double(entityPlayer3.flyToggleTimer * a.flyToggleTimer + a.prevPosX * a.prevPosX);
        float a4 = (float)(Math.atan(-entityPlayer3.itemInUseCount * (double)0.2f) * 15.0);
        if (a3 > 0.1f) {
            a3 = 0.1f;
        }
        if (a.xpCooldown == 0 || a.getSoundPitch() <= 0.0f) {
            a3 = 0.0f;
        }
        if (a.xpCooldown != 0 || a.getSoundPitch() <= 0.0f) {
            a4 = 0.0f;
        }
        EntityPlayer entityPlayer4 = a;
        entityPlayer4.prevCameraYaw += (a3 - a.prevCameraYaw) * 0.4f;
        entityPlayer4.prevRenderYawOffset += (a4 - a.prevRenderYawOffset) * 0.8f;
        if (entityPlayer4.getSoundPitch() > 0.0f && !a.isUser()) {
            int a5;
            EntityPlayer entityPlayer5;
            AxisAlignedBB a6 = null;
            if (a.arrowHitTimer != null && !a.arrowHitTimer.addedToChunk) {
                EntityPlayer entityPlayer6 = a;
                entityPlayer5 = entityPlayer6;
                a6 = a.getEntityBoundingBox().union(entityPlayer6.arrowHitTimer.getEntityBoundingBox()).offset(1.0, 0.0, 1.0);
            } else {
                EntityPlayer entityPlayer7 = a;
                entityPlayer5 = entityPlayer7;
                a6 = entityPlayer7.getEntityBoundingBox().offset(1.0, 0.5, 1.0);
            }
            List a7 = entityPlayer5.worldObj.getCollidingBoundingBoxes(a, a6);
            int n = a5 = 0;
            while (n < a7.size()) {
                Entity a8 = (Entity)a7.get(a5);
                if (!a8.addedToChunk) {
                    a.onCriticalHit(a8);
                }
                n = ++a5;
            }
        }
    }

    public void setReducedDebug(boolean a) {
        a.hasReducedDebug = a;
    }

    public void clonePlayer(EntityPlayer a, boolean a2) {
        EntityPlayer entityPlayer;
        EntityPlayer a3;
        if (a2) {
            entityPlayer = a3;
            EntityPlayer entityPlayer2 = a;
            EntityPlayer entityPlayer3 = a;
            EntityPlayer entityPlayer4 = a3;
            EntityPlayer entityPlayer5 = a;
            a3.inventory.copyInventory(a.inventory);
            a3.setAbsorptionAmount(entityPlayer5.getSoundPitch());
            entityPlayer4.foodStats = entityPlayer5.foodStats;
            entityPlayer4.flyToggleTimer = a.flyToggleTimer;
            a3.experienceTotal = entityPlayer3.experienceTotal;
            a3.renderOffsetZ = entityPlayer3.renderOffsetZ;
            a3.setScore(a.getItemInUseCount());
            a3.prevChasingPosZ = entityPlayer2.prevChasingPosZ;
            a3.prevCameraYaw = entityPlayer2.prevCameraYaw;
            a3.newPosZ = a.newPosZ;
        } else {
            if (a3.worldObj.getGameRules().getBoolean("keepInventory")) {
                EntityPlayer entityPlayer6 = a;
                a3.inventory.copyInventory(a.inventory);
                a3.flyToggleTimer = a.flyToggleTimer;
                a3.experienceTotal = entityPlayer6.experienceTotal;
                a3.renderOffsetZ = entityPlayer6.renderOffsetZ;
                a3.setScore(a.getItemInUseCount());
            }
            entityPlayer = a3;
        }
        entityPlayer.itemInUseCount = a.itemInUseCount;
        a3.theInventoryEnderChest = a.theInventoryEnderChest;
        a3.getDataWatcher().addObject(10, a.getDataWatcher().getWatchableObjectByte(10));
    }

    public void displayVillagerTradeGui(IMerchant a) {
    }

    public void triggerAchievement(StatBase a) {
        EntityPlayer a2;
        a2.addStat(a, 1);
    }

    @Override
    public String getSwimSound() {
        return "game.player.hurt";
    }

    @Override
    public void entityInit() {
        EntityPlayer a;
        a.inventoryContainer = a.openContainer;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private void func_175139_a(EnumFacing enumFacing) {
        void a;
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        entityPlayer.renderOffsetY = 0.0f;
        entityPlayer.speedOnGround = 0.0f;
        switch (BlockBanner$1.field_180370_a[a.ordinal()]) {
            case 1: {
                a2.speedOnGround = -1.8f;
                return;
            }
            case 2: {
                a2.speedOnGround = 1.8f;
                return;
            }
            case 3: {
                a2.renderOffsetY = 1.8f;
                return;
            }
            case 4: {
                a2.renderOffsetY = -1.8f;
                return;
            }
        }
    }

    public void displayGui(IInteractionObject a) {
    }

    @Override
    public double getYOffset() {
        return -0.35;
    }

    public boolean isUsingItem() {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addToPlayerScore(Entity a, int a2) {
        Iterator iterator;
        Collection collection;
        EntityPlayer a3;
        EntityPlayer entityPlayer = a3;
        entityPlayer.addScore(a2);
        Collection a4 = entityPlayer.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.TRIGGER);
        if (a instanceof EntityPlayer) {
            a3.triggerAchievement(StatList.field_181725_I);
            Collection collection2 = a4;
            a4.addAll(a3.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.deathCount));
            collection = collection2;
            collection2.addAll(a3.func_175137_e(a));
        } else {
            a3.triggerAchievement(StatList.distanceClimbedStat);
            collection = a4;
        }
        Iterator iterator2 = iterator = collection.iterator();
        while (iterator2.hasNext()) {
            void a5;
            ScoreObjective scoreObjective = (ScoreObjective)iterator.next();
            iterator2 = iterator;
            a3.getWorldScoreboard().getValueFromObjective(a3.getName(), (ScoreObjective)a5).func_96648_a();
        }
    }

    /*
     * WARNING - void declaration
     */
    private Collection func_175137_e(Entity a) {
        int a2;
        int a3;
        EntityPlayer a4;
        ScorePlayerTeam a5 = a4.getWorldScoreboard().createTeam(a4.getName());
        if (a5 != null && (a3 = a5.getChatFormat().getColorIndex()) >= 0 && a3 < IScoreObjectiveCriteria.field_178793_i.length) {
            Iterator iterator;
            Iterator iterator2 = iterator = a4.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.field_178793_i[a3]).iterator();
            while (iterator2.hasNext()) {
                void a6;
                ScoreObjective scoreObjective = (ScoreObjective)iterator.next();
                iterator2 = iterator;
                a4.getWorldScoreboard().getValueFromObjective(a.getSplashSound(), (ScoreObjective)a6).func_96648_a();
            }
        }
        if ((a = a4.getWorldScoreboard().createTeam(a.getSplashSound())) != null && (a2 = a.getChatFormat().getColorIndex()) >= 0 && a2 < IScoreObjectiveCriteria.field_178792_h.length) {
            return a4.getWorldScoreboard().getObjectivesFromCriteria(IScoreObjectiveCriteria.field_178792_h[a2]);
        }
        return Lists.newArrayList();
    }

    public boolean isBlocking() {
        return false;
    }

    @Override
    public String getFallSoundString(int a) {
        if (a > 4) {
            return "game.player.hurt.fall.big";
        }
        return "game.player.hurt.fall.small";
    }

    public void openEditSign(TileEntitySign a) {
    }

    public void stopUsingItem() {
        EntityPlayer entityPlayer;
        EntityPlayer a;
        block25: {
            block23: {
                block22: {
                    block24: {
                        EntityPlayer entityPlayer2;
                        block21: {
                            block19: {
                                block20: {
                                    EntityPlayer entityPlayer3 = a;
                                    entityPlayer3.renderOffsetZ = (float)entityPlayer3.isUser();
                                    if (entityPlayer3.isUser()) {
                                        a.xpCooldown = 0;
                                    }
                                    if (a.itemInUse == null) break block19;
                                    ItemStack a2 = a.inventory.getItemStack();
                                    if (a2 != a.itemInUse) break block20;
                                    if (a.lastXPSound <= 25) {
                                        if (a.lastXPSound % 4 == 0) {
                                            a.setItemInUse(a2, 5);
                                        }
                                    }
                                    if (--a.lastXPSound != 0 || a.worldObj.scheduledUpdatesAreImmediate) break block19;
                                    EntityPlayer entityPlayer4 = a;
                                    entityPlayer2 = entityPlayer4;
                                    entityPlayer4.onLivingUpdate();
                                    break block21;
                                }
                                a.onUpdate();
                            }
                            entityPlayer2 = a;
                        }
                        if (entityPlayer2.xpCooldown > 0) {
                            --a.xpCooldown;
                        }
                        if (!a.canTriggerWalking()) break block22;
                        EntityPlayer entityPlayer5 = a;
                        ++entityPlayer5.xpSeed;
                        if (entityPlayer5.xpSeed > 100) {
                            a.xpSeed = 100;
                        }
                        if (a.worldObj.scheduledUpdatesAreImmediate) break block23;
                        if (a.isPlayer()) break block24;
                        EntityPlayer entityPlayer6 = a;
                        entityPlayer = entityPlayer6;
                        entityPlayer6.wakeUpPlayer(true, true, false);
                        break block25;
                    }
                    if (!a.worldObj.isDaytime()) break block23;
                    EntityPlayer entityPlayer7 = a;
                    entityPlayer = entityPlayer7;
                    entityPlayer7.wakeUpPlayer(false, true, true);
                    break block25;
                }
                if (a.xpSeed > 0) {
                    EntityPlayer entityPlayer8 = a;
                    ++entityPlayer8.xpSeed;
                    if (entityPlayer8.xpSeed >= 110) {
                        a.xpSeed = 0;
                    }
                }
            }
            entityPlayer = a;
        }
        super.onKillCommand();
        if (!a.worldObj.scheduledUpdatesAreImmediate && a.inventoryContainer != null && !a.inventoryContainer.getCanCraft(a)) {
            EntityPlayer entityPlayer9 = a;
            entityPlayer9.entityInit();
            entityPlayer9.inventoryContainer = entityPlayer9.openContainer;
        }
        if (a.getAlwaysRenderNameTag() && a.capabilities.allowFlying) {
            a.updateRiderPosition();
        }
        EntityPlayer entityPlayer10 = a;
        entityPlayer10.prevChasingPosY = entityPlayer10.chasingPosZ;
        entityPlayer10.chasingPosX = entityPlayer10.prevChasingPosZ;
        entityPlayer10.chasingPosY = entityPlayer10.prevChasingPosX;
        double a3 = entityPlayer10.movedDistance - a.chasingPosZ;
        float a4 = entityPlayer10.renderOffsetY - a.prevChasingPosZ;
        double a5 = entityPlayer10.limbSwingAmount - a.prevChasingPosX;
        double a6 = 10.0;
        if (a3 > a6) {
            a.prevChasingPosY = a.chasingPosZ = a.movedDistance;
        }
        if (a5 > a6) {
            a.chasingPosY = a.prevChasingPosX = a.limbSwingAmount;
        }
        if (a4 > a6) {
            float f = a.renderOffsetY;
            a.prevChasingPosZ = f;
            a.chasingPosX = f;
        }
        if (a3 < -a6) {
            a.prevChasingPosY = a.chasingPosZ = a.movedDistance;
        }
        if (a5 < -a6) {
            a.chasingPosY = a.prevChasingPosX = a.limbSwingAmount;
        }
        if (a4 < -a6) {
            float f = a.renderOffsetY;
            a.prevChasingPosZ = f;
            a.chasingPosX = f;
        }
        EntityPlayer entityPlayer11 = a;
        entityPlayer11.chasingPosZ += a3 * 0.25;
        entityPlayer11.prevChasingPosX += a5 * 0.25;
        entityPlayer11.prevChasingPosZ += a4 * 0.25;
        if (entityPlayer11.arrowHitTimer == null) {
            a.playerLocation = null;
        }
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            EntityPlayer entityPlayer12 = a;
            EntityPlayer entityPlayer13 = a;
            entityPlayer12.foodStats.onUpdate(entityPlayer13);
            entityPlayer12.triggerAchievement(StatList.field_181734_R);
            if (entityPlayer13.isPlayerSleeping()) {
                a.triggerAchievement(StatList.field_181731_O);
            }
        }
        int a7 = 29999999;
        EntityPlayer entityPlayer14 = a;
        double a8 = MathHelper.func_181160_c(entityPlayer14.movedDistance, -2.9999999E7, 2.9999999E7);
        double a9 = MathHelper.func_181160_c(entityPlayer14.limbSwingAmount, -2.9999999E7, 2.9999999E7);
        if (a8 != a.movedDistance || a9 != a.limbSwingAmount) {
            a.setPosition(a8, a.renderOffsetY, a9);
        }
    }

    @Override
    public void damageArmor(float a) {
        EntityPlayer a2;
        a2.inventory.damageArmor(a);
    }

    @Override
    public boolean isMovementBlocked() {
        EntityPlayer a;
        if (a.getSoundPitch() <= 0.0f || a.canTriggerWalking()) {
            return true;
        }
        return false;
    }

    public void clearItemInUse() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        super.onUpdate();
        entityPlayer.dataWatcher.updateObject(16, (byte)0);
        entityPlayer.dataWatcher.updateObject(17, Float.valueOf(0.0f));
        entityPlayer.dataWatcher.updateObject(18, 0);
        entityPlayer.dataWatcher.updateObject(10, (byte)0);
    }

    public void collideWithPlayer(Entity a) {
    }

    @Override
    public void onKillEntity(EntityLivingBase a) {
        EntityList$EntityEggInfo a2;
        EntityPlayer a3;
        if (a instanceof IMob) {
            a3.triggerAchievement(AchievementList.blazeRod);
        }
        if ((a2 = (EntityList$EntityEggInfo)EntityList.classToIDMapping.get(EntityList.getEntityID(a))) != null) {
            a3.triggerAchievement(a2.field_151512_d);
        }
    }

    public void setScore(int a) {
        EntityPlayer a2;
        a2.dataWatcher.addObject(18, a);
    }

    @Override
    public boolean isEntityInsideOpaqueBlock() {
        EntityPlayer a;
        if (a.sleeping) {
            if (a.xpSeed >= 100) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void wakeUpPlayer(boolean bl, boolean bl2, boolean bl3) {
        void a;
        void a2;
        void a3;
        EntityPlayer a4;
        EntityPlayer entityPlayer = this;
        entityPlayer.setAngles(0.6f, 1.8f);
        EntityPlayer entityPlayer2 = a4;
        IBlockState a5 = entityPlayer.worldObj.getBlockState(entityPlayer2.spawnChunk);
        if (entityPlayer2.spawnChunk != null && a5.getBlock() == Blocks.diamond_ore) {
            BlockPos a6;
            EntityPlayer entityPlayer3 = a4;
            entityPlayer3.worldObj.setBlockState(entityPlayer3.spawnChunk, a5.withProperty(BlockBed.OCCUPIED, Boolean.valueOf(false)), 4);
            EntityPlayer entityPlayer4 = a4;
            BlockPos blockPos = BlockBed.getSafeExitLocation(entityPlayer4.worldObj, entityPlayer4.spawnChunk, 0);
            if (a6 == null) {
                a6 = a4.spawnChunk.east();
            }
            a4.setPosition((float)a6.getY() + 0.5f, (float)a6.getX() + 0.1f, (float)a6.getZ() + 0.5f);
        }
        a4.sleeping = false;
        if (!a4.worldObj.scheduledUpdatesAreImmediate && a3 != false) {
            a4.worldObj.sendQuittingDisconnectingPacket();
        }
        a4.xpSeed = a2 != false ? 0 : 100;
        if (a != false) {
            EntityPlayer entityPlayer5 = a4;
            entityPlayer5.setSpawnPoint(entityPlayer5.spawnChunk, false);
        }
    }

    public abstract boolean isUser();

    public boolean isInBed() {
        EntityPlayer a;
        return a.spawnForced;
    }

    public int getItemInUseCount() {
        EntityPlayer a;
        return a.dataWatcher.getWatchableObjectInt(18);
    }

    public float getArmorVisibility() {
        int n;
        EntityPlayer a;
        int a2 = 0;
        ItemStack[] itemStackArray = a.inventory.armorInventory;
        int n2 = a.inventory.armorInventory.length;
        int n3 = n = 0;
        while (n3 < n2) {
            if (itemStackArray[n] != null) {
                ++a2;
            }
            n3 = ++n;
        }
        return (float)a2 / (float)a.inventory.armorInventory.length;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityPlayer entityPlayer;
        EntityPlayer a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (a3.capabilities.allowFlying && !a.isProjectile()) {
            return false;
        }
        a3.deathTime = 0;
        if (entityPlayer.getSoundPitch() <= 0.0f) {
            return false;
        }
        if (a3.canTriggerWalking() && !a3.worldObj.scheduledUpdatesAreImmediate) {
            a3.wakeUpPlayer(true, true, false);
        }
        if (a.isCreativePlayer()) {
            if (a3.worldObj.getDifficulty() == EnumDifficulty.PEACEFUL) {
                a2 = 0.0f;
            }
            if (a3.worldObj.getDifficulty() == EnumDifficulty.NORMAL) {
                a2 = a2 / 2.0f + 1.0f;
            }
            if (a3.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                a2 = a2 * 3.0f / 2.0f;
            }
        }
        if (a2 == 0.0f) {
            return false;
        }
        Entity a4 = a.getSourceOfDamage();
        if (a4 instanceof EntityArrow && ((EntityArrow)a4).shootingEntity != null) {
            a4 = ((EntityArrow)a4).shootingEntity;
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    public boolean isPlayerSleeping() {
        EntityPlayer a;
        if (a.getSoundPitch() > 0.0f && a.getSoundPitch() < a.getAIMoveSpeed()) {
            return true;
        }
        return false;
    }

    public int getItemInUseDuration() {
        EntityPlayer a;
        if (a.capabilities.allowFlying) {
            return 0;
        }
        return 80;
    }

    public void addScore(int a) {
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        int a3 = entityPlayer.getItemInUseCount();
        entityPlayer.dataWatcher.addObject(18, a3 + a);
    }

    public void setSpawnPoint(BlockPos a, boolean a2) {
        if (a != null) {
            EntityPlayer a3;
            EntityPlayer entityPlayer = a3;
            entityPlayer.startMinecartRidingCoordinate = a;
            entityPlayer.spawnForced = a2;
            return;
        }
        a3.startMinecartRidingCoordinate = null;
        a3.spawnForced = false;
    }

    public boolean canEat(boolean a) {
        EntityPlayer a2;
        if ((a || a2.foodStats.needFood()) && !a2.capabilities.allowFlying) {
            return true;
        }
        return false;
    }

    @Override
    public void onUpdate() {
        EntityPlayer a;
        a.itemInUse = null;
        a.lastXPSound = 0;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            a.setSprinting(false);
        }
    }

    public boolean interactWith(Entity a) {
        ItemStack a2;
        EntityPlayer a3;
        if (a3.isUser()) {
            if (a instanceof IInventory) {
                a3.displayGUIChest((IInventory)((Object)a));
            }
            return false;
        }
        ItemStack a4 = a3.getItemInUse();
        ItemStack itemStack = a2 = a4 != null ? a4.copy() : null;
        if (!a.interactFirst(a3)) {
            if (a4 != null && a instanceof EntityLivingBase) {
                if (a3.capabilities.isCreativeMode) {
                    a4 = a2;
                }
                if (a4.interactWithEntity(a3, (EntityLivingBase)a)) {
                    if (a4.itemDamage <= 0 && !a3.capabilities.isCreativeMode) {
                        a3.onItemUseFinish();
                    }
                    return true;
                }
            }
            return false;
        }
        if (a4 != null && a4 == a3.getItemInUse()) {
            if (a4.itemDamage <= 0 && !a3.capabilities.isCreativeMode) {
                a3.onItemUseFinish();
            } else if (a4.itemDamage < a2.itemDamage && a3.capabilities.isCreativeMode) {
                a4.itemDamage = a2.itemDamage;
            }
        }
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public float getBedOrientationInDegrees() {
        EntityPlayer a;
        if (a.spawnChunk != null) {
            EntityPlayer entityPlayer = a;
            EnumFacing a2 = (EnumFacing)((Object)entityPlayer.worldObj.getBlockState(entityPlayer.spawnChunk).getValue(BlockDirectional.FACING));
            switch (a2) {
                case NORTH: {
                    return 90.0f;
                }
                case WEST: {
                    return 270.0f;
                }
                case UP: {
                    return 0.0f;
                }
                case EAST: {
                    return 180.0f;
                }
            }
        }
        return 0.0f;
    }

    private void addMovementStat(double a, double a2, double a3) {
        EntityPlayer a4;
        if (a4.arrowHitTimer != null) {
            double d = a;
            double d2 = a2;
            double d3 = a3;
            int a5 = Math.round(MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3) * 100.0f);
            if (a5 > 0) {
                if (a4.arrowHitTimer instanceof EntityMinecart) {
                    EntityPlayer entityPlayer = a4;
                    entityPlayer.addStat(StatList.field_181728_L, a5);
                    if (entityPlayer.playerLocation == null) {
                        EntityPlayer entityPlayer2 = a4;
                        a4.playerLocation = new BlockPos(a4);
                        return;
                    }
                    EntityPlayer entityPlayer3 = a4;
                    if (entityPlayer3.playerLocation.distanceSq(MathHelper.floor_double(entityPlayer3.movedDistance), MathHelper.floor_double(a4.renderOffsetY), MathHelper.floor_double(a4.limbSwingAmount)) >= 1000000.0) {
                        a4.triggerAchievement(AchievementList.fullBeacon);
                        return;
                    }
                } else {
                    EntityPlayer entityPlayer = a4;
                    if (a4.arrowHitTimer instanceof EntityBoat) {
                        entityPlayer.addStat(StatList.field_181741_Y, a5);
                        return;
                    }
                    EntityPlayer entityPlayer4 = a4;
                    if (entityPlayer.arrowHitTimer instanceof EntityPig) {
                        entityPlayer4.addStat(StatList.junkFishedStat, a5);
                        return;
                    }
                    if (entityPlayer4.arrowHitTimer instanceof EntityHorse) {
                        a4.addStat(StatList.field_181740_X, a5);
                    }
                }
            }
        }
    }

    @Override
    public int getMaxInPortalTime() {
        EntityPlayer a;
        return a.xpSeed;
    }

    public boolean isPlayerFullyAsleep() {
        EntityPlayer a;
        if (a.itemInUse != null) {
            return true;
        }
        return false;
    }

    public void onItemUseFinish() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        entityPlayer.inventory.setInventorySlotContents(entityPlayer.inventory.currentItem, null);
    }

    public ItemStack getItemInUse() {
        EntityPlayer a;
        return a.inventory.getItemStack();
    }

    public boolean isSpawnForced() {
        EntityPlayer a;
        if (!a.capabilities.disableDamage) {
            return true;
        }
        return false;
    }

    public boolean shouldHeal() {
        EntityPlayer a;
        return a.capabilities.allowEdit;
    }

    @Override
    public float getAIMoveSpeed() {
        EntityPlayer a;
        return (float)a.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue();
    }

    public void attackTargetEntityWithCurrentItem(Entity a) {
        EntityPlayer a2;
        if (a.isOutsideBorder() && !a.hitByEntity(a2)) {
            int n;
            float a3 = (float)a2.getEntityAttribute(SharedMonsterAttributes.movementSpeed).getAttributeValue();
            int a4 = 0;
            float a5 = 0.0f;
            if (a instanceof EntityLivingBase) {
                a5 = EnchantmentHelper.func_152377_a(a2.getHeldItem(), ((EntityLivingBase)a).getCreatureAttribute());
                n = a4;
            } else {
                a5 = EnchantmentHelper.func_152377_a(a2.getHeldItem(), EnumCreatureAttribute.UNDEFINED);
                n = a4;
            }
            a4 = n + EnchantmentHelper.getKnockbackModifier(a2);
            if (a2.sendCommandFeedback()) {
                ++a4;
            }
            if (a3 > 0.0f || a5 > 0.0f) {
                boolean a6;
                boolean a7 = a2.experienceLevel > 0.0f && a2.xpCooldown == 0 && !a2.isEntityAlive() && !a2.canBeCollidedWith() && !a2.isPotionActive(Potion.blindness) && a2.arrowHitTimer == null && a instanceof EntityLivingBase;
                if (a7 && a3 > 0.0f) {
                    a3 *= 1.5f;
                }
                a3 += a5;
                boolean bl = false;
                int a8 = EnchantmentHelper.getFireAspectModifier(a2);
                if (a instanceof EntityLivingBase && a8 > 0 && !a.getAlwaysRenderNameTag()) {
                    a6 = true;
                    a.travelToDimension(1);
                }
                Entity entity = a;
                double a9 = entity.posY;
                double a10 = entity.motionZ;
                double a11 = entity.prevPosX;
                if (a.attackEntityFrom(DamageSource.causePlayerDamage(a2), a3)) {
                    IEntityMultiPart a12;
                    if (!(a4 <= 0 || a2 == Wrapper.mc.thePlayer && Class2798.noSlow.isEnabled())) {
                        a.addVelocity(-MathHelper.cos(a2.experienceTotal * (float)Math.PI / 180.0f) * (float)a4 * 0.5f, 0.1, MathHelper.sqrt_float(a2.experienceTotal * (float)Math.PI / 180.0f) * (float)a4 * 0.5f);
                        EntityPlayer entityPlayer = a2;
                        entityPlayer.flyToggleTimer *= 0.6;
                        entityPlayer.prevPosX *= 0.6;
                        entityPlayer.setJumping(false);
                    }
                    if (a instanceof EntityPlayerMP && a.preventEntitySpawning) {
                        ((EntityPlayerMP)a).playerNetServerHandler.sendPacket(new S12PacketEntityVelocity(a));
                        Entity entity2 = a;
                        Entity entity3 = a;
                        entity3.preventEntitySpawning = false;
                        entity3.posY = a9;
                        entity2.motionZ = a10;
                        entity2.prevPosX = a11;
                    }
                    if (a7) {
                        a2.collideWithPlayer(a);
                    }
                    if (a5 > 0.0f) {
                        a2.onEnchantmentCritical(a);
                    }
                    if (a3 >= 18.0f) {
                        a2.triggerAchievement(AchievementList.bookcase);
                    }
                    a2.setLastAttacker(a);
                    if (a instanceof EntityLivingBase) {
                        EnchantmentHelper.applyThornEnchantments((EntityLivingBase)a, a2);
                    }
                    EntityPlayer entityPlayer = a2;
                    EnchantmentHelper.applyArthropodEnchantments(entityPlayer, a);
                    ItemStack a13 = entityPlayer.getItemInUse();
                    Entity a14 = a;
                    if (a14 instanceof EntityDragonPart && (a12 = ((EntityDragonPart)a).entityDragonObj) instanceof EntityLivingBase) {
                        a14 = (EntityLivingBase)((Object)a12);
                    }
                    if (a13 != null && a14 instanceof EntityLivingBase) {
                        a13.hitEntity((EntityLivingBase)a14, a2);
                        if (a13.itemDamage <= 0) {
                            a2.onItemUseFinish();
                        }
                    }
                    if (a instanceof EntityLivingBase) {
                        a2.addStat(StatList.distanceByBoatStat, Math.round(a3 * 10.0f));
                        if (a8 > 0) {
                            a.travelToDimension(a8 * 4);
                        }
                    }
                    a2.setAbsorptionAmount(0.3f);
                    return;
                }
                if (a6) {
                    a.updateRiderPosition();
                }
            }
        }
    }

    public boolean canAttackPlayer(EntityPlayer a) {
        EntityPlayer a2;
        Team a3 = a2.getTeam();
        Team a4 = a.getTeam();
        if (a3 == null) {
            return true;
        }
        if (!a3.isSameTeam(a4)) {
            return true;
        }
        return a3.getSeeFriendlyInvisiblesEnabled();
    }

    @Override
    public void damageEntity(DamageSource a, float a2) {
        EntityPlayer a3;
        if (!a3.isEntityInvulnerable(a)) {
            if (!a.isDifficultyScaled() && a3.sendCommandFeedback() && a2 > 0.0f) {
                a2 = (1.0f + a2) * 0.5f;
            }
            EntityPlayer entityPlayer = a3;
            EntityPlayer entityPlayer2 = a3;
            a2 = entityPlayer2.applyArmorCalculations(a, a2);
            float a4 = a2 = entityPlayer.applyPotionDamageCalculations(a, a2);
            a2 = Math.max(a2 - a3.getEyeHeight(), 0.0f);
            entityPlayer.addExhaustion(entityPlayer2.getEyeHeight() - (a4 - a2));
            if (a2 != 0.0f) {
                EntityPlayer entityPlayer3 = a3;
                entityPlayer3.setAbsorptionAmount(a.getHungerDamage());
                float a5 = entityPlayer3.getSoundPitch();
                entityPlayer3.setAbsorptionAmount(entityPlayer3.getSoundPitch() - a2);
                entityPlayer3.getCombatTracker().trackDamage(a, a5, a2);
                if (a2 < 3.4028235E37f) {
                    a3.addStat(StatList.playerKillsStat, Math.round(a2 * 10.0f));
                }
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem dropOneItem(boolean bl) {
        void a;
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        return entityPlayer.dropItem(this.inventory.decrStackSize(entityPlayer.inventory.currentItem, a != false && a2.inventory.getItemStack() != null ? a2.inventory.getItemStack().itemDamage : 1), false, true);
    }

    @Override
    public ItemStack[] getInventory() {
        EntityPlayer a;
        return a.inventory.armorInventory;
    }

    public boolean isAllowEdit() {
        EntityPlayer a;
        return a.hasReducedDebug;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public IChatComponent getDisplayName() {
        void a;
        EntityPlayer a2;
        ChatComponentText chatComponentText = new ChatComponentText(ScorePlayerTeam.formatPlayerName(a2.getTeam(), a2.getName()));
        ChatStyle chatStyle = chatComponentText.getChatStyle().setChatClickEvent(new ClickEvent(ClickEvent$Action.RUN_COMMAND, new StringBuilder().insert(0, "/msg ").append(a2.getName()).append(" ").toString()));
        void v1 = a;
        chatComponentText.getChatStyle().setChatHoverEvent(a2.getHoverEvent());
        v1.getChatStyle().setInsertion(a2.getName());
        return v1;
    }

    @Override
    public int getPortalCooldown() {
        EntityPlayer a;
        return a.inventory.getFieldCount();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityPlayer a2;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        EntityPlayer entityPlayer = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        void v2 = a;
        void v3 = a;
        void v4 = a;
        a.setTag("Inventory", a2.inventory.writeToNBT(new NBTTagList()));
        v4.setInteger("SelectedItemSlot", a2.inventory.currentItem);
        v4.setBoolean("Sleeping", a2.sleeping);
        v3.setShort("SleepTimer", (short)a2.xpSeed);
        v3.setFloat("XpP", a2.renderOffsetZ);
        v2.setInteger("XpLevel", a2.flyToggleTimer);
        v2.setInteger("XpTotal", a2.experienceTotal);
        nBTTagCompound2.setInteger("XpSeed", a2.itemInUseCount);
        nBTTagCompound2.setInteger("Score", a2.getItemInUseCount());
        if (entityPlayer.startMinecartRidingCoordinate != null) {
            void v5 = a;
            void v6 = a;
            v6.setInteger("SpawnX", a2.startMinecartRidingCoordinate.getY());
            v6.setInteger("SpawnY", a2.startMinecartRidingCoordinate.getX());
            v5.setInteger("SpawnZ", a2.startMinecartRidingCoordinate.getZ());
            v5.setBoolean("SpawnForced", a2.spawnForced);
        }
        EntityPlayer entityPlayer2 = a2;
        entityPlayer2.foodStats.readNBT((NBTTagCompound)a);
        void v8 = a;
        entityPlayer2.capabilities.readCapabilitiesFromNBT((NBTTagCompound)v8);
        v8.setTag("EnderItems", a2.theInventoryEnderChest.saveInventoryToNBT());
        ItemStack a3 = a2.inventory.getItemStack();
        if (a3 != null && a3.getItem() != null) {
            a.setTag("SelectedItem", a3.writeToNBT(new NBTTagCompound()));
        }
    }

    @Override
    public ItemStack getEquipmentInSlot(int a) {
        EntityPlayer a2;
        return a2.inventory.armorItemInSlot(a);
    }

    public int getScore() {
        EntityPlayer a;
        return a.itemInUseCount;
    }

    public void addExperience(int a) {
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        entityPlayer.flyToggleTimer -= a;
        if (entityPlayer.flyToggleTimer < 0) {
            EntityPlayer entityPlayer2 = a2;
            a2.flyToggleTimer = 0;
            entityPlayer2.renderOffsetZ = 0.0f;
            entityPlayer2.experienceTotal = 0;
        }
        a2.itemInUseCount = a2.lastXPSound.nextInt();
    }

    /*
     * WARNING - void declaration
     */
    public EntityPlayer(World world, GameProfile gameProfile) {
        EntityPlayer entityPlayer;
        boolean bl;
        void a;
        void a2;
        EntityPlayer a3;
        EntityPlayer entityPlayer2 = a3;
        EntityPlayer entityPlayer3 = a3;
        EntityPlayer entityPlayer4 = a3;
        super((World)a2);
        EntityPlayer entityPlayer5 = a3;
        a3.inventory = new InventoryPlayer(a3);
        EntityPlayer entityPlayer6 = a3;
        entityPlayer5.theInventoryEnderChest = new InventoryEnderChest();
        EntityPlayer entityPlayer7 = a3;
        entityPlayer4.foodStats = new FoodStats();
        EntityPlayer entityPlayer8 = a3;
        entityPlayer4.capabilities = new PlayerCapabilities();
        entityPlayer4.speedInAir = 0.1f;
        entityPlayer3.cameraYaw = 0.02f;
        entityPlayer3.hasReducedDebug = false;
        entityPlayer2.prevSwingProgress = EntityPlayer.getUUID((GameProfile)a);
        entityPlayer2.gameProfile = gameProfile;
        EntityPlayer entityPlayer9 = a3;
        InventoryPlayer inventoryPlayer = a3.inventory;
        if (!a2.scheduledUpdatesAreImmediate) {
            bl = true;
            entityPlayer = a3;
        } else {
            bl = false;
            entityPlayer = a3;
        }
        entityPlayer2.openContainer = new ContainerPlayer(inventoryPlayer, bl, entityPlayer);
        EntityPlayer entityPlayer10 = a3;
        entityPlayer10.inventoryContainer = a3.openContainer;
        BlockPos a4 = a2.getSpawnPoint();
        a3.setLocationAndAngles((double)a4.getY() + 0.5, a4.getX() + 1, (double)a4.getZ() + 0.5, 0.0f, 0.0f);
        entityPlayer10.renderYawOffset = 180.0f;
        a3.ticksExisted = 20;
    }

    public Scoreboard getWorldScoreboard() {
        EntityPlayer a;
        return a.worldObj.getScoreboard();
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem dropItem(ItemStack a, boolean a2, boolean a3) {
        EntityPlayer entityPlayer;
        void a4;
        EntityPlayer a5;
        if (a == null) {
            return null;
        }
        if (a.itemDamage == 0) {
            return null;
        }
        float a6 = a5.renderOffsetY - (double)0.3f + (double)a5.getAbsorptionAmount();
        EntityPlayer entityPlayer2 = a5;
        EntityItem entityItem = new EntityItem(entityPlayer2.worldObj, entityPlayer2.movedDistance, a6, a5.limbSwingAmount, a);
        a4.setPickupDelay(40);
        if (a3) {
            a4.setThrower(a5.getName());
        }
        if (a2) {
            EntityPlayer entityPlayer3 = a5;
            entityPlayer = entityPlayer3;
            float a7 = entityPlayer3.lastXPSound.nextFloat() * 0.5f;
            float a8 = entityPlayer3.lastXPSound.nextFloat() * (float)Math.PI * 2.0f;
            void v3 = a4;
            v3.posY = -MathHelper.cos(a8) * a7;
            v3.prevPosX = MathHelper.sqrt_float(a8) * a7;
            a4.motionZ = 0.2f;
        } else {
            float a9 = 0.3f;
            void v4 = a4;
            EntityPlayer entityPlayer4 = a5;
            entityPlayer = entityPlayer4;
            void v6 = a4;
            EntityPlayer entityPlayer5 = a5;
            v6.posY = -MathHelper.cos(a5.experienceTotal / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(entityPlayer5.isJumping / 180.0f * (float)Math.PI) * a9;
            EntityPlayer entityPlayer6 = a5;
            v6.prevPosX = MathHelper.sqrt_float(entityPlayer5.experienceTotal / 180.0f * (float)Math.PI) * MathHelper.sqrt_float(entityPlayer6.isJumping / 180.0f * (float)Math.PI) * a9;
            a4.motionZ = -MathHelper.cos(entityPlayer6.isJumping / 180.0f * (float)Math.PI) * a9 + 0.1f;
            float a10 = entityPlayer4.lastXPSound.nextFloat() * (float)Math.PI * 2.0f;
            a9 = 0.02f * a5.lastXPSound.nextFloat();
            v4.posY += Math.cos(a10) * (double)a9;
            a4.motionZ += (double)((a5.lastXPSound.nextFloat() - a5.lastXPSound.nextFloat()) * 0.1f);
            v4.prevPosX += Math.sin(a10) * (double)a9;
        }
        entityPlayer.joinEntityItemWithWorld((EntityItem)a4);
        if (a3) {
            a5.triggerAchievement(StatList.deathsStat);
        }
        return a4;
    }

    public void displayGUIChest(IInventory a) {
    }

    public void addStat(StatBase a, int a2) {
    }

    public void closeScreen() {
        EntityPlayer a;
        if (!a.capabilities.disableDamage) {
            super.setInWeb();
        }
    }

    @Override
    private boolean isPlayer() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        if (entityPlayer.worldObj.getBlockState(entityPlayer.spawnChunk).getBlock() == Blocks.diamond_ore) {
            return true;
        }
        return false;
    }

    public FoodStats getFoodStats() {
        EntityPlayer a;
        return a.foodStats;
    }

    public void func_175145_a(StatBase a) {
    }

    /*
     * Enabled aggressive block sorting
     */
    public float getToolDigEfficiency(Block a) {
        float f;
        EntityPlayer a2;
        float a3 = a2.inventory.getStrVsBlock(a);
        if (f > 1.0f) {
            EntityPlayer entityPlayer = a2;
            int a4 = EnchantmentHelper.getLootingModifier(entityPlayer);
            ItemStack a5 = entityPlayer.inventory.getItemStack();
            if (a4 > 0 && a5 != null) {
                int n = a4;
                a3 += (float)(n * n + 1);
            }
        }
        if (a2.isPotionActive(Potion.healthBoost)) {
            a3 *= 1.0f + (float)(a2.getActivePotionEffect(Potion.healthBoost).getAmplifier() + 1) * 0.2f;
        }
        if (a2.isPotionActive(Potion.poison)) {
            float f2;
            float a6 = 1.0f;
            switch (a2.getActivePotionEffect(Potion.poison).getAmplifier()) {
                case 0: {
                    a6 = 0.3f;
                    f2 = a3;
                    break;
                }
                case 1: {
                    a6 = 0.09f;
                    f2 = a3;
                    break;
                }
                case 2: {
                    a6 = 0.0027f;
                    f2 = a3;
                    break;
                }
                default: {
                    a6 = 8.1E-4f;
                    f2 = a3;
                }
            }
            a3 = f2 * a6;
        }
        if (a2.isInsideOfMaterial(Material.coral) && !EnchantmentHelper.getAquaAffinityModifier(a2)) {
            a3 /= 5.0f;
        }
        if (a2.xpCooldown == 0) {
            a3 /= 5.0f;
        }
        return a3;
    }

    @Override
    public void updateRidden() {
        EntityPlayer a;
        if (!a.worldObj.scheduledUpdatesAreImmediate && a.isSilent()) {
            a.collideWithEntity(null);
            a.setSilent(false);
            return;
        }
        EntityPlayer entityPlayer = a;
        double a2 = entityPlayer.movedDistance;
        float a3 = entityPlayer.renderOffsetY;
        double a4 = entityPlayer.limbSwingAmount;
        int a5 = entityPlayer.experienceTotal;
        float a6 = entityPlayer.isJumping;
        super.onDeathUpdate();
        entityPlayer.renderOffsetX = entityPlayer.prevCameraYaw;
        entityPlayer.prevCameraYaw = 0.0f;
        entityPlayer.addMovementStat(entityPlayer.movedDistance - a2, a.renderOffsetY - a3, a.limbSwingAmount - a4);
        if (entityPlayer.arrowHitTimer instanceof EntityPig) {
            EntityPlayer entityPlayer2 = a;
            a.isJumping = a6;
            entityPlayer2.experienceTotal = a5;
            entityPlayer2.prevChasingPosZ = ((EntityPig)a.arrowHitTimer).cameraPitch;
        }
    }

    public void joinEntityItemWithWorld(EntityItem a) {
        EntityPlayer a2;
        a2.worldObj.spawnEntityInWorld(a);
    }

    public BlockPos getBedLocation() {
        EntityPlayer a;
        return a.startMinecartRidingCoordinate;
    }

    public void addChatComponentMessage(IChatComponent a) {
    }

    @Override
    public int getExperiencePoints(EntityPlayer a) {
        EntityPlayer a2;
        if (a2.worldObj.getGameRules().getBoolean("keepInventory")) {
            return 0;
        }
        int a3 = a2.flyToggleTimer * 7;
        if (a3 > 100) {
            return 100;
        }
        return a3;
    }

    public EntityItem dropPlayerItemWithRandomChoice(ItemStack a, boolean a2) {
        EntityPlayer a3;
        return a3.dropItem(a, false, false);
    }

    @Override
    public Team getTeam() {
        EntityPlayer a;
        return a.getWorldScoreboard().createTeam(a.getName());
    }

    public ItemStack getCurrentEquippedItem() {
        EntityPlayer a;
        return a.itemInUse;
    }

    public boolean isWearing(EnumPlayerModelParts a) {
        EntityPlayer a2;
        if ((a2.getDataWatcher().getWatchableObjectByte(10) & a.getPartId()) == a.getPartId()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void removeExperienceLevel(int a) {
        EntityPlayer a2;
        EntityPlayer entityPlayer = a2;
        entityPlayer.flyToggleTimer += a;
        if (entityPlayer.flyToggleTimer < 0) {
            EntityPlayer entityPlayer2 = a2;
            a2.flyToggleTimer = 0;
            entityPlayer2.renderOffsetZ = 0.0f;
            entityPlayer2.experienceTotal = 0;
        }
        if (a > 0) {
            if (a2.flyToggleTimer % 5 == 0 && (float)a2.sleepTimer < (float)a2.capabilities - 100.0f) {
                void a3;
                float f = a2.flyToggleTimer > 30 ? 1.0f : (float)a2.flyToggleTimer / 30.0f;
                EntityPlayer entityPlayer3 = a2;
                entityPlayer3.worldObj.playSoundAtEntity(a2, "random.levelup", (float)(a3 * 0.75f), 1.0f);
                a2.sleepTimer = (int)entityPlayer3.capabilities;
            }
        }
    }

    @Override
    public boolean getAlwaysRenderNameTagForRender() {
        return MinecraftServer.N().d[0].getGameRules().getBoolean("sendCommandFeedback");
    }

    public InventoryEnderChest getInventoryEnderChest() {
        EntityPlayer a;
        return a.theInventoryEnderChest;
    }

    @Override
    public boolean replaceItemInInventory(int a, ItemStack a2) {
        EntityPlayer a3;
        if (a >= 0 && a < a3.inventory.mainInventory.length) {
            a3.inventory.setInventorySlotContents(a, a2);
            return true;
        }
        int a4 = a - 100;
        if (a4 >= 0 && a4 < a3.inventory.armorInventory.length) {
            int a5 = a4 + 1;
            if (a2 != null && a2.getItem() != null) {
                if (a2.getItem() instanceof ItemArmor) {
                    if (EntityLiving.getArmorPosition(a2) != a5) {
                        return false;
                    }
                } else if (a5 != 4 || a2.getItem() != Items.record_strad && !(a2.getItem() instanceof ItemBlock)) {
                    return false;
                }
            }
            a3.inventory.setInventorySlotContents(a4 + a3.inventory.mainInventory.length, a2);
            return true;
        }
        int a6 = a - 200;
        if (a6 >= 0 && a6 < a3.theInventoryEnderChest.getFieldCount()) {
            a3.theInventoryEnderChest.setInventorySlotContents(a6, a2);
            return true;
        }
        return false;
    }

    public boolean canOpen(LockCode a) {
        EntityPlayer a2;
        if (a.isEmpty()) {
            return true;
        }
        ItemStack a3 = a2.getItemInUse();
        if (a3 != null && a3.hasEffect()) {
            return a3.getDisplayName().equals(a.getLock());
        }
        return false;
    }

    @Override
    public void moveEntityWithHeading(float a, float a2) {
        EntityPlayer entityPlayer;
        EntityPlayer a3;
        EntityPlayer entityPlayer2 = a3;
        double a4 = entityPlayer2.movedDistance;
        float a5 = entityPlayer2.renderOffsetY;
        double a6 = entityPlayer2.limbSwingAmount;
        if (entityPlayer2.capabilities.disableDamage && a3.arrowHitTimer == null) {
            EntityPlayer entityPlayer3 = a3;
            int a7 = entityPlayer3.itemInUseCount;
            float a8 = entityPlayer3.absorptionAmount;
            entityPlayer3.absorptionAmount = entityPlayer3.capabilities.getFlySpeed() * (float)(a3.sendCommandFeedback() ? 2 : 1);
            entityPlayer = a3;
            super.fall(a, a2);
            a3.itemInUseCount = a7 * 0.6;
            a3.absorptionAmount = a8;
        } else {
            EntityPlayer entityPlayer4 = a3;
            entityPlayer = entityPlayer4;
            super.fall(a, a2);
        }
        entityPlayer.addMountedMovementStat(a3.movedDistance - a4, a3.renderOffsetY - a5, a3.limbSwingAmount - a6);
    }

    @Override
    public void preparePlayerToSpawn() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        super.updatePotionEffects();
        entityPlayer.triggerAchievement(StatList.distanceByPigStat);
        if (entityPlayer.sendCommandFeedback()) {
            a.setAbsorptionAmount(0.8f);
            return;
        }
        a.setAbsorptionAmount(0.2f);
    }

    @Override
    public String getSplashSound() {
        return "game.player.swim";
    }

    public boolean canHarvestBlock(Block a) {
        EntityPlayer a2;
        return a2.inventory.canHeldItemHarvest(a);
    }

    @Override
    public String getHurtSound() {
        return "game.player.die";
    }

    @Override
    public String getDeathSound() {
        return "game.player.swim.splash";
    }

    @Override
    public boolean canTriggerWalking() {
        EntityPlayer a;
        return a.sleeping;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onDeath(DamageSource damageSource) {
        EntityPlayer entityPlayer;
        void a;
        EntityPlayer a2;
        EntityPlayer entityPlayer2 = a2;
        EntityPlayer entityPlayer3 = a2;
        super.onDeath((DamageSource)a);
        entityPlayer3.setAngles(0.2f, 0.2f);
        entityPlayer2.setPosition(entityPlayer3.movedDistance, a2.renderOffsetY, a2.limbSwingAmount);
        entityPlayer2.itemInUseCount = (int)0.1f;
        if (entityPlayer2.getName().equals("Notch")) {
            a2.dropItem(new ItemStack(Items.beef, 1), true, false);
        }
        if (!a2.worldObj.getGameRules().getBoolean("keepInventory")) {
            a2.inventory.clear();
        }
        if (a != null) {
            EntityPlayer entityPlayer4 = a2;
            entityPlayer = entityPlayer4;
            EntityPlayer entityPlayer5 = a2;
            entityPlayer4.flyToggleTimer = (int)(-MathHelper.sqrt_float((entityPlayer4.spawnForced + entityPlayer5.experienceTotal) * (float)Math.PI / 180.0f) * 0.1f);
            entityPlayer4.prevPosX = -MathHelper.cos((entityPlayer5.spawnForced + a2.experienceTotal) * (float)Math.PI / 180.0f) * 0.1f;
        } else {
            EntityPlayer entityPlayer6 = a2;
            entityPlayer6.prevPosX = 0.0;
            entityPlayer6.flyToggleTimer = (int)0.0;
            entityPlayer = a2;
        }
        entityPlayer.triggerAchievement(StatList.field_181735_S);
        a2.func_175145_a(StatList.field_181731_O);
    }

    @Override
    public String getName() {
        EntityPlayer a;
        return a.gameProfile.getName();
    }

    @Override
    public void updateEntityActionState() {
        EntityPlayer a;
        EntityPlayer entityPlayer = this;
        super.preparePlayerToSpawn();
        EntityPlayer entityPlayer2 = a;
        entityPlayer.openContainer.onContainerClosed(entityPlayer2);
        if (entityPlayer2.inventoryContainer != null) {
            a.inventoryContainer.onContainerClosed(a);
        }
    }

    public void addExhaustion(float a) {
        EntityPlayer a2;
        if (a < 0.0f) {
            a = 0.0f;
        }
        a2.getDataWatcher().addObject(17, Float.valueOf(a));
    }

    @Override
    public void setCurrentItemOrArmor(int a, ItemStack a2) {
        a.inventory.armorInventory[a] = a2;
    }

    public static UUID getOfflineUUID(String a) {
        return UUID.nameUUIDFromBytes(new StringBuilder().insert(0, "OfflinePlayer:").append(a).toString().getBytes(Charsets.UTF_8));
    }

    public int getTotalArmorValue() {
        EntityPlayer a;
        return a.lastXPSound;
    }

    public int getSleepTimer() {
        return 10;
    }

    public static UUID getUUID(GameProfile a) {
        UUID a2 = a.getId();
        if (a2 == null) {
            a2 = EntityPlayer.getOfflineUUID(a.getName());
        }
        return a2;
    }

    @Override
    public boolean isInvisibleToPlayer(EntityPlayer a) {
        EntityPlayer a2;
        if (!a2.isInvisible()) {
            return false;
        }
        if (a.isUser()) {
            return false;
        }
        Team a3 = a2.getTeam();
        if (a3 == null || a == null || a.getTeam() != a3 || !a3.getAllowFriendlyFire()) {
            return true;
        }
        return false;
    }

    public boolean isSpectator() {
        EntityPlayer a;
        if (!a.sleeping && super.canAttackWithItem()) {
            return true;
        }
        return false;
    }

    @Override
    public void onLivingUpdate() {
        EntityPlayer a;
        if (a.itemInUse != null) {
            EntityPlayer entityPlayer = a;
            entityPlayer.setItemInUse(entityPlayer.itemInUse, 16);
            int a2 = entityPlayer.itemInUse.itemDamage;
            ItemStack a3 = entityPlayer.itemInUse.useItemRightClick(a.worldObj, a);
            if (a3 != a.itemInUse || a3 != null && a3.itemDamage != a2) {
                a.inventory.mainInventory[a.inventory.currentItem] = a3;
                if (a3.itemDamage == 0) {
                    a.inventory.mainInventory[a.inventory.currentItem] = null;
                }
            }
            a.onUpdate();
        }
    }

    @Override
    public void fall(float a, float a2) {
        EntityPlayer a3;
        if (!a3.capabilities.isFlying) {
            if (a >= 2.0f) {
                a3.addStat(StatList.distanceByMinecartStat, (int)Math.round((double)a * 100.0));
            }
            super.moveEntityWithHeading(a, a2);
        }
    }

    @Override
    public float getEyeHeight() {
        EntityPlayer a;
        return a.getDataWatcher().getWatchableObjectFloat(17);
    }

    @Override
    public void playSound(String a, float a2, float a3) {
        EntityPlayer a4;
        a4.worldObj.playSoundToNearExcept(a4, a, a2, a3);
    }

    @Override
    public void setAbsorptionAmount(float a) {
        EntityPlayer a2;
        if (!a2.capabilities.allowFlying && !a2.worldObj.scheduledUpdatesAreImmediate) {
            a2.foodStats.addExhaustion(a);
        }
    }

    @Override
    public boolean isPushedByWater() {
        return true;
    }

    @Override
    public boolean sendCommandFeedback() {
        EntityPlayer a;
        if (a.isPlayerFullyAsleep() && a.itemInUse.getItem().getItemUseAction(a.itemInUse) == EnumAction.BOW) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack getHeldItem() {
        EntityPlayer a;
        return a.inventory.getItemStack();
    }

    public static BlockPos getBedSpawnLocation(World a, BlockPos a2, boolean a3) {
        Block a4 = a.getBlockState(a2).getBlock();
        if (a4 != Blocks.diamond_ore) {
            if (!a3) {
                return null;
            }
            boolean a5 = a4.isCollidable();
            boolean a6 = a.getBlockState(a2.east()).getBlock().isCollidable();
            if (a5 && a6) {
                return a2;
            }
            return null;
        }
        return BlockBed.getSafeExitLocation(a, a2, 0);
    }

    public void destroyCurrentEquippedItem() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        super.sendEnterCombat();
        entityPlayer.markPotionsDirty();
        entityPlayer.hasReducedDebug = entityPlayer.experienceTotal;
    }

    public void respawnPlayer() {
    }

    public void addExperienceLevel(int n) {
        int a;
        EntityPlayer a2;
        a2.addScore(a);
        int a3 = Integer.MAX_VALUE - a2.experienceTotal;
        if (a > a3) {
            a = a3;
        }
        EntityPlayer entityPlayer = a2;
        EntityPlayer entityPlayer2 = entityPlayer;
        entityPlayer.renderOffsetZ += (float)a / (float)a2.getXPSeed();
        entityPlayer.experienceTotal += a;
        while (entityPlayer2.renderOffsetZ >= 1.0f) {
            EntityPlayer entityPlayer3 = a2;
            entityPlayer3.renderOffsetZ = (entityPlayer3.renderOffsetZ - 1.0f) * (float)a2.getXPSeed();
            entityPlayer3.removeExperienceLevel(1);
            EntityPlayer entityPlayer4 = a2;
            entityPlayer2 = entityPlayer4;
            entityPlayer3.renderOffsetZ /= (float)entityPlayer4.getXPSeed();
        }
    }

    public int getXPSeed() {
        EntityPlayer a;
        if (a.flyToggleTimer >= 30) {
            return 112 + (a.flyToggleTimer - 30) * 9;
        }
        if (a.flyToggleTimer >= 15) {
            return 37 + (a.flyToggleTimer - 15) * 5;
        }
        return 7 + a.flyToggleTimer * 2;
    }

    private void onCriticalHit(Entity a) {
        EntityPlayer a2;
        a.onCollideWithPlayer(a2);
    }

    public boolean canPlayerEdit(BlockPos a, EnumFacing a2, ItemStack a3) {
        EntityPlayer a4;
        if (a4.capabilities.allowEdit) {
            return true;
        }
        if (a3 == null) {
            return false;
        }
        BlockPos a5 = a.offset(a2.rotateX());
        Block a6 = a4.worldObj.getBlockState(a5).getBlock();
        if (a3.canDestroy(a6) || a3.getHasSubtypes()) {
            return true;
        }
        return false;
    }

    public GameProfile getGameProfile() {
        EntityPlayer a;
        return a.gameProfile;
    }

    public void addMountedMovementStat(double a, double a2, double a3) {
        EntityPlayer a4;
        if (a4.arrowHitTimer == null) {
            if (a4.isInsideOfMaterial(Material.coral)) {
                double d = a;
                double d2 = a2;
                double d3 = a3;
                int a5 = Math.round(MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3) * 100.0f);
                if (a5 > 0) {
                    EntityPlayer entityPlayer = a4;
                    entityPlayer.addStat(StatList.field_181727_K, a5);
                    entityPlayer.setAbsorptionAmount(0.015f * (float)a5 * 0.01f);
                    return;
                }
            } else if (a4.canBeCollidedWith()) {
                double d = a;
                double d4 = a3;
                int a6 = Math.round(MathHelper.sqrt_double(d * d + d4 * d4) * 100.0f);
                if (a6 > 0) {
                    EntityPlayer entityPlayer = a4;
                    entityPlayer.addStat(StatList.field_181739_W, a6);
                    entityPlayer.setAbsorptionAmount(0.015f * (float)a6 * 0.01f);
                    return;
                }
            } else if (a4.isEntityAlive()) {
                if (a2 > 0.0) {
                    a4.addStat(StatList.damageDealtStat, (int)Math.round(a2 * 100.0));
                    return;
                }
            } else if (a4.xpCooldown != 0) {
                double d = a;
                double d5 = a3;
                int a7 = Math.round(MathHelper.sqrt_double(d * d + d5 * d5) * 100.0f);
                if (a7 > 0) {
                    EntityPlayer entityPlayer = a4;
                    entityPlayer.addStat(StatList.timesTradedWithVillagerStat, a7);
                    EntityPlayer entityPlayer2 = a4;
                    if (entityPlayer.sendCommandFeedback()) {
                        entityPlayer2.addStat(StatList.field_181732_P, a7);
                        a4.setAbsorptionAmount(0.099999994f * (float)a7 * 0.01f);
                        return;
                    }
                    if (entityPlayer2.isSilent()) {
                        a4.addStat(StatList.distanceFallenStat, a7);
                    }
                    a4.setAbsorptionAmount(0.01f * (float)a7 * 0.01f);
                    return;
                }
            } else {
                double d = a;
                double d6 = a3;
                int a8 = Math.round(MathHelper.sqrt_double(d * d + d6 * d6) * 100.0f);
                if (a8 > 25) {
                    a4.addStat(StatList.field_181726_J, a8);
                }
            }
        }
    }

    public void updateItemUse(ItemStack a, int a2) {
        EntityPlayer a3;
        if (a != a3.itemInUse) {
            a3.itemInUse = a;
            a3.lastXPSound = a2;
            if (!a3.worldObj.scheduledUpdatesAreImmediate) {
                a3.setSprinting(true);
            }
        }
    }

    public void onEnchantmentCritical(Entity a) {
    }

    public void setDead() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        EntityPlayer entityPlayer2 = a;
        entityPlayer2.setAngles(0.6f, 1.8f);
        super.doBlockCollisions();
        entityPlayer.setAbsorptionAmount(entityPlayer.getAIMoveSpeed());
        entityPlayer.cameraYaw = 0.0f;
    }

    @Override
    public float getAbsorptionAmount() {
        EntityPlayer a;
        float a2 = 1.62f;
        if (a.canTriggerWalking()) {
            a2 = 0.2f;
        }
        if (a.isSilent()) {
            a2 -= 0.08f;
        }
        return a2;
    }

    public void displayGUIBook(ItemStack a) {
    }

    public void setGameType(WorldSettings$GameType a) {
    }

    @Override
    public void jump() {
        EntityPlayer a;
        EntityPlayer entityPlayer = a;
        super.handleJumpLava();
        entityPlayer.getAttributeMap().registerAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(1.0);
        entityPlayer.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.1f);
    }

    public void setItemInUse(ItemStack a, int a2) {
        EntityPlayer a3;
        if (a.getItemUseAction() == EnumAction.BLOCK) {
            EntityPlayer entityPlayer = a3;
            entityPlayer.playSound("random.drink", 0.5f, entityPlayer.worldObj.rand.nextFloat() * 0.1f + 0.9f);
        }
        if (a.getItemUseAction() == EnumAction.NONE) {
            int a4;
            int n = a4 = 0;
            while (n < a2) {
                Vec3 a5 = new Vec3(((double)a3.lastXPSound.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
                a5 = a5.rotateYaw(-a3.isJumping * (float)Math.PI / 180.0f);
                a5 = a5.rotatePitch(-a3.experienceTotal * (float)Math.PI / 180.0f);
                double a6 = (double)(-a3.lastXPSound.nextFloat()) * 0.6 - 0.3;
                Vec3 a7 = new Vec3(((double)a3.lastXPSound.nextFloat() - 0.5) * 0.3, a6, 0.6);
                a7 = a7.rotateYaw(-a3.isJumping * (float)Math.PI / 180.0f);
                a7 = a7.rotatePitch(-a3.experienceTotal * (float)Math.PI / 180.0f);
                a7 = a7.subtract(a3.movedDistance, a3.renderOffsetY + (double)a3.getAbsorptionAmount(), a3.limbSwingAmount);
                if (a.isStackable()) {
                    int[] nArray = new int[2];
                    nArray[0] = Item.getIdFromItem(a.getItem());
                    nArray[1] = a.getMetadata();
                    a3.worldObj.spawnParticle(EnumParticleTypes.WATER_WAKE, a7.zCoord, a7.yCoord, a7.xCoord, a5.zCoord, a5.yCoord + 0.05, a5.xCoord, nArray);
                } else {
                    int[] nArray = new int[1];
                    nArray[0] = Item.getIdFromItem(a.getItem());
                    a3.worldObj.spawnParticle(EnumParticleTypes.WATER_WAKE, a7.zCoord, a7.yCoord, a7.xCoord, a5.zCoord, a5.yCoord + 0.05, a5.xCoord, nArray);
                }
                n = ++a4;
            }
            a3.playSound("random.eat", 0.5f + 0.5f * (float)a3.lastXPSound.nextInt(2), (a3.lastXPSound.nextFloat() - a3.lastXPSound.nextFloat()) * 0.2f + 1.0f);
        }
    }

    public boolean hasReducedDebug() {
        EntityPlayer a;
        if (!a.capabilities.disableDamage) {
            return true;
        }
        return false;
    }

    public void displayGUIHorse(EntityHorse a, IInventory a2) {
    }

    @Override
    public void resetHeight() {
    }

    @Override
    public void setInWeb() {
        EntityPlayer a;
        if (a.itemInUse != null) {
            EntityPlayer entityPlayer = a;
            EntityPlayer entityPlayer2 = a;
            entityPlayer.itemInUse.onCrafting(entityPlayer.worldObj, entityPlayer2, entityPlayer2.lastXPSound);
        }
        a.onUpdate();
    }

    public void sendPlayerAbilities() {
        EntityPlayer a;
        if (!a.isUser()) {
            super.updateRidden();
        }
    }

    public int xpBarCap() {
        EntityPlayer a;
        if (a.isPlayerFullyAsleep()) {
            return a.itemInUse.getMaxStackSize() - a.lastXPSound;
        }
        return 0;
    }
}

