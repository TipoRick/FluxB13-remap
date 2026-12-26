/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.Rotations;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public class EntityArmorStand
extends EntityLivingBase {
    private Rotations DEFAULT_HEAD_ROTATION;
    private long punchCooldown;
    private static final Rotations DEFAULT_BODY_ROTATION;
    private Rotations DEFAULT_LEFTARM_ROTATION;
    private boolean canInteract;
    private final ItemStack[] contents;
    private static final Rotations DEFAULT_RIGHTARM_ROTATION;
    private int disabledSlots;
    private Rotations DEFAULT_LEFTLEG_ROTATION;
    private boolean field_181028_bj;
    private Rotations DEFAULT_RIGHTLEG_ROTATION;
    private Rotations headRotation;
    private static final Rotations bodyRotation;
    private static final Rotations leftArmRotation;
    private static final Rotations rightArmRotation;
    private Rotations leftLegRotation;
    private static final Rotations rightLegRotation;

    @Override
    public void collideWithEntity(Entity a) {
    }

    private void func_181550_a(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(10);
        if (a) {
            a3 = (byte)(a3 | 1);
            entityArmorStand = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFFE);
            entityArmorStand = a2;
        }
        entityArmorStand.dataWatcher.addObject(10, a3);
    }

    @Override
    private void entityInit() {
        ItemStack itemStack;
        EntityArmorStand a;
        EntityArmorStand entityArmorStand = a;
        World world = entityArmorStand.worldObj;
        BlockPos blockPos = new BlockPos(a);
        itemStack.setItem(Items.armor_stand);
        Block.spawnAsEntity(world, blockPos, itemStack);
        entityArmorStand.dropBlock();
    }

    /*
     * WARNING - void declaration
     */
    public EntityArmorStand(World world) {
        super((World)a);
        void a;
        EntityArmorStand a2;
        a2.contents = new ItemStack[5];
        EntityArmorStand entityArmorStand = a2;
        EntityArmorStand entityArmorStand2 = a2;
        entityArmorStand2.DEFAULT_RIGHTLEG_ROTATION = DEFAULT_RIGHTARM_ROTATION;
        entityArmorStand2.DEFAULT_LEFTLEG_ROTATION = DEFAULT_BODY_ROTATION;
        entityArmorStand2.DEFAULT_LEFTARM_ROTATION = leftArmRotation;
        entityArmorStand2.DEFAULT_HEAD_ROTATION = rightArmRotation;
        a2.leftLegRotation = bodyRotation;
        a2.headRotation = rightLegRotation;
        a2.setEating(true);
        entityArmorStand.DEFAULT_RIGHTARM_ROTATION = (Rotations)entityArmorStand.canBeCollidedWith();
        entityArmorStand.setAngles(0.5f, 1.975f);
    }

    @Override
    private void writeEntityToNBT(NBTTagCompound a) {
        NBTTagCompound nBTTagCompound;
        NBTTagCompound nBTTagCompound2;
        NBTTagCompound nBTTagCompound3;
        NBTTagCompound nBTTagCompound4;
        EntityArmorStand a2;
        NBTTagCompound nBTTagCompound5;
        NBTTagList a3 = a.getTagList("Head", 5);
        if (a3.getTagType() > 0) {
            nBTTagCompound5 = a;
            a2.setRightArmRotation(new Rotations(a3));
        } else {
            a2.setRightArmRotation(DEFAULT_RIGHTARM_ROTATION);
            nBTTagCompound5 = a;
        }
        NBTTagList a4 = nBTTagCompound5.getTagList("Body", 5);
        if (a4.getTagType() > 0) {
            nBTTagCompound4 = a;
            a2.setLeftLegRotation(new Rotations(a4));
        } else {
            a2.setLeftLegRotation(DEFAULT_BODY_ROTATION);
            nBTTagCompound4 = a;
        }
        NBTTagList a5 = nBTTagCompound4.getTagList("LeftArm", 5);
        EntityArmorStand entityArmorStand = a2;
        if (a5.getTagType() > 0) {
            EntityArmorStand entityArmorStand2 = a2;
            entityArmorStand.setLeftArmRotation(new Rotations(a5));
            nBTTagCompound3 = a;
        } else {
            entityArmorStand.setLeftArmRotation(leftArmRotation);
            nBTTagCompound3 = a;
        }
        NBTTagList a6 = nBTTagCompound3.getTagList("RightArm", 5);
        EntityArmorStand entityArmorStand3 = a2;
        if (a6.getTagType() > 0) {
            EntityArmorStand entityArmorStand4 = a2;
            entityArmorStand3.setBodyRotation(new Rotations(a6));
            nBTTagCompound2 = a;
        } else {
            entityArmorStand3.setBodyRotation(rightArmRotation);
            nBTTagCompound2 = a;
        }
        NBTTagList a7 = nBTTagCompound2.getTagList("LeftLeg", 5);
        EntityArmorStand entityArmorStand5 = a2;
        if (a7.getTagType() > 0) {
            EntityArmorStand entityArmorStand6 = a2;
            entityArmorStand5.setRightLegRotation(new Rotations(a7));
            nBTTagCompound = a;
        } else {
            entityArmorStand5.setRightLegRotation(bodyRotation);
            nBTTagCompound = a;
        }
        NBTTagList a8 = nBTTagCompound.getTagList("RightLeg", 5);
        EntityArmorStand entityArmorStand7 = a2;
        if (a8.getTagType() > 0) {
            EntityArmorStand entityArmorStand8 = a2;
            entityArmorStand7.setHeadRotation(new Rotations(a8));
            return;
        }
        entityArmorStand7.setHeadRotation(rightLegRotation);
    }

    public void setHeadRotation(Rotations a) {
        EntityArmorStand a2;
        a2.headRotation = a;
        a2.dataWatcher.addObject(16, a);
    }

    @Override
    public boolean isServerWorld() {
        EntityArmorStand a;
        if (super.isOnLadder() && !a.func_181026_s()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void setInvisible(boolean bl) {
        EntityArmorStand a;
        void a2;
        a.canInteract = a2;
        super.setSneaking(bl);
    }

    @Override
    public float func_110146_f(float f, float f2) {
        EntityArmorStand a;
        EntityArmorStand entityArmorStand = a;
        entityArmorStand.onGroundSpeedFactor = entityArmorStand.newPosY;
        entityArmorStand.cameraPitch = entityArmorStand.prevDistanceWalkedModified;
        return 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound nBTTagCompound) {
        NBTBase a;
        EntityArmorStand a2;
        void a3;
        void v0 = a3;
        super.writeEntityToNBT((NBTTagCompound)v0);
        if (v0.hasKey("Equipment", 9)) {
            int a4;
            a = a3.getTagList("Equipment", 10);
            int n = a4 = 0;
            while (n < a2.contents.length) {
                int n2 = a4++;
                a2.contents[n2] = ItemStack.loadItemStackFromNBT(a.getCompoundTagAt(n2));
                n = a4;
            }
        }
        EntityArmorStand entityArmorStand = a2;
        void v4 = a3;
        void v5 = a3;
        a2.setInvisible(a3.getBoolean("Invisible"));
        a2.func_181550_a(v5.getBoolean("Small"));
        a2.setShowArms(v5.getBoolean("ShowArms"));
        a2.disabledSlots = a3.getInteger("DisabledSlots");
        a2.func_181027_m(v4.getBoolean("NoGravity"));
        entityArmorStand.setNoGravity(v4.getBoolean("NoBasePlate"));
        entityArmorStand.setNoBasePlate(a3.getBoolean("Marker"));
        a2.field_181028_bj = !a2.func_181026_s();
        a2.DEFAULT_RIGHTARM_ROTATION = (Rotations)a2.canBeCollidedWith();
        a = a3.getCompoundTag("Pose");
        a2.writeEntityToNBT((NBTTagCompound)a);
    }

    public Rotations getHeadRotation() {
        EntityArmorStand a;
        return a.DEFAULT_RIGHTLEG_ROTATION;
    }

    @Override
    public ItemStack getHeldItem() {
        EntityArmorStand a;
        return a.contents[0];
    }

    @Override
    public float getEyeHeight() {
        EntityArmorStand a;
        if (a.isImmuneToExplosions()) {
            return a.width * 0.5f;
        }
        return a.width * 0.9f;
    }

    @Override
    private void collideWithNearbyEntities() {
        EntityArmorStand a;
        if (a.worldObj instanceof WorldServer) {
            int[] nArray = new int[1];
            nArray[0] = Block.getMetaFromState(Blocks.dark_oak_fence.getDefaultState());
            ((WorldServer)a.worldObj).spawnParticle(EnumParticleTypes.ITEM_TAKE, a.movedDistance, a.entityLivingToAttack + (double)a.width / 1.5, a.limbSwingAmount, 10, (double)(a.canInteract / 4.0f), (double)(a.width / 4.0f), (double)(a.canInteract / 4.0f), 0.05, nArray);
        }
    }

    public Rotations getBodyRotation() {
        EntityArmorStand a;
        return a.DEFAULT_LEFTARM_ROTATION;
    }

    @Override
    public boolean canBePushed() {
        EntityArmorStand a;
        return a.isInvisible();
    }

    public void setBodyRotation(Rotations a) {
        EntityArmorStand a2;
        a2.DEFAULT_HEAD_ROTATION = a;
        a2.dataWatcher.addObject(14, a);
    }

    public void setLeftArmRotation(Rotations a) {
        EntityArmorStand a2;
        a2.DEFAULT_LEFTARM_ROTATION = a;
        a2.dataWatcher.addObject(13, a);
    }

    public Rotations getLeftArmRotation() {
        EntityArmorStand a;
        return a.DEFAULT_LEFTLEG_ROTATION;
    }

    public void writePoseToNBT(NBTTagCompound a) {
        int a2;
        EntityArmorStand a3;
        super.readEntityFromNBT(a);
        NBTTagList a4 = new NBTTagList();
        int n = a2 = 0;
        while (n < a3.contents.length) {
            NBTTagCompound a5 = new NBTTagCompound();
            if (a3.contents[a2] != null) {
                a3.contents[a2].writeToNBT(a5);
            }
            a4.appendTag(a5);
            n = ++a2;
        }
        a.setTag("Equipment", a4);
        if (a3.handleWaterMovement() && (a3.getEntityString() == null || a3.getEntityString().length() == 0)) {
            a.setBoolean("CustomNameVisible", a3.handleWaterMovement());
        }
        NBTTagCompound nBTTagCompound = a;
        NBTTagCompound nBTTagCompound2 = a;
        a.setBoolean("Invisible", a3.isInvisible());
        nBTTagCompound2.setBoolean("Small", a3.hasNoGravity());
        nBTTagCompound2.setBoolean("ShowArms", a3.isSmall());
        nBTTagCompound.setInteger("DisabledSlots", a3.disabledSlots);
        nBTTagCompound.setBoolean("NoGravity", a3.canBeCollidedWith());
        a.setBoolean("NoBasePlate", a3.hasNoBasePlate());
        if (a3.func_181026_s()) {
            a.setBoolean("Marker", a3.func_181026_s());
        }
        a.setTag("Pose", a3.readPoseFromNBT());
    }

    public void setRightArmRotation(Rotations a) {
        EntityArmorStand a2;
        a2.DEFAULT_RIGHTLEG_ROTATION = a;
        a2.dataWatcher.addObject(11, a);
    }

    @Override
    public boolean isChild() {
        EntityArmorStand a;
        if (super.canBePushed() && !a.canBeCollidedWith()) {
            return true;
        }
        return false;
    }

    public void playParticles() {
        EntityArmorStand a;
        EntityArmorStand entityArmorStand = a;
        super.onUpdate();
        entityArmorStand.dataWatcher.updateObject(10, (byte)0);
        entityArmorStand.dataWatcher.updateObject(11, DEFAULT_RIGHTARM_ROTATION);
        entityArmorStand.dataWatcher.updateObject(12, DEFAULT_BODY_ROTATION);
        entityArmorStand.dataWatcher.updateObject(13, leftArmRotation);
        entityArmorStand.dataWatcher.updateObject(14, rightArmRotation);
        entityArmorStand.dataWatcher.updateObject(15, bodyRotation);
        entityArmorStand.dataWatcher.updateObject(16, rightLegRotation);
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityArmorStand a3;
        if (a3.worldObj.scheduledUpdatesAreImmediate) {
            return false;
        }
        if (DamageSource.inWall.equals(a)) {
            a3.preparePlayerToSpawn();
            return false;
        }
        if (!(a3.isEntityInvulnerable(a) || a3.canInteract || a3.func_181026_s())) {
            if (a.canHarmInCreative()) {
                EntityArmorStand entityArmorStand = a3;
                entityArmorStand.dropBlock();
                entityArmorStand.preparePlayerToSpawn();
                return false;
            }
            if (DamageSource.generic.equals(a)) {
                EntityArmorStand entityArmorStand = a3;
                if (!a3.getAlwaysRenderNameTag()) {
                    entityArmorStand.travelToDimension(5);
                } else {
                    entityArmorStand.damageArmorStand(0.15f);
                }
                return false;
            }
            if (DamageSource.onFire.equals(a) && a3.getSoundPitch() > 0.5f) {
                a3.damageArmorStand(4.0f);
                return false;
            }
            boolean a4 = "arrow".equals(a.getDamageType());
            if (!"player".equals(a.getDamageType()) && !a4) {
                return false;
            }
            if (a.getEntity() instanceof EntityArrow) {
                a.getEntity().preparePlayerToSpawn();
            }
            if (a.getSourceOfDamage() instanceof EntityPlayer && !((EntityPlayer)a.getSourceOfDamage()).capabilities.allowEdit) {
                return false;
            }
            if (a.isExplosion()) {
                EntityArmorStand entityArmorStand = a3;
                entityArmorStand.collideWithNearbyEntities();
                entityArmorStand.preparePlayerToSpawn();
                return false;
            }
            long a5 = a3.worldObj.getTotalWorldTime();
            if (a5 - a3.punchCooldown > 5L && !a4) {
                a3.punchCooldown = a5;
            } else {
                EntityArmorStand entityArmorStand = a3;
                entityArmorStand.entityInit();
                entityArmorStand.collideWithNearbyEntities();
                entityArmorStand.preparePlayerToSpawn();
            }
            return false;
        }
        return false;
    }

    public Rotations getRightArmRotation() {
        EntityArmorStand a;
        return a.leftLegRotation;
    }

    @Override
    public ItemStack getEquipmentInSlot(int a) {
        EntityArmorStand a2;
        return a2.contents[a];
    }

    @Override
    public void setCurrentItemOrArmor(int a, ItemStack a2) {
        a.contents[a] = a2;
    }

    public void setLeftLegRotation(Rotations a) {
        EntityArmorStand a2;
        a2.DEFAULT_LEFTLEG_ROTATION = a;
        a2.dataWatcher.addObject(12, a);
    }

    @Override
    public boolean isImmuneToExplosions() {
        EntityArmorStand a;
        return a.hasNoGravity();
    }

    private void dropBlock() {
        EntityArmorStand a;
        int a2;
        int n = a2 = 0;
        while (n < a.contents.length) {
            if (a.contents[a2] != null && a.contents[a2].itemDamage > 0) {
                if (a.contents[a2] != null) {
                    Block.spawnAsEntity(a.worldObj, new BlockPos(a).east(), a.contents[a2]);
                }
                a.contents[a2] = null;
            }
            n = ++a2;
        }
    }

    @Override
    public boolean isInRangeToRenderDist(double a) {
        EntityArmorStand a2;
        double a3 = a2.getEntityBoundingBox().getAverageEdgeLength() * 4.0;
        if (Double.isNaN(a3) || a3 == 0.0) {
            a3 = 4.0;
        }
        double d = a3 *= 64.0;
        if (a < d * d) {
            return true;
        }
        return false;
    }

    private void damageArmorStand(float a) {
        float f;
        EntityArmorStand a2;
        float a3 = a2.getSoundPitch();
        a3 -= a;
        if (f <= 0.5f) {
            EntityArmorStand entityArmorStand = a2;
            entityArmorStand.dropBlock();
            entityArmorStand.preparePlayerToSpawn();
            return;
        }
        a2.setAbsorptionAmount(a3);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void func_175422_a(EntityPlayer a, int a2) {
        EntityArmorStand a3;
        ItemStack a4 = a3.contents[a2];
        if (a4 != null) {
            if ((a3.disabledSlots & 1 << a2 + 8) != 0) return;
        }
        if (a4 == null) {
            if ((a3.disabledSlots & 1 << a2 + 16) != 0) return;
        }
        EntityPlayer entityPlayer = a;
        int a5 = entityPlayer.inventory.currentItem;
        ItemStack a6 = entityPlayer.inventory.removeStackFromSlot(a5);
        if (entityPlayer.capabilities.isCreativeMode && (a4 == null || a4.getItem() == Item.getItemFromBlock(Blocks.obsidian)) && a6 != null) {
            void a7;
            ItemStack itemStack = a6.copy();
            a7.itemDamage = 1;
            a3.setCurrentItemOrArmor(a2, (ItemStack)a7);
            return;
        }
        if (a6 != null) {
            if (a6.itemDamage > 1) {
                if (a4 != null) return;
                ItemStack itemStack = a6;
                ItemStack a7 = itemStack.copy();
                a7.itemDamage = 1;
                a3.setCurrentItemOrArmor(a2, a7);
                --itemStack.itemDamage;
                return;
            }
        }
        a3.setCurrentItemOrArmor(a2, a6);
        a.inventory.setInventorySlotContents(a5, a4);
    }

    private void setSmall(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        EntityArmorStand entityArmorStand2 = a2;
        double a3 = entityArmorStand2.movedDistance;
        double a4 = entityArmorStand2.entityLivingToAttack;
        double a5 = entityArmorStand2.limbSwingAmount;
        if (a) {
            EntityArmorStand entityArmorStand3 = a2;
            entityArmorStand = entityArmorStand3;
            entityArmorStand3.setAngles(0.5f, 1.975f);
        } else {
            EntityArmorStand entityArmorStand4 = a2;
            entityArmorStand = entityArmorStand4;
            entityArmorStand4.setAngles(0.0f, 0.0f);
        }
        entityArmorStand.setPosition(a3, a4, a5);
    }

    private NBTTagCompound readPoseFromNBT() {
        EntityArmorStand a;
        NBTTagCompound a2 = new NBTTagCompound();
        if (!DEFAULT_RIGHTARM_ROTATION.equals(a.DEFAULT_RIGHTLEG_ROTATION)) {
            a2.setTag("Head", a.DEFAULT_RIGHTLEG_ROTATION.writeToNBT());
        }
        if (!DEFAULT_BODY_ROTATION.equals(a.DEFAULT_LEFTLEG_ROTATION)) {
            a2.setTag("Body", a.DEFAULT_LEFTLEG_ROTATION.writeToNBT());
        }
        if (!leftArmRotation.equals(a.DEFAULT_LEFTARM_ROTATION)) {
            a2.setTag("LeftArm", a.DEFAULT_LEFTARM_ROTATION.writeToNBT());
        }
        if (!rightArmRotation.equals(a.DEFAULT_HEAD_ROTATION)) {
            a2.setTag("RightArm", a.DEFAULT_HEAD_ROTATION.writeToNBT());
        }
        if (!bodyRotation.equals(a.leftLegRotation)) {
            a2.setTag("LeftLeg", a.leftLegRotation.writeToNBT());
        }
        if (!rightLegRotation.equals(a.headRotation)) {
            a2.setTag("RightLeg", a.headRotation.writeToNBT());
        }
        return a2;
    }

    public void dropContents() {
        EntityArmorStand a;
        a.preparePlayerToSpawn();
    }

    @Override
    public void onUpdate() {
        EntityArmorStand a;
        EntityArmorStand entityArmorStand = a;
        List a2 = a.worldObj.getCollidingBoundingBoxes(entityArmorStand, entityArmorStand.getEntityBoundingBox());
        if (a2 != null && !a2.isEmpty()) {
            int a3;
            int n = a3 = 0;
            while (n < a2.size()) {
                Entity a4 = (Entity)a2.get(a3);
                if (a4 instanceof EntityMinecart && ((EntityMinecart)a4).getMinecartType() == EntityMinecart$EnumMinecartType.COMMAND_BLOCK && a.getDistanceSqToEntity(a4) <= 0.2) {
                    a4.copyDataFromOld(a);
                }
                n = ++a3;
            }
        }
    }

    public boolean isSmall() {
        EntityArmorStand a;
        if ((a.dataWatcher.getWatchableObjectByte(10) & 4) != 0) {
            return true;
        }
        return false;
    }

    public Rotations getLeftLegRotation() {
        EntityArmorStand a;
        return a.headRotation;
    }

    public boolean hasNoGravity() {
        EntityArmorStand a;
        if ((a.dataWatcher.getWatchableObjectByte(10) & 1) != 0) {
            return true;
        }
        return false;
    }

    public void setRightLegRotation(Rotations a) {
        EntityArmorStand a2;
        a2.leftLegRotation = a;
        a2.dataWatcher.addObject(15, a);
    }

    public boolean getShowArms() {
        return false;
    }

    public boolean hasNoBasePlate() {
        EntityArmorStand a;
        if ((a.dataWatcher.getWatchableObjectByte(10) & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public void updatePotionMetadata() {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a;
        EntityArmorStand entityArmorStand2 = a;
        super.onKillCommand();
        Rotations a2 = entityArmorStand2.dataWatcher.getWatchableObjectRotations(11);
        if (!entityArmorStand2.DEFAULT_RIGHTLEG_ROTATION.equals(a2)) {
            a.setRightArmRotation(a2);
        }
        EntityArmorStand entityArmorStand3 = a;
        Rotations a3 = entityArmorStand3.dataWatcher.getWatchableObjectRotations(12);
        if (!entityArmorStand3.DEFAULT_LEFTLEG_ROTATION.equals(a3)) {
            a.setLeftLegRotation(a3);
        }
        EntityArmorStand entityArmorStand4 = a;
        Rotations a4 = entityArmorStand4.dataWatcher.getWatchableObjectRotations(13);
        if (!entityArmorStand4.DEFAULT_LEFTARM_ROTATION.equals(a4)) {
            a.setLeftArmRotation(a4);
        }
        EntityArmorStand entityArmorStand5 = a;
        Rotations a5 = entityArmorStand5.dataWatcher.getWatchableObjectRotations(14);
        if (!entityArmorStand5.DEFAULT_HEAD_ROTATION.equals(a5)) {
            a.setBodyRotation(a5);
        }
        EntityArmorStand entityArmorStand6 = a;
        Rotations a6 = entityArmorStand6.dataWatcher.getWatchableObjectRotations(15);
        if (!entityArmorStand6.leftLegRotation.equals(a6)) {
            a.setRightLegRotation(a6);
        }
        EntityArmorStand entityArmorStand7 = a;
        Rotations a7 = entityArmorStand7.dataWatcher.getWatchableObjectRotations(16);
        if (!entityArmorStand7.headRotation.equals(a7)) {
            a.setHeadRotation(a7);
        }
        EntityArmorStand entityArmorStand8 = a;
        boolean a8 = entityArmorStand8.func_181026_s();
        if (!entityArmorStand8.field_181028_bj && a8) {
            EntityArmorStand entityArmorStand9 = a;
            entityArmorStand = entityArmorStand9;
            entityArmorStand9.setSmall(false);
        } else {
            if (!a.field_181028_bj || a8) {
                return;
            }
            EntityArmorStand entityArmorStand10 = a;
            entityArmorStand = entityArmorStand10;
            entityArmorStand10.setSmall(true);
        }
        entityArmorStand.field_181028_bj = a8;
    }

    @Override
    public ItemStack[] getInventory() {
        EntityArmorStand a;
        return a.contents;
    }

    private void setNoGravity(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(10);
        if (a) {
            a3 = (byte)(a3 | 8);
            entityArmorStand = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFF7);
            entityArmorStand = a2;
        }
        entityArmorStand.dataWatcher.addObject(10, a3);
    }

    @Override
    public ItemStack getCurrentArmor(int a) {
        EntityArmorStand a2;
        return a2.contents[a + 1];
    }

    public Rotations getRightLegRotation() {
        EntityArmorStand a;
        return a.DEFAULT_HEAD_ROTATION;
    }

    public static void onKillCommand() {
        DEFAULT_RIGHTARM_ROTATION = new Rotations(0.0f, 0.0f, 0.0f);
        DEFAULT_BODY_ROTATION = new Rotations(0.0f, 0.0f, 0.0f);
        leftArmRotation = new Rotations(-10.0f, 0.0f, -10.0f);
        rightArmRotation = new Rotations(-15.0f, 0.0f, 10.0f);
        bodyRotation = new Rotations(-1.0f, 0.0f, -1.0f);
        rightLegRotation = new Rotations(1.0f, 0.0f, 1.0f);
    }

    @Override
    public void moveEntityWithHeading(float a, float a2) {
        EntityArmorStand a3;
        if (!a3.canBeCollidedWith()) {
            super.fall(a, a2);
        }
    }

    /*
     * WARNING - void declaration
     */
    public EntityArmorStand(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        EntityArmorStand a4;
        EntityArmorStand entityArmorStand = a4;
        entityArmorStand((World)a3);
        entityArmorStand.setPosition(d, (double)a2, (double)a);
    }

    public boolean func_181026_s() {
        EntityArmorStand a;
        if ((a.dataWatcher.getWatchableObjectByte(10) & 0x10) != 0) {
            return true;
        }
        return false;
    }

    @Override
    public boolean replaceItemInInventory(int a, ItemStack a2) {
        EntityArmorStand a3;
        ItemStack itemStack;
        int a4;
        if (a == 99) {
            a4 = 0;
            itemStack = a2;
        } else {
            a4 = a - 100 + 1;
            if (a4 < 0 || a4 >= a3.contents.length) {
                return false;
            }
            itemStack = a2;
        }
        if (itemStack != null && EntityLiving.getArmorPosition(a2) != a4) {
            if (a4 != 4 || !(a2.getItem() instanceof ItemBlock)) {
                return false;
            }
        }
        a3.setCurrentItemOrArmor(a4, a2);
        return true;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean interactAt(EntityPlayer a, Vec3 a) {
        block22: {
            block27: {
                block26: {
                    block24: {
                        block25: {
                            block23: {
                                if (a.func_181026_s()) {
                                    return false;
                                }
                                if (a.worldObj.scheduledUpdatesAreImmediate || a.isUser()) break block22;
                                a = 0;
                                a = a.getItemInUse();
                                a = a != null;
                                if (!a || !(a.getItem() instanceof ItemArmor)) ** GOTO lbl37
                                a = (ItemArmor)a.getItem();
                                if (a.renderIndex == 3) {
                                    a = 1;
                                    v0 = a;
                                } else if (a.renderIndex == 2) {
                                    a = 2;
                                    v0 = a;
                                } else if (a.renderIndex == 1) {
                                    a = 3;
                                    v0 = a;
                                } else {
                                    if (a.renderIndex == 0) {
                                        a = 4;
                                    }
lbl37:
                                    // 4 sources

                                    v0 = a;
                                }
                                if (v0 && (a.getItem() == Items.record_strad || a.getItem() == Item.getItemFromBlock(Blocks.sandstone))) {
                                    a = 4;
                                }
                                a = 0.1;
                                a = 0.9;
                                a = 0.4;
                                a = 1.6;
                                a = 0;
                                a = a.hasNoGravity();
                                v1 = a;
                                v2 = a = a != false ? v1.yCoord * 2.0 : v1.yCoord;
                                if (!(a >= 0.1)) break block23;
                                v3 = a != false ? 0.8 : 0.45;
                                if (!(a < 0.1 + v3)) break block23;
                                if (a.contents[1] == null) break block23;
                                a = 1;
                                v4 = a;
                                break block24;
                            }
                            v5 = a != false ? 0.3 : 0.0;
                            if (!(a >= 0.9 + v5)) break block25;
                            v6 = a != false ? 1.0 : 0.7;
                            if (!(a < 0.9 + v6)) break block25;
                            if (a.contents[3] == null) break block25;
                            a = 3;
                            v4 = a;
                            break block24;
                        }
                        if (!(a >= 0.4)) ** GOTO lbl-1000
                        v7 = a != false ? 1.0 : 0.8;
                        if (!(a < 0.4 + v7)) ** GOTO lbl-1000
                        if (a.contents[2] != null) {
                            a = 2;
                            v4 = a;
                        } else lbl-1000:
                        // 3 sources

                        {
                            if (a >= 1.6) {
                                if (a.contents[4] != null) {
                                    a = 4;
                                }
                            }
                            v4 = a;
                        }
                    }
                    a = v4.contents[a] != null;
                    if ((a.disabledSlots & 1 << a) != 0) break block26;
                    if ((a.disabledSlots & 1 << a) == 0) break block27;
                }
                a = a;
                if ((a.disabledSlots & 1 << a) != 0) {
                    if ((a.disabledSlots & 1) != 0) {
                        return true;
                    }
                    a = 0;
                }
            }
            if (a && a == 0 && !a.isSmall()) {
                return true;
            }
            if (a) {
                a.func_175422_a(a, a);
            } else if (a) {
                a.func_175422_a(a, a);
            }
            return true;
        }
        return true;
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
    public boolean canBeCollidedWith() {
        EntityArmorStand a;
        if ((a.dataWatcher.getWatchableObjectByte(10) & 2) != 0) {
            return true;
        }
        return false;
    }

    private void setShowArms(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(10);
        if (a) {
            a3 = (byte)(a3 | 4);
            entityArmorStand = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFFB);
            entityArmorStand = a2;
        }
        entityArmorStand.dataWatcher.addObject(10, a3);
    }

    private void setNoBasePlate(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(10);
        if (a) {
            a3 = (byte)(a3 | 0x10);
            entityArmorStand = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFEF);
            entityArmorStand = a2;
        }
        entityArmorStand.dataWatcher.addObject(10, a3);
    }

    private void func_181027_m(boolean a) {
        EntityArmorStand entityArmorStand;
        EntityArmorStand a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(10);
        if (a) {
            a3 = (byte)(a3 | 2);
            entityArmorStand = a2;
        } else {
            a3 = (byte)(a3 & 0xFFFFFFFD);
            entityArmorStand = a2;
        }
        entityArmorStand.dataWatcher.addObject(10, a3);
    }
}

