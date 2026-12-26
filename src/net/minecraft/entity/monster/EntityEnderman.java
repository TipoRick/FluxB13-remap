/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 */
package net.minecraft.entity.monster;

import com.google.common.collect.Sets;
import java.util.Set;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIAttackOnCollide;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.monster.EntityEnderman$1;
import net.minecraft.entity.monster.EntityEnderman$AIFindPlayer;
import net.minecraft.entity.monster.EntityEnderman$AIPlaceBlock;
import net.minecraft.entity.monster.EntityEnderman$AITakeBlock;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EntityDamageSource;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MovementInput;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class EntityEnderman
extends EntityMob {
    private static final UUID attackingSpeedBoostModifierUUID;
    private static final Set carriableBlocks;
    private static final AttributeModifier attackingSpeedBoostModifier;
    private boolean isAggressive;

    @Override
    public String getLivingSound() {
        return MovementInput.method163("\fi\u0003(\u0004h\u0005c\u0013k\u0004hOb\u0004g\u0015n");
    }

    @Override
    public String getHurtSound() {
        EntityEnderman a;
        if (a.isScreaming()) {
            return "mob.endermen.scream";
        }
        return MovementInput.method163("k\u000edOc\u000fb\u0004t\fc\u000f(\bb\rc");
    }

    @Override
    public void applyEntityAttributes() {
        EntityEnderman a;
        EntityEnderman entityEnderman = a;
        super.spawnExplosionParticle();
        entityEnderman.dataWatcher.updateObject(16, new Short(0));
        entityEnderman.dataWatcher.updateObject(17, new Byte(0));
        entityEnderman.dataWatcher.updateObject(18, new Byte(0));
    }

    public static Set access$300() {
        return carriableBlocks;
    }

    @Override
    public String getDeathSound() {
        return "mob.endermen.hit";
    }

    public EntityEnderman(World a) {
        EntityEnderman a2;
        EntityEnderman entityEnderman = a2;
        EntityEnderman entityEnderman2 = a2;
        super(a);
        entityEnderman2.setAngles(0.6f, 2.9f);
        entityEnderman.livingSoundTime = 1.0f;
        entityEnderman2.maximumHomeDistance.addTask(0, new EntityAISwimming(a2));
        entityEnderman.maximumHomeDistance.addTask(2, new EntityAIAttackOnCollide(a2, 1.0, false));
        entityEnderman.maximumHomeDistance.addTask(7, new EntityAIWander(a2, 1.0));
        entityEnderman.maximumHomeDistance.addTask(8, new EntityAIWatchClosest(a2, EntityPlayer.class, 8.0f));
        entityEnderman.maximumHomeDistance.addTask(8, new EntityAILookIdle(a2));
        entityEnderman.maximumHomeDistance.addTask(10, new EntityEnderman$AIPlaceBlock(a2));
        entityEnderman.maximumHomeDistance.addTask(11, new EntityEnderman$AITakeBlock(a2));
        entityEnderman.tasks.addTask(1, new EntityAIHurtByTarget((EntityCreature)a2, false, new Class[0]));
        EntityEnderman entityEnderman3 = a2;
        entityEnderman3.tasks.addTask(2, new EntityEnderman$AIFindPlayer(a2));
        entityEnderman3.tasks.addTask(3, new EntityAINearestAttackableTarget(a2, EntityEndermite.class, 10, true, false, new EntityEnderman$1(a2)));
    }

    @Override
    public float getEyeHeight() {
        return 2.55f;
    }

    /*
     * WARNING - void declaration
     */
    public boolean teleportRandomly() {
        void a;
        EntityEnderman a2;
        EntityEnderman entityEnderman = a2;
        double d = entityEnderman.bodyHelper + (a2.persistenceRequired.nextDouble() - 0.5) * 64.0;
        EntityEnderman entityEnderman2 = a2;
        double a3 = entityEnderman.entityLivingToAttack + (double)(entityEnderman2.persistenceRequired.nextInt(64) - 32);
        double a4 = entityEnderman2.limbSwingAmount + (a2.persistenceRequired.nextDouble() - 0.5) * 64.0;
        return entityEnderman.teleportTo((double)a, a3, a4);
    }

    @Override
    public void entityInit() {
        EntityEnderman a;
        EntityEnderman entityEnderman = a;
        super.onUpdate();
        entityEnderman.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(40.0);
        entityEnderman.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.3f);
        entityEnderman.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(7.0);
        entityEnderman.getEntityAttribute(SharedMonsterAttributes.maxHealth).setBaseValue(64.0);
    }

    @Override
    public Item getDropItem() {
        return Items.wooden_pickaxe;
    }

    public IBlockState getHeldBlockState() {
        EntityEnderman a;
        return Block.getStateFromMeta(a.dataWatcher.getWatchableObjectShort(16) & 0xFFFF);
    }

    public static void onLivingUpdate() {
        attackingSpeedBoostModifierUUID = UUID.fromString(MovementInput.method163("Q4QCQB'DL>VG$+U0T5L?T3W+Y5P6P6$4X7 6"));
        attackingSpeedBoostModifier = new AttributeModifier(attackingSpeedBoostModifierUUID, "Attacking speed boost", 0.15f, 0).setSaved(false);
        carriableBlocks = Sets.newIdentityHashSet();
        carriableBlocks.add(Blocks.grass);
        carriableBlocks.add(Blocks.hardened_clay);
        carriableBlocks.add(Blocks.sand);
        carriableBlocks.add(Blocks.carpet);
        carriableBlocks.add(Blocks.yellow_flower);
        carriableBlocks.add(Blocks.red_flower);
        carriableBlocks.add(Blocks.red_mushroom);
        carriableBlocks.add(Blocks.brown_mushroom);
        carriableBlocks.add(Blocks.air);
        carriableBlocks.add(Blocks.cactus);
        carriableBlocks.add(Blocks.flower_pot);
        carriableBlocks.add(Blocks.sandstone);
        carriableBlocks.add(Blocks.redstone_ore);
        carriableBlocks.add(Blocks.mycelium);
    }

    /*
     * WARNING - void declaration
     */
    public boolean teleportTo(double a, double a2, double a3) {
        int a4;
        int a5;
        EntityEnderman a6;
        EntityEnderman entityEnderman = a6;
        double a7 = entityEnderman.bodyHelper;
        double a8 = entityEnderman.entityLivingToAttack;
        double a9 = entityEnderman.limbSwingAmount;
        entityEnderman.bodyHelper = a;
        entityEnderman.entityLivingToAttack = a2;
        entityEnderman.limbSwingAmount = a3;
        boolean a10 = false;
        BlockPos a11 = new BlockPos(a6.bodyHelper, a6.entityLivingToAttack, a6.limbSwingAmount);
        if (entityEnderman.worldObj.isWater(a11)) {
            a5 = 0;
            while (a5 == 0 && a11.getX() > 0) {
                BlockPos a12 = a11.up();
                Block a13 = a6.worldObj.getBlockState(a12).getBlock();
                if (a13.getMaterial().isLiquid()) {
                    a5 = 1;
                    continue;
                }
                a6.entityLivingToAttack -= 1.0;
                a11 = a12;
            }
            if (a5 != 0) {
                EntityEnderman entityEnderman2 = a6;
                EntityEnderman entityEnderman3 = a6;
                super.setVelocity(entityEnderman2.bodyHelper, entityEnderman3.entityLivingToAttack, a6.limbSwingAmount);
                EntityEnderman entityEnderman4 = a6;
                if (entityEnderman2.worldObj.getEntitiesWithinAABBExcludingEntity(entityEnderman4, entityEnderman4.getEntityBoundingBox()).isEmpty() && !a6.worldObj.checkNoEntityCollision(a6.getEntityBoundingBox())) {
                    a10 = true;
                }
            }
        }
        if (!a10) {
            a6.setPosition(a7, a8, a9);
            return false;
        }
        a5 = 128;
        int n = a4 = 0;
        while (n < a5) {
            void a14;
            void a15;
            void a16;
            double a17 = (double)a4 / ((double)a5 - 1.0);
            EntityEnderman entityEnderman5 = a6;
            float a18 = (entityEnderman5.persistenceRequired.nextFloat() - 0.5f) * 0.2f;
            float a19 = (entityEnderman5.persistenceRequired.nextFloat() - 0.5f) * 0.2f;
            float f = (entityEnderman5.persistenceRequired.nextFloat() - 0.5f) * 0.2f;
            double d = a7;
            double d2 = d + (a6.bodyHelper - d) * a17 + (a6.persistenceRequired.nextDouble() - 0.5) * (double)a6.senses * 2.0;
            double d3 = a8;
            double d4 = d3 + (a6.entityLivingToAttack - d3) * a17 + a6.persistenceRequired.nextDouble() * (double)a6.width;
            double d5 = a9;
            double a20 = d5 + (a6.limbSwingAmount - d5) * a17 + (a6.persistenceRequired.nextDouble() - 0.5) * (double)a6.senses * 2.0;
            entityEnderman5.worldObj.spawnParticle(EnumParticleTypes.FIREWORKS_SPARK, (double)a16, (double)a15, a20, (double)a18, (double)a19, (double)a14, new int[0]);
            n = ++a4;
        }
        a6.worldObj.playSoundEffect(a7, a8, a9, MovementInput.method163("k\u000edOc\u000fb\u0004t\fc\u000f(\u0011i\u0013r\u0000j"), 1.0f, 1.0f);
        a6.playSound("mob.endermen.portal", 1.0f, 1.0f);
        return true;
    }

    public void setHeldBlockState(IBlockState a) {
        EntityEnderman a2;
        a2.dataWatcher.addObject(16, (short)(Block.getMetaFromState(a) & 0xFFFF));
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean attackEntityFrom(DamageSource a, float a) {
        block9: {
            if (a.isEntityInvulnerable(a)) {
                return false;
            }
            if (a.getSourceOfDamage() != null && a.getSourceOfDamage() instanceof EntityEndermite) break block9;
            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                a.setScreaming(true);
            }
            if (!(a instanceof EntityDamageSource) || !(a.getSourceOfDamage() instanceof EntityPlayer)) ** GOTO lbl18
            if (a.getSourceOfDamage() instanceof EntityPlayerMP && ((EntityPlayerMP)a.getSourceOfDamage()).theItemInWorldManager.survivalOrAdventure()) {
                v0 = a;
                a.setScreaming(false);
            } else {
                a.isAggressive = true;
lbl18:
                // 2 sources

                v0 = a;
            }
            if (v0 instanceof EntityDamageSourceIndirect) {
                a.isAggressive = 0;
                v1 = a = 0;
                while (true) {
                    if (v1 >= 64) break;
                    if (a.teleportRandomly()) {
                        return true;
                    }
                    v1 = ++a;
                }
                return false;
            }
        }
        a = super.attackEntityFrom(a, a);
        if (a.isDifficultyScaled()) {
            if (a.persistenceRequired.nextInt(10) != 0) {
                a.teleportRandomly();
            }
        }
        return a;
    }

    public static boolean access$100(EntityEnderman a, EntityPlayer a2) {
        return a.shouldAttackPlayer(a2);
    }

    /*
     * WARNING - void declaration
     */
    public boolean teleportToEntity(Entity a) {
        void a2;
        EntityEnderman a3;
        Vec3 a4 = new Vec3(a3.bodyHelper - a.lastTickPosX, a3.getEntityBoundingBox().minZ + (double)(a3.width / 2.0f) - a.motionY + (double)a.getEyeHeight(), a3.limbSwingAmount - a.posZ);
        a4 = a4.normalize();
        double a5 = 16.0;
        EntityEnderman entityEnderman = a3;
        double d = entityEnderman.bodyHelper + (a3.persistenceRequired.nextDouble() - 0.5) * 8.0 - a4.zCoord * a5;
        EntityEnderman entityEnderman2 = a3;
        double a6 = entityEnderman.entityLivingToAttack + (double)(entityEnderman2.persistenceRequired.nextInt(16) - 8) - a4.yCoord * a5;
        double a7 = entityEnderman2.limbSwingAmount + (a3.persistenceRequired.nextDouble() - 0.5) * 8.0 - a4.xCoord * a5;
        return entityEnderman.teleportTo((double)a2, a6, a7);
    }

    private boolean shouldAttackPlayer(EntityPlayer a) {
        EntityEnderman a2;
        ItemStack a3 = a.inventory.armorInventory[3];
        if (a3 != null && a3.getItem() == Item.getItemFromBlock(Blocks.sandstone)) {
            return false;
        }
        Vec3 a4 = a.getLook(1.0f).normalize();
        Vec3 a5 = new Vec3(a2.bodyHelper - a.movedDistance, a2.getEntityBoundingBox().minZ + (double)(a2.width / 2.0f) - (a.renderOffsetY + (double)a.getAbsorptionAmount()), a2.limbSwingAmount - a.limbSwingAmount);
        double a6 = a5.lengthVector();
        if (a4.squareDistanceTo(a5 = a5.normalize()) > 1.0 - 0.025 / a6) {
            return a.method1993(a2);
        }
        return false;
    }

    public boolean isScreaming() {
        EntityEnderman a;
        if (a.dataWatcher.getWatchableObjectByte(18) > 0) {
            return true;
        }
        return false;
    }

    public void setScreaming(boolean a) {
        EntityEnderman a2;
        a2.dataWatcher.addObject(18, (byte)(a ? 1 : 0));
    }

    public static AttributeModifier access$000() {
        return attackingSpeedBoostModifier;
    }

    public void updateAITasks() {
        EntityEnderman a;
        if (a.isBurning()) {
            a.attackEntityFrom(DamageSource.anvil, 1.0f);
        }
        if (a.isScreaming() && !a.isAggressive) {
            if (a.persistenceRequired.nextInt(100) == 0) {
                a.setScreaming(false);
            }
        }
        if (a.worldObj.isDaytime()) {
            float f;
            float a2 = a.getBrightness(1.0f);
            if (f > 0.5f && a.worldObj.canBlockFreezeWater(new BlockPos(a)) && a.persistenceRequired.nextFloat() * 30.0f < (a2 - 0.4f) * 2.0f) {
                a.setAttackTarget(null);
                EntityEnderman entityEnderman = a;
                entityEnderman.setScreaming(false);
                entityEnderman.isAggressive = false;
                entityEnderman.teleportRandomly();
            }
        }
        super.entityInit();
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
    public void writeEntityToNBT(NBTTagCompound a) {
        void a2;
        EntityEnderman a3;
        EntityEnderman entityEnderman = a3;
        super.writeEntityToNBT(a);
        IBlockState iBlockState = entityEnderman.getHeldBlockState();
        NBTTagCompound nBTTagCompound = a;
        nBTTagCompound.setShort(MovementInput.method163("e\u0000t\u0013o\u0004b"), (short)Block.getIdFromBlock(a2.getBlock()));
        nBTTagCompound.setShort("carriedData", (short)a2.getBlock().getStateId((IBlockState)a2));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityEnderman entityEnderman;
        IBlockState a;
        EntityEnderman a2;
        void a3;
        void v0 = a3;
        super.readEntityFromNBT((NBTTagCompound)v0);
        if (v0.hasKey(MovementInput.method163("e\u0000t\u0013o\u0004b"), 8)) {
            a = Block.getBlockFromName(a3.getString("carried")).getStateById(a3.getShort(MovementInput.method163("e\u0000t\u0013o\u0004b%g\u0015g")) & 0xFFFF);
            entityEnderman = a2;
        } else {
            a = Block.getBlockById(a3.getShort("carried")).getStateById(a3.getShort(MovementInput.method163("e\u0000t\u0013o\u0004b%g\u0015g")) & 0xFFFF);
            entityEnderman = a2;
        }
        entityEnderman.setHeldBlockState(a);
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        EntityEnderman a3;
        Item a4 = a3.getDropItem();
        if (a4 != null) {
            int a5;
            int a6 = a3.persistenceRequired.nextInt(2 + a2);
            int n = a5 = 0;
            while (n < a6) {
                a3.dropItem(a4, 1);
                n = ++a5;
            }
        }
    }

    public static boolean access$202(EntityEnderman a, boolean a2) {
        a.isAggressive = a2;
        return a.isAggressive;
    }
}

