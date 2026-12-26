/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.monster;

import java.util.UUID;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttribute;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.monster.EntityPigZombie$AIHurtByAggressor;
import net.minecraft.entity.monster.EntityPigZombie$AITargetAggressor;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.DamageSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.world.World;

public class EntityPigZombie
extends EntityZombie {
    private int angerLevel;
    private static final AttributeModifier ATTACK_SPEED_BOOST_MODIFIER;
    private int randomSoundDelay;
    private static final UUID ATTACK_SPEED_BOOST_MODIFIER_UUID;
    private UUID angerTargetUUID;

    /*
     * WARNING - void declaration
     */
    public EntityPigZombie(World world) {
        super((World)a);
        void a;
        EntityPigZombie a2;
        a2.activePotionsMap = true;
    }

    @Override
    public void applyEntityAI() {
        EntityPigZombie a;
        EntityPigZombie entityPigZombie = a;
        super.convertToVillager();
        entityPigZombie.getEntityAttribute((IAttribute)((Object)ATTACK_SPEED_BOOST_MODIFIER)).setBaseValue(0.0);
        entityPigZombie.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.23f);
        entityPigZombie.getEntityAttribute(SharedMonsterAttributes.movementSpeed).setBaseValue(5.0);
    }

    @Override
    public void applyEntityAttributes() {
        EntityPigZombie a;
        a.dropItem(Items.record_13, 1);
    }

    @Override
    public String getLivingSound() {
        return "mob.zombiepig.zpig";
    }

    @Override
    public boolean interact(EntityPlayer a) {
        return false;
    }

    @Override
    public boolean getCanSpawnHere() {
        EntityPigZombie a;
        if (a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox(), a)) {
            EntityPigZombie entityPigZombie = a;
            if (a.worldObj.getEntitiesWithinAABBExcludingEntity(entityPigZombie, entityPigZombie.getEntityBoundingBox()).isEmpty() && !a.worldObj.checkNoEntityCollision(a.getEntityBoundingBox())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public String getHurtSound() {
        return "mob.zombiepig.zpighurt";
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntityPigZombie a4;
        int a5 = a4.persistenceRequired.nextInt(2 + a2);
        int n = a3 = 0;
        while (n < a5) {
            a4.dropItem(Items.chicken, 1);
            n = ++a3;
        }
        a5 = a4.persistenceRequired.nextInt(2 + a2);
        int n2 = a3 = 0;
        while (n2 < a5) {
            a4.dropItem(Items.cooked_porkchop, 1);
            n2 = ++a3;
        }
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityPigZombie a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        Entity a4 = a.getSourceOfDamage();
        if (a4 instanceof EntityPlayer) {
            a3.becomeAngryAt(a4);
        }
        return super.attackEntityFrom(a, a2);
    }

    public static void access$000(EntityPigZombie a, Entity a2) {
        a.becomeAngryAt(a2);
    }

    @Override
    public String getDeathSound() {
        return "mob.zombiepig.zpigdeath";
    }

    @Override
    public void setRevengeTarget(EntityLivingBase a) {
        EntityPigZombie a2;
        EntityLivingBase entityLivingBase = a;
        super.setRevengeTarget(entityLivingBase);
        if (entityLivingBase != null) {
            a2.angerTargetUUID = a.getUniqueID();
        }
    }

    @Override
    public void setEquipmentBasedOnDifficulty(DifficultyInstance a) {
        EntityPigZombie a2;
        ItemStack itemStack;
        itemStack.setItem(Items.glowstone_dust);
        a2.setCurrentItemOrArmor(0, itemStack);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntityPigZombie a2;
        EntityPigZombie entityPigZombie = a2;
        super.readEntityFromNBT((NBTTagCompound)a);
        nBTTagCompound.setShort("Anger", (short)a2.randomSoundDelay);
        if (entityPigZombie.angerTargetUUID != null) {
            a.setString("HurtBy", a2.angerTargetUUID.toString());
            return;
        }
        a.setString("HurtBy", "");
    }

    public IAnimals method1923(DifficultyInstance a, IAnimals a2) {
        EntityPigZombie a3;
        IAnimals iAnimals = a2;
        super.method2626(a, iAnimals);
        a3.setChild(false);
        return iAnimals;
    }

    /*
     * WARNING - void declaration
     */
    private void becomeAngryAt(Entity entity) {
        EntityPigZombie a;
        EntityPigZombie entityPigZombie = a;
        EntityPigZombie entityPigZombie2 = a;
        entityPigZombie.randomSoundDelay = 400 + entityPigZombie2.persistenceRequired.nextInt(400);
        entityPigZombie.angerLevel = entityPigZombie2.persistenceRequired.nextInt(40);
        if (entity instanceof EntityLivingBase) {
            void a2;
            a.setRevengeTarget((EntityLivingBase)a2);
        }
    }

    public static void onUpdate() {
        ATTACK_SPEED_BOOST_MODIFIER_UUID = UUID.fromString("49455A49-7EC5-45BA-B886-3B90B23A1718");
        ATTACK_SPEED_BOOST_MODIFIER = new AttributeModifier(ATTACK_SPEED_BOOST_MODIFIER_UUID, "Attacking speed boost", 0.05, 0).setSaved(false);
    }

    public void updateAITasks() {
        EntityPigZombie entityPigZombie;
        EntityPigZombie a;
        EntityPigZombie entityPigZombie2 = a;
        IAttributeInstance a2 = entityPigZombie2.getEntityAttribute(SharedMonsterAttributes.knockbackResistance);
        if (entityPigZombie2.isAngry()) {
            if (!a.canDespawn() && !a2.hasModifier(ATTACK_SPEED_BOOST_MODIFIER)) {
                a2.removeModifier(ATTACK_SPEED_BOOST_MODIFIER);
            }
            EntityPigZombie entityPigZombie3 = a;
            entityPigZombie = entityPigZombie3;
            --entityPigZombie3.randomSoundDelay;
        } else {
            if (a2.hasModifier(ATTACK_SPEED_BOOST_MODIFIER)) {
                a2.applyModifier(ATTACK_SPEED_BOOST_MODIFIER);
            }
            entityPigZombie = a;
        }
        if (entityPigZombie.angerLevel > 0) {
            if (--a.angerLevel == 0) {
                EntityPigZombie entityPigZombie4 = a;
                entityPigZombie4.playSound("mob.zombiepig.zpigangry", a.getRotationYawHead() * 2.0f, ((entityPigZombie4.persistenceRequired.nextFloat() - a.persistenceRequired.nextFloat()) * 0.2f + 1.0f) * 1.8f);
            }
        }
        if (a.randomSoundDelay > 0 && a.angerTargetUUID != null && a.func_94060_bK() == null) {
            EntityPigZombie entityPigZombie5 = a;
            EntityPlayer a3 = entityPigZombie5.worldObj.getPlayerEntityByUUID(a.angerTargetUUID);
            entityPigZombie5.setRevengeTarget(a3);
            a.attackingPlayer = a3;
            entityPigZombie5.newPosRotationIncrements = entityPigZombie5.getArrowCountInEntity();
        }
        super.entityInit();
    }

    @Override
    public boolean isNotColliding() {
        EntityPigZombie a;
        if (a.worldObj.getDifficulty() != EnumDifficulty.PEACEFUL) {
            return true;
        }
        return false;
    }

    @Override
    public void addRandomDrop() {
        EntityPigZombie a;
        EntityPigZombie entityPigZombie = a;
        entityPigZombie.tasks.addTask(1, new EntityPigZombie$AIHurtByAggressor(a));
        entityPigZombie.tasks.addTask(2, new EntityPigZombie$AITargetAggressor(a));
    }

    public boolean isAngry() {
        EntityPigZombie a;
        if (a.randomSoundDelay > 0) {
            return true;
        }
        return false;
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
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        EntityPigZombie a;
        void a2;
        void v0 = a2;
        super.writeEntityToNBT((NBTTagCompound)a2);
        a.randomSoundDelay = v0.getShort("Anger");
        String a3 = v0.getString("HurtBy");
        if (a3.length() > 0) {
            a.angerTargetUUID = UUID.fromString(a3);
            EntityPigZombie entityPigZombie = a;
            EntityPlayer a4 = a.worldObj.getPlayerEntityByUUID(entityPigZombie.angerTargetUUID);
            entityPigZombie.setRevengeTarget(a4);
            if (a4 != null) {
                a.attackingPlayer = a4;
                a.newPosRotationIncrements = a.getArrowCountInEntity();
            }
        }
    }
}

