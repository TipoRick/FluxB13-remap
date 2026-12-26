/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.block.material.Material;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public class EntityWitch
extends EntityMob
implements IRangedAttackMob {
    private static final Item[] witchDrops;
    private static final UUID MODIFIER_UUID;
    private int witchAttackTimer;
    private static final AttributeModifier MODIFIER;

    /*
     * WARNING - void declaration
     */
    @Override
    public void entityInit() {
        EntityWitch a;
        block13: {
            EntityWitch entityWitch;
            block16: {
                block15: {
                    int n;
                    block14: {
                        List a2;
                        if (a.worldObj.scheduledUpdatesAreImmediate) break block13;
                        if (!a.getAggressive()) break block14;
                        int n2 = a.witchAttackTimer;
                        a.witchAttackTimer = n2 - 1;
                        if (n2 > 0) break block15;
                        EntityWitch entityWitch2 = a;
                        entityWitch2.setAggressive(false);
                        ItemStack a3 = entityWitch2.getHeldItem();
                        entityWitch2.setCurrentItemOrArmor(0, null);
                        if (a3 != null && a3.getItem() == Items.potionitem && (a2 = Items.potionitem.getEffects(a3)) != null) {
                            Iterator iterator;
                            Iterator iterator2 = iterator = a2.iterator();
                            while (iterator2.hasNext()) {
                                void a4;
                                PotionEffect potionEffect;
                                PotionEffect potionEffect2 = (PotionEffect)iterator.next();
                                iterator2 = iterator;
                                potionEffect.combine((PotionEffect)a4);
                                a.onFinishedPotionEffect(potionEffect);
                            }
                        }
                        EntityWitch entityWitch3 = a;
                        entityWitch = entityWitch3;
                        entityWitch3.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).applyModifier(MODIFIER);
                        break block16;
                    }
                    int a5 = -1;
                    if (a.persistenceRequired.nextFloat() < 0.15f && a.isInsideOfMaterial(Material.coral) && !a.isPotionActive(Potion.invisibility)) {
                        n = a5 = 8237;
                    } else if (a.persistenceRequired.nextFloat() < 0.15f && a.getAlwaysRenderNameTag() && !a.isPotionActive(Potion.weakness)) {
                        n = a5 = 16307;
                    } else if (a.persistenceRequired.nextFloat() < 0.05f && a.getSoundPitch() < a.getAIMoveSpeed()) {
                        n = a5 = 16341;
                    } else if (a.persistenceRequired.nextFloat() < 0.25f && a.getAttackTarget() != null && !a.isPotionActive(Potion.harm) && a.getAttackTarget().getDistanceSqToEntity(a) > 121.0) {
                        n = a5 = 16274;
                    } else {
                        if (a.persistenceRequired.nextFloat() < 0.25f && a.getAttackTarget() != null && !a.isPotionActive(Potion.harm) && a.getAttackTarget().getDistanceSqToEntity(a) > 121.0) {
                            a5 = 16274;
                        }
                        n = a5;
                    }
                    if (n > -1) {
                        EntityWitch entityWitch4 = a;
                        EntityWitch entityWitch5 = a;
                        entityWitch5.setCurrentItemOrArmor(0, new ItemStack(Items.potionitem, 1, a5));
                        entityWitch4.witchAttackTimer = entityWitch5.getHeldItem().getMaxStackSize();
                        entityWitch4.setAggressive(true);
                        IAttributeInstance a6 = entityWitch4.getEntityAttribute(SharedMonsterAttributes.knockbackResistance);
                        a6.applyModifier(MODIFIER);
                        a6.removeModifier(MODIFIER);
                    }
                }
                entityWitch = a;
            }
            if (entityWitch.persistenceRequired.nextFloat() < 7.5E-4f) {
                a.worldObj.setEntityState(a, (byte)15);
            }
        }
        super.applyEntityAttributes();
    }

    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase a, float a2) {
        EntityWitch a3;
        if (!a3.getAggressive()) {
            EntityPotion entityPotion;
            float f;
            EntityPotion a4 = new EntityPotion(a3.worldObj, (EntityLivingBase)a3, 32732);
            EntityLivingBase entityLivingBase = a;
            reference var4_4 = entityLivingBase.entityLivingToAttack + (double)a.getEyeHeight() - (double)1.1f;
            a4.thrower -= -20.0f;
            float a6 = entityLivingBase.movedDistance + a.dead - a3.bodyHelper;
            reference var8_6 = var4_4 - a3.entityLivingToAttack;
            float a8 = entityLivingBase.limbSwingAmount + a.prevPosX - a3.limbSwingAmount;
            float f2 = a6;
            float f3 = a8;
            float a9 = MathHelper.sqrt_double(f2 * f2 + f3 * f3);
            if (f >= 8.0f && !a.isPotionActive(Potion.field_180145_F)) {
                EntityPotion entityPotion2 = a4;
                entityPotion = entityPotion2;
                entityPotion2.setPotionDamage(32698);
            } else if (a.getSoundPitch() >= 8.0f && !a.isPotionActive(Potion.field_180146_G)) {
                EntityPotion entityPotion3 = a4;
                entityPotion = entityPotion3;
                entityPotion3.setPotionDamage(32660);
            } else {
                if (a9 <= 3.0f && !a.isPotionActive(Potion.wither) && a3.persistenceRequired.nextFloat() < 0.25f) {
                    a4.setPotionDamage(32696);
                }
                entityPotion = a4;
            }
            entityPotion.setThrowableHeading(a6, (double)(var8_6 + (double)(a9 * 0.2f)), a8, 0.75f, 8.0f);
            a3.worldObj.spawnEntityInWorld(a4);
        }
    }

    @Override
    public String getLivingSound() {
        return null;
    }

    @Override
    public String getHurtSound() {
        return null;
    }

    @Override
    public float getEyeHeight() {
        return 1.62f;
    }

    @Override
    public void applyEntityAttributes() {
        EntityWitch a;
        EntityWitch entityWitch = a;
        super.onUpdate();
        entityWitch.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(26.0);
        entityWitch.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.25);
    }

    public void setAggressive(boolean a) {
        EntityWitch a2;
        a2.getDataWatcher().addObject(21, (byte)(a ? 1 : 0));
    }

    @Override
    public void onLivingUpdate() {
        EntityWitch a;
        EntityWitch entityWitch = a;
        super.spawnExplosionParticle();
        entityWitch.getDataWatcher().updateObject(21, (byte)0);
    }

    @Override
    public float applyPotionDamageCalculations(DamageSource a, float a2) {
        EntityWitch a3;
        DamageSource damageSource = a;
        a2 = super.applyPotionDamageCalculations(damageSource, a2);
        if (damageSource.getSourceOfDamage() == a3) {
            a2 = 0.0f;
        }
        if (a.isFireDamage()) {
            a2 = (float)((double)a2 * 0.15);
        }
        return a2;
    }

    @Override
    public String getDeathSound() {
        return null;
    }

    static {
        MODIFIER_UUID = UUID.fromString("5CD17E52-A79A-43D3-A529-90FDE04B181E");
        MODIFIER = new AttributeModifier(MODIFIER_UUID, "Drinking speed penalty", -0.25, 0).setSaved(false);
        Item[] itemArray = new Item[8];
        itemArray[0] = Items.golden_horse_armor;
        itemArray[1] = Items.record_blocks;
        itemArray[2] = Items.sign;
        itemArray[3] = Items.golden_hoe;
        itemArray[4] = Items.reeds;
        itemArray[5] = Items.speckled_melon;
        itemArray[6] = Items.golden_carrot;
        itemArray[7] = Items.golden_carrot;
        witchDrops = itemArray;
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityWitch a4;
        int a5 = a4.persistenceRequired.nextInt(3) + 1;
        int n = a3 = 0;
        while (n < a5) {
            int a6;
            int a7 = a4.persistenceRequired.nextInt(3);
            Item a8 = witchDrops[a4.persistenceRequired.nextInt(witchDrops.length)];
            if (a2 > 0) {
                a7 += a4.persistenceRequired.nextInt(a2 + 1);
            }
            int n2 = a6 = 0;
            while (n2 < a7) {
                a4.dropItem(a8, 1);
                n2 = ++a6;
            }
            n = ++a3;
        }
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityWitch a2;
        if (a == 15) {
            int a3;
            int n = a3 = 0;
            while (true) {
                if (n < a2.persistenceRequired.nextInt(35) + 10) {
                    a2.worldObj.spawnParticle(EnumParticleTypes.PORTAL, a2.bodyHelper + a2.persistenceRequired.nextGaussian() * (double)0.13f, a2.getEntityBoundingBox().minY + 0.5 + a2.persistenceRequired.nextGaussian() * (double)0.13f, a2.limbSwingAmount + a2.persistenceRequired.nextGaussian() * (double)0.13f, 0.0, 0.0, 0.0, new int[0]);
                    n = ++a3;
                    continue;
                }
                break;
            }
        } else {
            super.handleStatusUpdate(a);
        }
    }

    public EntityWitch(World a) {
        EntityWitch a2;
        EntityWitch entityWitch = a2;
        EntityWitch entityWitch2 = a2;
        super(a);
        entityWitch.setAngles(0.6f, 1.95f);
        entityWitch2.maximumHomeDistance.addTask(1, new EntityAISwimming(a2));
        entityWitch.maximumHomeDistance.addTask(2, new EntityAIArrowAttack(a2, 1.0, 60, 10.0f));
        entityWitch.maximumHomeDistance.addTask(2, new EntityAIWander(a2, 1.0));
        entityWitch.maximumHomeDistance.addTask(3, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityWitch.maximumHomeDistance.addTask(3, new EntityAILookIdle(a2));
        entityWitch.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
        a2.tasks.addTask(2, new EntityAINearestAttackableTarget((EntityCreature)a2, EntityPlayer.class, true));
    }

    public boolean getAggressive() {
        EntityWitch a;
        if (a.getDataWatcher().getWatchableObjectByte(21) == 1) {
            return true;
        }
        return false;
    }
}

