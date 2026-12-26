/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.item;

import net.minecraft.block.Block;
import net.minecraft.block.BlockRailBase;
import net.minecraft.block.BlockRailBase$EnumRailDirection;
import net.minecraft.block.BlockRailPowered;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.entity.item.EntityMinecart$1;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityMinecartEmpty;
import net.minecraft.entity.item.EntityMinecartFurnace;
import net.minecraft.entity.item.EntityMinecartHopper;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.DamageSource;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;

public abstract class EntityMinecart
extends Entity
implements IWorldNameable {
    private double minecartX;
    private int turnProgress;
    private double minecartY;
    private double minecartZ;
    private String entityName;
    private double minecartYaw;
    private boolean isInReverse;
    private double minecartPitch;
    private double velocityX;
    private double velocityY;
    private static final int[][][] matrix;
    private double velocityZ;

    public static EntityMinecart func_180458_a(World a, double a2, double a3, double a4, EntityMinecart$EnumMinecartType a5) {
        switch (a5) {
            case SPAWNER: {
                return new EntityMinecartChest(a, a2, a3, a4);
            }
            case FURNACE: {
                return new EntityMinecartFurnace(a, a2, a3, a4);
            }
            case HOPPER: {
                return new EntityMinecartTNT(a, a2, a3, a4);
            }
            case TNT: {
                return new EntityMinecartMobSpawner(a, a2, a3, a4);
            }
            case RIDEABLE: {
                return new EntityMinecartHopper(a, a2, a3, a4);
            }
            case CHEST: {
                return new EntityMinecartCommandBlock(a, a2, a3, a4);
            }
        }
        return new EntityMinecartEmpty(a, a2, a3, a4);
    }

    public Vec3 func_70489_a(double a, double a2, double a3) {
        IBlockState a4;
        EntityMinecart a5;
        int a6 = MathHelper.floor_double(a);
        int a7 = MathHelper.floor_double(a2);
        int a8 = MathHelper.floor_double(a3);
        if (BlockRailBase.canPlaceBlockAt(a5.worldObj, new BlockPos(a6, a7 - 1, a8))) {
            --a7;
        }
        if (BlockRailBase.isRailBlock(a4 = a5.worldObj.getBlockState(new BlockPos(a6, a7, a8)))) {
            double d;
            IBlockState iBlockState = a4;
            BlockRailBase$EnumRailDirection a9 = (BlockRailBase$EnumRailDirection)((Object)iBlockState.getValue(((BlockRailBase)iBlockState.getBlock()).getShapeProperty()));
            int[][] a10 = matrix[a9.getMetadata()];
            double a11 = 0.0;
            double a12 = (double)a6 + 0.5 + (double)a10[0][0] * 0.5;
            double a13 = (double)a7 + 0.0625 + (double)a10[0][1] * 0.5;
            double a14 = (double)a8 + 0.5 + (double)a10[0][2] * 0.5;
            double a15 = (double)a6 + 0.5 + (double)a10[1][0] * 0.5;
            double a16 = (double)a7 + 0.0625 + (double)a10[1][1] * 0.5;
            double a17 = (double)a8 + 0.5 + (double)a10[1][2] * 0.5;
            double a18 = a15 - a12;
            double a19 = (a16 - a13) * 2.0;
            double a20 = a17 - a14;
            if (a18 == 0.0) {
                a = (double)a6 + 0.5;
                a11 = a3 - (double)a8;
                d = a12;
            } else if (a20 == 0.0) {
                a3 = (double)a8 + 0.5;
                a11 = a - (double)a6;
                d = a12;
            } else {
                double a21 = a - a12;
                double a22 = a3 - a14;
                a11 = (a21 * a18 + a22 * a20) * 2.0;
                d = a12;
            }
            a = d + a18 * a11;
            a2 = a13 + a19 * a11;
            a3 = a14 + a20 * a11;
            if (a19 < 0.0) {
                a2 += 1.0;
            }
            if (a19 > 0.0) {
                a2 += 0.5;
            }
            return new Vec3(a, a2, a3);
        }
        return null;
    }

    @Override
    public String getName() {
        EntityMinecart a;
        return a.entityName;
    }

    @Override
    public double getMountedYOffset() {
        return 0.4;
    }

    @Override
    public boolean canTriggerWalking() {
        EntityMinecart a;
        if (a.getDataWatcher().getWatchableObjectByte(22) == 1) {
            return true;
        }
        return false;
    }

    public void onActivatorRailPass(int a, int a2, int a3, boolean a4) {
    }

    public void setRollingAmplitude(int a) {
        EntityMinecart a2;
        a2.dataWatcher.addObject(17, a);
    }

    @Override
    public void applyEntityCollision(Entity a) {
        EntityMinecart a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && !a.ignoreFrustumCheck && a2.minecartY == false && a != a2.ridingEntity) {
            double d;
            if (a instanceof EntityLivingBase && !(a instanceof EntityPlayer) && !(a instanceof EntityIronGolem) && a2.getMinecartType() == EntityMinecart$EnumMinecartType.COMMAND_BLOCK && a2.posY * a2.posY + a2.prevPosX * a2.prevPosX > 0.01 && a2.ridingEntity == null && a.riddenByEntity == null) {
                a.copyLocationAndAnglesFrom(a2);
            }
            Entity entity = a;
            double a3 = entity.lastTickPosX - a2.lastTickPosX;
            double a4 = entity.posZ - a2.posZ;
            double d2 = a3;
            double d3 = a4;
            double a5 = d2 * d2 + d3 * d3;
            if (d >= (double)1.0E-4f) {
                double d4;
                a5 = MathHelper.sqrt_double(a5);
                a3 /= a5;
                a4 /= a5;
                double a6 = 1.0 / a5;
                if (d4 > 1.0) {
                    a6 = 1.0;
                }
                a3 *= a6;
                a4 *= a6;
                a3 *= (double)0.1f;
                a4 *= (double)0.1f;
                a3 *= (double)(1.0f - a2.rotationPitch);
                a4 *= (double)(1.0f - a2.rotationPitch);
                a3 *= 0.5;
                a4 *= 0.5;
                if (a instanceof EntityMinecart) {
                    Vec3 a7;
                    Entity entity2 = a;
                    double a8 = entity2.lastTickPosX - a2.lastTickPosX;
                    double a9 = entity2.posZ - a2.posZ;
                    Vec3 a10 = new Vec3(a8, 0.0, a9).normalize();
                    if (Math.abs(a10.squareDistanceTo(a7 = new Vec3(MathHelper.sqrt_float(a2.prevDistanceWalkedModified * (float)Math.PI / 180.0f), 0.0, MathHelper.cos(a2.prevDistanceWalkedModified * (float)Math.PI / 180.0f)).normalize())) < (double)0.8f) {
                        return;
                    }
                    Entity entity3 = a;
                    double a11 = entity3.posY + a2.posY;
                    double a12 = entity3.prevPosX + a2.prevPosX;
                    if (((EntityMinecart)entity3).getMinecartType() == EntityMinecart$EnumMinecartType.FURNACE && a2.getMinecartType() != EntityMinecart$EnumMinecartType.FURNACE) {
                        Entity entity4 = a;
                        EntityMinecart entityMinecart = a2;
                        entityMinecart.posY *= (double)0.2f;
                        entityMinecart.prevPosX *= (double)0.2f;
                        a2.addVelocity(entity4.posY - a3, 0.0, a.prevPosX - a4);
                        entity4.posY *= (double)0.95f;
                        entity4.prevPosX *= (double)0.95f;
                        return;
                    }
                    if (((EntityMinecart)a).getMinecartType() != EntityMinecart$EnumMinecartType.FURNACE && a2.getMinecartType() == EntityMinecart$EnumMinecartType.FURNACE) {
                        EntityMinecart entityMinecart = a2;
                        Entity entity5 = a;
                        entity5.posY *= (double)0.2f;
                        entity5.prevPosX *= (double)0.2f;
                        a.addVelocity(entityMinecart.posY + a3, 0.0, a2.prevPosX + a4);
                        entityMinecart.posY *= (double)0.95f;
                        entityMinecart.prevPosX *= (double)0.95f;
                        return;
                    }
                    EntityMinecart entityMinecart = a2;
                    a2.posY *= (double)0.2f;
                    entityMinecart.prevPosX *= (double)0.2f;
                    entityMinecart.addVelocity((a11 /= 2.0) - a3, 0.0, (a12 /= 2.0) - a4);
                    Entity entity6 = a;
                    entity6.posY *= (double)0.2f;
                    a.prevPosX *= (double)0.2f;
                    entity6.addVelocity(a11 + a3, 0.0, a12 + a4);
                    return;
                }
                a2.addVelocity(-a3, 0.0, -a4);
                a.addVelocity(a3 / 4.0, 0.0, a4 / 4.0);
            }
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public Vec3 func_70495_a(double a, double a2, double a3, double a4) {
        EntityMinecart entityMinecart;
        void a5;
        IBlockState a6;
        EntityMinecart a7;
        int a8 = MathHelper.floor_double(a);
        int a9 = MathHelper.floor_double(a2);
        int a10 = MathHelper.floor_double(a3);
        if (BlockRailBase.canPlaceBlockAt(a7.worldObj, new BlockPos(a8, a9 - 1, a10))) {
            --a9;
        }
        if (!BlockRailBase.isRailBlock(a6 = a7.worldObj.getBlockState(new BlockPos(a8, a9, a10)))) return null;
        IBlockState iBlockState = a6;
        BlockRailBase$EnumRailDirection a11 = (BlockRailBase$EnumRailDirection)((Object)iBlockState.getValue(((BlockRailBase)iBlockState.getBlock()).getShapeProperty()));
        a2 = a9;
        if (a11.isAscending()) {
            a2 = a9 + 1;
        }
        int[][] nArray = matrix[a11.getMetadata()];
        void v1 = a5;
        double a12 = nArray[1][0] - v1[0][0];
        double a13 = nArray[1][2] - a5[0][2];
        double d = a12;
        double d2 = a13;
        double a14 = Math.sqrt(d * d + d2 * d2);
        a += (a12 /= a14) * a4;
        a3 += (a13 /= a14) * a4;
        if (v1[0][1] != false) {
            if (MathHelper.floor_double(a) - a8 == a5[0][0]) {
                if (MathHelper.floor_double(a3) - a10 == a5[0][2]) {
                    entityMinecart = a7;
                    return entityMinecart.func_70489_a(a, a2 += (double)a5[0][1], a3);
                }
            }
        }
        if (a5[1][1] != false) {
            if (MathHelper.floor_double(a) - a8 == a5[1][0]) {
                if (MathHelper.floor_double(a3) - a10 == a5[1][2]) {
                    a2 += (double)a5[1][1];
                }
            }
        }
        entityMinecart = a7;
        return entityMinecart.func_70489_a(a, a2, a3);
    }

    public double getMaximumSpeed() {
        return 0.0;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void readEntityFromNBT(NBTTagCompound a) {
        block5: {
            block6: {
                if (!a.getBoolean("CustomDisplayTile")) break block5;
                v0 = a;
                a = v0.getInteger("DisplayData");
                if (!v0.hasKey("DisplayTile", 8)) break block6;
                a = Block.getBlockFromName(a.getString("DisplayTile"));
                if (a == null) {
                    a.func_174899_a(Blocks.obsidian.getDefaultState());
                } else {
                    a.func_174899_a(a.getStateById(a));
                }
                ** GOTO lbl21
            }
            a = Block.getBlockById(a.getInteger("DisplayTile"));
            v1 = a;
            if (a == null) {
                v1.func_174899_a(Blocks.obsidian.getDefaultState());
                v2 = a;
            } else {
                v1.func_174899_a(a.getStateById(a));
lbl21:
                // 3 sources

                v2 = a;
            }
            v2.setDisplayTileOffset(a.getInteger("DisplayOffset"));
        }
        if (a.hasKey("CustomName", 8) && a.getString("CustomName").length() > 0) {
            a.entityName = a.getString("CustomName");
        }
    }

    public void setRollingDirection(int a) {
        EntityMinecart a2;
        a2.dataWatcher.addObject(18, a);
    }

    @Override
    public boolean canBePushed() {
        return true;
    }

    @Override
    public void setPositionAndRotation2(double a, double a2, double a3, float a4, float a5, int a6, boolean a7) {
        EntityMinecart a8;
        EntityMinecart entityMinecart = a8;
        EntityMinecart entityMinecart2 = a8;
        EntityMinecart entityMinecart3 = a8;
        entityMinecart3.minecartYaw = a;
        entityMinecart3.velocityX = a2;
        entityMinecart2.minecartZ = a3;
        entityMinecart2.minecartX = a4;
        a8.velocityY = a5;
        entityMinecart.turnProgress = a6 + 2;
        entityMinecart.posY = a8.velocityZ;
        entityMinecart.motionZ = entityMinecart.minecartY;
        entityMinecart.prevPosX = entityMinecart.minecartPitch;
    }

    @Override
    public boolean canBeCollidedWith() {
        return false;
    }

    @Override
    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public void setDisplayTileOffset(int n) {
        void a;
        EntityMinecart a2;
        EntityMinecart entityMinecart = a2;
        entityMinecart.getDataWatcher().addObject(21, (int)a);
        entityMinecart.setHasDisplayTile(true);
    }

    public void setDamage(float a) {
        EntityMinecart a2;
        a2.dataWatcher.addObject(19, Float.valueOf(a));
    }

    public boolean hasDisplayTile() {
        EntityMinecart a;
        if (!a.addedToChunk) {
            return true;
        }
        return false;
    }

    public IBlockState getDisplayTile() {
        EntityMinecart a;
        if (!a.canTriggerWalking()) {
            return a.getDefaultDisplayTile();
        }
        return Block.getStateFromMeta(a.getDataWatcher().getWatchableObjectInt(20));
    }

    @Override
    public void writeEntityToNBT(NBTTagCompound a) {
        EntityMinecart a2;
        if (a2.canTriggerWalking()) {
            a.setBoolean("CustomDisplayTile", true);
            IBlockState a3 = a2.getDisplayTile();
            ResourceLocation a4 = (ResourceLocation)Block.blockRegistry.getNameForObject(a3.getBlock());
            a.setString("DisplayTile", a4 == null ? "" : a4.getResourcePath());
            NBTTagCompound nBTTagCompound = a;
            nBTTagCompound.setInteger("DisplayData", a3.getBlock().getStateId(a3));
            nBTTagCompound.setInteger("DisplayOffset", a2.getRollingDirection());
        }
        if (a2.entityName != null && a2.entityName.length() > 0) {
            a.setString("CustomName", a2.entityName);
        }
    }

    public IBlockState getDefaultDisplayTile() {
        return Blocks.obsidian.getDefaultState();
    }

    @Override
    public void entityInit() {
        EntityMinecart a;
        EntityMinecart entityMinecart = this;
        entityMinecart.setRollingDirection(-entityMinecart.getDefaultDisplayTileOffset());
        entityMinecart.setRollingAmplitude(10);
        EntityMinecart entityMinecart2 = a;
        entityMinecart2.setDamage(entityMinecart.getDamage() + entityMinecart2.getDamage() * 10.0f);
    }

    public void setHasDisplayTile(boolean a) {
        EntityMinecart a2;
        a2.getDataWatcher().addObject(22, (byte)(a ? (char)'\u0001' : '\u0000'));
    }

    @Override
    public AxisAlignedBB getCollisionBox(Entity a) {
        if (a.isWet()) {
            return a.getEntityBoundingBox();
        }
        return null;
    }

    public int getRollingAmplitude() {
        return 6;
    }

    public void killMinecart(DamageSource a) {
        EntityMinecart a2;
        EntityMinecart entityMinecart = a2;
        entityMinecart.applyDrag();
        if (entityMinecart.worldObj.getGameRules().getBoolean("doEntityDrops")) {
            ItemStack a3 = new ItemStack(Items.rabbit_hide, 1);
            if (a2.entityName != null) {
                a3.setStackDisplayName(a2.entityName);
            }
            a2.entityDropItem(a3, 0.0f);
        }
    }

    public static void performHurtAnimation() {
        int[][][] nArrayArray = new int[10][][];
        int[][] nArrayArray2 = new int[2][];
        int[] nArray = new int[3];
        nArray[0] = 0;
        nArray[1] = 0;
        nArray[2] = -1;
        nArrayArray2[0] = nArray;
        int[] nArray2 = new int[3];
        nArray2[0] = 0;
        nArray2[1] = 0;
        nArray2[2] = 1;
        nArrayArray2[1] = nArray2;
        nArrayArray[0] = nArrayArray2;
        int[][] nArrayArray3 = new int[2][];
        int[] nArray3 = new int[3];
        nArray3[0] = -1;
        nArray3[1] = 0;
        nArray3[2] = 0;
        nArrayArray3[0] = nArray3;
        int[] nArray4 = new int[3];
        nArray4[0] = 1;
        nArray4[1] = 0;
        nArray4[2] = 0;
        nArrayArray3[1] = nArray4;
        nArrayArray[1] = nArrayArray3;
        int[][] nArrayArray4 = new int[2][];
        int[] nArray5 = new int[3];
        nArray5[0] = -1;
        nArray5[1] = -1;
        nArray5[2] = 0;
        nArrayArray4[0] = nArray5;
        int[] nArray6 = new int[3];
        nArray6[0] = 1;
        nArray6[1] = 0;
        nArray6[2] = 0;
        nArrayArray4[1] = nArray6;
        nArrayArray[2] = nArrayArray4;
        int[][] nArrayArray5 = new int[2][];
        int[] nArray7 = new int[3];
        nArray7[0] = -1;
        nArray7[1] = 0;
        nArray7[2] = 0;
        nArrayArray5[0] = nArray7;
        int[] nArray8 = new int[3];
        nArray8[0] = 1;
        nArray8[1] = -1;
        nArray8[2] = 0;
        nArrayArray5[1] = nArray8;
        nArrayArray[3] = nArrayArray5;
        int[][] nArrayArray6 = new int[2][];
        int[] nArray9 = new int[3];
        nArray9[0] = 0;
        nArray9[1] = 0;
        nArray9[2] = -1;
        nArrayArray6[0] = nArray9;
        int[] nArray10 = new int[3];
        nArray10[0] = 0;
        nArray10[1] = -1;
        nArray10[2] = 1;
        nArrayArray6[1] = nArray10;
        nArrayArray[4] = nArrayArray6;
        int[][] nArrayArray7 = new int[2][];
        int[] nArray11 = new int[3];
        nArray11[0] = 0;
        nArray11[1] = -1;
        nArray11[2] = -1;
        nArrayArray7[0] = nArray11;
        int[] nArray12 = new int[3];
        nArray12[0] = 0;
        nArray12[1] = 0;
        nArray12[2] = 1;
        nArrayArray7[1] = nArray12;
        nArrayArray[5] = nArrayArray7;
        int[][] nArrayArray8 = new int[2][];
        int[] nArray13 = new int[3];
        nArray13[0] = 0;
        nArray13[1] = 0;
        nArray13[2] = 1;
        nArrayArray8[0] = nArray13;
        int[] nArray14 = new int[3];
        nArray14[0] = 1;
        nArray14[1] = 0;
        nArray14[2] = 0;
        nArrayArray8[1] = nArray14;
        nArrayArray[6] = nArrayArray8;
        int[][] nArrayArray9 = new int[2][];
        int[] nArray15 = new int[3];
        nArray15[0] = 0;
        nArray15[1] = 0;
        nArray15[2] = 1;
        nArrayArray9[0] = nArray15;
        int[] nArray16 = new int[3];
        nArray16[0] = -1;
        nArray16[1] = 0;
        nArray16[2] = 0;
        nArrayArray9[1] = nArray16;
        nArrayArray[7] = nArrayArray9;
        int[][] nArrayArray10 = new int[2][];
        int[] nArray17 = new int[3];
        nArray17[0] = 0;
        nArray17[1] = 0;
        nArray17[2] = -1;
        nArrayArray10[0] = nArray17;
        int[] nArray18 = new int[3];
        nArray18[0] = -1;
        nArray18[1] = 0;
        nArray18[2] = 0;
        nArrayArray10[1] = nArray18;
        nArrayArray[8] = nArrayArray10;
        int[][] nArrayArray11 = new int[2][];
        int[] nArray19 = new int[3];
        nArray19[0] = 0;
        nArray19[1] = 0;
        nArray19[2] = -1;
        nArrayArray11[0] = nArray19;
        int[] nArray20 = new int[3];
        nArray20[0] = 1;
        nArray20[1] = 0;
        nArray20[2] = 0;
        nArrayArray11[1] = nArray20;
        nArrayArray[9] = nArrayArray11;
        matrix = nArrayArray;
    }

    @Override
    public void setCustomNameTag(String a) {
        a.entityName = a;
    }

    @Override
    public boolean hasCustomName() {
        EntityMinecart a;
        if (a.entityName != null) {
            return true;
        }
        return false;
    }

    @Override
    public boolean attackEntityFrom(DamageSource a, float a2) {
        EntityMinecart a3;
        if (!a3.worldObj.scheduledUpdatesAreImmediate && !a3.addedToChunk) {
            if (a3.isEntityInvulnerable(a)) {
                return false;
            }
            EntityMinecart entityMinecart = a3;
            EntityMinecart entityMinecart2 = a3;
            entityMinecart2.setRollingDirection(-a3.getDefaultDisplayTileOffset());
            entityMinecart.setRollingAmplitude(10);
            entityMinecart2.setOnFireFromLava();
            entityMinecart.setDamage(entityMinecart.getDamage() + a2 * 10.0f);
            boolean a4 = a.getSourceOfDamage() instanceof EntityPlayer && ((EntityPlayer)a.getSourceOfDamage()).capabilities.isCreativeMode;
            if (a4 || a3.getDamage() > 40.0f) {
                if (a3.ridingEntity != null) {
                    a3.ridingEntity.copyLocationAndAnglesFrom(null);
                }
                if (a4 && !a3.hasCustomName()) {
                    a3.applyDrag();
                } else {
                    a3.killMinecart(a);
                }
            }
            return true;
        }
        return true;
    }

    public void setDead() {
        EntityMinecart entityMinecart;
        EntityMinecart a;
        block25: {
            block24: {
                block23: {
                    BlockPos a2;
                    IBlockState a3;
                    int a4;
                    int a5;
                    block19: {
                        EntityMinecart entityMinecart2;
                        block22: {
                            block21: {
                                block20: {
                                    if (a.getDisplayTileOffset() > 0) {
                                        EntityMinecart entityMinecart3 = a;
                                        entityMinecart3.setRollingAmplitude(entityMinecart3.getDisplayTileOffset() - 1);
                                    }
                                    if (a.getDamage() > 0.0f) {
                                        EntityMinecart entityMinecart4 = a;
                                        entityMinecart4.setDamage(entityMinecart4.getDamage() - 1.0f);
                                    }
                                    if (a.motionY < -64.0) {
                                        a.resetPositionToBB();
                                    }
                                    if (a.worldObj.scheduledUpdatesAreImmediate || !(a.worldObj instanceof WorldServer)) break block19;
                                    EntityMinecart entityMinecart5 = a;
                                    entityMinecart5.worldObj.theProfiler.endStartSection("portal");
                                    MinecraftServer a6 = ((WorldServer)entityMinecart5.worldObj).getMinecraftServer();
                                    EntityMinecart entityMinecart6 = a;
                                    a5 = entityMinecart6.getMaxFallHeight();
                                    if (!entityMinecart6.onGround) break block20;
                                    if (!a6.al()) break block21;
                                    if (a.riddenByEntity == null) {
                                        int n = a.fire;
                                        a.fire = n + 1;
                                        if (n >= a5) {
                                            EntityMinecart entityMinecart7;
                                            EntityMinecart entityMinecart8 = a;
                                            entityMinecart8.fire = a5;
                                            entityMinecart8.portalCounter = entityMinecart8.getMaxInPortalTime();
                                            if (entityMinecart8.worldObj.provider.getAverageGroundLevel() == -1) {
                                                a4 = 0;
                                                entityMinecart7 = a;
                                            } else {
                                                a4 = -1;
                                                entityMinecart7 = a;
                                            }
                                            entityMinecart7.dealFireDamage(a4);
                                        }
                                    }
                                    entityMinecart2 = a;
                                    a.onGround = false;
                                    break block22;
                                }
                                if (a.fire > 0) {
                                    a.fire -= 4;
                                }
                                if (a.fire < 0) {
                                    a.fire = 0;
                                }
                            }
                            entityMinecart2 = a;
                        }
                        if (entityMinecart2.portalCounter > 0) {
                            --a.portalCounter;
                        }
                        a.worldObj.theProfiler.<clinit>();
                    }
                    if (a.worldObj.scheduledUpdatesAreImmediate) {
                        EntityMinecart entityMinecart9 = a;
                        if (a.turnProgress > 0) {
                            double a7 = entityMinecart9.lastTickPosX + (a.minecartYaw - a.lastTickPosX) / (double)a.turnProgress;
                            EntityMinecart entityMinecart10 = a;
                            double a8 = entityMinecart10.motionY + (a.velocityX - a.motionY) / (double)a.turnProgress;
                            EntityMinecart entityMinecart11 = a;
                            double a9 = entityMinecart10.posZ + (entityMinecart11.minecartZ - a.posZ) / (double)a.turnProgress;
                            double a10 = MathHelper.func_181161_i(entityMinecart11.minecartX - (double)a.prevDistanceWalkedModified);
                            entityMinecart10.prevDistanceWalkedModified = (float)((double)entityMinecart10.prevDistanceWalkedModified + a10 / (double)a.turnProgress);
                            entityMinecart10.minecartZ = (float)((double)entityMinecart10.minecartZ + (a.velocityY - (double)a.minecartZ) / (double)a.turnProgress);
                            --entityMinecart10.turnProgress;
                            entityMinecart10.setPosition(a7, a8, a9);
                            entityMinecart10.fall(entityMinecart10.prevDistanceWalkedModified, (float)a.minecartZ);
                            return;
                        }
                        entityMinecart9.setPosition(a.lastTickPosX, a.motionY, a.posZ);
                        EntityMinecart entityMinecart12 = a;
                        entityMinecart12.fall(a.prevDistanceWalkedModified, (float)entityMinecart12.minecartZ);
                        return;
                    }
                    EntityMinecart entityMinecart13 = a;
                    entityMinecart13.posX = entityMinecart13.lastTickPosX;
                    entityMinecart13.isInReverse = entityMinecart13.motionY;
                    entityMinecart13.entityRiderYawDelta = entityMinecart13.posZ;
                    entityMinecart13.motionZ -= (double)0.04f;
                    int a11 = MathHelper.floor_double(entityMinecart13.lastTickPosX);
                    a5 = MathHelper.floor_double(entityMinecart13.motionY);
                    a4 = MathHelper.floor_double(entityMinecart13.posZ);
                    if (BlockRailBase.canPlaceBlockAt(entityMinecart13.worldObj, new BlockPos(a11, a5 - 1, a4))) {
                        --a5;
                    }
                    if (!BlockRailBase.isRailBlock(a3 = a.worldObj.getBlockState(a2 = new BlockPos(a11, a5, a4)))) break block23;
                    IBlockState iBlockState = a3;
                    a.func_180460_a(a2, iBlockState);
                    if (iBlockState.getBlock() != Blocks.oak_fence_gate) break block24;
                    a.onActivatorRailPass(a11, a5, a4, (Boolean)a3.getValue(BlockRailPowered.POWERED));
                    entityMinecart = a;
                    break block25;
                }
                a.onUpdate();
            }
            entityMinecart = a;
        }
        entityMinecart.onEntityUpdate();
        a.minecartZ = 0.0f;
        EntityMinecart entityMinecart14 = a;
        double a12 = a.posX - entityMinecart14.lastTickPosX;
        double a13 = entityMinecart14.entityRiderYawDelta - a.posZ;
        double d = a12;
        double d2 = a13;
        if (d * d + d2 * d2 > 0.001) {
            a.prevDistanceWalkedModified = (float)(MathHelper.abs_max(a13, a12) * 180.0 / Math.PI);
            if (a.isInReverse) {
                a.prevDistanceWalkedModified += 180.0f;
            }
        }
        EntityMinecart entityMinecart15 = a;
        double a14 = MathHelper.sin(entityMinecart15.prevDistanceWalkedModified - entityMinecart15.prevRotationYaw);
        if (a14 < -170.0 || a14 >= 170.0) {
            EntityMinecart entityMinecart16 = a;
            entityMinecart16.prevDistanceWalkedModified += 180.0f;
            entityMinecart16.isInReverse = !entityMinecart16.isInReverse;
        }
        EntityMinecart entityMinecart17 = a;
        EntityMinecart entityMinecart18 = a;
        entityMinecart18.fall(entityMinecart17.prevDistanceWalkedModified, (float)entityMinecart18.minecartZ);
        EntityMinecart entityMinecart19 = a;
        for (Entity a15 : entityMinecart17.worldObj.getCollidingBoundingBoxes(entityMinecart19, entityMinecart19.getEntityBoundingBox().offset(0.2f, 0.0, 0.2f))) {
            if (a15 == a.ridingEntity || !a15.isWet() || !(a15 instanceof EntityMinecart)) continue;
            a15.copyDataFromOld(a);
        }
        if (a.ridingEntity != null && a.ridingEntity.addedToChunk) {
            if (a.ridingEntity.riddenByEntity == a) {
                a.ridingEntity.riddenByEntity = null;
            }
            a.ridingEntity = null;
        }
        a.isInWater();
    }

    public abstract EntityMinecart$EnumMinecartType getMinecartType();

    @Override
    public String getCustomNameTag() {
        EntityMinecart a;
        if (a.entityName != null) {
            return a.entityName;
        }
        return super.getSplashSound();
    }

    @Override
    public void setPosition(double a, double a2, double a3) {
        EntityMinecart a4;
        EntityMinecart entityMinecart = a4;
        EntityMinecart entityMinecart2 = a4;
        a4.lastTickPosX = a;
        entityMinecart2.motionY = a2;
        entityMinecart2.posZ = a3;
        int n = entityMinecart.turnProgress / 2.0f;
        float a6 = entityMinecart.width;
        EntityMinecart entityMinecart3 = a4;
        entityMinecart.setEntityBoundingBox(new AxisAlignedBB(a - (double)n, a2, a3 - (double)n, a + (double)n, a2 + (double)a6, a3 + (double)n));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public IChatComponent getDisplayName() {
        ChatComponentTranslation a3;
        EntityMinecart a2;
        if (a2.hasCustomName()) {
            void a3;
            ChatComponentText chatComponentText = new ChatComponentText(a2.entityName);
            void v0 = a3;
            chatComponentText.getChatStyle().setChatHoverEvent(a2.getHoverEvent());
            v0.getChatStyle().setInsertion(a2.getUniqueID().toString());
            return v0;
        }
        ChatComponentTranslation chatComponentTranslation = a3 = new ChatComponentTranslation(a2.getCustomNameTag(), new Object[0]);
        a3.getChatStyle().setChatHoverEvent(a2.getHoverEvent());
        chatComponentTranslation.getChatStyle().setInsertion(a2.getUniqueID().toString());
        return chatComponentTranslation;
    }

    @Override
    public void setVelocity(double a, double a2, double a3) {
        EntityMinecart a4;
        EntityMinecart entityMinecart = a4;
        entityMinecart.velocityZ = entityMinecart.posY = a;
        EntityMinecart entityMinecart2 = a4;
        entityMinecart2.minecartY = entityMinecart2.motionZ = a2;
        EntityMinecart entityMinecart3 = a4;
        entityMinecart3.minecartPitch = entityMinecart3.prevPosX = a3;
    }

    @Override
    public void onUpdate() {
        EntityMinecart a;
        EntityMinecart entityMinecart = a;
        double a2 = entityMinecart.getMountedYOffset();
        entityMinecart.posY = MathHelper.func_181160_c(entityMinecart.posY, -a2, a2);
        entityMinecart.prevPosX = MathHelper.func_181160_c(entityMinecart.prevPosX, -a2, a2);
        if (entityMinecart.isCollidedHorizontally) {
            EntityMinecart entityMinecart2 = a;
            entityMinecart2.posY *= 0.5;
            entityMinecart2.motionZ *= 0.5;
            entityMinecart2.prevPosX *= 0.5;
        }
        EntityMinecart entityMinecart3 = a;
        EntityMinecart entityMinecart4 = a;
        entityMinecart4.setPositionAndUpdate(entityMinecart3.posY, entityMinecart4.motionZ, a.prevPosX);
        if (!entityMinecart3.isCollidedHorizontally) {
            EntityMinecart entityMinecart5 = a;
            entityMinecart5.posY *= (double)0.95f;
            entityMinecart5.motionZ *= (double)0.95f;
            entityMinecart5.prevPosX *= (double)0.95f;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void func_174899_a(IBlockState iBlockState) {
        void a;
        EntityMinecart a2;
        EntityMinecart entityMinecart = a2;
        entityMinecart.getDataWatcher().addObject(20, Block.getMetaFromState((IBlockState)a));
        entityMinecart.setHasDisplayTile(true);
    }

    public void moveDerailedMinecart() {
        EntityMinecart a;
        EntityMinecart entityMinecart = a;
        entityMinecart.dataWatcher.updateObject(17, new Integer(0));
        entityMinecart.dataWatcher.updateObject(18, new Integer(1));
        entityMinecart.dataWatcher.updateObject(19, new Float(0.0f));
        entityMinecart.dataWatcher.updateObject(20, new Integer(0));
        entityMinecart.dataWatcher.updateObject(21, new Integer(6));
        entityMinecart.dataWatcher.updateObject(22, (byte)0);
    }

    public void applyDrag() {
        EntityMinecart a;
        super.preparePlayerToSpawn();
    }

    public float getDamage() {
        EntityMinecart a;
        return a.dataWatcher.getWatchableObjectFloat(19);
    }

    /*
     * WARNING - void declaration
     */
    public EntityMinecart(World world) {
        super.setWorld((World)a);
        void a;
        EntityMinecart a2;
        a2.noClip = true;
        a2.setAngles(0.98f, 0.7f);
    }

    public int getRollingDirection() {
        EntityMinecart a;
        if (!a.canTriggerWalking()) {
            return a.getRollingAmplitude();
        }
        return a.getDataWatcher().getWatchableObjectInt(21);
    }

    public int getDisplayTileOffset() {
        EntityMinecart a;
        return a.dataWatcher.getWatchableObjectInt(17);
    }

    /*
     * WARNING - void declaration
     */
    public EntityMinecart(World world, double d, double d2, double d3) {
        void a;
        void a2;
        void a3;
        void a4;
        EntityMinecart a5;
        EntityMinecart entityMinecart = a5;
        EntityMinecart entityMinecart2 = a5;
        EntityMinecart entityMinecart3 = a5;
        EntityMinecart entityMinecart4 = a5;
        entityMinecart4((World)a4);
        entityMinecart4.setPosition((double)a3, (double)a2, (double)a);
        entityMinecart3.posY = 0.0;
        entityMinecart3.motionZ = 0.0;
        entityMinecart2.prevPosX = 0.0;
        entityMinecart2.posX = a3;
        entityMinecart.isInReverse = a2;
        entityMinecart.entityRiderYawDelta = d3;
    }

    /*
     * Unable to fully structure code
     */
    public void func_180460_a(BlockPos a, IBlockState a) {
        a.height = 0.0f;
        v0 = a;
        a = v0.func_70489_a(a.lastTickPosX, v0.motionY, a.posZ);
        a.motionY = a.getX();
        a = false;
        a = false;
        a = (BlockRailBase)a.getBlock();
        if (a == Blocks.trapped_chest) {
            a = (Boolean)a.getValue(BlockRailPowered.POWERED);
            a = !a;
        }
        a = 0.0078125;
        a = (BlockRailBase$EnumRailDirection)a.getValue(a.getShapeProperty());
        switch (EntityMinecart$1.field_180037_a[a.ordinal()]) {
            case 1: {
                v1 = a;
                while (false) {
                }
                v1.posY -= 0.0078125;
                v1.motionY += 1.0;
                break;
            }
            case 2: {
                v2 = a;
                v2.posY += 0.0078125;
                v2.motionY += 1.0;
                break;
            }
            case 3: {
                v3 = a;
                v3.prevPosX += 0.0078125;
                v3.motionY += 1.0;
                break;
            }
            case 4: {
                v4 = a;
                v4.prevPosX -= 0.0078125;
                v4.motionY += 1.0;
            }
        }
        var10_9 = EntityMinecart.matrix[a.getMetadata()];
        v5 = a;
        a = var10_9[1][0] - v5[0][0];
        a = (double)(v5[1][2] - a[0][2]);
        v6 = a;
        v7 = a;
        a = Math.sqrt(v6 * v6 + v7 * v7);
        if (a.posY * a + a.prevPosX * a < 0.0) {
            a = -a;
            a = -a;
        }
        a = Math.sqrt(a.posY * a.posY + a.prevPosX * a.prevPosX);
        if (v8 > 2.0) {
            a = 2.0;
        }
        v9 = a;
        v9.posY = a * a / a;
        v9.prevPosX = a * a / a;
        if (a.ridingEntity instanceof EntityLivingBase) {
            a = ((EntityLivingBase)a.ridingEntity).landMovementFactor;
            if (v10 > 0.0) {
                v11 = a;
                a = -Math.sin(v11.ridingEntity.prevDistanceWalkedModified * 3.1415927f / 180.0f);
                a = Math.cos(v11.ridingEntity.prevDistanceWalkedModified * 3.1415927f / 180.0f);
                a = v11.posY * a.posY + a.prevPosX * a.prevPosX;
                if (v12 < 0.01) {
                    v13 = a;
                    v13.posY += a * 0.1;
                    v13.prevPosX += a * 0.1;
                    a = false;
                }
            }
        }
        if (a) {
            a = Math.sqrt(a.posY * a.posY + a.prevPosX * a.prevPosX);
            v14 = a;
            if (v15 < 0.03) {
                v14.posY *= 0.0;
                v16 = a;
                v16.motionZ *= 0.0;
                v16.prevPosX *= 0.0;
            } else {
                v14.posY *= 0.5;
                v17 = a;
                v17.motionZ *= 0.0;
                v17.prevPosX *= 0.5;
            }
        }
        a = 0.0;
        v18 = a;
        a = (double)v18.getY() + 0.5 + (double)a[0][0] * 0.5;
        a = (double)v18.getZ() + 0.5 + (double)a[0][2] * 0.5;
        a = (double)v18.getY() + 0.5 + (double)a[1][0] * 0.5;
        a = (double)v18.getZ() + 0.5 + (double)a[1][2] * 0.5;
        a = a - a;
        a = a - a;
        if (a == 0.0) {
            v19 = a;
            v20 = v19;
            v19.lastTickPosX = (double)a.getY() + 0.5;
            a = v19.posZ - (double)a.getZ();
        } else if (a == 0.0) {
            a.posZ = (double)a.getZ() + 0.5;
            v21 = a;
            v20 = v21;
            a = v21.lastTickPosX - (double)a.getY();
        } else {
            a = a.lastTickPosX - a;
            v22 = a;
            v20 = v22;
            a = v22.posZ - a;
            a = (a * a + a * a) * 2.0;
        }
        v20.lastTickPosX = a + a * a;
        v23 = a;
        v23.posZ = a + a * a;
        v24 = a;
        v24.setPosition(v23.lastTickPosX, v24.motionY, a.posZ);
        a = v23.posY;
        a = v23.prevPosX;
        if (v23.ridingEntity != null) {
            a *= 0.75;
            a *= 0.75;
        }
        v25 = a;
        a = v25.getMountedYOffset();
        a = MathHelper.func_181160_c(a, -a, a);
        a = MathHelper.func_181160_c(a, -a, a);
        v25.setPositionAndUpdate(a, 0.0, a);
        if (a[0][1] == false) ** GOTO lbl-1000
        if (MathHelper.floor_double(a.lastTickPosX) - a.getY() != a[0][0]) ** GOTO lbl-1000
        if (MathHelper.floor_double(a.posZ) - a.getZ() == a[0][2]) {
            v26 = a;
            v27 = v26;
            v28 = a;
            v28.setPosition(v26.lastTickPosX, v28.motionY + (double)a[0][1], a.posZ);
        } else lbl-1000:
        // 3 sources

        {
            if (a[1][1] != false) {
                if (MathHelper.floor_double(a.lastTickPosX) - a.getY() == a[1][0]) {
                    if (MathHelper.floor_double(a.posZ) - a.getZ() == a[1][2]) {
                        v29 = a;
                        v29.setPosition(a.lastTickPosX, v29.motionY + (double)a[1][1], a.posZ);
                    }
                }
            }
            v27 = a;
        }
        v27.<clinit>();
        v30 = a;
        a = v30.func_70489_a(a.lastTickPosX, v30.motionY, a.posZ);
        if (a != null && a != null) {
            a = (a.yCoord - a.yCoord) * 0.05;
            a = Math.sqrt(a.posY * a.posY + a.prevPosX * a.prevPosX);
            if (v31 > 0.0) {
                v32 = a;
                v32.posY = v32.posY / a * (a + a);
                v32.prevPosX = v32.prevPosX / a * (a + a);
            }
            v33 = a;
            v33.setPosition(v33.lastTickPosX, a.yCoord, a.posZ);
        }
        v34 = a;
        a = MathHelper.floor_double(v34.lastTickPosX);
        a = MathHelper.floor_double(v34.posZ);
        if (a != a.getY() || a != a.getZ()) {
            a = Math.sqrt(a.posY * a.posY + a.prevPosX * a.prevPosX);
            a.posY = a * (double)(a - a.getY());
            a.prevPosX = a * (double)(a - a.getZ());
        }
        if (a) {
            a = Math.sqrt(a.posY * a.posY + a.prevPosX * a.prevPosX);
            if (v35 > 0.01) {
                a = 0.06;
                v36 = a;
                v36.posY += a.posY / a * a;
                v36.prevPosX += a.prevPosX / a * a;
                return;
            }
            if (a == BlockRailBase$EnumRailDirection.ASCENDING_WEST) {
                if (a.worldObj.getBlockState(a.down()).getBlock().func_181623_g()) {
                    a.posY = 0.02;
                    return;
                }
                if (a.worldObj.getBlockState(a.west()).getBlock().func_181623_g()) {
                    a.posY = -0.02;
                    return;
                }
            } else if (a == BlockRailBase$EnumRailDirection.ASCENDING_SOUTH) {
                if (a.worldObj.getBlockState(a.north()).getBlock().func_181623_g()) {
                    a.prevPosX = 0.02;
                    return;
                }
                if (a.worldObj.getBlockState(a.south()).getBlock().func_181623_g()) {
                    a.prevPosX = -0.02;
                }
            }
        }
    }

    public int getDefaultDisplayTileOffset() {
        EntityMinecart a;
        return a.dataWatcher.getWatchableObjectInt(18);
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
}

