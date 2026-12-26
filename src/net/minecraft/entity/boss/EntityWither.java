/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.entity.boss;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.IRangedAttackMob;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIArrowAttack;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.boss.EntityWither$1;
import net.minecraft.entity.boss.IBossDisplayData;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.AchievementList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityWither
extends EntityMob
implements IBossDisplayData,
IRangedAttackMob {
    private float[] field_82220_d;
    private int[] field_82223_h;
    private float[] field_82221_e;
    private int[] field_82224_i;
    private float[] field_82217_f;
    private static final Predicate attackEntitySelector;
    private float[] field_82218_g;
    private int blockBreakCounter;

    @Override
    public void dropFewItems(boolean a, int a2) {
        EntityWither a3;
        EntityItem a4 = a3.dropItem(Items.wooden_sword, 1);
        if (a4 != null) {
            a4.<clinit>();
        }
        if (!a3.worldObj.scheduledUpdatesAreImmediate) {
            Iterator iterator;
            Iterator iterator2 = iterator = a3.worldObj.getEntitiesWithinAABB(EntityPlayer.class, a3.getEntityBoundingBox().offset(50.0, 100.0, 50.0)).iterator();
            while (iterator2.hasNext()) {
                ((EntityPlayer)iterator.next()).triggerAchievement(AchievementList.potion);
                iterator2 = iterator;
            }
        }
    }

    @Override
    public void entityInit() {
        a.deathTime = 0;
    }

    private double func_82214_u(int a) {
        EntityWither a2;
        if (a <= 0) {
            return a2.limbSwingAmount;
        }
        EntityWither entityWither = a2;
        float a3 = MathHelper.cos((entityWither.cameraPitch + (float)(180 * (a - 1))) / 180.0f * (float)Math.PI);
        return entityWither.limbSwingAmount + (double)a3 * 1.3;
    }

    @Override
    public void onLivingUpdate() {
        int a;
        int a2;
        double a3;
        double a4;
        double a5;
        EntityWither a6;
        EntityWither entityWither = a6;
        entityWither.jumpMovementFactor *= (double)0.6f;
        if (!entityWither.worldObj.scheduledUpdatesAreImmediate) {
            if (a6.getWatchedTargetId(0) > 0) {
                Entity a7 = a6.worldObj.getEntityByID(a6.getWatchedTargetId(0));
                if (a7 != null) {
                    double d;
                    if (a6.entityLivingToAttack < a7.motionY || !a6.isArmored() && a6.entityLivingToAttack < a7.motionY + 5.0) {
                        if (a6.jumpMovementFactor < 0.0) {
                            a6.jumpMovementFactor = 0.0;
                        }
                        a6.jumpMovementFactor += (0.5 - a6.jumpMovementFactor) * (double)0.6f;
                    }
                    Entity entity = a7;
                    double a8 = entity.lastTickPosX - a6.bodyHelper;
                    a5 = entity.posZ - a6.limbSwingAmount;
                    double d2 = a8;
                    double d3 = a5;
                    a4 = d2 * d2 + d3 * d3;
                    if (d > 9.0) {
                        a3 = MathHelper.sqrt_double(a4);
                        EntityWither entityWither2 = a6;
                        entityWither2.dead += (a8 / a3 * 0.5 - a6.dead) * (double)0.6f;
                        entityWither2.prevPosX += (a5 / a3 * 0.5 - a6.prevPosX) * (double)0.6f;
                    }
                }
            }
        }
        if (a6.dead * a6.dead + a6.prevPosX * a6.prevPosX > (double)0.05f) {
            a6.prevDistanceWalkedModified = (float)MathHelper.abs_max(a6.prevPosX, a6.dead) * 57.295776f - 90.0f;
        }
        super.applyEntityAttributes();
        int n = a2 = 0;
        while (true) {
            if (n >= 2) break;
            EntityWither entityWither3 = a6;
            a6.field_82217_f[a2] = entityWither3.field_82221_e[a2];
            int n2 = a2++;
            entityWither3.field_82220_d[n2] = a6.field_82218_g[n2];
            n = a2;
        }
        int n3 = a2 = 0;
        while (true) {
            if (n3 >= 2) break;
            int a9 = a6.getWatchedTargetId(a2 + 1);
            Entity a10 = null;
            if (a9 > 0) {
                a10 = a6.worldObj.getEntityByID(a9);
            }
            if (a10 != null) {
                EntityWither entityWither4 = a6;
                EntityWither entityWither5 = a6;
                a5 = entityWither5.func_82213_w(a2 + 1);
                a4 = entityWither5.func_82208_v(a2 + 1);
                a3 = entityWither4.func_82214_u(a2 + 1);
                Entity entity = a10;
                double a11 = entity.lastTickPosX - a5;
                double a12 = entity.motionY + (double)a10.getEyeHeight() - a4;
                double a13 = a10.posZ - a3;
                double d = a11;
                double d4 = a13;
                double a14 = MathHelper.sqrt_double(d * d + d4 * d4);
                float a15 = (float)(MathHelper.abs_max(a13, a11) * 180.0 / Math.PI) - 90.0f;
                float a16 = (float)(-(MathHelper.abs_max(a12, a14) * 180.0 / Math.PI));
                EntityWither entityWither6 = a6;
                int n4 = a2;
                entityWither4.field_82218_g[n4] = entityWither6.func_82204_b(entityWither6.field_82218_g[n4], a16, 40.0f);
                EntityWither entityWither7 = a6;
                int n5 = a2;
                entityWither4.field_82221_e[n5] = entityWither7.func_82204_b(entityWither7.field_82221_e[n5], a15, 10.0f);
            } else {
                EntityWither entityWither8 = a6;
                int n6 = a2;
                a6.field_82221_e[n6] = entityWither8.func_82204_b(entityWither8.field_82221_e[n6], a6.cameraPitch, 10.0f);
            }
            n3 = ++a2;
        }
        a2 = a6.isArmored() ? '\u0001' : '\u0000';
        int n7 = a = 0;
        while (true) {
            if (n7 >= 3) break;
            EntityWither entityWither9 = a6;
            double a17 = entityWither9.func_82213_w(a);
            double a18 = entityWither9.func_82208_v(a);
            double a19 = entityWither9.func_82214_u(a);
            entityWither9.worldObj.spawnParticle(EnumParticleTypes.SLIME, a17 + a6.persistenceRequired.nextGaussian() * (double)0.3f, a18 + a6.persistenceRequired.nextGaussian() * (double)0.3f, a19 + a6.persistenceRequired.nextGaussian() * (double)0.3f, 0.0, 0.0, 0.0, new int[0]);
            if (a2 != 0) {
                if (a6.worldObj.rand.nextInt(4) == 0) {
                    a6.worldObj.spawnParticle(EnumParticleTypes.SPELL_INSTANT, a17 + a6.persistenceRequired.nextGaussian() * (double)0.3f, a18 + a6.persistenceRequired.nextGaussian() * (double)0.3f, a19 + a6.persistenceRequired.nextGaussian() * (double)0.3f, (double)0.7f, (double)0.7f, 0.5, new int[0]);
                }
            }
            n7 = ++a;
        }
        if (a6.getTotalArmorValue() > 0) {
            int n8 = a = 0;
            while (true) {
                if (n8 >= 3) break;
                a6.worldObj.spawnParticle(EnumParticleTypes.SPELL_INSTANT, a6.bodyHelper + a6.persistenceRequired.nextGaussian() * 1.0, a6.entityLivingToAttack + (double)(a6.persistenceRequired.nextFloat() * 3.3f), a6.limbSwingAmount + a6.persistenceRequired.nextGaussian() * 1.0, (double)0.7f, (double)0.7f, (double)0.9f, new int[0]);
                n8 = ++a;
            }
        }
    }

    private void launchWitherSkullToCoords(int a, double a2, double a3, double a4, boolean a5) {
        EntityWither a6;
        a6.worldObj.playAuxSFXAtEntity(null, 1014, new BlockPos(a6), 0);
        EntityWither entityWither = a6;
        double a7 = entityWither.func_82213_w(a);
        double a8 = entityWither.func_82208_v(a);
        double a9 = entityWither.func_82214_u(a);
        double a10 = a2 - a7;
        double a11 = a3 - a8;
        double a12 = a4 - a9;
        EntityWitherSkull a13 = new EntityWitherSkull(a6.worldObj, a6, a10, a11, a12);
        if (a5) {
            a13.setInvulnerable(true);
        }
        EntityWitherSkull entityWitherSkull = a13;
        entityWitherSkull.motionY = a8;
        entityWitherSkull.lastTickPosX = a7;
        a13.posZ = a9;
        a6.worldObj.spawnEntityInWorld(a13);
    }

    public float func_82207_a(int a) {
        EntityWither a2;
        return a2.field_82218_g[a];
    }

    public float func_82210_r(int a) {
        EntityWither a2;
        return a2.field_82221_e[a];
    }

    @Override
    public String getLivingSound() {
        return "mob.wither.idle";
    }

    public void updateAITasks() {
        EntityWither a;
        EntityWither entityWither = a;
        super.onUpdate();
        entityWither.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(300.0);
        entityWither.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.6f);
        entityWither.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(40.0);
    }

    public int getWatchedTargetId(int a) {
        EntityWither a2;
        return a2.dataWatcher.getWatchableObjectInt(17 + a);
    }

    @Override
    public EnumCreatureAttribute getCreatureAttribute() {
        return EnumCreatureAttribute.ARTHROPOD;
    }

    @Override
    public int getBrightnessForRender(float a) {
        return 0xF000F0;
    }

    public void updateWatchedTargetId(int a, int a2) {
        EntityWither a3;
        a3.dataWatcher.addObject(17 + a, a2);
    }

    public void setInvulTime(int a) {
        EntityWither a2;
        a2.dataWatcher.addObject(20, a);
    }

    public boolean isArmored() {
        EntityWither a;
        if (a.getMaxHealth() <= a.getHealth() / 2.0f) {
            return true;
        }
        return false;
    }

    public int getTotalArmorValue() {
        EntityWither a;
        return a.dataWatcher.getWatchableObjectInt(20);
    }

    private double func_82208_v(int a) {
        EntityWither a2;
        if (a <= 0) {
            return a2.entityLivingToAttack + 3.0;
        }
        return a2.entityLivingToAttack + 2.2;
    }

    private float func_82204_b(float a, float a2, float a3) {
        float f;
        float a4 = MathHelper.sin(a2 - a);
        if (f > a3) {
            a4 = a3;
        }
        if (a4 < -a3) {
            a4 = -a3;
        }
        return a + a4;
    }

    @Override
    public void mountEntity(Entity a) {
        a.arrowHitTimer = null;
    }

    public static void func_82206_m() {
        attackEntitySelector = new EntityWither$1();
    }

    @Override
    public void fall(float a, float a2) {
    }

    @Override
    public String getHurtSound() {
        return "mob.wither.hurt";
    }

    @Override
    public void setInWeb() {
    }

    @Override
    public void despawnEntity() {
        EntityWither a;
        EntityWither entityWither = a;
        super.spawnExplosionParticle();
        entityWither.dataWatcher.updateObject(17, new Integer(0));
        entityWither.dataWatcher.updateObject(18, new Integer(0));
        entityWither.dataWatcher.updateObject(19, new Integer(0));
        entityWither.dataWatcher.updateObject(20, new Integer(0));
    }

    @Override
    public void attackEntityWithRangedAttack(EntityLivingBase a, float a2) {
        EntityWither a3;
        a3.launchWitherSkullToEntity(0, a);
    }

    public static boolean func_181033_a(Block a) {
        if (a != Blocks.wooden_button && a != Blocks.activator_rail && a != Blocks.brewing_stand && a != Blocks.glass_pane && a != Blocks.cake) {
            return true;
        }
        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityWither a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        if (a != DamageSource.anvil && !(a.getSourceOfDamage() instanceof EntityWither)) {
            int a4;
            Entity a5;
            if (a3.getTotalArmorValue() > 0 && a != DamageSource.inWall) {
                return false;
            }
            if (a3.isArmored() && (a5 = a.getEntity()) instanceof EntityArrow) {
                return false;
            }
            a5 = a.getSourceOfDamage();
            if (a5 != null && !(a5 instanceof EntityPlayer) && a5 instanceof EntityLivingBase && ((EntityLivingBase)a5).getCreatureAttribute() == a3.getCreatureAttribute()) {
                return false;
            }
            if (a3.blockBreakCounter <= 0) {
                a3.blockBreakCounter = 20;
            }
            int n = a4 = 0;
            while (n < a3.field_82224_i.length) {
                int n2 = a4++;
                a3.field_82224_i[n2] = a3.field_82224_i[n2] + 3;
                n = a4;
            }
            return super.attackEntityFrom(a, a2);
        }
        return false;
    }

    @Override
    public void applyEntityAttributes() {
        EntityWither a;
        if (a.getTotalArmorValue() > 0) {
            int a2 = a.getTotalArmorValue() - 1;
            if (a2 <= 0) {
                EntityWither entityWither = a;
                EntityWither entityWither2 = a;
                entityWither.worldObj.newExplosion(entityWither2, entityWither.bodyHelper, entityWither2.entityLivingToAttack + (double)a.getEyeHeight(), a.limbSwingAmount, 7.0f, false, a.worldObj.getGameRules().getBoolean("mobGriefing"));
                a.worldObj.playBroadcastSound(1013, new BlockPos(a), 0);
            }
            EntityWither entityWither = a;
            entityWither.setInvulTime(a2);
            if (entityWither.chunkCoordY % 10 == 0) {
                a.damageArmor(10.0f);
                return;
            }
        } else {
            EntityWither entityWither;
            int a3;
            int a4;
            super.entityInit();
            int n = a4 = 1;
            while (true) {
                if (n >= 3) break;
                EntityWither entityWither3 = a;
                if (entityWither3.chunkCoordY >= entityWither3.field_82223_h[a4 - 1]) {
                    Object a5;
                    EntityWither entityWither4 = a;
                    a.field_82223_h[a4 - 1] = entityWither4.chunkCoordY + 10 + a.persistenceRequired.nextInt(10);
                    if (entityWither4.worldObj.getDifficulty() == EnumDifficulty.EASY || a.worldObj.getDifficulty() == EnumDifficulty.HARD) {
                        a3 = a4 - 1;
                        EntityWither entityWither5 = a;
                        int a6 = entityWither5.field_82224_i[a4 - 1];
                        entityWither5.field_82224_i[a3] = a.field_82224_i[a4 - 1] + 1;
                        if (a6 > 15) {
                            float a7 = 10.0f;
                            float a8 = 5.0f;
                            EntityWither entityWither6 = a;
                            EntityWither entityWither7 = a;
                            double a9 = MathHelper.getRandomDoubleInRange(entityWither6.persistenceRequired, entityWither7.bodyHelper - (double)a7, a.bodyHelper + (double)a7);
                            double a10 = MathHelper.getRandomDoubleInRange(entityWither6.persistenceRequired, a.entityLivingToAttack - (double)a8, a.entityLivingToAttack + (double)a8);
                            double a11 = MathHelper.getRandomDoubleInRange(entityWither7.persistenceRequired, a.limbSwingAmount - (double)a7, a.limbSwingAmount + (double)a7);
                            entityWither6.launchWitherSkullToCoords(a4 + 1, a9, a10, a11, true);
                            entityWither6.field_82224_i[a4 - 1] = 0;
                        }
                    }
                    if ((a3 = a.getWatchedTargetId(a4)) > 0) {
                        a5 = a.worldObj.getEntityByID(a3);
                        if (a5 != null && ((Entity)a5).doesEntityNotTriggerPressurePlate() && a.getDistanceSqToEntity((Entity)a5) <= 900.0 && a.method1993((Entity)a5)) {
                            if (a5 instanceof EntityPlayer && ((EntityPlayer)a5).capabilities.allowFlying) {
                                a.updateWatchedTargetId(a4, 0);
                            } else {
                                a.launchWitherSkullToEntity(a4 + 1, (EntityLivingBase)a5);
                                EntityWither entityWither8 = a;
                                a.field_82223_h[a4 - 1] = entityWither8.chunkCoordY + 40 + a.persistenceRequired.nextInt(20);
                                entityWither8.field_82224_i[a4 - 1] = 0;
                            }
                        } else {
                            a.updateWatchedTargetId(a4, 0);
                        }
                    } else {
                        int a12;
                        a5 = a.worldObj.getEntitiesWithinAABB(EntityLivingBase.class, a.getEntityBoundingBox().offset(20.0, 8.0, 20.0), Predicates.and((Predicate)attackEntitySelector, (Predicate)EntitySelectors.NOT_SPECTATING));
                        int n2 = a12 = 0;
                        while (true) {
                            if (n2 >= 10 || a5.isEmpty()) break;
                            Object object = a5;
                            EntityLivingBase a13 = (EntityLivingBase)object.get(a.persistenceRequired.nextInt(object.size()));
                            if (a13 != a && a13.isPlayerSleeping() && a.method1993(a13)) {
                                if (a13 instanceof EntityPlayer) {
                                    if (((EntityPlayer)a13).capabilities.allowFlying) break;
                                    a.updateWatchedTargetId(a4, a13.getPortalCooldown());
                                    break;
                                }
                                a.updateWatchedTargetId(a4, a13.getPortalCooldown());
                                break;
                            }
                            a5.remove(a13);
                            n2 = ++a12;
                        }
                    }
                }
                n = ++a4;
            }
            EntityWither entityWither9 = a;
            if (a.getAttackTarget() != null) {
                entityWither9.updateWatchedTargetId(0, a.getAttackTarget().getPortalCooldown());
                entityWither = a;
            } else {
                entityWither9.updateWatchedTargetId(0, 0);
                entityWither = a;
            }
            if (entityWither.blockBreakCounter > 0) {
                EntityWither entityWither10 = a;
                --entityWither10.blockBreakCounter;
                if (entityWither10.blockBreakCounter == 0 && a.worldObj.getGameRules().getBoolean("mobGriefing")) {
                    int a14;
                    EntityWither entityWither11 = a;
                    a4 = MathHelper.floor_double(entityWither11.entityLivingToAttack);
                    a3 = MathHelper.floor_double(entityWither11.bodyHelper);
                    int a15 = MathHelper.floor_double(entityWither11.limbSwingAmount);
                    boolean a16 = false;
                    int n3 = a14 = -1;
                    while (true) {
                        int a17;
                        if (n3 > 1) break;
                        int n4 = a17 = -1;
                        while (true) {
                            int a18;
                            if (n4 > 1) break;
                            int n5 = a18 = 0;
                            while (true) {
                                if (n5 > 3) break;
                                int a19 = a3 + a14;
                                int a20 = a4 + a18;
                                int a21 = a15 + a17;
                                BlockPos a22 = new BlockPos(a19, a20, a21);
                                Block a23 = a.worldObj.getBlockState(a22).getBlock();
                                if (a23.getMaterial() != Material.clay && EntityWither.func_181033_a(a23)) {
                                    a16 = a.worldObj.destroyBlock(a22, true) || a16;
                                }
                                n5 = ++a18;
                            }
                            n4 = ++a17;
                        }
                        n3 = ++a14;
                    }
                    if (a16) {
                        a.worldObj.playAuxSFXAtEntity(null, 1012, new BlockPos(a), 0);
                    }
                }
            }
            if (a.chunkCoordY % 20 == 0) {
                a.damageArmor(1.0f);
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

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityWither a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)v0);
        v0.setInteger("Invul", a.getTotalArmorValue());
    }

    private double func_82213_w(int a) {
        EntityWither a2;
        if (a <= 0) {
            return a2.bodyHelper;
        }
        EntityWither entityWither = a2;
        float a3 = MathHelper.sqrt_float((entityWither.cameraPitch + (float)(180 * (a - 1))) / 180.0f * (float)Math.PI);
        return entityWither.bodyHelper + (double)a3 * 1.3;
    }

    public int getInvulTime() {
        return 4;
    }

    /*
     * WARNING - void declaration
     */
    public EntityWither(World world) {
        void a;
        EntityWither a2;
        EntityWither entityWither = a2;
        EntityWither entityWither2 = a2;
        EntityWither entityWither3 = a2;
        super((World)a);
        entityWither3.field_82218_g = new float[2];
        entityWither3.field_82221_e = new float[2];
        entityWither2.field_82220_d = new float[2];
        entityWither2.field_82217_f = new float[2];
        a2.field_82223_h = new int[2];
        a2.field_82224_i = new int[2];
        a2.setAbsorptionAmount(a2.getHealth());
        entityWither.setAngles(0.9f, 3.5f);
        entityWither.activePotionsMap = true;
        ((PathNavigateGround)entityWither.getNavigator()).setAvoidsWater(true);
        EntityWither entityWither4 = a2;
        entityWither4.maximumHomeDistance.addTask(0, new EntityAISwimming(a2));
        entityWither4.maximumHomeDistance.addTask(2, new EntityAIArrowAttack(a2, 1.0, 40, 20.0f));
        entityWither4.maximumHomeDistance.addTask(5, new EntityAIWander(a2, 1.0));
        entityWither4.maximumHomeDistance.addTask(6, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityWither4.maximumHomeDistance.addTask(7, new EntityAILookIdle(a2));
        entityWither4.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
        a2.tasks.addTask(2, new EntityAINearestAttackableTarget(a2, EntityLiving.class, 0, false, false, attackEntitySelector));
        a2.livingSoundTime = 50;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityWither a2;
        EntityWither entityWither = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        entityWither.setInvulTime(nBTTagCompound.getInteger("Invul"));
    }

    @Override
    public void addPotionEffect(PotionEffect a) {
    }

    @Override
    public String getDeathSound() {
        return "mob.wither.death";
    }

    private void launchWitherSkullToEntity(int a, EntityLivingBase a2) {
        EntityWither a3;
        a3.launchWitherSkullToCoords(a, a2.movedDistance, (double)(a2.entityLivingToAttack + (double)a2.getEyeHeight() * 0.5), a2.limbSwingAmount, a == 0 && a3.persistenceRequired.nextFloat() < 0.001f);
    }
}

