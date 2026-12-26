/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;

public abstract class EntityAgeable
extends EntityCreature {
    private float ageWidth;
    public int growingAge;
    public int field_175502_b;
    public int field_175503_c;
    private float ageHeight = -1.0f;

    /*
     * WARNING - void declaration
     */
    public EntityAgeable(World world) {
        super((World)a);
        void a;
        EntityAgeable a2;
    }

    /*
     * WARNING - void declaration
     */
    public final void setScale(float f) {
        void a;
        EntityAgeable a2;
        EntityAgeable entityAgeable = a2;
        super.setAngles(this.ageHeight * a, entityAgeable.ageWidth * a);
    }

    @Override
    public void entityInit() {
    }

    @Override
    public boolean isChild() {
        EntityAgeable a;
        if (a.getGrowingAge() < 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public final void setSize(float a, float a2) {
        void a3;
        EntityAgeable a4;
        boolean bl = a4.ageHeight > 0.0f;
        EntityAgeable entityAgeable = a4;
        entityAgeable.ageHeight = a;
        entityAgeable.ageWidth = a2;
        if (a3 == false) {
            a4.setScale(1.0f);
        }
    }

    /*
     * WARNING - void declaration
     */
    public void func_175501_a(int a, boolean a2) {
        EntityAgeable a3;
        int a4;
        int a5 = a4 = a3.getGrowingAge();
        if ((a4 += a * 20) > 0) {
            a4 = 0;
            if (a5 < 0) {
                a3.entityInit();
            }
        }
        int n = a4 - a5;
        a3.setGrowingAge(a4);
        if (a2) {
            void a6;
            EntityAgeable entityAgeable = a3;
            entityAgeable.field_175502_b += a6;
            if (entityAgeable.field_175503_c == 0) {
                a3.field_175503_c = 40;
            }
        }
        if (a3.getGrowingAge() == 0) {
            EntityAgeable entityAgeable = a3;
            entityAgeable.setGrowingAge(entityAgeable.field_175502_b);
        }
    }

    public void addGrowth(int a) {
        EntityAgeable a2;
        a2.func_175501_a(a, false);
    }

    public void setScaleForAge(boolean a) {
        EntityAgeable a2;
        a2.setScale(a ? 0.5f : 1.0f);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeEntityToNBT(NBTTagCompound nBTTagCompound) {
        EntityAgeable a;
        void a2;
        void v0 = a2;
        super.readEntityFromNBT((NBTTagCompound)v0);
        a.setGrowingAge(v0.getInteger("Age"));
        a.field_175502_b = nBTTagCompound.getInteger("ForcedAge");
    }

    public abstract EntityAgeable createChild(EntityAgeable var1);

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityAgeable a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeEntityToNBT(nBTTagCompound);
        nBTTagCompound.setInteger("Age", a2.getGrowingAge());
        nBTTagCompound.setInteger("ForcedAge", a2.field_175502_b);
    }

    public void setGrowingAge(int a) {
        EntityAgeable a2;
        EntityAgeable entityAgeable = a2;
        entityAgeable.dataWatcher.addObject(12, (byte)MathHelper.clamp_int(a, -1, 1));
        a2.growingAge = a;
        a2.setScaleForAge(entityAgeable.isChild());
    }

    @Override
    public boolean interact(EntityPlayer a) {
        ItemStack a2 = a.inventory.getItemStack();
        if (a2 != null && a2.getItem() == Items.saddle) {
            Class a3;
            EntityAgeable a4;
            if (!a4.worldObj.scheduledUpdatesAreImmediate && (a3 = EntityList.getClassFromID(a2.getMetadata())) != null && a4.getClass() == a3) {
                EntityAgeable entityAgeable = a4;
                EntityAgeable a5 = entityAgeable.createChild(entityAgeable);
                if (a5 != null) {
                    EntityAgeable entityAgeable2 = a4;
                    a5.setGrowingAge(-24000);
                    a5.setLocationAndAngles(entityAgeable2.bodyHelper, a4.entityLivingToAttack, a4.limbSwingAmount, 0.0f, 0.0f);
                    entityAgeable2.worldObj.spawnEntityInWorld(a5);
                    if (a2.hasEffect()) {
                        a5.setCustomNameTag(a2.getDisplayName());
                    }
                    if (!a.capabilities.isCreativeMode) {
                        ItemStack itemStack = a2;
                        --itemStack.itemDamage;
                        if (itemStack.itemDamage <= 0) {
                            EntityPlayer entityPlayer = a;
                            entityPlayer.inventory.setInventorySlotContents(entityPlayer.inventory.currentItem, null);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int getGrowingAge() {
        EntityAgeable a;
        if (a.worldObj.scheduledUpdatesAreImmediate) {
            return a.dataWatcher.getWatchableObjectByte(12);
        }
        return a.growingAge;
    }

    @Override
    public void onLivingUpdate() {
        EntityAgeable a;
        EntityAgeable entityAgeable = a;
        super.enablePersistence();
        if (entityAgeable.worldObj.scheduledUpdatesAreImmediate) {
            if (a.field_175503_c > 0) {
                if (a.field_175503_c % 4 == 0) {
                    a.worldObj.spawnParticle(EnumParticleTypes.MOB_APPEARANCE, a.bodyHelper + (double)(a.persistenceRequired.nextFloat() * a.senses * 2.0f) - (double)a.senses, a.entityLivingToAttack + 0.5 + (double)(a.persistenceRequired.nextFloat() * a.width), a.limbSwingAmount + (double)(a.persistenceRequired.nextFloat() * a.senses * 2.0f) - (double)a.senses, 0.0, 0.0, 0.0, new int[0]);
                }
                --a.field_175503_c;
            }
            EntityAgeable entityAgeable2 = a;
            entityAgeable2.setScaleForAge(entityAgeable2.isChild());
            return;
        }
        int a2 = a.getGrowingAge();
        if (a2 < 0) {
            int n = ++a2;
            a.setGrowingAge(n);
            if (n == 0) {
                a.entityInit();
                return;
            }
        } else if (a2 > 0) {
            a.setGrowingAge(--a2);
        }
    }

    public void onGrowingAdult() {
        EntityAgeable a;
        EntityAgeable entityAgeable = a;
        super.spawnExplosionParticle();
        entityAgeable.dataWatcher.updateObject(12, (byte)0);
    }
}

