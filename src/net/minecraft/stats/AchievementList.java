/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.stats;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.Achievement;
import net.minecraft.util.JsonSerializableSet;

public class AchievementList {
    public static Achievement openInventory;
    public static Achievement mineWood;
    public static int minDisplayColumn;
    public static Achievement buildWorkBench;
    public static Achievement buildPickaxe;
    public static Achievement buildFurnace;
    public static Achievement acquireIron;
    public static int minDisplayRow;
    public static Achievement buildHoe;
    public static Achievement makeBread;
    public static Achievement bakeCake;
    public static Achievement buildBetterPickaxe;
    public static Achievement cookFish;
    public static Achievement onARail;
    public static Achievement buildSword;
    public static Achievement killEnemy;
    public static Achievement killCow;
    public static Achievement flyPig;
    public static Achievement snipeSkeleton;
    public static Achievement diamonds;
    public static Achievement diamondsToYou;
    public static int maxDisplayColumn;
    public static Achievement portal;
    public static Achievement ghast;
    public static Achievement blazeRod;
    public static List achievementList;
    public static Achievement potion;
    public static int maxDisplayRow;
    public static Achievement theEnd;
    public static Achievement theEnd2;
    public static Achievement enchantments;
    public static Achievement overkill;
    public static Achievement bookcase;
    public static Achievement breedCow;
    public static Achievement spawnWither;
    public static Achievement killWither;
    public static Achievement fullBeacon;
    public static Achievement exploreAllBiomes;
    public static Achievement overpowered;

    public void init() {
        AchievementList a;
        a();
    }

    static {
        achievementList = Lists.newArrayList();
        openInventory = ((Achievement)new Achievement("achievement.openInventory", "openInventory", 0, 0, Items.iron_axe, (Achievement)null).registerStat()).setSpecial();
        mineWood = new Achievement("achievement.mineWood", "mineWood", 2, 1, Blocks.mossy_cobblestone, openInventory).setSpecial();
        spawnWither = new Achievement("achievement.buildWorkBench", "buildWorkBench", 4, -1, Blocks.acacia_fence_gate, mineWood).setSpecial();
        killEnemy = new Achievement("achievement.buildPickaxe", "buildPickaxe", 4, 2, Items.netherbrick, spawnWither).setSpecial();
        buildHoe = new Achievement("achievement.buildFurnace", "buildFurnace", 3, 4, Blocks.standing_sign, killEnemy).setSpecial();
        killWither = new Achievement("achievement.acquireIron", "acquireIron", 1, 4, Items.magma_cream, buildHoe).setSpecial();
        killCow = new Achievement("achievement.buildHoe", "buildHoe", 2, -3, Items.carrot, spawnWither).setSpecial();
        buildPickaxe = new Achievement("achievement.makeBread", "makeBread", -1, -3, Items.record_chirp, killCow).setSpecial();
        overkill = new Achievement("achievement.bakeCake", "bakeCake", 0, -5, Items.ghast_tear, killCow).setSpecial();
        cookFish = new Achievement("achievement.buildBetterPickaxe", "buildBetterPickaxe", 6, 2, Items.diamond_hoe, killEnemy).setSpecial();
        acquireIron = new Achievement("achievement.cookFish", "cookFish", 2, 6, Items.snowball, buildHoe).setSpecial();
        fullBeacon = ((Achievement)new Achievement("achievement.onARail", "onARail", 2, 3, Blocks.acacia_door, killWither).initIndependentStat()).setSpecial();
        makeBread = new Achievement("achievement.buildSword", "buildSword", 6, -1, Items.rabbit_foot, spawnWither).setSpecial();
        blazeRod = new Achievement("achievement.killEnemy", "killEnemy", 8, -1, Items.boat, makeBread).setSpecial();
        bakeCake = new Achievement("achievement.killCow", "killCow", 7, -3, Items.nether_star, makeBread).setSpecial();
        flyPig = ((Achievement)new Achievement("achievement.flyPig", "flyPig", 9, -3, Items.oak_door, bakeCake).initIndependentStat()).setSpecial();
        diamondsToYou = ((Achievement)new Achievement("achievement.snipeSkeleton", "snipeSkeleton", 7, 0, Items.bow, blazeRod).initIndependentStat()).setSpecial();
        onARail = new Achievement("achievement.diamonds", "diamonds", -1, 5, Blocks.iron_bars, killWither).setSpecial();
        snipeSkeleton = new Achievement("achievement.diamondsToYou", "diamondsToYou", -1, 2, Items.blaze_powder, onARail).setSpecial();
        overpowered = new Achievement("achievement.portal", "portal", -1, 7, Blocks.crafting_table, onARail).setSpecial();
        buildSword = ((Achievement)new Achievement("achievement.ghast", "ghast", -4, 8, Items.wheat_seeds, overpowered).initIndependentStat()).setSpecial();
        buildWorkBench = new Achievement("achievement.blazeRod", "blazeRod", 0, 9, Items.bucket, overpowered).setSpecial();
        exploreAllBiomes = new Achievement("achievement.potion", "potion", 2, 8, Items.potionitem, buildWorkBench).setSpecial();
        theEnd = ((Achievement)new Achievement("achievement.theEnd", "theEnd", 3, 10, Items.clay_ball, buildWorkBench).initIndependentStat()).setSpecial();
        diamonds = ((Achievement)new Achievement("achievement.theEnd2", "theEnd2", 4, 13, Blocks.coal_ore, theEnd).initIndependentStat()).setSpecial();
        buildFurnace = new Achievement("achievement.enchantments", "enchantments", -4, 4, Blocks.stone_stairs, onARail).setSpecial();
        bookcase = ((Achievement)new Achievement("achievement.overkill", "overkill", -4, 1, Items.prismarine_crystals, buildFurnace).initIndependentStat()).setSpecial();
        theEnd2 = new Achievement("achievement.bookcase", "bookcase", -3, 6, Blocks.wall_banner, buildFurnace).setSpecial();
        portal = new Achievement("achievement.breedCow", "breedCow", 7, -5, Items.fire_charge, bakeCake).setSpecial();
        enchantments = new Achievement("achievement.spawnWither", "spawnWither", 7, 12, new ItemStack(Items.record_strad, 1, 1), diamonds).setSpecial();
        potion = new Achievement("achievement.killWither", "killWither", 7, 10, Items.wooden_sword, enchantments).setSpecial();
        buildBetterPickaxe = ((Achievement)new Achievement("achievement.fullBeacon", "fullBeacon", 7, 8, Blocks.beacon, potion).initIndependentStat()).setSpecial();
        ghast = ((Achievement)new Achievement("achievement.exploreAllBiomes", "exploreAllBiomes", 4, 8, Items.diamond_chestplate, theEnd).func_150953_b(JsonSerializableSet.class).initIndependentStat()).setSpecial();
        breedCow = ((Achievement)new Achievement("achievement.overpowered", "overpowered", 6, 4, new ItemStack(Items.rabbit, 1, 1), cookFish).initIndependentStat()).setSpecial();
    }

    public static void method225() {
    }
}

