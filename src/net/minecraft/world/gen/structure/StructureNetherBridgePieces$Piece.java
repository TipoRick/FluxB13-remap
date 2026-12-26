/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.client.gui.GuiOverlayDebug$1;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$End;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$PieceWeight;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces$Start;

public abstract class StructureNetherBridgePieces$Piece
extends StructureComponent {
    public static final List field_111019_a;

    private int getTotalWeight(List a) {
        Iterator iterator;
        boolean a2 = false;
        int a3 = 0;
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            StructureNetherBridgePieces$PieceWeight a4 = (StructureNetherBridgePieces$PieceWeight)iterator.next();
            if (a4.field_78824_d > 0) {
                StructureNetherBridgePieces$PieceWeight structureNetherBridgePieces$PieceWeight = a4;
                if (structureNetherBridgePieces$PieceWeight.field_78827_c < structureNetherBridgePieces$PieceWeight.field_78824_d) {
                    a2 = true;
                }
            }
            a3 += a4.field_78826_b;
            iterator2 = iterator;
        }
        if (a2) {
            return a3;
        }
        return -1;
    }

    @Override
    public void readStructureFromNBT(NBTTagCompound a) {
    }

    private StructureComponent func_175870_a(StructureNetherBridgePieces$Start a, List a2, Random a3, int a4, int a5, int a6, EnumFacing a7, int a8, boolean a9) {
        if (Math.abs(a4 - a.getBoundingBox().maxY) <= 112) {
            if (Math.abs(a6 - a.getBoundingBox().minZ) <= 112) {
                StructureNetherBridgePieces$Piece a10;
                StructureNetherBridgePieces$Piece a11;
                List a12 = a.primaryWeights;
                if (a9) {
                    a12 = a.secondaryWeights;
                }
                if ((a11 = a10.func_175871_a(a, a12, a2, a3, a4, a5, a6, a7, a8 + 1)) != null) {
                    a2.add(a11);
                    a.field_74967_d.add(a11);
                }
                return a11;
            }
        }
        return StructureNetherBridgePieces$End.func_175884_a(a2, a3, a4, a5, a6, a7, a8);
    }

    public static boolean isAboveGround(StructureBoundingBox a) {
        if (a != null) {
            if (a.maxZ > 10) {
                return true;
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public StructureComponent getNextComponentNormal(StructureNetherBridgePieces$Start a, List a2, Random a3, int a4, int a5, boolean a6) {
        StructureNetherBridgePieces$Piece a7;
        if (a7.coordBaseMode != null) {
            switch (GuiOverlayDebug$1.field_178907_a[a7.coordBaseMode.ordinal()]) {
                case 1: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.minX + 1, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ + a5, EnumFacing.EAST, a7.getComponentType(), a6);
                }
                case 2: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.minX + 1, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ + a5, EnumFacing.EAST, a7.getComponentType(), a6);
                }
                case 3: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a5, a7.boundingBox.maxZ + a4, a7.boundingBox.maxX + 1, EnumFacing.NORTH, a7.getComponentType(), a6);
                }
                case 4: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a5, a7.boundingBox.maxZ + a4, a7.boundingBox.maxX + 1, EnumFacing.NORTH, a7.getComponentType(), a6);
                }
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public StructureComponent getNextComponentX(StructureNetherBridgePieces$Start a, List a2, Random a3, int a4, int a5, boolean a6) {
        StructureNetherBridgePieces$Piece a7;
        if (a7.coordBaseMode != null) {
            switch (GuiOverlayDebug$1.field_178907_a[a7.coordBaseMode.ordinal()]) {
                case 1: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY - 1, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ + a5, EnumFacing.UP, a7.getComponentType(), a6);
                }
                case 2: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY - 1, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ + a5, EnumFacing.UP, a7.getComponentType(), a6);
                }
                case 3: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a5, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ - 1, EnumFacing.WEST, a7.getComponentType(), a6);
                }
                case 4: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a5, a7.boundingBox.maxZ + a4, a7.boundingBox.minZ - 1, EnumFacing.WEST, a7.getComponentType(), a6);
                }
            }
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public StructureComponent getNextComponentZ(StructureNetherBridgePieces$Start a, List a2, Random a3, int a4, int a5, boolean a6) {
        StructureNetherBridgePieces$Piece a7;
        if (a7.coordBaseMode != null) {
            switch (GuiOverlayDebug$1.field_178907_a[a7.coordBaseMode.ordinal()]) {
                case 1: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a4, a7.boundingBox.maxZ + a5, a7.boundingBox.minZ - 1, a7.coordBaseMode, a7.getComponentType(), a6);
                }
                case 2: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY + a4, a7.boundingBox.maxZ + a5, a7.boundingBox.maxX + 1, a7.coordBaseMode, a7.getComponentType(), a6);
                }
                case 3: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.maxY - 1, a7.boundingBox.maxZ + a5, a7.boundingBox.minZ + a4, a7.coordBaseMode, a7.getComponentType(), a6);
                }
                case 4: {
                    return a7.func_175870_a(a, a2, a3, a7.boundingBox.minX + 1, a7.boundingBox.maxZ + a5, a7.boundingBox.minZ + a4, a7.coordBaseMode, a7.getComponentType(), a6);
                }
            }
        }
        return null;
    }

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
    }

    public StructureNetherBridgePieces$Piece(int a) {
        super(a);
        StructureNetherBridgePieces$Piece a2;
    }

    public StructureNetherBridgePieces$Piece() {
        StructureNetherBridgePieces$Piece a;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     */
    private StructureNetherBridgePieces$Piece func_175871_a(StructureNetherBridgePieces$Start a, List a, List a, Random a, int a, int a, int a, EnumFacing a, int a) {
        a = a.getTotalWeight(a);
        if (a <= 0) ** GOTO lbl-1000
        if (a <= 30) {
            v0 = true;
        } else lbl-1000:
        // 2 sources

        {
            v0 = false;
        }
        a = v0;
        a = 0;
        block0: while (true) {
            if (a < 5 && a) {
                ++a;
            } else {
                return StructureNetherBridgePieces$End.func_175884_a(a, a, a, a, a, a, a);
            }
            a = a.nextInt(a);
            var14_14 = a.iterator();
            while (true) {
                if (!var14_14.hasNext()) continue block0;
                a = (StructureNetherBridgePieces$PieceWeight)var14_14.next();
                if ((a -= a.field_78826_b) >= 0) continue;
                if (!a.func_78822_a(a) || a == a.theNetherBridgePieceWeight && !a.field_78825_e) ** break;
                a = StructureNetherBridgePieces.func_175887_b(a, a, a, a, a, a, a, a);
                if (a != null) break block0;
            }
            break;
        }
        v1 = a;
        ++v1.field_78827_c;
        a.theNetherBridgePieceWeight = v1;
        if (!v1.func_78823_a()) {
            a.remove(a);
        }
        return a;
    }

    static {
        Object[] objectArray = new WeightedRandomChestContent[12];
        objectArray[0] = new WeightedRandomChestContent(Items.blaze_powder, 0, 1, 3, 5);
        objectArray[1] = new WeightedRandomChestContent(Items.magma_cream, 0, 1, 5, 5);
        objectArray[2] = new WeightedRandomChestContent(Items.record_13, 0, 1, 3, 15);
        objectArray[3] = new WeightedRandomChestContent(Items.glowstone_dust, 0, 1, 1, 5);
        objectArray[4] = new WeightedRandomChestContent(Items.golden_boots, 0, 1, 1, 5);
        objectArray[5] = new WeightedRandomChestContent(Items.fireworks, 0, 1, 1, 5);
        objectArray[6] = new WeightedRandomChestContent(Items.wooden_hoe, 0, 3, 7, 5);
        objectArray[7] = new WeightedRandomChestContent(Items.oak_door, 0, 1, 1, 10);
        objectArray[8] = new WeightedRandomChestContent(Items.feather, 0, 1, 1, 8);
        objectArray[9] = new WeightedRandomChestContent(Items.melon, 0, 1, 1, 5);
        objectArray[10] = new WeightedRandomChestContent(Items.fermented_spider_eye, 0, 1, 1, 3);
        objectArray[11] = new WeightedRandomChestContent(Item.getItemFromBlock(Blocks.crafting_table), 0, 2, 4, 2);
        field_111019_a = Lists.newArrayList((Object[])objectArray);
    }
}

