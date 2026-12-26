/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity;

import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.attributes.ServersideAttributeMap;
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
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityFireball;
import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Items;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.Packet;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0APacketUseBed;
import net.minecraft.network.play.server.S0CPacketSpawnPlayer;
import net.minecraft.network.play.server.S0EPacketSpawnObject;
import net.minecraft.network.play.server.S0FPacketSpawnMob;
import net.minecraft.network.play.server.S10PacketSpawnPainting;
import net.minecraft.network.play.server.S11PacketSpawnExperienceOrb;
import net.minecraft.network.play.server.S12PacketEntityVelocity;
import net.minecraft.network.play.server.S14PacketEntity$S15PacketEntityRelMove;
import net.minecraft.network.play.server.S14PacketEntity$S16PacketEntityLook;
import net.minecraft.network.play.server.S14PacketEntity$S17PacketEntityLookMove;
import net.minecraft.network.play.server.S18PacketEntityTeleport;
import net.minecraft.network.play.server.S19PacketEntityHeadLook;
import net.minecraft.network.play.server.S1BPacketEntityAttach;
import net.minecraft.network.play.server.S1CPacketEntityMetadata;
import net.minecraft.network.play.server.S1DPacketEntityEffect;
import net.minecraft.network.play.server.S20PacketEntityProperties;
import net.minecraft.network.play.server.S49PacketUpdateEntityNBT;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Cartesian$1;
import net.minecraft.util.MathHelper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityTrackerEntry {
    public Entity trackedEntity;
    public int trackingDistanceThreshold;
    public int updateFrequency;
    public int encodedPosX;
    private boolean firstUpdateDone;
    public double lastTrackedEntityMotionX;
    public double lastTrackedEntityMotionY;
    public int encodedPosY;
    private double motionZ;
    public int encodedPosZ;
    public int encodedRotationYaw;
    private boolean sendVelocityUpdates;
    private double lastTrackedEntityPosX;
    private int encodedRotationPitch;
    private double lastTrackedEntityPosY;
    public boolean ridingEntity;
    private static final Logger logger;
    public int lastHeadMotion;
    public Set trackingPlayers;
    private Entity field_85178_v;
    private boolean onGround;
    public double lastTrackedEntityPosZ;
    public int updateCounter;
    public int ticksSinceLastForcedTeleport;
    private boolean playerEntitiesUpdated;

    private Packet func_151260_c() {
        EntityTrackerEntry a;
        if (a.trackedEntity.addedToChunk) {
            logger.warn("Fetching addPacket for removed entity");
        }
        if (a.trackedEntity instanceof EntityItem) {
            return new S0EPacketSpawnObject(a.trackedEntity, 2, 1);
        }
        if (a.trackedEntity instanceof EntityPlayerMP) {
            return new S0CPacketSpawnPlayer((EntityPlayer)a.trackedEntity);
        }
        if (a.trackedEntity instanceof EntityMinecart) {
            EntityMinecart a2 = (EntityMinecart)a.trackedEntity;
            return new S0EPacketSpawnObject(a.trackedEntity, 10, a2.getMinecartType().getNetworkID());
        }
        if (a.trackedEntity instanceof EntityBoat) {
            return new S0EPacketSpawnObject(a.trackedEntity, 1);
        }
        if (a.trackedEntity instanceof Cartesian$1) {
            a.updateCounter = MathHelper.floor_float(a.trackedEntity.getCollisionBorderSize() * 256.0f / 360.0f);
            return new S0FPacketSpawnMob((EntityLivingBase)a.trackedEntity);
        }
        if (a.trackedEntity instanceof EntityFishHook) {
            EntityPlayer a3 = ((EntityFishHook)a.trackedEntity).angler;
            return new S0EPacketSpawnObject(a.trackedEntity, 90, a3 != null ? ((Entity)a3).getPortalCooldown() : a.trackedEntity.getPortalCooldown());
        }
        if (a.trackedEntity instanceof EntityArrow) {
            Entity a4 = ((EntityArrow)a.trackedEntity).shootingEntity;
            return new S0EPacketSpawnObject(a.trackedEntity, 60, a4 != null ? a4.getPortalCooldown() : a.trackedEntity.getPortalCooldown());
        }
        if (a.trackedEntity instanceof EntitySnowball) {
            return new S0EPacketSpawnObject(a.trackedEntity, 61);
        }
        if (a.trackedEntity instanceof EntityPotion) {
            return new S0EPacketSpawnObject(a.trackedEntity, 73, ((EntityPotion)a.trackedEntity).getPotionDamage());
        }
        if (a.trackedEntity instanceof EntityExpBottle) {
            return new S0EPacketSpawnObject(a.trackedEntity, 75);
        }
        if (a.trackedEntity instanceof EntityEnderPearl) {
            return new S0EPacketSpawnObject(a.trackedEntity, 65);
        }
        if (a.trackedEntity instanceof EntityEnderEye) {
            return new S0EPacketSpawnObject(a.trackedEntity, 72);
        }
        if (a.trackedEntity instanceof EntityFireworkRocket) {
            return new S0EPacketSpawnObject(a.trackedEntity, 76);
        }
        if (a.trackedEntity instanceof EntityFireball) {
            S0EPacketSpawnObject s0EPacketSpawnObject;
            S0EPacketSpawnObject s0EPacketSpawnObject2;
            EntityFireball entityFireball;
            EntityFireball a5 = (EntityFireball)a.trackedEntity;
            S0EPacketSpawnObject a6 = null;
            int a7 = 63;
            if (a.trackedEntity instanceof EntitySmallFireball) {
                a7 = 64;
                entityFireball = a5;
            } else {
                if (a.trackedEntity instanceof EntityWitherSkull) {
                    a7 = 66;
                }
                entityFireball = a5;
            }
            if (entityFireball.shootingEntity != null) {
                s0EPacketSpawnObject2 = new S0EPacketSpawnObject(a.trackedEntity, a7, ((EntityFireball)a.trackedEntity).shootingEntity.getPortalCooldown());
                s0EPacketSpawnObject = a6 = s0EPacketSpawnObject2;
            } else {
                s0EPacketSpawnObject2 = new S0EPacketSpawnObject(a.trackedEntity, a7, 0);
                s0EPacketSpawnObject = a6 = s0EPacketSpawnObject2;
            }
            s0EPacketSpawnObject.setSpeedZ((int)(a5.accelerationZ * 8000.0));
            S0EPacketSpawnObject s0EPacketSpawnObject3 = a6;
            s0EPacketSpawnObject3.setZ((int)(a5.accelerationY * 8000.0));
            s0EPacketSpawnObject3.setY((int)(a5.accelerationX * 8000.0));
            return s0EPacketSpawnObject3;
        }
        if (a.trackedEntity instanceof EntityEgg) {
            return new S0EPacketSpawnObject(a.trackedEntity, 62);
        }
        if (a.trackedEntity instanceof EntityTNTPrimed) {
            return new S0EPacketSpawnObject(a.trackedEntity, 50);
        }
        if (a.trackedEntity instanceof EntityEnderCrystal) {
            return new S0EPacketSpawnObject(a.trackedEntity, 51);
        }
        if (a.trackedEntity instanceof EntityFallingBlock) {
            EntityFallingBlock a8 = (EntityFallingBlock)a.trackedEntity;
            return new S0EPacketSpawnObject(a.trackedEntity, 70, Block.getMetaFromState(a8.getBlock()));
        }
        if (a.trackedEntity instanceof EntityArmorStand) {
            return new S0EPacketSpawnObject(a.trackedEntity, 78);
        }
        if (a.trackedEntity instanceof EntityPainting) {
            return new S10PacketSpawnPainting((EntityPainting)a.trackedEntity);
        }
        if (a.trackedEntity instanceof EntityItemFrame) {
            EntityItemFrame a9 = (EntityItemFrame)a.trackedEntity;
            S0EPacketSpawnObject a10 = new S0EPacketSpawnObject(a.trackedEntity, 71, a9.facingDirection.getIndex());
            BlockPos a11 = a9.getHangingPosition();
            S0EPacketSpawnObject s0EPacketSpawnObject = a10;
            BlockPos blockPos = a11;
            a10.setSpeedY(MathHelper.floor_float(blockPos.getY() * 32));
            s0EPacketSpawnObject.setSpeedX(MathHelper.floor_float(blockPos.getX() * 32));
            s0EPacketSpawnObject.setX(MathHelper.floor_float(a11.getZ() * 32));
            return s0EPacketSpawnObject;
        }
        if (a.trackedEntity instanceof EntityLeashKnot) {
            EntityLeashKnot a12 = (EntityLeashKnot)a.trackedEntity;
            S0EPacketSpawnObject a13 = new S0EPacketSpawnObject(a.trackedEntity, 77);
            BlockPos a14 = a12.getHangingPosition();
            S0EPacketSpawnObject s0EPacketSpawnObject = a13;
            BlockPos blockPos = a14;
            a13.setSpeedY(MathHelper.floor_float(blockPos.getY() * 32));
            s0EPacketSpawnObject.setSpeedX(MathHelper.floor_float(blockPos.getX() * 32));
            s0EPacketSpawnObject.setX(MathHelper.floor_float(a14.getZ() * 32));
            return s0EPacketSpawnObject;
        }
        if (a.trackedEntity instanceof EntityXPOrb) {
            return new S11PacketSpawnExperienceOrb((EntityXPOrb)a.trackedEntity);
        }
        throw new IllegalArgumentException(new StringBuilder().insert(0, "Don't know how to add ").append(a.trackedEntity.getClass()).append("!").toString());
    }

    public int hashCode() {
        EntityTrackerEntry a;
        return a.trackedEntity.getPortalCooldown();
    }

    private boolean func_180233_c(EntityPlayerMP a) {
        EntityTrackerEntry a2;
        return a.getServerForPlayer().getPlayerManager().isPlayerWatchingChunk(a, a2.trackedEntity.fireResistance, a2.trackedEntity.chunkCoordX);
    }

    public void sendPacketToTrackedPlayers(Packet a) {
        EntityTrackerEntry a2;
        EntityTrackerEntry entityTrackerEntry = a2;
        entityTrackerEntry.func_151261_b(a);
        if (entityTrackerEntry.trackedEntity instanceof EntityPlayerMP) {
            ((EntityPlayerMP)a2.trackedEntity).playerNetServerHandler.sendPacket(a);
        }
    }

    public void func_151261_b(Packet a) {
        EntityTrackerEntry a2;
        Iterator iterator;
        Iterator iterator2 = iterator = a2.trackingPlayers.iterator();
        while (iterator2.hasNext()) {
            ((EntityPlayerMP)iterator.next()).playerNetServerHandler.sendPacket(a);
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void removeFromTrackedPlayers(EntityPlayerMP a) {
        EntityTrackerEntry a2;
        if (a != a2.trackedEntity) {
            if (a2.isPlayerWatchingThisChunk(a)) {
                if (!a2.trackingPlayers.contains(a) && (a2.func_180233_c(a) || a2.trackedEntity.isImmuneToFire)) {
                    Object a3;
                    Object a4;
                    NBTTagCompound a5;
                    EntityTrackerEntry entityTrackerEntry = a2;
                    entityTrackerEntry.trackingPlayers.add(a);
                    Packet a6 = a2.func_151260_c();
                    a.playerNetServerHandler.sendPacket(a6);
                    if (!entityTrackerEntry.trackedEntity.getDataWatcher().getIsBlank()) {
                        a.playerNetServerHandler.sendPacket(new S1CPacketEntityMetadata(a2.trackedEntity.getPortalCooldown(), a2.trackedEntity.getDataWatcher(), true));
                    }
                    if ((a5 = a2.trackedEntity.getNBTTagCompound()) != null) {
                        a.playerNetServerHandler.sendPacket(new S49PacketUpdateEntityNBT(a2.trackedEntity.getPortalCooldown(), a5));
                    }
                    if (a2.trackedEntity instanceof EntityLivingBase && !(a4 = ((ServersideAttributeMap)(a3 = (ServersideAttributeMap)((EntityLivingBase)a2.trackedEntity).getAttributeMap())).getWatchedAttributes()).isEmpty()) {
                        a.playerNetServerHandler.sendPacket(new S20PacketEntityProperties(a2.trackedEntity.getPortalCooldown(), (Collection)a4));
                    }
                    EntityTrackerEntry entityTrackerEntry2 = a2;
                    entityTrackerEntry2.lastTrackedEntityMotionY = entityTrackerEntry2.trackedEntity.posY;
                    entityTrackerEntry2.lastTrackedEntityPosZ = entityTrackerEntry2.trackedEntity.motionZ;
                    entityTrackerEntry2.lastTrackedEntityMotionX = entityTrackerEntry2.trackedEntity.prevPosX;
                    if (entityTrackerEntry2.playerEntitiesUpdated && !(a6 instanceof S0FPacketSpawnMob)) {
                        a.playerNetServerHandler.sendPacket(new S12PacketEntityVelocity(a2.trackedEntity.getPortalCooldown(), a2.trackedEntity.posY, a2.trackedEntity.motionZ, a2.trackedEntity.prevPosX));
                    }
                    if (a2.trackedEntity.riddenByEntity != null) {
                        EntityTrackerEntry entityTrackerEntry3 = a2;
                        a.playerNetServerHandler.sendPacket(new S1BPacketEntityAttach(0, entityTrackerEntry3.trackedEntity, entityTrackerEntry3.trackedEntity.riddenByEntity));
                    }
                    if (a2.trackedEntity instanceof EntityLiving && ((EntityLiving)a2.trackedEntity).getLeashedToEntity() != null) {
                        EntityTrackerEntry entityTrackerEntry4 = a2;
                        a.playerNetServerHandler.sendPacket(new S1BPacketEntityAttach(1, entityTrackerEntry4.trackedEntity, ((EntityLiving)entityTrackerEntry4.trackedEntity).getLeashedToEntity()));
                    }
                    if (a2.trackedEntity instanceof EntityLivingBase) {
                        int n = a = 0;
                        while (true) {
                            if (n >= 5) break;
                            a4 = ((EntityLivingBase)a2.trackedEntity).getEquipmentInSlot(a);
                            if (a4 != null) {
                                a.playerNetServerHandler.sendPacket(new S04PacketEntityEquipment(a2.trackedEntity.getPortalCooldown(), a, (ItemStack)a4));
                            }
                            n = ++a;
                        }
                    }
                    if (a2.trackedEntity instanceof EntityPlayer && ((EntityPlayer)(a3 = (EntityPlayer)a2.trackedEntity)).canTriggerWalking()) {
                        a.playerNetServerHandler.sendPacket(new S0APacketUseBed((EntityPlayer)a3, new BlockPos(a2.trackedEntity)));
                    }
                    if (a2.trackedEntity instanceof EntityLivingBase) {
                        Iterator iterator;
                        a3 = (EntityLivingBase)a2.trackedEntity;
                        Iterator iterator2 = iterator = ((EntityLivingBase)a3).getActivePotionEffects().iterator();
                        while (iterator2.hasNext()) {
                            void a7;
                            PotionEffect potionEffect = (PotionEffect)iterator.next();
                            iterator2 = iterator;
                            a.playerNetServerHandler.sendPacket(new S1DPacketEntityEffect(a2.trackedEntity.getPortalCooldown(), (PotionEffect)a7));
                        }
                    }
                }
            } else if (a2.trackingPlayers.contains(a)) {
                a2.trackingPlayers.remove(a);
                a.onCriticalHit(a2.trackedEntity);
            }
        }
    }

    public boolean isPlayerWatchingThisChunk(EntityPlayerMP a) {
        EntityTrackerEntry a2;
        EntityPlayerMP entityPlayerMP = a;
        reference var2_2 = entityPlayerMP.mcServer - (double)(a2.updateFrequency / 32);
        reference var4_3 = entityPlayerMP.loadedChunks - (double)(a2.trackingDistanceThreshold / 32);
        if (var2_2 >= (double)(-a2.encodedPosZ) && var2_2 <= (double)a2.encodedPosZ && var4_3 >= (double)(-a2.encodedPosZ) && var4_3 <= (double)a2.encodedPosZ && a2.trackedEntity.isSpectatedByPlayer(a)) {
            return true;
        }
        return false;
    }

    private void sendMetadataToAllAssociatedPlayers() {
        EntityTrackerEntry a;
        DataWatcher a2 = a.trackedEntity.getDataWatcher();
        if (a2.hasObjectChanged()) {
            EntityTrackerEntry entityTrackerEntry = a;
            EntityTrackerEntry entityTrackerEntry2 = a;
            entityTrackerEntry2.sendPacketToTrackedPlayers(new S1CPacketEntityMetadata(entityTrackerEntry2.trackedEntity.getPortalCooldown(), a2, false));
        }
        if (a.trackedEntity instanceof EntityLivingBase) {
            Set a3 = ((ServersideAttributeMap)((EntityLivingBase)a.trackedEntity).getAttributeMap()).getAttributeInstanceSet();
            if (!a3.isEmpty()) {
                EntityTrackerEntry entityTrackerEntry = a;
                EntityTrackerEntry entityTrackerEntry3 = a;
                entityTrackerEntry3.sendPacketToTrackedPlayers(new S20PacketEntityProperties(entityTrackerEntry3.trackedEntity.getPortalCooldown(), a3));
            }
            a3.clear();
        }
    }

    public void updatePlayerEntity(EntityPlayerMP a) {
        EntityTrackerEntry a2;
        if (a2.trackingPlayers.contains(a)) {
            EntityTrackerEntry entityTrackerEntry = a2;
            a.onCriticalHit(entityTrackerEntry.trackedEntity);
            entityTrackerEntry.trackingPlayers.remove(a);
        }
    }

    public static void sendDestroyEntityPacketToTrackedPlayers() {
        logger = LogManager.getLogger();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void updatePlayerList(List a) {
        block28: {
            block35: {
                block29: {
                    block34: {
                        block30: {
                            block31: {
                                block32: {
                                    block33: {
                                        block27: {
                                            block26: {
                                                block25: {
                                                    block24: {
                                                        a.ridingEntity = false;
                                                        if (!a.onGround) break block24;
                                                        v0 = a;
                                                        if (!(v0.trackedEntity.getDistanceSq(v0.lastTrackedEntityPosY, a.motionZ, a.lastTrackedEntityPosX) > 16.0)) break block25;
                                                    }
                                                    v1 = a;
                                                    v2 = a;
                                                    v2.lastTrackedEntityPosY = v2.trackedEntity.lastTickPosX;
                                                    v2.motionZ = v2.trackedEntity.motionY;
                                                    v2.lastTrackedEntityPosX = v2.trackedEntity.posZ;
                                                    v1.onGround = true;
                                                    v1.ridingEntity = true;
                                                    a.updatePlayerEntities(a);
                                                }
                                                v3 = a;
                                                if (v3.field_85178_v != v3.trackedEntity.riddenByEntity) break block26;
                                                if (a.trackedEntity.riddenByEntity == null) break block27;
                                                if (a.encodedPosY % 60 != 0) break block27;
                                            }
                                            v4 = a;
                                            v4.field_85178_v = v4.trackedEntity.riddenByEntity;
                                            v5 = a;
                                            v6 = a;
                                            v4.func_151261_b(new S1BPacketEntityAttach(0, v6.trackedEntity, v6.trackedEntity.riddenByEntity));
                                        }
                                        if (a.trackedEntity instanceof EntityItemFrame) {
                                            if (a.encodedPosY % 10 == 0) {
                                                a = (EntityItemFrame)a.trackedEntity;
                                                a = a.getDisplayedItem();
                                                if (a != null && a.getItem() instanceof ItemMap) {
                                                    a = Items.filled_map.getMapData(a, a.trackedEntity.worldObj);
                                                    for (EntityPlayer a : a) {
                                                        a = (EntityPlayerMP)a;
                                                        a.updateVisiblePlayers(a, a);
                                                        a = Items.filled_map.createMapDataPacket(a, a.trackedEntity.worldObj, a);
                                                        if (a == null) continue;
                                                        a.playerNetServerHandler.sendPacket(a);
                                                    }
                                                }
                                                a.sendMetadataToAllAssociatedPlayers();
                                            }
                                        }
                                        v7 = a;
                                        if (v7.encodedPosY % v7.ticksSinceLastForcedTeleport != 0 && !a.trackedEntity.invulnerable && !a.trackedEntity.getDataWatcher().hasObjectChanged()) break block28;
                                        if (a.trackedEntity.riddenByEntity != null) break block29;
                                        v8 = a;
                                        ++v8.encodedRotationPitch;
                                        a = MathHelper.floor_double(v8.trackedEntity.lastTickPosX * 32.0);
                                        a = MathHelper.floor_double(v8.trackedEntity.motionY * 32.0);
                                        a = MathHelper.floor_double(v8.trackedEntity.posZ * 32.0);
                                        a = MathHelper.floor_float(v8.trackedEntity.prevDistanceWalkedModified * 256.0f / 360.0f);
                                        a = MathHelper.floor_float(v8.trackedEntity.stepHeight * 256.0f / 360.0f);
                                        a = a - a.updateFrequency;
                                        a = a - a.lastHeadMotion;
                                        a = a - a.trackingDistanceThreshold;
                                        a /* !! */  = null;
                                        if (Math.abs(a) >= 4) ** GOTO lbl-1000
                                        if (Math.abs(a) >= 4) ** GOTO lbl-1000
                                        if (Math.abs(a) >= 4) ** GOTO lbl-1000
                                        if (a.encodedPosY % 60 == 0) lbl-1000:
                                        // 4 sources

                                        {
                                            v9 = true;
                                        } else {
                                            v9 = false;
                                        }
                                        a = v9;
                                        if (Math.abs(a - a.encodedPosX) >= 4) ** GOTO lbl-1000
                                        if (Math.abs(a - a.encodedRotationYaw) >= 4) lbl-1000:
                                        // 2 sources

                                        {
                                            v10 = true;
                                        } else {
                                            v10 = false;
                                        }
                                        a = v10;
                                        if (a.encodedPosY <= 0 && !(a.trackedEntity instanceof EntityArrow)) break block30;
                                        if (a < -128) break block31;
                                        if (a >= 128) break block31;
                                        if (a < -128) break block31;
                                        if (a >= 128) break block31;
                                        if (a < -128) break block31;
                                        if (a >= 128) break block31;
                                        if (a.encodedRotationPitch > 400 || a.sendVelocityUpdates) break block31;
                                        v11 = a;
                                        if (v11.firstUpdateDone != v11.trackedEntity.isCollidedHorizontally) break block31;
                                        if (a && a || a.trackedEntity instanceof EntityArrow) break block32;
                                        if (!a) break block33;
                                        a /* !! */  = new S14PacketEntity$S15PacketEntityRelMove(a.trackedEntity.getPortalCooldown(), (byte)a, (byte)a, (byte)a, a.trackedEntity.isCollidedHorizontally);
                                        v12 = a;
                                        break block34;
                                    }
                                    if (!a) break block30;
                                    a /* !! */  = new S14PacketEntity$S16PacketEntityLook(a.trackedEntity.getPortalCooldown(), (byte)a, (byte)a, a.trackedEntity.isCollidedHorizontally);
                                    v12 = a;
                                    break block34;
                                }
                                a /* !! */  = new S14PacketEntity$S17PacketEntityLookMove(a.trackedEntity.getPortalCooldown(), (byte)a, (byte)a, (byte)a, (byte)a, (byte)a, a.trackedEntity.isCollidedHorizontally);
                                v12 = a;
                                break block34;
                            }
                            a.firstUpdateDone = a.trackedEntity.isCollidedHorizontally;
                            a.encodedRotationPitch = 0;
                            a /* !! */  = new S18PacketEntityTeleport(a.trackedEntity.getPortalCooldown(), a, a, a, (byte)a, (byte)a, a.trackedEntity.isCollidedHorizontally);
                        }
                        v12 = a;
                    }
                    if (v12.playerEntitiesUpdated) {
                        v13 = a;
                        a = v13.trackedEntity.posY - a.lastTrackedEntityMotionY;
                        v14 = a;
                        a = v13.trackedEntity.motionZ - v14.lastTrackedEntityPosZ;
                        a = v14.trackedEntity.prevPosX - a.lastTrackedEntityMotionX;
                        a = 0.02;
                        v15 = a;
                        v16 = a;
                        v17 = a;
                        a = v15 * v15 + v16 * v16 + v17 * v17;
                        v18 = a;
                        if (a > v18 * v18 || a > 0.0 && a.trackedEntity.posY == 0.0 && a.trackedEntity.motionZ == 0.0 && a.trackedEntity.prevPosX == 0.0) {
                            v19 = a;
                            v19.lastTrackedEntityMotionY = v19.trackedEntity.posY;
                            v19.lastTrackedEntityPosZ = v19.trackedEntity.motionZ;
                            v19.lastTrackedEntityMotionX = v19.trackedEntity.prevPosX;
                            v20 = a;
                            v19.func_151261_b(new S12PacketEntityVelocity(a.trackedEntity.getPortalCooldown(), a.lastTrackedEntityMotionY, a.lastTrackedEntityPosZ, a.lastTrackedEntityMotionX));
                        }
                    }
                    if (a /* !! */  != null) {
                        a.func_151261_b(a /* !! */ );
                    }
                    a.sendMetadataToAllAssociatedPlayers();
                    if (a) {
                        v21 = a;
                        a.updateFrequency = a;
                        v21.lastHeadMotion = a;
                        v21.trackingDistanceThreshold = a;
                    }
                    if (a) {
                        v22 = a;
                        v22.encodedPosX = a;
                        v22.encodedRotationYaw = a;
                    }
                    v23 = a;
                    a.sendVelocityUpdates = false;
                    break block35;
                }
                v24 = a;
                a = MathHelper.floor_float(v24.trackedEntity.prevDistanceWalkedModified * 256.0f / 360.0f);
                a = MathHelper.floor_float(v24.trackedEntity.stepHeight * 256.0f / 360.0f);
                if (Math.abs(a - a.encodedPosX) >= 4) ** GOTO lbl-1000
                if (Math.abs(a - a.encodedRotationYaw) >= 4) lbl-1000:
                // 2 sources

                {
                    v25 = true;
                } else {
                    v25 = false;
                }
                a = v25;
                if (a) {
                    v26 = a;
                    v27 = a;
                    v28 = a;
                    v28.func_151261_b(new S14PacketEntity$S16PacketEntityLook(v28.trackedEntity.getPortalCooldown(), (byte)a, (byte)a, a.trackedEntity.isCollidedHorizontally));
                    v26.encodedPosX = a;
                    v26.encodedRotationYaw = a;
                }
                v23 = a;
                v29 = a;
                v29.updateFrequency = MathHelper.floor_double(v29.trackedEntity.lastTickPosX * 32.0);
                v29.lastHeadMotion = MathHelper.floor_double(v29.trackedEntity.motionY * 32.0);
                a.trackingDistanceThreshold = MathHelper.floor_double(v29.trackedEntity.posZ * 32.0);
                a.sendMetadataToAllAssociatedPlayers();
                a.sendVelocityUpdates = true;
            }
            a = MathHelper.floor_float(v23.trackedEntity.getCollisionBorderSize() * 256.0f / 360.0f);
            if (Math.abs(a - a.updateCounter) >= 4) {
                v30 = a;
                a.func_151261_b(new S19PacketEntityHeadLook(a.trackedEntity, (byte)a));
                a.updateCounter = a;
            }
            a.trackedEntity.invulnerable = false;
        }
        v31 = a;
        ++v31.encodedPosY;
        if (v31.trackedEntity.preventEntitySpawning) {
            a.sendPacketToTrackedPlayers(new S12PacketEntityVelocity(a.trackedEntity));
            a.trackedEntity.preventEntitySpawning = false;
        }
    }

    public boolean equals(Object a) {
        if (a instanceof EntityTrackerEntry) {
            EntityTrackerEntry a2;
            if (((EntityTrackerEntry)a).trackedEntity.getPortalCooldown() == a2.trackedEntity.getPortalCooldown()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityTrackerEntry(Entity entity, int n, int n2, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityTrackerEntry a5;
        EntityTrackerEntry entityTrackerEntry = a5;
        void v1 = a4;
        EntityTrackerEntry entityTrackerEntry2 = a5;
        void v3 = a4;
        EntityTrackerEntry entityTrackerEntry3 = a5;
        EntityTrackerEntry entityTrackerEntry4 = a5;
        a5.trackingPlayers = Sets.newHashSet();
        a5.trackedEntity = a4;
        entityTrackerEntry4.encodedPosZ = a3;
        entityTrackerEntry4.ticksSinceLastForcedTeleport = a2;
        entityTrackerEntry3.playerEntitiesUpdated = a;
        entityTrackerEntry3.updateFrequency = MathHelper.floor_double(a4.lastTickPosX * 32.0);
        a5.lastHeadMotion = MathHelper.floor_double(v3.motionY * 32.0);
        entityTrackerEntry2.trackingDistanceThreshold = MathHelper.floor_double(v3.posZ * 32.0);
        entityTrackerEntry2.encodedPosX = MathHelper.floor_float(a4.prevDistanceWalkedModified * 256.0f / 360.0f);
        a5.encodedRotationYaw = MathHelper.floor_float(v1.stepHeight * 256.0f / 360.0f);
        entityTrackerEntry.updateCounter = MathHelper.floor_float(v1.getCollisionBorderSize() * 256.0f / 360.0f);
        entityTrackerEntry.firstUpdateDone = entity.isCollidedHorizontally;
    }

    public void removeTrackedPlayerSymmetric(EntityPlayerMP a) {
        EntityTrackerEntry a2;
        if (a2.trackingPlayers.contains(a)) {
            a2.trackingPlayers.remove(a);
            a.onCriticalHit(a2.trackedEntity);
        }
    }

    public void updatePlayerEntities(List a) {
        int a2;
        int n = a2 = 0;
        while (n < a.size()) {
            EntityTrackerEntry a3;
            a3.removeFromTrackedPlayers((EntityPlayerMP)a.get(a2++));
            n = a2;
        }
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

