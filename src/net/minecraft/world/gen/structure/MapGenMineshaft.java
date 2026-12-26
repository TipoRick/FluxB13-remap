/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.world.gen.structure;

import java.util.Map;
import java.util.Random;
import net.minecraft.util.MathHelper;
import net.minecraft.world.gen.structure.MapGenStructure;
import net.minecraft.world.gen.structure.StructureMineshaftStart;
import net.minecraft.world.gen.structure.StructureStart;

public class MapGenMineshaft
extends MapGenStructure {
    private double field_82673_e = 0.004;

    public MapGenMineshaft(Map map) {
        MapGenMineshaft a;
        for (Map.Entry a2 : map.entrySet()) {
            if (!((String)a2.getKey()).equals("chance")) continue;
            a.field_82673_e = MathHelper.parseDoubleWithDefault((String)a2.getValue(), a.field_82673_e);
        }
    }

    @Override
    public StructureStart getStructureStart(int a, int a2) {
        MapGenMineshaft a3;
        MapGenMineshaft mapGenMineshaft = a3;
        return new StructureMineshaftStart(mapGenMineshaft.structureMap, (Random)mapGenMineshaft.field_82673_e, a, a2);
    }

    @Override
    public String getStructureName() {
        return "Mineshaft";
    }

    @Override
    public boolean canSpawnStructureAtCoords(int a, int a2) {
        MapGenMineshaft a3;
        if (a3.field_82673_e.nextDouble() < a3.field_82673_e) {
            if (a3.field_82673_e.nextInt(80) < Math.max(Math.abs(a), Math.abs(a2))) {
                return true;
            }
        }
        return false;
    }

    public MapGenMineshaft() {
        MapGenMineshaft a;
    }
}

