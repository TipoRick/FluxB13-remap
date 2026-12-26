/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockPortal;
import net.minecraft.block.state.pattern.BlockPattern$PatternHelper;
import net.minecraft.entity.Entity;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EnumFacing$Axis;
import net.minecraft.util.EnumFacing$AxisDirection;
import net.minecraft.util.LongHashMap;
import net.minecraft.util.MathHelper;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.Teleporter$PortalPosition;
import net.minecraft.world.WorldServer;

public class Teleporter {
    private final List destinationCoordinateKeys;
    private final LongHashMap destinationCoordinateCache;
    private final Random random;
    private final WorldServer worldServerInstance;

    /*
     * WARNING - void declaration
     */
    public Teleporter(WorldServer worldServer) {
        void a;
        Teleporter a2;
        Teleporter teleporter = a2;
        Teleporter teleporter2 = a2;
        teleporter2.destinationCoordinateCache = new LongHashMap();
        teleporter.destinationCoordinateKeys = Lists.newArrayList();
        teleporter.worldServerInstance = worldServer;
        Teleporter teleporter3 = a2;
        teleporter.random = new Random(a.getSeed());
    }

    public void placeInPortal(Entity a, float a2) {
        Teleporter a3;
        if (a3.worldServerInstance.provider.getAverageGroundLevel() != 1) {
            if (!a3.placeInExistingPortal(a, a2)) {
                a3.makePortal(a);
                a3.placeInExistingPortal(a, a2);
                return;
            }
        } else {
            int a4;
            Entity entity = a;
            int a5 = MathHelper.floor_double(entity.lastTickPosX);
            int a6 = MathHelper.floor_double(entity.motionY) - 1;
            int a7 = MathHelper.floor_double(entity.posZ);
            int a8 = 1;
            int a9 = 0;
            int n = a4 = -2;
            while (true) {
                int a10;
                if (n > 2) break;
                int n2 = a10 = -2;
                while (true) {
                    int a11;
                    if (n2 > 2) break;
                    int n3 = a11 = -1;
                    while (true) {
                        if (n3 >= 3) break;
                        int a12 = a5 + a10 * a8 + a4 * a9;
                        int a13 = a6 + a11;
                        int a14 = a7 + a10 * a9 - a4 * a8;
                        boolean a15 = a11 < 0;
                        a3.worldServerInstance.setBlockState(new BlockPos(a12, a13, a14), a15 ? Blocks.crafting_table.getDefaultState() : Blocks.obsidian.getDefaultState());
                        n3 = ++a11;
                    }
                    n2 = ++a10;
                }
                n = ++a4;
            }
            Entity entity2 = a;
            a.setLocationAndAngles(a5, a6, a7, a.prevDistanceWalkedModified, 0.0f);
            a.prevPosX = 0.0;
            entity2.motionZ = 0.0;
            entity2.posY = 0.0;
        }
    }

    /*
     * Unable to fully structure code
     */
    public boolean makePortal(Entity a) {
        a = 16;
        a = -1.0;
        v0 = a;
        a = MathHelper.floor_double(v0.lastTickPosX);
        a = MathHelper.floor_double(v0.motionY);
        a = MathHelper.floor_double(v0.posZ);
        a = a;
        a = a;
        a = a;
        a = 0;
        a = a.random.nextInt(4);
        a = new BlockPos$MutableBlockPos();
        v1 = a = a - a;
        while (v1 <= a + a) {
            a = (double)a + 0.5 - a.lastTickPosX;
            v2 = a - a;
            while (v2 <= a + a) {
                a = (double)a + 0.5 - a.posZ;
                v3 = a.worldServerInstance.getMoonPhase() - 1;
                while (v3 >= 0) {
                    if (a.worldServerInstance.isBlockFullCube(a.set(a, a, a))) {
                        v4 = a;
                        while (v4 > 0) {
                            if (!a.worldServerInstance.isBlockFullCube(a.set(a, a - 1, a))) break;
                            v4 = --a;
                        }
                        v5 = a;
                        block4: while (true) {
                            if (v5 >= a + 4) break;
                            a = a % 2;
                            a = 1 - a;
                            if (a % 4 >= 2) {
                                a = -a;
                                a = -a;
                            }
                            v6 = a = 0;
                            while (true) {
                                if (v6 >= 3) break;
                                v7 = a = 0;
                                while (true) {
                                    if (v7 >= 4) break;
                                    v8 = a = -1;
                                    while (true) {
                                        if (v8 >= 4) break;
                                        a = a + (a - 1) * a + a * a;
                                        a = a + a;
                                        var29_36 = a + (a - 1) * a - a * a;
                                        a.set(a, a, (int)a);
                                        if (a < 0 && !a.worldServerInstance.getBlockState(a).getBlock().getMaterial().getCanBurn() || a >= 0 && !a.worldServerInstance.isBlockFullCube(a)) break block4;
                                        v8 = ++a;
                                    }
                                    v7 = ++a;
                                }
                                v6 = ++a;
                            }
                            a = (double)a + 0.5 - a.motionY;
                            v9 = a;
                            v10 = a;
                            v11 = a;
                            a = v9 * v9 + v10 * v10 + v11 * v11;
                            if (a < 0.0 || a < a) {
                                a = a;
                                a = a;
                                a = a;
                                a = a;
                                a = a % 4;
                            }
                            v5 = ++a;
                        }
                    }
                    v3 = --a;
                }
                v2 = ++a;
            }
            v1 = ++a;
        }
        if (a < 0.0) {
            v12 = a = a - a;
            while (v12 <= a + a) {
                a = (double)a + 0.5 - a.lastTickPosX;
                v13 = a - a;
                while (v13 <= a + a) {
                    a = (double)a + 0.5 - a.posZ;
                    v14 = a.worldServerInstance.getMoonPhase() - 1;
                    while (v14 >= 0) {
                        if (a.worldServerInstance.isBlockFullCube(a.set(a, a, a))) {
                            v15 = a;
                            while (v15 > 0) {
                                if (!a.worldServerInstance.isBlockFullCube(a.set(a, a - 1, a))) break;
                                v15 = --a;
                            }
                            v16 = a;
                            block12: while (true) {
                                if (v16 >= a + 2) break;
                                a = a % 2;
                                a = 1 - a;
                                v17 = a = 0;
                                while (true) {
                                    if (v17 >= 4) break;
                                    v18 = a = -1;
                                    while (true) {
                                        if (v18 >= 4) break;
                                        a = a + (a - 1) * a;
                                        a = a + a;
                                        a = a + (a - 1) * a;
                                        a.set(a, a, a);
                                        if (a < 0 && !a.worldServerInstance.getBlockState(a).getBlock().getMaterial().getCanBurn() || a >= 0 && !a.worldServerInstance.isBlockFullCube(a)) break block12;
                                        v18 = ++a;
                                    }
                                    v17 = ++a;
                                }
                                a = (double)a + 0.5 - a.motionY;
                                v19 = a;
                                v20 = a;
                                v21 = a;
                                a = v19 * v19 + v20 * v20 + v21 * v21;
                                if (a < 0.0 || a < a) {
                                    a = a;
                                    a = a;
                                    a = a;
                                    a = a;
                                    a = a % 2;
                                }
                                v16 = ++a;
                            }
                        }
                        v14 = --a;
                    }
                    v13 = ++a;
                }
                v12 = ++a;
            }
        }
        a = a;
        a = a;
        a = a;
        a = a % 2;
        a = 1 - a;
        if (a % 4 >= 2) {
            a = -a;
            a = -a;
        }
        if (a < 0.0) {
            a = a = MathHelper.clamp_int(a, 70, a.worldServerInstance.getMoonPhase() - 10);
            v22 = a = -1;
            while (true) {
                if (v22 > 1) break;
                v23 = a = 1;
                while (true) {
                    if (v23 >= 3) break;
                    v24 = a = -1;
                    while (true) {
                        if (v24 >= 3) break;
                        a = a + (a - 1) * a + a * a;
                        a = a + a;
                        a = a + (a - 1) * a - a * a;
                        a = a < 0 ? 1 : 0;
                        a.worldServerInstance.setBlockState(new BlockPos(a, a, a), a != 0 ? Blocks.crafting_table.getDefaultState() : Blocks.obsidian.getDefaultState());
                        v24 = ++a;
                    }
                    v23 = ++a;
                }
                v22 = ++a;
            }
        }
        a = Blocks.portal.getDefaultState().withProperty(BlockPortal.AXIS, (Comparable)(a != 0 ? EnumFacing$Axis.Y : EnumFacing$Axis.X));
        v25 = a = 0;
        while (true) {
            if (v25 >= 4) break;
            v26 = a = 0;
            while (true) {
                if (v26 >= 4) break;
                v27 = a = -1;
                while (true) {
                    if (v27 >= 4) break;
                    a = a + (a - 1) * a;
                    a = a + a;
                    a = a + (a - 1) * a;
                    if (a == 0) ** GOTO lbl-1000
                    if (a == 3) ** GOTO lbl-1000
                    if (a == -1) ** GOTO lbl-1000
                    if (a == 3) lbl-1000:
                    // 4 sources

                    {
                        v28 = true;
                    } else {
                        v28 = false;
                    }
                    a = v28;
                    v29 = a != false ? Blocks.crafting_table.getDefaultState() : a;
                    a.worldServerInstance.setBlockState(new BlockPos(a, a, a), v29, 2);
                    v27 = ++a;
                }
                v26 = ++a;
            }
            v30 = a = 0;
            while (true) {
                if (v30 >= 4) break;
                v31 = a = -1;
                while (true) {
                    if (v31 >= 4) break;
                    a = a + (a - 1) * a;
                    a = a + a;
                    a = a + (a - 1) * a;
                    a = new BlockPos(a, a, a);
                    v32 = a;
                    v33 = a;
                    v32.worldServerInstance.updateComparatorOutputLevel(v33, v32.worldServerInstance.getBlockState(v33).getBlock());
                    v31 = ++a;
                }
                v30 = ++a;
            }
            v25 = ++a;
        }
        return true;
    }

    public boolean placeInExistingPortal(Entity a, float a2) {
        double d;
        BlockPos a3;
        Teleporter a4;
        int a5 = 128;
        double a6 = -1.0;
        Entity entity = a;
        int a7 = MathHelper.floor_double(entity.lastTickPosX);
        int a8 = MathHelper.floor_double(entity.posZ);
        boolean a9 = true;
        BlockPos a10 = BlockPos.ORIGIN;
        long a11 = ChunkCoordIntPair.chunkXZ2Int(a7, a8);
        if (a4.destinationCoordinateCache.containsItem(a11)) {
            a3 = (Teleporter$PortalPosition)a4.destinationCoordinateCache.remove(a11);
            a6 = 0.0;
            a10 = a3;
            ((Teleporter$PortalPosition)a3).lastUpdateTime = a4.worldServerInstance.getTotalWorldTime();
            a9 = false;
            d = a6;
        } else {
            int a12;
            a3 = new BlockPos(a);
            int n = a12 = -128;
            while (true) {
                int a13;
                if (n > 128) break;
                int n2 = a13 = -128;
                while (true) {
                    if (n2 > 128) break;
                    BlockPos blockPos = a3;
                    BlockPos blockPos2 = blockPos.add(a12, a4.worldServerInstance.getMoonPhase() - 1 - blockPos.getX(), a13);
                    while (blockPos2.getX() >= 0) {
                        BlockPos a14;
                        BlockPos a15 = a14.up();
                        if (a4.worldServerInstance.getBlockState(a14).getBlock() == Blocks.portal) {
                            Teleporter teleporter = a4;
                            while (teleporter.worldServerInstance.getBlockState(a15 = a14.up()).getBlock() == Blocks.portal) {
                                a14 = a15;
                                teleporter = a4;
                            }
                            double a16 = a14.distanceSq(a3);
                            if (a6 < 0.0 || a16 < a6) {
                                a6 = a16;
                                a10 = a14;
                            }
                        }
                        blockPos2 = a15;
                    }
                    n2 = ++a13;
                }
                n = ++a12;
            }
            d = a6;
        }
        if (d >= 0.0) {
            Entity entity2;
            if (a9) {
                Teleporter teleporter = a4;
                Teleporter teleporter2 = a4;
                teleporter.destinationCoordinateCache.add(a11, new Teleporter$PortalPosition(teleporter2, a10, teleporter2.worldServerInstance.getTotalWorldTime()));
                teleporter.destinationCoordinateKeys.add(a11);
            }
            BlockPos blockPos = a10;
            double a17 = (double)blockPos.getY() + 0.5;
            double a18 = (double)blockPos.getX() + 0.5;
            double a19 = (double)blockPos.getZ() + 0.5;
            BlockPattern$PatternHelper a20 = Blocks.portal.func_181089_f(a4.worldServerInstance, a10);
            boolean a21 = a20.getFinger().rotateYCCW().getAxisDirection() == EnumFacing$AxisDirection.POSITIVE;
            double a22 = a20.getFinger().getAxis() == EnumFacing$Axis.Y ? (double)a20.func_181117_a().getZ() : (double)a20.func_181117_a().getY();
            a18 = (double)(a20.func_181117_a().getX() + 1) - a.getPositionVector().yCoord * (double)a20.func_181118_d();
            if (a21) {
                a22 += 1.0;
            }
            if (a20.getFinger().getAxis() == EnumFacing$Axis.Y) {
                a19 = a22 + (1.0 - a.getPositionVector().zCoord) * (double)a20.func_181119_e() * (double)a20.getFinger().rotateYCCW().getAxisDirection().getOffset();
            } else {
                a17 = a22 + (1.0 - a.getPositionVector().zCoord) * (double)a20.func_181119_e() * (double)a20.getFinger().rotateYCCW().getAxisDirection().getOffset();
            }
            float a23 = 0.0f;
            float a24 = 0.0f;
            float a25 = 0.0f;
            float a26 = 0.0f;
            if (a20.getFinger().rotateX() == a.func_181012_aH()) {
                a23 = 1.0f;
                a24 = 1.0f;
                entity2 = a;
            } else if (a20.getFinger().rotateX() == a.func_181012_aH().rotateX()) {
                a23 = -1.0f;
                a24 = -1.0f;
                entity2 = a;
            } else if (a20.getFinger().rotateX() == a.func_181012_aH().rotateYCCW()) {
                a25 = 1.0f;
                a26 = -1.0f;
                entity2 = a;
            } else {
                a25 = -1.0f;
                a26 = 1.0f;
                entity2 = a;
            }
            double a27 = entity2.posY;
            Entity entity3 = a;
            double a28 = entity3.prevPosX;
            entity3.posY = a27 * (double)a23 + a28 * (double)a26;
            entity3.prevPosX = a27 * (double)a25 + a28 * (double)a24;
            entity3.prevDistanceWalkedModified = a2 - (float)(a.func_181012_aH().rotateX().getIndex() * 90) + (float)(a20.getFinger().getIndex() * 90);
            Entity entity4 = a;
            entity3.setLocationAndAngles(a17, a18, a19, entity4.prevDistanceWalkedModified, entity4.stepHeight);
            return true;
        }
        return false;
    }

    public void removeStalePortalLocations(long a) {
        if (a % 100L == 0L) {
            Teleporter a2;
            Iterator a3 = a2.destinationCoordinateKeys.iterator();
            long a4 = a - 300L;
            while (a3.hasNext()) {
                Long a5 = (Long)a3.next();
                Teleporter$PortalPosition a6 = (Teleporter$PortalPosition)a2.destinationCoordinateCache.remove(a5);
                if (a6 != null && a6.lastUpdateTime >= a4) continue;
                a3.remove();
                a2.destinationCoordinateCache.getValueByKey(a5);
            }
        }
    }

    public static String method3225(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 2 << 1;
        int n5 = (2 ^ 5) << 4 ^ 3;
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
}

