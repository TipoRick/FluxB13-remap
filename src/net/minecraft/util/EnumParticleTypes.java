/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 */
package net.minecraft.util;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Map;

public final class EnumParticleTypes
extends Enum {
    public static final /* enum */ EnumParticleTypes EXPLOSION_NORMAL;
    public static final /* enum */ EnumParticleTypes EXPLOSION_LARGE;
    public static final /* enum */ EnumParticleTypes EXPLOSION_HUGE;
    public static final /* enum */ EnumParticleTypes FIREWORKS_SPARK;
    public static final /* enum */ EnumParticleTypes WATER_BUBBLE;
    public static final /* enum */ EnumParticleTypes WATER_SPLASH;
    private final int particleID;
    public static final /* enum */ EnumParticleTypes WATER_WAKE;
    public static final /* enum */ EnumParticleTypes SUSPENDED;
    public static final /* enum */ EnumParticleTypes SUSPENDED_DEPTH;
    private final int argumentCount;
    public static final /* enum */ EnumParticleTypes CRIT;
    public static final /* enum */ EnumParticleTypes CRIT_MAGIC;
    public static final /* enum */ EnumParticleTypes SMOKE_NORMAL;
    public static final /* enum */ EnumParticleTypes SMOKE_LARGE;
    public static final /* enum */ EnumParticleTypes SPELL;
    public static final /* enum */ EnumParticleTypes SPELL_INSTANT;
    public static final /* enum */ EnumParticleTypes SPELL_MOB;
    private static final String[] PARTICLE_NAMES;
    public static final /* enum */ EnumParticleTypes SPELL_MOB_AMBIENT;
    public static final /* enum */ EnumParticleTypes SPELL_WITCH;
    public static final /* enum */ EnumParticleTypes DRIP_WATER;
    public static final /* enum */ EnumParticleTypes DRIP_LAVA;
    public static final /* enum */ EnumParticleTypes VILLAGER_ANGRY;
    public static final /* enum */ EnumParticleTypes VILLAGER_HAPPY;
    public static final /* enum */ EnumParticleTypes TOWN_AURA;
    public static final /* enum */ EnumParticleTypes NOTE;
    private static final EnumParticleTypes[] $VALUES;
    public static final /* enum */ EnumParticleTypes PORTAL;
    private static final Map PARTICLES;
    public static final /* enum */ EnumParticleTypes ENCHANTMENT_TABLE;
    public static final /* enum */ EnumParticleTypes FLAME;
    public static final /* enum */ EnumParticleTypes LAVA;
    public static final /* enum */ EnumParticleTypes FOOTSTEP;
    public static final /* enum */ EnumParticleTypes CLOUD;
    public static final /* enum */ EnumParticleTypes REDSTONE;
    public static final /* enum */ EnumParticleTypes SNOWBALL;
    public static final /* enum */ EnumParticleTypes SNOW_SHOVEL;
    public static final /* enum */ EnumParticleTypes SLIME;
    public static final /* enum */ EnumParticleTypes HEART;
    private final String particleName;
    public static final /* enum */ EnumParticleTypes BARRIER;
    public static final /* enum */ EnumParticleTypes ITEM_CRACK;
    public static final /* enum */ EnumParticleTypes BLOCK_CRACK;
    public static final /* enum */ EnumParticleTypes BLOCK_DUST;
    public static final /* enum */ EnumParticleTypes WATER_DROP;
    public static final /* enum */ EnumParticleTypes ITEM_TAKE;
    public static final /* enum */ EnumParticleTypes MOB_APPEARANCE;
    private final boolean shouldIgnoreRange;

    public String getParticleName() {
        EnumParticleTypes a;
        return a.particleName;
    }

    public int getParticleID() {
        EnumParticleTypes a;
        return a.argumentCount;
    }

    public static EnumParticleTypes valueOf(String a) {
        return Enum.valueOf(EnumParticleTypes.class, a);
    }

    public static EnumParticleTypes getParticleFromId(int a) {
        return (EnumParticleTypes)((Object)PARTICLES.get(a));
    }

    public static String[] getParticleNames() {
        return PARTICLE_NAMES;
    }

    public int getArgumentCount() {
        EnumParticleTypes a;
        return a.particleID;
    }

    static {
        int n;
        VILLAGER_ANGRY = new EnumParticleTypes("EXPLOSION_NORMAL", 0, "explode", 0, true);
        EXPLOSION_NORMAL = new EnumParticleTypes("EXPLOSION_LARGE", 1, "largeexplode", 1, true);
        LAVA = new EnumParticleTypes("EXPLOSION_HUGE", 2, "hugeexplosion", 2, true);
        WATER_BUBBLE = new EnumParticleTypes("FIREWORKS_SPARK", 3, "fireworksSpark", 3, false);
        ENCHANTMENT_TABLE = new EnumParticleTypes("WATER_BUBBLE", 4, "bubble", 4, false);
        SPELL_MOB_AMBIENT = new EnumParticleTypes("WATER_SPLASH", 5, "splash", 5, false);
        DRIP_WATER = new EnumParticleTypes("WATER_WAKE", 6, "wake", 6, false);
        TOWN_AURA = new EnumParticleTypes("SUSPENDED", 7, "suspended", 7, false);
        CRIT = new EnumParticleTypes("SUSPENDED_DEPTH", 8, "depthsuspend", 8, false);
        BARRIER = new EnumParticleTypes("CRIT", 9, "crit", 9, false);
        SPELL_WITCH = new EnumParticleTypes("CRIT_MAGIC", 10, "magicCrit", 10, false);
        SLIME = new EnumParticleTypes("SMOKE_NORMAL", 11, "smoke", 11, false);
        ITEM_CRACK = new EnumParticleTypes("SMOKE_LARGE", 12, "largesmoke", 12, false);
        SNOW_SHOVEL = new EnumParticleTypes("SPELL", 13, "spell", 13, false);
        HEART = new EnumParticleTypes("SPELL_INSTANT", 14, "instantSpell", 14, false);
        SPELL_INSTANT = new EnumParticleTypes("SPELL_MOB", 15, "mobSpell", 15, false);
        SUSPENDED_DEPTH = new EnumParticleTypes("SPELL_MOB_AMBIENT", 16, "mobSpellAmbient", 16, false);
        PORTAL = new EnumParticleTypes("SPELL_WITCH", 17, "witchMagic", 17, false);
        BLOCK_CRACK = new EnumParticleTypes("DRIP_WATER", 18, "dripWater", 18, false);
        SPELL_MOB = new EnumParticleTypes("DRIP_LAVA", 19, "dripLava", 19, false);
        NOTE = new EnumParticleTypes("VILLAGER_ANGRY", 20, "angryVillager", 20, false);
        MOB_APPEARANCE = new EnumParticleTypes("VILLAGER_HAPPY", 21, "happyVillager", 21, false);
        EXPLOSION_HUGE = new EnumParticleTypes("TOWN_AURA", 22, "townaura", 22, false);
        SNOWBALL = new EnumParticleTypes("NOTE", 23, "note", 23, false);
        FIREWORKS_SPARK = new EnumParticleTypes("PORTAL", 24, "portal", 24, false);
        CLOUD = new EnumParticleTypes("ENCHANTMENT_TABLE", 25, "enchantmenttable", 25, false);
        BLOCK_DUST = new EnumParticleTypes("FLAME", 26, "flame", 26, false);
        EXPLOSION_LARGE = new EnumParticleTypes("LAVA", 27, "lava", 27, false);
        SUSPENDED = new EnumParticleTypes("FOOTSTEP", 28, "footstep", 28, false);
        SMOKE_LARGE = new EnumParticleTypes("CLOUD", 29, "cloud", 29, false);
        SMOKE_NORMAL = new EnumParticleTypes("REDSTONE", 30, "reddust", 30, false);
        FLAME = new EnumParticleTypes("SNOWBALL", 31, "snowballpoof", 31, false);
        WATER_SPLASH = new EnumParticleTypes("SNOW_SHOVEL", 32, "snowshovel", 32, false);
        VILLAGER_HAPPY = new EnumParticleTypes("SLIME", 33, "slime", 33, false);
        SPELL = new EnumParticleTypes("HEART", 34, "heart", 34, false);
        WATER_DROP = new EnumParticleTypes("BARRIER", 35, "barrier", 35, false);
        WATER_WAKE = new EnumParticleTypes("ITEM_CRACK", 36, "iconcrack_", 36, false, 2);
        REDSTONE = new EnumParticleTypes("BLOCK_CRACK", 37, "blockcrack_", 37, false, 1);
        ITEM_TAKE = new EnumParticleTypes("BLOCK_DUST", 38, "blockdust_", 38, false, 1);
        FOOTSTEP = new EnumParticleTypes("WATER_DROP", 39, "droplet", 39, false);
        CRIT_MAGIC = new EnumParticleTypes("ITEM_TAKE", 40, "take", 40, false);
        DRIP_LAVA = new EnumParticleTypes("MOB_APPEARANCE", 41, "mobappearance", 41, true);
        EnumParticleTypes[] enumParticleTypesArray = new EnumParticleTypes[42];
        enumParticleTypesArray[0] = VILLAGER_ANGRY;
        enumParticleTypesArray[1] = EXPLOSION_NORMAL;
        enumParticleTypesArray[2] = LAVA;
        enumParticleTypesArray[3] = WATER_BUBBLE;
        enumParticleTypesArray[4] = ENCHANTMENT_TABLE;
        enumParticleTypesArray[5] = SPELL_MOB_AMBIENT;
        enumParticleTypesArray[6] = DRIP_WATER;
        enumParticleTypesArray[7] = TOWN_AURA;
        enumParticleTypesArray[8] = CRIT;
        enumParticleTypesArray[9] = BARRIER;
        enumParticleTypesArray[10] = SPELL_WITCH;
        enumParticleTypesArray[11] = SLIME;
        enumParticleTypesArray[12] = ITEM_CRACK;
        enumParticleTypesArray[13] = SNOW_SHOVEL;
        enumParticleTypesArray[14] = HEART;
        enumParticleTypesArray[15] = SPELL_INSTANT;
        enumParticleTypesArray[16] = SUSPENDED_DEPTH;
        enumParticleTypesArray[17] = PORTAL;
        enumParticleTypesArray[18] = BLOCK_CRACK;
        enumParticleTypesArray[19] = SPELL_MOB;
        enumParticleTypesArray[20] = NOTE;
        enumParticleTypesArray[21] = MOB_APPEARANCE;
        enumParticleTypesArray[22] = EXPLOSION_HUGE;
        enumParticleTypesArray[23] = SNOWBALL;
        enumParticleTypesArray[24] = FIREWORKS_SPARK;
        enumParticleTypesArray[25] = CLOUD;
        enumParticleTypesArray[26] = BLOCK_DUST;
        enumParticleTypesArray[27] = EXPLOSION_LARGE;
        enumParticleTypesArray[28] = SUSPENDED;
        enumParticleTypesArray[29] = SMOKE_LARGE;
        enumParticleTypesArray[30] = SMOKE_NORMAL;
        enumParticleTypesArray[31] = FLAME;
        enumParticleTypesArray[32] = WATER_SPLASH;
        enumParticleTypesArray[33] = VILLAGER_HAPPY;
        enumParticleTypesArray[34] = SPELL;
        enumParticleTypesArray[35] = WATER_DROP;
        enumParticleTypesArray[36] = WATER_WAKE;
        enumParticleTypesArray[37] = REDSTONE;
        enumParticleTypesArray[38] = ITEM_TAKE;
        enumParticleTypesArray[39] = FOOTSTEP;
        enumParticleTypesArray[40] = CRIT_MAGIC;
        enumParticleTypesArray[41] = DRIP_LAVA;
        $VALUES = enumParticleTypesArray;
        PARTICLES = Maps.newHashMap();
        ArrayList a = Lists.newArrayList();
        EnumParticleTypes[] enumParticleTypesArray2 = EnumParticleTypes.values();
        int n2 = enumParticleTypesArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumParticleTypes a2 = enumParticleTypesArray2[n];
            PARTICLES.put(a2.getArgumentCount(), a2);
            if (!a2.getParticleName().endsWith("_")) {
                a.add(a2.getParticleName());
            }
            n3 = ++n;
        }
        ArrayList arrayList = a;
        PARTICLE_NAMES = arrayList.toArray(new String[arrayList.size()]);
    }

    public boolean getShouldIgnoreRange() {
        EnumParticleTypes a;
        if (a.argumentCount > 0) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumParticleTypes(boolean bl, int n) {
        void var6_4;
        void a;
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EnumParticleTypes a4;
        EnumParticleTypes enumParticleTypes = a4;
        EnumParticleTypes enumParticleTypes2 = a4;
        enumParticleTypes2.particleName = a3;
        enumParticleTypes2.particleID = a2;
        enumParticleTypes.shouldIgnoreRange = a;
        enumParticleTypes.argumentCount = var6_4;
    }

    public boolean hasArguments() {
        EnumParticleTypes a;
        return a.shouldIgnoreRange;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumParticleTypes(boolean a) {
        a4((String)var1_-1, (int)var2_-1, (String)a, (int)a3, (boolean)a2, 0);
        void a2;
        void a3;
        void var2_-1;
        void var1_-1;
        EnumParticleTypes a4;
    }

    public static EnumParticleTypes[] values() {
        return (EnumParticleTypes[])$VALUES.clone();
    }
}

