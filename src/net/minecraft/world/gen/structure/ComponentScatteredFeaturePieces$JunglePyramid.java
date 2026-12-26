/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.block.BlockLever;
import net.minecraft.block.BlockStoneBrick;
import net.minecraft.block.BlockTripWire;
import net.minecraft.block.BlockTripWireHook;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.WeightedRandomChestContent;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$Feature;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces$JunglePyramid$Stones;
import net.minecraft.world.gen.structure.StructureBoundingBox;

public class ComponentScatteredFeaturePieces$JunglePyramid
extends ComponentScatteredFeaturePieces$Feature {
    private static ComponentScatteredFeaturePieces$JunglePyramid$Stones junglePyramidsRandomScatteredStones;
    private boolean field_74947_h;
    private static final List field_175816_i;
    private boolean field_74948_i;
    private static final List field_175815_j;
    private boolean field_74945_j;
    private boolean field_74946_k;

    public static ComponentScatteredFeaturePieces$JunglePyramid() {
        Object[] objectArray = new WeightedRandomChestContent[10];
        objectArray[0] = new WeightedRandomChestContent(Items.blaze_powder, 0, 1, 3, 3);
        objectArray[1] = new WeightedRandomChestContent(Items.magma_cream, 0, 1, 5, 10);
        objectArray[2] = new WeightedRandomChestContent(Items.record_13, 0, 2, 7, 15);
        objectArray[3] = new WeightedRandomChestContent(Items.iron_sword, 0, 1, 3, 2);
        objectArray[4] = new WeightedRandomChestContent(Items.boat, 0, 4, 6, 20);
        objectArray[5] = new WeightedRandomChestContent(Items.chicken, 0, 3, 7, 16);
        objectArray[6] = new WeightedRandomChestContent(Items.oak_door, 0, 1, 1, 3);
        objectArray[7] = new WeightedRandomChestContent(Items.melon, 0, 1, 1, 1);
        objectArray[8] = new WeightedRandomChestContent(Items.feather, 0, 1, 1, 1);
        objectArray[9] = new WeightedRandomChestContent(Items.fermented_spider_eye, 0, 1, 1, 1);
        field_175816_i = Lists.newArrayList((Object[])objectArray);
        Object[] objectArray2 = new WeightedRandomChestContent[1];
        objectArray2[0] = new WeightedRandomChestContent(Items.repeater, 0, 2, 7, 30);
        field_175815_j = Lists.newArrayList((Object[])objectArray2);
        junglePyramidsRandomScatteredStones = new ComponentScatteredFeaturePieces$JunglePyramid$Stones(null);
    }

    public ComponentScatteredFeaturePieces$JunglePyramid(Random a, int a2, int a3) {
        super(a, a2, 64, a3, 12, 10, 15);
        ComponentScatteredFeaturePieces$JunglePyramid a4;
    }

    @Override
    public void writeStructureToNBT(NBTTagCompound a) {
        ComponentScatteredFeaturePieces$JunglePyramid a2;
        NBTTagCompound nBTTagCompound = a;
        super.writeStructureToNBT(nBTTagCompound);
        NBTTagCompound nBTTagCompound2 = a;
        nBTTagCompound2.setBoolean("placedMainChest", a2.field_74945_j);
        nBTTagCompound2.setBoolean("placedHiddenChest", a2.field_74948_i);
        nBTTagCompound.setBoolean("placedTrap1", a2.field_74947_h);
        nBTTagCompound.setBoolean("placedTrap2", a2.field_74946_k);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void readStructureFromNBT(NBTTagCompound nBTTagCompound) {
        void a;
        ComponentScatteredFeaturePieces$JunglePyramid a2;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid = a2;
        void v1 = a;
        super.readStructureFromNBT((NBTTagCompound)a);
        a2.field_74945_j = a.getBoolean("placedMainChest");
        a2.field_74948_i = v1.getBoolean("placedHiddenChest");
        componentScatteredFeaturePieces$JunglePyramid.field_74947_h = v1.getBoolean("placedTrap1");
        componentScatteredFeaturePieces$JunglePyramid.field_74946_k = nBTTagCompound.getBoolean("placedTrap2");
    }

    @Override
    public boolean addComponentParts(World a, Random a2, StructureBoundingBox a3) {
        int a4;
        ComponentScatteredFeaturePieces$JunglePyramid a5;
        if (!a5.func_74935_a(a, a3, 0)) {
            return false;
        }
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid = a5;
        World world = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid2 = a5;
        World world2 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid3 = a5;
        World world3 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid4 = a5;
        World world4 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid5 = a5;
        World world5 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid6 = a5;
        World world6 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid7 = a5;
        World world7 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid8 = a5;
        World world8 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid9 = a5;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid10 = a5;
        int a6 = componentScatteredFeaturePieces$JunglePyramid10.getMetadataWithOffset(Blocks.end_stone, 3);
        int a7 = componentScatteredFeaturePieces$JunglePyramid10.getMetadataWithOffset(Blocks.end_stone, 2);
        int a8 = componentScatteredFeaturePieces$JunglePyramid10.getMetadataWithOffset(Blocks.end_stone, 0);
        int a9 = componentScatteredFeaturePieces$JunglePyramid10.getMetadataWithOffset(Blocks.end_stone, 1);
        componentScatteredFeaturePieces$JunglePyramid9.fillWithRandomizedBlocks(a, a3, 0, -4, 0, (int)(a5.field_175815_j - true), 0, a5.field_74948_i - 1, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid9.fillWithRandomizedBlocks(a, a3, 2, 1, 2, 9, 2, 2, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world8, a3, 2, 1, 12, 9, 2, 12, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid8.fillWithRandomizedBlocks(world8, a3, 2, 1, 3, 2, 2, 11, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid8.fillWithRandomizedBlocks(a, a3, 9, 1, 3, 9, 2, 11, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world7, a3, 1, 3, 1, 10, 6, 1, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid7.fillWithRandomizedBlocks(world7, a3, 1, 3, 13, 10, 6, 13, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid7.fillWithRandomizedBlocks(a, a3, 1, 3, 2, 1, 6, 12, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world6, a3, 10, 3, 2, 10, 6, 12, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid6.fillWithRandomizedBlocks(world6, a3, 2, 3, 2, 9, 3, 12, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid6.fillWithRandomizedBlocks(a, a3, 2, 6, 2, 9, 6, 12, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world5, a3, 3, 7, 3, 8, 7, 11, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid5.fillWithRandomizedBlocks(world5, a3, 4, 8, 4, 7, 8, 10, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid5.fillWithAir(a, a3, 3, 1, 3, 8, 2, 11);
        a5.fillWithAir(world4, a3, 4, 3, 6, 7, 3, 9);
        componentScatteredFeaturePieces$JunglePyramid4.fillWithAir(world4, a3, 2, 4, 2, 9, 5, 12);
        componentScatteredFeaturePieces$JunglePyramid4.fillWithAir(a, a3, 4, 6, 5, 7, 6, 9);
        a5.fillWithAir(world3, a3, 5, 7, 6, 6, 7, 8);
        componentScatteredFeaturePieces$JunglePyramid3.fillWithAir(world3, a3, 5, 1, 2, 6, 2, 2);
        componentScatteredFeaturePieces$JunglePyramid3.fillWithAir(a, a3, 5, 2, 12, 6, 2, 12);
        a5.fillWithAir(world2, a3, 5, 5, 1, 6, 5, 1);
        componentScatteredFeaturePieces$JunglePyramid2.fillWithAir(world2, a3, 5, 5, 13, 6, 5, 13);
        componentScatteredFeaturePieces$JunglePyramid2.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), 1, 5, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid.replaceAirAndLiquidDownwards(world, Blocks.obsidian.getDefaultState(), 10, 5, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid.replaceAirAndLiquidDownwards(world, Blocks.obsidian.getDefaultState(), 1, 5, 9, a3);
        a5.replaceAirAndLiquidDownwards(a, Blocks.obsidian.getDefaultState(), 10, 5, 9, a3);
        int n = a4 = 0;
        while (true) {
            if (n > 14) break;
            ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid11 = a5;
            World world9 = a;
            StructureBoundingBox structureBoundingBox = a3;
            int n2 = a4;
            a5.fillWithRandomizedBlocks(a, structureBoundingBox, 2, 4, n2, 2, 5, n2, false, a2, junglePyramidsRandomScatteredStones);
            int n3 = a4;
            a5.fillWithRandomizedBlocks(world9, structureBoundingBox, 4, 4, n3, 4, 5, n3, false, a2, junglePyramidsRandomScatteredStones);
            int n4 = a4;
            componentScatteredFeaturePieces$JunglePyramid11.fillWithRandomizedBlocks(world9, a3, 7, 4, n4, 7, 5, n4, false, a2, junglePyramidsRandomScatteredStones);
            int n5 = a4;
            componentScatteredFeaturePieces$JunglePyramid11.fillWithRandomizedBlocks(a, a3, 9, 4, n5, 9, 5, n5, false, a2, junglePyramidsRandomScatteredStones);
            n = a4 += 14;
        }
        a5.fillWithRandomizedBlocks(a, a3, 5, 6, 0, 6, 6, 0, false, a2, junglePyramidsRandomScatteredStones);
        int n6 = a4 = 0;
        while (true) {
            int a10;
            if (n6 > 11) break;
            int n7 = a10 = 2;
            while (true) {
                if (n7 > 12) break;
                int n8 = a4;
                a5.fillWithRandomizedBlocks(a, a3, n8, 4, a10 += 2, n8, 5, a10, false, a2, junglePyramidsRandomScatteredStones);
                n7 = a10;
            }
            World world10 = a;
            int n9 = a4;
            a5.fillWithRandomizedBlocks(world10, a3, n9, 6, 5, n9, 6, 5, false, a2, junglePyramidsRandomScatteredStones);
            int n10 = a4;
            a5.fillWithRandomizedBlocks(world10, a3, n10, 6, 9, n10, 6, 9, false, a2, junglePyramidsRandomScatteredStones);
            n6 = a4 += 11;
        }
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid12 = a5;
        World world11 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid13 = a5;
        World world12 = a;
        StructureBoundingBox structureBoundingBox = a3;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid14 = a5;
        World world13 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid15 = a5;
        World world14 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid16 = a5;
        World world15 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid17 = a5;
        World world16 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid18 = a5;
        World world17 = a;
        StructureBoundingBox structureBoundingBox2 = a3;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid19 = a5;
        World world18 = a;
        StructureBoundingBox structureBoundingBox3 = a3;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid20 = a5;
        World world19 = a;
        a5.fillWithRandomizedBlocks(world19, a3, 2, 7, 2, 2, 9, 2, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid20.fillWithRandomizedBlocks(world19, a3, 9, 7, 2, 9, 9, 2, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid20.fillWithRandomizedBlocks(a, a3, 2, 7, 12, 2, 9, 12, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(a, structureBoundingBox3, 9, 7, 12, 9, 9, 12, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world18, structureBoundingBox3, 4, 9, 4, 4, 9, 4, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid19.fillWithRandomizedBlocks(world18, a3, 7, 9, 4, 7, 9, 4, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid19.fillWithRandomizedBlocks(a, a3, 4, 9, 10, 4, 9, 10, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(a, structureBoundingBox2, 7, 9, 10, 7, 9, 10, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world17, structureBoundingBox2, 5, 9, 7, 6, 9, 7, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid18.replaceAirAndLiquidDownwards(world17, Blocks.end_stone.getStateById(a6), 5, 9, 6, a3);
        componentScatteredFeaturePieces$JunglePyramid18.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 6, 9, 6, a3);
        a5.replaceAirAndLiquidDownwards(world16, Blocks.end_stone.getStateById(a7), 5, 9, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid17.replaceAirAndLiquidDownwards(world16, Blocks.end_stone.getStateById(a7), 6, 9, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid17.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 4, 0, 0, a3);
        a5.replaceAirAndLiquidDownwards(world15, Blocks.end_stone.getStateById(a6), 5, 0, 0, a3);
        componentScatteredFeaturePieces$JunglePyramid16.replaceAirAndLiquidDownwards(world15, Blocks.end_stone.getStateById(a6), 6, 0, 0, a3);
        componentScatteredFeaturePieces$JunglePyramid16.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 7, 0, 0, a3);
        a5.replaceAirAndLiquidDownwards(world14, Blocks.end_stone.getStateById(a6), 4, 1, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid15.replaceAirAndLiquidDownwards(world14, Blocks.end_stone.getStateById(a6), 4, 2, 9, a3);
        componentScatteredFeaturePieces$JunglePyramid15.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 4, 3, 10, a3);
        a5.replaceAirAndLiquidDownwards(world13, Blocks.end_stone.getStateById(a6), 7, 1, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid14.replaceAirAndLiquidDownwards(world13, Blocks.end_stone.getStateById(a6), 7, 2, 9, a3);
        componentScatteredFeaturePieces$JunglePyramid14.replaceAirAndLiquidDownwards(a, Blocks.end_stone.getStateById(a6), 7, 3, 10, a3);
        a5.fillWithRandomizedBlocks(a, structureBoundingBox, 4, 1, 9, 4, 1, 9, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world12, structureBoundingBox, 7, 1, 9, 7, 1, 9, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid13.fillWithRandomizedBlocks(world12, a3, 4, 1, 10, 7, 2, 10, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid13.fillWithRandomizedBlocks(a, a3, 5, 4, 5, 6, 4, 5, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid12.replaceAirAndLiquidDownwards(world11, Blocks.end_stone.getStateById(a8), 4, 4, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid12.replaceAirAndLiquidDownwards(world11, Blocks.end_stone.getStateById(a9), 7, 4, 5, a3);
        int n11 = a4 = 0;
        while (true) {
            if (n11 >= 4) break;
            ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid21 = a5;
            World world20 = a;
            a5.replaceAirAndLiquidDownwards(world20, Blocks.end_stone.getStateById(a7), 5, 0 - a4, 6 + a4, a3);
            componentScatteredFeaturePieces$JunglePyramid21.replaceAirAndLiquidDownwards(world20, Blocks.end_stone.getStateById(a7), 6, 0 - a4, 6 + a4, a3);
            componentScatteredFeaturePieces$JunglePyramid21.fillWithAir(a, a3, 5, 0 - a4, 7 + a4, 6, 0 - a4, 9 + a4++);
            n11 = a4;
        }
        World world21 = a;
        StructureBoundingBox structureBoundingBox4 = a3;
        a5.fillWithAir(a, structureBoundingBox4, 1, -3, 12, 10, -1, 13);
        a5.fillWithAir(world21, structureBoundingBox4, 1, -3, 1, 3, -1, 13);
        a5.fillWithAir(world21, a3, 1, -3, 1, 9, -1, 5);
        int n12 = a4 = 1;
        while (true) {
            if (n12 > 13) break;
            int n13 = a4;
            a5.fillWithRandomizedBlocks(a, a3, 1, -3, n13, 1, -2, n13, false, a2, junglePyramidsRandomScatteredStones);
            n12 = a4 += 2;
        }
        int n14 = a4 = 2;
        while (true) {
            if (n14 > 12) break;
            int n15 = a4;
            a5.fillWithRandomizedBlocks(a, a3, 1, -1, n15, 3, -1, n15, false, a2, junglePyramidsRandomScatteredStones);
            n14 = a4 += 2;
        }
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid22 = a5;
        World world22 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid23 = a5;
        World world23 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid24 = a5;
        World world24 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid25 = a5;
        World world25 = a;
        World world26 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid26 = a5;
        World world27 = a;
        StructureBoundingBox structureBoundingBox5 = a3;
        a5.fillWithRandomizedBlocks(a, structureBoundingBox5, 2, -2, 1, 5, -2, 1, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world27, structureBoundingBox5, 7, -2, 1, 9, -2, 1, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid26.fillWithRandomizedBlocks(world27, a3, 6, -3, 1, 6, -3, 1, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid26.fillWithRandomizedBlocks(world26, a3, 6, -1, 1, 6, -1, 1, false, a2, junglePyramidsRandomScatteredStones);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid27 = a5;
        componentScatteredFeaturePieces$JunglePyramid27.replaceAirAndLiquidDownwards(world26, Blocks.tripwire_hook.getStateFromMeta(componentScatteredFeaturePieces$JunglePyramid27.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.EAST.getIndex())).withProperty(BlockTripWireHook.POWERED, Boolean.valueOf(true)), 1, -3, 8, a3);
        a5.replaceAirAndLiquidDownwards(world25, Blocks.tripwire_hook.getStateFromMeta(a5.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.UP.getIndex())).withProperty(BlockTripWireHook.POWERED, Boolean.valueOf(true)), 4, -3, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid25.replaceAirAndLiquidDownwards(world25, Blocks.planks.getDefaultState().withProperty(BlockTripWire.DISARMED, Boolean.valueOf(true)), 2, -3, 8, a3);
        componentScatteredFeaturePieces$JunglePyramid25.replaceAirAndLiquidDownwards(a, Blocks.planks.getDefaultState().withProperty(BlockTripWire.DISARMED, Boolean.valueOf(true)), 3, -3, 8, a3);
        a5.replaceAirAndLiquidDownwards(world24, Blocks.redstone_wire.getDefaultState(), 5, -3, 7, a3);
        componentScatteredFeaturePieces$JunglePyramid24.replaceAirAndLiquidDownwards(world24, Blocks.redstone_wire.getDefaultState(), 5, -3, 6, a3);
        componentScatteredFeaturePieces$JunglePyramid24.replaceAirAndLiquidDownwards(a, Blocks.redstone_wire.getDefaultState(), 5, -3, 5, a3);
        a5.replaceAirAndLiquidDownwards(world23, Blocks.redstone_wire.getDefaultState(), 5, -3, 4, a3);
        componentScatteredFeaturePieces$JunglePyramid23.replaceAirAndLiquidDownwards(world23, Blocks.redstone_wire.getDefaultState(), 5, -3, 3, a3);
        componentScatteredFeaturePieces$JunglePyramid23.replaceAirAndLiquidDownwards(a, Blocks.redstone_wire.getDefaultState(), 5, -3, 2, a3);
        a5.replaceAirAndLiquidDownwards(world22, Blocks.redstone_wire.getDefaultState(), 5, -3, 1, a3);
        componentScatteredFeaturePieces$JunglePyramid22.replaceAirAndLiquidDownwards(world22, Blocks.redstone_wire.getDefaultState(), 4, -3, 1, a3);
        componentScatteredFeaturePieces$JunglePyramid22.replaceAirAndLiquidDownwards(a, Blocks.iron_block.getDefaultState(), 3, -3, 1, a3);
        if (!a5.field_74947_h) {
            a5.field_74947_h = a5.generateDispenserContents(a, a3, a2, 3, -2, 1, EnumFacing.WEST.getFrontOffsetY(), field_175815_j, 2);
        }
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid28 = a5;
        World world28 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid29 = a5;
        World world29 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid30 = a5;
        World world30 = a;
        World world31 = a;
        a5.replaceAirAndLiquidDownwards(world31, Blocks.stone_button.getStateById(15), 3, -2, 2, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid31 = a5;
        componentScatteredFeaturePieces$JunglePyramid31.replaceAirAndLiquidDownwards(world31, Blocks.tripwire_hook.getStateFromMeta(componentScatteredFeaturePieces$JunglePyramid31.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.WEST.getIndex())).withProperty(BlockTripWireHook.POWERED, Boolean.valueOf(true)), 7, -3, 1, a3);
        a5.replaceAirAndLiquidDownwards(world30, Blocks.tripwire_hook.getStateFromMeta(a5.getMetadataWithOffset(Blocks.tripwire_hook, EnumFacing.NORTH.getIndex())).withProperty(BlockTripWireHook.POWERED, Boolean.valueOf(true)), 7, -3, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid30.replaceAirAndLiquidDownwards(world30, Blocks.planks.getDefaultState().withProperty(BlockTripWire.DISARMED, Boolean.valueOf(true)), 7, -3, 2, a3);
        componentScatteredFeaturePieces$JunglePyramid30.replaceAirAndLiquidDownwards(a, Blocks.planks.getDefaultState().withProperty(BlockTripWire.DISARMED, Boolean.valueOf(true)), 7, -3, 3, a3);
        a5.replaceAirAndLiquidDownwards(world29, Blocks.planks.getDefaultState().withProperty(BlockTripWire.DISARMED, Boolean.valueOf(true)), 7, -3, 4, a3);
        componentScatteredFeaturePieces$JunglePyramid29.replaceAirAndLiquidDownwards(world29, Blocks.redstone_wire.getDefaultState(), 8, -3, 6, a3);
        componentScatteredFeaturePieces$JunglePyramid29.replaceAirAndLiquidDownwards(a, Blocks.redstone_wire.getDefaultState(), 9, -3, 6, a3);
        a5.replaceAirAndLiquidDownwards(world28, Blocks.redstone_wire.getDefaultState(), 9, -3, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid28.replaceAirAndLiquidDownwards(world28, Blocks.iron_block.getDefaultState(), 9, -3, 4, a3);
        componentScatteredFeaturePieces$JunglePyramid28.replaceAirAndLiquidDownwards(a, Blocks.redstone_wire.getDefaultState(), 9, -2, 4, a3);
        if (!a5.field_74946_k) {
            a5.field_74946_k = a5.generateDispenserContents(a, a3, a2, 9, -2, 3, EnumFacing.UP.getFrontOffsetY(), field_175815_j, 2);
        }
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid32 = a5;
        componentScatteredFeaturePieces$JunglePyramid32.replaceAirAndLiquidDownwards(a, Blocks.stone_button.getStateById(15), 8, -1, 3, a3);
        componentScatteredFeaturePieces$JunglePyramid32.replaceAirAndLiquidDownwards(a, Blocks.stone_button.getStateById(15), 8, -2, 3, a3);
        if (!a5.field_74945_j) {
            WeightedRandomChestContent[] weightedRandomChestContentArray = new WeightedRandomChestContent[1];
            weightedRandomChestContentArray[0] = Items.enchanted_book.getRandom(a2);
            a5.field_74945_j = a5.generateChestContents(a, a3, a2, 8, -3, 3, WeightedRandomChestContent.func_177629_a(field_175816_i, weightedRandomChestContentArray), 2 + a2.nextInt(5));
        }
        World world32 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid33 = a5;
        World world33 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid34 = a5;
        World world34 = a;
        StructureBoundingBox structureBoundingBox6 = a3;
        World world35 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid35 = a5;
        World world36 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid36 = a5;
        World world37 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid37 = a5;
        World world38 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid38 = a5;
        World world39 = a;
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid39 = a5;
        componentScatteredFeaturePieces$JunglePyramid39.replaceAirAndLiquidDownwards(a, Blocks.iron_block.getDefaultState(), 9, -3, 2, a3);
        componentScatteredFeaturePieces$JunglePyramid39.replaceAirAndLiquidDownwards(a, Blocks.iron_block.getDefaultState(), 8, -3, 1, a3);
        a5.replaceAirAndLiquidDownwards(world39, Blocks.iron_block.getDefaultState(), 4, -3, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid38.replaceAirAndLiquidDownwards(world39, Blocks.iron_block.getDefaultState(), 5, -2, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid38.replaceAirAndLiquidDownwards(a, Blocks.iron_block.getDefaultState(), 5, -1, 5, a3);
        a5.replaceAirAndLiquidDownwards(world38, Blocks.iron_block.getDefaultState(), 6, -3, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid37.replaceAirAndLiquidDownwards(world38, Blocks.iron_block.getDefaultState(), 7, -2, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid37.replaceAirAndLiquidDownwards(a, Blocks.iron_block.getDefaultState(), 7, -1, 5, a3);
        a5.replaceAirAndLiquidDownwards(world37, Blocks.iron_block.getDefaultState(), 8, -3, 5, a3);
        componentScatteredFeaturePieces$JunglePyramid36.fillWithRandomizedBlocks(world37, a3, 9, -1, 1, 9, -1, 5, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid36.fillWithAir(a, a3, 8, -3, 8, 10, -1, 10);
        a5.replaceAirAndLiquidDownwards(world36, Blocks.lit_redstone_lamp.getStateById(BlockStoneBrick.CRACKED_META), 8, -2, 11, a3);
        componentScatteredFeaturePieces$JunglePyramid35.replaceAirAndLiquidDownwards(world36, Blocks.lit_redstone_lamp.getStateById(BlockStoneBrick.CRACKED_META), 9, -2, 11, a3);
        componentScatteredFeaturePieces$JunglePyramid35.replaceAirAndLiquidDownwards(world35, Blocks.lit_redstone_lamp.getStateById(BlockStoneBrick.CRACKED_META), 10, -2, 11, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid40 = a5;
        componentScatteredFeaturePieces$JunglePyramid40.replaceAirAndLiquidDownwards(world35, Blocks.heavy_weighted_pressure_plate.getStateById(BlockLever.getMetadataForFacing(EnumFacing.getHorizontal(componentScatteredFeaturePieces$JunglePyramid40.getMetadataWithOffset(Blocks.heavy_weighted_pressure_plate, EnumFacing.WEST.getFrontOffsetY())))), 8, -2, 12, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid41 = a5;
        componentScatteredFeaturePieces$JunglePyramid41.replaceAirAndLiquidDownwards(world35, Blocks.heavy_weighted_pressure_plate.getStateById(BlockLever.getMetadataForFacing(EnumFacing.getHorizontal(componentScatteredFeaturePieces$JunglePyramid41.getMetadataWithOffset(Blocks.heavy_weighted_pressure_plate, EnumFacing.WEST.getFrontOffsetY())))), 9, -2, 12, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid42 = a5;
        componentScatteredFeaturePieces$JunglePyramid42.replaceAirAndLiquidDownwards(world35, Blocks.heavy_weighted_pressure_plate.getStateById(BlockLever.getMetadataForFacing(EnumFacing.getHorizontal(componentScatteredFeaturePieces$JunglePyramid42.getMetadataWithOffset(Blocks.heavy_weighted_pressure_plate, EnumFacing.WEST.getFrontOffsetY())))), 10, -2, 12, a3);
        a5.fillWithRandomizedBlocks(a, structureBoundingBox6, 8, -3, 8, 8, -3, 10, false, a2, junglePyramidsRandomScatteredStones);
        a5.fillWithRandomizedBlocks(world34, structureBoundingBox6, 10, -3, 8, 10, -3, 10, false, a2, junglePyramidsRandomScatteredStones);
        componentScatteredFeaturePieces$JunglePyramid34.replaceAirAndLiquidDownwards(world34, Blocks.iron_block.getDefaultState(), 10, -2, 9, a3);
        componentScatteredFeaturePieces$JunglePyramid34.replaceAirAndLiquidDownwards(a, Blocks.redstone_wire.getDefaultState(), 8, -2, 9, a3);
        a5.replaceAirAndLiquidDownwards(world33, Blocks.redstone_wire.getDefaultState(), 8, -2, 10, a3);
        componentScatteredFeaturePieces$JunglePyramid33.replaceAirAndLiquidDownwards(world33, Blocks.redstone_wire.getDefaultState(), 10, -1, 9, a3);
        componentScatteredFeaturePieces$JunglePyramid33.replaceAirAndLiquidDownwards(world32, Blocks.piston.getStateFromMeta(EnumFacing.DOWN.getFrontOffsetY()), 9, -2, 8, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid43 = a5;
        componentScatteredFeaturePieces$JunglePyramid43.replaceAirAndLiquidDownwards(world32, Blocks.piston.getStateFromMeta(componentScatteredFeaturePieces$JunglePyramid43.getMetadataWithOffset(Blocks.piston, EnumFacing.UP.getFrontOffsetY())), 10, -2, 8, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid44 = a5;
        componentScatteredFeaturePieces$JunglePyramid44.replaceAirAndLiquidDownwards(world32, Blocks.piston.getStateFromMeta(componentScatteredFeaturePieces$JunglePyramid44.getMetadataWithOffset(Blocks.piston, EnumFacing.UP.getFrontOffsetY())), 10, -1, 8, a3);
        ComponentScatteredFeaturePieces$JunglePyramid componentScatteredFeaturePieces$JunglePyramid45 = a5;
        componentScatteredFeaturePieces$JunglePyramid45.replaceAirAndLiquidDownwards(world32, Blocks.powered_repeater.getStateFromMeta(componentScatteredFeaturePieces$JunglePyramid45.getMetadataWithOffset(Blocks.powered_repeater, EnumFacing.WEST.getIndex())), 10, -2, 10, a3);
        if (!a5.field_74948_i) {
            WeightedRandomChestContent[] weightedRandomChestContentArray = new WeightedRandomChestContent[1];
            weightedRandomChestContentArray[0] = Items.enchanted_book.getRandom(a2);
            a5.field_74948_i = a5.generateChestContents(a, a3, a2, 9, -3, 10, WeightedRandomChestContent.func_177629_a(field_175816_i, weightedRandomChestContentArray), 2 + a2.nextInt(5));
        }
        return true;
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

