/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.audio;

import com.google.common.collect.Maps;
import java.util.Map;

public final class SoundCategory
extends Enum {
    private static final Map NAME_CATEGORY_MAP;
    public static final /* enum */ SoundCategory MASTER;
    private final int categoryId;
    public static final /* enum */ SoundCategory MUSIC;
    public static final /* enum */ SoundCategory RECORDS;
    public static final /* enum */ SoundCategory WEATHER;
    public static final /* enum */ SoundCategory BLOCKS;
    private static final Map ID_CATEGORY_MAP;
    public static final /* enum */ SoundCategory MOBS;
    public static final /* enum */ SoundCategory ANIMALS;
    public static final /* enum */ SoundCategory PLAYERS;
    private static final SoundCategory[] $VALUES;
    public static final /* enum */ SoundCategory AMBIENT;
    private final String categoryName;

    public int getCategoryId() {
        SoundCategory a;
        return a.categoryId;
    }

    public static SoundCategory valueOf(String a) {
        return Enum.valueOf(SoundCategory.class, a);
    }

    /*
     * WARNING - void declaration
     */
    private SoundCategory() {
        void var4_1;
        void a;
        void var2_-1;
        void var1_-1;
        SoundCategory a2;
        SoundCategory soundCategory = a2;
        soundCategory.categoryName = a;
        soundCategory.categoryId = var4_1;
    }

    public static SoundCategory[] values() {
        return (SoundCategory[])$VALUES.clone();
    }

    public String getCategoryName() {
        SoundCategory a;
        return a.categoryName;
    }

    static {
        int n;
        MASTER = new SoundCategory("MASTER", 0, "master", 0);
        AMBIENT = new SoundCategory("MUSIC", 1, "music", 1);
        RECORDS = new SoundCategory("RECORDS", 2, "record", 2);
        MOBS = new SoundCategory("WEATHER", 3, "weather", 3);
        BLOCKS = new SoundCategory("BLOCKS", 4, "block", 4);
        MUSIC = new SoundCategory("MOBS", 5, "hostile", 5);
        PLAYERS = new SoundCategory("ANIMALS", 6, "neutral", 6);
        WEATHER = new SoundCategory("PLAYERS", 7, "player", 7);
        ANIMALS = new SoundCategory("AMBIENT", 8, "ambient", 8);
        SoundCategory[] soundCategoryArray = new SoundCategory[9];
        soundCategoryArray[0] = MASTER;
        soundCategoryArray[1] = AMBIENT;
        soundCategoryArray[2] = RECORDS;
        soundCategoryArray[3] = MOBS;
        soundCategoryArray[4] = BLOCKS;
        soundCategoryArray[5] = MUSIC;
        soundCategoryArray[6] = PLAYERS;
        soundCategoryArray[7] = WEATHER;
        soundCategoryArray[8] = ANIMALS;
        $VALUES = soundCategoryArray;
        NAME_CATEGORY_MAP = Maps.newHashMap();
        ID_CATEGORY_MAP = Maps.newHashMap();
        SoundCategory[] soundCategoryArray2 = SoundCategory.values();
        int n2 = soundCategoryArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            SoundCategory a = soundCategoryArray2[n];
            if (NAME_CATEGORY_MAP.containsKey(a.getCategoryName()) || ID_CATEGORY_MAP.containsKey(a.getCategoryId())) {
                throw new Error(new StringBuilder().insert(0, "Clash in Sound Category ID & Name pools! Cannot insert ").append((Object)a).toString());
            }
            NAME_CATEGORY_MAP.put(a.getCategoryName(), a);
            ID_CATEGORY_MAP.put(a.getCategoryId(), a);
            n3 = ++n;
        }
    }

    public static SoundCategory getCategory(String a) {
        return (SoundCategory)((Object)NAME_CATEGORY_MAP.get(a));
    }
}

