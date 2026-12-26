/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 *  com.google.common.collect.Maps
 */
package net.minecraft.entity;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase$1;
import net.minecraft.entity.EntityTracker;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.BaseAttributeMap;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.ai.attributes.ServersideAttributeMap;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.network.play.server.S04PacketEntityEquipment;
import net.minecraft.network.play.server.S0BPacketAnimation;
import net.minecraft.network.play.server.S0DPacketCollectItem;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.scoreboard.Team;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.CombatTracker;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import org.yaml.snakeyaml.Yaml$NodeIterable;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.utility.Wrapper;

public abstract class EntityLivingBase
extends Entity {
    private int swingProgressInt;
    private static final AttributeModifier sprintingSpeedBoostModifier;
    public EntityPlayer attackingPlayer;
    public double newPosX;
    public double newPosY;
    public boolean isSwingInProgress;
    public float attackedAtYaw;
    private float prevSwingProgress;
    public float swingProgress;
    public double newPosZ;
    private boolean dead;
    private static final UUID sprintingSpeedBoostModifierUUID;
    public float prevLimbSwingAmount;
    public int arrowHitTimer;
    public int hurtTime;
    public float limbSwingAmount;
    private final ItemStack[] previousEquipment;
    private final Map activePotionsMap;
    private final CombatTracker _combatTracker;
    public int maxHurtTime;
    public float limbSwing;
    public float prevCameraPitch;
    public int deathTime;
    public int maxHurtResistantTime;
    public float cameraPitch;
    public float field_70769_ao;
    public float field_70770_ap;
    public int recentlyHit;
    private EntityLivingBase entityLivingToAttack;
    public float renderYawOffset;
    public float prevRenderYawOffset;
    public float rotationYawHead;
    public float prevRotationYawHead;
    public float jumpMovementFactor;
    public float prevOnGroundSpeedFactor;
    public int entityAge;
    public int scoreValue;
    public float onGroundSpeedFactor;
    private float movedDistance;
    private BaseAttributeMap attributeMap;
    private EntityLivingBase lastAttacker;
    public int newPosRotationIncrements;
    public float prevMovedDistance;
    private int revengeTimer;
    public float field_70741_aB;
    public double newRotationYaw;
    public float lastDamage;
    private int lastAttackerTime;
    public boolean isJumping;
    public float moveStrafing;
    public double newRotationPitch;
    public float moveForward;
    public float randomYawVelocity;
    public boolean potionsNeedUpdate;
    public float landMovementFactor;
    public int jumpTicks;
    public float absorptionAmount;

    public final void removePotionEffectClient(int a) {
        EntityLivingBase a2;
        a2.dataWatcher.addObject(9, (byte)a);
    }

    public void damageEntity(DamageSource a, float a2) {
        EntityLivingBase a3;
        if (!a3.isEntityInvulnerable(a)) {
            EntityLivingBase entityLivingBase = a3;
            a2 = entityLivingBase.applyArmorCalculations(a, a2);
            float a4 = a2 = entityLivingBase.applyPotionDamageCalculations(a, a2);
            EntityLivingBase entityLivingBase2 = a3;
            a2 = Math.max(a2 - entityLivingBase2.getSoundVolume(), 0.0f);
            entityLivingBase2.heal(entityLivingBase.getSoundVolume() - (a4 - a2));
            if (a2 != 0.0f) {
                EntityLivingBase entityLivingBase3 = a3;
                float a5 = entityLivingBase3.getSoundPitch();
                entityLivingBase3.setAbsorptionAmount(a5 - a2);
                entityLivingBase3.getCombatTracker().trackDamage(a, a5, a2);
                entityLivingBase3.heal(entityLivingBase3.getSoundVolume() - a2);
            }
        }
    }

    public boolean canBreatheUnderwater() {
        return false;
    }

    public IAttributeInstance getEntityAttribute(IAttribute a) {
        EntityLivingBase a2;
        return a2.getAttributeMap().getAttributeInstance(a);
    }

    public boolean isPotionActive(int a) {
        EntityLivingBase a2;
        return a2.activePotionsMap.containsKey(a);
    }

    public void onItemPickup(Entity a, int a2) {
        EntityLivingBase a3;
        if (!a.addedToChunk && !a3.worldObj.scheduledUpdatesAreImmediate) {
            EntityTracker a4 = ((WorldServer)a3.worldObj).getEntityTracker();
            if (a instanceof EntityItem) {
                Entity entity = a;
                Entity entity2 = a;
                a4.sendToAllTrackingEntity(entity2, new S0DPacketCollectItem(entity2.getPortalCooldown(), a3.getPortalCooldown()));
            }
            if (a instanceof EntityArrow) {
                Entity entity = a;
                Entity entity3 = a;
                a4.sendToAllTrackingEntity(entity3, new S0DPacketCollectItem(entity3.getPortalCooldown(), a3.getPortalCooldown()));
            }
            if (a instanceof EntityXPOrb) {
                Entity entity = a;
                Entity entity4 = a;
                a4.sendToAllTrackingEntity(entity4, new S0DPacketCollectItem(entity4.getPortalCooldown(), a3.getPortalCooldown()));
            }
        }
    }

    public boolean isChild() {
        return false;
    }

    public void heal(float a) {
        if (a < 0.0f) {
            a = 0.0f;
        }
        a.movedDistance = a;
    }

    public boolean isPotionActive(Potion a) {
        EntityLivingBase a2;
        return a2.activePotionsMap.containsKey(a.id);
    }

    public boolean canDropLoot() {
        EntityLivingBase a;
        if (a.getCreatureAttribute() == EnumCreatureAttribute.ARTHROPOD) {
            return true;
        }
        return false;
    }

    public void setHealth(float a) {
    }

    public boolean isPlayer() {
        EntityLivingBase a;
        if (a.getSoundPitch() <= 0.0f) {
            return true;
        }
        return false;
    }

    public boolean isEntityUndead() {
        EntityLivingBase a;
        if (a.prevMovedDistance == false) {
            return true;
        }
        return false;
    }

    public boolean isOnLadder() {
        EntityLivingBase a;
        if (a.prevMovedDistance == false) {
            return true;
        }
        return false;
    }

    public float getHealth() {
        EntityLivingBase a;
        return a.prevSwingProgress;
    }

    /*
     * WARNING - void declaration
     */
    public EntityLivingBase(World world) {
        void a;
        EntityLivingBase a2;
        EntityLivingBase entityLivingBase = a2;
        super.setWorld((World)a);
        EntityLivingBase entityLivingBase2 = a2;
        entityLivingBase._combatTracker = new CombatTracker(a2);
        entityLivingBase.activePotionsMap = Maps.newHashMap();
        entityLivingBase.previousEquipment = new ItemStack[5];
        EntityLivingBase entityLivingBase3 = a2;
        a2.scoreValue = 20;
        a2.absorptionAmount = 0.02f;
        a2.dead = true;
        a2.handleJumpLava();
        a2.setAbsorptionAmount(a2.getAIMoveSpeed());
        entityLivingBase3.prevRotationYawHead = 1.0f;
        a2.attackedAtYaw = (float)((Math.random() + 1.0) * (double)0.01f);
        entityLivingBase3.setPosition(entityLivingBase3.movedDistance, (double)a2.entityLivingToAttack, a2.limbSwingAmount);
        entityLivingBase3.prevLimbSwingAmount = (float)Math.random() * 12398.0f;
        entityLivingBase3.prevDistanceWalkedModified = (float)(Math.random() * Math.PI * 2.0);
        a2.lastDamage = a2.prevDistanceWalkedModified;
        a2.revengeTimer = (int)0.6f;
    }

    @Override
    public void onKillCommand() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        super.onKillCommand();
        if (!entityLivingBase.worldObj.scheduledUpdatesAreImmediate) {
            int a2;
            int a3 = a.method1994();
            if (a3 > 0) {
                if (a.entityAge <= 0) {
                    a.entityAge = 20 * (30 - a3);
                }
                EntityLivingBase entityLivingBase2 = a;
                --entityLivingBase2.entityAge;
                if (entityLivingBase2.entityAge <= 0) {
                    a.removePotionEffectClient(a3 - 1);
                }
            }
            int n = a2 = 0;
            while (true) {
                if (n >= 5) break;
                EntityLivingBase entityLivingBase3 = a;
                ItemStack a4 = entityLivingBase3.previousEquipment[a2];
                ItemStack a5 = entityLivingBase3.getEquipmentInSlot(a2);
                if (!ItemStack.areItemsEqual(a5, a4)) {
                    EntityLivingBase entityLivingBase4 = a;
                    EntityLivingBase entityLivingBase5 = a;
                    ((WorldServer)a.worldObj).getEntityTracker().sendToAllTrackingEntity(entityLivingBase5, new S04PacketEntityEquipment(entityLivingBase5.getPortalCooldown(), a2, a5));
                    if (a4 != null) {
                        a.attributeMap.applyAttributeModifiers(a4.getAttributeModifiers());
                    }
                    if (a5 != null) {
                        a.attributeMap.removeAttributeModifiers(a5.getAttributeModifiers());
                    }
                    a.previousEquipment[a2] = a5 == null ? null : a5.copy();
                }
                n = ++a2;
            }
            if (a.chunkCoordY % 20 == 0) {
                a.getCombatTracker().func_94545_a();
            }
        }
        EntityLivingBase entityLivingBase6 = a;
        entityLivingBase6.updateEntityActionState();
        EntityLivingBase entityLivingBase7 = a;
        float a6 = entityLivingBase6.movedDistance - entityLivingBase7.posX;
        float a7 = entityLivingBase7.limbSwingAmount - a.landMovementFactor;
        float f = a6;
        float f2 = a7;
        float a8 = f * f + f2 * f2;
        float a9 = entityLivingBase6.cameraPitch;
        float a10 = 0.0f;
        entityLivingBase6.swingProgress = entityLivingBase6.prevRotationYawHead;
        float a11 = 0.0f;
        if (a8 > 0.0025000002f) {
            a11 = 1.0f;
            a10 = (float)Math.sqrt(a8) * 3.0f;
            a9 = (float)MathHelper.abs_max(a7, a6) * 180.0f / (float)Math.PI - 90.0f;
        }
        if (a.moveForward > 0.0f) {
            a9 = a.prevDistanceWalkedModified;
        }
        if (a.prevLimbSwingAmount == false) {
            a11 = 0.0f;
        }
        EntityLivingBase entityLivingBase8 = a;
        EntityLivingBase entityLivingBase9 = entityLivingBase8;
        EntityLivingBase entityLivingBase10 = a;
        a.prevRotationYawHead += (a11 - a.prevRotationYawHead) * 0.3f;
        entityLivingBase10.worldObj.theProfiler.endStartSection("headTurn");
        a10 = entityLivingBase8.func_110146_f(a9, a10);
        entityLivingBase10.worldObj.theProfiler.<clinit>();
        entityLivingBase8.worldObj.theProfiler.endStartSection("rangeChecks");
        while (entityLivingBase9.prevDistanceWalkedModified - a.newPosY < -180.0f) {
            EntityLivingBase entityLivingBase11 = a;
            entityLivingBase9 = entityLivingBase11;
            entityLivingBase11.newPosY -= 360.0f;
        }
        EntityLivingBase entityLivingBase12 = a;
        while (entityLivingBase12.prevDistanceWalkedModified - a.newPosY >= 180.0f) {
            EntityLivingBase entityLivingBase13 = a;
            entityLivingBase12 = entityLivingBase13;
            entityLivingBase13.newPosY += 360.0f;
        }
        EntityLivingBase entityLivingBase14 = a;
        while (entityLivingBase14.cameraPitch - a.onGroundSpeedFactor < -180.0f) {
            EntityLivingBase entityLivingBase15 = a;
            entityLivingBase14 = entityLivingBase15;
            entityLivingBase15.onGroundSpeedFactor -= 360.0f;
        }
        EntityLivingBase entityLivingBase16 = a;
        while (entityLivingBase16.cameraPitch - a.onGroundSpeedFactor >= 180.0f) {
            EntityLivingBase entityLivingBase17 = a;
            entityLivingBase16 = entityLivingBase17;
            entityLivingBase17.onGroundSpeedFactor += 360.0f;
        }
        EntityLivingBase entityLivingBase18 = a;
        while (entityLivingBase18.isJumping - a.newRotationPitch < -180.0f) {
            EntityLivingBase entityLivingBase19 = a;
            entityLivingBase18 = entityLivingBase19;
            entityLivingBase19.newRotationPitch -= 360.0f;
        }
        EntityLivingBase entityLivingBase20 = a;
        while (entityLivingBase20.isJumping - a.newRotationPitch >= 180.0f) {
            EntityLivingBase entityLivingBase21 = a;
            entityLivingBase20 = entityLivingBase21;
            entityLivingBase21.newRotationPitch += 360.0f;
        }
        EntityLivingBase entityLivingBase22 = a;
        while (entityLivingBase22.lastDamage - a.limbSwing < -180.0f) {
            EntityLivingBase entityLivingBase23 = a;
            entityLivingBase22 = entityLivingBase23;
            entityLivingBase23.limbSwing -= 360.0f;
        }
        EntityLivingBase entityLivingBase24 = a;
        while (entityLivingBase24.lastDamage - a.limbSwing >= 180.0f) {
            EntityLivingBase entityLivingBase25 = a;
            entityLivingBase24 = entityLivingBase25;
            entityLivingBase25.limbSwing += 360.0f;
        }
        EntityLivingBase entityLivingBase26 = a;
        entityLivingBase26.worldObj.theProfiler.<clinit>();
        entityLivingBase26.prevMovedDistance += a10;
    }

    /*
     * WARNING - void declaration
     */
    public boolean attackEntityAsMob(Entity entity) {
        void a;
        EntityLivingBase a2;
        a2.setLastAttacker((Entity)a);
        return false;
    }

    public void dropEquipment(boolean a, int a2) {
    }

    @Override
    public abstract ItemStack[] getInventory();

    public boolean canEntityBeSeen(Entity a) {
        EntityLivingBase a2;
        if (a2.worldObj.rayTraceBlocks(new Vec3(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount), new Vec3(a.lastTickPosX, a.motionY + (double)a.getEyeHeight(), a.posZ)) == null || a2.worldObj.rayTraceBlocks(new Vec3(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount), new Vec3(a.lastTickPosX, a.motionY, a.posZ)) == null) {
            return true;
        }
        return false;
    }

    public int decreaseAirSupply(int a) {
        EntityLivingBase a2;
        int a3 = EnchantmentHelper.getDepthStriderModifier(a2);
        if (a3 > 0) {
            if (a2.field_70741_aB.nextInt(a3 + 1) > 0) {
                return a;
            }
        }
        return a - 1;
    }

    public PotionEffect getActivePotionEffect(Potion a) {
        EntityLivingBase a2;
        return (PotionEffect)a2.activePotionsMap.get(a.id);
    }

    public void setLastAttacker(Entity a) {
        EntityLivingBase entityLivingBase;
        EntityLivingBase a2;
        if (a instanceof EntityLivingBase) {
            a2.entityLivingToAttack = (EntityLivingBase)a;
            entityLivingBase = a2;
        } else {
            entityLivingBase = a2;
            a2.entityLivingToAttack = null;
        }
        entityLivingBase.lastAttackerTime = a2.chunkCoordY;
    }

    public float func_110146_f(float a, float a2) {
        EntityLivingBase a3;
        float a4 = MathHelper.sin(a - a3.cameraPitch);
        EntityLivingBase entityLivingBase = a3;
        entityLivingBase.cameraPitch += a4 * 0.3f;
        float a5 = MathHelper.sin(entityLivingBase.prevDistanceWalkedModified - a3.cameraPitch);
        boolean a6 = a5 < -90.0f || a5 >= 90.0f;
        if (a5 < -75.0f) {
            a5 = -75.0f;
        }
        if (a5 >= 75.0f) {
            a5 = 75.0f;
        }
        a3.cameraPitch = a3.prevDistanceWalkedModified - a5;
        float f = a5;
        if (f * f > 2500.0f) {
            a3.cameraPitch += a5 * 0.2f;
        }
        if (a6) {
            a2 *= -1.0f;
        }
        return a2;
    }

    @Override
    public Vec3 getLook(float a) {
        EntityLivingBase a2;
        if (a == 1.0f) {
            EntityLivingBase entityLivingBase = a2;
            return entityLivingBase.getVectorForRotation((float)a2.isJumping, entityLivingBase.lastDamage);
        }
        EntityLivingBase entityLivingBase = a2;
        EntityLivingBase entityLivingBase2 = a2;
        double a3 = entityLivingBase.newRotationPitch + (entityLivingBase.isJumping - entityLivingBase2.newRotationPitch) * a;
        EntityLivingBase entityLivingBase3 = a2;
        float a4 = entityLivingBase2.limbSwing + (entityLivingBase3.lastDamage - entityLivingBase3.limbSwing) * a;
        return entityLivingBase.getVectorForRotation((float)a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityLivingBase entityLivingBase;
        NBTBase a;
        EntityLivingBase a2;
        void a3;
        void v0 = a3;
        a2.heal(v0.getFloat("AbsorptionAmount"));
        if (v0.hasKey("Attributes", 9) && a2.worldObj != null && !a2.worldObj.scheduledUpdatesAreImmediate) {
            SharedMonsterAttributes.func_151475_a(a2.getAttributeMap(), a3.getTagList("Attributes", 10));
        }
        if (a3.hasKey("ActiveEffects", 9)) {
            int a4;
            a = a3.getTagList("ActiveEffects", 10);
            int n = a4 = 0;
            while (n < ((NBTTagList)a).getTagType()) {
                PotionEffect a5 = PotionEffect.readCustomPotionEffectFromNBT(((NBTTagList)a).getCompoundTagAt(a4));
                if (a5 != null) {
                    a2.activePotionsMap.put(a5.getDuration(), a5);
                }
                n = ++a4;
            }
        }
        if (a3.hasKey("HealF", 99)) {
            EntityLivingBase entityLivingBase2 = a2;
            entityLivingBase = entityLivingBase2;
            entityLivingBase2.setAbsorptionAmount(a3.getFloat("HealF"));
        } else {
            a = a3.getTag("Health");
            if (a == null) {
                EntityLivingBase entityLivingBase3 = a2;
                entityLivingBase = entityLivingBase3;
                entityLivingBase3.setAbsorptionAmount(entityLivingBase3.getAIMoveSpeed());
            } else if (a.getId() == 5) {
                a2.setAbsorptionAmount(((NBTTagFloat)a).getFloat());
                entityLivingBase = a2;
            } else {
                if (a.getId() == 2) {
                    a2.setAbsorptionAmount(((NBTTagShort)a).getShort());
                }
                entityLivingBase = a2;
            }
        }
        entityLivingBase.jumpTicks = a3.getShort("HurtTime");
        EntityLivingBase entityLivingBase4 = a2;
        entityLivingBase4.maxHurtTime = a3.getShort("DeathTime");
        entityLivingBase4.swingProgressInt = a3.getInteger("HurtByTimestamp");
    }

    public static void entityInit() {
        sprintingSpeedBoostModifierUUID = UUID.fromString("662A6B8D-DA3E-4C1C-8813-96EA6097278D");
        sprintingSpeedBoostModifier = new AttributeModifier(sprintingSpeedBoostModifierUUID, "Sprinting speed boost", 0.3f, 2).setSaved(false);
    }

    public int getRevengeTimer() {
        int n;
        EntityLivingBase a;
        int a2 = 0;
        ItemStack[] itemStackArray = a.getInventory();
        int n2 = itemStackArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemStack a3 = itemStackArray[n];
            if (a3 != null && a3.getItem() instanceof ItemArmor) {
                int a4 = ((ItemArmor)a3.getItem()).damageReduceAmount;
                a2 += a4;
            }
            n3 = ++n;
        }
        return a2;
    }

    public float applyArmorCalculations(DamageSource a, float a2) {
        if (!a.isDifficultyScaled()) {
            EntityLivingBase a3;
            int a4 = 25 - a3.getRevengeTimer();
            float f = a2 * (float)a4;
            a3.setHealth(a2);
            a2 = f / 25.0f;
        }
        return a2;
    }

    public void applyEntityAttributes() {
        EntityLivingBase a;
        Iterator a2 = a.activePotionsMap.keySet().iterator();
        while (a2.hasNext()) {
            Integer a3 = (Integer)a2.next();
            PotionEffect a4 = (PotionEffect)a.activePotionsMap.get(a3);
            if (!a4.onUpdate(a)) {
                if (a.worldObj.scheduledUpdatesAreImmediate) continue;
                a2.remove();
                a.addPotionEffect(a4);
                continue;
            }
            if (a4.getPotionID() % 600 != 0) continue;
            a.onChangedPotionEffect(a4, false);
        }
        if (a.dead) {
            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                a.collideWithNearbyEntities();
            }
            a.dead = false;
        }
        EntityLivingBase entityLivingBase = a;
        int a5 = entityLivingBase.dataWatcher.getWatchableObjectInt(7);
        boolean a6 = entityLivingBase.dataWatcher.getWatchableObjectByte(8) > 0;
        if (a5 > 0) {
            boolean bl;
            boolean a7 = false;
            EntityLivingBase entityLivingBase2 = a;
            if (!a.isInvisible()) {
                a7 = entityLivingBase2.field_70741_aB.nextBoolean();
                bl = a6;
            } else {
                a7 = entityLivingBase2.field_70741_aB.nextInt(15) == 0;
                bl = a6;
            }
            if (bl) {
                a7 &= a.field_70741_aB.nextInt(5) == 0;
            }
            if (a7 && a5 > 0) {
                EntityLivingBase entityLivingBase3;
                EnumParticleTypes enumParticleTypes;
                double a8 = (double)(a5 >> 16 & 0xFF) / 255.0;
                double a9 = (double)(a5 >> 8 & 0xFF) / 255.0;
                double a10 = (double)(a5 >> 0 & 0xFF) / 255.0;
                World world = a.worldObj;
                if (a6) {
                    enumParticleTypes = EnumParticleTypes.SUSPENDED_DEPTH;
                    entityLivingBase3 = a;
                } else {
                    enumParticleTypes = EnumParticleTypes.SPELL_INSTANT;
                    entityLivingBase3 = a;
                }
                world.spawnParticle(enumParticleTypes, entityLivingBase3.movedDistance + (a.field_70741_aB.nextDouble() - 0.5) * (double)a.newRotationYaw, (double)(a.entityLivingToAttack + a.field_70741_aB.nextDouble() * (double)a.width), (double)(a.limbSwingAmount + (a.field_70741_aB.nextDouble() - 0.5) * (double)a.newRotationYaw), a8, a9, a10, new int[0]);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setPositionAndRotation2(double d, double d2, double d3, float f, float f2, int n, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityLivingBase a6;
        EntityLivingBase entityLivingBase = a6;
        EntityLivingBase entityLivingBase2 = a6;
        EntityLivingBase entityLivingBase3 = a6;
        entityLivingBase3.newPosZ = a5;
        entityLivingBase3.newPosX = a4;
        entityLivingBase2.newPosY = a3;
        entityLivingBase2.newRotationPitch = (double)a2;
        entityLivingBase.newRotationYaw = (double)a;
        entityLivingBase.arrowHitTimer = n;
    }

    public boolean method1993(Entity a) {
        EntityLivingBase a2;
        if (a2.worldObj.rayTraceBlocks(new Vec3(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount), new Vec3(a.lastTickPosX, a.motionY + (double)a.getEyeHeight(), a.posZ)) == null) {
            return true;
        }
        return false;
    }

    @Override
    public boolean isEntityAlive() {
        int a;
        int a2;
        EntityLivingBase a3;
        EntityLivingBase entityLivingBase = a3;
        int a4 = MathHelper.floor_double(entityLivingBase.movedDistance);
        Block a5 = entityLivingBase.worldObj.getBlockState(new BlockPos(a4, a2 = MathHelper.floor_double(entityLivingBase.getEntityBoundingBox().minZ), a = MathHelper.floor_double(entityLivingBase.limbSwingAmount))).getBlock();
        if (!(a5 != Blocks.dropper && a5 != Blocks.stone_button || a3 instanceof EntityPlayer && ((EntityPlayer)a3).isUser())) {
            return true;
        }
        return false;
    }

    public EntityLivingBase getAITarget() {
        EntityLivingBase a;
        if (a._combatTracker.getFighter() != null) {
            return a._combatTracker.getFighter();
        }
        if (a.attackingPlayer != null) {
            return a.attackingPlayer;
        }
        if (a.lastAttacker != null) {
            return a.lastAttacker;
        }
        return null;
    }

    public float getMaxHealth() {
        EntityLivingBase a;
        if (a.isChild()) {
            return (a.field_70741_aB.nextFloat() - a.field_70741_aB.nextFloat()) * 0.2f + 1.5f;
        }
        return (a.field_70741_aB.nextFloat() - a.field_70741_aB.nextFloat()) * 0.2f + 1.0f;
    }

    public void addPotionEffect(PotionEffect a) {
        EntityLivingBase a2;
        a2.dead = true;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            EntityLivingBase entityLivingBase = a2;
            Potion.potionTypes[a.getDuration()].applyAttributesModifiersToEntity(entityLivingBase, entityLivingBase.getAttributeMap(), a.getAmplifier());
        }
    }

    public EntityLivingBase getLastAttacker() {
        EntityLivingBase a;
        return a.entityLivingToAttack;
    }

    @Override
    public void onEntityUpdate() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        entityLivingBase.dataWatcher.addObject(8, (byte)0);
        entityLivingBase.dataWatcher.addObject(7, 0);
    }

    public void dismountEntity(Entity a) {
        EntityLivingBase a2;
        a.copyDataFromOld(a2);
    }

    public void onDeathUpdate() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        EntityLivingBase entityLivingBase2 = a;
        super.onChunkLoad();
        entityLivingBase2.swingProgress = entityLivingBase2.prevRotationYawHead;
        entityLivingBase.prevRotationYawHead = 0.0f;
        entityLivingBase._combatTracker = (CombatTracker)0.0f;
    }

    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.UNDEFINED;
    }

    public boolean isOnSameTeam(EntityLivingBase a) {
        EntityLivingBase a2;
        return a2.isOnTeam(a.getTeam());
    }

    @Override
    public Vec3 getLookVec() {
        EntityLivingBase a;
        return a.getLook(1.0f);
    }

    public float getSoundVolume() {
        EntityLivingBase a;
        return a.movedDistance;
    }

    public abstract ItemStack getEquipmentInSlot(int var1);

    public boolean isMovementBlocked() {
        return false;
    }

    public void knockBack(Entity a, float a2, double a3, double a4) {
        EntityLivingBase a5;
        if (a5.field_70741_aB.nextDouble() >= a5.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue()) {
            EntityLivingBase entityLivingBase = a5;
            a5.absorptionAmount = 1.0f;
            double d = a4;
            float a6 = MathHelper.sqrt_double(a3 * a3 + d * d);
            float a7 = 0.4f;
            a5.dead /= 2.0;
            entityLivingBase.jumpMovementFactor /= 2.0;
            entityLivingBase.prevPosX /= 2.0;
            entityLivingBase.dead -= a3 / (double)a6 * (double)a7;
            entityLivingBase.jumpMovementFactor += (double)a7;
            entityLivingBase.prevPosX -= a4 / (double)a6 * (double)a7;
            if (entityLivingBase.jumpMovementFactor > (double)0.4f) {
                a5.jumpMovementFactor = (float)((double)0.4f);
            }
        }
    }

    public void updatePotionEffects() {
        EntityLivingBase a;
        if (a == Wrapper.mc.thePlayer) {
            TileEntityEndPortal a2 = new TileEntityEndPortal();
            SafeRepresenter$RepresentEnum.method238(a2);
            if (a2.isCancelled()) {
                return;
            }
        }
        EntityLivingBase entityLivingBase = a;
        entityLivingBase.jumpMovementFactor = (float)((double)entityLivingBase.getJumpUpwardsMotion());
        if (entityLivingBase.isPotionActive(Potion.heal)) {
            a.jumpMovementFactor += (double)((float)(a.getActivePotionEffect(Potion.heal).getAmplifier() + 1) * 0.1f);
        }
        if (a.sendCommandFeedback()) {
            EntityLivingBase entityLivingBase2 = a;
            float a3 = entityLivingBase2.prevDistanceWalkedModified * ((float)Math.PI / 180);
            entityLivingBase2.dead -= (double)(MathHelper.cos(a3) * 0.2f);
            entityLivingBase2.prevPosX += (double)(MathHelper.sqrt_float(a3) * 0.2f);
        }
        a.absorptionAmount = 1.0f;
    }

    public void dropFewItems(boolean a, int a2) {
    }

    public Team getTeam() {
        EntityLivingBase a;
        return a.worldObj.getScoreboard().createTeam(a.getUniqueID().toString());
    }

    public BaseAttributeMap getAttributeMap() {
        EntityLivingBase a;
        if (a.attributeMap == null) {
            EntityLivingBase entityLivingBase = a;
            entityLivingBase.attributeMap = new ServersideAttributeMap();
        }
        return a.attributeMap;
    }

    public void onNewPotionEffect(PotionEffect a) {
        EntityLivingBase a2;
        a2.dead = true;
        if (!a2.worldObj.scheduledUpdatesAreImmediate) {
            EntityLivingBase entityLivingBase = a2;
            Potion.potionTypes[a.getDuration()].removeAttributesModifiersFromEntity(entityLivingBase, entityLivingBase.getAttributeMap(), a.getAmplifier());
        }
    }

    public int getLastAttackerTime() {
        EntityLivingBase a;
        return a.jumpTicks;
    }

    public void updatePotionMetadata() {
        EntityLivingBase a;
        a.attackEntityFrom(DamageSource.inWall, Float.MAX_VALUE);
    }

    public void damageArmor(float a) {
        float f;
        EntityLivingBase a2;
        float a3 = a2.getSoundPitch();
        if (f > 0.0f) {
            a2.setAbsorptionAmount(a3 + a);
        }
    }

    /*
     * Unable to fully structure code
     */
    public void resetPotionEffectMetadata() {
        block20: {
            block18: {
                block19: {
                    v0 = a;
                    v0.moveStrafing = v0.moveForward;
                    super.onUpdate();
                    v0.worldObj.theProfiler.endStartSection("livingEntityBaseTick");
                    a = v0 instanceof EntityPlayer;
                    if (!a.isPlayerSleeping()) ** GOTO lbl20
                    if (a.canAttackWithItem()) {
                        v1 = a;
                        v2 = v1;
                        v1.attackEntityFrom(DamageSource.wither, 1.0f);
                    } else {
                        if (a && !a.worldObj.getWorldBorder().contains(a.getEntityBoundingBox())) {
                            a = a.worldObj.getWorldBorder().getClosestDistance(a) + a.worldObj.getWorldBorder().getDamageAmount();
                            if (v3 < 0.0) {
                                a.attackEntityFrom(DamageSource.wither, Math.max(1, MathHelper.floor_double(-a * a.worldObj.getWorldBorder().maxZ())));
                            }
                        }
lbl20:
                        // 6 sources

                        v2 = a;
                    }
                    if (v2.hasCustomName() || a.worldObj.scheduledUpdatesAreImmediate) {
                        a.updateRiderPosition();
                    }
                    a = a && ((EntityPlayer)a).capabilities.allowFlying;
                    if (!a.isPlayerSleeping()) break block18;
                    if (!a.isInsideOfMaterial(Material.coral)) break block19;
                    if (!(a.isMovementBlocked() || a.isPotionActive(Potion.invisibility.id) || a)) {
                        v4 = a;
                        v4.onDataWatcherUpdate(v4.decreaseAirSupply(v4.getEntityId()));
                        if (v4.getEntityId() == -20) {
                            a.onDataWatcherUpdate(0);
                            v5 = a = 0;
                            while (true) {
                                if (v5 >= 8) break;
                                v6 = a;
                                v7 = a;
                                a = v6.field_70741_aB.nextFloat() - v7.field_70741_aB.nextFloat();
                                a = v6.field_70741_aB.nextFloat() - a.field_70741_aB.nextFloat();
                                a = v7.field_70741_aB.nextFloat() - a.field_70741_aB.nextFloat();
                                v6.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a.movedDistance + (double)a, (double)(a.entityLivingToAttack + (double)a), (double)(a.limbSwingAmount + (double)a), (double)a.dead, (double)a.jumpMovementFactor, a.prevPosX, new int[0]);
                                v5 = ++a;
                            }
                            a.attackEntityFrom(DamageSource.anvil, 2.0f);
                        }
                    }
                    if (a.worldObj.scheduledUpdatesAreImmediate || !a.isPushedByWater() || !(a.arrowHitTimer instanceof EntityLivingBase)) break block18;
                    a.collideWithEntity(null);
                    v8 = a;
                    break block20;
                }
                a.onDataWatcherUpdate(300);
            }
            v8 = a;
        }
        if (v8.isPlayerSleeping() && a.isBurning()) {
            a.updateRiderPosition();
        }
        v9 = a;
        v9.field_70741_aB = v9.prevRenderYawOffset;
        if (v9.jumpTicks > 0) {
            --a.jumpTicks;
        }
        if (a.field_70770_ap > 0 && !(a instanceof EntityPlayerMP)) {
            --a.field_70770_ap;
        }
        if (a.getSoundPitch() <= 0.0f) {
            a.updateRidden();
        }
        if (a.newPosRotationIncrements > 0) {
            --a.newPosRotationIncrements;
            v10 = a;
        } else {
            a.attackingPlayer = null;
            v10 = a;
        }
        if (v10.entityLivingToAttack != null && !a.entityLivingToAttack.isPlayerSleeping()) {
            a.entityLivingToAttack = null;
        }
        if (a.lastAttacker == null) ** GOTO lbl97
        v11 = a;
        if (!a.lastAttacker.isPlayerSleeping()) {
            v11.setRevengeTarget(null);
            v12 = a;
        } else {
            if (v11.chunkCoordY - a.swingProgressInt > 100) {
                a.setRevengeTarget(null);
            }
lbl97:
            // 4 sources

            v12 = a;
        }
        v12.applyEntityAttributes();
        v13 = a;
        v13.field_70770_ap = v13.prevMovedDistance;
        v13.onGroundSpeedFactor = v13.cameraPitch;
        v13.limbSwing = v13.lastDamage;
        v13.newPosY = v13.prevDistanceWalkedModified;
        v13.newRotationPitch = (double)v13.isJumping;
        v13.worldObj.theProfiler.<clinit>();
        SafeRepresenter$RepresentEnum.method238(new Yaml$NodeIterable(a));
    }

    public void clearActivePotions() {
    }

    public void addRandomDrop() {
    }

    public int getAge() {
        EntityLivingBase a;
        return a.lastAttackerTime;
    }

    public void setAIMoveSpeed(float a) {
        a.cameraPitch = a;
    }

    public void onFinishedPotionEffect(PotionEffect a) {
        EntityLivingBase a2;
        if (a2.isPotionApplicable(a)) {
            if (a2.activePotionsMap.containsKey(a.getDuration())) {
                ((PotionEffect)a2.activePotionsMap.get(a.getDuration()))(a);
                EntityLivingBase entityLivingBase = a2;
                entityLivingBase.onChangedPotionEffect((PotionEffect)entityLivingBase.activePotionsMap.get(a.getDuration()), true);
                return;
            }
            a2.activePotionsMap.put(a.getDuration(), a);
            a2.onNewPotionEffect(a);
        }
    }

    @Override
    public void performHurtAnimation() {
        EntityLivingBase entityLivingBase;
        a.preventEntitySpawning = this.field_70741_aB.nextDouble() >= entityLivingBase.getEntityAttribute(SharedMonsterAttributes.attackDamage).getAttributeValue();
    }

    public void swingItem() {
        a.jumpMovementFactor += (double)0.04f;
    }

    public EntityLivingBase func_94060_bK() {
        EntityLivingBase a;
        return a.lastAttacker;
    }

    public boolean isPotionApplicable(PotionEffect a) {
        int a2;
        EntityLivingBase a3;
        if (a3.getCreatureAttribute() == EnumCreatureAttribute.ARTHROPOD && ((a2 = a.getDuration()) == Potion.regeneration.id || a2 == Potion.field_180146_G.id)) {
            return false;
        }
        return true;
    }

    @Override
    public boolean getAlwaysRenderNameTagForRender() {
        return false;
    }

    @Override
    public void setSprinting(boolean a) {
        a.isJumping = a;
    }

    public boolean isPlayerSleeping() {
        EntityLivingBase a;
        if (a.prevMovedDistance == false && a.getSoundPitch() > 0.0f) {
            return true;
        }
        return false;
    }

    private int getTotalArmorValue() {
        EntityLivingBase a;
        if (a.isPotionActive(Potion.healthBoost)) {
            return 6 - (1 + a.getActivePotionEffect(Potion.healthBoost).getAmplifier()) * 1;
        }
        if (a.isPotionActive(Potion.poison)) {
            return 6 + (1 + a.getActivePotionEffect(Potion.poison).getAmplifier()) * 2;
        }
        return 6;
    }

    public boolean isServerWorld() {
        EntityLivingBase a;
        if (!a.isChild()) {
            return true;
        }
        return false;
    }

    @Override
    public void kill() {
        EntityLivingBase a;
        a.attackEntityFrom(DamageSource.inWall, 4.0f);
    }

    public void setRevengeTarget(EntityLivingBase a) {
        EntityLivingBase a2;
        a2.lastAttacker = a;
        a2.swingProgressInt = a2.chunkCoordY;
    }

    @Override
    public void setRotationYawHead(float a) {
        a.lastDamage = a;
    }

    public void updateArmSwingProgress() {
        a.dead = true;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean attackEntityFrom(DamageSource a, float a) {
        if (a.isEntityInvulnerable(a)) {
            return false;
        }
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            return false;
        }
        a.deathTime = 0;
        if (v0.getSoundPitch() <= 0.0f) {
            return false;
        }
        if (a.isUnblockable() && a.isPotionActive(Potion.weakness)) {
            return false;
        }
        if (a == DamageSource.inFire || a == DamageSource.magic) {
            if (a.getEquipmentInSlot(4) != null) {
                v1 = a;
                a.getEquipmentInSlot(4).damageItem((int)(v1 * 4.0f + a.field_70741_aB.nextFloat() * a * 2.0f), a);
                a = v1 * 0.75f;
            }
        }
        a.randomYawVelocity = 1.5f;
        a = true;
        if ((float)a.field_70770_ap > (float)a.scoreValue / 2.0f) {
            if (a <= a.prevCameraPitch) {
                return false;
            }
            v2 = a;
            a.damageEntity(a, a - a.prevCameraPitch);
            a.prevCameraPitch = a;
            a = false;
        } else {
            a.prevCameraPitch = a;
            a.field_70770_ap = a.scoreValue;
            a.damageEntity(a, a);
            a.hurtTime = 10;
            a.jumpTicks = 10;
            v2 = a;
        }
        v2.prevOnGroundSpeedFactor = 0.0f;
        a = a.getSourceOfDamage();
        if (a == null) ** GOTO lbl70
        if (a instanceof EntityLivingBase) {
            a.setRevengeTarget((EntityLivingBase)a);
        }
        if (a instanceof EntityPlayer) {
            v3 = a;
            v3.newPosRotationIncrements = 100;
            v3.attackingPlayer = (EntityPlayer)a;
            v4 = a;
        } else {
            if (a instanceof EntityWolf && (a = (EntityWolf)a).isTamed()) {
                v5 = a;
                v5.newPosRotationIncrements = 100;
                v5.attackingPlayer = null;
            }
lbl70:
            // 4 sources

            v4 = a;
        }
        if (!v4) ** GOTO lbl94
        a.worldObj.setEntityState(a, (byte)2);
        if (a != DamageSource.anvil) {
            a.performHurtAnimation();
        }
        if (a != null) {
            v6 = a;
            a = v6.lastTickPosX - a.movedDistance;
            a = v6.posZ - a.limbSwingAmount;
            v7 = a;
            while (true) {
                v8 = a;
                if (!(v7 * a + v8 * v8 < 1.0E-4)) break;
                a = (Math.random() - Math.random()) * 0.01;
                a = (Math.random() - Math.random()) * 0.01;
                v7 = a;
            }
            v9 = a;
            a.prevOnGroundSpeedFactor = (float)(MathHelper.abs_max(a, a) * 180.0 / 3.141592653589793 - (double)a.prevDistanceWalkedModified);
            a.knockBack(a, a, a, a);
        } else {
            a.prevOnGroundSpeedFactor = (int)(Math.random() * 2.0) * 180;
lbl94:
            // 2 sources

            v9 = a;
        }
        if (v9.getSoundPitch() <= 0.0f) {
            a = a.getHurtSound();
            if (a && a != null) {
                v10 = a;
                v10.playSound(a, a.getRotationYawHead(), v10.getMaxHealth());
            }
            a.onDeath(a);
        } else {
            a = a.getDeathSound();
            if (a && a != null) {
                v11 = a;
                v11.playSound(a, a.getRotationYawHead(), v11.getMaxHealth());
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        ItemStack a;
        int n;
        EntityLivingBase a2;
        void a3;
        void v0 = a3;
        void v1 = a3;
        a3.setFloat("HealF", a2.getSoundPitch());
        v1.setShort("Health", (short)Math.ceil(a2.getSoundPitch()));
        v1.setShort("HurtTime", (short)a2.jumpTicks);
        v0.setInteger("HurtByTimestamp", a2.swingProgressInt);
        v0.setShort("DeathTime", (short)a2.maxHurtTime);
        EntityLivingBase entityLivingBase = a2;
        v0.setFloat("AbsorptionAmount", entityLivingBase.getSoundVolume());
        ItemStack[] itemStackArray = entityLivingBase.getInventory();
        int n2 = itemStackArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a = itemStackArray[n];
            if (a != null) {
                a2.attributeMap.applyAttributeModifiers(a.getAttributeModifiers());
            }
            n3 = ++n;
        }
        a3.setTag("Attributes", SharedMonsterAttributes.writeBaseAttributeMapToNBT(a2.getAttributeMap()));
        itemStackArray = a2.getInventory();
        n2 = itemStackArray.length;
        int n4 = n = 0;
        while (n4 < n2) {
            a = itemStackArray[n];
            if (a != null) {
                a2.attributeMap.removeAttributeModifiers(a.getAttributeModifiers());
            }
            n4 = ++n;
        }
        if (!a2.activePotionsMap.isEmpty()) {
            Iterator iterator;
            NBTTagList a4 = new NBTTagList();
            Iterator iterator2 = iterator = a2.activePotionsMap.values().iterator();
            while (iterator2.hasNext()) {
                void a5;
                PotionEffect potionEffect = (PotionEffect)iterator.next();
                iterator2 = iterator;
                a4.appendTag(a5.writeCustomPotionEffectToNBT(new NBTTagCompound()));
            }
            a3.setTag("ActiveEffects", a4);
        }
    }

    public final float getSoundPitch() {
        EntityLivingBase a;
        return a.dataWatcher.getWatchableObjectFloat(6);
    }

    @Override
    public void func_181013_g(float a) {
        a.prevSwingProgress = a;
    }

    /*
     * WARNING - void declaration
     */
    public void jump() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        List a2 = a.worldObj.getEntitiesInAABBexcluding(entityLivingBase, entityLivingBase.getEntityBoundingBox().offset(0.2f, 0.0, 0.2f), Predicates.and((Predicate)EntitySelectors.NOT_SPECTATING, (Predicate)new EntityLivingBase$1(a)));
        if (!a2.isEmpty()) {
            int a3;
            int n = a3 = 0;
            while (n < a2.size()) {
                void a4;
                Entity entity = (Entity)a2.get(a3);
                a.dismountEntity((Entity)a4);
                n = ++a3;
            }
        }
    }

    public void updateAITick() {
        EntityLivingBase a;
        Iterator a2 = a.activePotionsMap.keySet().iterator();
        while (a2.hasNext()) {
            Integer a3 = (Integer)a2.next();
            PotionEffect a4 = (PotionEffect)a.activePotionsMap.get(a3);
            if (a.worldObj.scheduledUpdatesAreImmediate) continue;
            a2.remove();
            a.addPotionEffect(a4);
        }
    }

    public boolean isOnTeam(Team a) {
        EntityLivingBase a2;
        if (a2.getTeam() != null) {
            return a2.getTeam().isSameTeam(a);
        }
        return false;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    public int getArrowCountInEntity() {
        EntityLivingBase a;
        return a.swingProgressInt;
    }

    public void setAbsorptionAmount(float a) {
        EntityLivingBase a2;
        a2.dataWatcher.addObject(6, Float.valueOf(MathHelper.clamp_float(a, 0.0f, a2.getAIMoveSpeed())));
    }

    public void removePotionEffect(int a) {
        a.revengeTimer = a;
    }

    public String getHurtSound() {
        return "game.neutral.die";
    }

    public float getJumpUpwardsMotion() {
        return 0.42f;
    }

    public void handleJumpLava() {
        EntityLivingBase a;
        a.getAttributeMap().registerAttribute(SharedMonsterAttributes.followRange);
        a.getAttributeMap().registerAttribute(SharedMonsterAttributes.attackDamage);
        a.getAttributeMap().registerAttribute(SharedMonsterAttributes.knockbackResistance);
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityLivingBase a2;
        if (a == 2) {
            EntityLivingBase entityLivingBase = a2;
            a2.randomYawVelocity = 1.5f;
            entityLivingBase.field_70770_ap = a2.scoreValue;
            entityLivingBase.hurtTime = 10;
            entityLivingBase.jumpTicks = 10;
            a2.prevOnGroundSpeedFactor = 0.0f;
            String a3 = a2.getDeathSound();
            if (a3 != null) {
                EntityLivingBase entityLivingBase2 = a2;
                entityLivingBase2.playSound(a2.getDeathSound(), a2.getRotationYawHead(), (entityLivingBase2.field_70741_aB.nextFloat() - a2.field_70741_aB.nextFloat()) * 0.2f + 1.0f);
            }
            a2.attackEntityFrom(DamageSource.starve, 0.0f);
            return;
        }
        if (a == 3) {
            String a4 = a2.getHurtSound();
            if (a4 != null) {
                EntityLivingBase entityLivingBase = a2;
                entityLivingBase.playSound(a2.getHurtSound(), a2.getRotationYawHead(), (entityLivingBase.field_70741_aB.nextFloat() - a2.field_70741_aB.nextFloat()) * 0.2f + 1.0f);
            }
            EntityLivingBase entityLivingBase = a2;
            entityLivingBase.setAbsorptionAmount(0.0f);
            entityLivingBase.onDeath(DamageSource.starve);
            return;
        }
        super.handleStatusUpdate(a);
    }

    @Override
    public void onUpdate() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        entityLivingBase.dataWatcher.updateObject(7, 0);
        entityLivingBase.dataWatcher.updateObject(8, (byte)0);
        entityLivingBase.dataWatcher.updateObject(9, (byte)0);
        entityLivingBase.dataWatcher.updateObject(6, Float.valueOf(1.0f));
    }

    public Random getRNG() {
        EntityLivingBase a;
        return a.field_70741_aB;
    }

    public String getFallSoundString(int a) {
        if (a > 4) {
            return "game.neutral.hurt.fall.big";
        }
        return "game.neutral.hurt.fall.small";
    }

    public void setJumping(boolean a) {
        EntityLivingBase a2;
        EntityLivingBase entityLivingBase = a2;
        super.setInvisible(a);
        IAttributeInstance a3 = entityLivingBase.getEntityAttribute(SharedMonsterAttributes.knockbackResistance);
        if (a3.getModifier(sprintingSpeedBoostModifierUUID) != null) {
            a3.applyModifier(sprintingSpeedBoostModifier);
        }
        if (a) {
            a3.removeModifier(sprintingSpeedBoostModifier);
        }
    }

    public final float getAIMoveSpeed() {
        EntityLivingBase a;
        return (float)a.getEntityAttribute(SharedMonsterAttributes.followRange).getAttributeValue();
    }

    public abstract ItemStack getCurrentArmor(int var1);

    public void onLivingUpdate() {
    }

    public void updateEntityActionState() {
        EntityLivingBase entityLivingBase;
        EntityLivingBase a;
        block13: {
            block15: {
                block11: {
                    EntityLivingBase entityLivingBase2;
                    block14: {
                        EntityLivingBase entityLivingBase3;
                        block12: {
                            EntityLivingBase entityLivingBase4;
                            EntityLivingBase entityLivingBase5;
                            if (a.revengeTimer > 0) {
                                --a.revengeTimer;
                            }
                            if (a.arrowHitTimer > 0) {
                                EntityLivingBase entityLivingBase6 = a;
                                entityLivingBase5 = entityLivingBase6;
                                float a2 = entityLivingBase6.movedDistance + (a.newPosZ - a.movedDistance) / (double)a.arrowHitTimer;
                                EntityLivingBase entityLivingBase7 = a;
                                reference var3_2 = entityLivingBase6.entityLivingToAttack + (entityLivingBase7.newPosX - a.entityLivingToAttack) / (double)a.arrowHitTimer;
                                float a4 = entityLivingBase7.limbSwingAmount + (a.newPosY - a.limbSwingAmount) / (double)a.arrowHitTimer;
                                double a5 = MathHelper.func_181161_i(entityLivingBase6.newRotationPitch - (double)a.prevDistanceWalkedModified);
                                entityLivingBase6.prevDistanceWalkedModified = (float)((double)entityLivingBase6.prevDistanceWalkedModified + a5 / (double)a.arrowHitTimer);
                                entityLivingBase6.isJumping = (float)((double)entityLivingBase6.isJumping + (a.newRotationYaw - (double)a.isJumping) / (double)a.arrowHitTimer);
                                --entityLivingBase6.arrowHitTimer;
                                entityLivingBase6.setPosition(a2, (double)var3_2, a4);
                                entityLivingBase6.fall(entityLivingBase6.prevDistanceWalkedModified, (float)a.isJumping);
                            } else {
                                if (!a.canBePushed()) {
                                    EntityLivingBase entityLivingBase8 = a;
                                    entityLivingBase8.dead *= 0.98;
                                    entityLivingBase8.jumpMovementFactor *= 0.98;
                                    entityLivingBase8.prevPosX *= 0.98;
                                }
                                entityLivingBase5 = a;
                            }
                            if (Math.abs((double)entityLivingBase5.dead) < 0.005) {
                                a.dead = 0.0;
                            }
                            if (Math.abs((double)a.jumpMovementFactor) < 0.005) {
                                a.jumpMovementFactor = (float)0.0;
                            }
                            if (Math.abs(a.prevPosX) < 0.005) {
                                a.prevPosX = 0.0;
                            }
                            EntityLivingBase entityLivingBase9 = a;
                            entityLivingBase9.worldObj.theProfiler.endStartSection("ai");
                            if (entityLivingBase9.isPlayer()) {
                                entityLivingBase4 = a;
                                EntityLivingBase entityLivingBase10 = a;
                                entityLivingBase10.isJumping = false;
                                entityLivingBase10.field_70769_ao = 0.0f;
                                a.landMovementFactor = 0.0f;
                                a.limbSwingAmount = 0.0f;
                            } else {
                                if (a.canBePushed()) {
                                    EntityLivingBase entityLivingBase11 = a;
                                    entityLivingBase11.worldObj.theProfiler.endStartSection("newAi");
                                    entityLivingBase11.sendEnterCombat();
                                    entityLivingBase11.worldObj.theProfiler.<clinit>();
                                }
                                entityLivingBase4 = a;
                            }
                            entityLivingBase4.worldObj.theProfiler.<clinit>();
                            EntityLivingBase entityLivingBase12 = a;
                            entityLivingBase12.worldObj.theProfiler.endStartSection("jump");
                            if (!entityLivingBase12.isJumping) break block11;
                            entityLivingBase3 = a;
                            if (!a.canBeCollidedWith()) break block12;
                            entityLivingBase3.<clinit>();
                            entityLivingBase = a;
                            break block13;
                        }
                        entityLivingBase2 = a;
                        if (!entityLivingBase3.canBePushed()) break block14;
                        entityLivingBase2.swingItem();
                        entityLivingBase = a;
                        break block13;
                    }
                    if (entityLivingBase2.prevLimbSwingAmount == false || a.revengeTimer != 0) break block15;
                    EntityLivingBase entityLivingBase13 = a;
                    entityLivingBase = entityLivingBase13;
                    entityLivingBase13.updatePotionEffects();
                    entityLivingBase13.revengeTimer = 10;
                    break block13;
                }
                a.revengeTimer = 0;
            }
            entityLivingBase = a;
        }
        entityLivingBase.worldObj.theProfiler.<clinit>();
        EntityLivingBase entityLivingBase14 = a;
        entityLivingBase14.worldObj.theProfiler.endStartSection("travel");
        entityLivingBase14.field_70769_ao *= 0.98f;
        entityLivingBase14.landMovementFactor *= 0.98f;
        entityLivingBase14.limbSwingAmount *= 0.9f;
        entityLivingBase14.fall(entityLivingBase14.field_70769_ao, a.landMovementFactor);
        entityLivingBase14.worldObj.theProfiler.<clinit>();
        entityLivingBase14.worldObj.theProfiler.endStartSection("push");
        if (!entityLivingBase14.worldObj.scheduledUpdatesAreImmediate) {
            a.jump();
        }
        a.worldObj.theProfiler.<clinit>();
    }

    @Override
    public void updateFallState(double a, boolean a2, Block a3, BlockPos a4) {
        EntityLivingBase a5;
        if (!a5.canBeCollidedWith()) {
            a5.isInWater();
        }
        if (!a5.worldObj.scheduledUpdatesAreImmediate && a5._combatTracker > 3.0f && a2) {
            EntityLivingBase entityLivingBase = a5;
            IBlockState a6 = entityLivingBase.worldObj.getBlockState(a4);
            Block a7 = a6.getBlock();
            float a8 = MathHelper.ceiling_float_int((float)(entityLivingBase._combatTracker - 3.0f));
            if (a7.getMaterial() != Material.clay) {
                double d;
                double a9 = Math.min(0.2f + a8 / 15.0f, 10.0f);
                if (d > 2.5) {
                    a9 = 2.5;
                }
                int a10 = (int)(150.0 * a9);
                int[] nArray = new int[1];
                nArray[0] = Block.getMetaFromState(a6);
                ((WorldServer)a5.worldObj).spawnParticle(EnumParticleTypes.ITEM_TAKE, (double)a5.movedDistance, (double)a5.entityLivingToAttack, (double)a5.limbSwingAmount, a10, 0.0, 0.0, 0.0, (double)0.15f, nArray);
            }
        }
        super.updateFallState(a, a2, a3, a4);
    }

    public float getSwingProgress(float a) {
        float f;
        EntityLivingBase a2;
        EntityLivingBase entityLivingBase = a2;
        float a3 = entityLivingBase.moveForward - entityLivingBase.moveStrafing;
        if (f < 0.0f) {
            a3 += 1.0f;
        }
        return a2.moveStrafing + a3 * a;
    }

    @Override
    public abstract void setCurrentItemOrArmor(int var1, ItemStack var2);

    public void collideWithNearbyEntities() {
        EntityLivingBase a;
        if (a.activePotionsMap.isEmpty()) {
            EntityLivingBase entityLivingBase = a;
            entityLivingBase.onEntityUpdate();
            entityLivingBase.setSneaking(false);
            return;
        }
        EntityLivingBase entityLivingBase = a;
        int a2 = PotionHelper.calcPotionLiquidColor(entityLivingBase.activePotionsMap.values());
        entityLivingBase.dataWatcher.addObject(8, (byte)(PotionHelper.getAreAmbient(a.activePotionsMap.values()) ? 1 : 0));
        EntityLivingBase entityLivingBase2 = a;
        entityLivingBase2.dataWatcher.addObject(7, a2);
        entityLivingBase2.setSneaking(entityLivingBase2.isPotionActive(Potion.resistance.id));
    }

    @Override
    public void updateRidden() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        ++entityLivingBase.maxHurtTime;
        if (entityLivingBase.maxHurtTime == 20) {
            int a2;
            if (!a.worldObj.scheduledUpdatesAreImmediate && (a.newPosRotationIncrements > 0 || a.getAlwaysRenderNameTagForRender()) && a.isServerWorld() && a.worldObj.getGameRules().getBoolean("doMobLoot")) {
                EntityLivingBase entityLivingBase2 = a;
                int n = a2 = entityLivingBase2.getExperiencePoints(entityLivingBase2.attackingPlayer);
                while (n > 0) {
                    int a3 = EntityXPOrb.getXPSplit(a2);
                    n = a2 - a3;
                    EntityLivingBase entityLivingBase3 = a;
                    a.worldObj.spawnEntityInWorld(new EntityXPOrb(entityLivingBase3.worldObj, entityLivingBase3.movedDistance, (double)a.entityLivingToAttack, a.limbSwingAmount, a3));
                }
            }
            a.preparePlayerToSpawn();
            int n = a2 = 0;
            while (true) {
                if (n >= 20) break;
                EntityLivingBase entityLivingBase4 = a;
                double a4 = entityLivingBase4.field_70741_aB.nextGaussian() * 0.02;
                double a5 = entityLivingBase4.field_70741_aB.nextGaussian() * 0.02;
                double a6 = entityLivingBase4.field_70741_aB.nextGaussian() * 0.02;
                entityLivingBase4.worldObj.spawnParticle(EnumParticleTypes.VILLAGER_ANGRY, a.movedDistance + (double)(a.field_70741_aB.nextFloat() * a.newRotationYaw * 2.0f) - (double)a.newRotationYaw, (double)(a.entityLivingToAttack + (double)(a.field_70741_aB.nextFloat() * a.width)), (double)(a.limbSwingAmount + (double)(a.field_70741_aB.nextFloat() * a.newRotationYaw * 2.0f) - (double)a.newRotationYaw), a4, a5, a6, new int[0]);
                n = ++a2;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void fall(float a, float a) {
        block23: {
            block20: {
                block21: {
                    block22: {
                        if (!a.canBePushed()) break block20;
                        if (a.canBeCollidedWith() && (!(a instanceof EntityPlayer) || !((EntityPlayer)a).capabilities.disableDamage)) break block21;
                        if (a.canBePushed() && (!(a instanceof EntityPlayer) || !((EntityPlayer)a).capabilities.disableDamage)) break block22;
                        a = 0.91f;
                        if (a.prevLimbSwingAmount != false) {
                            a = a.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a.movedDistance), (int)(MathHelper.floor_double((double)a.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a.limbSwingAmount))).getBlock().blockParticleGravity * 0.91f;
                        }
                        v0 = a;
                        a = 0.16277136f / (v0 * v0 * a);
                        if (a.prevLimbSwingAmount != false) {
                            v1 = a;
                            v2 = v1;
                            a = v1.getHealth() * a;
                        } else {
                            v3 = a;
                            v2 = v3;
                            a = v3.absorptionAmount;
                        }
                        v2.moveFlying(a, a, a);
                        a = 0.91f;
                        if (a.prevLimbSwingAmount != false) {
                            a = a.worldObj.getBlockState((BlockPos)new BlockPos((int)MathHelper.floor_double((double)a.movedDistance), (int)(MathHelper.floor_double((double)a.getEntityBoundingBox().minZ) - 1), (int)MathHelper.floor_double((double)a.limbSwingAmount))).getBlock().blockParticleGravity * 0.91f;
                        }
                        if (a.isEntityAlive()) {
                            var6_9 = 0.15f;
                            v4 = a;
                            v4.dead = MathHelper.func_181160_c((double)v4.dead, (double)(-a), (double)a);
                            a.prevPosX = MathHelper.func_181160_c(v4.prevPosX, (double)(-a), (double)a);
                            a._combatTracker = (CombatTracker)0.0f;
                            if (v5.jumpMovementFactor < -0.15) {
                                a.jumpMovementFactor = (float)-0.15;
                            }
                            a = a.isSilent() && a instanceof EntityPlayer;
                            if (a && a.jumpMovementFactor < 0.0) {
                                a.jumpMovementFactor = (float)0.0;
                            }
                        }
                        v6 = a;
                        v7 = a;
                        v7.setPositionAndUpdate((double)v6.dead, v7.jumpMovementFactor, a.prevPosX);
                        if (v6.randomYawVelocity != false && a.isEntityAlive()) {
                            a.jumpMovementFactor = (float)0.2;
                        }
                        if (!a.worldObj.scheduledUpdatesAreImmediate) ** GOTO lbl-1000
                        if (!a.worldObj.isWater(new BlockPos((int)a.movedDistance, 0, (int)a.limbSwingAmount))) ** GOTO lbl-1000
                        if (!a.worldObj.getChunkFromBlockCoords(new BlockPos((int)a.movedDistance, 0, (int)a.limbSwingAmount)).isLightPopulated()) lbl-1000:
                        // 2 sources

                        {
                            v8 = a;
                            if (a.entityLivingToAttack > 0.0) {
                                v8.jumpMovementFactor = (float)-0.1;
                                v9 = a;
                            } else {
                                v8.jumpMovementFactor = (float)0.0;
                                v9 = a;
                            }
                        } else lbl-1000:
                        // 2 sources

                        {
                            v10 = a;
                            v9 = v10;
                            v10.jumpMovementFactor -= 0.08;
                        }
                        v9.jumpMovementFactor *= 0.9800000190734863;
                        v11 = a;
                        v12 = v11;
                        v11.dead *= (double)a;
                        v11.prevPosX *= (double)a;
                        break block23;
                    }
                    v13 = a;
                    a = v13.entityLivingToAttack;
                    v13.moveFlying(a, a, 0.02f);
                    v13.setPositionAndUpdate((double)v13.dead, a.jumpMovementFactor, a.prevPosX);
                    v13.dead *= 0.5;
                    v13.jumpMovementFactor *= 0.5;
                    v13.prevPosX *= 0.5;
                    v13.jumpMovementFactor -= 0.02;
                    if (v13.randomYawVelocity != false) {
                        v14 = a;
                        if (v14.pushOutOfBlocks((double)a.dead, v14.jumpMovementFactor + 0.6000000238418579 - a.entityLivingToAttack + a, a.prevPosX)) {
                            a.jumpMovementFactor = (float)0.30000001192092896;
                        }
                    }
                    break block20;
                }
                v15 = a;
                a = v15.entityLivingToAttack;
                a = 0.8f;
                a = 0.02f;
                a = EnchantmentHelper.getRespiration(v15);
                if (v16 > 3.0f) {
                    a = 3.0f;
                }
                if (a.prevLimbSwingAmount == false) {
                    a *= 0.5f;
                }
                if (a > 0.0f) {
                    v17 = a;
                    a = v17 + (0.54600006f - v17) * a / 3.0f;
                    v18 = a;
                    a = v18 + (a.getHealth() * 1.0f - v18) * a / 3.0f;
                }
                v19 = a;
                v19.moveFlying(a, a, a);
                v20 = a;
                v20.setPositionAndUpdate((double)v19.dead, v20.jumpMovementFactor, a.prevPosX);
                v19.dead *= (double)a;
                v19.jumpMovementFactor *= 0.800000011920929;
                v19.prevPosX *= (double)a;
                v19.jumpMovementFactor -= 0.02;
                if (v19.randomYawVelocity != false) {
                    v21 = a;
                    if (v21.pushOutOfBlocks((double)a.dead, v21.jumpMovementFactor + 0.6000000238418579 - a.entityLivingToAttack + a, a.prevPosX)) {
                        a.jumpMovementFactor = (float)0.30000001192092896;
                    }
                }
            }
            v12 = a;
        }
        v12.rotationYawHead = a.randomYawVelocity;
        v22 = a;
        a = a.movedDistance - v22.posX;
        a = v22.limbSwingAmount - a.landMovementFactor;
        v23 = a;
        v24 = a;
        a = MathHelper.sqrt_double(v23 * v23 + v24 * v24) * 4.0f;
        if (v25 > 1.0f) {
            a = 1.0f;
        }
        v26 = a;
        v26.randomYawVelocity += (a - a.randomYawVelocity) * 0.4f;
        v26.jumpMovementFactor += a.randomYawVelocity;
    }

    @Override
    public void setBeenAttacked() {
        block5: {
            EntityLivingBase a;
            block4: {
                if (!a.potionsNeedUpdate) break block4;
                if (a.recentlyHit < a.getTotalArmorValue() / 2 && a.recentlyHit >= 0) break block5;
            }
            EntityLivingBase entityLivingBase = a;
            entityLivingBase.recentlyHit = -1;
            entityLivingBase.potionsNeedUpdate = true;
            if (a.worldObj instanceof WorldServer) {
                EntityLivingBase entityLivingBase2 = a;
                EntityLivingBase entityLivingBase3 = a;
                ((WorldServer)a.worldObj).getEntityTracker().sendToAllTrackingEntity(entityLivingBase3, new S0BPacketAnimation(entityLivingBase3, 0));
            }
        }
    }

    @Override
    public float getRotationYawHead() {
        return 1.0f;
    }

    /*
     * WARNING - void declaration
     */
    public void onChangedPotionEffect(PotionEffect potionEffect, boolean bl) {
        EntityLivingBase a;
        a.dead = true;
        if (bl && !a.worldObj.scheduledUpdatesAreImmediate) {
            void a2;
            EntityLivingBase entityLivingBase = a;
            Potion.potionTypes[a2.getDuration()].applyAttributesModifiersToEntity(entityLivingBase, entityLivingBase.getAttributeMap(), a2.getAmplifier());
            EntityLivingBase entityLivingBase2 = a;
            Potion.potionTypes[a2.getDuration()].removeAttributesModifiersFromEntity(entityLivingBase2, entityLivingBase2.getAttributeMap(), a2.getAmplifier());
        }
    }

    public void sendEnterCombat() {
    }

    public int getArmSwingAnimationEnd() {
        EntityLivingBase a;
        return a.deathTime;
    }

    public void setArrowCountInEntity(int a) {
        EntityLivingBase a2;
        a2.activePotionsMap.remove(a);
    }

    public void onDeath(DamageSource a) {
        EntityLivingBase a2;
        Entity a3 = a.getSourceOfDamage();
        EntityLivingBase entityLivingBase = a2;
        EntityLivingBase a4 = entityLivingBase.getAITarget();
        if (entityLivingBase.maxHurtResistantTime >= 0 && a4 != null) {
            EntityLivingBase entityLivingBase2 = a2;
            a4.addToPlayerScore(entityLivingBase2, entityLivingBase2.maxHurtResistantTime);
        }
        if (a3 != null) {
            a3.onKillEntity(a2);
        }
        EntityLivingBase entityLivingBase3 = a2;
        entityLivingBase3.isSwingInProgress = true;
        entityLivingBase3.getCombatTracker().func_94545_a();
        if (!entityLivingBase3.worldObj.scheduledUpdatesAreImmediate) {
            int a5 = 0;
            if (a3 instanceof EntityPlayer) {
                a5 = EnchantmentHelper.getEfficiencyModifier((EntityLivingBase)a3);
            }
            if (a2.isServerWorld() && a2.worldObj.getGameRules().getBoolean("doMobLoot")) {
                int n;
                boolean bl;
                int n2;
                boolean bl2;
                EntityLivingBase entityLivingBase4 = a2;
                if (entityLivingBase4.newPosRotationIncrements > 0) {
                    bl2 = true;
                    n2 = a5;
                } else {
                    bl2 = false;
                    n2 = a5;
                }
                entityLivingBase4.dropFewItems(bl2, n2);
                EntityLivingBase entityLivingBase5 = a2;
                if (entityLivingBase5.newPosRotationIncrements > 0) {
                    bl = true;
                    n = a5;
                } else {
                    bl = false;
                    n = a5;
                }
                entityLivingBase5.dropEquipment(bl, n);
                if (a2.newPosRotationIncrements > 0 && a2.field_70741_aB.nextFloat() < 0.025f + (float)a5 * 0.01f) {
                    a2.clearActivePotions();
                }
            }
        }
        a2.worldObj.setEntityState(a2, (byte)3);
    }

    public float getAbsorptionAmount() {
        EntityLivingBase a;
        return a.lastDamage;
    }

    public void collideWithEntity(Entity a) {
        EntityLivingBase a2;
        if (a2.arrowHitTimer != null && a == null) {
            if (!a2.worldObj.scheduledUpdatesAreImmediate) {
                EntityLivingBase entityLivingBase = a2;
                entityLivingBase.mountEntity((Entity)entityLivingBase.arrowHitTimer);
            }
            if (a2.arrowHitTimer != null) {
                a2.arrowHitTimer.ridingEntity = null;
            }
            a2.arrowHitTimer = (int)null;
            return;
        }
        super.copyLocationAndAnglesFrom(a);
    }

    public Collection getActivePotionEffects() {
        EntityLivingBase a;
        return a.activePotionsMap.values();
    }

    public void sendEndCombat() {
        EntityLivingBase a;
        EntityLivingBase entityLivingBase = a;
        entityLivingBase.hurtTime = 10;
        entityLivingBase.jumpTicks = 10;
        a.prevOnGroundSpeedFactor = 0.0f;
    }

    public String getDeathSound() {
        return "game.neutral.hurt";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void mountEntity(Entity entity) {
        EntityLivingBase a;
        int a2;
        void a3;
        Entity entity2 = entity;
        double a4 = entity2.lastTickPosX;
        void v1 = a3;
        Object a5 = entity2.getEntityBoundingBox().minZ + (double)v1.width;
        double a6 = v1.posZ;
        int a7 = 1;
        int n = a2 = -1;
        while (n <= a7) {
            int n2 = -a7;
            while (n2 < a7) {
                int a8;
                block6: {
                    block7: {
                        if (a2 == 0 && a8 == 0) break block6;
                        EntityLivingBase entityLivingBase = a;
                        int a9 = (int)(entityLivingBase.movedDistance + (double)a2);
                        int a10 = (int)(entityLivingBase.limbSwingAmount + (double)a8);
                        AxisAlignedBB a11 = entityLivingBase.getEntityBoundingBox().expand(a2, 1.0, a8);
                        if (!entityLivingBase.worldObj.func_147461_a(a11).isEmpty()) break block6;
                        if (World.doesBlockHaveSolidTopSurface(a.worldObj, new BlockPos(a9, (int)a.entityLivingToAttack, a10))) {
                            EntityLivingBase entityLivingBase2 = a;
                            entityLivingBase2.setVelocity(a.movedDistance + (double)a2, (double)(entityLivingBase2.entityLivingToAttack + 1.0), a.limbSwingAmount + (double)a8);
                            return;
                        }
                        if (World.doesBlockHaveSolidTopSurface(a.worldObj, new BlockPos(a9, (int)a.entityLivingToAttack - 1, a10))) break block7;
                        if (a.worldObj.getBlockState(new BlockPos(a9, (int)a.entityLivingToAttack - 1, a10)).getBlock().getMaterial() != Material.coral) break block6;
                    }
                    EntityLivingBase entityLivingBase = a;
                    a4 = entityLivingBase.movedDistance + (double)a2;
                    a5 = entityLivingBase.entityLivingToAttack + 1.0;
                    a6 = entityLivingBase.limbSwingAmount + (double)a8;
                }
                n2 = ++a8;
            }
            n = ++a2;
        }
        a.setVelocity(a4, (double)a5, a6);
    }

    public int getExperiencePoints(EntityPlayer a) {
        return 0;
    }

    /*
     * WARNING - void declaration
     */
    public void moveEntityWithHeading(float a, float a2) {
        EntityLivingBase a3;
        EntityLivingBase entityLivingBase = a3;
        super.setRotation(a, a2);
        PotionEffect a4 = entityLivingBase.getActivePotionEffect(Potion.heal);
        float a5 = a4 != null ? (float)(a4.getAmplifier() + 1) : 0.0f;
        int a6 = MathHelper.ceiling_float_int((a - 3.0f - a5) * a2);
        if (a6 > 0) {
            void a7;
            EntityLivingBase entityLivingBase2 = a3;
            entityLivingBase2.playSound(entityLivingBase2.getFallSoundString(a6), 1.0f, 1.0f);
            entityLivingBase2.attackEntityFrom(DamageSource.lava, a6);
            EntityLivingBase entityLivingBase3 = a3;
            int a8 = MathHelper.floor_double(entityLivingBase3.movedDistance);
            int a9 = MathHelper.floor_double((double)(entityLivingBase3.entityLivingToAttack - (double)0.2f));
            int a10 = MathHelper.floor_double(entityLivingBase3.limbSwingAmount);
            Block block = entityLivingBase3.worldObj.getBlockState(new BlockPos(a8, a9, a10)).getBlock();
            if (a7.getMaterial() != Material.clay) {
                Block$SoundType a11 = a7.soundTypeCloth;
                a3.playSound(a11.getPlaceSound(), a11.getVolume() * 0.5f, a11.getFrequency() * 0.75f);
            }
        }
    }

    public final int method1994() {
        EntityLivingBase a;
        return a.dataWatcher.getWatchableObjectByte(9);
    }

    public void markPotionsDirty() {
        int a;
        EntityLivingBase a2;
        block2: {
            EntityLivingBase entityLivingBase;
            block1: {
                block0: {
                    EntityLivingBase entityLivingBase2 = a2;
                    a = entityLivingBase2.getTotalArmorValue();
                    if (!entityLivingBase2.potionsNeedUpdate) break block0;
                    EntityLivingBase entityLivingBase3 = a2;
                    ++entityLivingBase3.recentlyHit;
                    if (entityLivingBase3.recentlyHit < a) break block1;
                    entityLivingBase = a2;
                    a2.recentlyHit = 0;
                    a2.potionsNeedUpdate = false;
                    break block2;
                }
                a2.recentlyHit = 0;
            }
            entityLivingBase = a2;
        }
        entityLivingBase.moveForward = (float)a2.recentlyHit / (float)a;
    }

    /*
     * WARNING - void declaration
     */
    public void renderBrokenItemStack(ItemStack itemStack) {
        int a;
        EntityLivingBase a2;
        a2.playSound("random.break", 0.8f, 0.8f + a2.worldObj.rand.nextFloat() * 0.4f);
        int n = a = 0;
        while (true) {
            void a3;
            if (n >= 5) break;
            Vec3 a4 = new Vec3(((double)a2.field_70741_aB.nextFloat() - 0.5) * 0.1, Math.random() * 0.1 + 0.1, 0.0);
            a4 = a4.rotateYaw(-a2.isJumping * (float)Math.PI / 180.0f);
            a4 = a4.rotatePitch(-a2.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            double a5 = (double)(-a2.field_70741_aB.nextFloat()) * 0.6 - 0.3;
            EntityLivingBase entityLivingBase = a2;
            Vec3 a6 = new Vec3(((double)entityLivingBase.field_70741_aB.nextFloat() - 0.5) * 0.3, a5, 0.6);
            a6 = a6.rotateYaw(-a2.isJumping * (float)Math.PI / 180.0f);
            a6 = a6.rotatePitch(-a2.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            a6 = a6.subtract(a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight()), a2.limbSwingAmount);
            int[] nArray = new int[1];
            nArray[0] = Item.getIdFromItem(a3.getItem());
            entityLivingBase.worldObj.spawnParticle(EnumParticleTypes.WATER_WAKE, a6.zCoord, a6.yCoord, a6.xCoord, a4.zCoord, a4.yCoord + 0.05, a4.xCoord, nArray);
            n = ++a;
        }
    }

    public CombatTracker getCombatTracker() {
        EntityLivingBase a;
        return a._combatTracker;
    }

    public abstract ItemStack getHeldItem();

    public void method1995(int a) {
        EntityLivingBase a2;
        PotionEffect a3 = (PotionEffect)a2.activePotionsMap.remove(a);
        if (a3 != null) {
            a2.addPotionEffect(a3);
        }
    }

    public float applyPotionDamageCalculations(DamageSource a, float a2) {
        float a3;
        int a4;
        int a5;
        EntityLivingBase a6;
        if (a.isDamageAbsolute()) {
            return a2;
        }
        if (a6.isPotionActive(Potion.moveSpeed) && a != DamageSource.inWall) {
            a5 = (a6.getActivePotionEffect(Potion.moveSpeed).getAmplifier() + 1) * 5;
            a4 = 25 - a5;
            a3 = a2 * (float)a4;
            a2 = a3 / 25.0f;
        }
        if (a2 <= 0.0f) {
            return 0.0f;
        }
        a5 = EnchantmentHelper.getEnchantmentModifierDamage(a6.getInventory(), a);
        if (a5 > 20) {
            a5 = 20;
        }
        if (a5 > 0) {
            if (a5 <= 20) {
                a4 = 25 - a5;
                a3 = a2 * (float)a4;
                a2 = a3 / 25.0f;
            }
        }
        return a2;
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
    public boolean canBePushed() {
        EntityLivingBase a;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            return true;
        }
        return false;
    }
}

