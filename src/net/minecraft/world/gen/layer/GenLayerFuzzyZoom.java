/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.layer;

import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.gen.layer.GenLayerZoom;

public class GenLayerFuzzyZoom
extends GenLayerZoom {
    @Override
    public int selectModeOrRandom(int a, int a2, int a3, int a4) {
        GenLayerFuzzyZoom a5;
        int[] nArray = new int[4];
        nArray[0] = a;
        nArray[1] = a2;
        nArray[2] = a3;
        nArray[3] = a4;
        return a5.selectRandom(nArray);
    }

    public GenLayerFuzzyZoom(long a, GenLayer a2) {
        super(a, a2);
        GenLayerFuzzyZoom a3;
    }
}

