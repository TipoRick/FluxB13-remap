/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockFurnace$1;
import net.minecraft.block.state.IBlockState;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import net.minecraft.world.gen.structure.StructureVillagePieces$Road;
import net.minecraft.world.gen.structure.StructureVillagePieces$Start;

public class StructureVillagePieces$Path
extends StructureVillagePieces$Road {
    private int length;

    public static StructureBoundingBox func_175848_a(StructureVillagePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7) {
        int a8;
        int n = a8 = 7 * MathHelper.getRandomIntegerInRange(a3, 3, 5);
        while (true) {
            if (n < 7) break;
            StructureBoundingBox a9 = StructureBoundingBox.getComponentToAddBoundingBox(a4, a5, a6, 0, 0, 0, 3, 3, a8, a7);
            if (StructureComponent.findIntersecting(a2, a9) == null) {
                return a9;
            }
            n = a8 -= 7;
        }
        return null;
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        StructureVillagePieces$Path a5;
        StructureVillagePieces$Path structureVillagePieces$Path = a5;
        IBlockState a6 = structureVillagePieces$Path.func_175847_a(Blocks.carpet.getDefaultState());
        IBlockState a7 = structureVillagePieces$Path.func_175847_a(Blocks.barrier.getDefaultState());
        int n = a4 = structureVillagePieces$Path.length.maxY;
        while (n <= a5.length.minX) {
            int n2 = a5.length.minZ;
            while (n2 <= a5.length.maxX) {
                int a8;
                BlockPos a9 = new BlockPos(a4, 64, a8);
                if (a3.isVecInside(a9)) {
                    World world = a;
                    a9 = world.getTopSolidOrLiquidBlock(a9).up();
                    world.setBlockState(a9, a6, 2);
                    a.setBlockState(a9.up(), a7, 2);
                }
                n2 = ++a8;
            }
            n = ++a4;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureVillagePieces$Path a;
        void a2;
        void v0 = a2;
        super.writeStructureToNBT((NBTTagCompound)v0);
        v0.setInteger("Length", a.length);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureVillagePieces$Path a2;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.length = nBTTagCompound.getInteger("Length");
    }

    /*
     * WARNING - void declaration
     */
    public StructureVillagePieces$Path(StructureVillagePieces$Start structureVillagePieces$Start, int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        void a3;
        void a4;
        StructureVillagePieces$Path a5;
        StructureVillagePieces$Path structureVillagePieces$Path = a5;
        super((StructureVillagePieces$Start)a4, (int)a3);
        a5.field_143015_k = a2;
        structureVillagePieces$Path.length = a;
        structureVillagePieces$Path.length = Math.max(structureBoundingBox.getZSize(), a.getYSize());
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void buildComponent(StructureComponent a, List a, Random a) {
        block18: {
            a = false;
            v0 = a = a.nextInt(5);
            while (true) {
                if (v0 >= a.length - 8) break;
                a = a.getNextComponentPP((StructureVillagePieces$Start)a, a, a, 0, a);
                if (a != null) {
                    a += Math.max(a.boundingBox.getZSize(), a.boundingBox.getYSize());
                    a = true;
                }
                v0 = a + (2 + a.nextInt(5));
            }
            v1 = a = a.nextInt(5);
            while (true) {
                if (v1 >= a.length - 8) break;
                a = a.getNextComponentNN((StructureVillagePieces$Start)a, a, a, 0, a);
                if (a != null) {
                    a += Math.max(a.boundingBox.getZSize(), a.boundingBox.getYSize());
                    a = true;
                }
                v1 = a + (2 + a.nextInt(5));
            }
            if (!a) ** GOTO lbl-1000
            if (a.nextInt(3) <= 0 || a.field_143015_k == null) ** GOTO lbl-1000
            switch (BlockFurnace$1.field_180356_a[a.field_143015_k.ordinal()]) lbl-1000:
            // 2 sources

            {
                case 1: {
                    if (false) ** GOTO lbl-1000
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.maxY - 1, a.length.maxZ, a.length.minZ, EnumFacing.UP, a.getComponentType());
                    v2 = a;
                    break;
                }
                case 2: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.maxY - 1, a.length.maxZ, a.length.maxX - 2, EnumFacing.UP, a.getComponentType());
                    v2 = a;
                    break;
                }
                case 3: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.maxY, a.length.maxZ, a.length.minZ - 1, EnumFacing.WEST, a.getComponentType());
                    v2 = a;
                    break;
                }
                case 4: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.minX - 2, a.length.maxZ, a.length.minZ - 1, EnumFacing.WEST, a.getComponentType());
                }
                default: lbl-1000:
                // 3 sources

                {
                    v2 = a;
                }
            }
            if (!v2) break block18;
            if (a.nextInt(3) <= 0 || a.field_143015_k == null) break block18;
            switch (BlockFurnace$1.field_180356_a[a.field_143015_k.ordinal()]) lbl-1000:
            // 2 sources

            {
                case 1: {
                    if (false) ** GOTO lbl-1000
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.minX + 1, a.length.maxZ, a.length.minZ, EnumFacing.EAST, a.getComponentType());
                    return;
                }
                case 2: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.minX + 1, a.length.maxZ, a.length.maxX - 2, EnumFacing.EAST, a.getComponentType());
                    return;
                }
                case 3: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.maxY, a.length.maxZ, a.length.maxX + 1, EnumFacing.NORTH, a.getComponentType());
                    return;
                }
                case 4: {
                    StructureVillagePieces.func_176066_d((StructureVillagePieces$Start)a, a, a, a.length.minX - 2, a.length.maxZ, a.length.maxX + 1, EnumFacing.NORTH, a.getComponentType());
                }
            }
        }
    }

    public StructureVillagePieces$Path() {
        StructureVillagePieces$Path a;
    }
}

