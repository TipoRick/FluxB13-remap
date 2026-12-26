/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.entity.passive;

import com.google.common.base.Predicate;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAIRunAroundLikeCrazy;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityHorse$1;
import net.minecraft.entity.passive.EntityHorse$GroupData;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.AnimalChest;
import net.minecraft.inventory.IInvBasic;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.potion.Potion;
import net.minecraft.server.management.PreYggdrasilConverter;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.StatCollector;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntityHorse
extends EntityAnimal
implements IInvBasic {
    private static final IAttribute horseJumpStrength;
    private int eatingHaystackCounter;
    private int openMouthCounter;
    private float jumpPower;
    private String[] horseArmorTextures = new String[3];
    private int jumpRearingCounter;
    private static final Predicate horseBreedingSelector;
    private AnimalChest horseChest;
    public int field_110278_bp;
    private static final String[] HORSE_ARMOR_TEXTURES_ABBR;
    private float headLean;
    private static final String[] horseTextures;
    private static final String[] HORSE_TEXTURES_ABBR;
    private boolean horseJumping;
    private static final String[] horseMarkingTextures;
    private static final int[] armorValues;
    private float prevHeadLean;
    public int field_110279_bq;
    private int temper;
    private boolean hasReproduced;
    public boolean field_110294_bI;
    private float rearingAmount;
    private String texturePrefix;
    public int gallopTime;
    private static final String[] HORSE_MARKING_TEXTURES_ABBR;
    private float prevRearingAmount;
    public float mouthOpenness;
    private boolean field_175508_bO;
    private static final String[] horseTexturesArray;
    private float prevMouthOpenness;

    @Override
    public String getName() {
        EntityHorse a;
        return a.dataWatcher.getWatchableObjectString(21);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntityHorse a3;
        Block$SoundType a4 = a2.soundTypeCloth;
        if (a3.worldObj.getBlockState(a.east()).getBlock() == Blocks.nether_brick_fence) {
            a4 = Blocks.nether_brick_fence.soundTypeCloth;
        }
        if (a2.getMaterial().blocksLight()) return;
        EntityHorse entityHorse = a3;
        int a5 = entityHorse.getHorseType();
        if (entityHorse.horseJumping != null) {
            if (a5 != 1) {
                if (a5 != 2) {
                    EntityHorse entityHorse2 = a3;
                    ++entityHorse2.jumpRearingCounter;
                    if (entityHorse2.jumpRearingCounter > 5) {
                        if (a3.jumpRearingCounter % 3 == 0) {
                            a3.playSound("mob.horse.gallop", a4.getVolume() * 0.15f, a4.getFrequency());
                            if (a5 != 0) return;
                            if (a3.persistenceRequired.nextInt(10) != 0) return;
                            a3.playSound("mob.horse.breathe", a4.getVolume() * 0.6f, a4.getFrequency());
                            return;
                        }
                    }
                    if (a3.jumpRearingCounter > 5) return;
                    a3.playSound("mob.horse.wood", a4.getVolume() * 0.15f, a4.getFrequency());
                    return;
                }
            }
        }
        if (a4 == Block.soundTypeSand) {
            a3.playSound("mob.horse.wood", a4.getVolume() * 0.15f, a4.getFrequency());
            return;
        }
        a3.playSound("mob.horse.soft", a4.getVolume() * 0.15f, a4.getFrequency());
    }

    @Override
    public void setScaleForAge(boolean a) {
        a.field_110294_bI = a;
    }

    public String[] getVariantTexturePaths() {
        EntityHorse a;
        if (a.texturePrefix == null) {
            a.<clinit>();
        }
        return a.horseArmorTextures;
    }

    public void setHorseType(int a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        entityHorse.dataWatcher.addObject(19, (byte)a);
        entityHorse.func_110210_cH();
    }

    public static void entityInit() {
        horseBreedingSelector = new EntityHorse$1();
        horseJumpStrength = new RangedAttribute(null, "horse.jumpStrength", 0.7, 0.0, 2.0).setDescription("Jump Strength").setShouldWatch(true);
        String[] stringArray = new String[4];
        stringArray[0] = null;
        stringArray[1] = "textures/entity/horse/armor/horse_armor_iron.png";
        stringArray[2] = "textures/entity/horse/armor/horse_armor_gold.png";
        stringArray[3] = "textures/entity/horse/armor/horse_armor_diamond.png";
        horseMarkingTextures = stringArray;
        String[] stringArray2 = new String[4];
        stringArray2[0] = "";
        stringArray2[1] = "meo";
        stringArray2[2] = "goo";
        stringArray2[3] = "dio";
        HORSE_TEXTURES_ABBR = stringArray2;
        int[] nArray = new int[4];
        nArray[0] = 0;
        nArray[1] = 5;
        nArray[2] = 7;
        nArray[3] = 11;
        armorValues = nArray;
        String[] stringArray3 = new String[7];
        stringArray3[0] = "textures/entity/horse/horse_white.png";
        stringArray3[1] = "textures/entity/horse/horse_creamy.png";
        stringArray3[2] = "textures/entity/horse/horse_chestnut.png";
        stringArray3[3] = "textures/entity/horse/horse_brown.png";
        stringArray3[4] = "textures/entity/horse/horse_black.png";
        stringArray3[5] = "textures/entity/horse/horse_gray.png";
        stringArray3[6] = "textures/entity/horse/horse_darkbrown.png";
        HORSE_ARMOR_TEXTURES_ABBR = stringArray3;
        String[] stringArray4 = new String[7];
        stringArray4[0] = "hwh";
        stringArray4[1] = "hcr";
        stringArray4[2] = "hch";
        stringArray4[3] = "hbr";
        stringArray4[4] = "hbl";
        stringArray4[5] = "hgr";
        stringArray4[6] = "hdb";
        HORSE_MARKING_TEXTURES_ABBR = stringArray4;
        String[] stringArray5 = new String[5];
        stringArray5[0] = null;
        stringArray5[1] = "textures/entity/horse/horse_markings_white.png";
        stringArray5[2] = "textures/entity/horse/horse_markings_whitefield.png";
        stringArray5[3] = "textures/entity/horse/horse_markings_whitedots.png";
        stringArray5[4] = "textures/entity/horse/horse_markings_blackdots.png";
        horseTexturesArray = stringArray5;
        String[] stringArray6 = new String[5];
        stringArray6[0] = "";
        stringArray6[1] = "wo_";
        stringArray6[2] = "wmo";
        stringArray6[3] = "wdo";
        stringArray6[4] = "bdo";
        horseTextures = stringArray6;
    }

    public String getOwnerId() {
        EntityHorse a;
        if (a.texturePrefix == null) {
            a.<clinit>();
        }
        return a.texturePrefix;
    }

    @Override
    public EntityAgeable createChild(EntityAgeable a) {
        int n;
        int a2;
        EntityHorse a3;
        EntityHorse a4;
        EntityHorse a5;
        block13: {
            block16: {
                block15: {
                    int a6;
                    int a7;
                    block14: {
                        block12: {
                            a5 = (EntityHorse)a;
                            a3 = new EntityHorse(a4.worldObj);
                            a7 = a4.getHorseType();
                            a6 = a5.getHorseType();
                            a2 = 0;
                            if (a7 != a6) break block12;
                            n = a2 = a7;
                            break block13;
                        }
                        if (a7 != 0) break block14;
                        if (a6 == 1) break block15;
                    }
                    if (a7 != 1 || a6 != 0) break block16;
                }
                a2 = 2;
            }
            n = a2;
        }
        if (n == 0) {
            EntityHorse entityHorse;
            int a8;
            EntityHorse entityHorse2;
            int a9 = a4.persistenceRequired.nextInt(9);
            if (a9 < 4) {
                EntityHorse entityHorse3 = a4;
                entityHorse2 = entityHorse3;
                a8 = entityHorse3.getHorseArmorIndexSynced() & 0xFF;
            } else if (a9 < 8) {
                entityHorse2 = a4;
                a8 = a5.getHorseArmorIndexSynced() & 0xFF;
            } else {
                EntityHorse entityHorse4 = a4;
                entityHorse2 = entityHorse4;
                a8 = entityHorse4.persistenceRequired.nextInt(7);
            }
            int a10 = entityHorse2.persistenceRequired.nextInt(5);
            if (a10 < 2) {
                a8 |= a4.getHorseArmorIndexSynced() & 0xFF00;
                entityHorse = a3;
            } else if (a10 < 4) {
                a8 |= a5.getHorseArmorIndexSynced() & 0xFF00;
                entityHorse = a3;
            } else {
                a8 |= a4.persistenceRequired.nextInt(5) << 8 & 0xFF00;
                entityHorse = a3;
            }
            entityHorse.setHorseVariant(a8);
        }
        EntityHorse entityHorse = a3;
        EntityHorse entityHorse5 = a4;
        a3.setHorseType(a2);
        double a11 = entityHorse5.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue() + a.getEntityAttribute(SharedMonsterAttributes.followRange).getBaseValue() + (double)a4.getEyeHeight();
        a3.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(a11 / 3.0);
        double a12 = entityHorse5.getEntityAttribute(horseJumpStrength).getBaseValue() + a.getEntityAttribute(horseJumpStrength).getBaseValue() + a4.getModifiedJumpStrength();
        entityHorse.getEntityAttribute(horseJumpStrength).setBaseValue(a12 / 3.0);
        double a13 = a4.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getBaseValue() + a.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getBaseValue() + a4.getModifiedMovementSpeed();
        entityHorse.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(a13 / 3.0);
        return a3;
    }

    private void dropChests() {
        EntityHorse a;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            a.openMouthCounter = 1;
            a.setHorseTamed(true);
        }
    }

    private void func_110266_cB() {
        a.gallopTime = 1;
    }

    public double getHorseJumpStrength() {
        EntityHorse a;
        return a.getEntityAttribute(horseJumpStrength).getAttributeValue();
    }

    @Override
    public boolean canMateWith(EntityAnimal a) {
        block5: {
            block8: {
                block6: {
                    int a2;
                    int a3;
                    block7: {
                        EntityHorse a4;
                        if (a == a4) {
                            return false;
                        }
                        if (a.getClass() != a4.getClass()) {
                            return false;
                        }
                        EntityHorse a5 = (EntityHorse)a;
                        if (!a4.isHorseJumping() || !a5.isHorseJumping()) break block5;
                        a3 = a4.getHorseType();
                        if (a3 == (a2 = a5.getHorseType())) break block6;
                        if (a3 != 0) break block7;
                        if (a2 == 1) break block6;
                    }
                    if (a3 != 1 || a2 != 0) break block8;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    private double getModifiedJumpStrength() {
        EntityHorse a;
        return (double)0.4f + a.persistenceRequired.nextDouble() * 0.2 + a.persistenceRequired.nextDouble() * 0.2 + a.persistenceRequired.nextDouble() * 0.2;
    }

    public void initHorseChest() {
        EntityHorse a;
        block20: {
            EntityHorse entityHorse;
            block19: {
                block18: {
                    block17: {
                        EntityHorse entityHorse2;
                        block16: {
                            block15: {
                                EntityHorse entityHorse3 = a;
                                super.onLivingUpdate();
                                if (entityHorse3.worldObj.scheduledUpdatesAreImmediate && a.dataWatcher.hasObjectChanged()) {
                                    EntityHorse entityHorse4 = a;
                                    entityHorse4.dataWatcher.<clinit>();
                                    entityHorse4.func_110210_cH();
                                }
                                if (a.eatingHaystackCounter > 0) {
                                    if (++a.eatingHaystackCounter > 30) {
                                        a.eatingHaystackCounter = 0;
                                        a.setHorseWatchableBoolean(128, false);
                                    }
                                }
                                if (!a.worldObj.scheduledUpdatesAreImmediate && a.openMouthCounter > 0) {
                                    if (++a.openMouthCounter > 20) {
                                        a.openMouthCounter = 0;
                                        a.setHorseTamed(false);
                                    }
                                }
                                if (a.gallopTime > 0) {
                                    if (++a.gallopTime > 8) {
                                        a.gallopTime = 0;
                                    }
                                }
                                if (a.field_110279_bq > 0) {
                                    EntityHorse entityHorse5 = a;
                                    ++entityHorse5.field_110279_bq;
                                    if (entityHorse5.field_110279_bq > 300) {
                                        a.field_110279_bq = 0;
                                    }
                                }
                                EntityHorse entityHorse6 = a;
                                entityHorse6.headLean = entityHorse6.prevHeadLean;
                                if (!entityHorse6.isChested()) break block15;
                                EntityHorse entityHorse7 = a;
                                entityHorse7.prevHeadLean += (1.0f - a.prevHeadLean) * 0.4f + 0.05f;
                                if (!(entityHorse7.prevHeadLean > 1.0f)) break block16;
                                entityHorse2 = a;
                                a.prevHeadLean = 1.0f;
                                break block17;
                            }
                            EntityHorse entityHorse8 = a;
                            entityHorse8.prevHeadLean += (0.0f - a.prevHeadLean) * 0.4f - 0.05f;
                            if (entityHorse8.prevHeadLean < 0.0f) {
                                a.prevHeadLean = 0.0f;
                            }
                        }
                        entityHorse2 = a;
                    }
                    entityHorse2.rearingAmount = a.prevMouthOpenness;
                    if (!a.isSterile()) break block18;
                    EntityHorse entityHorse9 = a;
                    entityHorse9.prevHeadLean = 0.0f;
                    entityHorse9.headLean = 0.0f;
                    EntityHorse entityHorse10 = a;
                    entityHorse10.prevMouthOpenness += (1.0f - a.prevMouthOpenness) * 0.4f + 0.05f;
                    if (!(entityHorse10.prevMouthOpenness > 1.0f)) break block19;
                    entityHorse = a;
                    a.prevMouthOpenness = 1.0f;
                    break block20;
                }
                EntityHorse entityHorse11 = a;
                entityHorse11.field_175508_bO = false;
                entityHorse11.prevMouthOpenness += (0.8f * a.prevMouthOpenness * a.prevMouthOpenness * a.prevMouthOpenness - a.prevMouthOpenness) * 0.6f - 0.05f;
                if (entityHorse11.prevMouthOpenness < 0.0f) {
                    a.prevMouthOpenness = 0.0f;
                }
            }
            entityHorse = a;
        }
        entityHorse.jumpPower = a.prevRearingAmount;
        if (a.getHorseWatchableBoolean(128)) {
            EntityHorse entityHorse = a;
            entityHorse.prevRearingAmount += (1.0f - a.prevRearingAmount) * 0.7f + 0.05f;
            if (entityHorse.prevRearingAmount > 1.0f) {
                a.prevRearingAmount = 1.0f;
                return;
            }
        } else {
            EntityHorse entityHorse = a;
            entityHorse.prevRearingAmount += (0.0f - a.prevRearingAmount) * 0.7f - 0.05f;
            if (entityHorse.prevRearingAmount < 0.0f) {
                a.prevRearingAmount = 0.0f;
            }
        }
    }

    public boolean isAdultHorse() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        int a2 = MathHelper.floor_double((double)entityHorse.texturePrefix);
        int a3 = MathHelper.floor_double(entityHorse.eatingHaystackCounter);
        entityHorse.worldObj.getBiomeGenForCoords(new BlockPos(a2, 0, a3));
        return true;
    }

    public void setHorseTamed(boolean a) {
        EntityHorse a2;
        if (a) {
            a2.setHasReproduced(false);
        }
        a2.setHorseWatchableBoolean(64, a);
    }

    public boolean isTame() {
        block3: {
            block2: {
                EntityHorse a;
                if (a.isEatingHaystack()) break block2;
                if (a.getHorseType() != 2) break block3;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityHorse(World world) {
        super((World)a);
        void a;
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        a2.hasReproduced = false;
        a2.setSize(1.4f, 1.6f);
        entityHorse.horseArmorTextures = (String[])false;
        entityHorse.setBreeding(false);
        ((PathNavigateGround)entityHorse.getNavigator()).setAvoidSun(true);
        EntityHorse entityHorse2 = a2;
        entityHorse2.mouthOpenness.addTask(0, new EntityAISwimming(a2));
        entityHorse2.mouthOpenness.addTask(1, new EntityAIPanic(a2, 1.2));
        entityHorse2.mouthOpenness.addTask(1, new EntityAIRunAroundLikeCrazy(a2, 1.2));
        entityHorse2.mouthOpenness.addTask(2, new EntityAIMate(a2, 1.0));
        entityHorse2.mouthOpenness.addTask(4, new EntityAIFollowParent(a2, 1.0));
        entityHorse2.mouthOpenness.addTask(6, new EntityAIWander(a2, 0.7));
        entityHorse2.mouthOpenness.addTask(7, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entityHorse2.mouthOpenness.addTask(8, new EntityAILookIdle(a2));
        entityHorse2.applyEntityAttributes();
    }

    public int getHorseType() {
        EntityHorse a;
        return a.dataWatcher.getWatchableObjectByte(19);
    }

    @Override
    public void func_142017_o(float a) {
        EntityHorse a2;
        if (a > 6.0f && a2.isChested()) {
            a2.setHasReproduced(false);
        }
    }

    /*
     * Unable to fully structure code
     */
    public IAnimals method2413(DifficultyInstance a, IAnimals a) {
        a = super.method2868(a, a);
        a = 0;
        a = 0;
        if (a instanceof EntityHorse$GroupData) {
            a = ((EntityHorse$GroupData)a).horseVariant;
            a = ((EntityHorse$GroupData)a).horseType & 255 | a.persistenceRequired.nextInt(5) << 8;
            v0 = a;
        } else {
            if (a.persistenceRequired.nextInt(10) == 0) {
                a = 1;
            } else {
                v1 = a;
                a = v1.persistenceRequired.nextInt(7);
                a = v1.persistenceRequired.nextInt(5);
                a = 0;
                a = a | a << 8;
            }
            a = new EntityHorse$GroupData(a, a);
            v0 = a;
        }
        v0.setHorseType(a);
        v2 = a;
        v2.setHorseVariant(a);
        if (v2.persistenceRequired.nextInt(5) == 0) {
            a.setGrowingAge(-24000);
        }
        if (a == 4) ** GOTO lbl-1000
        if (a != 3) {
            a.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(a.getEyeHeight());
            v3 = a;
            if (a == 0) {
                v3.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(a.getModifiedMovementSpeed());
                v4 = a;
            } else {
                v3.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.17499999701976776);
                v4 = a;
            }
        } else lbl-1000:
        // 2 sources

        {
            v5 = a;
            v5.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(15.0);
            v5.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.20000000298023224);
            v4 = a;
        }
        if (v4 == 2) ** GOTO lbl-1000
        if (a != 1) {
            v6 = a;
            v7 = v6;
            a.getEntityAttribute(EntityHorse.horseJumpStrength).setBaseValue(v6.getModifiedJumpStrength());
        } else lbl-1000:
        // 2 sources

        {
            v8 = a;
            v7 = v8;
            v8.getEntityAttribute(EntityHorse.horseJumpStrength).setBaseValue(0.5);
        }
        v7.setAbsorptionAmount(a.getAIMoveSpeed());
        return a;
    }

    public float getHorseSize() {
        return 0.5f;
    }

    private void openGUI(EntityPlayer a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        a.experienceTotal = a2.field_110278_bp;
        a.isJumping = entityHorse.blockPos;
        a2.setHasReproduced(false);
        entityHorse.setHorseTamed(false);
        if (!entityHorse.worldObj.scheduledUpdatesAreImmediate) {
            a.collideWithEntity(a2);
        }
    }

    public void updateHorseSlots() {
        EntityHorse a;
        if (a.persistenceRequired.nextInt(200) == 0) {
            a.func_110266_cB();
        }
        EntityHorse entityHorse = a;
        super.onLivingUpdate();
        if (!entityHorse.worldObj.scheduledUpdatesAreImmediate) {
            if (a.persistenceRequired.nextInt(900) == 0 && a.maxHurtTime == 0) {
                a.damageArmor(1.0f);
            }
            if (!a.isChested() && a.horseJumping == null) {
                if (a.persistenceRequired.nextInt(300) == 0) {
                    if (a.worldObj.getBlockState(new BlockPos(MathHelper.floor_double((double)a.texturePrefix), MathHelper.floor_double(a.prevHeadLean) - 1, MathHelper.floor_double(a.eatingHaystackCounter))).getBlock() == Blocks.grass) {
                        a.setHasReproduced(true);
                    }
                }
            }
            if (a.isChested()) {
                if (++a.temper > 50) {
                    a.temper = 0;
                    a.setHasReproduced(false);
                }
            }
            if (a.getCanSpawnHere() && !a.isUndead() && !a.isChested()) {
                EntityHorse entityHorse2 = a;
                EntityHorse a2 = entityHorse2.getClosestHorse(entityHorse2, 16.0);
                if (a2 != null && a.getDistanceSqToEntity(a2) > 4.0) {
                    a.gallopTime.getPathToEntityLiving(a2);
                }
            }
        }
    }

    @Override
    public void onDeath(DamageSource a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        super.onDeath(a);
        if (!entityHorse.worldObj.scheduledUpdatesAreImmediate) {
            a2.makeHorseRearWithSound();
        }
    }

    public void setHorseVariant(int a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        entityHorse.dataWatcher.addObject(20, a);
        entityHorse.func_110210_cH();
    }

    public void setTemper(int a) {
        EntityHorse a2;
        if (a2.canWearArmor()) {
            int n;
            if (a < 0) {
                n = a = 0;
            } else {
                a2.field_175508_bO = true;
                a2.dropChests();
                n = a;
            }
            if (n >= 90) {
                a2.mouthOpenness = 1.0f;
                return;
            }
            a2.mouthOpenness = 0.4f + 0.4f * (float)a / 90.0f;
        }
    }

    public boolean func_110253_bW() {
        EntityHorse a;
        return a.isUndead();
    }

    @Override
    private void applyEntityAttributes() {
        EntityHorse a;
        AnimalChest a2 = this.horseChest;
        this.horseChest = new AnimalChest("HorseChest", a.getTalkInterval());
        a.horseChest.setCustomName(a.getHurtSound());
        if (a2 != null) {
            int a3;
            AnimalChest animalChest = a2;
            animalChest.func_110132_b(a);
            int a4 = Math.min(animalChest.getFieldCount(), a.horseChest.getFieldCount());
            int n = a3 = 0;
            while (n < a4) {
                ItemStack a5 = a2.removeStackFromSlot(a3);
                if (a5 != null) {
                    a.horseChest.setInventorySlotContents(a3, a5.copy());
                }
                n = ++a3;
            }
        }
        EntityHorse entityHorse = a;
        entityHorse.horseChest.func_110134_a(a);
        entityHorse.onLivingUpdate();
    }

    private boolean isHorseJumping() {
        EntityHorse a;
        if (a.horseJumping == null && a.arrowHitTimer == null && a.isMovementBlocked() && a.isUndead() && !a.isTame() && a.getSoundPitch() >= a.getAIMoveSpeed() && a.canDespawn()) {
            return true;
        }
        return false;
    }

    public void setHorseJumping(boolean a) {
        EntityHorse a2;
        a2.setHorseWatchableBoolean(32, a);
    }

    public void resetTexturePrefix() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        super.onGrowingAdult();
        entityHorse.dataWatcher.updateObject(16, 0);
        entityHorse.dataWatcher.updateObject(19, (byte)0);
        entityHorse.dataWatcher.updateObject(20, 0);
        entityHorse.dataWatcher.updateObject(21, String.valueOf(""));
        entityHorse.dataWatcher.updateObject(22, 0);
    }

    @Override
    public boolean allowLeashing() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(8);
    }

    public int getHorseVariant() {
        return 6;
    }

    @Override
    public String getDeathSound() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.makeHorseRear();
        if (entityHorse.persistenceRequired.nextInt(10) == 0 && !a.canMate()) {
            a.dropChests();
        }
        int a2 = a.getHorseType();
        if (a2 == 3) {
            return "mob.horse.zombie.idle";
        }
        if (a2 == 4) {
            return "mob.horse.skeleton.idle";
        }
        if (a2 != 1) {
            if (a2 != 2) {
                return "mob.horse.idle";
            }
        }
        return "mob.horse.donkey.idle";
    }

    public boolean isChested() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(32);
    }

    public void setHorseTexturePaths() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        super.updateEntityActionState();
        entityHorse.getAttributeMap().registerAttribute(horseJumpStrength);
        EntityHorse entityHorse2 = a;
        entityHorse2.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(53.0);
        entityHorse2.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.225f);
    }

    public static boolean isArmorItem(Item a) {
        if (a == Items.melon || a == Items.feather || a == Items.fermented_spider_eye) {
            return true;
        }
        return false;
    }

    private void func_110210_cH() {
        a.texturePrefix = null;
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntityHorse a2;
        ItemStack a3;
        block27: {
            boolean a4;
            block28: {
                EntityHorse entityHorse;
                int a5;
                int a6;
                float a7;
                block30: {
                    block35: {
                        block34: {
                            block33: {
                                block32: {
                                    block31: {
                                        block29: {
                                            a3 = a.inventory.getItemStack();
                                            if (a3 != null && a3.getItem() == Items.saddle) {
                                                return super.interact(a);
                                            }
                                            if (!a2.isMovementBlocked() && a2.isEatingHaystack()) {
                                                return false;
                                            }
                                            if (a2.isMovementBlocked() && a2.isUndead() && a.isSilent()) {
                                                a2.mountTo(a);
                                                return true;
                                            }
                                            if (a2.func_110253_bW() && a2.horseJumping != null) {
                                                return super.interact(a);
                                            }
                                            if (a3 == null) break block27;
                                            a4 = false;
                                            if (a2.isHorseSaddled()) {
                                                int n;
                                                int a8 = -1;
                                                if (a3.getItem() == Items.melon) {
                                                    n = a8 = 1;
                                                } else if (a3.getItem() == Items.feather) {
                                                    n = a8 = 2;
                                                } else {
                                                    if (a3.getItem() == Items.fermented_spider_eye) {
                                                        a8 = 3;
                                                    }
                                                    n = a8;
                                                }
                                                if (n >= 0) {
                                                    if (!a2.isMovementBlocked()) {
                                                        a2.dropChestItems();
                                                        return true;
                                                    }
                                                    a2.mountTo(a);
                                                    return true;
                                                }
                                            }
                                            if (a4 || a2.isEatingHaystack()) break block28;
                                            a7 = 0.0f;
                                            a6 = 0;
                                            a5 = 0;
                                            if (a3.getItem() != Items.fire_charge) break block29;
                                            a7 = 2.0f;
                                            a6 = 20;
                                            a5 = 3;
                                            entityHorse = a2;
                                            break block30;
                                        }
                                        if (a3.getItem() != Items.record_blocks) break block31;
                                        a7 = 1.0f;
                                        a6 = 30;
                                        a5 = 3;
                                        entityHorse = a2;
                                        break block30;
                                    }
                                    if (Block.getBlockFromItem(a3.getItem()) != Blocks.ladder) break block32;
                                    a7 = 20.0f;
                                    a6 = 180;
                                    entityHorse = a2;
                                    break block30;
                                }
                                if (a3.getItem() != Items.beef) break block33;
                                a7 = 3.0f;
                                a6 = 60;
                                a5 = 3;
                                entityHorse = a2;
                                break block30;
                            }
                            if (a3.getItem() != Items.lava_bucket) break block34;
                            a7 = 4.0f;
                            a6 = 60;
                            a5 = 5;
                            if (!a2.isMovementBlocked() || a2.getGrowingAge() != 0) break block35;
                            a4 = true;
                            EntityHorse entityHorse2 = a2;
                            entityHorse = entityHorse2;
                            entityHorse2.setInLove(a);
                            break block30;
                        }
                        if (a3.getItem() == Items.rabbit) {
                            a7 = 10.0f;
                            a6 = 240;
                            a5 = 10;
                            if (a2.isMovementBlocked() && a2.getGrowingAge() == 0) {
                                a4 = true;
                                a2.setInLove(a);
                            }
                        }
                    }
                    entityHorse = a2;
                }
                if (entityHorse.getSoundPitch() < a2.getAIMoveSpeed() && a7 > 0.0f) {
                    a2.damageArmor(a7);
                    a4 = true;
                }
                if (!a2.isUndead() && a6 > 0) {
                    a2.addGrowth(a6);
                    a4 = true;
                }
                if (a5 > 0 && (a4 || !a2.isMovementBlocked()) && a5 < a2.getTemper()) {
                    a4 = true;
                    a2.increaseTemper(a5);
                }
                if (a4) {
                    a2.updateRiderPosition();
                }
            }
            if (!a2.isMovementBlocked() && !a4) {
                if (a3 != null && a3.interactWithEntity(a, a2)) {
                    return true;
                }
                a2.dropChestItems();
                return true;
            }
            if (!a4 && a2.prepareChunkForSpawn() && !a2.allowLeashing() && a3.getItem() == Item.getItemFromBlock(Blocks.chest)) {
                EntityHorse entityHorse = a2;
                a2.setBreeding(true);
                entityHorse.playSound("mob.chickenplop", 1.0f, (a2.persistenceRequired.nextFloat() - a2.persistenceRequired.nextFloat()) * 0.2f + 1.0f);
                a4 = true;
                entityHorse.applyEntityAttributes();
            }
            if (!a4 && a2.func_110253_bW() && !a2.canWearArmor() && a3.getItem() == Items.oak_door) {
                a2.mountTo(a);
                return true;
            }
            if (a4) {
                if (!a.capabilities.isCreativeMode) {
                    if (--a3.itemDamage == 0) {
                        EntityPlayer entityPlayer = a;
                        entityPlayer.inventory.setInventorySlotContents(entityPlayer.inventory.currentItem, null);
                    }
                }
                return true;
            }
        }
        if (a2.func_110253_bW() && a2.horseJumping == null) {
            if (a3 != null && a3.interactWithEntity(a, a2)) {
                return true;
            }
            a2.openGUI(a);
            return true;
        }
        return super.interact(a);
    }

    /*
     * WARNING - void declaration
     */
    public void setHorseArmorStack(ItemStack itemStack) {
        void a;
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        this.dataWatcher.addObject(22, entityHorse.getHorseArmorIndex((ItemStack)a));
        entityHorse.func_110210_cH();
    }

    public float getGrassEatingAmount(float a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        return entityHorse.rearingAmount + (entityHorse.prevMouthOpenness - a2.rearingAmount) * a;
    }

    public float getRearingAmount(float a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        return entityHorse.jumpPower + (entityHorse.prevRearingAmount - a2.jumpPower) * a;
    }

    public boolean isEatingHaystack() {
        block3: {
            block2: {
                EntityHorse a;
                int a2 = a.getHorseType();
                if (a2 == 3) break block2;
                if (a2 != 4) break block3;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public boolean setTamedBy(EntityPlayer entityPlayer) {
        void a;
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        entityHorse.setOwnerId(a.getUniqueID().toString());
        entityHorse.setChested(true);
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityHorse a2;
        NBTTagCompound nBTTagCompound2 = nBTTagCompound;
        EntityHorse entityHorse = a2;
        super.writeEntityToNBT((NBTTagCompound)a);
        void v2 = a;
        void v3 = a;
        void v4 = a;
        a.setBoolean("EatingHaystack", a2.isChested());
        v4.setBoolean("ChestedHorse", a2.allowLeashing());
        v4.setBoolean("HasReproduced", a2.getHasReproduced());
        v3.setBoolean("Bred", a2.getCanSpawnHere());
        v3.setInteger("Type", a2.getHorseType());
        v2.setInteger("Variant", a2.getHorseArmorIndexSynced());
        v2.setInteger("Temper", a2.getTotalArmorValue());
        nBTTagCompound2.setBoolean("Tame", a2.isMovementBlocked());
        nBTTagCompound2.setString("OwnerUUID", a2.getName());
        if (entityHorse.allowLeashing()) {
            int a3;
            NBTTagList a4 = new NBTTagList();
            int n = a3 = 2;
            while (n < a2.horseChest.getFieldCount()) {
                ItemStack a5 = a2.horseChest.removeStackFromSlot(a3);
                if (a5 != null) {
                    void a6;
                    NBTTagCompound nBTTagCompound3 = new NBTTagCompound();
                    void v6 = a6;
                    v6.setByte("Slot", (byte)a3);
                    a5.writeToNBT((NBTTagCompound)v6);
                    a4.appendTag((NBTBase)a6);
                }
                n = ++a3;
            }
            a.setTag("Items", a4);
        }
        if (a2.horseChest.removeStackFromSlot(1) != null) {
            a.setTag("ArmorItem", a2.horseChest.removeStackFromSlot(1).writeToNBT(new NBTTagCompound()));
        }
        if (a2.horseChest.removeStackFromSlot(0) != null) {
            a.setTag("SaddleItem", a2.horseChest.removeStackFromSlot(0).writeToNBT(new NBTTagCompound()));
        }
    }

    public void setBreeding(boolean a) {
        EntityHorse a2;
        a2.setHorseWatchableBoolean(8, a);
    }

    @Override
    public void fall(float a, float a2) {
        EntityHorse a3;
        if (a3.horseJumping != null && a3.horseJumping instanceof EntityLivingBase && a3.canWearArmor()) {
            float f;
            float f2;
            float f3 = a3.horseJumping.prevDistanceWalkedModified;
            a3.field_110278_bp = (int)f3;
            a3.newPosY = f3;
            EntityHorse entityHorse = a3;
            entityHorse.blockPos = entityHorse.horseJumping.stepHeight * 0.5f;
            entityHorse.fall(entityHorse.field_110278_bp, a3.blockPos);
            int n = entityHorse.field_110278_bp;
            entityHorse.cameraPitch = n;
            entityHorse.FLEEING_SPEED_MODIFIER = n;
            a = ((EntityLivingBase)a3.horseJumping).field_70769_ao * 0.5f;
            a2 = ((EntityLivingBase)a3.horseJumping).landMovementFactor;
            if (f2 <= 0.0f) {
                a2 *= 0.25f;
                a3.jumpRearingCounter = 0;
            }
            if (a3.prevLimbSwingAmount && a3.mouthOpenness == 0.0f && a3.isSterile() && !a3.field_175508_bO) {
                a = 0.0f;
                a2 = 0.0f;
            }
            if (a3.mouthOpenness > 0.0f && !a3.canCarryChest() && a3.prevLimbSwingAmount) {
                EntityHorse entityHorse2 = a3;
                a3.hasReproduced = entityHorse2.getHorseJumpStrength() * (double)a3.mouthOpenness;
                if (entityHorse2.isPotionActive(Potion.heal)) {
                    a3.hasReproduced += (double)((float)(a3.getActivePotionEffect(Potion.heal).getAmplifier() + 1) * 0.1f);
                }
                a3.setScaleForAge(true);
                a3.playerInLove = true;
                if (a2 > 0.0f) {
                    EntityHorse entityHorse3 = a3;
                    float f4 = MathHelper.cos(entityHorse3.field_110278_bp * (float)Math.PI / 180.0f);
                    float a5 = MathHelper.sqrt_float(entityHorse3.field_110278_bp * (float)Math.PI / 180.0f);
                    entityHorse3.dead += (double)(-0.4f * f4 * a3.mouthOpenness);
                    entityHorse3.prevPosX += (double)(0.4f * a5 * a3.mouthOpenness);
                    entityHorse3.playSound("mob.horse.jump", 0.4f, 1.0f);
                }
                a3.mouthOpenness = 0.0f;
            }
            EntityHorse entityHorse4 = a3;
            entityHorse4.livingSoundTime = 1.0f;
            entityHorse4.playerInLove = entityHorse4.getHealth() * 0.1f;
            if (!entityHorse4.worldObj.scheduledUpdatesAreImmediate) {
                EntityHorse entityHorse5 = a3;
                entityHorse5.setAIMoveSpeed((float)entityHorse5.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).getAttributeValue());
                super.fall(a, a2);
            }
            if (a3.prevLimbSwingAmount) {
                a3.mouthOpenness = 0.0f;
                a3.setScaleForAge(false);
            }
            EntityHorse entityHorse6 = a3;
            entityHorse6.rotationYawHead = entityHorse6.experienceValue;
            reference var3_4 = entityHorse6.texturePrefix - a3.posX;
            int a7 = entityHorse6.eatingHaystackCounter - a3.horseTexturesArray;
            reference v9 = var3_4;
            int n2 = a7;
            float a8 = MathHelper.sqrt_double((double)(v9 * v9 + n2 * n2)) * 4.0f;
            if (f > 1.0f) {
                a8 = 1.0f;
            }
            EntityHorse entityHorse7 = a3;
            entityHorse7.experienceValue += (a8 - a3.experienceValue) * 0.4f;
            entityHorse7.hasReproduced += a3.experienceValue;
            return;
        }
        EntityHorse entityHorse = a3;
        entityHorse.livingSoundTime = 0.5f;
        entityHorse.playerInLove = 0.02f;
        super.fall(a, a2);
    }

    @Override
    public boolean isBreedingItem(ItemStack a) {
        return false;
    }

    private void dropItemsInChest(Entity a, AnimalChest a2) {
        EntityHorse a3;
        if (a2 != null && !a3.worldObj.scheduledUpdatesAreImmediate) {
            int a4;
            int n = a4 = 0;
            while (n < a2.getFieldCount()) {
                ItemStack a5 = a2.removeStackFromSlot(a4);
                if (a5 != null) {
                    a3.entityDropItem(a5, 0.0f);
                }
                n = ++a4;
            }
        }
    }

    public boolean isRearing() {
        EntityHorse a;
        if (!a.isEatingHaystack() && super.isAIDisabled()) {
            return true;
        }
        return false;
    }

    private double getModifiedMovementSpeed() {
        EntityHorse a;
        return ((double)0.45f + a.persistenceRequired.nextDouble() * 0.3 + a.persistenceRequired.nextDouble() * 0.3 + a.persistenceRequired.nextDouble() * 0.3) * 0.25;
    }

    public boolean isBreeding() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        ItemStack a;
        Object a2;
        String string;
        void a3;
        EntityHorse a4;
        EntityHorse entityHorse = a4;
        void v1 = a3;
        EntityHorse entityHorse2 = a4;
        void v3 = a3;
        EntityHorse entityHorse3 = a4;
        void v5 = a3;
        super.readEntityFromNBT((NBTTagCompound)v5);
        entityHorse3.setHasReproduced(v5.getBoolean("EatingHaystack"));
        entityHorse3.setHorseSaddled(a3.getBoolean("Bred"));
        a4.setBreeding(v3.getBoolean("ChestedHorse"));
        entityHorse2.setEatingHaystack(v3.getBoolean("HasReproduced"));
        entityHorse2.setHorseType(a3.getInteger("Type"));
        a4.setHorseVariant(v1.getInteger("Variant"));
        entityHorse.setJumpPower(v1.getInteger("Temper"));
        entityHorse.setChested(nBTTagCompound.getBoolean("Tame"));
        String a5 = "";
        if (a3.hasKey("OwnerUUID", 8)) {
            string = a5 = a3.getString("OwnerUUID");
        } else {
            a2 = a3.getString("Owner");
            string = a5 = PreYggdrasilConverter.getStringUUIDFromName((String)a2);
        }
        if (string.length() > 0) {
            a4.setOwnerId(a5);
        }
        if ((a2 = a4.getAttributeMap().getAttributeInstanceByName("Speed")) != null) {
            a4.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(a2.getBaseValue() * 0.25);
        }
        if (a4.allowLeashing()) {
            int a6;
            NBTTagList nBTTagList = a3.getTagList("Items", 10);
            a4.applyEntityAttributes();
            int n = a6 = 0;
            while (n < ((NBTTagList)((Object)a)).getTagType()) {
                NBTTagCompound a7 = ((NBTTagList)((Object)a)).getCompoundTagAt(a6);
                int a8 = a7.getByte("Slot") & 0xFF;
                if (a8 >= 2 && a8 < a4.horseChest.getFieldCount()) {
                    a4.horseChest.setInventorySlotContents(a8, ItemStack.loadItemStackFromNBT(a7));
                }
                n = ++a6;
            }
        }
        if (a3.hasKey("ArmorItem", 10) && (a = ItemStack.loadItemStackFromNBT(a3.getCompoundTag("ArmorItem"))) != null && EntityHorse.isArmorItem(a.getItem())) {
            a4.horseChest.setInventorySlotContents(1, a);
        }
        if (a3.hasKey("SaddleItem", 10)) {
            a = ItemStack.loadItemStackFromNBT(a3.getCompoundTag("SaddleItem"));
            if (a != null && a.getItem() == Items.oak_door) {
                a4.horseChest.setInventorySlotContents(0, a);
            }
        } else if (a3.getBoolean("Saddle")) {
            ItemStack itemStack;
            AnimalChest animalChest = a4.horseChest;
            itemStack.setItem(Items.oak_door);
            animalChest.setInventorySlotContents(0, itemStack);
        }
        a4.onLivingUpdate();
    }

    public boolean getHasReproduced() {
        EntityHorse a;
        return a.horseJumping;
    }

    @Override
    public boolean replaceItemInInventory(int a, ItemStack a2) {
        int a3;
        EntityHorse a4;
        if (a == 499 && a4.prepareChunkForSpawn()) {
            if (a2 == null && a4.allowLeashing()) {
                EntityHorse entityHorse = a4;
                entityHorse.setBreeding(false);
                entityHorse.applyEntityAttributes();
                return true;
            }
            if (a2 != null && a2.getItem() == Item.getItemFromBlock(Blocks.chest) && !a4.allowLeashing()) {
                EntityHorse entityHorse = a4;
                entityHorse.setBreeding(true);
                entityHorse.applyEntityAttributes();
                return true;
            }
        }
        if ((a3 = a - 400) >= 0) {
            if (a3 < 2 && a3 < a4.horseChest.getFieldCount()) {
                if (a3 == 0 && a2 != null && a2.getItem() != Items.oak_door) {
                    return false;
                }
                if (a3 != 1 || (a2 == null || EntityHorse.isArmorItem(a2.getItem())) && a4.isHorseSaddled()) {
                    EntityHorse entityHorse = a4;
                    entityHorse.horseChest.setInventorySlotContents(a3, a2);
                    entityHorse.onLivingUpdate();
                    return true;
                }
                return false;
            }
        }
        int a5 = a - 500 + 2;
        if (a5 >= 2 && a5 < a4.horseChest.getFieldCount()) {
            a4.horseChest.setInventorySlotContents(a5, a2);
            return true;
        }
        return false;
    }

    public int getHorseArmorIndexSynced() {
        EntityHorse a;
        return a.dataWatcher.getWatchableObjectInt(20);
    }

    public EntityHorse getClosestHorse(Entity a, double a2) {
        EntityHorse a3;
        double a4 = Double.MAX_VALUE;
        Entity a5 = null;
        Entity entity = a;
        double d = a2;
        for (Entity a6 : a3.worldObj.getEntitiesInAABBexcluding(entity, entity.getEntityBoundingBox().contract(d, d, d), horseBreedingSelector)) {
            double d2;
            double a7 = a6.getDistanceSq(a.lastTickPosX, a.motionY, a.posZ);
            if (!(d2 < a4)) continue;
            a5 = a6;
            a4 = a7;
        }
        return (EntityHorse)a5;
    }

    public int getTemper() {
        return 100;
    }

    @Override
    public String getHurtSound() {
        EntityHorse a;
        if (a.shouldSetPosAfterLoading()) {
            return a.getEntityString();
        }
        switch (a.getHorseType()) {
            default: {
                return StatCollector.translateToLocal("entity.horse.name");
            }
            case 1: {
                while (false) {
                }
                return StatCollector.translateToLocal("entity.donkey.name");
            }
            case 2: {
                return StatCollector.translateToLocal("entity.mule.name");
            }
            case 3: {
                return StatCollector.translateToLocal("entity.zombiehorse.name");
            }
            case 4: {
                return StatCollector.translateToLocal("entity.skeletonhorse.name");
            }
        }
    }

    @Override
    public float getSoundVolume() {
        return 0.8f;
    }

    public int getTotalArmorValue() {
        EntityHorse a;
        return a.field_110278_bp;
    }

    @Override
    public boolean canBePushed() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.isAdultHorse();
        return super.getCanSpawnHere();
    }

    @Override
    private void onLivingUpdate() {
        EntityHorse a;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            EntityHorse entityHorse = a;
            entityHorse.setEating(entityHorse.horseChest.removeStackFromSlot(0) != null);
            if (a.isHorseSaddled()) {
                EntityHorse entityHorse2 = a;
                entityHorse2.setHorseArmorStack(entityHorse2.horseChest.removeStackFromSlot(1));
            }
        }
    }

    public void setChested(boolean a) {
        EntityHorse a2;
        a2.setHorseWatchableBoolean(2, a);
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntityHorse a2;
        if (a == 7) {
            a2.setRearing(true);
            return;
        }
        if (a == 6) {
            a2.setRearing(false);
            return;
        }
        super.handleStatusUpdate(a);
    }

    private void setHorseWatchableBoolean(int a, boolean a2) {
        EntityHorse a3;
        int a4 = a3.dataWatcher.getWatchableObjectInt(16);
        if (a2) {
            a3.dataWatcher.addObject(16, a4 | a);
            return;
        }
        a3.dataWatcher.addObject(16, a4 & ~a);
    }

    public int getChestSize() {
        EntityHorse a;
        return armorValues[a.getMaxTemper()];
    }

    @Override
    public void onUpdate() {
        EntityHorse a;
        if (!a.worldObj.scheduledUpdatesAreImmediate && a.allowLeashing()) {
            a.dropItem(Item.getItemFromBlock(Blocks.chest), 1);
            a.setBreeding(false);
        }
    }

    public void setHasReproduced(boolean a) {
        EntityHorse a2;
        a2.setHorseJumping(a);
    }

    public boolean prepareChunkForSpawn() {
        block3: {
            block2: {
                EntityHorse a;
                int a2 = a.getHorseType();
                if (a2 == 2) break block2;
                if (a2 != 1) break block3;
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(16);
    }

    public float getModifiedMaxHealth() {
        EntityHorse a;
        return a.openMouthCounter;
    }

    @Override
    public int getMaxSpawnedInChunk() {
        return 400;
    }

    public int increaseTemper(int n) {
        EntityHorse a;
        EntityHorse entityHorse = a;
        int a2 = MathHelper.clamp_int(this.getTotalArmorValue() + n, 0, entityHorse.getTemper());
        entityHorse.setJumpPower(a2);
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public void openHorseMouth() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        super.entityInit();
        if (entityHorse.rearingAmount > 0.0f) {
            void a2;
            EntityHorse entityHorse2 = a;
            float f = MathHelper.cos(entityHorse2.cameraPitch * (float)Math.PI / 180.0f);
            float a3 = MathHelper.sqrt_float(entityHorse2.cameraPitch * (float)Math.PI / 180.0f);
            float a4 = 0.7f * a.rearingAmount;
            EntityHorse entityHorse3 = a;
            float a5 = 0.15f * entityHorse3.rearingAmount;
            entityHorse3.horseJumping.setPosition((double)(a.texturePrefix + (double)(a4 * a2)), a.prevHeadLean + a.getMountedYOffset() + a.horseJumping.getYOffset() + (double)a5, a.eatingHaystackCounter - (double)(a4 * a3));
            if (entityHorse2.horseJumping instanceof EntityLivingBase) {
                ((EntityLivingBase)a.horseJumping).cameraPitch = a.cameraPitch;
            }
        }
    }

    public int getMaxTemper() {
        EntityHorse a;
        return a.dataWatcher.getWatchableObjectInt(22);
    }

    @Override
    public Item getDropItem() {
        EntityHorse a;
        boolean a2 = a.persistenceRequired.nextInt(4) == 0;
        int a3 = a.getHorseType();
        if (a3 == 4) {
            return Items.boat;
        }
        if (a3 == 3) {
            if (a2) {
                return null;
            }
            return Items.chicken;
        }
        return Items.nether_star;
    }

    public void setJumpPower(int a) {
        a.field_110278_bp = a;
    }

    @Override
    public String getLivingSound() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.makeHorseRear();
        if (entityHorse.persistenceRequired.nextInt(3) == 0) {
            a.dropChests();
        }
        int a2 = a.getHorseType();
        if (a2 == 3) {
            return "mob.horse.zombie.hit";
        }
        if (a2 == 4) {
            return "mob.horse.skeleton.hit";
        }
        if (a2 != 1) {
            if (a2 != 2) {
                return "mob.horse.hit";
            }
        }
        return "mob.horse.donkey.hit";
    }

    public boolean isHorseSaddled() {
        EntityHorse a;
        if (a.getHorseType() == 0) {
            return true;
        }
        return false;
    }

    private void makeHorseRear() {
        EntityHorse a;
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            a.eatingHaystackCounter = 1;
            a.setHorseWatchableBoolean(128, true);
        }
    }

    public void makeHorseRearWithSound() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.dropItemsInChest(entityHorse, entityHorse.horseChest);
        entityHorse.onUpdate();
    }

    public boolean func_110239_cn() {
        EntityHorse a;
        if (a.getHorseType() == 0 || a.getMaxTemper() > 0) {
            return true;
        }
        return false;
    }

    public boolean func_175507_cI() {
        EntityHorse a;
        if (a.horseJumping == null) {
            return true;
        }
        return false;
    }

    public void dropChestItems() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.dropChests();
        String a2 = entityHorse.getAngrySoundName();
        if (a2 != null) {
            EntityHorse entityHorse2 = a;
            entityHorse2.playSound(a2, a.getSoundVolume(), entityHorse2.getMaxHealth());
        }
    }

    @Override
    private int getTalkInterval() {
        block3: {
            block2: {
                EntityHorse a;
                EntityHorse entityHorse = a;
                int a2 = entityHorse.getHorseType();
                if (!entityHorse.allowLeashing()) break block2;
                if (a2 == 1) break block3;
                if (a2 == 2) break block3;
            }
            return 2;
        }
        return 17;
    }

    public boolean canWearArmor() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(4);
    }

    public float getMouthOpennessAngle(float a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        return entityHorse.headLean + (entityHorse.prevHeadLean - a2.headLean) * a;
    }

    public boolean canCarryChest() {
        EntityHorse a;
        return a.field_110294_bI;
    }

    public void setHorseSaddled(boolean a) {
        EntityHorse a2;
        a2.setHorseWatchableBoolean(16, a);
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityHorse a3;
        Entity a4 = a.getSourceOfDamage();
        if (a3.horseJumping != null && a3.horseJumping.equals(a4)) {
            return false;
        }
        return super.attackEntityFrom(a, a2);
    }

    @Override
    private float getEyeHeight() {
        EntityHorse a;
        return 15.0f + (float)a.persistenceRequired.nextInt(8) + (float)a.persistenceRequired.nextInt(9);
    }

    @Override
    public boolean isMovementBlocked() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(2);
    }

    public boolean isUndead() {
        EntityHorse a;
        if (!a.isChild()) {
            return true;
        }
        return false;
    }

    private int getHorseArmorIndex(ItemStack a) {
        if (a == null) {
            return 0;
        }
        Item a2 = a.getItem();
        if (a2 == Items.melon) {
            return 1;
        }
        if (a2 == Items.feather) {
            return 2;
        }
        if (a2 == Items.fermented_spider_eye) {
            return 3;
        }
        return 0;
    }

    public void setOwnerId(String a) {
        EntityHorse a2;
        a2.dataWatcher.addObject(21, a);
    }

    public void mountTo(EntityPlayer a) {
        EntityHorse a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && (a2.horseJumping == null || a2.horseJumping == a) && a2.isMovementBlocked()) {
            EntityHorse entityHorse = a2;
            a2.horseChest.setCustomName(entityHorse.getHurtSound());
            a.displayGUIHorse(entityHorse, a2.horseChest);
        }
    }

    @Override
    public void setEating(boolean a) {
        EntityHorse a2;
        a2.setHorseWatchableBoolean(4, a);
    }

    @Override
    private void updateRiderPosition() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.makeHorseRear();
        if (!entityHorse.isSprinting()) {
            a.worldObj.playSoundAtEntity(a, "eating", 1.0f, 1.0f + (a.persistenceRequired.nextFloat() - a.persistenceRequired.nextFloat()) * 0.2f);
        }
    }

    private boolean getHorseWatchableBoolean(int a) {
        EntityHorse a2;
        if ((a2.dataWatcher.getWatchableObjectInt(16) & a) != 0) {
            return true;
        }
        return false;
    }

    public boolean isSterile() {
        EntityHorse a;
        return a.getHorseWatchableBoolean(64);
    }

    public String getAngrySoundName() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.makeHorseRear();
        entityHorse.dropChests();
        int a2 = entityHorse.getHorseType();
        if (a2 != 3) {
            if (a2 != 4) {
                if (a2 != 1) {
                    if (a2 != 2) {
                        return "mob.horse.angry";
                    }
                }
                return "mob.horse.donkey.angry";
            }
        }
        return null;
    }

    public boolean canMate() {
        EntityHorse a;
        if (a.horseJumping != null && a.canWearArmor()) {
            return true;
        }
        if (a.isChested() || a.isSterile()) {
            return true;
        }
        return false;
    }

    @Override
    public void moveEntityWithHeading(float a, float a2) {
        int a3;
        EntityHorse a4;
        if (a > 1.0f) {
            a4.playSound("mob.horse.land", 0.4f, 1.0f);
        }
        if ((a3 = MathHelper.ceiling_float_int((a * 0.5f - 3.0f) * a2)) > 0) {
            Block a5;
            EntityHorse entityHorse = a4;
            entityHorse.attackEntityFrom(DamageSource.lava, a3);
            if (entityHorse.horseJumping != null) {
                a4.horseJumping.attackEntityFrom(DamageSource.lava, a3);
            }
            if ((a5 = a4.worldObj.getBlockState(new BlockPos((double)a4.texturePrefix, a4.prevHeadLean - 0.2 - (double)a4.newPosY, (double)a4.eatingHaystackCounter)).getBlock()).getMaterial() != Material.clay && !a4.isSprinting()) {
                Block$SoundType a6 = a5.soundTypeCloth;
                a4.worldObj.playSoundAtEntity(a4, a6.getPlaceSound(), a6.getVolume() * 0.5f, a6.getFrequency() * 0.75f);
            }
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

    public String getHorseTexture() {
        EntityHorse a;
        EntityHorse entityHorse = a;
        entityHorse.makeHorseRear();
        int a2 = entityHorse.getHorseType();
        if (a2 == 3) {
            return "mob.horse.zombie.death";
        }
        if (a2 == 4) {
            return "mob.horse.skeleton.death";
        }
        if (a2 != 1) {
            if (a2 != 2) {
                return "mob.horse.death";
            }
        }
        return "mob.horse.donkey.death";
    }

    @Override
    public void onInventoryChanged(InventoryBasic a) {
        EntityHorse a2;
        EntityHorse entityHorse = a2;
        int a3 = entityHorse.getMaxTemper();
        boolean a4 = entityHorse.canWearArmor();
        entityHorse.onLivingUpdate();
        if (entityHorse.armorValues > 20) {
            boolean bl;
            if (a3 == 0 && a3 != a2.getMaxTemper()) {
                bl = a4;
                a2.playSound("mob.horse.armor", 0.5f, 1.0f);
            } else {
                if (a3 != a2.getMaxTemper()) {
                    a2.playSound("mob.horse.armor", 0.5f, 1.0f);
                }
                bl = a4;
            }
            if (!bl && a2.canWearArmor()) {
                a2.playSound("mob.horse.leather", 0.5f, 1.0f);
            }
        }
    }

    public void setEatingHaystack(boolean a) {
        a.horseJumping = a;
    }

    public void setRearing(boolean a) {
        int a2;
        EnumParticleTypes a3 = a ? EnumParticleTypes.SPELL : EnumParticleTypes.SLIME;
        int n = a2 = 0;
        while (true) {
            EntityHorse a4;
            if (n >= 7) break;
            EntityHorse entityHorse = a4;
            double a5 = entityHorse.persistenceRequired.nextGaussian() * 0.02;
            double a6 = entityHorse.persistenceRequired.nextGaussian() * 0.02;
            double a7 = entityHorse.persistenceRequired.nextGaussian() * 0.02;
            entityHorse.worldObj.spawnParticle(a3, (double)(a4.texturePrefix + (double)(a4.persistenceRequired.nextFloat() * a4.senses * 2.0f) - (double)a4.senses), (double)(a4.prevHeadLean + 0.5 + (double)(a4.persistenceRequired.nextFloat() * a4.openMouthCounter)), (double)(a4.eatingHaystackCounter + (double)(a4.persistenceRequired.nextFloat() * a4.senses * 2.0f) - (double)a4.senses), a5, a6, a7, new int[0]);
            n = ++a2;
        }
    }

    public void spawnHorseParticles(boolean a) {
        EntityHorse a2;
        if (a) {
            EntityHorse entityHorse = a2;
            entityHorse.setScale(entityHorse.getHorseSize());
            return;
        }
        a2.setScale(1.0f);
    }

    @Override
    public boolean isOnLadder() {
        EntityHorse a;
        return a.hasReproduced;
    }
}

