/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity;

import java.util.List;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.block.Block$SoundType;
import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.BlockWall;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.command.CommandResultStats;
import net.minecraft.command.CommandResultStats$Type;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.server.CommandBlockLogic$2;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.DataWatcher;
import net.minecraft.entity.Entity$1;
import net.minecraft.entity.Entity$3;
import net.minecraft.entity.Entity$4;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.EnumFacing$AxisDirection;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.ReportedException;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.Explosion;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.MoveEvent;
import today.flux.event.StepEvent;
import today.flux.misc.Class2798;
import today.flux.module.implement.Combat.HitBox;
import today.flux.utility.Wrapper;

public abstract class Entity
implements ICommandSender {
    public double renderDistanceWeight;
    private AxisAlignedBB ZERO_AABB;
    public World worldObj;
    public DataWatcher dataWatcher;
    public boolean preventEntitySpawning;
    public double prevPosX;
    public float rotationYaw;
    private double prevPosY;
    private int nextEntityID;
    public int entityId;
    public float rotationPitch;
    public float prevRotationYaw;
    public float prevRotationPitch;
    public boolean forceSpawn;
    public UUID entityUniqueID;
    private int nextStepDistance;
    public EnumFacing field_181018_ap;
    public double prevPosZ;
    public double posX;
    public double posY;
    public boolean onGround;
    public boolean isCollidedHorizontally;
    public Entity riddenByEntity;
    public int ticksExisted;
    public int fireResistance;
    public Vec3 field_181017_ao;
    public double posZ;
    public float width;
    public boolean isCollidedVertically;
    public boolean isCollided;
    public float height;
    private boolean velocityChanged;
    public boolean isInWeb;
    public double motionX;
    public float prevDistanceWalkedModified;
    public boolean isOutsideBorder;
    private final CommandResultStats cmdResultStats;
    public BlockPos field_181016_an;
    public int fire;
    public int hurtResistantTime;
    public Entity ridingEntity;
    public int chunkCoordX;
    public int chunkCoordY;
    public double motionY;
    public int chunkCoordZ;
    public boolean isDead;
    public int serverPosX;
    public float distanceWalkedModified;
    public boolean noClip;
    public double motionZ;
    private static int serverPosY;
    public boolean inWater;
    private int serverPosZ;
    public int timeUntilPortal;
    public double lastTickPosX;
    public double lastTickPosY;
    private boolean firstUpdate;
    public boolean isImmuneToFire;
    public boolean addedToChunk;
    public float distanceWalkedOnStepModified;
    public Random rand;
    public float fallDistance;
    public int portalCounter;
    public boolean ignoreFrustumCheck;
    public float stepHeight;
    private double lastTickPosZ;
    public float entityCollisionReduction;
    public double entityRiderPitchDelta;
    public boolean isAirBorne;
    public int dimension;
    public boolean inPortal;
    public double entityRiderYawDelta;
    private static final AxisAlignedBB boundingBox;
    public boolean invulnerable;

    public void onKillCommand() {
        Entity a;
        a.onUpdate();
    }

    public void entityInit() {
        Entity a;
        if (a.ridingEntity != null) {
            Entity entity = a;
            entity.ridingEntity.setPosition(entity.lastTickPosX, a.motionY + a.getMountedYOffset() + a.ridingEntity.getYOffset(), a.posZ);
        }
    }

    public void setSilent(boolean a) {
        Entity a2;
        a2.setFlag(1, a);
    }

    public CommandResultStats getCommandStats() {
        Entity a;
        return a.cmdResultStats;
    }

    public void writeToNBT(NBTTagCompound a) {
        Entity a2;
        try {
            NBTTagCompound a3;
            NBTTagCompound nBTTagCompound = a;
            NBTTagCompound nBTTagCompound2 = a;
            NBTTagCompound nBTTagCompound3 = a;
            NBTTagCompound nBTTagCompound4 = a;
            NBTTagCompound nBTTagCompound5 = a;
            double[] dArray = new double[3];
            dArray[0] = a2.lastTickPosX;
            dArray[1] = a2.motionY;
            dArray[2] = a2.posZ;
            a.setTag("Pos", a2.newDoubleNBTList(dArray));
            double[] dArray2 = new double[3];
            dArray2[0] = a2.posY;
            dArray2[1] = a2.motionZ;
            dArray2[2] = a2.prevPosX;
            nBTTagCompound5.setTag("Motion", a2.newDoubleNBTList(dArray2));
            float[] fArray = new float[2];
            fArray[0] = a2.prevDistanceWalkedModified;
            fArray[1] = a2.stepHeight;
            nBTTagCompound5.setTag("Rotation", a2.newFloatNBTList(fArray));
            nBTTagCompound4.setFloat("FallDistance", a2.height);
            nBTTagCompound4.setShort("Fire", (short)a2.serverPosZ);
            nBTTagCompound3.setShort("Air", (short)a2.getEntityId());
            nBTTagCompound3.setBoolean("OnGround", a2.isCollidedHorizontally);
            nBTTagCompound2.setInteger("Dimension", a2.dimension);
            nBTTagCompound2.setBoolean("Invulnerable", a2.firstUpdate);
            nBTTagCompound.setInteger("PortalCooldown", a2.portalCounter);
            nBTTagCompound.setLong("UUIDMost", a2.getUniqueID().getMostSignificantBits());
            a.setLong("UUIDLeast", a2.getUniqueID().getLeastSignificantBits());
            if (a2.getEntityString() != null && a2.getEntityString().length() > 0) {
                NBTTagCompound nBTTagCompound6 = a;
                nBTTagCompound6.setString("CustomName", a2.getEntityString());
                nBTTagCompound6.setBoolean("CustomNameVisible", a2.handleWaterMovement());
            }
            Entity entity = a2;
            entity.cmdResultStats.readStatsFromNBT(a);
            if (entity.isSprinting()) {
                a.setBoolean("Silent", a2.isSprinting());
            }
            Entity entity2 = a2;
            entity2.readEntityFromNBT(a);
            if (entity2.riddenByEntity != null && a2.riddenByEntity.writeToNBTOptional(a3 = new NBTTagCompound())) {
                a.setTag("Riding", a3);
                return;
            }
        }
        catch (Throwable a4) {
            CrashReport a5 = CrashReport.makeCrashReport(a4, "Saving entity NBT");
            CrashReportCategory a6 = a5.makeCategory("Entity being saved");
            a2.addEntityCrashInfo(a6);
            throw new ReportedException(a5);
        }
    }

    public boolean interactAt(EntityPlayer a, Vec3 a2) {
        return false;
    }

    public boolean isOffsetPositionInLiquid(double a, double a2, double a3) {
        Entity a4;
        BlockPos a5 = new BlockPos(a, a2, a3);
        double a6 = a - (double)a5.getY();
        double a7 = a2 - (double)a5.getX();
        double a8 = a3 - (double)a5.getZ();
        if (a4.worldObj.func_147461_a(a4.getEntityBoundingBox()).isEmpty() && !a4.worldObj.isBlockLoaded(a5)) {
            return false;
        }
        int a9 = 3;
        double a10 = 9999.0;
        if (!a4.worldObj.isBlockLoaded(a5.down()) && a6 < a10) {
            a10 = a6;
            a9 = 0;
        }
        if (!a4.worldObj.isBlockLoaded(a5.west()) && 1.0 - a6 < a10) {
            a10 = 1.0 - a6;
            a9 = 1;
        }
        if (!a4.worldObj.isBlockLoaded(a5.east()) && 1.0 - a7 < a10) {
            a10 = 1.0 - a7;
            a9 = 3;
        }
        if (!a4.worldObj.isBlockLoaded(a5.north()) && a8 < a10) {
            a10 = a8;
            a9 = 4;
        }
        if (!a4.worldObj.isBlockLoaded(a5.south()) && 1.0 - a8 < a10) {
            a10 = 1.0 - a8;
            a9 = 5;
        }
        float a11 = a4.rand.nextFloat() * 0.2f + 0.1f;
        if (a9 == 0) {
            a4.posY = -a11;
        }
        if (a9 == 1) {
            a4.posY = a11;
        }
        if (a9 == 3) {
            a4.motionZ = a11;
        }
        if (a9 == 4) {
            a4.prevPosX = -a11;
        }
        if (a9 == 5) {
            a4.prevPosX = a11;
        }
        return true;
    }

    public boolean isSilent() {
        Entity a;
        return a.getFlag(1);
    }

    public void setSneaking(boolean a) {
        Entity a2;
        a2.setFlag(5, a);
    }

    public void preparePlayerToSpawn() {
        a.addedToChunk = true;
    }

    public void setPosition(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        Entity entity2 = a4;
        a4.lastTickPosX = a;
        entity2.motionY = a2;
        entity2.posZ = a3;
        float a5 = entity.fallDistance / 2.0f;
        float a6 = entity.width;
        Entity entity3 = a4;
        entity.setEntityBoundingBox(new AxisAlignedBB(a - (double)a5, a2, a3 - (double)a5, a + (double)a5, a2 + (double)a6, a3 + (double)a5));
    }

    public boolean canTriggerWalking() {
        return false;
    }

    public double getDistanceSq(BlockPos a) {
        Entity a2;
        return a.distanceSqToCenter(a2.lastTickPosX, a2.motionY, a2.posZ);
    }

    public final String getSwimSound() {
        Entity a;
        return EntityList.getEntityString(a);
    }

    public void setSprinting(boolean a) {
        Entity a2;
        a2.setFlag(4, a);
    }

    public void setFlag(int a, boolean a2) {
        Entity a3;
        byte a4 = a3.dataWatcher.getWatchableObjectByte(0);
        if (a2) {
            a3.dataWatcher.addObject(0, (byte)(a4 | 1 << a));
            return;
        }
        a3.dataWatcher.addObject(0, (byte)(a4 & ~(1 << a)));
    }

    public Vec3 getLookVec() {
        return null;
    }

    private void setDead() {
        Entity a;
        Entity entity = a;
        a.lastTickPosX = (entity.getEntityBoundingBox().maxZ + a.getEntityBoundingBox().minX) / 2.0;
        entity.motionY = entity.getEntityBoundingBox().minZ;
        entity.posZ = (entity.getEntityBoundingBox().maxX + a.getEntityBoundingBox().maxY) / 2.0;
    }

    public boolean writeMountToNBT(NBTTagCompound a) {
        Entity a2;
        Entity entity = a2;
        String a3 = entity.getSwimSound();
        if (!entity.addedToChunk && a3 != null && a2.ridingEntity == null) {
            NBTTagCompound nBTTagCompound = a;
            nBTTagCompound.setString("id", a3);
            a2.writeToNBT(nBTTagCompound);
            return true;
        }
        return false;
    }

    public void setCustomNameTag(String a) {
        Entity a2;
        a2.dataWatcher.addObject(2, a);
    }

    public boolean isImmuneToFire() {
        Entity a;
        return a.getAlwaysRenderNameTag();
    }

    public void setRotationYawHead(float a) {
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public IChatComponent getDisplayName() {
        void a;
        Entity a2;
        ChatComponentText chatComponentText = new ChatComponentText(a2.getSplashSound());
        void v0 = a;
        chatComponentText.getChatStyle().setChatHoverEvent(a2.getHoverEvent());
        v0.getChatStyle().setInsertion(a2.getUniqueID().toString());
        return v0;
    }

    public void setEntityId(int a) {
        a.nextStepDistance = a;
    }

    public void setPortal(BlockPos a) {
        Entity a2;
        if (a2.portalCounter > 0) {
            a2.portalCounter = a2.getMaxInPortalTime();
            return;
        }
        if (!a2.worldObj.scheduledUpdatesAreImmediate && !a.equals(a2.field_181016_an)) {
            double a3;
            a2.field_181016_an = a;
            BlockPattern$PatternHelper a4 = Blocks.portal.func_181089_f(a2.worldObj, a);
            double a5 = a4.getFinger().getAxis() == EnumFacing$Axis.Y ? (double)a4.func_181117_a().getZ() : (double)a4.func_181117_a().getY();
            double d = a3 = a4.getFinger().getAxis() == EnumFacing$Axis.Y ? a2.posZ : a2.lastTickPosX;
            double d2 = a5;
            a3 = Math.abs(MathHelper.denormalizeClamp(a3 - (double)(a4.getFinger().rotateYCCW().getAxisDirection() == EnumFacing$AxisDirection.POSITIVE ? 1 : 0), d2, d2 - (double)a4.func_181119_e()));
            double a6 = MathHelper.denormalizeClamp(a2.motionY - 1.0, a4.func_181117_a().getX(), a4.func_181117_a().getX() - a4.func_181118_d());
            Entity entity = a2;
            a2.field_181017_ao = new Vec3(a3, a6, 0.0);
            a2.field_181018_ap = a4.getFinger();
        }
        a2.onGround = true;
    }

    public void onUpdate() {
        Entity entity;
        Entity a;
        block17: {
            block18: {
                block19: {
                    block16: {
                        block12: {
                            Entity entity2;
                            block15: {
                                block14: {
                                    block13: {
                                        Entity entity3 = a;
                                        entity3.worldObj.theProfiler.endStartSection("entityBaseTick");
                                        if (entity3.riddenByEntity != null && a.riddenByEntity.addedToChunk) {
                                            a.riddenByEntity = null;
                                        }
                                        Entity entity4 = a;
                                        entity4.rotationYaw = entity4.prevRotationPitch;
                                        entity4.posX = entity4.lastTickPosX;
                                        entity4.entityRiderPitchDelta = entity4.motionY;
                                        entity4.entityRiderYawDelta = entity4.posZ;
                                        entity4.entityCollisionReduction = entity4.stepHeight;
                                        entity4.prevRotationYaw = entity4.prevDistanceWalkedModified;
                                        if (entity4.worldObj.scheduledUpdatesAreImmediate || !(a.worldObj instanceof WorldServer)) break block12;
                                        Entity entity5 = a;
                                        entity5.worldObj.theProfiler.endStartSection("portal");
                                        MinecraftServer a2 = ((WorldServer)entity5.worldObj).getMinecraftServer();
                                        Entity entity6 = a;
                                        int a3 = entity6.getMaxFallHeight();
                                        if (!entity6.onGround) break block13;
                                        if (!a2.al()) break block14;
                                        if (a.riddenByEntity == null) {
                                            int n = a.fire;
                                            a.fire = n + 1;
                                            if (n >= a3) {
                                                Entity entity7;
                                                int a4;
                                                Entity entity8 = a;
                                                entity8.fire = a3;
                                                entity8.portalCounter = entity8.getMaxInPortalTime();
                                                if (entity8.worldObj.provider.getAverageGroundLevel() == -1) {
                                                    a4 = 0;
                                                    entity7 = a;
                                                } else {
                                                    a4 = -1;
                                                    entity7 = a;
                                                }
                                                entity7.dealFireDamage(a4);
                                            }
                                        }
                                        entity2 = a;
                                        a.onGround = false;
                                        break block15;
                                    }
                                    if (a.fire > 0) {
                                        a.fire -= 4;
                                    }
                                    if (a.fire < 0) {
                                        a.fire = 0;
                                    }
                                }
                                entity2 = a;
                            }
                            if (entity2.portalCounter > 0) {
                                --a.portalCounter;
                            }
                            a.worldObj.theProfiler.<clinit>();
                        }
                        Entity entity9 = a;
                        entity9.performHurtAnimation();
                        entity9.isInWater();
                        if (!entity9.worldObj.scheduledUpdatesAreImmediate) break block16;
                        a.serverPosZ = 0;
                        entity = a;
                        break block17;
                    }
                    if (a.serverPosZ <= 0) break block18;
                    if (!a.isCollided) break block19;
                    Entity entity10 = a;
                    entity10.serverPosZ -= 4;
                    if (entity10.serverPosZ >= 0) break block18;
                    entity = a;
                    a.serverPosZ = 0;
                    break block17;
                }
                if (a.serverPosZ % 20 == 0) {
                    a.attackEntityFrom(DamageSource.onFire, 1.0f);
                }
                --a.serverPosZ;
            }
            entity = a;
        }
        if (entity.canBePushed()) {
            Entity entity11 = a;
            entity11.kill();
            entity11.height *= 0.5f;
        }
        if (a.motionY < -64.0) {
            a.resetPositionToBB();
        }
        if (!a.worldObj.scheduledUpdatesAreImmediate) {
            Entity entity12 = a;
            entity12.setFlag(0, entity12.serverPosZ > 0);
        }
        a.isInWeb = false;
        a.worldObj.theProfiler.<clinit>();
    }

    public boolean isWet() {
        return false;
    }

    public float getCollisionBorderSize() {
        return 0.0f;
    }

    @Override
    public BlockPos getPosition() {
        Entity a;
        return new BlockPos(a.lastTickPosX, a.motionY + 0.5, a.posZ);
    }

    public void moveEntity(double a, double a2, double a3) {
        Entity a4;
        if (a4 == Wrapper.mc.thePlayer && Class2798.speed.isEnabled() && !Class2798.speed.getModeSetting().getValue().contains("AAC")) {
            return;
        }
        Entity entity = a4;
        entity.posY = a;
        entity.motionZ = a2;
        a4.prevPosX = a3;
    }

    public void onEntityUpdate() {
        Entity a;
        BlockPos a2 = new BlockPos(a.getEntityBoundingBox().maxZ + 0.001, a.getEntityBoundingBox().minZ + 0.001, a.getEntityBoundingBox().maxX + 0.001);
        BlockPos a3 = new BlockPos(a.getEntityBoundingBox().minX - 0.001, a.getEntityBoundingBox().minY - 0.001, a.getEntityBoundingBox().maxY - 0.001);
        if (a.worldObj.isAreaLoaded(a2, a3)) {
            int a4;
            int n = a4 = a2.getY();
            while (n <= a3.getY()) {
                int n2 = a2.getX();
                while (n2 <= a3.getX()) {
                    int a5;
                    int n3 = a2.getZ();
                    while (n3 <= a3.getZ()) {
                        int a6;
                        BlockPos a7 = new BlockPos(a4, a5, a6);
                        IBlockState a8 = a.worldObj.getBlockState(a7);
                        try {
                            a8.getBlock().onEntityCollidedWithBlock(a.worldObj, a7, a8, a);
                        }
                        catch (Throwable a9) {
                            CrashReport a10 = CrashReport.makeCrashReport(a9, "Colliding entity with block");
                            CrashReportCategory.addBlockInfo(a10.makeCategory("Block being collided with"), a7, a8);
                            throw new ReportedException(a10);
                        }
                        n3 = ++a6;
                    }
                    n2 = ++a5;
                }
                n = ++a4;
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public boolean isInsideOfMaterial(Material material) {
        void a;
        Entity a2;
        Entity entity = a2;
        double a3 = this.motionY + (double)entity.getEyeHeight();
        BlockPos a4 = new BlockPos(a2.lastTickPosX, a3, a2.posZ);
        IBlockState a5 = entity.worldObj.getBlockState(a4);
        if (a5.getBlock().getMaterial() == a) {
            float a6 = BlockLiquid.getLiquidHeightPercent(a5.getBlock().getStateId(a5)) - 0.11111111f;
            float a7 = (float)(a4.getX() + 1) - a6;
            boolean a8 = a3 < (double)a7;
            if (!a8 && a2 instanceof EntityPlayer) {
                return false;
            }
            return a8;
        }
        return false;
    }

    public void applyEntityCollision(Entity a) {
        Entity a2;
        Entity entity = a;
        a2.setLocationAndAngles(a.lastTickPosX, a.motionY, a.posZ, entity.prevDistanceWalkedModified, entity.stepHeight);
    }

    /*
     * WARNING - void declaration
     */
    public void setPositionAndRotation2(double d, double d2, double d3, float f, float f2, int n, boolean bl) {
        void a;
        void a2;
        void a3;
        void a4;
        Entity a5;
        Entity entity = a5;
        entity.setPosition((double)a4, (double)a3, (double)a2);
        entity.fall(f, (float)a);
        Entity entity2 = a5;
        List a6 = entity.worldObj.getEntitiesWithinAABBExcludingEntity(entity2, entity2.getEntityBoundingBox().addCoord(0.03125, 0.0, 0.03125));
        if (!a6.isEmpty()) {
            double a7 = 0.0;
            for (AxisAlignedBB a8 : a6) {
                AxisAlignedBB axisAlignedBB;
                if (!(axisAlignedBB.minY > a7)) continue;
                a7 = a8.minY;
            }
            a5.setPosition((double)a4, (double)(a3 += a7 - a5.getEntityBoundingBox().minZ), (double)a2);
        }
    }

    public boolean attackEntityFrom(DamageSource a, float a2) {
        Entity a3;
        if (a3.isEntityInvulnerable(a)) {
            return false;
        }
        a3.setOnFireFromLava();
        return false;
    }

    public void setOnFireFromLava() {
        a.preventEntitySpawning = true;
    }

    @Override
    public World getEntityWorld() {
        Entity a;
        return a.worldObj;
    }

    public void setFire(int a) {
    }

    public Vec3 getLook(float a) {
        Entity a2;
        if (a == 1.0f) {
            return new Vec3(a2.lastTickPosX, a2.motionY + (double)a2.getEyeHeight(), a2.posZ);
        }
        Entity entity = a2;
        Entity entity2 = a2;
        double a3 = entity.posX + (entity2.lastTickPosX - a2.posX) * (double)a;
        double a4 = entity2.entityRiderPitchDelta + (a2.motionY - a2.entityRiderPitchDelta) * (double)a + (double)a2.getEyeHeight();
        double a5 = entity.entityRiderYawDelta + (a2.posZ - a2.entityRiderYawDelta) * (double)a;
        return new Vec3(a3, a4, a5);
    }

    public String getSplashSound() {
        Entity a;
        if (a.shouldSetPosAfterLoading()) {
            return a.getEntityString();
        }
        String a2 = EntityList.getEntityString(a);
        if (a2 == null) {
            a2 = "generic";
        }
        return StatCollector.translateToLocal(new StringBuilder().insert(0, "entity.").append(a2).append(".name").toString());
    }

    public boolean isInWater() {
        Entity entity;
        Entity a;
        if (a.worldObj.handleMaterialAcceleration(a.getEntityBoundingBox().offset(0.0, -0.4f, 0.0).addCoord(0.001, 0.001, 0.001), Material.coral, a)) {
            if (!a.isCollidedVertically && !a.isInWeb) {
                a.updateRidden();
            }
            entity = a;
            Entity entity2 = a;
            a.height = 0.0f;
            entity2.isCollidedVertically = true;
            entity2.serverPosZ = 0;
        } else {
            entity = a;
            a.isCollidedVertically = false;
        }
        return entity.isCollidedVertically;
    }

    public boolean isInRangeToRender3d(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        double a5 = entity.lastTickPosX - a;
        double a6 = entity.motionY - a2;
        double a7 = entity.posZ - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return entity.isInRangeToRenderDist(d * d + d2 * d2 + d3 * d3);
    }

    public void extinguish() {
        Entity a;
        a.preparePlayerToSpawn();
    }

    public boolean handleWaterMovement() {
        Entity a;
        if (a.dataWatcher.getWatchableObjectByte(3) == 1) {
            return true;
        }
        return false;
    }

    public int getEntityId() {
        Entity a;
        return a.dataWatcher.getWatchableObjectShort(1);
    }

    public void moveToBlockPosAndAngles(BlockPos a, float a2, float a3) {
        Entity a4;
        a4.setLocationAndAngles((double)a.getY() + 0.5, a.getX(), (double)a.getZ() + 0.5, a2, a3);
    }

    public float getDistanceToEntity(Entity a) {
        Entity a2;
        Entity entity = a2;
        float a3 = (float)(entity.lastTickPosX - a.lastTickPosX);
        float a4 = (float)(entity.motionY - a.motionY);
        float a5 = (float)(entity.posZ - a.posZ);
        float f = a3;
        float f2 = a4;
        float f3 = a5;
        return MathHelper.abs(f * f + f2 * f2 + f3 * f3);
    }

    public double getDistanceSq(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        double a5 = entity.lastTickPosX - a;
        double a6 = entity.motionY - a2;
        double a7 = entity.posZ - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return d * d + d2 * d2 + d3 * d3;
    }

    public int getMaxInPortalTime() {
        return 300;
    }

    public int hashCode() {
        Entity a;
        return a.nextStepDistance;
    }

    public void applyEnchantments(EntityLivingBase a, Entity a2) {
        if (a2 instanceof EntityLivingBase) {
            EnchantmentHelper.applyThornEnchantments((EntityLivingBase)a2, a);
        }
        EnchantmentHelper.applyArthropodEnchantments(a, a2);
    }

    public AxisAlignedBB getCollisionBoundingBox() {
        return null;
    }

    public void kill() {
        Entity a;
        if (!a.isCollided) {
            a.attackEntityFrom(DamageSource.drown, 4.0f);
            a.travelToDimension(15);
        }
    }

    public void resetPositionToBB() {
        Entity a;
        a.preparePlayerToSpawn();
    }

    public void mountEntity(Entity a) {
        Entity a2;
        NBTTagCompound a3 = new NBTTagCompound();
        Entity entity = a;
        entity.writeToNBT(a3);
        Entity entity2 = a2;
        Entity entity3 = a;
        a2.writeEntityToNBT(a3);
        a2.portalCounter = a.portalCounter;
        a2.field_181016_an = entity3.field_181016_an;
        entity2.field_181017_ao = entity3.field_181017_ao;
        entity2.field_181018_ap = entity.field_181018_ap;
    }

    public void readFromNBT(NBTTagCompound a) {
    }

    public void doBlockCollisions() {
        Entity a;
        if (a.worldObj != null) {
            block3: {
                Entity entity;
                Entity entity2 = a;
                while (entity2.motionY > 0.0 && a.motionY < 256.0) {
                    Entity entity3 = a;
                    Entity entity4 = a;
                    entity4.setPosition(entity3.lastTickPosX, entity4.motionY, a.posZ);
                    Entity entity5 = a;
                    if (entity3.worldObj.getEntitiesWithinAABBExcludingEntity(entity5, entity5.getEntityBoundingBox()).isEmpty()) {
                        entity = a;
                        break block3;
                    }
                    Entity entity6 = a;
                    entity2 = entity6;
                    entity6.motionY += 1.0;
                }
                entity = a;
            }
            Entity entity = a;
            entity.prevPosX = 0.0;
            entity.motionZ = 0.0;
            entity.posY = 0.0;
            a.stepHeight = 0.0f;
        }
    }

    public EnumFacing func_181012_aH() {
        Entity a;
        return a.field_181018_ap;
    }

    public boolean isInLava() {
        Entity a;
        return a.handleWaterMovement();
    }

    public boolean interactFirst(EntityPlayer a) {
        return false;
    }

    public String getEntityString() {
        Entity a;
        return a.dataWatcher.getWatchableObjectString(2);
    }

    public Vec3 getPositionEyes(float a) {
        Entity a2;
        if (a == 1.0f) {
            Entity entity = a2;
            return entity.getVectorForRotation(a2.stepHeight, entity.prevDistanceWalkedModified);
        }
        Entity entity = a2;
        Entity entity2 = a2;
        float a3 = entity.entityCollisionReduction + (entity.stepHeight - entity2.entityCollisionReduction) * a;
        Entity entity3 = a2;
        float a4 = entity2.prevRotationYaw + (entity3.prevDistanceWalkedModified - entity3.prevRotationYaw) * a;
        return entity.getVectorForRotation(a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    public void copyLocationAndAnglesFrom(Entity entity) {
        void a;
        Entity a2;
        Entity entity2 = a2;
        entity2.lastTickPosZ = 0.0;
        entity2.prevPosY = 0.0;
        if (entity == null) {
            if (a2.riddenByEntity != null) {
                Entity entity3 = a2;
                Entity entity4 = a2;
                entity3.setLocationAndAngles(a2.riddenByEntity.lastTickPosX, entity3.riddenByEntity.getEntityBoundingBox().minZ + (double)a2.riddenByEntity.width, a2.riddenByEntity.posZ, entity4.prevDistanceWalkedModified, entity4.stepHeight);
                a2.riddenByEntity.ridingEntity = null;
            }
            a2.riddenByEntity = null;
            return;
        }
        if (a2.riddenByEntity != null) {
            a2.riddenByEntity.ridingEntity = null;
        }
        if (a != null) {
            Entity a3;
            Entity entity5 = a3 = a.riddenByEntity;
            while (entity5 != null) {
                if (a3 == a2) {
                    return;
                }
                entity5 = a3.riddenByEntity;
            }
        }
        a2.riddenByEntity = a;
        a.ridingEntity = a2;
    }

    public ItemStack[] getInventory() {
        return null;
    }

    public void dealFireDamage(int a) {
        Entity a2;
        if (!a2.worldObj.scheduledUpdatesAreImmediate && !a2.addedToChunk) {
            Entity entity = a2;
            entity.worldObj.theProfiler.endStartSection("changeDimension");
            MinecraftServer a3 = MinecraftServer.N();
            int a4 = entity.dimension;
            MinecraftServer minecraftServer = a3;
            WorldServer a5 = minecraftServer.a(a4);
            WorldServer a6 = minecraftServer.a(a);
            entity.dimension = a;
            if (a4 == 1) {
                if (a == 1) {
                    a6 = a3.a(0);
                    a2.dimension = 0;
                }
            }
            Entity entity2 = a2;
            a2.worldObj.removeEntity(a2);
            entity2.addedToChunk = false;
            entity2.worldObj.theProfiler.endStartSection("reposition");
            a3.ap().transferEntityToWorld(a2, a4, a5, a6);
            entity2.worldObj.theProfiler.startSection("reloading");
            Entity a7 = EntityList.createEntityByName(EntityList.getEntityString(a2), a6);
            if (a7 != null) {
                a7.mountEntity(a2);
                if (a4 == 1) {
                    if (a == 1) {
                        Entity entity3 = a7;
                        entity3.moveToBlockPosAndAngles(a2.worldObj.getTopSolidOrLiquidBlock(a6.getSpawnPoint()), a7.prevDistanceWalkedModified, entity3.stepHeight);
                    }
                }
                a6.spawnEntityInWorld(a7);
            }
            a2.addedToChunk = true;
            a2.worldObj.theProfiler.<clinit>();
            a5.createBonusChest();
            a6.createBonusChest();
            a2.worldObj.theProfiler.<clinit>();
        }
    }

    public final Vec3 getVectorForRotation(float a, float a2) {
        float a3 = MathHelper.sqrt_float(-a2 * ((float)Math.PI / 180) - (float)Math.PI);
        float a4 = MathHelper.cos(-a2 * ((float)Math.PI / 180) - (float)Math.PI);
        float a5 = -MathHelper.sqrt_float(-a * ((float)Math.PI / 180));
        float a6 = MathHelper.cos(-a * ((float)Math.PI / 180));
        return new Vec3(a4 * a5, a6, a3 * a5);
    }

    public boolean equals(Object a) {
        if (a instanceof Entity) {
            Entity a2;
            if (((Entity)a).nextStepDistance == a2.nextStepDistance) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void setAir(int a) {
        Entity a2;
        if (!a2.isCollided) {
            a2.attackEntityFrom(DamageSource.generic, a);
        }
    }

    public HoverEvent getHoverEvent() {
        Entity a;
        NBTTagCompound a2 = new NBTTagCompound();
        String a3 = EntityList.getEntityString(a);
        a2.setString("id", a.getUniqueID().toString());
        if (a3 != null) {
            a2.setString("type", a3);
        }
        a2.setString("name", a.getSplashSound());
        return new HoverEvent(HoverEvent$Action.SHOW_TEXT, new ChatComponentText(a2.toString()));
    }

    public boolean canBeCollidedWith() {
        Entity a;
        return a.isCollidedVertically;
    }

    public boolean canBePushed() {
        Entity a;
        return a.worldObj.isMaterialInBB(a.getEntityBoundingBox().offset(-0.1f, -0.4f, -0.1f), Material.carpet);
    }

    public boolean shouldSetPosAfterLoading() {
        Entity a;
        if (a.dataWatcher.getWatchableObjectString(2).length() > 0) {
            return true;
        }
        return false;
    }

    public boolean replaceItemInInventory(int a, ItemStack a2) {
        return false;
    }

    public void setInvisible(boolean a) {
        Entity a2;
        a2.setFlag(3, a);
    }

    public boolean isEntityAlive() {
        Entity a;
        return a.getFlag(4);
    }

    public boolean isEntityInsideOpaqueBlock() {
        return true;
    }

    public double getDistanceSqToCenter(BlockPos a) {
        Entity a2;
        return a.distanceSq(a2.lastTickPosX, a2.motionY, a2.posZ);
    }

    public float getExplosionResistance(Explosion a, World a2, BlockPos a3, IBlockState a4) {
        Entity a5;
        return a4.getBlock().getExplosionResistance(a5);
    }

    public void addVelocity(double a, double a2, double a3) {
        Entity a4;
        if (a4 == Wrapper.mc.thePlayer && Class2798.speed.isEnabled() && !Class2798.speed.getModeSetting().getValue().contains("AAC")) {
            return;
        }
        Entity entity = a4;
        entity.posY += a;
        entity.motionZ += a2;
        entity.prevPosX += a3;
        a4.invulnerable = true;
    }

    public boolean isBurning() {
        Entity a;
        if (a.isCollidedVertically || a.worldObj.isBlockPowered(new BlockPos(a.lastTickPosX, a.motionY, a.posZ)) || a.worldObj.isBlockPowered(new BlockPos(a.lastTickPosX, a.motionY + (double)a.width, a.posZ))) {
            return true;
        }
        return false;
    }

    public boolean isRiding() {
        return true;
    }

    public void resetHeight() {
        Entity a;
        Entity entity = a;
        int a2 = MathHelper.floor_double(entity.lastTickPosX);
        int a3 = MathHelper.floor_double(entity.motionY - (double)0.2f);
        int a4 = MathHelper.floor_double(entity.posZ);
        BlockPos a5 = new BlockPos(a2, a3, a4);
        IBlockState a6 = entity.worldObj.getBlockState(a5);
        if (a6.getBlock().getLightValue() != -1) {
            int[] nArray = new int[1];
            nArray[0] = Block.getMetaFromState(a6);
            a.worldObj.spawnParticle(EnumParticleTypes.REDSTONE, a.lastTickPosX + ((double)a.rand.nextFloat() - 0.5) * (double)a.fallDistance, a.getEntityBoundingBox().minZ + 0.1, a.posZ + ((double)a.rand.nextFloat() - 0.5) * (double)a.fallDistance, -a.posY * 4.0, 1.5, -a.prevPosX * 4.0, nArray);
        }
    }

    public boolean getFlag(int a) {
        Entity a2;
        if ((a2.dataWatcher.getWatchableObjectByte(0) & 1 << a) != 0) {
            return true;
        }
        return false;
    }

    public boolean isSneaking() {
        return false;
    }

    public boolean isSprinting() {
        Entity a;
        if (a.dataWatcher.getWatchableObjectByte(4) == 1) {
            return true;
        }
        return false;
    }

    public Entity(World a) {
        a.worldObj = a;
    }

    public void onCollideWithPlayer(EntityPlayer a) {
    }

    public double getDistanceSqToEntity(Entity a) {
        Entity a2;
        Entity entity = a2;
        double a3 = entity.lastTickPosX - a.lastTickPosX;
        double a4 = entity.motionY - a.motionY;
        double a5 = entity.posZ - a.posZ;
        double d = a3;
        double d2 = a4;
        double d3 = a5;
        return d * d + d2 * d2 + d3 * d3;
    }

    public boolean isInvisible() {
        Entity a;
        return a.getFlag(5);
    }

    public void copyDataFromOld(Entity a) {
        Entity a2;
        if (a.ridingEntity != a2 && a.riddenByEntity != a2 && !a.ignoreFrustumCheck && !a2.ignoreFrustumCheck) {
            double d;
            Entity entity = a;
            double a3 = entity.lastTickPosX - a2.lastTickPosX;
            double a4 = entity.posZ - a2.posZ;
            double a5 = MathHelper.atan2(a3, a4);
            if (d >= (double)0.01f) {
                double d2;
                a5 = MathHelper.sqrt_double(a5);
                a3 /= a5;
                a4 /= a5;
                double a6 = 1.0 / a5;
                if (d2 > 1.0) {
                    a6 = 1.0;
                }
                a3 *= a6;
                a4 *= a6;
                a3 *= (double)0.05f;
                a4 *= (double)0.05f;
                a3 *= (double)(1.0f - a2.rotationPitch);
                a4 *= (double)(1.0f - a2.rotationPitch);
                if (a2.ridingEntity == null) {
                    a2.addVelocity(-a3, 0.0, -a4);
                }
                if (a.ridingEntity == null) {
                    a.addVelocity(a3, 0.0, a4);
                }
            }
        }
    }

    public int getPortalCooldown() {
        Entity a;
        return a.nextStepDistance;
    }

    public void spawnRunningParticles() {
    }

    @Override
    public void setCommandStat(CommandResultStats$Type a, int a2) {
        Entity a3;
        a3.cmdResultStats.func_179672_a(a3, a, a2);
    }

    public void func_181013_g(float a) {
    }

    public boolean isEating() {
        Entity a;
        return a.velocityChanged;
    }

    public EnumFacing getHorizontalFacing() {
        Entity a;
        return EnumFacing.getFront(MathHelper.floor_double((double)(a.prevDistanceWalkedModified * 4.0f / 360.0f) + 0.5) & 3);
    }

    public double getDistance(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        double a5 = entity.lastTickPosX - a;
        double a6 = entity.motionY - a2;
        double a7 = entity.posZ - a3;
        double d = a5;
        double d2 = a6;
        double d3 = a7;
        return MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
    }

    private boolean isLiquidPresentInAABB(AxisAlignedBB a) {
        Entity a2;
        if (a2.worldObj.getEntitiesWithinAABBExcludingEntity(a2, a).isEmpty() && !a2.worldObj.checkNoEntityCollision(a)) {
            return true;
        }
        return false;
    }

    public boolean canAttackWithItem() {
        int a;
        Entity a2;
        if (a2.ignoreFrustumCheck) {
            return false;
        }
        BlockPos$MutableBlockPos a3 = new BlockPos$MutableBlockPos(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
        int n = a = 0;
        while (true) {
            if (n >= 8) break;
            Entity entity = a2;
            Entity entity2 = a2;
            int a4 = MathHelper.floor_double(entity.motionY + (double)(((float)((a >> 0) % 2) - 0.5f) * 0.1f) + (double)entity2.getEyeHeight());
            int a5 = MathHelper.floor_double(entity2.lastTickPosX + (double)(((float)((a >> 1) % 2) - 0.5f) * a2.fallDistance * 0.8f));
            int a6 = MathHelper.floor_double(entity.posZ + (double)(((float)((a >> 2) % 2) - 0.5f) * a2.fallDistance * 0.8f));
            if (a3.getY() != a5 || a3.getX() != a4 || a3.getZ() != a6) {
                a3.set(a5, a4, a6);
                if (a2.worldObj.getBlockState(a3).getBlock().canSilkHarvest()) {
                    return true;
                }
            }
            n = ++a;
        }
        return false;
    }

    public double getYOffset() {
        return 0.0;
    }

    public boolean verifyExplosion(Explosion a, World a2, BlockPos a3, IBlockState a4, float a5) {
        return true;
    }

    public void travelToDimension(int a) {
        Entity a2;
        int a3 = a * 20;
        Entity entity = a2;
        if (entity.serverPosZ < (a3 = EnchantmentProtection.getFireTimeForEntity(entity, a3))) {
            a2.serverPosZ = a3;
        }
    }

    public boolean doesEntityNotTriggerPressurePlate() {
        Entity a;
        if (!a.addedToChunk) {
            return true;
        }
        return false;
    }

    public void createRunningParticles() {
    }

    public void onStruckByLightning(EntityLightningBolt entityLightningBolt) {
        Entity a;
        Entity entity = a;
        this.attackEntityFrom(DamageSource.lightningBolt, 5.0f);
        ++entity.serverPosZ;
        if (entity.serverPosZ == 0) {
            a.travelToDimension(8);
        }
    }

    public void setEating(boolean a) {
        Entity a2;
        a2.dataWatcher.addObject(4, (byte)(a ? 1 : 0));
    }

    public Vec3 func_181014_aG() {
        Entity a;
        return new Vec3(a.lastTickPosX, a.motionY, a.posZ);
    }

    @Override
    public String getName() {
        Entity a;
        Object[] objectArray = new Object[7];
        objectArray[0] = a.getClass().getSimpleName();
        objectArray[1] = a.getSplashSound();
        objectArray[2] = a.nextStepDistance;
        objectArray[3] = a.worldObj == null ? "~NULL~" : a.worldObj.getWorldInfo().getGeneratorOptions();
        objectArray[4] = a.lastTickPosX;
        objectArray[5] = a.motionY;
        objectArray[6] = a.posZ;
        return String.format("%s['%s'/%d, l='%s', x=%.2f, y=%.2f, z=%.2f]", objectArray);
    }

    public abstract void setBeenAttacked();

    public void setVelocity(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        a4.setLocationAndAngles(a, a2, a3, entity.prevDistanceWalkedModified, entity.stepHeight);
    }

    public void moveFlying(float a, float a2, float a3) {
        float f;
        float f2 = a;
        float f3 = a2;
        float a4 = f2 * f2 + f3 * f3;
        if (f >= 1.0E-4f) {
            Entity a5;
            float f4;
            a4 = MathHelper.abs(a4);
            if (f4 < 1.0f) {
                a4 = 1.0f;
            }
            a4 = a3 / a4;
            Entity entity = a5;
            float a6 = MathHelper.cos(entity.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            float a7 = MathHelper.sqrt_float(entity.prevDistanceWalkedModified * (float)Math.PI / 180.0f);
            entity.posY += (double)((a *= a4) * a7 - (a2 *= a4) * a6);
            entity.prevPosX += (double)(a2 * a7 + a * a6);
        }
    }

    public void onKillEntity(EntityLivingBase a) {
    }

    public void setSize(float a, float a2) {
        Entity a3;
        Entity entity = a3;
        float a4 = entity.stepHeight;
        float a5 = entity.prevDistanceWalkedModified;
        entity.prevDistanceWalkedModified = (float)((double)entity.prevDistanceWalkedModified + (double)a * 0.15);
        entity.stepHeight = (float)((double)entity.stepHeight - (double)a2 * 0.15);
        entity.stepHeight = MathHelper.clamp_float(entity.stepHeight, -90.0f, 90.0f);
        entity.entityCollisionReduction += a3.stepHeight - a4;
        entity.prevRotationYaw += a3.prevDistanceWalkedModified - a5;
    }

    @Override
    public Vec3 getPositionVector() {
        Entity a;
        return a.field_181017_ao;
    }

    public void updateFallState(double a, boolean a2, Block a3, BlockPos a4) {
        Entity a5;
        if (a2) {
            if (a5.height > 0.0f) {
                Entity entity;
                if (a3 != null) {
                    Entity entity2 = a5;
                    entity = entity2;
                    Entity entity3 = a5;
                    a3.onFallenUpon(entity2.worldObj, a4, entity3, entity3.height);
                } else {
                    Entity entity4 = a5;
                    entity = entity4;
                    entity4.setRotation(entity4.height, 1.0f);
                }
                entity.height = 0.0f;
                return;
            }
        } else if (a < 0.0) {
            a5.height = (float)((double)a5.height - a);
        }
    }

    public int getBrightnessForRender(float a) {
        Entity a2;
        BlockPos a3 = new BlockPos(a2.lastTickPosX, a2.motionY + (double)a2.getEyeHeight(), a2.posZ);
        if (a2.worldObj.isWater(a3)) {
            return a2.worldObj.getCombinedLight(a3, 0);
        }
        return 0;
    }

    public void setAlwaysRenderNameTag(boolean a) {
        Entity a2;
        a2.dataWatcher.addObject(3, (byte)(a ? 1 : 0));
    }

    public int getAir() {
        return 3;
    }

    public void setCurrentItemOrArmor(int a, ItemStack a2) {
    }

    public boolean pushOutOfBlocks(double a, double a2, double a3) {
        Entity a4;
        Entity entity = a4;
        return entity.isLiquidPresentInAABB(entity.getEntityBoundingBox().expand(a, a2, a3));
    }

    public boolean isEntityInvulnerable(DamageSource a) {
        Entity a2;
        if (a2.firstUpdate && a != DamageSource.inWall && !a.isExplosion()) {
            return true;
        }
        return false;
    }

    public void setEntityBoundingBox(AxisAlignedBB a) {
        a.ZERO_AABB = a;
    }

    public boolean isEntityEqual(Entity a) {
        Entity a2;
        if (a2 == a) {
            return true;
        }
        return false;
    }

    public AxisAlignedBB getEntityBoundingBox() {
        Entity a;
        return a.ZERO_AABB;
    }

    public void playStepSound(BlockPos a, Block a2) {
        Entity a3;
        Block$SoundType a4 = a2.soundTypeCloth;
        if (a3.worldObj.getBlockState(a.east()).getBlock() == Blocks.nether_brick_fence) {
            a4 = Blocks.nether_brick_fence.soundTypeCloth;
            a3.playSound(a4.getPlaceSound(), a4.getVolume() * 0.15f, a4.getFrequency());
            return;
        }
        if (!a2.getMaterial().blocksLight()) {
            a3.playSound(a4.getPlaceSound(), a4.getVolume() * 0.15f, a4.getFrequency());
        }
    }

    public void setPositionAndRotation(double a, double a2, double a3, float a4, float a5) {
        double d;
        Entity a6;
        Entity entity = a6;
        entity.posX = entity.lastTickPosX = a;
        Entity entity2 = a6;
        entity2.entityRiderPitchDelta = entity2.motionY = a2;
        Entity entity3 = a6;
        entity3.entityRiderYawDelta = entity3.posZ = a3;
        Entity entity4 = a6;
        entity4.prevRotationYaw = entity4.prevDistanceWalkedModified = a4;
        Entity entity5 = a6;
        entity5.entityCollisionReduction = entity5.stepHeight = a5;
        double a7 = a6.prevRotationYaw - a4;
        if (d < -180.0) {
            a6.prevRotationYaw += 360.0f;
        }
        if (a7 >= 180.0) {
            a6.prevRotationYaw -= 360.0f;
        }
        Entity entity6 = a6;
        entity6.setPosition(a6.lastTickPosX, entity6.motionY, a6.posZ);
        a6.fall(a4, a5);
    }

    public float getRotationYawHead() {
        Entity a;
        if (a instanceof EntityPlayer && Class2798.hitBox.isEnabled()) {
            return HitBox.size.getFloatValue().floatValue();
        }
        return 0.1f;
    }

    public void onChunkLoad() {
        Entity a;
        if (a.riddenByEntity.addedToChunk) {
            a.riddenByEntity = null;
            return;
        }
        Entity entity = a;
        Entity entity2 = a;
        a.posY = 0.0;
        entity2.motionZ = 0.0;
        entity2.prevPosX = 0.0;
        entity.onKillCommand();
        if (entity.riddenByEntity != null) {
            Entity entity3 = a;
            Entity entity4 = entity3;
            entity3.riddenByEntity.entityInit();
            entity3.prevPosY += (double)(a.riddenByEntity.prevDistanceWalkedModified - a.riddenByEntity.prevRotationYaw);
            entity3.lastTickPosZ += (double)(a.riddenByEntity.stepHeight - a.riddenByEntity.entityCollisionReduction);
            while (entity4.prevPosY >= 180.0) {
                Entity entity5 = a;
                entity4 = entity5;
                entity5.prevPosY -= 360.0;
            }
            Entity entity6 = a;
            while (entity6.prevPosY < -180.0) {
                Entity entity7 = a;
                entity6 = entity7;
                entity7.prevPosY += 360.0;
            }
            Entity entity8 = a;
            while (entity8.lastTickPosZ >= 180.0) {
                Entity entity9 = a;
                entity8 = entity9;
                entity9.lastTickPosZ -= 360.0;
            }
            Entity entity10 = a;
            while (entity10.lastTickPosZ < -180.0) {
                Entity entity11 = a;
                entity10 = entity11;
                entity11.lastTickPosZ += 360.0;
            }
            Entity entity12 = a;
            double a2 = entity12.prevPosY * 0.5;
            double a3 = entity12.lastTickPosZ * 0.5;
            float a4 = 10.0f;
            if (a2 > (double)a4) {
                a2 = a4;
            }
            if (a2 < (double)(-a4)) {
                a2 = -a4;
            }
            if (a3 > (double)a4) {
                a3 = a4;
            }
            if (a3 < (double)(-a4)) {
                a3 = -a4;
            }
            Entity entity13 = a;
            entity13.prevPosY -= a2;
            entity13.lastTickPosZ -= a3;
        }
    }

    public void updateRidden() {
        float a;
        float a2;
        int a3;
        float f;
        Entity a4;
        float a5 = MathHelper.sqrt_double(a4.posY * a4.posY * (double)0.2f + a4.motionZ * a4.motionZ + a4.prevPosX * a4.prevPosX * (double)0.2f) * 0.2f;
        if (f > 1.0f) {
            a5 = 1.0f;
        }
        Entity entity = a4;
        entity.playSound(entity.toString(), a5, 1.0f + (a4.rand.nextFloat() - a4.rand.nextFloat()) * 0.4f);
        float a6 = MathHelper.floor_double(entity.getEntityBoundingBox().minZ);
        int n = a3 = 0;
        while ((float)n < 1.0f + a4.fallDistance * 20.0f) {
            Entity entity2 = a4;
            Entity entity3 = a4;
            a2 = (entity2.rand.nextFloat() * 2.0f - 1.0f) * entity3.fallDistance;
            a = (entity2.rand.nextFloat() * 2.0f - 1.0f) * a4.fallDistance;
            entity3.worldObj.spawnParticle(EnumParticleTypes.ENCHANTMENT_TABLE, a4.lastTickPosX + (double)a2, (double)(a6 + 1.0f), a4.posZ + (double)a, a4.posY, a4.motionZ - (double)(a4.rand.nextFloat() * 0.2f), a4.prevPosX, new int[0]);
            n = ++a3;
        }
        int n2 = a3 = 0;
        while ((float)n2 < 1.0f + a4.fallDistance * 20.0f) {
            Entity entity4 = a4;
            Entity entity5 = a4;
            a2 = (entity4.rand.nextFloat() * 2.0f - 1.0f) * entity5.fallDistance;
            a = (entity4.rand.nextFloat() * 2.0f - 1.0f) * a4.fallDistance;
            entity5.worldObj.spawnParticle(EnumParticleTypes.SPELL_MOB_AMBIENT, a4.lastTickPosX + (double)a2, (double)(a6 + 1.0f), a4.posZ + (double)a, a4.posY, a4.motionZ, a4.prevPosX, new int[0]);
            n2 = ++a3;
        }
    }

    public boolean canRenderOnFire() {
        return true;
    }

    public EntityItem dropItem(Item a, int a2) {
        Entity a3;
        return a3.dropItemWithOffset(a, a2, 0.0f);
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem dropItemWithOffset(Item item, int n, float f) {
        void a;
        void a2;
        void a3;
        Entity a4;
        return a4.entityDropItem(new ItemStack((Item)a3, (int)a2, 0), (float)a);
    }

    public void onDataWatcherUpdate(int a) {
        Entity a2;
        a2.dataWatcher.addObject(1, (short)a);
    }

    public boolean isPushedByWater() {
        Entity a;
        if (a.riddenByEntity != null) {
            return true;
        }
        return false;
    }

    public final boolean hasCustomName() {
        Entity a;
        return a.isCollided;
    }

    public float getEyeHeight() {
        Entity a;
        return a.width * 0.85f;
    }

    public boolean getAlwaysRenderNameTag() {
        block3: {
            block4: {
                Entity a;
                boolean a2 = a.worldObj != null && a.worldObj.scheduledUpdatesAreImmediate;
                if (a.isCollided) break block3;
                if (a.serverPosZ > 0) break block4;
                if (!a2) break block3;
                if (!a.getFlag(0)) break block3;
            }
            return true;
        }
        return false;
    }

    public String toString() {
        return "game.neutral.swim.splash";
    }

    public boolean getAlwaysRenderNameTagForRender() {
        return false;
    }

    public abstract void readEntityFromNBT(NBTTagCompound var1);

    public String getCustomNameTag() {
        return "game.neutral.swim";
    }

    public void setRotation(float a, float a2) {
        Entity a3;
        if (a3.ridingEntity != null) {
            a3.ridingEntity.setRotation(a, a2);
        }
    }

    public void setOutsideBorder(boolean a) {
        a.velocityChanged = a;
    }

    public void playSound(String a, float a2, float a3) {
        Entity a4;
        if (!a4.isSprinting()) {
            a4.worldObj.playSoundAtEntity(a4, a, a2, a3);
        }
    }

    public void func_174817_o(Entity a) {
        Entity a2;
        a2.cmdResultStats.func_179671_a(a.getCommandStats());
    }

    public int getMaxFallHeight() {
        return 0;
    }

    public NBTTagCompound getNBTTagCompound() {
        return null;
    }

    public AxisAlignedBB getCollisionBox(Entity a) {
        return null;
    }

    public Entity[] getParts() {
        return null;
    }

    @Override
    public Entity getCommandSenderEntity() {
        Entity a;
        return a;
    }

    public void updateRiderPosition() {
        a.serverPosZ = 0;
    }

    public DataWatcher getDataWatcher() {
        Entity a;
        return a.dataWatcher;
    }

    public void setAngles(float a, float a2) {
        Entity a3;
        if (a != a3.fallDistance || a2 != a3.width) {
            Entity entity = a3;
            float a4 = entity.fallDistance;
            entity.fallDistance = a;
            entity.width = a2;
            Entity entity2 = a3;
            entity.setEntityBoundingBox(new AxisAlignedBB(a3.getEntityBoundingBox().maxZ, a3.getEntityBoundingBox().minZ, a3.getEntityBoundingBox().maxX, a3.getEntityBoundingBox().maxZ + (double)a3.fallDistance, a3.getEntityBoundingBox().minZ + (double)a3.width, a3.getEntityBoundingBox().maxX + (double)a3.fallDistance));
            if (entity.fallDistance > a4 && !a3.isInWeb && !a3.worldObj.scheduledUpdatesAreImmediate) {
                Entity entity3 = a3;
                entity3.setPositionAndUpdate(a4 - entity3.fallDistance, 0.0, a4 - a3.fallDistance);
            }
        }
    }

    public UUID getUniqueID() {
        Entity a;
        return a.entityUniqueID;
    }

    public void performHurtAnimation() {
        Entity a;
        if (a.sendCommandFeedback() && !a.canBeCollidedWith()) {
            a.resetHeight();
        }
    }

    public boolean writeToNBTOptional(NBTTagCompound a) {
        Entity a2;
        Entity entity = a2;
        String a3 = entity.getSwimSound();
        if (!entity.addedToChunk && a3 != null) {
            NBTTagCompound nBTTagCompound = a;
            nBTTagCompound.setString("id", a3);
            a2.writeToNBT(nBTTagCompound);
            return true;
        }
        return false;
    }

    public boolean isOutsideBorder() {
        return true;
    }

    public float getBrightness(float a) {
        Entity a2;
        BlockPos a3 = new BlockPos(a2.lastTickPosX, a2.motionY + (double)a2.getEyeHeight(), a2.posZ);
        if (a2.worldObj.isWater(a3)) {
            return a2.worldObj.getLightBrightness(a3);
        }
        return 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public void fall(float f, float f2) {
        void a;
        Entity a2;
        Entity entity = a2;
        entity.prevDistanceWalkedModified = a % 360.0f;
        entity.stepHeight = f2 % 360.0f;
    }

    public MovingObjectPosition rayTrace(double a, float a2) {
        Entity a3;
        Entity entity = a3;
        Vec3 a4 = entity.getLook(a2);
        Vec3 a5 = entity.getPositionEyes(a2);
        Vec3 a6 = a4.subtract(a5.zCoord * a, a5.yCoord * a, a5.xCoord * a);
        return entity.worldObj.rayTraceBlocks(a4, a6, false, false, true);
    }

    public void handleStatusUpdate(byte a) {
    }

    /*
     * Unable to fully structure code
     */
    public void writeEntityToNBT(NBTTagCompound a) {
        block9: {
            try {
                v0 = a;
                a = v0.getTagList("Pos", 6);
                a = v0.getTagList("Motion", 6);
                var4_5 = v0.getTagList("Rotation", 5);
                v1 = a;
                a.posY = v1.getDoubleAt(0);
                a.motionZ = v1.getDoubleAt(1);
                a.prevPosX = a.getDoubleAt(2);
                if (Math.abs(v2.posY) > 10.0) {
                    a.posY = 0.0;
                }
                if (Math.abs(a.motionZ) > 10.0) {
                    a.motionZ = 0.0;
                }
                if (Math.abs(a.prevPosX) > 10.0) {
                    a.prevPosX = 0.0;
                }
                a.motionX = a.lastTickPosX = a.getDoubleAt(0);
                a.posX = a.lastTickPosX;
                a.lastTickPosY = a.motionY = a.getDoubleAt(1);
                a.entityRiderPitchDelta = a.motionY;
                a.prevPosZ = a.posZ = a.getDoubleAt(2);
                a.entityRiderYawDelta = a.posZ;
                v3 = a;
                v3.prevRotationYaw = v3.prevDistanceWalkedModified = a.getFloatAt(0);
                v4 = a;
                v4.entityCollisionReduction = v4.stepHeight = a.getFloatAt(1);
                v5 = a;
                v6 = a;
                v7 = a;
                v8 = a;
                v9 = a;
                v9.setRotationYawHead(v9.prevDistanceWalkedModified);
                v9.func_181013_g(v9.prevDistanceWalkedModified);
                a.height = v8.getFloat("FallDistance");
                a.serverPosZ = v8.getShort("Fire");
                a.onDataWatcherUpdate(a.getShort("Air"));
                a.isCollidedHorizontally = v7.getBoolean("OnGround");
                v6.dimension = v7.getInteger("Dimension");
                v6.firstUpdate = a.getBoolean("Invulnerable");
                a.portalCounter = v5.getInteger("PortalCooldown");
                if (!v5.hasKey("UUIDMost", 4)) break block9;
                if (!a.hasKey("UUIDLeast", 4)) break block9;
                v10 = a;
                a.entityUniqueID = new UUID(a.getLong("UUIDMost"), a.getLong("UUIDLeast"));
                ** GOTO lbl85
            }
            catch (Throwable a) {
                a = CrashReport.makeCrashReport(a, "Loading entity NBT");
                a = a.makeCategory("Entity being loaded");
                a.addEntityCrashInfo(a);
                throw new ReportedException((CrashReport)a);
            }
        }
        if (a.hasKey("UUID", 8)) {
            a.entityUniqueID = UUID.fromString(a.getString("UUID"));
        }
        v10 = a;
lbl85:
        // 2 sources

        v10.setPosition(a.lastTickPosX, a.motionY, a.posZ);
        v11 = a;
        v11.fall(a.prevDistanceWalkedModified, v11.stepHeight);
        if (a.hasKey("CustomName", 8) && a.getString("CustomName").length() > 0) {
            a.setCustomNameTag(a.getString("CustomName"));
        }
        v12 = a;
        v13 = a;
        v13.setAlwaysRenderNameTag(a.getBoolean("CustomNameVisible"));
        v14 = a;
        v13.cmdResultStats.writeStatsToNBT(v14);
        v12.setEating(v14.getBoolean("Silent"));
        v12.clientUpdateEntityNBT(a);
        if (a.canRenderOnFire()) {
            v15 = a;
            v15.setPosition(a.lastTickPosX, v15.motionY, a.posZ);
            return;
        }
    }

    public boolean hitByEntity(Entity a) {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagList newDoubleNBTList(double ... a) {
        int n;
        NBTTagList a2 = new NBTTagList();
        double[] dArray = a;
        int n2 = a.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a3;
            double d = dArray[n];
            a2.appendTag(new NBTTagDouble((double)a3));
            n3 = ++n;
        }
        return a2;
    }

    public boolean isInRangeToRenderDist(double a) {
        Entity a2;
        double a3 = a2.getEntityBoundingBox().getAverageEdgeLength();
        if (Double.isNaN(a3)) {
            a3 = 1.0;
        }
        double d = a3 = a3 * 64.0 * a2.renderDistanceWeight;
        if (a < d * d) {
            return true;
        }
        return false;
    }

    public boolean isInvisibleToPlayer(EntityPlayer a) {
        Entity a2;
        if (a.isUser()) {
            return false;
        }
        return a2.isInvisible();
    }

    public void setLocationAndAngles(double a, double a2, double a3, float a4, float a5) {
        Entity a6;
        a6.posX = a6.lastTickPosX = a;
        a6.motionX = a6.lastTickPosX;
        a6.entityRiderPitchDelta = a6.motionY = a2;
        a6.lastTickPosY = a6.motionY;
        a6.entityRiderYawDelta = a6.posZ = a3;
        a6.prevPosZ = a6.posZ;
        a6.prevDistanceWalkedModified = a4;
        a6.stepHeight = a5;
        Entity entity = a6;
        entity.setPosition(a6.lastTickPosX, entity.motionY, a6.posZ);
    }

    public void setInWeb() {
        Entity a;
        Entity entity = a;
        entity.inPortal = true;
        entity.height = 0.0f;
    }

    /*
     * WARNING - void declaration
     */
    public void addEntityCrashInfo(CrashReportCategory crashReportCategory) {
        Entity a;
        void a2;
        void v0 = a2;
        void v1 = a2;
        v1.addCrashSectionCallable("Entity Type", new Entity$1(a));
        v1.addCrashSection("Entity ID", a.nextStepDistance);
        v0.addCrashSectionCallable("Entity Name", new CommandBlockLogic$2(a));
        Object[] objectArray = new Object[3];
        objectArray[0] = a.lastTickPosX;
        objectArray[1] = a.motionY;
        objectArray[2] = a.posZ;
        v0.addCrashSection("Entity's Exact location", String.format("%.2f, %.2f, %.2f", objectArray));
        void v3 = a2;
        v3.addCrashSection("Entity's Block location", CrashReportCategory.getCoordinateInfo(MathHelper.floor_double(a.lastTickPosX), MathHelper.floor_double(a.motionY), MathHelper.floor_double(a.posZ)));
        Object[] objectArray2 = new Object[3];
        objectArray2[0] = a.posY;
        objectArray2[1] = a.motionZ;
        objectArray2[2] = a.prevPosX;
        v3.addCrashSection("Entity's Momentum", String.format("%.2f, %.2f, %.2f", objectArray2));
        void v5 = a2;
        v5.addCrashSectionCallable("Entity's Rider", new Entity$3(a));
        v5.addCrashSectionCallable("Entity's Vehicle", new Entity$4(a));
    }

    public boolean isSpectatedByPlayer(EntityPlayerMP a) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagList newFloatNBTList(float ... a) {
        int n;
        NBTTagList a2 = new NBTTagList();
        float[] fArray = a;
        int n2 = a.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a3;
            float f = fArray[n];
            a2.appendTag(new NBTTagFloat((float)a3));
            n3 = ++n;
        }
        return a2;
    }

    public void addToPlayerScore(Entity a, int a2) {
    }

    /*
     * WARNING - void declaration
     */
    public void setWorld(World world) {
        void a;
        Entity a2;
        Entity entity = a2;
        Entity entity2 = a2;
        Entity entity3 = a2;
        a2();
        int n = serverPosY;
        serverPosY = n + 1;
        a2.nextStepDistance = n;
        entity3.renderDistanceWeight = 1.0;
        entity3.ZERO_AABB = boundingBox;
        entity3.fallDistance = 0.6f;
        entity2.width = 1.8f;
        entity2.nextEntityID = 1;
        Entity entity4 = a2;
        entity2.rand = new Random();
        a2.ticksExisted = 1;
        entity.isInWeb = true;
        entity.entityUniqueID = MathHelper.getRandomUuid(a2.rand);
        Entity entity5 = a2;
        entity.cmdResultStats = new CommandResultStats();
        a2.worldObj = a;
        a2.setPosition(0.0, 0.0, 0.0);
        if (world != null) {
            a2.dimension = a.provider.getAverageGroundLevel();
        }
        Entity entity6 = a2;
        a2.dataWatcher = new DataWatcher(a2);
        entity6.dataWatcher.updateObject(0, (byte)0);
        entity6.dataWatcher.updateObject(1, (short)300);
        entity6.dataWatcher.updateObject(3, (byte)0);
        entity6.dataWatcher.updateObject(2, "");
        entity6.dataWatcher.updateObject(4, (byte)0);
        entity6.setBeenAttacked();
    }

    public double getMountedYOffset() {
        Entity a;
        return (double)a.width * 0.75;
    }

    @Override
    public boolean canCommandSenderUseCommand(int a, String a2) {
        return true;
    }

    /*
     * Unable to fully structure code
     */
    public void setPositionAndUpdate(double a, double a, double a) {
        block39: {
            block38: {
                block37: {
                    a = false;
                    a = false;
                    if (a instanceof EntityPlayer && a.getPortalCooldown() == Wrapper.mc.thePlayer.getPortalCooldown()) {
                        a = new MoveEvent(null, a, a, a);
                        SafeRepresenter$RepresentEnum.method238(a);
                        v0 = a;
                        a = v0.isFlag();
                        a = v0.getDoubleValue();
                        a = v0.getDoubleValue3();
                        a = v0.getDoubleValue2();
                        a = v0.isFlag2();
                    }
                    v1 = a;
                    a = v1.getEntityBoundingBox().minZ;
                    if (v1.ignoreFrustumCheck) {
                        v2 = a;
                        v2.setEntityBoundingBox(v2.getEntityBoundingBox().expand(a, a, a));
                        v2.setDead();
                        return;
                    }
                    v3 = a;
                    v3.worldObj.theProfiler.endStartSection("move");
                    a = v3.lastTickPosX;
                    a = v3.motionY;
                    a = v3.posZ;
                    if (v3.inPortal) {
                        v4 = a;
                        v5 = a;
                        v5.inPortal = false;
                        a *= 0.25;
                        a *= 0.05000000074505806;
                        a *= 0.25;
                        v5.posY = 0.0;
                        v4.motionZ = 0.0;
                        v4.prevPosX = 0.0;
                    }
                    a = a;
                    a = a;
                    a = a;
                    a = a.isCollidedHorizontally && (a.isSilent() || a) && a instanceof EntityPlayer;
                    if (a) {
                        a = 0.05;
                        v6 = a;
                        while (v6 != 0.0) {
                            v7 = a;
                            if (!a.worldObj.getEntitiesWithinAABBExcludingEntity(v7, v7.getEntityBoundingBox().expand(a, -1.0, 0.0)).isEmpty()) break;
                            a = a < a && a >= -a ? (a = 0.0) : (a > 0.0 ? a - a : a + a);
                            v6 = a;
                        }
                        v8 = a;
                        while (v8 != 0.0) {
                            v9 = a;
                            if (!a.worldObj.getEntitiesWithinAABBExcludingEntity(v9, v9.getEntityBoundingBox().expand(0.0, -1.0, a)).isEmpty()) break;
                            a = a < a && a >= -a ? (a = 0.0) : (a > 0.0 ? a - a : a + a);
                            v8 = a;
                        }
                        v10 = a;
                        while (v10 != 0.0 && a != 0.0) {
                            v11 = a;
                            if (!a.worldObj.getEntitiesWithinAABBExcludingEntity(v11, v11.getEntityBoundingBox().expand(a, -1.0, a)).isEmpty()) break;
                            v12 = a < a && a >= -a ? (a = 0.0) : (a = a > 0.0 ? a - a : a + a);
                            a = a < a && a >= -a ? (a = 0.0) : (a > 0.0 ? a - a : a + a);
                            v10 = a;
                        }
                    }
                    v13 = a;
                    v14 = a;
                    a = v13.worldObj.getEntitiesWithinAABBExcludingEntity(v14, v14.getEntityBoundingBox().contract(a, a, a));
                    a = v13.getEntityBoundingBox();
                    v15 = var27_18 = a.iterator();
                    while (v15.hasNext()) {
                        var28_20 = (AxisAlignedBB)var27_18.next();
                        v15 = var27_18;
                        a = a.calculateYOffset(a.getEntityBoundingBox(), a);
                    }
                    v16 = a;
                    v16.setEntityBoundingBox(v16.getEntityBoundingBox().expand(0.0, a, 0.0));
                    a = v16.isCollidedHorizontally || a != a && a < 0.0;
                    v17 = a = a.iterator();
                    while (v17.hasNext()) {
                        var29_23 = (AxisAlignedBB)a.next();
                        v17 = a;
                        a = a.calculateXOffset(a.getEntityBoundingBox(), a);
                    }
                    v18 = a;
                    v18.setEntityBoundingBox(v18.getEntityBoundingBox().expand(a, 0.0, 0.0));
                    a = a.iterator();
                    v19 = a;
                    while (v19.hasNext()) {
                        a = (AxisAlignedBB)a.next();
                        v19 = a;
                        a = a.calculateZOffset(a.getEntityBoundingBox(), a);
                    }
                    v20 = a;
                    v20.setEntityBoundingBox(v20.getEntityBoundingBox().expand(0.0, 0.0, a));
                    if (!(v20.distanceWalkedOnStepModified > 0.0f) || !a || a == a && a == a) ** GOTO lbl196
                    a = a;
                    a = a;
                    a = a;
                    v21 = a;
                    a = v21.getEntityBoundingBox();
                    v21.setEntityBoundingBox(a);
                    a = v21.distanceWalkedOnStepModified;
                    v22 = a;
                    a = v21.worldObj.getEntitiesWithinAABBExcludingEntity(v22, v22.getEntityBoundingBox().contract(a, a, a));
                    a = v21.getEntityBoundingBox();
                    a = a.contract(a, 0.0, a);
                    a = a;
                    v23 = var40_36 = a.iterator();
                    while (v23.hasNext()) {
                        a = ((AxisAlignedBB)var40_36.next()).calculateYOffset(a, a);
                        v23 = var40_36;
                    }
                    a = a.expand(0.0, a, 0.0);
                    a = a;
                    v24 = var42_38 = a.iterator();
                    while (v24.hasNext()) {
                        a = ((AxisAlignedBB)var42_38.next()).calculateXOffset(a, a);
                        v24 = var42_38;
                    }
                    a = a.expand(a, 0.0, 0.0);
                    a = a;
                    v25 = var44_40 = a.iterator();
                    while (v25.hasNext()) {
                        var45_41 = (AxisAlignedBB)var44_40.next();
                        v25 = var44_40;
                        a = a.calculateZOffset(a, a);
                    }
                    a = a.expand(0.0, 0.0, a);
                    a = a.getEntityBoundingBox();
                    a = a;
                    v26 = var47_43 = a.iterator();
                    while (v26.hasNext()) {
                        a = ((AxisAlignedBB)var47_43.next()).calculateYOffset(a, a);
                        v26 = var47_43;
                    }
                    a = a.expand(0.0, a, 0.0);
                    a = a;
                    v27 = var49_45 = a.iterator();
                    while (v27.hasNext()) {
                        a = ((AxisAlignedBB)var49_45.next()).calculateXOffset(a, a);
                        v27 = var49_45;
                    }
                    a = a.expand(a, 0.0, 0.0);
                    a = a;
                    v28 = var51_47 = a.iterator();
                    while (v28.hasNext()) {
                        a = ((AxisAlignedBB)var51_47.next()).calculateZOffset(a, a);
                        v28 = var51_47;
                    }
                    a = a.expand(0.0, 0.0, a);
                    v29 = a;
                    v30 = a;
                    a = v29 * v29 + v30 * v30;
                    v31 = a;
                    v32 = a;
                    a = v31 * v31 + v32 * v32;
                    if (a > a) {
                        a = a;
                        a = a;
                        a = -a;
                        v33 = a;
                        a.setEntityBoundingBox(a);
                    } else {
                        a = a;
                        a = a;
                        a = -a;
                        v33 = a;
                        a.setEntityBoundingBox(a);
                    }
                    v34 = var55_50 = v33.iterator();
                    while (v34.hasNext()) {
                        a = ((AxisAlignedBB)var55_50.next()).calculateYOffset(a.getEntityBoundingBox(), a);
                        v34 = var55_50;
                    }
                    v35 = a;
                    v35.setEntityBoundingBox(v35.getEntityBoundingBox().expand(0.0, a, 0.0));
                    v36 = a;
                    v37 = a;
                    v38 = a;
                    v39 = a;
                    if (v36 * v36 + v37 * v37 >= v38 * v38 + v39 * v39) {
                        a = a;
                        a = a;
                        a = a;
                        v40 = a;
                        v41 = v40;
                        v40.setEntityBoundingBox((AxisAlignedBB)a);
                    } else {
                        if (a.isCollidedHorizontally && a == Wrapper.mc.thePlayer) {
                            a = a.getEntityBoundingBox().minZ - a;
                            SafeRepresenter$RepresentEnum.method238(new StepEvent(a));
                        }
lbl196:
                        // 4 sources

                        v41 = a;
                    }
                    v41.worldObj.theProfiler.<clinit>();
                    a.worldObj.theProfiler.endStartSection("rest");
                    a.setDead();
                    a.isAirBorne = a != a || a != a;
                    a.isDead = a != a;
                    a.isCollidedHorizontally = a.isDead && a < 0.0;
                    a.inWater = a.isAirBorne || a.isDead;
                    if (a) {
                        a.isCollidedHorizontally = true;
                    }
                    v42 = a;
                    a = MathHelper.floor_double(v42.lastTickPosX);
                    a = new BlockPos(a, a = MathHelper.floor_double(v42.motionY - 0.20000000298023224), a = MathHelper.floor_double(v42.posZ));
                    a = v42.worldObj.getBlockState(a).getBlock();
                    if (a.getMaterial() == Material.clay && ((a = a.worldObj.getBlockState(a.up()).getBlock()) instanceof BlockFence || a instanceof BlockWall || a instanceof BlockFenceGate)) {
                        a = a;
                        a = a.up();
                    }
                    a.updateFallState(a, a.isCollidedHorizontally, a, a);
                    if (a != a) {
                        a.posY = 0.0;
                    }
                    if (a != a) {
                        a.prevPosX = 0.0;
                    }
                    if (a != a) {
                        a.onLanded(a.worldObj, a);
                    }
                    if (a.isRiding() && !a && a.riddenByEntity == null) {
                        v43 = a;
                        a = v43.lastTickPosX - a;
                        a = v43.motionY - a;
                        a = v43.posZ - a;
                        if (a != Blocks.dropper) {
                            a = 0.0;
                        }
                        if (a != null) {
                            a.onEntityCollidedWithBlock(a.worldObj, a, a);
                        }
                        v44 = a;
                        v45 = a;
                        v46 = a;
                        v44.prevRotationPitch = (float)((double)v44.prevRotationPitch + (double)MathHelper.sqrt_double(v45 * v45 + v46 * v46) * 0.6);
                        v47 = a;
                        v48 = a;
                        v49 = a;
                        v44.distanceWalkedModified = (float)((double)v44.distanceWalkedModified + (double)MathHelper.sqrt_double(v47 * v47 + v48 * v48 + v49 * v49) * 0.6);
                        if (v44.distanceWalkedModified > (float)a.nextEntityID && a.getMaterial() != Material.clay) {
                            v50 = a;
                            v50.nextEntityID = (int)v50.distanceWalkedModified + 1;
                            if (v50.canBeCollidedWith()) {
                                a = MathHelper.sqrt_double(a.posY * a.posY * 0.20000000298023224 + a.motionZ * a.motionZ + a.prevPosX * a.prevPosX * 0.20000000298023224) * 0.35f;
                                if (v51 > 1.0f) {
                                    a = 1.0f;
                                }
                                v52 = a;
                                v52.playSound(v52.getCustomNameTag(), a, 1.0f + (a.rand.nextFloat() - a.rand.nextFloat()) * 0.4f);
                            }
                            a.playStepSound(a, a);
                        }
                    }
                    try {
                        a.onEntityUpdate();
                    }
                    catch (Throwable a) {
                        a = CrashReport.makeCrashReport(a, "Checking entity block collision");
                        a = a.makeCategory("Entity being checked for collision");
                        a.addEntityCrashInfo((CrashReportCategory)a);
                        throw new ReportedException((CrashReport)a);
                    }
                    a = a.isBurning();
                    if (!a.worldObj.isAnyLiquid(a.getEntityBoundingBox().addCoord(0.001, 0.001, 0.001))) break block37;
                    a.setAir(1);
                    if (a) break block38;
                    v53 = a;
                    ++v53.serverPosZ;
                    if (v53.serverPosZ != 0) break block38;
                    v54 = a;
                    a.travelToDimension(8);
                    break block39;
                }
                if (a.serverPosZ <= 0) {
                    a.serverPosZ = -a.ticksExisted;
                }
            }
            v54 = a;
        }
        if (v54 && a.serverPosZ > 0) {
            v55 = a;
            v55.playSound("random.fizz", 0.7f, 1.6f + (a.rand.nextFloat() - a.rand.nextFloat()) * 0.4f);
            v55.serverPosZ = -v55.ticksExisted;
        }
        a.worldObj.theProfiler.<clinit>();
    }

    @Override
    public boolean sendCommandFeedback() {
        Entity a;
        return a.getFlag(3);
    }

    @Override
    public void addChatMessage(IChatComponent a) {
    }

    public boolean isImmuneToExplosions() {
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public EntityItem entityDropItem(ItemStack a, float a2) {
        if (a.itemDamage != 0 && a.getItem() != null) {
            void a3;
            Entity a4;
            Entity entity = a4;
            EntityItem entityItem = new EntityItem(entity.worldObj, entity.lastTickPosX, a4.motionY + (double)a2, a4.posZ, a);
            entityItem.onUpdate();
            void v1 = a3;
            a4.worldObj.spawnEntityInWorld((Entity)v1);
            return v1;
        }
        return null;
    }

    static {
        boundingBox = new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }

    public abstract void clientUpdateEntityNBT(NBTTagCompound var1);
}

