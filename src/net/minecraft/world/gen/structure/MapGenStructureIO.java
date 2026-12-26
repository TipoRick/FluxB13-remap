/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.world.gen.structure;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.ComponentScatteredFeaturePieces;
import net.minecraft.world.gen.structure.MapGenNetherBridge$Start;
import net.minecraft.world.gen.structure.MapGenScatteredFeature$Start;
import net.minecraft.world.gen.structure.MapGenStronghold$Start;
import net.minecraft.world.gen.structure.MapGenVillage$Start;
import net.minecraft.world.gen.structure.StructureComponent;
import net.minecraft.world.gen.structure.StructureMineshaftPieces;
import net.minecraft.world.gen.structure.StructureMineshaftStart;
import net.minecraft.world.gen.structure.StructureNetherBridgePieces;
import net.minecraft.world.gen.structure.StructureOceanMonument$StartMonument;
import net.minecraft.world.gen.structure.StructureOceanMonumentPieces;
import net.minecraft.world.gen.structure.StructureStart;
import net.minecraft.world.gen.structure.StructureStrongholdPieces;
import net.minecraft.world.gen.structure.StructureVillagePieces;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MapGenStructureIO {
    private static final Logger logger = LogManager.getLogger();
    private static Map startNameToClassMap;
    private static Map startClassToNameMap;
    private static Map componentNameToClassMap;
    private static Map componentClassToNameMap;

    public static String getStructureStartName(StructureStart a) {
        return (String)componentNameToClassMap.get(a.getClass());
    }

    public static StructureStart getStructureStart(NBTTagCompound a, World a2) {
        StructureStart a3 = null;
        try {
            Class a4 = (Class)componentClassToNameMap.get(a.getString("id"));
            if (a4 != null) {
                a3 = (StructureStart)a4.newInstance();
            }
        }
        catch (Exception a5) {
            logger.warn(new StringBuilder().insert(0, "Failed Start with id ").append(a.getString("id")).toString());
            a5.printStackTrace();
        }
        if (a3 != null) {
            StructureStart structureStart = a3;
            structureStart.readStructureComponentsFromNBT(a2, a);
            return structureStart;
        }
        logger.warn(new StringBuilder().insert(0, "Skipping Structure with id ").append(a.getString("id")).toString());
        return a3;
    }

    public static void registerStructure(Class a, String a2) {
        startNameToClassMap.put(a2, a);
        startClassToNameMap.put(a, a2);
    }

    static {
        componentClassToNameMap = Maps.newHashMap();
        componentNameToClassMap = Maps.newHashMap();
        startNameToClassMap = Maps.newHashMap();
        startClassToNameMap = Maps.newHashMap();
        MapGenStructureIO.registerStructureComponent(StructureMineshaftStart.class, "Mineshaft");
        MapGenStructureIO.registerStructureComponent(MapGenVillage.Start.class, "Village");
        MapGenStructureIO.registerStructureComponent(MapGenNetherBridge.Start.class, "Fortress");
        MapGenStructureIO.registerStructureComponent(MapGenStronghold$Start.class, "Stronghold");
        MapGenStructureIO.registerStructureComponent(MapGenScatteredFeature$Start.class, "Temple");
        MapGenStructureIO.registerStructureComponent(StructureOceanMonument$StartMonument.class, "Monument");
        StructureMineshaftPieces.<clinit>();
        StructureVillagePieces.registerVillagePieces();
        StructureNetherBridgePieces.method1804();
        StructureStrongholdPieces.<clinit>();
        ComponentScatteredFeaturePieces.method2092();
        StructureOceanMonumentPieces.registerOceanMonumentPieces();
    }

    public static StructureComponent getStructureComponent(NBTTagCompound a, World a2) {
        StructureComponent a3 = null;
        try {
            Class a4 = (Class)startNameToClassMap.get(a.getString("id"));
            if (a4 != null) {
                a3 = (StructureComponent)a4.newInstance();
            }
        }
        catch (Exception a5) {
            logger.warn(new StringBuilder().insert(0, "Failed Piece with id ").append(a.getString("id")).toString());
            a5.printStackTrace();
        }
        if (a3 != null) {
            StructureComponent structureComponent = a3;
            structureComponent.readStructureBaseNBT(a2, a);
            return structureComponent;
        }
        logger.warn(new StringBuilder().insert(0, "Skipping Piece with id ").append(a.getString("id")).toString());
        return a3;
    }

    public MapGenStructureIO() {
        MapGenStructureIO a;
    }

    private static void registerStructureComponent(Class a, String a2) {
        componentClassToNameMap.put(a2, a);
        componentNameToClassMap.put(a, a2);
    }

    public static String getStructureComponentName(StructureComponent a) {
        return (String)startClassToNameMap.get(a.getClass());
    }
}

