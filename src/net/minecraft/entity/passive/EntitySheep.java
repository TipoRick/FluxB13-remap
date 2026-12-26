/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.entity.passive;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityAgeable;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.EntityAIEatGrass;
import net.minecraft.entity.ai.EntityAIFollowParent;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIMate;
import net.minecraft.entity.ai.EntityAIPanic;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.ai.EntityAITempt;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntitySheep$1;
import net.minecraft.entity.passive.IAnimals;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;

public class EntitySheep
extends EntityAnimal {
    private int sheepTimer;
    private EntityAIEatGrass entityAIEatGrass;
    private static final Map DYE_TO_RGB = Maps.newEnumMap(EnumDyeColor.class);
    private final InventoryCrafting inventoryCrafting;

    public boolean getSheared() {
        EntitySheep a;
        if ((a.dataWatcher.getWatchableObjectByte(16) & 0x10) != 0) {
            return true;
        }
        return false;
    }

    public float getHeadRotationPointY(float a) {
        EntitySheep a2;
        if (a2.sheepTimer <= 0) {
            return 0.0f;
        }
        if (a2.sheepTimer >= 4) {
            if (a2.sheepTimer <= 36) {
                return 1.0f;
            }
        }
        if (a2.sheepTimer < 4) {
            return ((float)a2.sheepTimer - a) / 4.0f;
        }
        return -((float)(a2.sheepTimer - 40) - a) / 4.0f;
    }

    @Override
    public Item getDropItem() {
        return Item.getItemFromBlock(Blocks.wall_sign);
    }

    public EnumDyeColor getFleeceColor() {
        EntitySheep a;
        return EnumDyeColor.byMetadata(a.dataWatcher.getWatchableObjectByte(16) & 0xF);
    }

    public IAnimals method1949(DifficultyInstance a, IAnimals a2) {
        EntitySheep a3;
        EntitySheep entitySheep = a3;
        a2 = super.method2868(a, a2);
        entitySheep.setFleeceColor(EntitySheep.getRandomSheepColor(entitySheep.worldObj.rand));
        return a2;
    }

    public void setFleeceColor(EnumDyeColor a) {
        EntitySheep a2;
        EntitySheep entitySheep = a2;
        byte a3 = entitySheep.dataWatcher.getWatchableObjectByte(16);
        entitySheep.dataWatcher.addObject(16, (byte)(a3 & 0xF0 | a.getMetadata() & 0xF));
    }

    @Override
    public EntitySheep createChild(EntityAgeable a) {
        EntitySheep a2;
        EntitySheep a3 = (EntitySheep)a;
        EntitySheep entitySheep = new EntitySheep(a2.worldObj);
        EntitySheep entitySheep2 = a2;
        entitySheep.setFleeceColor(entitySheep2.getDyeColorMixFromParents(entitySheep2, a3));
        return entitySheep;
    }

    @Override
    public void updateAITasks() {
        EntitySheep a;
        EntitySheep entitySheep = a;
        entitySheep.setSheared(false);
        if (entitySheep.isChild()) {
            a.addGrowth(60);
        }
    }

    @Override
    public void onLivingUpdate() {
        EntitySheep a;
        EntitySheep entitySheep = a;
        super.onGrowingAdult();
        entitySheep.dataWatcher.updateObject(16, new Byte(0));
    }

    @Override
    public void dropFewItems(boolean a, int a2) {
        int a3;
        EntitySheep a4;
        if (!a4.getSheared()) {
            a4.entityDropItem(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, a4.getFleeceColor().getMetadata()), 0.0f);
        }
        int a5 = a4.persistenceRequired.nextInt(2) + 1 + a4.persistenceRequired.nextInt(1 + a2);
        int n = a3 = 0;
        while (n < a5) {
            if (a4.getAlwaysRenderNameTag()) {
                a4.dropItem(Items.leather, 1);
            } else {
                a4.dropItem(Items.diamond_sword, 1);
            }
            n = ++a3;
        }
    }

    public static float[] func_175513_a(EnumDyeColor a) {
        return (float[])DYE_TO_RGB.get(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        void a;
        EntitySheep a2;
        EntitySheep entitySheep = a2;
        void v1 = a;
        super.readEntityFromNBT((NBTTagCompound)v1);
        entitySheep.setSheared(v1.getBoolean("Sheared"));
        entitySheep.setFleeceColor(EnumDyeColor.byMetadata(nBTTagCompound.getByte("Color")));
    }

    /*
     * WARNING - void declaration
     */
    public EntitySheep(World world) {
        void a;
        EntitySheep a2;
        EntitySheep entitySheep = a2;
        super((World)a);
        EntitySheep entitySheep2 = a2;
        entitySheep2.inventoryCrafting = new InventoryCrafting(new EntitySheep$1(a2), 2, 1);
        EntitySheep entitySheep3 = a2;
        entitySheep.entityAIEatGrass = new EntityAIEatGrass(a2);
        entitySheep.setSize(0.9f, 1.3f);
        ((PathNavigateGround)entitySheep.getNavigator()).setAvoidSun(true);
        EntitySheep entitySheep4 = a2;
        entitySheep4.ageWidth.addTask(0, new EntityAISwimming(a2));
        entitySheep4.ageWidth.addTask(1, new EntityAIPanic(a2, 1.25));
        entitySheep4.ageWidth.addTask(2, new EntityAIMate(a2, 1.0));
        entitySheep4.ageWidth.addTask(3, new EntityAITempt(a2, 1.1, Items.fire_charge, false));
        entitySheep4.ageWidth.addTask(4, new EntityAIFollowParent(a2, 1.1));
        entitySheep4.ageWidth.addTask(5, a2.entityAIEatGrass);
        entitySheep4.ageWidth.addTask(6, new EntityAIWander(a2, 1.0));
        entitySheep4.ageWidth.addTask(7, new EntityAIWatchClosest(a2, EntityPlayer.class, 6.0f));
        entitySheep4.ageWidth.addTask(8, new EntityAILookIdle(a2));
        entitySheep4.inventoryCrafting.setInventorySlotContents(0, new ItemStack(Items.flint_and_steel, 1, 0));
        entitySheep4.inventoryCrafting.setInventorySlotContents(1, new ItemStack(Items.flint_and_steel, 1, 0));
    }

    private EnumDyeColor getDyeColorMixFromParents(EntityAnimal a, EntityAnimal a2) {
        int a3;
        EntitySheep a4;
        int a5 = ((EntitySheep)a).getFleeceColor().getDyeDamage();
        int a6 = ((EntitySheep)a2).getFleeceColor().getDyeDamage();
        EntitySheep entitySheep = a4;
        entitySheep.inventoryCrafting.getStackInSlot(0).setItemDamage(a5);
        entitySheep.inventoryCrafting.getStackInSlot(1).setItemDamage(a6);
        ItemStack a7 = CraftingManager.getInstance().findMatchingRecipe(a4.inventoryCrafting, ((EntitySheep)a).worldObj);
        return EnumDyeColor.byDyeDamage(a7 != null && a7.getItem() == Items.flint_and_steel ? (a3 = a7.getMetadata()) : (a = a4.worldObj.rand.nextBoolean() ? a5 : a6));
    }

    @Override
    public boolean interact(EntityPlayer a) {
        EntitySheep a2;
        ItemStack a3 = a.inventory.getItemStack();
        if (a3 != null && a3.getItem() == Items.shears && !a2.getSheared() && !a2.isChild()) {
            if (!a2.worldObj.scheduledUpdatesAreImmediate) {
                int a4;
                a2.setSheared(1 != 0);
                int a5 = 1 + a2.persistenceRequired.nextInt(3);
                int n = a4 = 0;
                while (n < a5) {
                    EntityItem entityItem = a2.entityDropItem(new ItemStack(Item.getItemFromBlock(Blocks.wall_sign), 1, a2.getFleeceColor().getMetadata()), 1.0f);
                    entityItem.motionZ += (double)(a2.persistenceRequired.nextFloat() * 0.05f);
                    entityItem.posY += (double)((a2.persistenceRequired.nextFloat() - a2.persistenceRequired.nextFloat()) * 0.1f);
                    entityItem.prevPosX += (double)((a2.persistenceRequired.nextFloat() - a2.persistenceRequired.nextFloat()) * 0.1f);
                    n = ++a4;
                }
            }
            a3.damageItem(1, a);
            a2.playSound("mob.sheep.shear", 1.0f, 1.0f);
        }
        return super.interact(a);
    }

    @Override
    public String getLivingSound() {
        return "mob.sheep.say";
    }

    @Override
    public void applyEntityAttributes() {
        EntitySheep a;
        EntitySheep entitySheep = a;
        entitySheep.sheepTimer = entitySheep.entityAIEatGrass.getEatingGrassTimer();
        super.updateAITasks();
    }

    @Override
    public void entityInit() {
        EntitySheep a;
        EntitySheep entitySheep = a;
        super.updateEntityActionState();
        entitySheep.getEntityAttribute(SharedMonsterAttributes.followRange).setBaseValue(8.0);
        entitySheep.getEntityAttribute(SharedMonsterAttributes.knockbackResistance).setBaseValue(0.23f);
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntitySheep a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setBoolean("Sheared", a2.getSheared());
        nBTTagCompound.setByte("Color", (byte)a2.getFleeceColor().getMetadata());
    }

    @Override
    public void playStepSound(BlockPos a, Block a2) {
        EntitySheep a3;
        a3.playSound("mob.sheep.step", 0.15f, 1.0f);
    }

    @Override
    public void handleStatusUpdate(byte a) {
        EntitySheep a2;
        if (a == 10) {
            a2.sheepTimer = 40;
            return;
        }
        super.handleStatusUpdate(a);
    }

    @Override
    public String getHurtSound() {
        return "mob.sheep.say";
    }

    public float getHeadRotationAngleX(float a) {
        EntitySheep a2;
        if (a2.sheepTimer > 4) {
            if (a2.sheepTimer <= 36) {
                float a3 = ((float)(a2.sheepTimer - 4) - a) / 32.0f;
                return 0.62831855f + 0.2199115f * MathHelper.cos(a3 * 28.7f);
            }
        }
        if (a2.sheepTimer > 0) {
            return 0.62831855f;
        }
        return a2.blockPos / 57.295776f;
    }

    @Override
    public float getEyeHeight() {
        EntitySheep a;
        return 0.95f * a.width;
    }

    public void setSheared(boolean a) {
        EntitySheep a2;
        byte a3 = a2.dataWatcher.getWatchableObjectByte(16);
        if (a) {
            a2.dataWatcher.addObject(16, (byte)(a3 | 0x10));
            return;
        }
        a2.dataWatcher.addObject(16, (byte)(a3 & 0xFFFFFFEF));
    }

    @Override
    public String getDeathSound() {
        return "mob.sheep.say";
    }

    public static EnumDyeColor getRandomSheepColor(Random a) {
        int a2 = a.nextInt(100);
        if (a2 < 5) {
            return EnumDyeColor.SILVER;
        }
        if (a2 < 10) {
            return EnumDyeColor.BROWN;
        }
        if (a2 < 15) {
            return EnumDyeColor.BLACK;
        }
        if (a2 < 18) {
            return EnumDyeColor.WHITE;
        }
        if (a.nextInt(500) == 0) {
            return EnumDyeColor.BLUE;
        }
        return EnumDyeColor.RED;
    }

    @Override
    public void eatGrassBonus() {
        EntitySheep a;
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            a.sheepTimer = Math.max(0, a.sheepTimer - 1);
        }
        super.onLivingUpdate();
    }

    static {
        float[] fArray = new float[3];
        fArray[0] = 1.0f;
        fArray[1] = 1.0f;
        fArray[2] = 1.0f;
        DYE_TO_RGB.put(EnumDyeColor.RED, fArray);
        float[] fArray2 = new float[3];
        fArray2[0] = 0.85f;
        fArray2[1] = 0.5f;
        fArray2[2] = 0.2f;
        DYE_TO_RGB.put(EnumDyeColor.GRAY, fArray2);
        float[] fArray3 = new float[3];
        fArray3[0] = 0.7f;
        fArray3[1] = 0.3f;
        fArray3[2] = 0.85f;
        DYE_TO_RGB.put(EnumDyeColor.CYAN, fArray3);
        float[] fArray4 = new float[3];
        fArray4[0] = 0.4f;
        fArray4[1] = 0.6f;
        fArray4[2] = 0.85f;
        DYE_TO_RGB.put(EnumDyeColor.ORANGE, fArray4);
        float[] fArray5 = new float[3];
        fArray5[0] = 0.9f;
        fArray5[1] = 0.9f;
        fArray5[2] = 0.2f;
        DYE_TO_RGB.put(EnumDyeColor.LIME, fArray5);
        float[] fArray6 = new float[3];
        fArray6[0] = 0.5f;
        fArray6[1] = 0.8f;
        fArray6[2] = 0.1f;
        DYE_TO_RGB.put(EnumDyeColor.PURPLE, fArray6);
        float[] fArray7 = new float[3];
        fArray7[0] = 0.95f;
        fArray7[1] = 0.5f;
        fArray7[2] = 0.65f;
        DYE_TO_RGB.put(EnumDyeColor.BLUE, fArray7);
        float[] fArray8 = new float[3];
        fArray8[0] = 0.3f;
        fArray8[1] = 0.3f;
        fArray8[2] = 0.3f;
        DYE_TO_RGB.put(EnumDyeColor.BROWN, fArray8);
        float[] fArray9 = new float[3];
        fArray9[0] = 0.6f;
        fArray9[1] = 0.6f;
        fArray9[2] = 0.6f;
        DYE_TO_RGB.put(EnumDyeColor.BLACK, fArray9);
        float[] fArray10 = new float[3];
        fArray10[0] = 0.3f;
        fArray10[1] = 0.5f;
        fArray10[2] = 0.6f;
        DYE_TO_RGB.put(EnumDyeColor.LIGHT_BLUE, fArray10);
        float[] fArray11 = new float[3];
        fArray11[0] = 0.5f;
        fArray11[1] = 0.25f;
        fArray11[2] = 0.7f;
        DYE_TO_RGB.put(EnumDyeColor.YELLOW, fArray11);
        float[] fArray12 = new float[3];
        fArray12[0] = 0.2f;
        fArray12[1] = 0.3f;
        fArray12[2] = 0.7f;
        DYE_TO_RGB.put(EnumDyeColor.GREEN, fArray12);
        float[] fArray13 = new float[3];
        fArray13[0] = 0.4f;
        fArray13[1] = 0.3f;
        fArray13[2] = 0.2f;
        DYE_TO_RGB.put(EnumDyeColor.WHITE, fArray13);
        float[] fArray14 = new float[3];
        fArray14[0] = 0.4f;
        fArray14[1] = 0.5f;
        fArray14[2] = 0.2f;
        DYE_TO_RGB.put(EnumDyeColor.MAGENTA, fArray14);
        float[] fArray15 = new float[3];
        fArray15[0] = 0.6f;
        fArray15[1] = 0.2f;
        fArray15[2] = 0.2f;
        DYE_TO_RGB.put(EnumDyeColor.PINK, fArray15);
        float[] fArray16 = new float[3];
        fArray16[0] = 0.1f;
        fArray16[1] = 0.1f;
        fArray16[2] = 0.1f;
        DYE_TO_RGB.put(EnumDyeColor.SILVER, fArray16);
    }
}

