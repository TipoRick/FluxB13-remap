/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.item;

import com.google.common.collect.Maps;
import java.util.Map;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemStack;

public final class ItemFishFood$FishType
extends Enum {
    public static final /* enum */ ItemFishFood$FishType COD;
    private static final ItemFishFood$FishType[] $VALUES;
    private final float uncookedSaturationModifier;
    public static final /* enum */ ItemFishFood$FishType SALMON;
    private static final Map META_LOOKUP;
    private final int meta;
    private final int uncookedHealAmount;
    public static final /* enum */ ItemFishFood$FishType CLOWNFISH;
    private final String unlocalizedName;
    private final float cookedSaturationModifier;
    private boolean cookable;
    public static final /* enum */ ItemFishFood$FishType PUFFERFISH;
    private final int cookedHealAmount;

    public String getUnlocalizedName() {
        ItemFishFood$FishType a;
        return a.unlocalizedName;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ItemFishFood$FishType(int n3, float f) {
        void a;
        void a2;
        void a3;
        void a4;
        void var2_-1;
        void var1_-1;
        ItemFishFood$FishType a5;
        ItemFishFood$FishType itemFishFood$FishType = a5;
        ItemFishFood$FishType itemFishFood$FishType2 = a5;
        ItemFishFood$FishType itemFishFood$FishType3 = a5;
        ItemFishFood$FishType itemFishFood$FishType4 = a5;
        itemFishFood$FishType4.cookable = false;
        itemFishFood$FishType4.uncookedHealAmount = a4;
        itemFishFood$FishType3.unlocalizedName = a3;
        itemFishFood$FishType3.meta = a2;
        itemFishFood$FishType2.cookedSaturationModifier = a;
        itemFishFood$FishType2.cookedHealAmount = 0;
        itemFishFood$FishType.uncookedSaturationModifier = 0.0f;
        itemFishFood$FishType.cookable = false;
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private ItemFishFood$FishType(int n3, float f, int n4, float f2) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void var2_-1;
        void var1_-1;
        ItemFishFood$FishType a7;
        ItemFishFood$FishType itemFishFood$FishType = a7;
        ItemFishFood$FishType itemFishFood$FishType2 = a7;
        ItemFishFood$FishType itemFishFood$FishType3 = a7;
        ItemFishFood$FishType itemFishFood$FishType4 = a7;
        itemFishFood$FishType4.cookable = false;
        itemFishFood$FishType4.uncookedHealAmount = a6;
        itemFishFood$FishType3.unlocalizedName = a5;
        itemFishFood$FishType3.meta = a4;
        itemFishFood$FishType2.cookedSaturationModifier = a3;
        itemFishFood$FishType2.cookedHealAmount = a2;
        itemFishFood$FishType.uncookedSaturationModifier = a;
        itemFishFood$FishType.cookable = true;
    }

    public static ItemFishFood$FishType byItemStack(ItemStack a) {
        if (a.getItem() instanceof ItemFishFood) {
            return ItemFishFood$FishType.byMetadata(a.getMetadata());
        }
        return COD;
    }

    public boolean canCook() {
        ItemFishFood$FishType a;
        return a.cookable;
    }

    static {
        int n;
        COD = new ItemFishFood$FishType("COD", 0, 0, "cod", 2, 0.1f, 5, 0.6f);
        SALMON = new ItemFishFood$FishType("SALMON", 1, 1, "salmon", 2, 0.1f, 6, 0.8f);
        CLOWNFISH = new ItemFishFood$FishType("CLOWNFISH", 2, 2, "clownfish", 1, 0.1f);
        PUFFERFISH = new ItemFishFood$FishType("PUFFERFISH", 3, 3, "pufferfish", 1, 0.1f);
        ItemFishFood$FishType[] itemFishFood$FishTypeArray = new ItemFishFood$FishType[4];
        itemFishFood$FishTypeArray[0] = COD;
        itemFishFood$FishTypeArray[1] = SALMON;
        itemFishFood$FishTypeArray[2] = CLOWNFISH;
        itemFishFood$FishTypeArray[3] = PUFFERFISH;
        $VALUES = itemFishFood$FishTypeArray;
        META_LOOKUP = Maps.newHashMap();
        ItemFishFood$FishType[] itemFishFood$FishTypeArray2 = ItemFishFood$FishType.values();
        int n2 = itemFishFood$FishTypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            ItemFishFood$FishType a = itemFishFood$FishTypeArray2[n];
            META_LOOKUP.put(a.getUncookedHealAmount(), a);
            n3 = ++n;
        }
    }

    public float getUncookedSaturationModifier() {
        ItemFishFood$FishType a;
        return a.uncookedSaturationModifier;
    }

    public float getCookedSaturationModifier() {
        ItemFishFood$FishType a;
        return a.cookedSaturationModifier;
    }

    public static ItemFishFood$FishType[] values() {
        return (ItemFishFood$FishType[])$VALUES.clone();
    }

    public int getMetadata() {
        ItemFishFood$FishType a;
        return a.meta;
    }

    public static ItemFishFood$FishType byMetadata(int a) {
        ItemFishFood$FishType a2 = (ItemFishFood$FishType)((Object)META_LOOKUP.get(a));
        if (a2 == null) {
            return COD;
        }
        return a2;
    }

    public int getUncookedHealAmount() {
        ItemFishFood$FishType a;
        return a.uncookedHealAmount;
    }

    public static ItemFishFood$FishType valueOf(String a) {
        return Enum.valueOf(ItemFishFood$FishType.class, a);
    }

    public int getCookedHealAmount() {
        ItemFishFood$FishType a;
        return a.cookedHealAmount;
    }
}

