/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashMultimap
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Multimap
 */
package net.minecraft.item;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import net.minecraft.block.Block;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.item.EnumAction;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.Item$1;
import net.minecraft.item.Item$10;
import net.minecraft.item.Item$11;
import net.minecraft.item.Item$12;
import net.minecraft.item.Item$13;
import net.minecraft.item.Item$14;
import net.minecraft.item.Item$15;
import net.minecraft.item.Item$16;
import net.minecraft.item.Item$17;
import net.minecraft.item.Item$2;
import net.minecraft.item.Item$3;
import net.minecraft.item.Item$4;
import net.minecraft.item.Item$5;
import net.minecraft.item.Item$6;
import net.minecraft.item.Item$7;
import net.minecraft.item.Item$8;
import net.minecraft.item.Item$9;
import net.minecraft.item.Item$ToolMaterial;
import net.minecraft.item.ItemAnvilBlock;
import net.minecraft.item.ItemAppleGold;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemArmor$ArmorMaterial;
import net.minecraft.item.ItemArmorStand;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemBanner;
import net.minecraft.item.ItemBed;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemBoat;
import net.minecraft.item.ItemBook;
import net.minecraft.item.ItemBow;
import net.minecraft.item.ItemBucket;
import net.minecraft.item.ItemBucketMilk;
import net.minecraft.item.ItemCarrotOnAStick;
import net.minecraft.item.ItemCloth;
import net.minecraft.item.ItemCoal;
import net.minecraft.item.ItemColored;
import net.minecraft.item.ItemDoor;
import net.minecraft.item.ItemDoublePlant;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemEgg;
import net.minecraft.item.ItemEmptyMap;
import net.minecraft.item.ItemEnchantedBook;
import net.minecraft.item.ItemEnderEye;
import net.minecraft.item.ItemEnderPearl;
import net.minecraft.item.ItemExpBottle;
import net.minecraft.item.ItemFireball;
import net.minecraft.item.ItemFirework;
import net.minecraft.item.ItemFireworkCharge;
import net.minecraft.item.ItemFishFood;
import net.minecraft.item.ItemFishingRod;
import net.minecraft.item.ItemFlintAndSteel;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemGlassBottle;
import net.minecraft.item.ItemHangingEntity;
import net.minecraft.item.ItemHoe;
import net.minecraft.item.ItemLead;
import net.minecraft.item.ItemLeaves;
import net.minecraft.item.ItemLilyPad;
import net.minecraft.item.ItemMap;
import net.minecraft.item.ItemMinecart;
import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemMultiTexture;
import net.minecraft.item.ItemNameTag;
import net.minecraft.item.ItemPickaxe;
import net.minecraft.item.ItemPiston;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemRecord;
import net.minecraft.item.ItemRedstone;
import net.minecraft.item.ItemReed;
import net.minecraft.item.ItemSaddle;
import net.minecraft.item.ItemSeedFood;
import net.minecraft.item.ItemSeeds;
import net.minecraft.item.ItemShears;
import net.minecraft.item.ItemSign;
import net.minecraft.item.ItemSimpleFoiled;
import net.minecraft.item.ItemSkull;
import net.minecraft.item.ItemSlab;
import net.minecraft.item.ItemSnow;
import net.minecraft.item.ItemSnowball;
import net.minecraft.item.ItemSoup;
import net.minecraft.item.ItemSpade;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.Potion;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.RegistryNamespaced;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StatCollector;
import net.minecraft.util.Vec3;
import net.minecraft.world.World;

public class Item {
    public int maxStackSize;
    private Item containerItem;
    public static final RegistryNamespaced itemRegistry = new RegistryNamespaced();
    private int maxDamage;
    public static final UUID itemModifierUUID;
    private static final Map BLOCK_TO_ITEM;
    public boolean bFull3D;
    private String potionEffect;
    private String unlocalizedName;
    public boolean hasSubtypes;
    public static Random itemRand;
    private CreativeTabs tabToDisplayOn;

    public static void registerItemBlock(Block a, Item a2) {
        Item.registerItem(Block.getIdFromBlock(a), (ResourceLocation)Block.blockRegistry.getNameForObject(a), a2);
        BLOCK_TO_ITEM.put(a, a2);
    }

    public static Item getItemFromBlock(Block a) {
        return (Item)BLOCK_TO_ITEM.get(a);
    }

    public boolean getHasSubtypes() {
        return true;
    }

    public Item setHasSubtypes(boolean a) {
        Item a2;
        a2.bFull3D = a;
        return a2;
    }

    public Item getByNameOrId(String a) {
        Item a2;
        a2.unlocalizedName = a;
        return a2;
    }

    public boolean updateItemStackNBT(NBTTagCompound a) {
        return false;
    }

    public MovingObjectPosition getMovingObjectPositionFromPlayer(World a, EntityPlayer a2, boolean a3) {
        EntityPlayer entityPlayer = a2;
        float a4 = entityPlayer.isJumping;
        int a5 = entityPlayer.experienceTotal;
        double a6 = entityPlayer.movedDistance;
        float a7 = entityPlayer.renderOffsetY + (double)a2.getAbsorptionAmount();
        double a8 = entityPlayer.limbSwingAmount;
        Vec3 a9 = new Vec3(a6, a7, a8);
        float a10 = MathHelper.sqrt_float(-a5 * ((float)Math.PI / 180) - (float)Math.PI);
        float a11 = MathHelper.cos(-a5 * ((float)Math.PI / 180) - (float)Math.PI);
        float a12 = -MathHelper.sqrt_float(-a4 * ((float)Math.PI / 180));
        float a13 = MathHelper.cos(-a4 * ((float)Math.PI / 180));
        float a14 = a11 * a12;
        float a15 = a10 * a12;
        double a16 = 5.0;
        Vec3 a17 = a9.subtract((double)a14 * a16, (double)a13 * a16, (double)a15 * a16);
        boolean bl = a3;
        return a.rayTraceBlocks(a9, a17, bl, !bl, false);
    }

    public boolean isPotionIngredient(ItemStack a) {
        return a.hasDisplayName();
    }

    private static void registerItemBlock(Block block) {
        Block a;
        Block block2 = block;
        Block block3 = a;
        Item.registerItemBlock(block3, new ItemBlock(block3));
    }

    public String getUnlocalizedNameInefficiently(ItemStack a) {
        Item a2;
        String a3 = a2.getUnlocalizedName(a);
        if (a3 == null) {
            return "";
        }
        return StatCollector.translateToLocal(a3);
    }

    public boolean isDamageable() {
        Item a;
        if (a.containerItem != null) {
            return true;
        }
        return false;
    }

    public Item setCreativeTab(CreativeTabs a) {
        Item a2;
        a2.tabToDisplayOn = a;
        return a2;
    }

    public int getItemStackLimit() {
        Item a;
        return a.maxDamage;
    }

    public static Item setUnlocalizedName(String a) {
        Item a2 = (Item)itemRegistry.getObject(new ResourceLocation(a));
        if (a2 == null) {
            try {
                return Item.getItemById(Integer.parseInt(a));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return a2;
    }

    public Item setFull3D() {
        Item a;
        return a.containerItem;
    }

    public String getUnlocalizedName() {
        Item a;
        return new StringBuilder().insert(0, "item.").append(a.unlocalizedName).toString();
    }

    public Multimap getItemAttributeModifiers() {
        return HashMultimap.create();
    }

    public String getUnlocalizedName(ItemStack a) {
        Item a2;
        return new StringBuilder().insert(0, "item.").append(a2.unlocalizedName).toString();
    }

    public boolean isFull3D() {
        Item a;
        if (a.maxDamage > 0 && !a.bFull3D) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void getSubItems(Item item, CreativeTabs creativeTabs, List list) {
        void a;
        void a2;
        a2.add(new ItemStack((Item)a, 1, 0));
    }

    public static Item() {
        Item item;
        Item item2;
        Item item3;
        Item item4;
        Item item5;
        Item item6;
        Item item7;
        Item item8;
        Item item9;
        Item item10;
        Item item11;
        Item item12;
        Item item13;
        Item item14;
        Item item15;
        Item item16;
        Item item17;
        Item item18;
        Item item19;
        ItemDye itemDye;
        Item item20;
        Item item21;
        Item item22;
        Item item23;
        Item item24;
        Item item25;
        Item item26;
        Item item27;
        Item item28;
        Item item29;
        Item item30;
        Item item31;
        Item item32;
        Item item33;
        Item item34;
        Item item35;
        Item item36;
        Item item37;
        Item.registerItemBlock(Blocks.torch, new ItemMultiTexture(Blocks.torch, Blocks.torch, new Item$8()).setUnlocalizedName("stone"));
        Item.registerItemBlock(Blocks.grass, new ItemColored(Blocks.grass, false));
        Item.registerItemBlock(Blocks.hardened_clay, new ItemMultiTexture(Blocks.hardened_clay, Blocks.hardened_clay, new Item$9()).setUnlocalizedName("dirt"));
        Item.registerItemBlock(Blocks.barrier);
        Item.registerItemBlock(Blocks.dark_oak_fence, new ItemMultiTexture(Blocks.dark_oak_fence, Blocks.dark_oak_fence, new Item$5()).setUnlocalizedName("wood"));
        Item.registerItemBlock(Blocks.wheat, new ItemMultiTexture(Blocks.wheat, Blocks.wheat, new Item$12()).setUnlocalizedName("sapling"));
        Item.registerItemBlock(Blocks.wooden_button);
        Item.registerItemBlock(Blocks.sand, new ItemMultiTexture((Block)Blocks.sand, (Block)Blocks.sand, new Item$17()).setUnlocalizedName("sand"));
        Item.registerItemBlock(Blocks.carpet);
        Item.registerItemBlock(Blocks.slime_block);
        Item.registerItemBlock(Blocks.nether_brick_stairs);
        Item.registerItemBlock(Blocks.waterlily);
        Item.registerItemBlock(Blocks.mossy_cobblestone, new ItemMultiTexture(Blocks.mossy_cobblestone, Blocks.mossy_cobblestone, new Item$15()).setUnlocalizedName("log"));
        Item.registerItemBlock(Blocks.spruce_fence_gate, new ItemMultiTexture(Blocks.spruce_fence_gate, Blocks.spruce_fence_gate, new Item$4()).setUnlocalizedName("log"));
        Item.registerItemBlock(Blocks.leaves2, new ItemLeaves(Blocks.leaves2).setUnlocalizedName("leaves"));
        Item.registerItemBlock(Blocks.leaves, new ItemLeaves(Blocks.leaves).setUnlocalizedName("leaves"));
        Item.registerItemBlock(Blocks.red_mushroom_block, new ItemMultiTexture(Blocks.red_mushroom_block, Blocks.red_mushroom_block, new Item$16()).setUnlocalizedName("sponge"));
        Item.registerItemBlock(Blocks.rail);
        Item.registerItemBlock(Blocks.cobblestone);
        Item.registerItemBlock(Blocks.stone_brick_stairs);
        Item.registerItemBlock(Blocks.end_portal);
        Item.registerItemBlock(Blocks.gold_block, new ItemMultiTexture(Blocks.gold_block, Blocks.gold_block, new Item$6()).setUnlocalizedName("sandStone"));
        Item.registerItemBlock(Blocks.oak_fence);
        Item.registerItemBlock(Blocks.trapped_chest);
        Item.registerItemBlock(Blocks.oak_door);
        Item.registerItemBlock(Blocks.piston, new ItemPiston(Blocks.piston));
        Item.registerItemBlock(Blocks.carrots);
        String[] stringArray = new String[3];
        stringArray[0] = "shrub";
        stringArray[1] = "grass";
        stringArray[2] = "fern";
        Item.registerItemBlock(Blocks.tallgrass, new ItemColored(Blocks.tallgrass, true).setSubtypeNames(stringArray));
        Item.registerItemBlock(Blocks.deadbush);
        Item.registerItemBlock(Blocks.sticky_piston, new ItemPiston(Blocks.sticky_piston));
        Item.registerItemBlock(Blocks.wall_sign, new ItemCloth(Blocks.wall_sign).setUnlocalizedName("cloth"));
        Item.registerItemBlock(Blocks.yellow_flower, new ItemMultiTexture((Block)Blocks.yellow_flower, (Block)Blocks.yellow_flower, new Item$2()).setUnlocalizedName("flower"));
        Item.registerItemBlock(Blocks.red_flower, new ItemMultiTexture((Block)Blocks.red_flower, (Block)Blocks.red_flower, new Item$3()).setUnlocalizedName("rose"));
        Item.registerItemBlock(Blocks.red_mushroom);
        Item.registerItemBlock(Blocks.brown_mushroom);
        Item.registerItemBlock(Blocks.brick_block);
        Item.registerItemBlock(Blocks.iron_door);
        Item.registerItemBlock(Blocks.double_wooden_slab, new ItemSlab(Blocks.double_wooden_slab, Blocks.double_wooden_slab, Blocks.double_stone_slab2).setUnlocalizedName("stoneSlab"));
        Item.registerItemBlock(Blocks.bed);
        Item.registerItemBlock(Blocks.air);
        Item.registerItemBlock(Blocks.wall_banner);
        Item.registerItemBlock(Blocks.iron_block);
        Item.registerItemBlock(Blocks.crafting_table);
        Item.registerItemBlock(Blocks.lit_furnace);
        Item.registerItemBlock(Blocks.log);
        Item.registerItemBlock(Blocks.melon_stem);
        Item.registerItemBlock(Blocks.chest);
        Item.registerItemBlock(Blocks.iron_bars);
        Item.registerItemBlock(Blocks.jungle_door);
        Item.registerItemBlock(Blocks.acacia_fence_gate);
        Item.registerItemBlock(Blocks.quartz_block);
        Item.registerItemBlock(Blocks.standing_sign);
        Item.registerItemBlock(Blocks.stone_pressure_plate);
        Item.registerItemBlock(Blocks.dropper);
        Item.registerItemBlock(Blocks.acacia_door);
        Item.registerItemBlock(Blocks.end_stone);
        Item.registerItemBlock(Blocks.heavy_weighted_pressure_plate);
        Item.registerItemBlock(Blocks.ender_chest);
        Item.registerItemBlock(Blocks.lapis_block);
        Item.registerItemBlock(Blocks.hay_block);
        Item.registerItemBlock(Blocks.golden_rail);
        Item.registerItemBlock(Blocks.dispenser);
        Item.registerItemBlock(Blocks.nether_brick_fence, new ItemSnow(Blocks.nether_brick_fence));
        Item.registerItemBlock(Blocks.dirt);
        Item.registerItemBlock(Blocks.wool);
        Item.registerItemBlock(Blocks.cactus);
        Item.registerItemBlock(Blocks.flower_pot);
        Item.registerItemBlock(Blocks.snow);
        Item.registerItemBlock(Blocks.nether_brick);
        Item.registerItemBlock(Blocks.oak_stairs);
        Item.registerItemBlock(Blocks.iron_ore);
        Item.registerItemBlock(Blocks.gold_ore);
        Item.registerItemBlock(Blocks.packed_ice);
        Item.registerItemBlock(Blocks.mob_spawner);
        Item.registerItemBlock(Blocks.sandstone);
        Item.registerItemBlock(Blocks.detector_rail);
        Item.registerItemBlock(Blocks.brick_stairs);
        Item.registerItemBlock(Blocks.tripwire);
        Item.registerItemBlock(Blocks.red_sandstone);
        Item.registerItemBlock(Blocks.spruce_stairs);
        Item.registerItemBlock(Blocks.sandstone_stairs, new ItemMultiTexture(Blocks.sandstone_stairs, Blocks.sandstone_stairs, new Item$1()).setUnlocalizedName("monsterStoneEgg"));
        Item.registerItemBlock(Blocks.lit_redstone_lamp, new ItemMultiTexture(Blocks.lit_redstone_lamp, Blocks.lit_redstone_lamp, new Item$11()).setUnlocalizedName("stonebricksmooth"));
        Item.registerItemBlock(Blocks.spruce_door);
        Item.registerItemBlock(Blocks.jungle_stairs);
        Item.registerItemBlock(Blocks.standing_banner);
        Item.registerItemBlock(Blocks.birch_fence);
        Item.registerItemBlock(Blocks.redstone_ore);
        Item.registerItemBlock(Blocks.stone_button, new ItemColored(Blocks.stone_button, false));
        Item.registerItemBlock(Blocks.acacia_fence);
        Item.registerItemBlock(Blocks.redstone_torch);
        Item.registerItemBlock(Blocks.spruce_fence);
        Item.registerItemBlock(Blocks.prismarine);
        Item.registerItemBlock(Blocks.iron_trapdoor);
        Item.registerItemBlock(Blocks.melon_block);
        Item.registerItemBlock(Blocks.unlit_redstone_torch);
        Item.registerItemBlock(Blocks.pumpkin_stem);
        Item.registerItemBlock(Blocks.mycelium);
        Item.registerItemBlock(Blocks.sapling, new ItemLilyPad(Blocks.sapling));
        Item.registerItemBlock(Blocks.light_weighted_pressure_plate);
        Item.registerItemBlock(Blocks.vine);
        Item.registerItemBlock(Blocks.web);
        Item.registerItemBlock(Blocks.stone_stairs);
        Item.registerItemBlock(Blocks.brewing_stand);
        Item.registerItemBlock(Blocks.nether_wart);
        Item.registerItemBlock(Blocks.coal_ore);
        Item.registerItemBlock(Blocks.stonebrick);
        Item.registerItemBlock(Blocks.wooden_slab, new ItemSlab(Blocks.wooden_slab, Blocks.wooden_slab, Blocks.stone_slab).setUnlocalizedName("woodSlab"));
        Item.registerItemBlock(Blocks.soul_sand);
        Item.registerItemBlock(Blocks.bedrock);
        Item.registerItemBlock(Blocks.wooden_pressure_plate);
        Item.registerItemBlock(Blocks.tripwire_hook);
        Item.registerItemBlock(Blocks.furnace);
        Item.registerItemBlock(Blocks.clay);
        Item.registerItemBlock(Blocks.snow_layer);
        Item.registerItemBlock(Blocks.birch_fence_gate);
        Item.registerItemBlock(Blocks.glass_pane);
        Item.registerItemBlock(Blocks.beacon);
        Item.registerItemBlock(Blocks.stone, new ItemMultiTexture(Blocks.stone, Blocks.stone, new Item$13()).setUnlocalizedName("cobbleWall"));
        Item.registerItemBlock(Blocks.log2);
        Item.registerItemBlock(Blocks.lever, new ItemAnvilBlock(Blocks.lever).setUnlocalizedName("anvil"));
        Item.registerItemBlock(Blocks.pumpkin);
        Item.registerItemBlock(Blocks.emerald_block);
        Item.registerItemBlock(Blocks.sea_lantern);
        Item.registerItemBlock(Blocks.daylight_detector_inverted);
        Item.registerItemBlock(Blocks.diamond_block);
        Item.registerItemBlock(Blocks.jungle_fence);
        Item.registerItemBlock(Blocks.hopper);
        String[] stringArray2 = new String[3];
        stringArray2[0] = "default";
        stringArray2[1] = "chiseled";
        stringArray2[2] = "lines";
        Item.registerItemBlock(Blocks.redstone_block, new ItemMultiTexture(Blocks.redstone_block, Blocks.redstone_block, stringArray2).setUnlocalizedName("quartzBlock"));
        Item.registerItemBlock(Blocks.coal_block);
        Item.registerItemBlock(Blocks.oak_fence_gate);
        Item.registerItemBlock(Blocks.enchanting_table);
        Item.registerItemBlock(Blocks.end_portal_frame, new ItemCloth(Blocks.end_portal_frame).setUnlocalizedName("clayHardenedStained"));
        Item.registerItemBlock(Blocks.cake);
        Item.registerItemBlock(Blocks.quartz_ore);
        Item.registerItemBlock(Blocks.ladder);
        Item.registerItemBlock(Blocks.anvil, new ItemCloth(Blocks.anvil).setUnlocalizedName("woolCarpet"));
        Item.registerItemBlock(Blocks.dark_oak_stairs);
        Item.registerItemBlock(Blocks.noteblock);
        Item.registerItemBlock(Blocks.cobblestone_wall);
        Item.registerItemBlock(Blocks.monster_egg);
        Item.registerItemBlock(Blocks.bookshelf);
        Item.registerItemBlock(Blocks.lit_redstone_ore);
        Item.registerItemBlock(Blocks.double_plant, new ItemDoublePlant((Block)Blocks.double_plant, (Block)Blocks.double_plant, new Item$14()).setUnlocalizedName("doublePlant"));
        Item.registerItemBlock(Blocks.stained_glass, new ItemCloth(Blocks.stained_glass).setUnlocalizedName("stainedGlass"));
        Item.registerItemBlock(Blocks.stained_glass_pane, new ItemCloth(Blocks.stained_glass_pane).setUnlocalizedName("stainedGlassPane"));
        Item.registerItemBlock(Blocks.command_block, new ItemMultiTexture(Blocks.command_block, Blocks.command_block, new Item$10()).setUnlocalizedName("prismarine"));
        Item.registerItemBlock(Blocks.glowstone);
        Item.registerItemBlock(Blocks.trapdoor, new ItemMultiTexture(Blocks.trapdoor, Blocks.trapdoor, new Item$7()).setUnlocalizedName("redSandStone"));
        Item.registerItemBlock(Blocks.dragon_egg);
        Item.registerItemBlock(Blocks.stone_slab2, new ItemSlab(Blocks.stone_slab2, Blocks.stone_slab2, Blocks.double_stone_slab).setUnlocalizedName("stoneSlab2"));
        Item.registerItem(256, "iron_shovel", new ItemSpade(Item$ToolMaterial.IRON).getByNameOrId("shovelIron"));
        Item.registerItem(257, "iron_pickaxe", new ItemPickaxe(Item$ToolMaterial.IRON).getByNameOrId("pickaxeIron"));
        Item.registerItem(258, "iron_axe", new ItemAxe(Item$ToolMaterial.IRON).getByNameOrId("hatchetIron"));
        Item.registerItem(259, "flint_and_steel", new ItemFlintAndSteel().getByNameOrId("flintAndSteel"));
        Item.registerItem(260, "apple", new ItemFood(4, 0.3f, false).getByNameOrId("apple"));
        Item.registerItem(261, "bow", new ItemBow().getByNameOrId("bow"));
        item37.registerItems();
        Item.registerItem(262, "arrow", item37.getByNameOrId("arrow").setCreativeTab(CreativeTabs.tabTransport));
        Item.registerItem(263, "coal", new ItemCoal().getByNameOrId("coal"));
        item36.registerItems();
        Item.registerItem(264, "diamond", item36.getByNameOrId("diamond").setCreativeTab(CreativeTabs.tabBrewing));
        item35.registerItems();
        Item.registerItem(265, "iron_ingot", item35.getByNameOrId("ingotIron").setCreativeTab(CreativeTabs.tabBrewing));
        item34.registerItems();
        Item.registerItem(266, "gold_ingot", item34.getByNameOrId("ingotGold").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(267, "iron_sword", new ItemSword(Item$ToolMaterial.IRON).getByNameOrId("swordIron"));
        Item.registerItem(268, "wooden_sword", new ItemSword(Item$ToolMaterial.WOOD).getByNameOrId("swordWood"));
        Item.registerItem(269, "wooden_shovel", new ItemSpade(Item$ToolMaterial.WOOD).getByNameOrId("shovelWood"));
        Item.registerItem(270, "wooden_pickaxe", new ItemPickaxe(Item$ToolMaterial.WOOD).getByNameOrId("pickaxeWood"));
        Item.registerItem(271, "wooden_axe", new ItemAxe(Item$ToolMaterial.WOOD).getByNameOrId("hatchetWood"));
        Item.registerItem(272, "stone_sword", new ItemSword(Item$ToolMaterial.GOLD).getByNameOrId("swordStone"));
        Item.registerItem(273, "stone_shovel", new ItemSpade(Item$ToolMaterial.GOLD).getByNameOrId("shovelStone"));
        Item.registerItem(274, "stone_pickaxe", new ItemPickaxe(Item$ToolMaterial.GOLD).getByNameOrId("pickaxeStone"));
        Item.registerItem(275, "stone_axe", new ItemAxe(Item$ToolMaterial.GOLD).getByNameOrId("hatchetStone"));
        Item.registerItem(276, "diamond_sword", new ItemSword(Item$ToolMaterial.STONE).getByNameOrId("swordDiamond"));
        Item.registerItem(277, "diamond_shovel", new ItemSpade(Item$ToolMaterial.STONE).getByNameOrId("shovelDiamond"));
        Item.registerItem(278, "diamond_pickaxe", new ItemPickaxe(Item$ToolMaterial.STONE).getByNameOrId("pickaxeDiamond"));
        Item.registerItem(279, "diamond_axe", new ItemAxe(Item$ToolMaterial.STONE).getByNameOrId("hatchetDiamond"));
        item33.registerItems();
        Item.registerItem(280, "stick", item33.getContainerItem().getByNameOrId("stick").setCreativeTab(CreativeTabs.tabBrewing));
        item32.registerItems();
        Item.registerItem(281, "bowl", item32.getByNameOrId("bowl").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(282, "mushroom_stew", new ItemSoup(6).getByNameOrId("mushroomStew"));
        Item.registerItem(283, "golden_sword", new ItemSword(Item$ToolMaterial.EMERALD).getByNameOrId("swordGold"));
        Item.registerItem(284, "golden_shovel", new ItemSpade(Item$ToolMaterial.EMERALD).getByNameOrId("shovelGold"));
        Item.registerItem(285, "golden_pickaxe", new ItemPickaxe(Item$ToolMaterial.EMERALD).getByNameOrId("pickaxeGold"));
        Item.registerItem(286, "golden_axe", new ItemAxe(Item$ToolMaterial.EMERALD).getByNameOrId("hatchetGold"));
        Item.registerItem(287, "string", new ItemReed(Blocks.planks).getByNameOrId("string").setCreativeTab(CreativeTabs.tabBrewing));
        item31.registerItems();
        Item.registerItem(288, "feather", item31.getByNameOrId("feather").setCreativeTab(CreativeTabs.tabBrewing));
        item30.registerItems();
        Item.registerItem(289, "gunpowder", item30.getByNameOrId("sulphur").setPotionEffect("+14&13-13").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(290, "wooden_hoe", new ItemHoe(Item$ToolMaterial.WOOD).getByNameOrId("hoeWood"));
        Item.registerItem(291, "stone_hoe", new ItemHoe(Item$ToolMaterial.GOLD).getByNameOrId("hoeStone"));
        Item.registerItem(292, "iron_hoe", new ItemHoe(Item$ToolMaterial.IRON).getByNameOrId("hoeIron"));
        Item.registerItem(293, "diamond_hoe", new ItemHoe(Item$ToolMaterial.STONE).getByNameOrId("hoeDiamond"));
        Item.registerItem(294, "golden_hoe", new ItemHoe(Item$ToolMaterial.EMERALD).getByNameOrId("hoeGold"));
        Item.registerItem(295, "wheat_seeds", new ItemSeeds(Blocks.gravel, Blocks.quartz_block).getByNameOrId("seeds"));
        item29.registerItems();
        Item.registerItem(296, "wheat", item29.getByNameOrId("wheat").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(297, "bread", new ItemFood(5, 0.6f, false).getByNameOrId("bread"));
        Item.registerItem(298, "leather_helmet", new ItemArmor(ItemArmor$ArmorMaterial.IRON, 0, 0).getByNameOrId("helmetCloth"));
        Item.registerItem(299, "leather_chestplate", new ItemArmor(ItemArmor$ArmorMaterial.IRON, 0, 1).getByNameOrId("chestplateCloth"));
        Item.registerItem(300, "leather_leggings", new ItemArmor(ItemArmor$ArmorMaterial.IRON, 0, 2).getByNameOrId("leggingsCloth"));
        Item.registerItem(301, "leather_boots", new ItemArmor(ItemArmor$ArmorMaterial.IRON, 0, 3).getByNameOrId("bootsCloth"));
        Item.registerItem(302, "chainmail_helmet", new ItemArmor(ItemArmor$ArmorMaterial.DIAMOND, 1, 0).getByNameOrId("helmetChain"));
        Item.registerItem(303, "chainmail_chestplate", new ItemArmor(ItemArmor$ArmorMaterial.DIAMOND, 1, 1).getByNameOrId("chestplateChain"));
        Item.registerItem(304, "chainmail_leggings", new ItemArmor(ItemArmor$ArmorMaterial.DIAMOND, 1, 2).getByNameOrId("leggingsChain"));
        Item.registerItem(305, "chainmail_boots", new ItemArmor(ItemArmor$ArmorMaterial.DIAMOND, 1, 3).getByNameOrId("bootsChain"));
        Item.registerItem(306, "iron_helmet", new ItemArmor(ItemArmor$ArmorMaterial.GOLD, 2, 0).getByNameOrId("helmetIron"));
        Item.registerItem(307, "iron_chestplate", new ItemArmor(ItemArmor$ArmorMaterial.GOLD, 2, 1).getByNameOrId("chestplateIron"));
        Item.registerItem(308, "iron_leggings", new ItemArmor(ItemArmor$ArmorMaterial.GOLD, 2, 2).getByNameOrId("leggingsIron"));
        Item.registerItem(309, "iron_boots", new ItemArmor(ItemArmor$ArmorMaterial.GOLD, 2, 3).getByNameOrId("bootsIron"));
        Item.registerItem(310, "diamond_helmet", new ItemArmor(ItemArmor$ArmorMaterial.LEATHER, 3, 0).getByNameOrId("helmetDiamond"));
        Item.registerItem(311, "diamond_chestplate", new ItemArmor(ItemArmor$ArmorMaterial.LEATHER, 3, 1).getByNameOrId("chestplateDiamond"));
        Item.registerItem(312, "diamond_leggings", new ItemArmor(ItemArmor$ArmorMaterial.LEATHER, 3, 2).getByNameOrId("leggingsDiamond"));
        Item.registerItem(313, "diamond_boots", new ItemArmor(ItemArmor$ArmorMaterial.LEATHER, 3, 3).getByNameOrId("bootsDiamond"));
        Item.registerItem(314, "golden_helmet", new ItemArmor(ItemArmor$ArmorMaterial.CHAIN, 4, 0).getByNameOrId("helmetGold"));
        Item.registerItem(315, "golden_chestplate", new ItemArmor(ItemArmor$ArmorMaterial.CHAIN, 4, 1).getByNameOrId("chestplateGold"));
        Item.registerItem(316, "golden_leggings", new ItemArmor(ItemArmor$ArmorMaterial.CHAIN, 4, 2).getByNameOrId("leggingsGold"));
        Item.registerItem(317, "golden_boots", new ItemArmor(ItemArmor$ArmorMaterial.CHAIN, 4, 3).getByNameOrId("bootsGold"));
        item28.registerItems();
        Item.registerItem(318, "flint", item28.getByNameOrId("flint").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(319, "porkchop", new ItemFood(3, 0.3f, true).getByNameOrId("porkchopRaw"));
        Item.registerItem(320, "cooked_porkchop", new ItemFood(8, 0.8f, true).getByNameOrId("porkchopCooked"));
        Item.registerItem(321, "painting", new ItemHangingEntity(EntityPainting.class).getByNameOrId("painting"));
        Item.registerItem(322, "golden_apple", new ItemAppleGold(4, 1.2f, false).setAlwaysEdible().setPotionEffect(Potion.regeneration.id, 5, 1, 1.0f).getByNameOrId("appleGold"));
        Item.registerItem(323, "sign", new ItemSign().getByNameOrId("sign"));
        Item.registerItem(324, "wooden_door", new ItemDoor(Blocks.ice).getByNameOrId("doorOak"));
        Item a = new ItemBucket(Blocks.obsidian).getByNameOrId("bucket").setMaxStackSize(16);
        Item.registerItem(325, "bucket", a);
        Item.registerItem(326, "water_bucket", new ItemBucket(Blocks.flowing_lava).getByNameOrId("bucketWater").setContainerItem(a));
        Item.registerItem(327, "lava_bucket", new ItemBucket(Blocks.flowing_water).getByNameOrId("bucketLava").setContainerItem(a));
        Item.registerItem(328, "minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.COMMAND_BLOCK).getByNameOrId("minecart"));
        Item.registerItem(329, "saddle", new ItemSaddle().getByNameOrId("saddle"));
        Item.registerItem(330, "iron_door", new ItemDoor(Blocks.potatoes).getByNameOrId("doorIron"));
        Item.registerItem(331, "redstone", new ItemRedstone().getByNameOrId("redstone").setPotionEffect("-5+6-7"));
        Item.registerItem(332, "snowball", new ItemSnowball().getByNameOrId("snowball"));
        Item.registerItem(333, "boat", new ItemBoat().getByNameOrId("boat"));
        item27.registerItems();
        Item.registerItem(334, "leather", item27.getByNameOrId("leather").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(335, "milk_bucket", new ItemBucketMilk().getByNameOrId("milk").setContainerItem(a));
        item26.registerItems();
        Item.registerItem(336, "brick", item26.getByNameOrId("brick").setCreativeTab(CreativeTabs.tabBrewing));
        item25.registerItems();
        Item.registerItem(337, "clay_ball", item25.getByNameOrId("clay").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(338, "reeds", new ItemReed(Blocks.reeds).getByNameOrId("reeds").setCreativeTab(CreativeTabs.tabBrewing));
        item24.registerItems();
        Item.registerItem(339, "paper", item24.getByNameOrId("paper").setCreativeTab(CreativeTabs.tabMaterials));
        Item.registerItem(340, "book", new ItemBook().getByNameOrId("book").setCreativeTab(CreativeTabs.tabMaterials));
        item23.registerItems();
        Item.registerItem(341, "slime_ball", item23.getByNameOrId("slimeball").setCreativeTab(CreativeTabs.tabMaterials));
        Item.registerItem(342, "chest_minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.SPAWNER).getByNameOrId("minecartChest"));
        Item.registerItem(343, "furnace_minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.FURNACE).getByNameOrId("minecartFurnace"));
        Item.registerItem(344, "egg", new ItemEgg().getByNameOrId("egg"));
        item22.registerItems();
        Item.registerItem(345, "compass", item22.getByNameOrId("compass").setCreativeTab(CreativeTabs.tabAllSearch));
        Item.registerItem(346, "fishing_rod", new ItemFishingRod().getByNameOrId("fishingRod"));
        item21.registerItems();
        Item.registerItem(347, "clock", item21.getByNameOrId("clock").setCreativeTab(CreativeTabs.tabAllSearch));
        item20.registerItems();
        Item.registerItem(348, "glowstone_dust", item20.getByNameOrId("yellowDust").setPotionEffect("+5-6-7").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(349, "fish", new ItemFishFood(false).getByNameOrId("fish").setHasSubtypes(true));
        Item.registerItem(350, "cooked_fish", new ItemFishFood(true).getByNameOrId("fish").setHasSubtypes(true));
        itemDye.<clinit>();
        Item.registerItem(351, "dye", itemDye.getByNameOrId("dyePowder"));
        item19.registerItems();
        Item.registerItem(352, "bone", item19.getByNameOrId("bone").getContainerItem().setCreativeTab(CreativeTabs.tabMaterials));
        item18.registerItems();
        Item.registerItem(353, "sugar", item18.getByNameOrId("sugar").setPotionEffect("-0+1-2-3&4-4+13").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(354, "cake", new ItemReed(Blocks.dark_oak_fence_gate).setMaxStackSize(1).getByNameOrId("cake").setCreativeTab(CreativeTabs.tabInventory));
        Item.registerItem(355, "bed", new ItemBed().setMaxStackSize(1).getByNameOrId("bed"));
        Item.registerItem(356, "repeater", new ItemReed(Blocks.powered_repeater).getByNameOrId("diode").setCreativeTab(CreativeTabs.tabRedstone));
        Item.registerItem(357, "cookie", new ItemFood(2, 0.1f, false).getByNameOrId("cookie"));
        Item.registerItem(358, "filled_map", new ItemMap().getByNameOrId("map"));
        Item.registerItem(359, "shears", new ItemShears().getByNameOrId("shears"));
        Item.registerItem(360, "melon", new ItemFood(2, 0.3f, false).getByNameOrId("melon"));
        Item.registerItem(361, "pumpkin_seeds", new ItemSeeds(Blocks.redstone_lamp, Blocks.quartz_block).getByNameOrId("seeds_pumpkin"));
        Item.registerItem(362, "melon_seeds", new ItemSeeds(Blocks.tnt, Blocks.quartz_block).getByNameOrId("seeds_melon"));
        Item.registerItem(363, "beef", new ItemFood(3, 0.3f, true).getByNameOrId("beefRaw"));
        Item.registerItem(364, "cooked_beef", new ItemFood(8, 0.8f, true).getByNameOrId("beefCooked"));
        Item.registerItem(365, "chicken", new ItemFood(2, 0.3f, true).setPotionEffect(Potion.confusion.id, 30, 0, 0.3f).getByNameOrId("chickenRaw"));
        Item.registerItem(366, "cooked_chicken", new ItemFood(6, 0.6f, true).getByNameOrId("chickenCooked"));
        Item.registerItem(367, "rotten_flesh", new ItemFood(4, 0.1f, true).setPotionEffect(Potion.confusion.id, 30, 0, 0.8f).getByNameOrId("rottenFlesh"));
        Item.registerItem(368, "ender_pearl", new ItemEnderPearl().getByNameOrId("enderPearl"));
        item17.registerItems();
        Item.registerItem(369, "blaze_rod", item17.getByNameOrId("blazeRod").setCreativeTab(CreativeTabs.tabBrewing).getContainerItem());
        item16.registerItems();
        Item.registerItem(370, "ghast_tear", item16.getByNameOrId("ghastTear").setPotionEffect("+0-1-2-3&4-4+13").setCreativeTab(CreativeTabs.tabCombat));
        item15.registerItems();
        Item.registerItem(371, "gold_nugget", item15.getByNameOrId("goldNugget").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(372, "nether_wart", new ItemSeeds(Blocks.jungle_fence_gate, Blocks.brick_stairs).getByNameOrId("netherStalkSeeds").setPotionEffect("+4"));
        Item.registerItem(373, "potion", new ItemPotion().getByNameOrId("potion"));
        Item.registerItem(374, "glass_bottle", new ItemGlassBottle().getByNameOrId("glassBottle"));
        Item.registerItem(375, "spider_eye", new ItemFood(2, 0.8f, false).setPotionEffect(Potion.field_180146_G.id, 5, 0, 1.0f).getByNameOrId("spiderEye").setPotionEffect("-0-1+2-3&4-4+13"));
        item14.registerItems();
        Item.registerItem(376, "fermented_spider_eye", item14.getByNameOrId("fermentedSpiderEye").setPotionEffect("-0+3-4+13").setCreativeTab(CreativeTabs.tabCombat));
        item13.registerItems();
        Item.registerItem(377, "blaze_powder", item13.getByNameOrId("blazePowder").setPotionEffect("+0-1-2+3&4-4+13").setCreativeTab(CreativeTabs.tabCombat));
        item12.registerItems();
        Item.registerItem(378, "magma_cream", item12.getByNameOrId("magmaCream").setPotionEffect("+0+1-2-3&4-4+13").setCreativeTab(CreativeTabs.tabCombat));
        Item.registerItem(379, "brewing_stand", new ItemReed(Blocks.lapis_ore).getByNameOrId("brewingStand").setCreativeTab(CreativeTabs.tabCombat));
        Item.registerItem(380, "cauldron", new ItemReed(Blocks.cauldron).getByNameOrId("cauldron").setCreativeTab(CreativeTabs.tabCombat));
        Item.registerItem(381, "ender_eye", new ItemEnderEye().getByNameOrId("eyeOfEnder"));
        item11.registerItems();
        Item.registerItem(382, "speckled_melon", item11.getByNameOrId("speckledMelon").setPotionEffect("+0-1+2-3&4-4+13").setCreativeTab(CreativeTabs.tabCombat));
        Item.registerItem(383, "spawn_egg", new ItemMonsterPlacer().getByNameOrId("monsterPlacer"));
        Item.registerItem(384, "experience_bottle", new ItemExpBottle().getByNameOrId("expBottle"));
        Item.registerItem(385, "fire_charge", new ItemFireball().getByNameOrId("fireball"));
        Item.registerItem(386, "writable_book", new ItemWritableBook().getByNameOrId("writingBook").setCreativeTab(CreativeTabs.tabMaterials));
        Item.registerItem(387, "written_book", new ItemEditableBook().getByNameOrId("writtenBook").setMaxStackSize(16));
        item10.registerItems();
        Item.registerItem(388, "emerald", item10.getByNameOrId("emerald").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(389, "item_frame", new ItemHangingEntity(EntityItemFrame.class).getByNameOrId("frame"));
        Item.registerItem(390, "flower_pot", new ItemReed(Blocks.birch_door).getByNameOrId("flowerPot").setCreativeTab(CreativeTabs.tabFood));
        Item.registerItem(391, "carrot", new ItemSeedFood(3, 0.6f, Blocks.quartz_stairs, Blocks.quartz_block).getByNameOrId("carrots"));
        Item.registerItem(392, "potato", new ItemSeedFood(1, 0.3f, Blocks.acacia_stairs, Blocks.quartz_block).getByNameOrId("potato"));
        Item.registerItem(393, "baked_potato", new ItemFood(5, 0.6f, false).getByNameOrId("potatoBaked"));
        Item.registerItem(394, "poisonous_potato", new ItemFood(2, 0.3f, false).setPotionEffect(Potion.field_180146_G.id, 5, 0, 0.6f).getByNameOrId("potatoPoisonous"));
        Item.registerItem(395, "map", new ItemEmptyMap().getByNameOrId("emptyMap"));
        Item.registerItem(396, "golden_carrot", new ItemFood(6, 1.2f, false).getByNameOrId("carrotGolden").setPotionEffect("-0+1+2-3+13&4-4").setCreativeTab(CreativeTabs.tabCombat));
        Item.registerItem(397, "skull", new ItemSkull().getByNameOrId("skull"));
        Item.registerItem(398, "carrot_on_a_stick", new ItemCarrotOnAStick().getByNameOrId("carrotOnAStick"));
        Item.registerItem(399, "nether_star", new ItemSimpleFoiled().getByNameOrId("netherStar").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(400, "pumpkin_pie", new ItemFood(8, 0.3f, false).getByNameOrId("pumpkinPie").setCreativeTab(CreativeTabs.tabInventory));
        Item.registerItem(401, "fireworks", new ItemFirework().getByNameOrId("fireworks"));
        Item.registerItem(402, "firework_charge", new ItemFireworkCharge().getByNameOrId("fireworksCharge").setCreativeTab(CreativeTabs.tabMaterials));
        Item.registerItem(403, "enchanted_book", new ItemEnchantedBook().setMaxStackSize(1).getByNameOrId("enchantedBook"));
        Item.registerItem(404, "comparator", new ItemReed(Blocks.unpowered_comparator).getByNameOrId("comparator").setCreativeTab(CreativeTabs.tabRedstone));
        item9.registerItems();
        Item.registerItem(405, "netherbrick", item9.getByNameOrId("netherbrick").setCreativeTab(CreativeTabs.tabBrewing));
        item8.registerItems();
        Item.registerItem(406, "quartz", item8.getByNameOrId("netherquartz").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(407, "tnt_minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.HOPPER).getByNameOrId("minecartTnt"));
        Item.registerItem(408, "hopper_minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.RIDEABLE).getByNameOrId("minecartHopper"));
        item7.registerItems();
        Item.registerItem(409, "prismarine_shard", item7.getByNameOrId("prismarineShard").setCreativeTab(CreativeTabs.tabBrewing));
        item6.registerItems();
        Item.registerItem(410, "prismarine_crystals", item6.getByNameOrId("prismarineCrystals").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(411, "rabbit", new ItemFood(3, 0.3f, true).getByNameOrId("rabbitRaw"));
        Item.registerItem(412, "cooked_rabbit", new ItemFood(5, 0.6f, true).getByNameOrId("rabbitCooked"));
        Item.registerItem(413, "rabbit_stew", new ItemSoup(10).getByNameOrId("rabbitStew"));
        item5.registerItems();
        Item.registerItem(414, "rabbit_foot", item5.getByNameOrId("rabbitFoot").setPotionEffect("+0+1-2+3&4-4+13").setCreativeTab(CreativeTabs.tabCombat));
        item4.registerItems();
        Item.registerItem(415, "rabbit_hide", item4.getByNameOrId("rabbitHide").setCreativeTab(CreativeTabs.tabBrewing));
        Item.registerItem(416, "armor_stand", new ItemArmorStand().getByNameOrId("armorStand").setMaxStackSize(16));
        item3.registerItems();
        Item.registerItem(417, "iron_horse_armor", item3.getByNameOrId("horsearmormetal").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials));
        item2.registerItems();
        Item.registerItem(418, "golden_horse_armor", item2.getByNameOrId("horsearmorgold").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials));
        item.registerItems();
        Item.registerItem(419, "diamond_horse_armor", item.getByNameOrId("horsearmordiamond").setMaxStackSize(1).setCreativeTab(CreativeTabs.tabMaterials));
        Item.registerItem(420, "lead", new ItemLead().getByNameOrId("leash"));
        Item.registerItem(421, "name_tag", new ItemNameTag().getByNameOrId("nameTag"));
        Item.registerItem(422, "command_block_minecart", new ItemMinecart(EntityMinecart$EnumMinecartType.CHEST).getByNameOrId("minecartCommandBlock").setCreativeTab(null));
        Item.registerItem(423, "mutton", new ItemFood(2, 0.3f, true).getByNameOrId("muttonRaw"));
        Item.registerItem(424, "cooked_mutton", new ItemFood(6, 0.8f, true).getByNameOrId("muttonCooked"));
        Item.registerItem(425, "banner", new ItemBanner().setUnlocalizedName("banner"));
        Item.registerItem(427, "spruce_door", new ItemDoor(Blocks.farmland).getByNameOrId("doorSpruce"));
        Item.registerItem(428, "birch_door", new ItemDoor(Blocks.lit_pumpkin).getByNameOrId("doorBirch"));
        Item.registerItem(429, "jungle_door", new ItemDoor(Blocks.stained_hardened_clay).getByNameOrId("doorJungle"));
        Item.registerItem(430, "acacia_door", new ItemDoor(Blocks.glass).getByNameOrId("doorAcacia"));
        Item.registerItem(431, "dark_oak_door", new ItemDoor(Blocks.red_sandstone_stairs).getByNameOrId("doorDarkOak"));
        Item.registerItem(2256, "record_13", new ItemRecord("13").getByNameOrId("record"));
        Item.registerItem(2257, "record_cat", new ItemRecord("cat").getByNameOrId("record"));
        Item.registerItem(2258, "record_blocks", new ItemRecord("blocks").getByNameOrId("record"));
        Item.registerItem(2259, "record_chirp", new ItemRecord("chirp").getByNameOrId("record"));
        Item.registerItem(2260, "record_far", new ItemRecord("far").getByNameOrId("record"));
        Item.registerItem(2261, "record_mall", new ItemRecord("mall").getByNameOrId("record"));
        Item.registerItem(2262, "record_mellohi", new ItemRecord("mellohi").getByNameOrId("record"));
        Item.registerItem(2263, "record_stal", new ItemRecord("stal").getByNameOrId("record"));
        Item.registerItem(2264, "record_strad", new ItemRecord("strad").getByNameOrId("record"));
        Item.registerItem(2265, "record_ward", new ItemRecord("ward").getByNameOrId("record"));
        Item.registerItem(2266, "record_11", new ItemRecord("11").getByNameOrId("record"));
        Item.registerItem(2267, "record_wait", new ItemRecord("wait").getByNameOrId("record"));
    }

    public float getStrVsBlock(ItemStack a, Block a2) {
        return 1.0f;
    }

    public void onCreated(ItemStack a, World a2, EntityPlayer a3) {
    }

    private static void registerItem(int a, ResourceLocation a2, Item a3) {
        itemRegistry.register(a, a2, a3);
    }

    public int getMaxItemUseDuration(ItemStack a) {
        return 0;
    }

    public CreativeTabs getCreativeTab() {
        Item a;
        return a.tabToDisplayOn;
    }

    public boolean onItemUse(ItemStack a, EntityPlayer a2, World a3, BlockPos a4, EnumFacing a5, float a6, float a7, float a8) {
        return false;
    }

    public boolean shouldRotateAroundWhenRendering() {
        return false;
    }

    public String getPotionEffect(ItemStack a) {
        Item a2;
        return new StringBuilder().insert(0, "").append(StatCollector.translateToLocal(new StringBuilder().insert(0, a2.getUnlocalizedNameInefficiently(a)).append(".name").toString())).toString().trim();
    }

    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        return a;
    }

    public ItemStack onItemUseFinish(ItemStack a, World a2, EntityPlayer a3) {
        return a;
    }

    public boolean getIsRepairable(ItemStack a, ItemStack a2) {
        return false;
    }

    public int getMaxDamage() {
        Item a;
        return a.maxStackSize;
    }

    public boolean getShareTag() {
        Item a;
        return a.bFull3D;
    }

    public void registerItems() {
        Item a;
        a();
        a.maxStackSize = 64;
    }

    public int getItemEnchantability() {
        return 0;
    }

    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
    }

    public boolean hasContainerItem() {
        Item a;
        return a.hasSubtypes;
    }

    public boolean isMap() {
        return false;
    }

    public Item setContainerItem(Item a) {
        Item a2;
        a2.containerItem = a;
        return a2;
    }

    public boolean canHarvestBlock(Block a) {
        return false;
    }

    public int getMetadata(int a) {
        return 0;
    }

    public static Item getItemById(int a) {
        return (Item)itemRegistry.getObjectById(a);
    }

    public Item getContainerItem() {
        Item a;
        a.hasSubtypes = true;
        return a;
    }

    public boolean onBlockDestroyed(ItemStack a, World a2, Block a3, BlockPos a4, EntityLivingBase a5) {
        return false;
    }

    public boolean canItemEditBlocks() {
        return false;
    }

    public static int getIdFromItem(Item a) {
        if (a == null) {
            return 0;
        }
        return itemRegistry.getIDForObject(a);
    }

    public EnumRarity getRarity(ItemStack a) {
        if (a.hasDisplayName()) {
            return EnumRarity.UNCOMMON;
        }
        return EnumRarity.EPIC;
    }

    public boolean hasEffect(ItemStack a) {
        Item a2;
        if (a2.getItemStackDisplayName(a) != null) {
            return true;
        }
        return false;
    }

    public Item setPotionEffect(String a) {
        Item a2;
        a2.potionEffect = a;
        return a2;
    }

    public void onUpdate(ItemStack a, World a2, Entity a3, int a4, boolean a5) {
    }

    public boolean hitEntity(ItemStack a, EntityLivingBase a2, EntityLivingBase a3) {
        return false;
    }

    public boolean isItemTool(ItemStack a) {
        Item a2;
        if (a2.getMaxDamage() == 1 && a2.isFull3D()) {
            return true;
        }
        return false;
    }

    public String getItemStackDisplayName(ItemStack a) {
        Item a2;
        return a2.potionEffect;
    }

    public Item setMaxStackSize(int a) {
        Item a2;
        a2.maxStackSize = a;
        return a2;
    }

    /*
     * WARNING - void declaration
     */
    private static void registerItem(int n, String string, Item item) {
        void a;
        void a2;
        int a3;
        Item.registerItem(a3, new ResourceLocation((String)a2), (Item)a);
    }

    public Item setMaxDamage(int a) {
        Item a2;
        a2.maxDamage = a;
        return a2;
    }

    public int getColorFromItemStack(ItemStack a, int a2) {
        return 0xFFFFFF;
    }

    public void onPlayerStoppedUsing(ItemStack a, World a2, EntityPlayer a3, int a4) {
    }

    public boolean itemInteractionForEntity(ItemStack a, EntityPlayer a2, EntityLivingBase a3) {
        return false;
    }

    static {
        BLOCK_TO_ITEM = Maps.newHashMap();
        itemModifierUUID = UUID.fromString("CB3F55D3-645C-4F38-A497-9C13A33DB5CF");
        itemRand = new Random();
    }

    public EnumAction getItemUseAction(ItemStack a) {
        return EnumAction.DRINK;
    }
}

