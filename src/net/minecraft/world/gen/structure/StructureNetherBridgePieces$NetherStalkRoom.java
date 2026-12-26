/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.List;
import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Piece;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public class StructureNetherBridgePieces$NetherStalkRoom
extends StructureNetherBridgePieces$Piece {
    @Override
    public void buildComponent(StructureComponent a, List a2, Random a3) {
        StructureNetherBridgePieces$NetherStalkRoom a4;
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 5, 3, true);
        a4.getNextComponentZ((StructureNetherBridgePieces$Start)a, a2, a3, 5, 11, true);
    }

    public StructureNetherBridgePieces$NetherStalkRoom() {
        StructureNetherBridgePieces$NetherStalkRoom a;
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
        a.fillWithBlocks((World)v7, (StructureBoundingBox)a, 0, 3, 0, 12, 4, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v6.fillWithBlocks((World)v7, (StructureBoundingBox)a, 0, 5, 0, 12, 13, 12, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        v6.fillWithBlocks((World)a, (StructureBoundingBox)a, 0, 5, 0, 1, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)a, (StructureBoundingBox)v5, 11, 5, 0, 12, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)v4, (StructureBoundingBox)v5, 2, 5, 11, 4, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v3.fillWithBlocks((World)v4, (StructureBoundingBox)a, 8, 5, 11, 10, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v3.fillWithBlocks((World)a, (StructureBoundingBox)a, 5, 9, 11, 7, 12, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)a, (StructureBoundingBox)v2, 2, 5, 0, 4, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)v1, (StructureBoundingBox)v2, 8, 5, 0, 10, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v0.fillWithBlocks((World)v1, (StructureBoundingBox)a, 5, 9, 0, 7, 12, 1, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v0.fillWithBlocks((World)a, (StructureBoundingBox)a, 2, 11, 2, 10, 12, 10, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v8 = a = 1;
        while (true) {
            if (v8 > 11) break;
            v9 = a;
            v10 = a;
            v11 = a;
            v12 = a;
            v13 = a;
            v14 = a;
            v15 = a;
            v16 = a;
            v17 = a;
            v16.fillWithBlocks((World)a, (StructureBoundingBox)a, v17, 10, 0, v17, 11, (int)false, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v18 = a;
            v16.fillWithBlocks((World)a, (StructureBoundingBox)a, v18, 10, 12, v18, 11, 12, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v19 = a;
            a.fillWithBlocks((World)a, (StructureBoundingBox)v15, 0, 10, v19, 0, 11, v19, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v20 = a;
            a.fillWithBlocks((World)v14, (StructureBoundingBox)v15, 12, 10, v20, 12, 11, v20, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v13.replaceAirAndLiquidDownwards((World)v14, Blocks.light_weighted_pressure_plate.getDefaultState(), a, 13, 0, (StructureBoundingBox)a);
            v13.replaceAirAndLiquidDownwards((World)a, Blocks.light_weighted_pressure_plate.getDefaultState(), a, 13, 12, (StructureBoundingBox)a);
            a.replaceAirAndLiquidDownwards((World)v12, Blocks.light_weighted_pressure_plate.getDefaultState(), 0, 13, a, (StructureBoundingBox)a);
            v11.replaceAirAndLiquidDownwards((World)v12, Blocks.light_weighted_pressure_plate.getDefaultState(), 12, 13, a, (StructureBoundingBox)a);
            v11.replaceAirAndLiquidDownwards((World)a, Blocks.vine.getDefaultState(), a + 1, 13, 0, (StructureBoundingBox)a);
            a.replaceAirAndLiquidDownwards((World)v10, Blocks.vine.getDefaultState(), a + 1, 13, 12, (StructureBoundingBox)a);
            v9.replaceAirAndLiquidDownwards((World)v10, Blocks.vine.getDefaultState(), 0, 13, a + 1, (StructureBoundingBox)a);
            v21 = a;
            v9.replaceAirAndLiquidDownwards((World)a, Blocks.vine.getDefaultState(), 12, 13, v21 + 1, (StructureBoundingBox)a);
            v8 = a += 2;
        }
        v22 = a;
        v23 = a;
        v24 = a;
        v24.replaceAirAndLiquidDownwards((World)a, Blocks.vine.getDefaultState(), 0, 13, 0, (StructureBoundingBox)a);
        v24.replaceAirAndLiquidDownwards((World)a, Blocks.vine.getDefaultState(), 0, 13, 12, (StructureBoundingBox)a);
        v22.replaceAirAndLiquidDownwards((World)v23, Blocks.vine.getDefaultState(), 0, 13, 0, (StructureBoundingBox)a);
        v22.replaceAirAndLiquidDownwards((World)v23, Blocks.vine.getDefaultState(), 12, 13, 0, (StructureBoundingBox)a);
        v25 = a = 3;
        while (true) {
            if (v25 > 9) break;
            v26 = a;
            v27 = a;
            v26.fillWithBlocks((World)a, (StructureBoundingBox)a, 1, 7, v27, 1, 8, v27, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v28 = a;
            v26.fillWithBlocks((World)a, (StructureBoundingBox)a, 11, 7, v28, 11, 8, v28, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
            v25 = a += 2;
        }
        a = a.getMetadataWithOffset(Blocks.web, 3);
        v29 = a = 0;
        while (true) {
            if (v29 > 6) break;
            a = a + 4;
            v30 = a = 5;
            while (true) {
                if (v30 > 7) break;
                a.replaceAirAndLiquidDownwards((World)a, Blocks.web.getStateById(a), a++, 5 + a, a, (StructureBoundingBox)a);
                v30 = a;
            }
            if (a < 5) ** GOTO lbl-1000
            if (a <= 8) {
                v31 = a;
                v32 = a;
                a.fillWithBlocks((World)a, (StructureBoundingBox)a, 5, 5, v32, 7, a + 4, v32, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
            } else lbl-1000:
            // 2 sources

            {
                if (a >= 9) {
                    if (a <= 10) {
                        v33 = a;
                        a.fillWithBlocks((World)a, (StructureBoundingBox)a, 5, 8, v33, 7, a + 4, v33, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
                    }
                }
                v31 = a;
            }
            if (v31 >= 1) {
                v34 = a;
                a.fillWithBlocks((World)a, (StructureBoundingBox)a, 5, 6 + a, v34, 7, 9 + a, v34, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
            }
            v29 = ++a;
        }
        v35 = a = 5;
        while (true) {
            if (v35 > 7) break;
            a.replaceAirAndLiquidDownwards((World)a, Blocks.web.getStateById(a), a++, 12, 11, (StructureBoundingBox)a);
            v35 = a;
        }
        v36 = a;
        v37 = a;
        v38 = a;
        v39 = a;
        v40 = a;
        v41 = a;
        v42 = a;
        v43 = a;
        v44 = a;
        v45 = a;
        v46 = a;
        v47 = a;
        v48 = a;
        v49 = a;
        v50 = a;
        v51 = a;
        v52 = a;
        v53 = a;
        v54 = a;
        a.fillWithBlocks((World)a, (StructureBoundingBox)a, 5, 6, 7, 5, 7, 7, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a.fillWithBlocks((World)a, (StructureBoundingBox)v54, 7, 6, 7, 7, 7, 7, Blocks.vine.getDefaultState(), Blocks.vine.getDefaultState(), false);
        a.fillWithBlocks((World)v53, (StructureBoundingBox)v54, 5, 13, 12, 7, 13, 12, Blocks.obsidian.getDefaultState(), Blocks.obsidian.getDefaultState(), false);
        v52.fillWithBlocks((World)v53, (StructureBoundingBox)a, 2, 5, 2, 3, 5, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v52.fillWithBlocks((World)a, (StructureBoundingBox)a, 2, 5, 9, 3, 5, 10, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)a, (StructureBoundingBox)v51, 2, 5, 4, 2, 5, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a.fillWithBlocks((World)v50, (StructureBoundingBox)v51, 9, 5, 2, 10, 5, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v49.fillWithBlocks((World)v50, (StructureBoundingBox)a, 9, 5, 9, 10, 5, 10, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v49.fillWithBlocks((World)v48, (StructureBoundingBox)a, 10, 5, 4, 10, 5, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        a = v47.getMetadataWithOffset(Blocks.web, 0);
        a = v47.getMetadataWithOffset(Blocks.web, 1);
        v46.replaceAirAndLiquidDownwards((World)v48, Blocks.web.getStateById(a), 4, 5, 2, (StructureBoundingBox)a);
        v46.replaceAirAndLiquidDownwards((World)a, Blocks.web.getStateById(a), 4, 5, 3, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)v45, Blocks.web.getStateById(a), 4, 5, 9, (StructureBoundingBox)a);
        v44.replaceAirAndLiquidDownwards((World)v45, Blocks.web.getStateById(a), 4, 5, 10, (StructureBoundingBox)a);
        v44.replaceAirAndLiquidDownwards((World)a, Blocks.web.getStateById(a), 8, 5, 2, (StructureBoundingBox)a);
        a.replaceAirAndLiquidDownwards((World)v43, Blocks.web.getStateById(a), 8, 5, 3, (StructureBoundingBox)a);
        v42.replaceAirAndLiquidDownwards((World)v43, Blocks.web.getStateById(a), 8, 5, 9, (StructureBoundingBox)a);
        v42.replaceAirAndLiquidDownwards((World)a, Blocks.web.getStateById(a), 8, 5, 10, (StructureBoundingBox)a);
        a.fillWithBlocks((World)v41, (StructureBoundingBox)a, 3, 4, 4, 4, 4, 8, Blocks.brick_stairs.getDefaultState(), Blocks.brick_stairs.getDefaultState(), false);
        v40.fillWithBlocks((World)v41, (StructureBoundingBox)a, 8, 4, 4, 9, 4, 8, Blocks.brick_stairs.getDefaultState(), Blocks.brick_stairs.getDefaultState(), false);
        v40.fillWithBlocks((World)a, (StructureBoundingBox)a, 3, 5, 4, 4, 5, 8, Blocks.jungle_fence_gate.getDefaultState(), Blocks.jungle_fence_gate.getDefaultState(), false);
        a.fillWithBlocks((World)v39, (StructureBoundingBox)a, 8, 5, 4, 9, 5, 8, Blocks.jungle_fence_gate.getDefaultState(), Blocks.jungle_fence_gate.getDefaultState(), false);
        v38.fillWithBlocks((World)v39, (StructureBoundingBox)a, 4, 2, 0, 8, 2, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v38.fillWithBlocks((World)a, (StructureBoundingBox)a, 0, 2, 4, 12, 2, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v36.fillWithBlocks((World)v37, (StructureBoundingBox)a, 4, 0, 0, 8, 1, 3, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v36.fillWithBlocks((World)v37, (StructureBoundingBox)a, 4, 0, 9, 8, 1, 12, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v55 = a;
        v55.fillWithBlocks((World)a, (StructureBoundingBox)a, 0, 0, 4, 3, 1, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v55.fillWithBlocks((World)a, (StructureBoundingBox)a, 9, 0, 4, 12, 1, 8, Blocks.light_weighted_pressure_plate.getDefaultState(), Blocks.light_weighted_pressure_plate.getDefaultState(), false);
        v56 = a = 4;
        while (true) {
            if (v56 > 8) break;
            v57 = a = 0;
            while (true) {
                if (v57 > 2) break;
                v58 = a;
                v58.setBlockState((World)a, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a, (StructureBoundingBox)a);
                v58.setBlockState((World)a, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, 12 - a++, (StructureBoundingBox)a);
                v57 = a;
            }
            v56 = ++a;
        }
        v59 = a = 0;
        while (true) {
            if (v59 > 2) break;
            v60 = a = 4;
            while (true) {
                if (v60 > 8) break;
                v61 = a;
                v61.setBlockState((World)a, Blocks.light_weighted_pressure_plate.getDefaultState(), a, -1, a, (StructureBoundingBox)a);
                v61.setBlockState((World)a, Blocks.light_weighted_pressure_plate.getDefaultState(), 12 - a, -1, a++, (StructureBoundingBox)a);
                v60 = a;
            }
            v59 = ++a;
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureNetherBridgePieces$NetherStalkRoom(int n, Random random, StructureBoundingBox structureBoundingBox, EnumFacing enumFacing) {
        void a;
        void a2;
        StructureNetherBridgePieces$NetherStalkRoom a3;
        StructureNetherBridgePieces$NetherStalkRoom structureNetherBridgePieces$NetherStalkRoom = a3;
        super((int)a2);
        structureNetherBridgePieces$NetherStalkRoom.coordBaseMode = a;
        structureNetherBridgePieces$NetherStalkRoom.boundingBox = structureBoundingBox;
    }

    public static StructureNetherBridgePieces$NetherStalkRoom func_175875_a(List a, Random a2, int a3, int a4, int a5, EnumFacing a6, int a7) {
        StructureBoundingBox a8 = StructureBoundingBox.getComponentToAddBoundingBox(a3, a4, a5, -5, -3, 0, 13, 14, 13, a6);
        if (StructureNetherBridgePieces$NetherStalkRoom.isAboveGround(a8) && StructureComponent.findIntersecting(a, a8) == null) {
            return new StructureNetherBridgePieces$NetherStalkRoom(a7, a2, a8, a6);
        }
        return null;
    }
}

