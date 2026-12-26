/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$Piece;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces$RoomDefinition;

public class StructureOceanMonumentPieces$SimpleRoom
extends StructureOceanMonumentPieces$Piece {
    private int field_175833_o;

    /*
     * Unable to fully structure code
     */
    @Override
    public boolean addComponentParts(World a, Random a, StructureBoundingBox a) {
        block22: {
            block24: {
                block23: {
                    block21: {
                        if (a.field_175830_k.field_175967_a / 25 > 0) {
                            a.func_175821_a(a, a, 0, 0, a.field_175830_k.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()]);
                        }
                        if (a.field_175830_k.field_175965_b[EnumFacing.DOWN.getFrontOffsetY()] == null) {
                            a.func_175819_a(a, a, 1, 4, 1, 6, 4, 6, StructureOceanMonumentPieces$SimpleRoom.field_175825_e);
                        }
                        if (a.field_175833_o == 0 || !a.nextBoolean() || a.field_175830_k.field_175966_c[EnumFacing.SOUTH.getFrontOffsetY()] || a.field_175830_k.field_175966_c[EnumFacing.DOWN.getFrontOffsetY()]) ** GOTO lbl-1000
                        if (a.field_175830_k.func_175960_c() > 1) {
                            v0 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v0 = false;
                        }
                        a = v0;
                        if (a.field_175833_o != 0) break block21;
                        v1 = a;
                        v2 = a;
                        v3 = a;
                        v4 = a;
                        v5 = a;
                        v6 = a;
                        v7 = a;
                        v8 = a;
                        v9 = a;
                        v10 = a;
                        v11 = a;
                        v12 = a;
                        v13 = a;
                        v14 = a;
                        a.fillWithBlocks(a, a, 0, 1, 0, 2, 1, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(a, v14, 0, 3, 0, 2, 3, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(v13, v14, 0, 2, 0, 0, 2, 2, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v12.fillWithBlocks(v13, a, 1, 2, 0, 2, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v12.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 1, 2, 1, a);
                        a.fillWithBlocks(a, v11, 5, 1, 0, 7, 1, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(v10, v11, 5, 3, 0, 7, 3, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        v9.fillWithBlocks(v10, a, 7, 2, 0, 7, 2, 2, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v9.fillWithBlocks(a, a, 5, 2, 0, 6, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        a.replaceAirAndLiquidDownwards(v8, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 6, 2, 1, a);
                        v7.fillWithBlocks(v8, a, 0, 1, 5, 2, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        v7.fillWithBlocks(a, a, 0, 3, 5, 2, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(a, v6, 0, 2, 5, 0, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        a.fillWithBlocks(v5, v6, 1, 2, 7, 2, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v4.replaceAirAndLiquidDownwards(v5, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 1, 2, 6, a);
                        v4.fillWithBlocks(a, a, 5, 1, 5, 7, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(a, v3, 5, 3, 5, 7, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        a.fillWithBlocks(v2, v3, 7, 2, 5, 7, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v1.fillWithBlocks(v2, a, 5, 2, 7, 6, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v1.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 6, 2, 6, a);
                        if (v1.field_175830_k.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
                            v15 = a;
                            v16 = v15;
                            v15.fillWithBlocks(a, a, 3, 3, 0, 4, 3, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        } else {
                            v16 = a;
                            v17 = a;
                            v18 = a;
                            a.fillWithBlocks(v18, a, 3, 3, 0, 4, 3, 1, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v17.fillWithBlocks(v18, a, 3, 2, 0, 4, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                            v17.fillWithBlocks(a, a, 3, 1, 0, 4, 1, 1, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        }
                        v19 = a;
                        if (v16.field_175830_k.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
                            v19.fillWithBlocks(a, a, 3, 3, 7, 4, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v20 = a;
                        } else {
                            v19.fillWithBlocks(a, a, 3, 3, 6, 4, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v21 = a;
                            v20 = v21;
                            v21.fillWithBlocks(a, a, 3, 2, 7, 4, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                            v21.fillWithBlocks(a, a, 3, 1, 6, 4, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        }
                        v22 = a;
                        if (v20.field_175830_k.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
                            v22.fillWithBlocks(a, a, 0, 3, 3, 0, 3, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v23 = a;
                        } else {
                            v22.fillWithBlocks(a, a, 0, 3, 3, 1, 3, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v24 = a;
                            v23 = v24;
                            v24.fillWithBlocks(a, a, 0, 2, 3, 0, 2, 4, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                            v24.fillWithBlocks(a, a, 0, 1, 3, 1, 1, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        }
                        v25 = a;
                        if (v23.field_175830_k.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
                            v25.fillWithBlocks(a, a, 7, 3, 3, 7, 3, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v26 = a;
                        } else {
                            v25.fillWithBlocks(a, a, 6, 3, 3, 7, 3, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                            v26 = a;
                            v27 = a;
                            v27.fillWithBlocks(a, a, 7, 2, 3, 7, 2, 4, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                            v27.fillWithBlocks(a, a, 6, 1, 3, 7, 1, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        }
                        break block22;
                    }
                    if (a.field_175833_o != 1) break block23;
                    v28 = a;
                    v29 = a;
                    v30 = a;
                    v31 = a;
                    v32 = a;
                    v33 = a;
                    v34 = a;
                    v35 = a;
                    v36 = a;
                    v37 = a;
                    v38 = a;
                    v39 = a;
                    v40 = a;
                    v41 = a;
                    v42 = a;
                    v43 = a;
                    v44 = a;
                    a.fillWithBlocks(a, v44, 2, 1, 2, 2, 3, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(v43, v44, 2, 1, 5, 2, 3, 5, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v42.fillWithBlocks(v43, a, 5, 1, 5, 5, 3, 5, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v42.fillWithBlocks(a, a, 5, 1, 2, 5, 3, 2, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.replaceAirAndLiquidDownwards(v41, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 2, 2, 2, a);
                    v40.replaceAirAndLiquidDownwards(v41, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 2, 2, 5, a);
                    v40.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 5, 2, 5, a);
                    a.replaceAirAndLiquidDownwards(v39, StructureOceanMonumentPieces$SimpleRoom.field_175826_b, 5, 2, 2, a);
                    v38.fillWithBlocks(v39, a, 0, 1, 0, 1, 3, 0, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v38.fillWithBlocks(a, a, 0, 1, 1, 0, 3, 1, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(a, v37, 0, 1, 7, 1, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(v36, v37, 0, 1, 6, 0, 3, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v35.fillWithBlocks(v36, a, 6, 1, 7, 7, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v35.fillWithBlocks(a, a, 7, 1, 6, 7, 3, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(a, v34, 6, 1, 0, 7, 3, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(v33, v34, 7, 1, 1, 7, 3, 1, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v32.replaceAirAndLiquidDownwards(v33, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 1, 2, 0, a);
                    v32.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 0, 2, 1, a);
                    a.replaceAirAndLiquidDownwards(v31, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 1, 2, 7, a);
                    v30.replaceAirAndLiquidDownwards(v31, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 0, 2, 6, a);
                    v30.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 6, 2, 7, a);
                    a.replaceAirAndLiquidDownwards(v29, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 7, 2, 6, a);
                    v28.replaceAirAndLiquidDownwards(v29, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 6, 2, 0, a);
                    v28.replaceAirAndLiquidDownwards(a, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, 7, 2, 1, a);
                    if (!v28.field_175830_k.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
                        v45 = a;
                        v46 = a;
                        a.fillWithBlocks(v46, a, 1, 3, 0, 6, 3, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        v45.fillWithBlocks(v46, a, 1, 2, 0, 6, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v45.fillWithBlocks(a, a, 1, 1, 0, 6, 1, 0, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    }
                    if (!a.field_175830_k.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
                        v47 = a;
                        v48 = a;
                        a.fillWithBlocks(v48, a, 1, 3, 7, 6, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        v47.fillWithBlocks(v48, a, 1, 2, 7, 6, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v47.fillWithBlocks(a, a, 1, 1, 7, 6, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    }
                    if (!a.field_175830_k.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
                        v49 = a;
                        v50 = a;
                        a.fillWithBlocks(v50, a, 0, 3, 1, 0, 3, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                        v49.fillWithBlocks(v50, a, 0, 2, 1, 0, 2, 6, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                        v49.fillWithBlocks(a, a, 0, 1, 1, 0, 1, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    }
                    if (a.field_175830_k.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) break block24;
                    v26 = a;
                    v51 = a;
                    v52 = a;
                    a.fillWithBlocks(v52, a, 7, 3, 1, 7, 3, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v51.fillWithBlocks(v52, a, 7, 2, 1, 7, 2, 6, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
                    v51.fillWithBlocks(a, a, 7, 1, 1, 7, 1, 6, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    break block22;
                }
                if (a.field_175833_o == 2) {
                    v53 = a;
                    v54 = a;
                    v55 = a;
                    v56 = a;
                    v57 = a;
                    v58 = a;
                    v59 = a;
                    v60 = a;
                    v61 = a;
                    v62 = a;
                    v63 = a;
                    v64 = a;
                    a.fillWithBlocks(a, v64, 0, 1, 0, 0, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(v63, v64, 7, 1, 0, 7, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v62.fillWithBlocks(v63, a, 1, 1, 0, 6, 1, 0, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v62.fillWithBlocks(a, a, 1, 1, 7, 6, 1, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(a, v61, 0, 2, 0, 0, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    a.fillWithBlocks(v60, v61, 7, 2, 0, 7, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    v59.fillWithBlocks(v60, a, 1, 2, 0, 6, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    v59.fillWithBlocks(a, a, 1, 2, 7, 6, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    a.fillWithBlocks(a, v58, 0, 3, 0, 0, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(v57, v58, 7, 3, 0, 7, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v56.fillWithBlocks(v57, a, 1, 3, 0, 6, 3, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    v56.fillWithBlocks(a, a, 1, 3, 7, 6, 3, 7, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
                    a.fillWithBlocks(a, v55, 0, 1, 3, 0, 2, 4, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    a.fillWithBlocks(v54, v55, 7, 1, 3, 7, 2, 4, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    v53.fillWithBlocks(v54, a, 3, 1, 0, 4, 2, (int)false, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    v53.fillWithBlocks(a, a, 3, 1, 7, 4, 2, 7, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, StructureOceanMonumentPieces$SimpleRoom.field_175827_c, false);
                    if (v53.field_175830_k.field_175966_c[EnumFacing.NORTH.getFrontOffsetY()]) {
                        a.func_181655_a(a, a, 3, 1, 0, 4, 2, 0, false);
                    }
                    if (a.field_175830_k.field_175966_c[EnumFacing.WEST.getFrontOffsetY()]) {
                        a.func_181655_a(a, a, 3, 1, 7, 4, 2, 7, false);
                    }
                    if (a.field_175830_k.field_175966_c[EnumFacing.UP.getFrontOffsetY()]) {
                        a.func_181655_a(a, a, 0, 1, 3, 0, 2, 4, false);
                    }
                    if (a.field_175830_k.field_175966_c[EnumFacing.EAST.getFrontOffsetY()]) {
                        a.func_181655_a(a, a, 7, 1, 3, 7, 2, 4, false);
                    }
                }
            }
            v26 = a;
        }
        if (v26) {
            v65 = a;
            v66 = a;
            a.fillWithBlocks(v66, a, 3, 1, 3, 4, 1, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
            v65.fillWithBlocks(v66, a, 3, 2, 3, 4, 2, 4, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, StructureOceanMonumentPieces$SimpleRoom.field_175825_e, false);
            v65.fillWithBlocks(a, a, 3, 3, 3, 4, 3, 4, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, StructureOceanMonumentPieces$SimpleRoom.field_175824_d, false);
        }
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public StructureOceanMonumentPieces$SimpleRoom(EnumFacing enumFacing, StructureOceanMonumentPieces$RoomDefinition structureOceanMonumentPieces$RoomDefinition, Random random) {
        super(1, (EnumFacing)a2, (StructureOceanMonumentPieces$RoomDefinition)a, 1, 1, 1);
        void a;
        void a2;
        StructureOceanMonumentPieces$SimpleRoom a3;
        a3.field_175833_o = random.nextInt(3);
    }

    public StructureOceanMonumentPieces$SimpleRoom() {
        StructureOceanMonumentPieces$SimpleRoom a;
    }
}

