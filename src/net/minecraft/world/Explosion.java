/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.world;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.MathHelper;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Explosion {
    private final World worldObj;
    private final boolean isFlaming;
    private final double explosionX;
    private final Map playerKnockbackMap;
    private final double explosionY;
    private final Random explosionRNG;
    private final Entity exploder;
    private final double explosionZ;
    private final boolean isSmoking;
    private final float explosionSize;
    private final List affectedBlockPositions;

    /*
     * WARNING - void declaration
     */
    public Explosion(World world, Entity entity, double d, double d2, double d3, float f, boolean bl, boolean bl2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        Explosion a8;
        Explosion explosion = a8;
        Explosion explosion2 = a8;
        Explosion explosion3 = a8;
        Explosion explosion4 = a8;
        Explosion explosion5 = a8;
        a8.explosionRNG = new Random();
        explosion5.affectedBlockPositions = Lists.newArrayList();
        a8.playerKnockbackMap = Maps.newHashMap();
        explosion4.worldObj = a7;
        explosion4.exploder = a6;
        explosion3.explosionSize = a5;
        explosion3.explosionX = a4;
        explosion2.explosionZ = a3;
        explosion2.explosionY = a2;
        explosion.isFlaming = a;
        explosion.isSmoking = bl2;
    }

    /*
     * WARNING - void declaration
     */
    public void doExplosionB(boolean bl) {
        Explosion explosion;
        Explosion a;
        Explosion explosion2 = a;
        this.worldObj.playSoundEffect(explosion2.explosionX, a.explosionZ, a.explosionY, "random.explode", 4.0f, (1.0f + (a.worldObj.rand.nextFloat() - a.worldObj.rand.nextFloat()) * 0.2f) * 0.7f);
        if (explosion2.explosionSize >= 2.0f && a.isSmoking) {
            Explosion explosion3 = a;
            explosion = explosion3;
            a.worldObj.spawnParticle(EnumParticleTypes.LAVA, explosion3.explosionX, a.explosionZ, a.explosionY, 1.0, 0.0, 0.0, new int[0]);
        } else {
            Explosion explosion4 = a;
            explosion = explosion4;
            explosion4.worldObj.spawnParticle(EnumParticleTypes.EXPLOSION_NORMAL, a.explosionX, a.explosionZ, a.explosionY, 1.0, 0.0, 0.0, new int[0]);
        }
        if (explosion.isSmoking) {
            for (BlockPos a2 : a.affectedBlockPositions) {
                void a3;
                Block a4 = a.worldObj.getBlockState(a2).getBlock();
                if (a3 != false) {
                    BlockPos blockPos = a2;
                    double a5 = (float)blockPos.getY() + a.worldObj.rand.nextFloat();
                    Explosion explosion5 = a;
                    double a6 = (float)blockPos.getX() + explosion5.worldObj.rand.nextFloat();
                    double a7 = (float)blockPos.getZ() + a.worldObj.rand.nextFloat();
                    double a8 = a5 - a.explosionX;
                    double a9 = a6 - a.explosionZ;
                    double a10 = a7 - a.explosionY;
                    double d = a8;
                    double d2 = a9;
                    double d3 = a10;
                    double a11 = MathHelper.sqrt_double(d * d + d2 * d2 + d3 * d3);
                    a8 /= a11;
                    a9 /= a11;
                    a10 /= a11;
                    double a12 = 0.5 / (a11 / (double)a.explosionSize + 0.1);
                    a.worldObj.spawnParticle(EnumParticleTypes.VILLAGER_ANGRY, (a5 + a.explosionX * 1.0) / 2.0, (a6 + a.explosionZ * 1.0) / 2.0, (a7 + a.explosionY * 1.0) / 2.0, a8 *= (a12 *= (double)(a.worldObj.rand.nextFloat() * a.worldObj.rand.nextFloat() + 0.3f)), a9 *= a12, a10 *= a12, new int[0]);
                    explosion5.worldObj.spawnParticle(EnumParticleTypes.SLIME, a5, a6, a7, a8, a9, a10, new int[0]);
                }
                if (a4.getMaterial() == Material.clay) continue;
                if (a4.canDropFromExplosion(a)) {
                    Explosion explosion6 = a;
                    BlockPos blockPos = a2;
                    a4.dropBlockAsItemWithChance(explosion6.worldObj, blockPos, explosion6.worldObj.getBlockState(blockPos), 1.0f / a.explosionSize, 0);
                }
                a.worldObj.setBlockState(a2, Blocks.obsidian.getDefaultState(), 3);
                a4.onBlockDestroyedByExplosion(a.worldObj, a2, a);
            }
        }
        if (a.isFlaming) {
            for (BlockPos a2 : a.affectedBlockPositions) {
                if (a.worldObj.getBlockState(a2).getBlock().getMaterial() != Material.clay || !a.worldObj.getBlockState(a2.up()).getBlock().canProvidePower()) continue;
                if (a.explosionRNG.nextInt(3) != 0) continue;
                a.worldObj.setBlockState(a2, Blocks.fire.getDefaultState());
            }
        }
    }

    public static String method1897(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 1 << 3 ^ 1;
        int cfr_ignored_0 = (2 ^ 5) << 3 ^ 1;
        int n5 = 3 << 3;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public EntityLivingBase getExplosivePlacedBy() {
        Explosion a;
        if (a.exploder == null) {
            return null;
        }
        if (a.exploder instanceof EntityTNTPrimed) {
            return ((EntityTNTPrimed)a.exploder).getTntPlacedBy();
        }
        if (a.exploder instanceof EntityLivingBase) {
            return (EntityLivingBase)a.exploder;
        }
        return null;
    }

    public Explosion(World a, Entity a2, double a3, double a4, double a5, float a6, boolean a7, boolean a8, List a9) {
        Explosion a10;
        Explosion explosion = a10;
        explosion(a, a2, a3, a4, a5, a6, a7, a8);
        explosion.affectedBlockPositions.addAll(a9);
    }

    public List getAffectedBlockPositions() {
        Explosion a;
        return a.affectedBlockPositions;
    }

    public Map getPlayerKnockbackMap() {
        Explosion a;
        return a.playerKnockbackMap;
    }

    public void doExplosionA() {
        Explosion a;
        a.affectedBlockPositions.clear();
    }

    public Explosion(World a, Entity a2, double a3, double a4, double a5, float a6, List a7) {
        a8(a, a2, a3, a4, a5, a6, false, true, a7);
        Explosion a8;
    }

    public void func_180342_d() {
        Explosion a;
        int a2;
        int a3;
        int a4;
        HashSet a5 = Sets.newHashSet();
        int a6 = 16;
        int n = a4 = 0;
        while (true) {
            if (n >= 16) break;
            int n2 = a3 = 0;
            while (true) {
                if (n2 >= 16) break;
                int n3 = a2 = 0;
                while (true) {
                    block16: {
                        block15: {
                            if (n3 >= 16) break;
                            if (a4 == 0) break block15;
                            if (a4 == 15 || a3 == 0) break block15;
                            if (a3 == 15 || a2 == 0) break block15;
                            if (a2 != 15) break block16;
                        }
                        double a7 = (float)a4 / 15.0f * 2.0f - 1.0f;
                        double a8 = (float)a3 / 15.0f * 2.0f - 1.0f;
                        double a9 = (float)a2 / 15.0f * 2.0f - 1.0f;
                        double d = a7;
                        double d2 = a8;
                        double d3 = a9;
                        double a10 = Math.sqrt(d * d + d2 * d2 + d3 * d3);
                        a7 /= a10;
                        a8 /= a10;
                        a9 /= a10;
                        Explosion explosion = a;
                        Explosion explosion2 = a;
                        float a11 = explosion.explosionSize * (0.7f + explosion2.worldObj.rand.nextFloat() * 0.6f);
                        double a12 = explosion2.explosionX;
                        double a13 = explosion.explosionZ;
                        double a14 = explosion.explosionY;
                        float a15 = 0.3f;
                        float f = a11;
                        while (f > 0.0f) {
                            block17: {
                                BlockPos a16;
                                block18: {
                                    a16 = new BlockPos(a12, a13, a14);
                                    IBlockState a17 = a.worldObj.getBlockState(a16);
                                    if (a17.getBlock().getMaterial() != Material.clay) {
                                        float f2;
                                        if (a.exploder != null) {
                                            Explosion explosion3 = a;
                                            f2 = a.exploder.getExplosionResistance(explosion3, explosion3.worldObj, a16, a17);
                                        } else {
                                            f2 = a17.getBlock().getExplosionResistance(null);
                                        }
                                        float a18 = f2;
                                        a11 -= (a18 + 0.3f) * 0.3f;
                                    }
                                    if (!(a11 > 0.0f)) break block17;
                                    if (a.exploder == null) break block18;
                                    Explosion explosion4 = a;
                                    if (!a.exploder.verifyExplosion(explosion4, explosion4.worldObj, a16, a17, a11)) break block17;
                                }
                                a5.add(a16);
                            }
                            a12 += a7 * (double)0.3f;
                            a13 += a8 * (double)0.3f;
                            a14 += a9 * (double)0.3f;
                            f = a11 - 0.22500001f;
                        }
                    }
                    n3 = ++a2;
                }
                n2 = ++a3;
            }
            n = ++a4;
        }
        a.affectedBlockPositions.addAll(a5);
        Explosion explosion = a;
        float a22 = explosion.explosionSize * 2.0f;
        a3 = MathHelper.floor_double(explosion.explosionX - (double)a22 - 1.0);
        a2 = MathHelper.floor_double(explosion.explosionX + (double)a22 + 1.0);
        int a19 = MathHelper.floor_double(explosion.explosionZ - (double)a22 - 1.0);
        int a20 = MathHelper.floor_double(explosion.explosionZ + (double)a22 + 1.0);
        int a21 = MathHelper.floor_double(explosion.explosionY - (double)a22 - 1.0);
        int a23 = MathHelper.floor_double(explosion.explosionY + (double)a22 + 1.0);
        List a24 = explosion.worldObj.getCollidingBoundingBoxes(a.exploder, new AxisAlignedBB(a3, a19, a21, a2, a20, a23));
        Vec3 a25 = new Vec3(a.explosionX, a.explosionZ, a.explosionY);
        int a10 = 0;
        int n4 = a10;
        while (n4 < a24.size()) {
            Entity a26 = (Entity)a24.get(a10);
            if (!a26.canTriggerWalking()) {
                double d;
                double a27 = a26.getDistance(a.explosionX, a.explosionZ, a.explosionY) / (double)a22;
                if (d <= 1.0) {
                    Entity entity = a26;
                    double a28 = entity.lastTickPosX - a.explosionX;
                    Entity entity2 = a26;
                    double a29 = entity.motionY + (double)entity2.getEyeHeight() - a.explosionZ;
                    double a30 = entity2.posZ - a.explosionY;
                    double d4 = a28;
                    double d5 = a29;
                    double d6 = a30;
                    double a31 = MathHelper.sqrt_double(d4 * d4 + d5 * d5 + d6 * d6);
                    if (a31 != 0.0) {
                        double a32;
                        a28 /= a31;
                        a29 /= a31;
                        a30 /= a31;
                        Entity entity3 = a26;
                        double a33 = a.worldObj.getBlockDensity(a25, entity3.getEntityBoundingBox());
                        double d7 = a32 = (1.0 - a27) * a33;
                        a26.attackEntityFrom(DamageSource.setExplosionSource(a), (int)((d7 * d7 + a32) / 2.0 * 8.0 * (double)a22 + 1.0));
                        Entity entity4 = a26;
                        double a34 = EnchantmentProtection.func_92092_a(entity4, a32);
                        entity4.posY += a28 * a34;
                        entity4.motionZ += a29 * a34;
                        entity4.prevPosX += a30 * a34;
                        if (entity3 instanceof EntityPlayer && !((EntityPlayer)a26).capabilities.allowFlying) {
                            a.playerKnockbackMap.put((EntityPlayer)a26, new Vec3(a28 * a32, a29 * a32, a30 * a32));
                        }
                    }
                }
            }
            n4 = ++a10;
        }
    }
}

