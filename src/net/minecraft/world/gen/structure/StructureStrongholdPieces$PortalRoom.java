/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockEndPortalFrame;
import net.minecraft.client.Minecraft$10;
import net.minecraft.init.Blocks;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stairs2;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold;
import net.minecraft.world.gen.structure.StructureStrongholdPieces$Stronghold$Door;

public class StructureStrongholdPieces$PortalRoom
extends StructureStrongholdPieces$Stronghold {
    private boolean hasSpawner;

    public StructureStrongholdPieces$PortalRoom() {
        StructureStrongholdPieces$PortalRoom a;
    }

    public static StructureStrongholdPieces$PortalRoom func_175865_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -4, -1, 0, 11, 8, 16, a6);
        if (StructureStrongholdPieces$PortalRoom.canStrongholdGoDeeper(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureStrongholdPieces$PortalRoom(a7, a2, a8, a6);
        }
        return null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean addComponentParts(World var1_1, Random var2_2, StructureBoundingBox var3_3) {
        v0 = a;
        v1 = a;
        v2 = a;
        v3 = a;
        v4 = a;
        v5 = a;
        v6 = a;
        v7 = a;
        a.fillWithRandomizedBlocks((World)v7, (StructureBoundingBox)a, 0, 0, 0, 10, 7, 15, false, (Random)a, StructureStrongholdPieces.access$200());
        v6.placeDoor((World)v7, (Random)a, (StructureBoundingBox)a, StructureStrongholdPieces$Stronghold$Door.IRON_DOOR, 4, 1, 0);
        a = 6;
        v8 = a;
        v6.fillWithRandomizedBlocks((World)a, (StructureBoundingBox)a, 1, v8, 1, 1, v8, 14, false, (Random)a, StructureStrongholdPieces.access$200());
        v9 = a;
        a.fillWithRandomizedBlocks((World)v5, (StructureBoundingBox)a, 9, v9, 1, 9, v9, 14, false, (Random)a, StructureStrongholdPieces.access$200());
        v10 = a;
        v4.fillWithRandomizedBlocks((World)v5, (StructureBoundingBox)a, 2, v10, 1, 8, v10, 2, false, (Random)a, StructureStrongholdPieces.access$200());
        v11 = a;
        v4.fillWithRandomizedBlocks((World)a, (StructureBoundingBox)a, 2, v11, 14, 8, v11, 14, false, (Random)a, StructureStrongholdPieces.access$200());
        a.fillWithRandomizedBlocks((World)v3, (StructureBoundingBox)a, 1, 1, 1, 2, 1, 4, false, (Random)a, StructureStrongholdPieces.access$200());
        v2.fillWithRandomizedBlocks((World)v3, (StructureBoundingBox)a, 8, 1, 1, 9, 1, 4, false, (Random)a, StructureStrongholdPieces.access$200());
        v2.fillWithBlocks((World)a, (StructureBoundingBox)a, 1, 1, 1, 1, 1, 3, Blocks.flowing_water.getDefaultState(), Blocks.flowing_water.getDefaultState(), false);
        a.fillWithBlocks((World)v1, (StructureBoundingBox)a, 9, 1, 1, 9, 1, 3, Blocks.flowing_water.getDefaultState(), Blocks.flowing_water.getDefaultState(), false);
        v0.fillWithRandomizedBlocks((World)v1, (StructureBoundingBox)a, 3, 1, 8, 7, 1, 12, false, (Random)a, StructureStrongholdPieces.access$200());
        v0.fillWithBlocks(var1_1, (StructureBoundingBox)a, 4, 1, 9, 6, 1, 11, Blocks.flowing_water.getDefaultState(), Blocks.flowing_water.getDefaultState(), false);
        v12 = a = 3;
        while (true) {
            if (v12 >= 14) break;
            v13 = a;
            v14 = a;
            v13.fillWithBlocks((World)a, (StructureBoundingBox)a, 0, 3, v14, 0, 4, v14, Blocks.standing_banner.getDefaultState(), Blocks.standing_banner.getDefaultState(), false);
            v15 = a;
            v13.fillWithBlocks((World)a, (StructureBoundingBox)a, 10, 3, v15, 10, 4, v15, Blocks.standing_banner.getDefaultState(), Blocks.standing_banner.getDefaultState(), false);
            v12 = a += 2;
        }
        v16 = a = 2;
        while (true) {
            if (v16 >= 9) break;
            v17 = a;
            a.fillWithBlocks((World)a, (StructureBoundingBox)a, v17, 3, 15, v17, 4, 15, Blocks.standing_banner.getDefaultState(), Blocks.standing_banner.getDefaultState(), false);
            v16 = a += 2;
        }
        v18 = a;
        v19 = a;
        v20 = a;
        a = v20.getMetadataWithOffset(Blocks.pumpkin_stem, 3);
        v20.fillWithRandomizedBlocks((World)a, (StructureBoundingBox)a, 4, 1, 5, 6, 1, 7, false, (Random)a, StructureStrongholdPieces.access$200());
        v18.fillWithRandomizedBlocks((World)v19, (StructureBoundingBox)a, 4, 2, 6, 6, 2, 7, false, (Random)a, StructureStrongholdPieces.access$200());
        v18.fillWithRandomizedBlocks((World)v19, (StructureBoundingBox)a, 4, 3, 7, 6, 3, 7, false, (Random)a, StructureStrongholdPieces.access$200());
        v21 = a = 4;
        while (true) {
            if (v21 > 6) break;
            v22 = a;
            v23 = a;
            a.replaceAirAndLiquidDownwards((World)v23, Blocks.pumpkin_stem.getStateById(a), a, 1, 4, (StructureBoundingBox)a);
            v22.replaceAirAndLiquidDownwards((World)v23, Blocks.pumpkin_stem.getStateById(a), a, 2, 5, (StructureBoundingBox)a);
            v22.replaceAirAndLiquidDownwards((World)a, Blocks.pumpkin_stem.getStateById(a), a++, 3, 6, (StructureBoundingBox)a);
            v21 = a;
        }
        a = EnumFacing.WEST.getIndex();
        a = EnumFacing.NORTH.getIndex();
        a = EnumFacing.EAST.getIndex();
        a = EnumFacing.UP.getIndex();
        if (a.coordBaseMode == null) ** GOTO lbl-1000
        switch (Minecraft$10.field_183016_a[a.coordBaseMode.ordinal()]) lbl-1000:
        // 2 sources

        {
            case 1: {
                if (false) ** GOTO lbl-1000
                a = EnumFacing.NORTH.getIndex();
                a = EnumFacing.WEST.getIndex();
                v24 = a;
                break;
            }
            case 2: {
                a = EnumFacing.UP.getIndex();
                a = EnumFacing.EAST.getIndex();
                a = EnumFacing.NORTH.getIndex();
                a = EnumFacing.WEST.getIndex();
                v24 = a;
                break;
            }
            case 3: {
                a = EnumFacing.EAST.getIndex();
                a = EnumFacing.UP.getIndex();
                a = EnumFacing.NORTH.getIndex();
                a = EnumFacing.WEST.getIndex();
            }
            default: lbl-1000:
            // 2 sources

            {
                v24 = a;
            }
        }
        v24.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 4, 3, 8, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 5, 3, 8, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 6, 3, 8, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 4, 3, 12, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 5, 3, 12, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 6, 3, 12, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 3, 3, 9, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 3, 3, 10, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 3, 3, 11, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 7, 3, 9, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 7, 3, 10, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)a, Blocks.brewing_stand.getStateById(a).withProperty(BlockEndPortalFrame.EYE, Boolean.valueOf(a.nextFloat() > 0.9f)), 7, 3, 11, (StructureBoundingBox)a);
        if (!a.hasSpawner) {
            a = a.getYWithOffset(3);
            a = new BlockPos(a.getXWithOffset(5, 6), a, a.getZWithOffset(5, 6));
            if (a.isVecInside(a)) {
                a.hasSpawner = true;
                a.setBlockState(a, Blocks.log.getDefaultState(), 2);
                var11_11 = a.getTileEntity(a);
                if (a instanceof TileEntityMobSpawner) {
                    ((TileEntityMobSpawner)a).getSpawnerBaseLogic().setEntityName("Silverfish");
                }
            }
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureStrongholdPieces$PortalRoom(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureStrongholdPieces$PortalRoom a3;
        StructureStrongholdPieces$PortalRoom structureStrongholdPieces$PortalRoom = a3;
        super((int)a2);
        structureStrongholdPieces$PortalRoom.coordBaseMode = a;
        structureStrongholdPieces$PortalRoom.boundingBox = structureBoundingBox;
    }

    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        if (a != null) {
            StructureStrongholdPieces$PortalRoom a4;
            ((StructureStrongholdPieces$Stairs2)a).strongholdPortalRoom = a4;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writeStructureToNBT(NBTTagCompound nBTTagCompound) {
        StructureStrongholdPieces$PortalRoom a;
        void a2;
        void v0 = a2;
        super.readStructureFromNBT((NBTTagCompound)v0);
        v0.setBoolean("Mob", a.hasSpawner);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        StructureStrongholdPieces$PortalRoom a2;
        super.writeStructureToNBT((NBTTagCompound)a);
        a2.hasSpawner = nBTTagCompound.getBoolean("Mob");
    }
}

