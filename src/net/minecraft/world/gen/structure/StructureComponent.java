/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirectional;
import net.minecraft.block.BlockDoor;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer$1;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemDoor;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.util.BlockPos;
import net.minecraft.util.BlockPos$MutableBlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.MapGenStructureIO;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent$BlockSelector;

public abstract class StructureComponent {
    public EnumFacing coordBaseMode;
    public StructureBoundingBox boundingBox;
    public int componentType;

    public void func_175805_a(World a, StructureBoundingBox a2, Random a3, float a4, int a5, int a6, int a7, int a8, int a9, int a10, IBlockState a11, IBlockState a12, boolean a13) {
        int a14;
        int n = a14 = a6;
        while (n <= a9) {
            int n2 = a5;
            while (n2 <= a8) {
                int a15;
                int n3 = a7;
                while (n3 <= a10) {
                    int a16;
                    StructureComponent a17;
                    if (a3.nextFloat() <= a4 && (!a13 || a17.getBlockStateFromPos(a, a15, a14, a16, a2).getBlock().getMaterial() != Material.clay)) {
                        if (a14 != a6 && a14 != a9 && a15 != a5 && a15 != a8 && a16 != a7 && a16 != a10) {
                            a17.replaceAirAndLiquidDownwards(a, a12, a15, a14, a16, a2);
                        } else {
                            a17.replaceAirAndLiquidDownwards(a, a11, a15, a14, a16, a2);
                        }
                    }
                    n3 = ++a16;
                }
                n2 = ++a15;
            }
            n = ++a14;
        }
    }

    public void buildComponent(StructureComponent a, List a2, Random a3) {
    }

    public void placeDoorCurrentPosition(World a, StructureBoundingBox a2, Random a3, int a4, int a5, int a6, EnumFacing a7) {
        StructureComponent a8;
        BlockPos a9 = new BlockPos(a8.getXWithOffset(a4, a6), a8.getYWithOffset(a5), a8.getZWithOffset(a4, a6));
        if (a2.isVecInside(a9)) {
            ItemDoor.placeDoor(a, a9, a7.rotateY(), Blocks.ice);
        }
    }

    /*
     * WARNING - void declaration
     */
    public NBTTagCompound createStructureBaseNBT() {
        StructureComponent a;
        void a2;
        NBTTagCompound nBTTagCompound = new NBTTagCompound();
        void v0 = a2;
        a2.setString("id", MapGenStructureIO.getStructureComponentName(a));
        v0.setTag("BB", a.boundingBox.toNBTTagIntArray());
        v0.setInteger("O", a.coordBaseMode == null ? -1 : a.coordBaseMode.getIndex());
        void v1 = a2;
        v1.setInteger("GD", a.componentType);
        a.readStructureFromNBT((NBTTagCompound)v1);
        return v1;
    }

    public void randomlyPlaceBlock(World a, StructureBoundingBox a2, Random a3, float a4, int a5, int a6, int a7, IBlockState a8) {
        if (a3.nextFloat() < a4) {
            StructureComponent a9;
            a9.replaceAirAndLiquidDownwards(a, a8, a5, a6, a7, a2);
        }
    }

    public int getComponentType() {
        StructureComponent a;
        return a.componentType;
    }

    public void fillWithAir(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8) {
        int a9;
        int n = a9 = a4;
        while (n <= a7) {
            int n2 = a3;
            while (n2 <= a6) {
                int a10;
                int n3 = a5;
                while (n3 <= a8) {
                    int a11;
                    StructureComponent a12;
                    a12.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), a10, a9, a11++, a2);
                    n3 = a11;
                }
                n2 = ++a10;
            }
            n = ++a9;
        }
    }

    public abstract void writeStructureToNBT(NBTTagCompound var1);

    public void clearCurrentPositionBlocksUpwards(World a, int a2, int a3, int a4, StructureBoundingBox a5) {
        StructureComponent a6;
        BlockPos a7 = new BlockPos(a6.getXWithOffset(a2, a4), a6.getYWithOffset(a3), a6.getZWithOffset(a2, a4));
        if (a5.isVecInside(a7)) {
            World world = a;
            while (!world.isBlockFullCube(a7)) {
                if (a7.getX() >= 255) break;
                World world2 = a;
                world = world2;
                world2.setBlockState(a7, Blocks.obsidian.getDefaultState(), 2);
                a7 = a7.east();
            }
        }
    }

    public static String method2928(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).insert(0, stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ (2 << 2 ^ 3);
        int cfr_ignored_0 = 2 ^ 5;
        int n5 = 2 << 3 ^ 4;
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

    public void func_181138_a(int a, int a2, int a3) {
        StructureComponent a4;
        a4.boundingBox.offset(a, a2, a3);
    }

    public BlockPos getBoundingBoxCenter() {
        StructureComponent a;
        return new BlockPos(a.boundingBox.getCenter());
    }

    public StructureBoundingBox getBoundingBox() {
        StructureComponent a;
        return a.boundingBox;
    }

    /*
     * WARNING - void declaration
     */
    public void setBlockState(World a, IBlockState a2, int a3, int a4, int a5, StructureBoundingBox a6) {
        void a7;
        StructureComponent a8;
        StructureComponent structureComponent = a8;
        int a9 = structureComponent.getXWithOffset(a3, a5);
        int a10 = structureComponent.getYWithOffset(a4);
        int n = structureComponent.getZWithOffset(a3, a5);
        if (a6.isVecInside(new BlockPos(a9, a10, (int)a7))) {
            World world = a;
            while (true) {
                if (!world.isBlockFullCube(new BlockPos(a9, a10, (int)a7))) {
                    if (!a.getBlockState(new BlockPos(a9, a10, (int)a7)).getBlock().getMaterial().blocksLight()) break;
                }
                if (a10 <= 1) break;
                World world2 = a;
                world = world2;
                BlockPos blockPos = new BlockPos(a9, a10, (int)a7);
                --a10;
                world2.setBlockState(blockPos, a2, 2);
            }
        }
    }

    public int getMetadataWithOffset(Block a, int a2) {
        StructureComponent a3;
        if (a == Blocks.acacia_door) {
            if (a3.coordBaseMode == EnumFacing.UP || a3.coordBaseMode == EnumFacing.EAST) {
                if (a2 == 1) {
                    return 0;
                }
                return 1;
            }
        } else if (a instanceof BlockDoor) {
            if (a3.coordBaseMode == EnumFacing.NORTH) {
                if (a2 == 0) {
                    return 2;
                }
                if (a2 == 2) {
                    return 0;
                }
            } else {
                if (a3.coordBaseMode == EnumFacing.UP) {
                    return a2 + 1 & 3;
                }
                if (a3.coordBaseMode == EnumFacing.EAST) {
                    return a2 + 3 & 3;
                }
            }
        } else if (a != Blocks.end_stone && a != Blocks.melon_stem && a != Blocks.web && a != Blocks.pumpkin_stem && a != Blocks.soul_sand) {
            if (a == Blocks.dropper) {
                if (a3.coordBaseMode == EnumFacing.NORTH) {
                    if (a2 == EnumFacing.WEST.getFrontOffsetY()) {
                        return EnumFacing.NORTH.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                        return EnumFacing.WEST.getFrontOffsetY();
                    }
                } else if (a3.coordBaseMode == EnumFacing.UP) {
                    if (a2 == EnumFacing.WEST.getFrontOffsetY()) {
                        return EnumFacing.UP.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                        return EnumFacing.EAST.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.UP.getFrontOffsetY()) {
                        return EnumFacing.WEST.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.EAST.getFrontOffsetY()) {
                        return EnumFacing.NORTH.getFrontOffsetY();
                    }
                } else if (a3.coordBaseMode == EnumFacing.EAST) {
                    if (a2 == EnumFacing.WEST.getFrontOffsetY()) {
                        return EnumFacing.EAST.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                        return EnumFacing.UP.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.UP.getFrontOffsetY()) {
                        return EnumFacing.WEST.getFrontOffsetY();
                    }
                    if (a2 == EnumFacing.EAST.getFrontOffsetY()) {
                        return EnumFacing.NORTH.getFrontOffsetY();
                    }
                }
            } else if (a == Blocks.dispenser) {
                if (a3.coordBaseMode == EnumFacing.NORTH) {
                    if (a2 == 3) {
                        return 4;
                    }
                    if (a2 == 4) {
                        return 3;
                    }
                } else if (a3.coordBaseMode == EnumFacing.UP) {
                    if (a2 == 3) {
                        return 1;
                    }
                    if (a2 == 4) {
                        return 2;
                    }
                    if (a2 == 2) {
                        return 3;
                    }
                    if (a2 == 1) {
                        return 4;
                    }
                } else if (a3.coordBaseMode == EnumFacing.EAST) {
                    if (a2 == 3) {
                        return 2;
                    }
                    if (a2 == 4) {
                        return 1;
                    }
                    if (a2 == 2) {
                        return 3;
                    }
                    if (a2 == 1) {
                        return 4;
                    }
                }
            } else if (a != Blocks.tripwire_hook && !(a instanceof BlockDirectional)) {
                if (a == Blocks.sticky_piston || a == Blocks.piston || a == Blocks.heavy_weighted_pressure_plate || a == Blocks.end_portal) {
                    if (a3.coordBaseMode == EnumFacing.NORTH) {
                        if (a2 == EnumFacing.WEST.getFrontOffsetY() || a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                            return EnumFacing.getHorizontal(a2).rotateX().getFrontOffsetY();
                        }
                    } else if (a3.coordBaseMode == EnumFacing.UP) {
                        if (a2 == EnumFacing.WEST.getFrontOffsetY()) {
                            return EnumFacing.UP.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                            return EnumFacing.EAST.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.UP.getFrontOffsetY()) {
                            return EnumFacing.WEST.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.EAST.getFrontOffsetY()) {
                            return EnumFacing.NORTH.getFrontOffsetY();
                        }
                    } else if (a3.coordBaseMode == EnumFacing.EAST) {
                        if (a2 == EnumFacing.WEST.getFrontOffsetY()) {
                            return EnumFacing.EAST.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.NORTH.getFrontOffsetY()) {
                            return EnumFacing.UP.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.UP.getFrontOffsetY()) {
                            return EnumFacing.WEST.getFrontOffsetY();
                        }
                        if (a2 == EnumFacing.EAST.getFrontOffsetY()) {
                            return EnumFacing.NORTH.getFrontOffsetY();
                        }
                    }
                }
            } else {
                EnumFacing a4 = EnumFacing.getFront(a2);
                if (a3.coordBaseMode == EnumFacing.NORTH) {
                    if (a4 == EnumFacing.NORTH || a4 == EnumFacing.WEST) {
                        return a4.rotateX().getIndex();
                    }
                } else if (a3.coordBaseMode == EnumFacing.UP) {
                    if (a4 == EnumFacing.WEST) {
                        return EnumFacing.UP.getIndex();
                    }
                    if (a4 == EnumFacing.NORTH) {
                        return EnumFacing.EAST.getIndex();
                    }
                    if (a4 == EnumFacing.UP) {
                        return EnumFacing.WEST.getIndex();
                    }
                    if (a4 == EnumFacing.EAST) {
                        return EnumFacing.NORTH.getIndex();
                    }
                } else if (a3.coordBaseMode == EnumFacing.EAST) {
                    if (a4 == EnumFacing.WEST) {
                        return EnumFacing.EAST.getIndex();
                    }
                    if (a4 == EnumFacing.NORTH) {
                        return EnumFacing.UP.getIndex();
                    }
                    if (a4 == EnumFacing.UP) {
                        return EnumFacing.WEST.getIndex();
                    }
                    if (a4 == EnumFacing.EAST) {
                        return EnumFacing.NORTH.getIndex();
                    }
                }
            }
        } else if (a3.coordBaseMode == EnumFacing.NORTH) {
            if (a2 == 2) {
                return 3;
            }
            if (a2 == 3) {
                return 2;
            }
        } else if (a3.coordBaseMode == EnumFacing.UP) {
            if (a2 == 0) {
                return 2;
            }
            if (a2 == 1) {
                return 3;
            }
            if (a2 == 2) {
                return 0;
            }
            if (a2 == 3) {
                return 1;
            }
        } else if (a3.coordBaseMode == EnumFacing.EAST) {
            if (a2 == 0) {
                return 2;
            }
            if (a2 == 1) {
                return 3;
            }
            if (a2 == 2) {
                return 1;
            }
            if (a2 == 3) {
                return 0;
            }
        }
        return a2;
    }

    public StructureComponent() {
        StructureComponent a;
    }

    public void replaceAirAndLiquidDownwards(World a, IBlockState a2, int a3, int a4, int a5, StructureBoundingBox a6) {
        StructureComponent a7;
        BlockPos a8 = new BlockPos(a7.getXWithOffset(a3, a5), a7.getYWithOffset(a4), a7.getZWithOffset(a3, a5));
        if (a6.isVecInside(a8)) {
            a.setBlockState(a8, a2, 2);
        }
    }

    public boolean isLiquidInStructureBoundingBox(World a, StructureBoundingBox a2) {
        int a3;
        int a4;
        StructureComponent a5;
        StructureComponent structureComponent = a5;
        int a6 = Math.max(structureComponent.boundingBox.maxY - 1, a2.maxY);
        int a7 = Math.max(structureComponent.boundingBox.maxZ - 1, a2.maxZ);
        int a8 = Math.max(structureComponent.boundingBox.minZ - 1, a2.minZ);
        int a9 = Math.min(structureComponent.boundingBox.minX + 1, a2.minX);
        int a10 = Math.min(structureComponent.boundingBox.minY + 1, a2.minY);
        int a11 = Math.min(structureComponent.boundingBox.maxX + 1, a2.maxX);
        BlockPos$MutableBlockPos a12 = new BlockPos$MutableBlockPos();
        int n = a4 = a6;
        while (n <= a9) {
            int n2 = a8;
            while (n2 <= a11) {
                if (a.getBlockState(a12.set(a4, a7, a3)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                if (a.getBlockState(a12.set(a4, a10, a3)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                n2 = ++a3;
            }
            n = ++a4;
        }
        int n3 = a4 = a6;
        while (n3 <= a9) {
            int n4 = a7;
            while (n4 <= a10) {
                if (a.getBlockState(a12.set(a4, a3, a8)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                if (a.getBlockState(a12.set(a4, a3, a11)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                n4 = ++a3;
            }
            n3 = ++a4;
        }
        int n5 = a4 = a8;
        while (n5 <= a11) {
            int n6 = a7;
            while (n6 <= a10) {
                if (a.getBlockState(a12.set(a6, a3, a4)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                if (a.getBlockState(a12.set(a9, a3, a4)).getBlock().getMaterial().blocksLight()) {
                    return true;
                }
                n6 = ++a3;
            }
            n5 = ++a4;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public int getXWithOffset(int a, int a2) {
        StructureComponent a3;
        if (a3.coordBaseMode == null) {
            return a;
        }
        switch (EntityPlayer$1.field_179420_a[a3.coordBaseMode.ordinal()]) {
            case 1: 
            case 2: {
                return a3.boundingBox.maxY + a;
            }
            case 3: {
                return a3.boundingBox.minX - a2;
            }
            case 4: {
                return a3.boundingBox.maxY + a2;
            }
        }
        return a;
    }

    public abstract void readStructureFromNBT(NBTTagCompound var1);

    public void randomlyRareFillWithBlocks(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8, IBlockState a9, boolean a10) {
        int a11;
        float a12 = a6 - a3 + 1;
        float a13 = a7 - a4 + 1;
        float a14 = a8 - a5 + 1;
        float a15 = (float)a3 + a12 / 2.0f;
        float a16 = (float)a5 + a14 / 2.0f;
        int n = a11 = a4;
        while (n <= a7) {
            float a17 = (float)(a11 - a4) / a13;
            int n2 = a3;
            while (n2 <= a6) {
                int a18;
                float a19 = ((float)a18 - a15) / (a12 * 0.5f);
                int n3 = a5;
                while (n3 <= a8) {
                    StructureComponent a20;
                    int a21;
                    float a22 = ((float)a21 - a16) / (a14 * 0.5f);
                    if (!a10 || a20.getBlockStateFromPos(a, a18, a11, a21, a2).getBlock().getMaterial() != Material.clay) {
                        float f = a19;
                        float f2 = a17;
                        float f3 = a22;
                        if (f * f + f2 * f2 + f3 * f3 <= 1.05f) {
                            a20.replaceAirAndLiquidDownwards(a, a9, a18, a11, a21, a2);
                        }
                    }
                    n3 = ++a21;
                }
                n2 = ++a18;
            }
            n = ++a11;
        }
    }

    public void readStructureBaseNBT(World a, NBTTagCompound a2) {
        StructureComponent a3;
        if (a2.hasKey("BB")) {
            StructureComponent structureComponent = a3;
            structureComponent.boundingBox = new StructureBoundingBox(a2.getIntArray("BB"));
        }
        int a4 = a2.getInteger("O");
        a3.coordBaseMode = a4 == -1 ? null : EnumFacing.getFront(a4);
        a3.componentType = a2.getInteger("GD");
        a3.writeStructureToNBT(a2);
    }

    public abstract boolean addComponentParts(World var1, Random var2, StructureBoundingBox var3);

    public IBlockState getBlockStateFromPos(World a, int a2, int a3, int a4, StructureBoundingBox a5) {
        int a6;
        int a7;
        StructureComponent a8;
        StructureComponent structureComponent = a8;
        int a9 = structureComponent.getXWithOffset(a2, a4);
        BlockPos a10 = new BlockPos(a9, a7 = structureComponent.getYWithOffset(a3), a6 = structureComponent.getZWithOffset(a2, a4));
        if (!a5.isVecInside(a10)) {
            return Blocks.obsidian.getDefaultState();
        }
        return a.getBlockState(a10);
    }

    public void fillWithBlocks(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8, IBlockState a9, IBlockState a10, boolean a11) {
        int a12;
        int n = a12 = a4;
        while (n <= a7) {
            int n2 = a3;
            while (n2 <= a6) {
                int a13;
                int n3 = a5;
                while (n3 <= a8) {
                    int a14;
                    StructureComponent a15;
                    if (!a11 || a15.getBlockStateFromPos(a, a13, a12, a14, a2).getBlock().getMaterial() != Material.clay) {
                        if (a12 != a4 && a12 != a7 && a13 != a3 && a13 != a6 && a14 != a5 && a14 != a8) {
                            a15.replaceAirAndLiquidDownwards(a, a10, a13, a12, a14, a2);
                        } else {
                            a15.replaceAirAndLiquidDownwards(a, a9, a13, a12, a14, a2);
                        }
                    }
                    n3 = ++a14;
                }
                n2 = ++a13;
            }
            n = ++a12;
        }
    }

    public static StructureComponent findIntersecting(List a, StructureBoundingBox a2) {
        for (StructureComponent a3 : a) {
            if (a3.getBoundingBox() == null || !a3.getBoundingBox().intersectsWith(a2)) continue;
            return a3;
        }
        return null;
    }

    public int getYWithOffset(int a) {
        StructureComponent a2;
        if (a2.coordBaseMode == null) {
            return a;
        }
        return a + a2.boundingBox.maxZ;
    }

    /*
     * WARNING - void declaration
     */
    public boolean generateChestContents(World a, StructureBoundingBox a2, Random a3, int a4, int a5, int a6, List a7, int a8) {
        StructureComponent a9;
        BlockPos a10 = new BlockPos(a9.getXWithOffset(a4, a6), a9.getYWithOffset(a5), a9.getZWithOffset(a4, a6));
        if (a2.isVecInside(a10) && a.getBlockState(a10).getBlock() != Blocks.chest) {
            void a11;
            void a12;
            IBlockState iBlockState = Blocks.chest.getDefaultState();
            World world = a;
            world.setBlockState(a10, Blocks.chest.correctFacing(world, a10, (IBlockState)a12), 2);
            TileEntity tileEntity = a.getTileEntity(a10);
            if (a11 instanceof TileEntityChest) {
                WeightedRandomChestContent.generateChestContents(a3, a7, (TileEntityChest)a11, a8);
            }
            return true;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public int getZWithOffset(int a, int a2) {
        StructureComponent a3;
        if (a3.coordBaseMode == null) {
            return a2;
        }
        switch (EntityPlayer$1.field_179420_a[a3.coordBaseMode.ordinal()]) {
            case 1: {
                return a3.boundingBox.maxX - a2;
            }
            case 2: {
                return a3.boundingBox.minZ + a2;
            }
            case 3: 
            case 4: {
                return a3.boundingBox.minZ + a;
            }
        }
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    public boolean generateDispenserContents(World a, StructureBoundingBox a2, Random a3, int a4, int a5, int a6, int a7, List a8, int a9) {
        StructureComponent a10;
        BlockPos a11 = new BlockPos(a10.getXWithOffset(a4, a6), a10.getYWithOffset(a5), a10.getZWithOffset(a4, a6));
        if (a2.isVecInside(a11) && a.getBlockState(a11).getBlock() != Blocks.end_portal) {
            void a12;
            a.setBlockState(a11, Blocks.end_portal.getStateById(a10.getMetadataWithOffset(Blocks.end_portal, a7)), 2);
            TileEntity tileEntity = a.getTileEntity(a11);
            if (a12 instanceof TileEntityDispenser) {
                WeightedRandomChestContent.generateDispenserContents(a3, a8, (TileEntityDispenser)a12, a9);
            }
            return true;
        }
        return false;
    }

    public StructureComponent(int n) {
        StructureComponent a;
        a.componentType = n;
    }

    public void fillWithRandomizedBlocks(World a, StructureBoundingBox a2, int a3, int a4, int a5, int a6, int a7, int a8, boolean a9, Random a10, StructureComponent$BlockSelector a11) {
        int a12;
        int n = a12 = a4;
        while (n <= a7) {
            int n2 = a3;
            while (n2 <= a6) {
                int a13;
                int n3 = a5;
                while (n3 <= a8) {
                    int a14;
                    StructureComponent a15;
                    if (!a9 || a15.getBlockStateFromPos(a, a13, a12, a14, a2).getBlock().getMaterial() != Material.clay) {
                        int n4 = a12;
                        a11.selectBlocks(a10, a13, n4, a14, n4 == a4 || a12 == a7 || a13 == a3 || a13 == a6 || a14 == a5 || a14 == a8);
                        a15.replaceAirAndLiquidDownwards(a, a11.getBlockState(), a13, a12, a14, a2);
                    }
                    n3 = ++a14;
                }
                n2 = ++a13;
            }
            n = ++a12;
        }
    }
}

