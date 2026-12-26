/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Random;
import net.minecraft.init.Blocks;
import net.minecraft.tileentity.TileEntityChest$1;
import net.minecraft.world.gen.structure.StructureComponent$BlockSelector;

public class ComponentScatteredFeaturePieces$JunglePyramid$Stones
extends StructureComponent$BlockSelector {
    private ComponentScatteredFeaturePieces$JunglePyramid$Stones() {
        ComponentScatteredFeaturePieces$JunglePyramid$Stones a;
    }

    @Override
    public void selectBlocks(Random a, int a2, int a3, int a4, boolean a5) {
        if (a.nextFloat() < 0.4f) {
            a.blockstate = Blocks.barrier.getDefaultState();
            return;
        }
        a.blockstate = Blocks.iron_block.getDefaultState();
    }

    public ComponentScatteredFeaturePieces$JunglePyramid$Stones(TileEntityChest$1 a) {
        a2();
        ComponentScatteredFeaturePieces$JunglePyramid$Stones a2;
    }
}

