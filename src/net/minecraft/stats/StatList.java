/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
package net.minecraft.stats;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.entity.EntityList;
import net.minecraft.entity.EntityList$EntityEggInfo;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.CraftingManager;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatBasic;
import net.minecraft.stats.StatCrafting;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.ResourceLocation;

public class StatList {
    public static StatBase leaveGameStat;
    public static StatBase minutesPlayedStat;
    public static StatBase timeSinceDeathStat;
    public static StatBase distanceWalkedStat;
    public static StatBase distanceCrouchedStat;
    public static StatBase distanceSprintedStat;
    public static StatBase distanceSwumStat;
    public static StatBase distanceFallenStat;
    public static StatBase distanceClimbedStat;
    public static StatBase distanceFlownStat;
    public static List allStats;
    public static StatBase distanceDoveStat;
    public static StatBase distanceByMinecartStat;
    public static StatBase distanceByBoatStat;
    public static StatBase distanceByPigStat;
    public static StatBase distanceByHorseStat;
    public static StatBase jumpStat;
    public static StatBase dropStat;
    public static StatBase damageDealtStat;
    public static StatBase damageTakenStat;
    public static StatBase deathsStat;
    public static final StatBase[] mineBlockStatArray;
    public static StatBase mobKillsStat;
    public static StatBase animalsBredStat;
    public static StatBase playerKillsStat;
    public static StatBase fishCaughtStat;
    public static StatBase junkFishedStat;
    public static StatBase treasureFishedStat;
    public static final StatBase[] objectCraftStats;
    public static StatBase timesTalkedToVillagerStat;
    public static StatBase timesTradedWithVillagerStat;
    public static StatBase field_181724_H;
    public static StatBase field_181725_I;
    public static StatBase field_181726_J;
    public static StatBase field_181727_K;
    public static StatBase field_181728_L;
    public static List generalStats;
    public static StatBase field_181729_M;
    public static List itemStats;
    public static StatBase field_181730_N;
    public static StatBase field_181731_O;
    public static StatBase field_181732_P;
    public static StatBase field_181733_Q;
    public static List objectMineStats;
    public static Map oneShotStats;
    public static StatBase field_181734_R;
    public static StatBase field_181735_S;
    public static StatBase field_181736_T;
    public static StatBase field_181737_U;
    public static StatBase field_181738_V;
    public static StatBase field_181739_W;
    public static StatBase field_181740_X;
    public static StatBase field_181741_Y;
    public static StatBase field_181742_Z;
    public static final StatBase[] objectUseStats;
    public static StatBase field_181723_aa;
    public static final StatBase[] objectBreakStats;

    private static String func_180204_a(Item a) {
        ResourceLocation a2 = (ResourceLocation)Item.itemRegistry.getNameForObject(a);
        if (a2 != null) {
            return a2.getResourcePath().replace(':', '.');
        }
        return null;
    }

    private static void init() {
        for (Block a : Block.blockRegistry) {
            Item a2 = Item.getItemFromBlock(a);
            if (a2 == null) continue;
            int a3 = Block.getIdFromBlock(a);
            String a4 = StatList.func_180204_a(a2);
            if (a4 == null || !a.isFullCube()) continue;
            Object[] objectArray = new Object[1];
            objectArray[0] = new ItemStack(a).getChatComponent();
            StatList.objectCraftStats[a3] = new StatCrafting("stat.mineBlock.", a4, new ChatComponentTranslation("stat.mineBlock", objectArray), a2).registerStat();
            itemStats.add((StatCrafting)objectCraftStats[a3]);
        }
        StatList.replaceAllSimilarBlocks(objectCraftStats);
    }

    public static StatBase getStatKillEntity(EntityList$EntityEggInfo a) {
        String a2 = EntityList.getStringFromID(a.primaryColor);
        if (a2 == null) {
            return null;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = new ChatComponentTranslation(new StringBuilder().insert(0, "entity.").append(a2).append(".name").toString(), new Object[0]);
        return new StatBase(new StringBuilder().insert(0, "stat.killEntity.").append(a2).toString(), new ChatComponentTranslation("stat.entityKill", objectArray)).registerStat();
    }

    private static void initCraftableStats() {
        HashSet a = Sets.newHashSet();
        for (Object a2 : CraftingManager.getInstance().getRecipeList()) {
            if (a2.getRecipeOutput() == null) continue;
            a.add(a2.getRecipeOutput().getItem());
        }
        Iterator<Object> iterator = FurnaceRecipes.instance().getSmeltingList().values().iterator();
        Iterator<Object> iterator2 = iterator;
        while (iterator2.hasNext()) {
            Object a2;
            a2 = (ItemStack)iterator.next();
            iterator2 = iterator;
            a.add(((ItemStack)a2).getItem());
        }
        for (Object a2 : a) {
            ItemStack itemStack;
            if (a2 == null) continue;
            Object object = a2;
            int a3 = Item.getIdFromItem((Item)object);
            String a4 = StatList.func_180204_a((Item)object);
            if (a4 == null) continue;
            Object[] objectArray = new Object[1];
            itemStack.setItem((Item)a2);
            objectArray[0] = itemStack.getChatComponent();
            StatList.objectBreakStats[a3] = new StatCrafting("stat.craftItem.", a4, new ChatComponentTranslation("stat.craftItem", objectArray), (Item)a2).registerStat();
        }
        StatList.replaceAllSimilarBlocks(objectBreakStats);
    }

    public static void initMiningStats() {
        StatList.init();
        StatList.initStats();
        StatList.method1988();
        StatList.initCraftableStats();
        AchievementList.method225();
        EntityList.method2369();
    }

    private static void initStats() {
        for (Item a : Item.itemRegistry) {
            ItemStack itemStack;
            if (a == null) continue;
            Item item = a;
            int a2 = Item.getIdFromItem(item);
            String a3 = StatList.func_180204_a(item);
            if (a3 == null) continue;
            Object[] objectArray = new Object[1];
            itemStack.setItem(a);
            objectArray[0] = itemStack.getChatComponent();
            StatList.objectUseStats[a2] = new StatCrafting("stat.useItem.", a3, new ChatComponentTranslation("stat.useItem", objectArray), a).registerStat();
            if (a instanceof ItemBlock) continue;
            objectMineStats.add((StatCrafting)objectUseStats[a2]);
        }
        StatList.replaceAllSimilarBlocks(objectUseStats);
    }

    private static void replaceAllSimilarBlocks(StatBase[] a) {
        StatBase[] statBaseArray = a;
        StatBase[] statBaseArray2 = a;
        StatList.mergeStatBases(statBaseArray, Blocks.lava, Blocks.flowing_lava);
        StatList.mergeStatBases(statBaseArray2, Blocks.water, Blocks.flowing_water);
        StatList.mergeStatBases(statBaseArray, Blocks.red_sandstone, Blocks.sandstone);
        StatList.mergeStatBases(statBaseArray2, Blocks.stone_pressure_plate, Blocks.standing_sign);
        StatList.mergeStatBases(statBaseArray, Blocks.netherrack, Blocks.hay_block);
        StatList.mergeStatBases(statBaseArray2, Blocks.unpowered_repeater, Blocks.powered_repeater);
        StatList.mergeStatBases(statBaseArray, Blocks.powered_comparator, Blocks.unpowered_comparator);
        StatList.mergeStatBases(statBaseArray2, Blocks.golden_rail, Blocks.emerald_ore);
        StatList.mergeStatBases(statBaseArray, Blocks.birch_stairs, Blocks.stonebrick);
        StatList.mergeStatBases(statBaseArray2, Blocks.double_stone_slab2, Blocks.double_wooden_slab);
        StatList.mergeStatBases(statBaseArray, Blocks.stone_slab, Blocks.wooden_slab);
        StatList.mergeStatBases(statBaseArray2, Blocks.double_stone_slab, Blocks.stone_slab2);
        StatList.mergeStatBases(statBaseArray, Blocks.grass, Blocks.hardened_clay);
        StatList.mergeStatBases(statBaseArray2, Blocks.quartz_block, Blocks.hardened_clay);
    }

    public static void initItemDepleteStats() {
        oneShotStats = Maps.newHashMap();
        generalStats = Lists.newArrayList();
        allStats = Lists.newArrayList();
        objectMineStats = Lists.newArrayList();
        itemStats = Lists.newArrayList();
        jumpStat = new StatBasic("stat.leaveGame", new ChatComponentTranslation("stat.leaveGame", new Object[0])).initIndependentStat().registerStat();
        field_181734_R = new StatBasic("stat.playOneMinute", new ChatComponentTranslation("stat.playOneMinute", new Object[0]), StatBase.field_111202_k).initIndependentStat().registerStat();
        field_181731_O = new StatBasic("stat.timeSinceDeath", new ChatComponentTranslation("stat.timeSinceDeath", new Object[0]), StatBase.field_111202_k).initIndependentStat().registerStat();
        timesTradedWithVillagerStat = new StatBasic("stat.walkOneCm", new ChatComponentTranslation("stat.walkOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        distanceFallenStat = new StatBasic("stat.crouchOneCm", new ChatComponentTranslation("stat.crouchOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181732_P = new StatBasic("stat.sprintOneCm", new ChatComponentTranslation("stat.sprintOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181739_W = new StatBasic("stat.swimOneCm", new ChatComponentTranslation("stat.swimOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        distanceByMinecartStat = new StatBasic("stat.fallOneCm", new ChatComponentTranslation("stat.fallOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        damageDealtStat = new StatBasic("stat.climbOneCm", new ChatComponentTranslation("stat.climbOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181726_J = new StatBasic("stat.flyOneCm", new ChatComponentTranslation("stat.flyOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181727_K = new StatBasic("stat.diveOneCm", new ChatComponentTranslation("stat.diveOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181728_L = new StatBasic("stat.minecartOneCm", new ChatComponentTranslation("stat.minecartOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181741_Y = new StatBasic("stat.boatOneCm", new ChatComponentTranslation("stat.boatOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        junkFishedStat = new StatBasic("stat.pigOneCm", new ChatComponentTranslation("stat.pigOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        field_181740_X = new StatBasic("stat.horseOneCm", new ChatComponentTranslation("stat.horseOneCm", new Object[0]), StatBase.type).initIndependentStat().registerStat();
        distanceByPigStat = new StatBasic("stat.jump", new ChatComponentTranslation("stat.jump", new Object[0])).initIndependentStat().registerStat();
        deathsStat = new StatBasic("stat.drop", new ChatComponentTranslation("stat.drop", new Object[0])).initIndependentStat().registerStat();
        distanceByBoatStat = new StatBasic("stat.damageDealt", new ChatComponentTranslation("stat.damageDealt", new Object[0]), StatBase.distanceStatType).registerStat();
        playerKillsStat = new StatBasic("stat.damageTaken", new ChatComponentTranslation("stat.damageTaken", new Object[0]), StatBase.distanceStatType).registerStat();
        field_181735_S = new StatBasic("stat.deaths", new ChatComponentTranslation("stat.deaths", new Object[0])).registerStat();
        distanceClimbedStat = new StatBasic("stat.mobKills", new ChatComponentTranslation("stat.mobKills", new Object[0])).registerStat();
        animalsBredStat = new StatBasic("stat.animalsBred", new ChatComponentTranslation("stat.animalsBred", new Object[0])).registerStat();
        field_181725_I = new StatBasic("stat.playerKills", new ChatComponentTranslation("stat.playerKills", new Object[0])).registerStat();
        field_181733_Q = new StatBasic("stat.fishCaught", new ChatComponentTranslation("stat.fishCaught", new Object[0])).registerStat();
        minutesPlayedStat = new StatBasic("stat.junkFished", new ChatComponentTranslation("stat.junkFished", new Object[0])).registerStat();
        dropStat = new StatBasic("stat.treasureFished", new ChatComponentTranslation("stat.treasureFished", new Object[0])).registerStat();
        treasureFishedStat = new StatBasic("stat.talkedToVillager", new ChatComponentTranslation("stat.talkedToVillager", new Object[0])).registerStat();
        distanceByHorseStat = new StatBasic("stat.tradedWithVillager", new ChatComponentTranslation("stat.tradedWithVillager", new Object[0])).registerStat();
        distanceWalkedStat = new StatBasic("stat.cakeSlicesEaten", new ChatComponentTranslation("stat.cakeSlicesEaten", new Object[0])).registerStat();
        field_181729_M = new StatBasic("stat.cauldronFilled", new ChatComponentTranslation("stat.cauldronFilled", new Object[0])).registerStat();
        fishCaughtStat = new StatBasic("stat.cauldronUsed", new ChatComponentTranslation("stat.cauldronUsed", new Object[0])).registerStat();
        damageTakenStat = new StatBasic("stat.armorCleaned", new ChatComponentTranslation("stat.armorCleaned", new Object[0])).registerStat();
        timesTalkedToVillagerStat = new StatBasic("stat.bannerCleaned", new ChatComponentTranslation("stat.bannerCleaned", new Object[0])).registerStat();
        mobKillsStat = new StatBasic("stat.brewingstandInteraction", new ChatComponentTranslation("stat.brewingstandInteraction", new Object[0])).registerStat();
        field_181736_T = new StatBasic("stat.beaconInteraction", new ChatComponentTranslation("stat.beaconInteraction", new Object[0])).registerStat();
        field_181742_Z = new StatBasic("stat.dropperInspected", new ChatComponentTranslation("stat.dropperInspected", new Object[0])).registerStat();
        distanceDoveStat = new StatBasic("stat.hopperInspected", new ChatComponentTranslation("stat.hopperInspected", new Object[0])).registerStat();
        field_181724_H = new StatBasic("stat.dispenserInspected", new ChatComponentTranslation("stat.dispenserInspected", new Object[0])).registerStat();
        timeSinceDeathStat = new StatBasic("stat.noteblockPlayed", new ChatComponentTranslation("stat.noteblockPlayed", new Object[0])).registerStat();
        field_181730_N = new StatBasic("stat.noteblockTuned", new ChatComponentTranslation("stat.noteblockTuned", new Object[0])).registerStat();
        field_181737_U = new StatBasic("stat.flowerPotted", new ChatComponentTranslation("stat.flowerPotted", new Object[0])).registerStat();
        distanceFlownStat = new StatBasic("stat.trappedChestTriggered", new ChatComponentTranslation("stat.trappedChestTriggered", new Object[0])).registerStat();
        field_181723_aa = new StatBasic("stat.enderchestOpened", new ChatComponentTranslation("stat.enderchestOpened", new Object[0])).registerStat();
        field_181738_V = new StatBasic("stat.itemEnchanted", new ChatComponentTranslation("stat.itemEnchanted", new Object[0])).registerStat();
        leaveGameStat = new StatBasic("stat.recordPlayed", new ChatComponentTranslation("stat.recordPlayed", new Object[0])).registerStat();
        distanceSprintedStat = new StatBasic("stat.furnaceInteraction", new ChatComponentTranslation("stat.furnaceInteraction", new Object[0])).registerStat();
        distanceSwumStat = new StatBasic("stat.craftingTableInteraction", new ChatComponentTranslation("stat.workbenchInteraction", new Object[0])).registerStat();
        distanceCrouchedStat = new StatBasic("stat.chestOpened", new ChatComponentTranslation("stat.chestOpened", new Object[0])).registerStat();
        objectCraftStats = new StatBase[4096];
        objectBreakStats = new StatBase[32000];
        objectUseStats = new StatBase[32000];
        mineBlockStatArray = new StatBase[32000];
    }

    public static StatBase getStatEntityKilledBy(EntityList$EntityEggInfo a) {
        String a2 = EntityList.getStringFromID(a.primaryColor);
        if (a2 == null) {
            return null;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = new ChatComponentTranslation(new StringBuilder().insert(0, "entity.").append(a2).append(".name").toString(), new Object[0]);
        return new StatBase(new StringBuilder().insert(0, "stat.entityKilledBy.").append(a2).toString(), new ChatComponentTranslation("stat.entityKilledBy", objectArray)).registerStat();
    }

    public static StatBase getOneShotStat(String a) {
        return (StatBase)oneShotStats.get(a);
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

    private static void method1988() {
        for (Item a : Item.itemRegistry) {
            ItemStack itemStack;
            if (a == null) continue;
            Item item = a;
            int a2 = Item.getIdFromItem(item);
            String a3 = StatList.func_180204_a(item);
            if (a3 == null || !a.isFull3D()) continue;
            Object[] objectArray = new Object[1];
            itemStack.setItem(a);
            objectArray[0] = itemStack.getChatComponent();
            StatList.mineBlockStatArray[a2] = new StatCrafting("stat.breakItem.", a3, new ChatComponentTranslation("stat.breakItem", objectArray), a).registerStat();
        }
        StatList.replaceAllSimilarBlocks(mineBlockStatArray);
    }

    /*
     * WARNING - void declaration
     */
    private static void mergeStatBases(StatBase[] statBaseArray, Block block, Block block2) {
        StatBase[] a;
        void a2;
        void a3;
        int a4 = Block.getIdFromBlock((Block)a3);
        int a5 = Block.getIdFromBlock((Block)a2);
        if (statBaseArray[a4] != null && a[a5] == null) {
            a[a5] = a[a4];
            return;
        }
        generalStats.remove(a[a4]);
        itemStats.remove(a[a4]);
        allStats.remove(a[a4]);
        a[a4] = a[a5];
    }
}

