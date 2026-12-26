/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.entity.item;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.block.BlockAnvil;
import net.minecraft.block.BlockFalling;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class EntityFallingBlock
extends Entity {
    public int fallTime;
    private boolean shouldDropItem;
    public NBTTagCompound tileEntityData;
    private int fallHurtMax;
    public boolean canSetAsBlock;
    private float fallHurtAmount;
    private boolean hurtEntities;
    private IBlockState fallTile;

    @Override
    public boolean canTriggerWalking() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityFallingBlock(World world, double d, double d2, double d3, IBlockState iBlockState) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        EntityFallingBlock a6;
        EntityFallingBlock entityFallingBlock = a6;
        EntityFallingBlock entityFallingBlock2 = a6;
        EntityFallingBlock entityFallingBlock3 = a6;
        EntityFallingBlock entityFallingBlock4 = a6;
        EntityFallingBlock entityFallingBlock5 = a6;
        EntityFallingBlock entityFallingBlock6 = a6;
        super.setWorld((World)a5);
        a6.canSetAsBlock = true;
        entityFallingBlock6.fallHurtMax = 40;
        entityFallingBlock6.fallHurtAmount = 2.0f;
        entityFallingBlock5.fallTile = a4;
        entityFallingBlock5.noClip = true;
        entityFallingBlock4.setAngles(0.98f, 0.98f);
        entityFallingBlock4.setPosition((double)a3, (double)a2, (double)a);
        entityFallingBlock3.posY = 0.0;
        entityFallingBlock3.motionZ = 0.0;
        entityFallingBlock2.prevPosX = 0.0;
        entityFallingBlock2.posX = a3;
        entityFallingBlock.tileEntityData = a2;
        entityFallingBlock.fallHurtAmount = (float)d3;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void addEntityCrashInfo(CrashReportCategory a) {
        EntityFallingBlock a2;
        EntityFallingBlock entityFallingBlock = a2;
        super.addEntityCrashInfo(a);
        if (entityFallingBlock.fallTile != null) {
            void a3;
            Block block = a2.fallTile.getBlock();
            CrashReportCategory crashReportCategory = a;
            crashReportCategory.addCrashSection("Immitating block ID", Block.getIdFromBlock((Block)a3));
            crashReportCategory.addCrashSection("Immitating block data", a3.getStateId(a2.fallTile));
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void entityInit() {
        block16: {
            block19: {
                block18: {
                    block17: {
                        a = a.fallTile.getBlock();
                        if (a.getMaterial() == Material.clay) {
                            a.preparePlayerToSpawn();
                            return;
                        }
                        v0 = a;
                        v0.posX = v0.lastTickPosX;
                        v0.tileEntityData = (NBTTagCompound)v0.motionY;
                        v0.fallHurtAmount = (float)v0.posZ;
                        v1 = v0.fallTime;
                        v0.fallTime = v1 + 1;
                        if (v1 != 0) ** GOTO lbl24
                        a = new BlockPos(a);
                        if (a.worldObj.getBlockState(a).getBlock() == a) {
                            v2 = a;
                            v3 = v2;
                            v2.worldObj.canLightningStrike(a);
                        } else {
                            if (!a.worldObj.scheduledUpdatesAreImmediate) {
                                a.preparePlayerToSpawn();
                                return;
                            }
lbl24:
                            // 3 sources

                            v3 = a;
                        }
                        v3.motionZ -= 0.03999999910593033;
                        v4 = a;
                        v5 = a;
                        v5.setPositionAndUpdate(v4.posY, v5.motionZ, a.prevPosX);
                        v4.posY *= 0.9800000190734863;
                        v4.motionZ *= 0.9800000190734863;
                        v4.prevPosX *= 0.9800000190734863;
                        if (v4.worldObj.scheduledUpdatesAreImmediate) break block16;
                        a = new BlockPos(a);
                        if (!a.isCollidedHorizontally) break block17;
                        v6 = a;
                        v6.posY *= 0.699999988079071;
                        v6.prevPosX *= 0.699999988079071;
                        v6.motionZ *= -0.5;
                        if (v6.worldObj.getBlockState(a).getBlock() == Blocks.piston_extension) break block16;
                        v7 = a;
                        v7.preparePlayerToSpawn();
                        if (v7.shouldDropItem) break block16;
                        if (!a.worldObj.canBlockBePlaced(a, a, true, EnumFacing.DOWN, null, null) || BlockFalling.canFallInto(a.worldObj, a.up())) ** GOTO lbl-1000
                        if (a.worldObj.setBlockState(a, a.fallTile, 3)) {
                            if (a instanceof BlockFalling) {
                                ((BlockFalling)a).onEndFalling(a.worldObj, a);
                            }
                            if (a.tileEntityData != null && a instanceof ITileEntityProvider && (a = a.worldObj.getTileEntity(a)) != null) {
                                var4_4 = new NBTTagCompound();
                                a.readFromNBT((NBTTagCompound)a);
                                for (String a : a.tileEntityData.getKeySet()) {
                                    a = a.tileEntityData.getTag(a);
                                    if (a.equals("x") || a.equals("y") || a.equals("z")) continue;
                                    a.setTag(a, a.copy());
                                }
                                v8 = a;
                                v8.writeToNBT((NBTTagCompound)a);
                                v8.updateContainingBlockInfo();
                                return;
                            }
                        } else if (a.canSetAsBlock && a.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                            v9 = a;
                            a.entityDropItem(new ItemStack(v9, 1, v9.getRenderColor(a.fallTile)), 0.0f);
                            return;
                        }
                        break block16;
                    }
                    if (a.fallTime <= 100 || a.worldObj.scheduledUpdatesAreImmediate) break block18;
                    if (a.getX() < 1) break block19;
                    if (a.getX() > 256) break block19;
                }
                if (a.fallTime <= 600) break block16;
            }
            if (a.canSetAsBlock && a.worldObj.getGameRules().getBoolean("doEntityDrops")) {
                v10 = a;
                a.entityDropItem(new ItemStack(v10, 1, v10.getRenderColor(a.fallTile)), 0.0f);
            }
            a.preparePlayerToSpawn();
        }
    }

    public IBlockState getBlock() {
        EntityFallingBlock a;
        return a.fallTile;
    }

    public void setHurtEntities(boolean a) {
        a.hurtEntities = a;
    }

    public World getWorldObj() {
        EntityFallingBlock a;
        return a.worldObj;
    }

    @Override
    public boolean canBeCollidedWith() {
        EntityFallingBlock a;
        if (!a.addedToChunk) {
            return true;
        }
        return false;
    }

    @Override
    public boolean canRenderOnFire() {
        return false;
    }

    @Override
    public void onUpdate() {
    }

    /*
     * WARNING - void declaration
     */
    public EntityFallingBlock(World world) {
        void a;
        EntityFallingBlock a2;
        EntityFallingBlock entityFallingBlock = a2;
        super.setWorld((World)a);
        a2.canSetAsBlock = true;
        entityFallingBlock.fallHurtMax = 40;
        entityFallingBlock.fallHurtAmount = 2.0f;
    }

    @Override
    public void fall(float a, float a2) {
        int a3;
        EntityFallingBlock a4;
        EntityFallingBlock entityFallingBlock = a4;
        Block a5 = entityFallingBlock.fallTile.getBlock();
        if (entityFallingBlock.hurtEntities && (a3 = MathHelper.ceiling_float_int(a - 1.0f)) > 0) {
            Iterator iterator;
            EntityFallingBlock entityFallingBlock2 = a4;
            ArrayList a6 = Lists.newArrayList((Iterable)a4.worldObj.getCollidingBoundingBoxes(entityFallingBlock2, entityFallingBlock2.getEntityBoundingBox()));
            boolean a7 = a5 == Blocks.lever;
            DamageSource a8 = a7 ? DamageSource.inFire : DamageSource.magic;
            Iterator iterator2 = iterator = a6.iterator();
            while (iterator2.hasNext()) {
                ((Entity)iterator.next()).attackEntityFrom(a8, Math.min(MathHelper.floor_float((float)a3 * a4.fallHurtAmount), a4.fallHurtMax));
                iterator2 = iterator;
            }
            if (a7 && (double)a4.rand.nextFloat() < (double)0.05f + (double)a3 * 0.05) {
                int a9 = (Integer)a4.fallTile.getValue(BlockAnvil.DAMAGE);
                if (++a9 > 2) {
                    a4.shouldDropItem = true;
                    return;
                }
                a4.fallTile = a4.fallTile.withProperty(BlockAnvil.DAMAGE, Integer.valueOf(a9));
            }
        }
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        NBTTagCompound nBTTagCompound;
        EntityFallingBlock entityFallingBlock;
        EntityFallingBlock a2;
        NBTTagCompound nBTTagCompound2 = a;
        int a3 = nBTTagCompound2.getByte("Data") & 0xFF;
        if (nBTTagCompound2.hasKey("Block", 8)) {
            entityFallingBlock = a2;
            a2.fallTile = Block.getBlockFromName(a.getString("Block")).getStateById(a3);
        } else if (a.hasKey("TileID", 99)) {
            entityFallingBlock = a2;
            a2.fallTile = Block.getBlockById(a.getInteger("TileID")).getStateById(a3);
        } else {
            entityFallingBlock = a2;
            a2.fallTile = Block.getBlockById(a.getByte("Tile") & 0xFF).getStateById(a3);
        }
        entityFallingBlock.fallTime = a.getByte("Time") & 0xFF;
        Block a4 = a2.fallTile.getBlock();
        if (a.hasKey("HurtEntities", 99)) {
            NBTTagCompound nBTTagCompound3 = a;
            nBTTagCompound = nBTTagCompound3;
            EntityFallingBlock entityFallingBlock2 = a2;
            entityFallingBlock2.hurtEntities = a.getBoolean("HurtEntities");
            entityFallingBlock2.fallHurtAmount = a.getFloat("FallHurtAmount");
            a2.fallHurtMax = nBTTagCompound3.getInteger("FallHurtMax");
        } else {
            if (a4 == Blocks.lever) {
                a2.hurtEntities = true;
            }
            nBTTagCompound = a;
        }
        if (nBTTagCompound.hasKey("DropItem", 99)) {
            a2.canSetAsBlock = a.getBoolean("DropItem");
        }
        if (a.hasKey("TileEntityData", 10)) {
            a2.tileEntityData = a.getCompoundTag("TileEntityData");
        }
        if (a4 == null || a4.getMaterial() == Material.clay) {
            a2.fallTile = Blocks.sand.getDefaultState();
        }
    }

    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        EntityFallingBlock a2;
        Block a3 = a2.fallTile != null ? a2.fallTile.getBlock() : Blocks.obsidian;
        ResourceLocation a4 = (ResourceLocation)Block.blockRegistry.getNameForObject(a3);
        a.setString("Block", a4 == null ? "" : a4.getResourcePath());
        NBTTagCompound nBTTagCompound = a;
        NBTTagCompound nBTTagCompound2 = a;
        a.setByte("Data", (byte)a3.getStateId(a2.fallTile));
        nBTTagCompound2.setByte("Time", (byte)a2.fallTime);
        nBTTagCompound2.setBoolean("DropItem", a2.canSetAsBlock);
        nBTTagCompound.setBoolean("HurtEntities", a2.hurtEntities);
        nBTTagCompound.setFloat("FallHurtAmount", a2.fallHurtAmount);
        EntityFallingBlock entityFallingBlock = a2;
        nBTTagCompound.setInteger("FallHurtMax", entityFallingBlock.fallHurtMax);
        if (entityFallingBlock.tileEntityData != null) {
            a.setTag("TileEntityData", a2.tileEntityData);
        }
    }
}

