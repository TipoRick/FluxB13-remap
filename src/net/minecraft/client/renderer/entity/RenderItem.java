/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.entity;

import java.awt.Color;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDirt$DirtType;
import net.minecraft.block.BlockDoublePlant$EnumPlantType;
import net.minecraft.block.BlockFlower$EnumFlowerType;
import net.minecraft.block.BlockHugeMushroom$EnumType;
import net.minecraft.block.BlockPlanks$EnumType;
import net.minecraft.block.BlockPrismarine$EnumType;
import net.minecraft.block.BlockQuartz$EnumType;
import net.minecraft.block.BlockRedSandstone$EnumType;
import net.minecraft.block.BlockSand$EnumType;
import net.minecraft.block.BlockSandStone$EnumType;
import net.minecraft.block.BlockSilverfish$EnumType;
import net.minecraft.block.BlockStone$EnumType;
import net.minecraft.block.BlockStoneBrick$EnumType;
import net.minecraft.block.BlockStoneSlab$EnumType;
import net.minecraft.block.BlockStoneSlabNew$EnumType;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.block.BlockWall$EnumType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.ItemModelMesher;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.entity.RenderItem$1;
import net.minecraft.client.renderer.entity.RenderItem$2;
import net.minecraft.client.renderer.entity.RenderItem$3;
import net.minecraft.client.renderer.entity.RenderItem$4;
import net.minecraft.client.renderer.entity.RenderItem$5;
import net.minecraft.client.renderer.entity.RenderItem$6;
import net.minecraft.client.renderer.entity.RenderItem$7;
import net.minecraft.client.renderer.entity.RenderItem$8;
import net.minecraft.client.renderer.entity.RenderItem$9;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.renderer.tileentity.TileEntityItemStackRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFishFood$FishType;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ReportedException;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3i;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.EnchantEffect;

public class RenderItem
implements IResourceManagerReloadListener {
    public float zLevel;
    private final TextureManager textureManager;
    private static final ResourceLocation RES_ITEM_GLINT = new ResourceLocation("textures/misc/enchanted_item_glint.png");
    private final ItemModelMesher itemModelMesher;
    private boolean field_175058_l;

    private void registerBlock(Block a, String a2) {
        RenderItem a3;
        a3.registerBlock(a, 0, a2);
    }

    public void func_175039_a(boolean a) {
        a.field_175058_l = a;
    }

    public boolean shouldRenderItemIn3D(ItemStack a) {
        RenderItem a2;
        IBakedModel a3 = a2.itemModelMesher.getItemModel(a);
        if (a3 == null) {
            return false;
        }
        return a3.isGui3d();
    }

    private void registerItems() {
        RenderItem a;
        RenderItem renderItem = a;
        renderItem.registerBlock(Blocks.lever, "anvil_intact");
        renderItem.registerBlock(Blocks.lever, 1, "anvil_slightly_damaged");
        renderItem.registerBlock(Blocks.lever, 2, "anvil_very_damaged");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.SILVER.getMetadata(), "black_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.GREEN.getMetadata(), "blue_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.WHITE.getMetadata(), "brown_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.LIGHT_BLUE.getMetadata(), "cyan_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.BROWN.getMetadata(), "gray_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.MAGENTA.getMetadata(), "green_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.ORANGE.getMetadata(), "light_blue_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.PURPLE.getMetadata(), "lime_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.CYAN.getMetadata(), "magenta_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.GRAY.getMetadata(), "orange_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.BLUE.getMetadata(), "pink_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.YELLOW.getMetadata(), "purple_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.PINK.getMetadata(), "red_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.BLACK.getMetadata(), "silver_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.RED.getMetadata(), "white_carpet");
        renderItem.registerBlock(Blocks.anvil, EnumDyeColor.LIME.getMetadata(), "yellow_carpet");
        renderItem.registerBlock(Blocks.stone, BlockWall$EnumType.NORMAL.getMetadata(), "mossy_cobblestone_wall");
        renderItem.registerBlock(Blocks.stone, BlockWall$EnumType.MOSSY.getMetadata(), "cobblestone_wall");
        renderItem.registerBlock(Blocks.hardened_clay, BlockDirt$DirtType.DIRT.getMetadata(), "coarse_dirt");
        renderItem.registerBlock(Blocks.hardened_clay, BlockDirt$DirtType.PODZOL.getMetadata(), "dirt");
        renderItem.registerBlock(Blocks.hardened_clay, BlockDirt$DirtType.COARSE_DIRT.getMetadata(), "podzol");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.SUNFLOWER.getMeta(), "double_fern");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.PAEONIA.getMeta(), "double_grass");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.FERN.getMeta(), "paeonia");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.SYRINGA.getMeta(), "double_rose");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.ROSE.getMeta(), "sunflower");
        renderItem.registerBlock(Blocks.double_plant, BlockDoublePlant$EnumPlantType.GRASS.getMeta(), "syringa");
        renderItem.registerBlock(Blocks.leaves2, BlockPlanks$EnumType.BIRCH.getMetadata(), "birch_leaves");
        renderItem.registerBlock(Blocks.leaves2, BlockPlanks$EnumType.ACACIA.getMetadata(), "jungle_leaves");
        renderItem.registerBlock(Blocks.leaves2, BlockPlanks$EnumType.OAK.getMetadata(), "oak_leaves");
        renderItem.registerBlock(Blocks.leaves2, BlockPlanks$EnumType.DARK_OAK.getMetadata(), "spruce_leaves");
        renderItem.registerBlock(Blocks.leaves, BlockPlanks$EnumType.SPRUCE.getMetadata() - 4, "acacia_leaves");
        renderItem.registerBlock(Blocks.leaves, BlockPlanks$EnumType.JUNGLE.getMetadata() - 4, "dark_oak_leaves");
        renderItem.registerBlock(Blocks.mossy_cobblestone, BlockPlanks$EnumType.BIRCH.getMetadata(), "birch_log");
        renderItem.registerBlock(Blocks.mossy_cobblestone, BlockPlanks$EnumType.ACACIA.getMetadata(), "jungle_log");
        renderItem.registerBlock(Blocks.mossy_cobblestone, BlockPlanks$EnumType.OAK.getMetadata(), "oak_log");
        renderItem.registerBlock(Blocks.mossy_cobblestone, BlockPlanks$EnumType.DARK_OAK.getMetadata(), "spruce_log");
        renderItem.registerBlock(Blocks.spruce_fence_gate, BlockPlanks$EnumType.SPRUCE.getMetadata() - 4, "acacia_log");
        renderItem.registerBlock(Blocks.spruce_fence_gate, BlockPlanks$EnumType.JUNGLE.getMetadata() - 4, "dark_oak_log");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.MOSSY_STONEBRICK.getMetadata(), "chiseled_brick_monster_egg");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.STONE.getMetadata(), "cobblestone_monster_egg");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.COBBLESTONE.getMetadata(), "cracked_brick_monster_egg");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.CRACKED_STONEBRICK.getMetadata(), "mossy_brick_monster_egg");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.CHISELED_STONEBRICK.getMetadata(), "stone_monster_egg");
        renderItem.registerBlock(Blocks.sandstone_stairs, BlockSilverfish$EnumType.STONEBRICK.getMetadata(), "stone_brick_monster_egg");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.SPRUCE.getMetadata(), "acacia_planks");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.BIRCH.getMetadata(), "birch_planks");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.JUNGLE.getMetadata(), "dark_oak_planks");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.ACACIA.getMetadata(), "jungle_planks");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.OAK.getMetadata(), "oak_planks");
        renderItem.registerBlock(Blocks.dark_oak_fence, BlockPlanks$EnumType.DARK_OAK.getMetadata(), "spruce_planks");
        renderItem.registerBlock(Blocks.command_block, BlockPrismarine$EnumType.BRICKS.getMetadata(), "prismarine_bricks");
        renderItem.registerBlock(Blocks.command_block, BlockPrismarine$EnumType.ROUGH.getMetadata(), "dark_prismarine");
        renderItem.registerBlock(Blocks.command_block, BlockPrismarine$EnumType.DARK.getMetadata(), "prismarine");
        renderItem.registerBlock(Blocks.redstone_block, BlockQuartz$EnumType.DEFAULT.getMetadata(), "chiseled_quartz_block");
        renderItem.registerBlock(Blocks.redstone_block, BlockQuartz$EnumType.CHISELED.getMetadata(), "quartz_block");
        renderItem.registerBlock(Blocks.redstone_block, BlockQuartz$EnumType.LINES_Z.getMetadata(), "quartz_column");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.WHITE_TULIP.getMeta(), "allium");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.DANDELION.getMeta(), "blue_orchid");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.POPPY.getMeta(), "houstonia");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.HOUSTONIA.getMeta(), "orange_tulip");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.RED_TULIP.getMeta(), "oxeye_daisy");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.OXEYE_DAISY.getMeta(), "pink_tulip");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.BLUE_ORCHID.getMeta(), "poppy");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.PINK_TULIP.getMeta(), "red_tulip");
        renderItem.registerBlock(Blocks.red_flower, BlockFlower$EnumFlowerType.ORANGE_TULIP.getMeta(), "white_tulip");
        renderItem.registerBlock(Blocks.sand, BlockSand$EnumType.SAND.getMetadata(), "red_sand");
        renderItem.registerBlock(Blocks.sand, BlockSand$EnumType.RED_SAND.getMetadata(), "sand");
        renderItem.registerBlock(Blocks.gold_block, BlockSandStone$EnumType.CHISELED.getMetadata(), "chiseled_sandstone");
        renderItem.registerBlock(Blocks.gold_block, BlockSandStone$EnumType.DEFAULT.getMetadata(), "sandstone");
        renderItem.registerBlock(Blocks.gold_block, BlockSandStone$EnumType.SMOOTH.getMetadata(), "smooth_sandstone");
        renderItem.registerBlock(Blocks.trapdoor, BlockRedSandstone$EnumType.DEFAULT.getMetadata(), "chiseled_red_sandstone");
        renderItem.registerBlock(Blocks.trapdoor, BlockRedSandstone$EnumType.SMOOTH.getMetadata(), "red_sandstone");
        renderItem.registerBlock(Blocks.trapdoor, BlockRedSandstone$EnumType.CHISELED.getMetadata(), "smooth_red_sandstone");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.SPRUCE.getMetadata(), "acacia_sapling");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.BIRCH.getMetadata(), "birch_sapling");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.JUNGLE.getMetadata(), "dark_oak_sapling");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.ACACIA.getMetadata(), "jungle_sapling");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.OAK.getMetadata(), "oak_sapling");
        renderItem.registerBlock(Blocks.wheat, BlockPlanks$EnumType.DARK_OAK.getMetadata(), "spruce_sapling");
        renderItem.registerBlock(Blocks.red_mushroom_block, 0, "sponge");
        renderItem.registerBlock(Blocks.red_mushroom_block, 1, "sponge_wet");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.SILVER.getMetadata(), "black_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.GREEN.getMetadata(), "blue_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.WHITE.getMetadata(), "brown_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.LIGHT_BLUE.getMetadata(), "cyan_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.BROWN.getMetadata(), "gray_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.MAGENTA.getMetadata(), "green_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.ORANGE.getMetadata(), "light_blue_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.PURPLE.getMetadata(), "lime_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.CYAN.getMetadata(), "magenta_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.GRAY.getMetadata(), "orange_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.BLUE.getMetadata(), "pink_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.YELLOW.getMetadata(), "purple_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.PINK.getMetadata(), "red_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.BLACK.getMetadata(), "silver_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.RED.getMetadata(), "white_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass, EnumDyeColor.LIME.getMetadata(), "yellow_stained_glass");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.SILVER.getMetadata(), "black_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.GREEN.getMetadata(), "blue_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.WHITE.getMetadata(), "brown_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.LIGHT_BLUE.getMetadata(), "cyan_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.BROWN.getMetadata(), "gray_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.MAGENTA.getMetadata(), "green_stained_glass_pane");
        renderItem.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.ORANGE.getMetadata(), "light_blue_stained_glass_pane");
        RenderItem renderItem2 = a;
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.PURPLE.getMetadata(), "lime_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.CYAN.getMetadata(), "magenta_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.GRAY.getMetadata(), "orange_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.BLUE.getMetadata(), "pink_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.YELLOW.getMetadata(), "purple_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.PINK.getMetadata(), "red_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.BLACK.getMetadata(), "silver_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.RED.getMetadata(), "white_stained_glass_pane");
        renderItem2.registerBlock(Blocks.stained_glass_pane, EnumDyeColor.LIME.getMetadata(), "yellow_stained_glass_pane");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.SILVER.getMetadata(), "black_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.GREEN.getMetadata(), "blue_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.WHITE.getMetadata(), "brown_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.LIGHT_BLUE.getMetadata(), "cyan_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.BROWN.getMetadata(), "gray_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.MAGENTA.getMetadata(), "green_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.ORANGE.getMetadata(), "light_blue_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.PURPLE.getMetadata(), "lime_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.CYAN.getMetadata(), "magenta_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.GRAY.getMetadata(), "orange_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.BLUE.getMetadata(), "pink_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.YELLOW.getMetadata(), "purple_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.PINK.getMetadata(), "red_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.BLACK.getMetadata(), "silver_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.RED.getMetadata(), "white_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.end_portal_frame, EnumDyeColor.LIME.getMetadata(), "yellow_stained_hardened_clay");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.DIORITE.getMetadata(), "andesite");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.DIORITE_SMOOTH.getMetadata(), "andesite_smooth");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.GRANITE.getMetadata(), "diorite");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.ANDESITE_SMOOTH.getMetadata(), "diorite_smooth");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.GRANITE_SMOOTH.getMetadata(), "granite");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.ANDESITE.getMetadata(), "granite_smooth");
        renderItem2.registerBlock(Blocks.torch, BlockStone$EnumType.STONE.getMetadata(), "stone");
        renderItem2.registerBlock(Blocks.lit_redstone_lamp, BlockStoneBrick$EnumType.CHISELED.getMetadata(), "cracked_stonebrick");
        renderItem2.registerBlock(Blocks.lit_redstone_lamp, BlockStoneBrick$EnumType.MOSSY.getMetadata(), "stonebrick");
        renderItem2.registerBlock(Blocks.lit_redstone_lamp, BlockStoneBrick$EnumType.CRACKED.getMetadata(), "chiseled_stonebrick");
        renderItem2.registerBlock(Blocks.lit_redstone_lamp, BlockStoneBrick$EnumType.DEFAULT.getMetadata(), "mossy_stonebrick");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.SMOOTHBRICK.getMetadata(), "brick_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.STONE.getMetadata(), "cobblestone_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.QUARTZ.getMetadata(), "old_wood_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.COBBLESTONE.getMetadata(), "nether_brick_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.BRICK.getMetadata(), "quartz_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.NETHERBRICK.getMetadata(), "sandstone_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.WOOD.getMetadata(), "stone_brick_slab");
        renderItem2.registerBlock(Blocks.double_wooden_slab, BlockStoneSlab$EnumType.SAND.getMetadata(), "stone_slab");
        renderItem2.registerBlock(Blocks.stone_slab2, BlockStoneSlabNew$EnumType.RED_SANDSTONE.getMetadata(), "red_sandstone_slab");
        renderItem2.registerBlock(Blocks.tallgrass, BlockTallGrass$EnumType.GRASS.getMeta(), "dead_bush");
        renderItem2.registerBlock(Blocks.tallgrass, BlockTallGrass$EnumType.FERN.getMeta(), "fern");
        renderItem2.registerBlock(Blocks.tallgrass, BlockTallGrass$EnumType.DEAD_BUSH.getMeta(), "tall_grass");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.SPRUCE.getMetadata(), "acacia_slab");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.BIRCH.getMetadata(), "birch_slab");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.JUNGLE.getMetadata(), "dark_oak_slab");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.ACACIA.getMetadata(), "jungle_slab");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.OAK.getMetadata(), "oak_slab");
        renderItem2.registerBlock(Blocks.wooden_slab, BlockPlanks$EnumType.DARK_OAK.getMetadata(), "spruce_slab");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.SILVER.getMetadata(), "black_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.GREEN.getMetadata(), "blue_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.WHITE.getMetadata(), "brown_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.LIGHT_BLUE.getMetadata(), "cyan_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.BROWN.getMetadata(), "gray_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.MAGENTA.getMetadata(), "green_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.ORANGE.getMetadata(), "light_blue_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.PURPLE.getMetadata(), "lime_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.CYAN.getMetadata(), "magenta_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.GRAY.getMetadata(), "orange_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.BLUE.getMetadata(), "pink_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.YELLOW.getMetadata(), "purple_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.PINK.getMetadata(), "red_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.BLACK.getMetadata(), "silver_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.RED.getMetadata(), "white_wool");
        renderItem2.registerBlock(Blocks.wall_sign, EnumDyeColor.LIME.getMetadata(), "yellow_wool");
        renderItem2.registerBlock(Blocks.monster_egg, "acacia_stairs");
        renderItem2.registerBlock(Blocks.oak_fence_gate, "activator_rail");
        renderItem2.registerBlock(Blocks.beacon, "beacon");
        renderItem2.registerBlock(Blocks.wooden_button, "bedrock");
        renderItem2.registerBlock(Blocks.snow_layer, "birch_stairs");
        renderItem2.registerBlock(Blocks.wall_banner, "bookshelf");
        renderItem2.registerBlock(Blocks.bed, "brick_block");
        renderItem2.registerBlock(Blocks.bed, "brick_block");
        renderItem2.registerBlock(Blocks.unlit_redstone_torch, "brick_stairs");
        renderItem2.registerBlock(Blocks.red_mushroom, "brown_mushroom");
        renderItem2.registerBlock(Blocks.cactus, "cactus");
        renderItem2.registerBlock(Blocks.flower_pot, "clay");
        renderItem2.registerBlock(Blocks.noteblock, "coal_block");
        renderItem2.registerBlock(Blocks.waterlily, "coal_ore");
        renderItem2.registerBlock(Blocks.barrier, "cobblestone");
        renderItem2.registerBlock(Blocks.acacia_fence_gate, "crafting_table");
        renderItem2.registerBlock(Blocks.bookshelf, "dark_oak_stairs");
        renderItem2.registerBlock(Blocks.daylight_detector_inverted, "daylight_detector");
        renderItem2.registerBlock(Blocks.deadbush, "dead_bush");
        renderItem2.registerBlock(Blocks.oak_door, "detector_rail");
        renderItem2.registerBlock(Blocks.jungle_door, "diamond_block");
        renderItem2.registerBlock(Blocks.iron_bars, "diamond_ore");
        renderItem2.registerBlock(Blocks.end_portal, "dispenser");
        renderItem2.registerBlock(Blocks.enchanting_table, "dropper");
        renderItem2.registerBlock(Blocks.furnace, "emerald_block");
        renderItem2.registerBlock(Blocks.bedrock, "emerald_ore");
        renderItem2.registerBlock(Blocks.stone_stairs, "enchanting_table");
        renderItem2.registerBlock(Blocks.brewing_stand, "end_portal_frame");
        renderItem2.registerBlock(Blocks.nether_wart, "end_stone");
        renderItem2.registerBlock(Blocks.nether_brick, "oak_fence");
        renderItem2.registerBlock(Blocks.oak_stairs, "spruce_fence");
        renderItem2.registerBlock(Blocks.iron_ore, "birch_fence");
        renderItem2.registerBlock(Blocks.gold_ore, "jungle_fence");
        renderItem2.registerBlock(Blocks.packed_ice, "dark_oak_fence");
        renderItem2.registerBlock(Blocks.mob_spawner, "acacia_fence");
        renderItem2.registerBlock(Blocks.acacia_fence, "oak_fence_gate");
        renderItem2.registerBlock(Blocks.redstone_torch, "spruce_fence_gate");
        renderItem2.registerBlock(Blocks.spruce_fence, "birch_fence_gate");
        renderItem2.registerBlock(Blocks.prismarine, "jungle_fence_gate");
        renderItem2.registerBlock(Blocks.iron_trapdoor, "dark_oak_fence_gate");
        renderItem2.registerBlock(Blocks.melon_block, "acacia_fence_gate");
        renderItem2.registerBlock(Blocks.standing_sign, "furnace");
        renderItem2.registerBlock(Blocks.rail, "glass");
        renderItem2.registerBlock(Blocks.birch_fence, "glass_pane");
        renderItem2.registerBlock(Blocks.tripwire, "glowstone");
        renderItem2.registerBlock(Blocks.trapped_chest, "golden_rail");
        renderItem2.registerBlock(Blocks.brick_block, "gold_block");
        renderItem2.registerBlock(Blocks.slime_block, "gold_ore");
        renderItem2.registerBlock(Blocks.grass, "grass");
        renderItem2.registerBlock(Blocks.carpet, "gravel");
        renderItem2.registerBlock(Blocks.dark_oak_stairs, "hardened_clay");
        renderItem2.registerBlock(Blocks.ladder, "hay_block");
        renderItem2.registerBlock(Blocks.sea_lantern, "heavy_weighted_pressure_plate");
        renderItem2.registerBlock(Blocks.hopper, "hopper");
        renderItem2.registerBlock(Blocks.dirt, "ice");
        renderItem2.registerBlock(Blocks.standing_banner, "iron_bars");
        renderItem2.registerBlock(Blocks.iron_door, "iron_block");
        renderItem2.registerBlock(Blocks.nether_brick_stairs, "iron_ore");
        RenderItem renderItem3 = a;
        renderItem3.registerBlock(Blocks.quartz_ore, "iron_trapdoor");
        renderItem3.registerBlock(Blocks.snow, "jukebox");
        renderItem3.registerBlock(Blocks.birch_fence_gate, "jungle_stairs");
        renderItem3.registerBlock(Blocks.dropper, "ladder");
        renderItem3.registerBlock(Blocks.stone_brick_stairs, "lapis_block");
        renderItem3.registerBlock(Blocks.cobblestone, "lapis_ore");
        renderItem3.registerBlock(Blocks.heavy_weighted_pressure_plate, "lever");
        renderItem3.registerBlock(Blocks.emerald_block, "light_weighted_pressure_plate");
        renderItem3.registerBlock(Blocks.red_sandstone, "lit_pumpkin");
        renderItem3.registerBlock(Blocks.redstone_ore, "melon_block");
        renderItem3.registerBlock(Blocks.iron_block, "mossy_cobblestone");
        renderItem3.registerBlock(Blocks.mycelium, "mycelium");
        renderItem3.registerBlock(Blocks.detector_rail, "netherrack");
        renderItem3.registerBlock(Blocks.light_weighted_pressure_plate, "nether_brick");
        renderItem3.registerBlock(Blocks.vine, "nether_brick_fence");
        renderItem3.registerBlock(Blocks.web, "nether_brick_stairs");
        renderItem3.registerBlock(Blocks.oak_fence, "noteblock");
        renderItem3.registerBlock(Blocks.melon_stem, "oak_stairs");
        renderItem3.registerBlock(Blocks.crafting_table, "obsidian");
        renderItem3.registerBlock(Blocks.cobblestone_wall, "packed_ice");
        renderItem3.registerBlock(Blocks.sticky_piston, "piston");
        renderItem3.registerBlock(Blocks.sandstone, "pumpkin");
        renderItem3.registerBlock(Blocks.jungle_fence, "quartz_ore");
        renderItem3.registerBlock(Blocks.coal_block, "quartz_stairs");
        renderItem3.registerBlock(Blocks.acacia_door, "rail");
        renderItem3.registerBlock(Blocks.diamond_block, "redstone_block");
        renderItem3.registerBlock(Blocks.stonebrick, "redstone_lamp");
        renderItem3.registerBlock(Blocks.hay_block, "redstone_ore");
        renderItem3.registerBlock(Blocks.golden_rail, "redstone_torch");
        renderItem3.registerBlock(Blocks.brown_mushroom, "red_mushroom");
        renderItem3.registerBlock(Blocks.soul_sand, "sandstone_stairs");
        renderItem3.registerBlock(Blocks.dragon_egg, "red_sandstone_stairs");
        renderItem3.registerBlock(Blocks.glowstone, "sea_lantern");
        renderItem3.registerBlock(Blocks.lit_redstone_ore, "slime");
        renderItem3.registerBlock(Blocks.wool, "snow");
        renderItem3.registerBlock(Blocks.nether_brick_fence, "snow_layer");
        renderItem3.registerBlock(Blocks.brick_stairs, "soul_sand");
        renderItem3.registerBlock(Blocks.clay, "spruce_stairs");
        renderItem3.registerBlock(Blocks.piston, "sticky_piston");
        renderItem3.registerBlock(Blocks.pumpkin_stem, "stone_brick_stairs");
        renderItem3.registerBlock(Blocks.dispenser, "stone_button");
        renderItem3.registerBlock(Blocks.ender_chest, "stone_pressure_plate");
        renderItem3.registerBlock(Blocks.end_stone, "stone_stairs");
        renderItem3.registerBlock(Blocks.air, "tnt");
        renderItem3.registerBlock(Blocks.lit_furnace, "torch");
        renderItem3.registerBlock(Blocks.spruce_stairs, "trapdoor");
        renderItem3.registerBlock(Blocks.tripwire_hook, "tripwire_hook");
        renderItem3.registerBlock(Blocks.stone_button, "vine");
        renderItem3.registerBlock(Blocks.sapling, "waterlily");
        renderItem3.registerBlock(Blocks.carrots, "web");
        renderItem3.registerBlock(Blocks.log2, "wooden_button");
        renderItem3.registerBlock(Blocks.lapis_block, "wooden_pressure_plate");
        renderItem3.registerBlock(Blocks.yellow_flower, BlockFlower$EnumFlowerType.ALLIUM.getMeta(), "dandelion");
        renderItem3.registerBlock(Blocks.chest, "chest");
        renderItem3.registerBlock(Blocks.pumpkin, "trapped_chest");
        renderItem3.registerBlock(Blocks.wooden_pressure_plate, "ender_chest");
        renderItem3.registerItem(Items.cooked_mutton, "iron_shovel");
        renderItem3.registerItem(Items.cookie, "iron_pickaxe");
        renderItem3.registerItem(Items.iron_hoe, "iron_axe");
        renderItem3.registerItem(Items.fireworks, "flint_and_steel");
        renderItem3.registerItem(Items.beef, "apple");
        renderItem3.registerItem(Items.bow, 0, "bow");
        renderItem3.registerItem(Items.bow, 1, "bow_pulling_0");
        renderItem3.registerItem(Items.bow, 2, "bow_pulling_1");
        renderItem3.registerItem(Items.bow, 3, "bow_pulling_2");
        renderItem3.registerItem(Items.repeater, "arrow");
        renderItem3.registerItem(Items.slime_ball, 0, "coal");
        renderItem3.registerItem(Items.slime_ball, 1, "charcoal");
        renderItem3.registerItem(Items.blaze_powder, "diamond");
        renderItem3.registerItem(Items.magma_cream, "iron_ingot");
        renderItem3.registerItem(Items.record_13, "gold_ingot");
        renderItem3.registerItem(Items.painting, "iron_sword");
        renderItem3.registerItem(Items.rabbit_foot, "wooden_sword");
        renderItem3.registerItem(Items.golden_axe, "wooden_shovel");
        renderItem3.registerItem(Items.netherbrick, "wooden_pickaxe");
        renderItem3.registerItem(Items.redstone, "wooden_axe");
        renderItem3.registerItem(Items.record_wait, "stone_sword");
        renderItem3.registerItem(Items.stone_sword, "stone_shovel");
        renderItem3.registerItem(Items.diamond_hoe, "stone_pickaxe");
        renderItem3.registerItem(Items.ender_pearl, "stone_axe");
        renderItem3.registerItem(Items.prismarine_crystals, "diamond_sword");
        renderItem3.registerItem(Items.birch_door, "diamond_shovel");
        renderItem3.registerItem(Items.pumpkin_pie, "diamond_pickaxe");
        renderItem3.registerItem(Items.banner, "diamond_axe");
        renderItem3.registerItem(Items.golden_carrot, "stick");
        renderItem3.registerItem(Items.bed, "bowl");
        renderItem3.registerItem(Items.diamond_axe, "mushroom_stew");
        renderItem3.registerItem(Items.glowstone_dust, "golden_sword");
        renderItem3.registerItem(Items.gold_nugget, "golden_shovel");
        renderItem3.registerItem(Items.blaze_rod, "golden_pickaxe");
        renderItem3.registerItem(Items.spider_eye, "golden_axe");
        renderItem3.registerItem(Items.acacia_door, "string");
        renderItem3.registerItem(Items.apple, "feather");
        renderItem3.registerItem(Items.speckled_melon, "gunpowder");
        renderItem3.registerItem(Items.carrot, "wooden_hoe");
        renderItem3.registerItem(Items.bread, "stone_hoe");
        renderItem3.registerItem(Items.pumpkin_seeds, "iron_hoe");
        renderItem3.registerItem(Items.iron_horse_armor, "diamond_hoe");
        renderItem3.registerItem(Items.lead, "golden_hoe");
        renderItem3.registerItem(Items.mushroom_stew, "wheat_seeds");
        renderItem3.registerItem(Items.fire_charge, "wheat");
        renderItem3.registerItem(Items.record_chirp, "bread");
        renderItem3.registerItem(Items.iron_helmet, "leather_helmet");
        renderItem3.registerItem(Items.iron_leggings, "leather_chestplate");
        renderItem3.registerItem(Items.leather_leggings, "leather_leggings");
        renderItem3.registerItem(Items.golden_helmet, "leather_boots");
        renderItem3.registerItem(Items.diamond_leggings, "chainmail_helmet");
        renderItem3.registerItem(Items.chainmail_chestplate, "chainmail_chestplate");
        renderItem3.registerItem(Items.iron_chestplate, "chainmail_leggings");
        renderItem3.registerItem(Items.chainmail_helmet, "chainmail_boots");
        renderItem3.registerItem(Items.golden_chestplate, "iron_helmet");
        renderItem3.registerItem(Items.leather_chestplate, "iron_chestplate");
        renderItem3.registerItem(Items.leather_helmet, "iron_leggings");
        renderItem3.registerItem(Items.leather_boots, "iron_boots");
        renderItem3.registerItem(Items.diamond_boots, "diamond_helmet");
        renderItem3.registerItem(Items.diamond_helmet, "diamond_chestplate");
        renderItem3.registerItem(Items.iron_boots, "diamond_leggings");
        renderItem3.registerItem(Items.diamond_chestplate, "diamond_boots");
        renderItem3.registerItem(Items.golden_leggings, "golden_helmet");
        renderItem3.registerItem(Items.golden_boots, "golden_chestplate");
        renderItem3.registerItem(Items.chainmail_boots, "golden_leggings");
        renderItem3.registerItem(Items.chainmail_leggings, "golden_boots");
        renderItem3.registerItem(Items.cauldron, "flint");
        renderItem3.registerItem(Items.writable_book, "porkchop");
        renderItem3.registerItem(Items.diamond, "cooked_porkchop");
        renderItem3.registerItem(Items.brewing_stand, "painting");
        renderItem3.registerItem(Items.rabbit, "golden_apple");
        renderItem3.registerItem(Items.rabbit, 1, "golden_apple");
        renderItem3.registerItem(Items.wooden_axe, "sign");
        renderItem3.registerItem(Items.stone_pickaxe, "oak_door");
        renderItem3.registerItem(Items.carrot_on_a_stick, "spruce_door");
        renderItem3.registerItem(Items.bone, "birch_door");
        renderItem3.registerItem(Items.record_ward, "jungle_door");
        renderItem3.registerItem(Items.arrow, "acacia_door");
        renderItem3.registerItem(Items.gold_ingot, "dark_oak_door");
        renderItem3.registerItem(Items.record_mall, "bucket");
        renderItem3.registerItem(Items.coal, "water_bucket");
        renderItem3.registerItem(Items.diamond_pickaxe, "lava_bucket");
        renderItem3.registerItem(Items.rabbit_hide, "minecart");
        renderItem3.registerItem(Items.oak_door, "saddle");
        renderItem3.registerItem(Items.chest_minecart, "iron_door");
        renderItem3.registerItem(Items.sign, "redstone");
        renderItem3.registerItem(Items.stone_hoe, "snowball");
        renderItem3.registerItem(Items.wooden_shovel, "boat");
        renderItem3.registerItem(Items.nether_star, "leather");
        renderItem3.registerItem(Items.stone_axe, "milk_bucket");
        renderItem3.registerItem(Items.clock, "brick");
        renderItem3.registerItem(Items.quartz, "clay_ball");
        renderItem3.registerItem(Items.golden_sword, "reeds");
        renderItem3.registerItem(Items.gunpowder, "paper");
        RenderItem renderItem4 = a;
        renderItem4.registerItem(Items.iron_axe, "book");
        renderItem4.registerItem(Items.hopper_minecart, "slime_ball");
        renderItem4.registerItem(Items.book, "chest_minecart");
        renderItem4.registerItem(Items.porkchop, "furnace_minecart");
        renderItem4.registerItem(Items.experience_bottle, "egg");
        renderItem4.registerItem(Items.command_block_minecart, "compass");
        renderItem4.registerItem(Items.fishing_rod, "fishing_rod");
        renderItem4.registerItem(Items.fishing_rod, 1, "fishing_rod_cast");
        renderItem4.registerItem(Items.mutton, "clock");
        renderItem4.registerItem(Items.golden_horse_armor, "glowstone_dust");
        renderItem4.registerItem(Items.brick, ItemFishFood$FishType.COD.getUncookedHealAmount(), "cod");
        renderItem4.registerItem(Items.brick, ItemFishFood$FishType.SALMON.getUncookedHealAmount(), "salmon");
        renderItem4.registerItem(Items.brick, ItemFishFood$FishType.CLOWNFISH.getUncookedHealAmount(), "clownfish");
        renderItem4.registerItem(Items.brick, ItemFishFood$FishType.PUFFERFISH.getUncookedHealAmount(), "pufferfish");
        renderItem4.registerItem(Items.snowball, ItemFishFood$FishType.COD.getUncookedHealAmount(), "cooked_cod");
        renderItem4.registerItem(Items.snowball, ItemFishFood$FishType.SALMON.getUncookedHealAmount(), "cooked_salmon");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.SILVER.getDyeDamage(), "dye_black");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.PINK.getDyeDamage(), "dye_red");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.MAGENTA.getDyeDamage(), "dye_green");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.WHITE.getDyeDamage(), "dye_brown");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.GREEN.getDyeDamage(), "dye_blue");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.YELLOW.getDyeDamage(), "dye_purple");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.LIGHT_BLUE.getDyeDamage(), "dye_cyan");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.BLACK.getDyeDamage(), "dye_silver");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.BROWN.getDyeDamage(), "dye_gray");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.BLUE.getDyeDamage(), "dye_pink");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.PURPLE.getDyeDamage(), "dye_lime");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.LIME.getDyeDamage(), "dye_yellow");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.ORANGE.getDyeDamage(), "dye_light_blue");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.CYAN.getDyeDamage(), "dye_magenta");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.GRAY.getDyeDamage(), "dye_orange");
        renderItem4.registerItem(Items.flint_and_steel, EnumDyeColor.RED.getDyeDamage(), "dye_white");
        renderItem4.registerItem(Items.boat, "bone");
        renderItem4.registerItem(Items.record_blocks, "sugar");
        renderItem4.registerItem(Items.ghast_tear, "cake");
        renderItem4.registerItem(Items.ender_eye, "bed");
        renderItem4.registerItem(Items.item_frame, "repeater");
        renderItem4.registerItem(Items.compass, "cookie");
        renderItem4.registerItem(Items.shears, "shears");
        renderItem4.registerItem(Items.name_tag, "melon");
        renderItem4.registerItem(Items.bowl, "pumpkin_seeds");
        renderItem4.registerItem(Items.wheat, "melon_seeds");
        renderItem4.registerItem(Items.minecart, "beef");
        renderItem4.registerItem(Items.prismarine_shard, "cooked_beef");
        renderItem4.registerItem(Items.water_bucket, "chicken");
        renderItem4.registerItem(Items.cake, "cooked_chicken");
        renderItem4.registerItem(Items.flint, "rabbit");
        renderItem4.registerItem(Items.poisonous_potato, "cooked_rabbit");
        renderItem4.registerItem(Items.diamond_sword, "mutton");
        renderItem4.registerItem(Items.leather, "cooked_mutton");
        renderItem4.registerItem(Items.jungle_door, "rabbit_foot");
        renderItem4.registerItem(Items.dark_oak_door, "rabbit_hide");
        renderItem4.registerItem(Items.iron_shovel, "rabbit_stew");
        renderItem4.registerItem(Items.chicken, "rotten_flesh");
        renderItem4.registerItem(Items.wooden_pickaxe, "ender_pearl");
        renderItem4.registerItem(Items.bucket, "blaze_rod");
        renderItem4.registerItem(Items.wheat_seeds, "ghast_tear");
        renderItem4.registerItem(Items.cooked_porkchop, "gold_nugget");
        renderItem4.registerItem(Items.wooden_hoe, "nether_wart");
        renderItem4.itemModelMesher.register(Items.potionitem, new RenderItem$5(a));
        renderItem4.registerItem(Items.reeds, "glass_bottle");
        renderItem4.registerItem(Items.golden_hoe, "spider_eye");
        renderItem4.registerItem(Items.stone_shovel, "fermented_spider_eye");
        renderItem4.registerItem(Items.comparator, "blaze_powder");
        renderItem4.registerItem(Items.baked_potato, "magma_cream");
        renderItem4.registerItem(Items.glass_bottle, "brewing_stand");
        renderItem4.registerItem(Items.string, "cauldron");
        renderItem4.registerItem(Items.clay_ball, "ender_eye");
        renderItem4.registerItem(Items.sugar, "speckled_melon");
        renderItem4.itemModelMesher.register(Items.saddle, new RenderItem$6(a));
        renderItem4.registerItem(Items.rabbit_stew, "experience_bottle");
        renderItem4.registerItem(Items.iron_door, "fire_charge");
        renderItem4.registerItem(Items.record_11, "writable_book");
        renderItem4.registerItem(Items.iron_sword, "emerald");
        renderItem4.registerItem(Items.tnt_minecart, "item_frame");
        renderItem4.registerItem(Items.paper, "flower_pot");
        renderItem4.registerItem(Items.flower_pot, "carrot");
        renderItem4.registerItem(Items.firework_charge, "potato");
        renderItem4.registerItem(Items.record_mellohi, "baked_potato");
        renderItem4.registerItem(Items.golden_shovel, "poisonous_potato");
        renderItem4.registerItem(Items.map, "map");
        renderItem4.registerItem(Items.lava_bucket, "golden_carrot");
        renderItem4.registerItem(Items.record_strad, 0, "skull_skeleton");
        renderItem4.registerItem(Items.record_strad, 1, "skull_wither");
        renderItem4.registerItem(Items.record_strad, 2, "skull_zombie");
        renderItem4.registerItem(Items.record_strad, 3, "skull_char");
        renderItem4.registerItem(Items.record_strad, 4, "skull_creeper");
        renderItem4.registerItem(Items.stick, "carrot_on_a_stick");
        renderItem4.registerItem(Items.wooden_sword, "nether_star");
        renderItem4.registerItem(Items.egg, "pumpkin_pie");
        renderItem4.registerItem(Items.diamond_shovel, "firework_charge");
        renderItem4.registerItem(Items.milk_bucket, "comparator");
        renderItem4.registerItem(Items.cooked_beef, "netherbrick");
        renderItem4.registerItem(Items.golden_apple, "quartz");
        renderItem4.registerItem(Items.record_cat, "tnt_minecart");
        renderItem4.registerItem(Items.record_far, "hopper_minecart");
        renderItem4.registerItem(Items.armor_stand, "armor_stand");
        renderItem4.registerItem(Items.melon, "iron_horse_armor");
        renderItem4.registerItem(Items.feather, "golden_horse_armor");
        renderItem4.registerItem(Items.fermented_spider_eye, "diamond_horse_armor");
        renderItem4.registerItem(Items.dye, "lead");
        renderItem4.registerItem(Items.fish, "name_tag");
        renderItem4.itemModelMesher.register(Items.iron_ingot, new RenderItem$7(a));
        renderItem4.registerItem(Items.diamond_horse_armor, "record_13");
        renderItem4.registerItem(Items.melon_seeds, "record_cat");
        renderItem4.registerItem(Items.skull, "record_blocks");
        renderItem4.registerItem(Items.cooked_chicken, "record_chirp");
        renderItem4.registerItem(Items.written_book, "record_far");
        renderItem4.registerItem(Items.golden_pickaxe, "record_mall");
        renderItem4.registerItem(Items.nether_wart, "record_mellohi");
        renderItem4.registerItem(Items.potato, "record_stal");
        renderItem4.registerItem(Items.spruce_door, "record_strad");
        renderItem4.registerItem(Items.furnace_minecart, "record_ward");
        renderItem4.registerItem(Items.rotten_flesh, "record_11");
        renderItem4.registerItem(Items.cooked_fish, "record_wait");
        renderItem4.registerItem(Items.emerald, "prismarine_shard");
        renderItem4.registerItem(Items.cooked_rabbit, "prismarine_crystals");
        renderItem4.itemModelMesher.register(Items.enchanted_book, new RenderItem$8(a));
        renderItem4.itemModelMesher.register(Items.filled_map, new RenderItem$9(a));
        renderItem4.registerBlock(Blocks.glass_pane, "command_block");
        renderItem4.registerItem(Items.record_stal, "fireworks");
        renderItem4.registerItem(Items.iron_pickaxe, "command_block_minecart");
        renderItem4.registerBlock(Blocks.cake, "barrier");
        renderItem4.registerBlock(Blocks.log, "mob_spawner");
        renderItem4.registerItem(Items.spawn_egg, "written_book");
        renderItem4.registerBlock(Blocks.spruce_door, BlockHugeMushroom$EnumType.SOUTH_WEST.getMetadata(), "brown_mushroom_block");
        renderItem4.registerBlock(Blocks.jungle_stairs, BlockHugeMushroom$EnumType.SOUTH_WEST.getMetadata(), "red_mushroom_block");
        renderItem4.registerBlock(Blocks.coal_ore, "dragon_egg");
    }

    private void renderQuads(WorldRenderer a, List a2, int a3, ItemStack a4) {
        boolean a5 = a3 == -1 && a4 != null;
        int a6 = 0;
        int a7 = a2.size();
        int n = a6;
        while (n < a7) {
            RenderItem a8;
            BakedQuad a9 = (BakedQuad)a2.get(a6);
            int a10 = a3;
            if (a5 && a9.hasTintIndex()) {
                a10 = a4.getItem().getColorFromItemStack(a4, a9.getTintIndex());
                if (EntityRenderer.debugView) {
                    a10 = TextureUtil.anaglyphColor(a10);
                }
                a10 |= 0xFF000000;
            }
            a8.renderQuad(a, a9, a10);
            n = ++a6;
        }
    }

    @Override
    public void onResourceManagerReload(IResourceManager a) {
        RenderItem a2;
        a2.itemModelMesher.rebuildCache();
    }

    public ItemModelMesher getItemModelMesher() {
        RenderItem a;
        return a.itemModelMesher;
    }

    private void registerItem(Item a, String a2) {
        RenderItem a3;
        a3.registerItem(a, 0, a2);
    }

    /*
     * Unable to fully structure code
     */
    public void renderItemModelForEntity(ItemStack a, EntityLivingBase a, ItemCameraTransforms$TransformType a) {
        block6: {
            block7: {
                block9: {
                    block8: {
                        if (a == null || a == null) break block6;
                        a = a.itemModelMesher.getItemModel(a);
                        if (!(a instanceof EntityPlayer)) break block7;
                        a = (EntityPlayer)a;
                        a = a.getItem();
                        a = null;
                        if (a != Items.fishing_rod || a.fishEntity == null) break block8;
                        v0 = a = new ModelResourceLocation("fishing_rod_cast", "inventory");
                        break block9;
                    }
                    if (a != Items.bow || a.getCurrentEquippedItem() == null) ** GOTO lbl23
                    a = a.getMaxStackSize() - a.getTotalArmorValue();
                    if (a >= 18) {
                        v0 = a = new ModelResourceLocation("bow_pulling_2", "inventory");
                    } else if (a > 13) {
                        v0 = a = new ModelResourceLocation("bow_pulling_1", "inventory");
                    } else {
                        if (a > 0) {
                            a = new ModelResourceLocation("bow_pulling_0", "inventory");
                        }
lbl23:
                        // 4 sources

                        v0 = a;
                    }
                }
                if (v0 != null) {
                    a = a.itemModelMesher.getModelManager().getModel(a);
                }
            }
            a.renderItemModelTransform(a, a, a);
        }
    }

    /*
     * WARNING - void declaration
     */
    public RenderItem(TextureManager textureManager, ModelManager modelManager) {
        RenderItem a;
        void a2;
        RenderItem renderItem = this;
        renderItem.field_175058_l = true;
        renderItem.textureManager = textureManager;
        renderItem.itemModelMesher = new ItemModelMesher((ModelManager)a2);
        a.registerItems();
    }

    /*
     * WARNING - void declaration
     */
    public void renderItemOverlayIntoGUI(FontRenderer a, ItemStack a2, int a3, int a4, String a5) {
        if (a2 != null) {
            if (a2.itemDamage != 1 || a5 != null) {
                String a6;
                String string = a6 = a5 == null ? String.valueOf(a2.itemDamage) : a5;
                if (a5 == null) {
                    if (a2.itemDamage < 1) {
                        a6 = (Object)((Object)EnumChatFormatting.RED) + String.valueOf(a2.itemDamage);
                    }
                }
                GlStateManager.disableAlpha();
                GlStateManager.enableColorMaterial();
                GlStateManager.<clinit>();
                FontRenderer fontRenderer = a;
                fontRenderer.drawStringWithShadow(a6, a3 + 19 - 2 - fontRenderer.getStringWidth(a6), a4 + 6 + 3, 0xFFFFFF);
                GlStateManager.enableColorLogic();
                GlStateManager.disableLighting();
            }
            if (a2.canEditBlocks()) {
                void a7;
                RenderItem a8;
                int a6 = (int)Math.round(13.0 - (double)a2.getMaxItemUseDuration() * 13.0 / (double)a2.getItemDamage());
                int a9 = (int)Math.round(255.0 - (double)a2.getMaxItemUseDuration() * 255.0 / (double)a2.getItemDamage());
                GlStateManager.disableAlpha();
                GlStateManager.enableColorMaterial();
                GlStateManager.enableRescaleNormal();
                GlStateManager.enableTexture2D();
                GlStateManager.<clinit>();
                WorldRenderer worldRenderer = Tessellator.getInstance().getWorldRenderer();
                RenderItem renderItem = a8;
                void v3 = a7;
                a8.func_181565_a((WorldRenderer)v3, a3 + 2, a4 + 13, 13, 2, 0, 0, 0, 255);
                renderItem.func_181565_a((WorldRenderer)v3, a3 + 2, a4 + 13, 12, 1, (255 - a9) / 4, 64, 0, 255);
                renderItem.func_181565_a(worldRenderer, a3 + 2, a4 + 13, a6, 1, 255 - a9, a9, 0, 255);
                GlStateManager.enableFog();
                GlStateManager.disableTexture2D();
                GlStateManager.disableNormalize();
                GlStateManager.enableColorLogic();
                GlStateManager.disableLighting();
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderItemIntoGUI(ItemStack a, int a2, int a3) {
        if (a != null && a.getItem() != null) {
            RenderItem a4;
            a4.zLevel += 50.0f;
            try {
                a4.renderItemAndEffectIntoGUI(a, a2, a3);
            }
            catch (Throwable a5) {
                void a6;
                CrashReport a7 = CrashReport.makeCrashReport(a5, "Rendering item");
                CrashReportCategory crashReportCategory = a7.makeCategory("Item being rendered");
                void v0 = a6;
                void v1 = a6;
                v1.addCrashSectionCallable("Item Type", new RenderItem$1(a4, a));
                v1.addCrashSectionCallable("Item Aux", new RenderItem$2(a4, a));
                v0.addCrashSectionCallable("Item NBT", new RenderItem$3(a4, a));
                v0.addCrashSectionCallable("Item Foil", new RenderItem$4(a4, a));
                throw new ReportedException(a7);
            }
            a4.zLevel -= 50.0f;
        }
    }

    /*
     * WARNING - void declaration
     */
    private void func_181565_a(WorldRenderer worldRenderer, int n, int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        void a9;
        void v0 = a9;
        void v1 = a8;
        void v2 = a9;
        v2.begin(7, DefaultVertexFormats.BLOCK);
        v2.pos((double)(a8 + false), (double)(a7 + false), 0.0).color((int)a6, (int)a5, (int)a4, (int)a3).noColor();
        a9.pos((double)(v1 + false), (double)(a7 + a2), 0.0).color((int)a6, (int)a5, (int)a4, (int)a3).noColor();
        v0.pos((double)(v1 + a), (double)(a7 + a2), 0.0).color((int)a6, (int)a5, (int)a4, (int)a3).noColor();
        v0.pos(n + a, (double)(a7 + false), 0.0).color((int)a6, (int)a5, (int)a4, (int)a3).noColor();
        Tessellator.getInstance().<clinit>();
    }

    private void preTransform(ItemStack a) {
        RenderItem a2;
        IBakedModel a3 = a2.itemModelMesher.getItemModel(a);
        if (a.getItem() != null) {
            if (!a3.isGui3d()) {
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
            }
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        }
    }

    private void renderModel(IBakedModel a, int a2) {
        RenderItem a3;
        a3.renderModel(a, a2, null);
    }

    private void renderModel(IBakedModel a, ItemStack a2) {
        RenderItem a3;
        a3.renderModel(a, -1, a2);
    }

    public void renderItemAndEffectIntoGUI(ItemStack a, int a2, int a3) {
        RenderItem a4;
        RenderItem renderItem = a4;
        IBakedModel a5 = renderItem.itemModelMesher.getItemModel(a);
        GlStateManager.disableRescaleNormal();
        renderItem.textureManager.deleteTexture(TextureMap.locationBlocksTexture);
        renderItem.textureManager.getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        GlStateManager.enableAlpha();
        GlStateManager.disableTexture2D();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableFog();
        GlStateManager.blendFunc(770, 771);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        renderItem.setupGuiTransform(a2, a3, a5.isGui3d());
        IBakedModel iBakedModel = a5;
        iBakedModel.getItemCameraTransforms().applyTransform(ItemCameraTransforms$TransformType.THIRD_PERSON);
        renderItem.renderItem(a, iBakedModel);
        GlStateManager.enableTexture2D();
        GlStateManager.enableCull();
        GlStateManager.disableAlpha();
        GlStateManager.pushMatrix();
        renderItem.textureManager.deleteTexture(TextureMap.locationBlocksTexture);
        renderItem.textureManager.getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
    }

    public void renderItemOverlays(FontRenderer a, ItemStack a2, int a3, int a4) {
        RenderItem a5;
        a5.renderItemOverlayIntoGUI(a, a2, a3, a4, null);
    }

    /*
     * WARNING - void declaration
     */
    private void renderQuad(WorldRenderer worldRenderer, BakedQuad bakedQuad, int n) {
        void a;
        void a2;
        void a3;
        void v0 = a3;
        v0.addVertexData(a2.getVertexData());
        v0.growBuffer((int)a);
        this.putQuadNormal((WorldRenderer)v0, (BakedQuad)a2);
    }

    private void renderEffect(IBakedModel a) {
        RenderItem a2;
        int a3 = -8372020;
        if (Class2798.enchantEffect.isEnabled()) {
            a3 = new Color(EnchantEffect.red.getFloatValue().intValue(), EnchantEffect.green.getFloatValue().intValue(), EnchantEffect.blue.getFloatValue().intValue()).getRGB();
        }
        GlStateManager.depthMask(false);
        GlStateManager.bindTexture(514);
        GlStateManager.disableAlpha();
        GlStateManager.blendFunc(768, 1);
        RenderItem renderItem = a2;
        IBakedModel iBakedModel = a;
        a2.textureManager.deleteTexture(RES_ITEM_GLINT);
        GlStateManager.matrixMode(5890);
        GlStateManager.disableRescaleNormal();
        GlStateManager.scale(8.0f, 8.0f, 8.0f);
        GlStateManager.translate((float)(Minecraft.getSystemTime() % 3000L) / 3000.0f / 8.0f, 0.0f, 0.0f);
        GlStateManager.clearColor(-50.0f, 0.0f, 0.0f, 1.0f);
        a2.renderModel(iBakedModel, a3);
        GlStateManager.pushMatrix();
        GlStateManager.disableRescaleNormal();
        GlStateManager.scale(8.0f, 8.0f, 8.0f);
        GlStateManager.translate(-((float)(Minecraft.getSystemTime() % 4873L) / 4873.0f / 8.0f), 0.0f, 0.0f);
        GlStateManager.clearColor(10.0f, 0.0f, 0.0f, 1.0f);
        renderItem.renderModel(iBakedModel, a3);
        GlStateManager.pushMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.blendFunc(770, 771);
        GlStateManager.enableColorLogic();
        GlStateManager.bindTexture(515);
        GlStateManager.depthMask(true);
        renderItem.textureManager.deleteTexture(TextureMap.locationBlocksTexture);
    }

    public void registerBlock(Block a, int a2, String a3) {
        RenderItem a4;
        a4.registerItem(Item.getItemFromBlock(a), a2, a3);
    }

    private void putQuadNormal(WorldRenderer a, BakedQuad a2) {
        Vec3i a3 = a2.getFace().getDirectionVec();
        a.putNormal(a3.getY(), a3.getX(), a3.getZ());
    }

    public void registerItem(Item a, int a2, String a3) {
        RenderItem a4;
        a4.itemModelMesher.register(a, a2, new ModelResourceLocation(a3, "inventory"));
    }

    private void renderModel(IBakedModel a, int a2, ItemStack a3) {
        RenderItem a4;
        int n;
        Tessellator a5 = Tessellator.getInstance();
        WorldRenderer a6 = a5.getWorldRenderer();
        a6.begin(7, DefaultVertexFormats.PARTICLE_POSITION_TEX_COLOR_LMAP);
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumFacing a7 = enumFacingArray[n];
            a4.renderQuads(a6, a.getFaceQuads(a7), a2, a3);
            n3 = ++n;
        }
        a4.renderQuads(a6, a.getGeneralQuads(), a2, a3);
        a5.<clinit>();
    }

    private boolean func_183005_a(ItemTransformVec3f a) {
        ItemTransformVec3f itemTransformVec3f;
        boolean bl;
        if (a.scale.x < 0.0f) {
            bl = true;
            itemTransformVec3f = a;
        } else {
            bl = false;
            itemTransformVec3f = a;
        }
        return bl ^ itemTransformVec3f.scale.y < 0.0f ^ a.scale.z < 0.0f;
    }

    public void renderItem(ItemStack a, ItemCameraTransforms$TransformType a2) {
        if (a != null) {
            RenderItem a3;
            RenderItem renderItem = a3;
            IBakedModel a4 = renderItem.itemModelMesher.getItemModel(a);
            renderItem.renderItemModelTransform(a, a4, a2);
        }
    }

    private void setupGuiTransform(int a, int a2, boolean a3) {
        RenderItem a4;
        GlStateManager.translate(a, a2, 100.0f + a4.zLevel);
        GlStateManager.translate(8.0f, 8.0f, 0.0f);
        GlStateManager.scale(1.0f, 1.0f, -1.0f);
        GlStateManager.scale(0.5f, 0.5f, 0.5f);
        if (a3) {
            GlStateManager.scale(40.0f, 40.0f, 40.0f);
            GlStateManager.clearColor(210.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.clearColor(-135.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.enableColorLogic();
            return;
        }
        GlStateManager.scale(64.0f, 64.0f, 64.0f);
        GlStateManager.clearColor(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.disableAlpha();
    }

    /*
     * WARNING - void declaration
     */
    public void renderItemModelTransform(ItemStack itemStack, IBakedModel iBakedModel, ItemCameraTransforms$TransformType itemCameraTransforms$TransformType) {
        void a;
        void a2;
        void a3;
        void a4;
        RenderItem a5;
        RenderItem renderItem = a5;
        RenderItem renderItem2 = a5;
        renderItem2.textureManager.deleteTexture(TextureMap.locationBlocksTexture);
        renderItem2.textureManager.getTexture(TextureMap.locationBlocksTexture).setBlurMipmap(false, false);
        renderItem.preTransform((ItemStack)a4);
        GlStateManager.enableAlpha();
        GlStateManager.alphaFunc(516, 0.1f);
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.disableRescaleNormal();
        ItemCameraTransforms itemCameraTransforms = iBakedModel.getItemCameraTransforms();
        void v2 = a3;
        v2.applyTransform((ItemCameraTransforms$TransformType)a2);
        if (renderItem.func_183005_a(v2.getTransform((ItemCameraTransforms$TransformType)a2))) {
            GlStateManager.callList(1028);
        }
        RenderItem renderItem3 = a5;
        renderItem3.renderItem((ItemStack)a4, (IBakedModel)a);
        GlStateManager.callList(1029);
        GlStateManager.pushMatrix();
        GlStateManager.enableCull();
        GlStateManager.<clinit>();
        renderItem3.textureManager.deleteTexture(TextureMap.locationBlocksTexture);
        a5.textureManager.getTexture(TextureMap.locationBlocksTexture).restoreLastBlurMipmap();
    }

    public void renderItem(ItemStack a, IBakedModel a2) {
        if (a != null) {
            GlStateManager.disableRescaleNormal();
            GlStateManager.scale(0.5f, 0.5f, 0.5f);
            if (a2.isBuiltInRenderer()) {
                GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
                GlStateManager.translate(-0.5f, -0.5f, -0.5f);
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.enableAlpha();
                TileEntityItemStackRenderer.instance.renderByItem(a);
            } else {
                RenderItem a3;
                GlStateManager.translate(-0.5f, -0.5f, -0.5f);
                ItemStack itemStack = a;
                a3.renderModel(a2, itemStack);
                if (itemStack.isOnItemFrame()) {
                    a3.renderEffect(a2);
                }
            }
            GlStateManager.pushMatrix();
        }
    }
}

