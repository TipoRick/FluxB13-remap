/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Charsets
 *  com.google.common.base.Joiner
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Queues
 *  com.google.common.collect.Sets
 *  org.apache.commons.io.IOUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.resources.model;

import com.google.common.base.Charsets;
import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.renderer.BlockModelShapes;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemModelGenerator;
import net.minecraft.client.renderer.block.model.ModelBlock;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variant;
import net.minecraft.client.renderer.block.model.ModelBlockDefinition$Variants;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.model.BuiltInModel;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelBakery$1;
import net.minecraft.client.resources.model.ModelBakery$2;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel$Builder;
import net.minecraft.client.resources.model.WeightedBakedModel$Builder;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.IRegistry;
import net.minecraft.util.RegistrySimple;
import net.minecraft.util.ResourceLocation;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.misc.Class1238;

public class ModelBakery {
    private Map BUILT_IN_MODELS;
    private static final ModelBlock MODEL_GENERATED;
    private final IResourceManager resourceManager;
    private final Map sprites;
    private static final ModelBlock MODEL_COMPASS;
    private static final ModelBlock MODEL_CLOCK;
    private Map models;
    private final Map variants;
    private static final Set LOCATIONS_BUILTIN_TEXTURES;
    private final Map itemLocations;
    private final BlockModelShapes blockModelShapes;
    private static final Joiner JOINER;
    private final ItemModelGenerator itemModelGenerator;
    private final Map blockDefinitions;
    private final FaceBakery faceBakery;
    private RegistrySimple bakedRegistry;
    private static final ModelBlock MODEL_ENTITY;
    private static final Logger LOGGER;
    public static final ModelResourceLocation MODEL_MISSING;
    private static final Map variantNames;
    private final TextureMap textureMap;

    private void loadVariantItemModels() {
        Object a;
        ModelBakery a2;
        for (ModelResourceLocation modelResourceLocation : a2.blockDefinitions.keySet()) {
            a = new WeightedBakedModel$Builder();
            int a4 = 0;
            for (ModelBlockDefinition$Variant a5 : ((ModelBlockDefinition$Variants)a2.blockDefinitions.get(modelResourceLocation)).getVariants()) {
                ModelBlock a6 = (ModelBlock)a2.sprites.get(a5.getModelLocation());
                if (a6 != null && a6.isResolved()) {
                    ++a4;
                    ((WeightedBakedModel$Builder)a).add(a2.bakeModel(a6, a5.getRotation(), a5.isUvLocked()), a5.hashCode());
                    continue;
                }
                LOGGER.warn(new StringBuilder().insert(0, "Missing model for: ").append(modelResourceLocation).toString());
            }
            if (a4 == 0) {
                LOGGER.warn(new StringBuilder().insert(0, "No weighted models for: ").append(modelResourceLocation).toString());
                continue;
            }
            if (a4 == 1) {
                a2.bakedRegistry.putObject(modelResourceLocation, ((WeightedBakedModel$Builder)a).first());
                continue;
            }
            a2.bakedRegistry.putObject(modelResourceLocation, ((WeightedBakedModel$Builder)a).build());
        }
        for (Map.Entry entry : a2.models.entrySet()) {
            a = (ResourceLocation)entry.getValue();
            ModelResourceLocation a7 = new ModelResourceLocation((String)entry.getKey(), "inventory");
            ModelBlock a8 = (ModelBlock)a2.sprites.get(a);
            if (a8 != null && a8.isResolved()) {
                ModelBakery modelBakery = a2;
                if (a2.isCustomRenderer(a8)) {
                    modelBakery.bakedRegistry.putObject(a7, new BuiltInModel(a8.func_181682_g()));
                    continue;
                }
                modelBakery.bakedRegistry.putObject(a7, a2.bakeModel(a8, ModelRotation.X90_Y0, false));
                continue;
            }
            LOGGER.warn(new StringBuilder().insert(0, "Missing model for: ").append(a).toString());
        }
    }

    /*
     * WARNING - void declaration
     */
    public ModelBakery(IResourceManager iResourceManager, TextureMap textureMap, BlockModelShapes blockModelShapes) {
        void a;
        void a2;
        RegistrySimple registrySimple;
        ModelBakery a3;
        ModelBakery modelBakery = a3;
        ModelBakery modelBakery2 = a3;
        a3.variants = Maps.newHashMap();
        a3.sprites = Maps.newLinkedHashMap();
        a3.blockDefinitions = Maps.newLinkedHashMap();
        ModelBakery modelBakery3 = a3;
        a3.faceBakery = new FaceBakery();
        ModelBakery modelBakery4 = a3;
        a3.itemModelGenerator = new ItemModelGenerator();
        ModelBakery modelBakery5 = a3;
        registrySimple.<clinit>();
        a3.bakedRegistry = registrySimple;
        a3.models = Maps.newLinkedHashMap();
        modelBakery2.itemLocations = Maps.newHashMap();
        modelBakery2.BUILT_IN_MODELS = Maps.newIdentityHashMap();
        modelBakery2.resourceManager = a2;
        modelBakery.textureMap = a;
        modelBakery.blockModelShapes = blockModelShapes;
    }

    private void loadVariantModels() {
        ResourceLocation a;
        ModelBlock a2;
        ModelBakery a3;
        ArrayDeque a4 = Queues.newArrayDeque();
        HashSet a5 = Sets.newHashSet();
        for (ResourceLocation resourceLocation : a3.sprites.keySet()) {
            a5.add(a2);
            a = ((ModelBlock)a3.sprites.get(a2)).getParentLocation();
            if (a == null) continue;
            a4.add(a);
        }
        ArrayDeque arrayDeque = a4;
        while (!arrayDeque.isEmpty()) {
            ResourceLocation a6;
            block6: {
                a6 = (ResourceLocation)a4.pop();
                if (a3.sprites.get(a6) == null) break block6;
                arrayDeque = a4;
                continue;
            }
            try {
                ModelBakery modelBakery = a3;
                a2 = modelBakery.loadModel(a6);
                modelBakery.sprites.put(a6, a2);
                a = a2.getParentLocation();
                if (a != null && !a5.contains(a)) {
                    a4.add(a);
                }
            }
            catch (Exception a7) {
                LOGGER.warn(new StringBuilder().insert(0, "In parent chain: ").append(JOINER.join((Iterable)a3.getParentPath(a6))).append("; unable to load model: '").append(a6).append("'").toString(), (Throwable)a7);
            }
            a5.add(a6);
            arrayDeque = a4;
        }
    }

    public static void loadItemModels() {
        Object[] objectArray = new ResourceLocation[18];
        objectArray[0] = new ResourceLocation("blocks/water_flow");
        objectArray[1] = new ResourceLocation("blocks/water_still");
        objectArray[2] = new ResourceLocation("blocks/lava_flow");
        objectArray[3] = new ResourceLocation("blocks/lava_still");
        objectArray[4] = new ResourceLocation("blocks/destroy_stage_0");
        objectArray[5] = new ResourceLocation("blocks/destroy_stage_1");
        objectArray[6] = new ResourceLocation("blocks/destroy_stage_2");
        objectArray[7] = new ResourceLocation("blocks/destroy_stage_3");
        objectArray[8] = new ResourceLocation("blocks/destroy_stage_4");
        objectArray[9] = new ResourceLocation("blocks/destroy_stage_5");
        objectArray[10] = new ResourceLocation("blocks/destroy_stage_6");
        objectArray[11] = new ResourceLocation("blocks/destroy_stage_7");
        objectArray[12] = new ResourceLocation("blocks/destroy_stage_8");
        objectArray[13] = new ResourceLocation("blocks/destroy_stage_9");
        objectArray[14] = new ResourceLocation("items/empty_armor_slot_helmet");
        objectArray[15] = new ResourceLocation("items/empty_armor_slot_chestplate");
        objectArray[16] = new ResourceLocation("items/empty_armor_slot_leggings");
        objectArray[17] = new ResourceLocation("items/empty_armor_slot_boots");
        LOCATIONS_BUILTIN_TEXTURES = Sets.newHashSet((Object[])objectArray);
        LOGGER = LogManager.getLogger();
        MODEL_MISSING = new ModelResourceLocation("builtin/missing", "missing");
        variantNames = Maps.newHashMap();
        JOINER = Joiner.on((String)" -> ");
        MODEL_ENTITY = ModelBlock.deserialize("{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}");
        MODEL_CLOCK = ModelBlock.deserialize("{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}");
        MODEL_GENERATED = ModelBlock.deserialize("{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}");
        MODEL_COMPASS = ModelBlock.deserialize("{\"elements\":[{  \"from\": [0, 0, 0],   \"to\": [16, 16, 16],   \"faces\": {       \"down\": {\"uv\": [0, 0, 16, 16], \"texture\":\"\"}   }}]}");
        variantNames.put("missing", "{ \"textures\": {   \"particle\": \"missingno\",   \"missingno\": \"missingno\"}, \"elements\": [ {     \"from\": [ 0, 0, 0 ],     \"to\": [ 16, 16, 16 ],     \"faces\": {         \"down\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"down\", \"texture\": \"#missingno\" },         \"up\":    { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"up\", \"texture\": \"#missingno\" },         \"north\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"north\", \"texture\": \"#missingno\" },         \"south\": { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"south\", \"texture\": \"#missingno\" },         \"west\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"west\", \"texture\": \"#missingno\" },         \"east\":  { \"uv\": [ 0, 0, 16, 16 ], \"cullface\": \"east\", \"texture\": \"#missingno\" }    }}]}");
        ModelBakery.MODEL_ENTITY.name = "generation marker";
        ModelBakery.MODEL_CLOCK.name = "compass generation marker";
        ModelBakery.MODEL_GENERATED.name = "class generation marker";
        ModelBakery.MODEL_COMPASS.name = "block entity marker";
    }

    private void registerVariantNames() {
        Iterator iterator;
        ModelBakery a;
        ModelBakery modelBakery = a;
        modelBakery.loadVariantModels();
        Iterator iterator2 = iterator = modelBakery.sprites.values().iterator();
        while (iterator2.hasNext()) {
            ((ModelBlock)iterator.next()).checkModelHierarchy(a.sprites);
            iterator2 = iterator;
        }
        ModelBlock.getParentFromMap(a.sprites);
    }

    /*
     * WARNING - void declaration
     */
    private Set getVariantsTextureLocations() {
        void a;
        ModelBakery a2;
        HashSet a3 = Sets.newHashSet();
        ArrayList arrayList = Lists.newArrayList(a2.blockDefinitions.keySet());
        void v0 = a;
        Collections.sort(v0, new ModelBakery$1(a2));
        for (ModelResourceLocation a4 : v0) {
            for (ModelBlockDefinition$Variant a5 : ((ModelBlockDefinition$Variants)a2.blockDefinitions.get(a4)).getVariants()) {
                ModelBlock a6 = (ModelBlock)a2.sprites.get(a5.getModelLocation());
                if (a6 == null) {
                    LOGGER.warn(new StringBuilder().insert(0, "Missing model for: ").append(a4).toString());
                    continue;
                }
                a3.addAll(a2.getTextureLocations(a6));
            }
        }
        HashSet hashSet = a3;
        hashSet.addAll(LOCATIONS_BUILTIN_TEXTURES);
        return hashSet;
    }

    private List getVariantNames(Item a) {
        ModelBakery a2;
        List<String> a3 = (List<String>)a2.BUILT_IN_MODELS.get(a);
        if (a3 == null) {
            a3 = Collections.singletonList(((ResourceLocation)Item.itemRegistry.getNameForObject(a)).getResourcePath());
        }
        return a3;
    }

    private BakedQuad makeBakedQuad(BlockPart a, BlockPartFace a2, TextureAtlasSprite a3, EnumFacing a4, ModelRotation a5, boolean a6) {
        ModelBakery a7;
        BlockPart blockPart = a;
        return a7.faceBakery.makeBakedQuad(blockPart.positionTo, blockPart.positionFrom, a2, a3, a4, a5, a.partRotation, a6, a.shade);
    }

    private void loadVariants(Collection a) {
        for (ModelResourceLocation a2 : a) {
            ModelBakery a3;
            ModelBlockDefinition a4 = a3.getModelBlockDefinition(a2);
            try {
                a3.registerVariant(a4, a2);
            }
            catch (Exception a5) {
                try {
                    LOGGER.warn(new StringBuilder().insert(0, "Unable to load variant: ").append(a2.getVariant()).append(" from ").append(a2).toString());
                }
                catch (Exception a6) {
                    LOGGER.warn(new StringBuilder().insert(0, "Unable to load definition ").append(a2).toString(), (Throwable)a6);
                }
            }
        }
    }

    private void bakeBlockModels() {
        ModelBakery a;
        for (ModelResourceLocation a2 : a.blockDefinitions.keySet()) {
            Iterator iterator = ((ModelBlockDefinition$Variants)a.blockDefinitions.get(a2)).getVariants().iterator();
            while (iterator.hasNext()) {
                ResourceLocation a3 = ((ModelBlockDefinition$Variant)iterator.next()).getModelLocation();
                if (a.sprites.get(a3) != null) continue;
                try {
                    ModelBakery modelBakery = a;
                    ModelBlock a4 = modelBakery.loadModel(a3);
                    modelBakery.sprites.put(a3, a4);
                }
                catch (Exception a5) {
                    LOGGER.warn(new StringBuilder().insert(0, "Unable to load block model: '").append(a3).append("' for variant: '").append(a2).append("'").toString(), (Throwable)a5);
                }
            }
        }
    }

    private boolean hasItemModel(ModelBlock a) {
        if (a == null) {
            return false;
        }
        ModelBlock a2 = a.getRootModel();
        if (a2 == MODEL_ENTITY || a2 == MODEL_CLOCK || a2 == MODEL_GENERATED) {
            return true;
        }
        return false;
    }

    public static Map access$000(ModelBakery a) {
        return a.variants;
    }

    private ResourceLocation getBlockStateLocation(ResourceLocation a) {
        ModelBakery a2;
        for (Map.Entry a3 : a2.sprites.entrySet()) {
            ModelBlock a4 = (ModelBlock)a3.getValue();
            if (a4 == null || !a.equals(a4.getParentLocation())) continue;
            return (ResourceLocation)a3.getKey();
        }
        return null;
    }

    private boolean isCustomRenderer(ModelBlock a) {
        if (a == null) {
            return false;
        }
        if (a.getRootModel() == MODEL_COMPASS) {
            return true;
        }
        return false;
    }

    private void loadModelsCheck() {
        ModelBakery a;
        Object[] objectArray = new String[7];
        objectArray[0] = "stone";
        objectArray[1] = "granite";
        objectArray[2] = "granite_smooth";
        objectArray[3] = "diorite";
        objectArray[4] = "diorite_smooth";
        objectArray[5] = "andesite";
        objectArray[6] = "andesite_smooth";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.torch), Lists.newArrayList((Object[])objectArray));
        Object[] objectArray2 = new String[3];
        objectArray2[0] = "dirt";
        objectArray2[1] = "coarse_dirt";
        objectArray2[2] = "podzol";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.hardened_clay), Lists.newArrayList((Object[])objectArray2));
        Object[] objectArray3 = new String[6];
        objectArray3[0] = "oak_planks";
        objectArray3[1] = "spruce_planks";
        objectArray3[2] = "birch_planks";
        objectArray3[3] = "jungle_planks";
        objectArray3[4] = "acacia_planks";
        objectArray3[5] = "dark_oak_planks";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.dark_oak_fence), Lists.newArrayList((Object[])objectArray3));
        Object[] objectArray4 = new String[6];
        objectArray4[0] = "oak_sapling";
        objectArray4[1] = "spruce_sapling";
        objectArray4[2] = "birch_sapling";
        objectArray4[3] = "jungle_sapling";
        objectArray4[4] = "acacia_sapling";
        objectArray4[5] = "dark_oak_sapling";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.wheat), Lists.newArrayList((Object[])objectArray4));
        Object[] objectArray5 = new String[2];
        objectArray5[0] = "sand";
        objectArray5[1] = "red_sand";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.sand), Lists.newArrayList((Object[])objectArray5));
        Object[] objectArray6 = new String[4];
        objectArray6[0] = "oak_log";
        objectArray6[1] = "spruce_log";
        objectArray6[2] = "birch_log";
        objectArray6[3] = "jungle_log";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.mossy_cobblestone), Lists.newArrayList((Object[])objectArray6));
        Object[] objectArray7 = new String[4];
        objectArray7[0] = "oak_leaves";
        objectArray7[1] = "spruce_leaves";
        objectArray7[2] = "birch_leaves";
        objectArray7[3] = "jungle_leaves";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.leaves2), Lists.newArrayList((Object[])objectArray7));
        Object[] objectArray8 = new String[2];
        objectArray8[0] = "sponge";
        objectArray8[1] = "sponge_wet";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.red_mushroom_block), Lists.newArrayList((Object[])objectArray8));
        Object[] objectArray9 = new String[3];
        objectArray9[0] = "sandstone";
        objectArray9[1] = "chiseled_sandstone";
        objectArray9[2] = "smooth_sandstone";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.gold_block), Lists.newArrayList((Object[])objectArray9));
        Object[] objectArray10 = new String[3];
        objectArray10[0] = "red_sandstone";
        objectArray10[1] = "chiseled_red_sandstone";
        objectArray10[2] = "smooth_red_sandstone";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.trapdoor), Lists.newArrayList((Object[])objectArray10));
        Object[] objectArray11 = new String[3];
        objectArray11[0] = "dead_bush";
        objectArray11[1] = "tall_grass";
        objectArray11[2] = "fern";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.tallgrass), Lists.newArrayList((Object[])objectArray11));
        Object[] objectArray12 = new String[1];
        objectArray12[0] = "dead_bush";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.deadbush), Lists.newArrayList((Object[])objectArray12));
        Object[] objectArray13 = new String[16];
        objectArray13[0] = "black_wool";
        objectArray13[1] = "red_wool";
        objectArray13[2] = "green_wool";
        objectArray13[3] = "brown_wool";
        objectArray13[4] = "blue_wool";
        objectArray13[5] = "purple_wool";
        objectArray13[6] = "cyan_wool";
        objectArray13[7] = "silver_wool";
        objectArray13[8] = "gray_wool";
        objectArray13[9] = "pink_wool";
        objectArray13[10] = "lime_wool";
        objectArray13[11] = "yellow_wool";
        objectArray13[12] = "light_blue_wool";
        objectArray13[13] = "magenta_wool";
        objectArray13[14] = "orange_wool";
        objectArray13[15] = "white_wool";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.wall_sign), Lists.newArrayList((Object[])objectArray13));
        Object[] objectArray14 = new String[1];
        objectArray14[0] = "dandelion";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.yellow_flower), Lists.newArrayList((Object[])objectArray14));
        Object[] objectArray15 = new String[9];
        objectArray15[0] = "poppy";
        objectArray15[1] = "blue_orchid";
        objectArray15[2] = "allium";
        objectArray15[3] = "houstonia";
        objectArray15[4] = "red_tulip";
        objectArray15[5] = "orange_tulip";
        objectArray15[6] = "white_tulip";
        objectArray15[7] = "pink_tulip";
        objectArray15[8] = "oxeye_daisy";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.red_flower), Lists.newArrayList((Object[])objectArray15));
        Object[] objectArray16 = new String[7];
        objectArray16[0] = "stone_slab";
        objectArray16[1] = "sandstone_slab";
        objectArray16[2] = "cobblestone_slab";
        objectArray16[3] = "brick_slab";
        objectArray16[4] = "stone_brick_slab";
        objectArray16[5] = "nether_brick_slab";
        objectArray16[6] = "quartz_slab";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.double_wooden_slab), Lists.newArrayList((Object[])objectArray16));
        Object[] objectArray17 = new String[1];
        objectArray17[0] = "red_sandstone_slab";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.stone_slab2), Lists.newArrayList((Object[])objectArray17));
        Object[] objectArray18 = new String[16];
        objectArray18[0] = "black_stained_glass";
        objectArray18[1] = "red_stained_glass";
        objectArray18[2] = "green_stained_glass";
        objectArray18[3] = "brown_stained_glass";
        objectArray18[4] = "blue_stained_glass";
        objectArray18[5] = "purple_stained_glass";
        objectArray18[6] = "cyan_stained_glass";
        objectArray18[7] = "silver_stained_glass";
        objectArray18[8] = "gray_stained_glass";
        objectArray18[9] = "pink_stained_glass";
        objectArray18[10] = "lime_stained_glass";
        objectArray18[11] = "yellow_stained_glass";
        objectArray18[12] = "light_blue_stained_glass";
        objectArray18[13] = "magenta_stained_glass";
        objectArray18[14] = "orange_stained_glass";
        objectArray18[15] = "white_stained_glass";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.stained_glass), Lists.newArrayList((Object[])objectArray18));
        Object[] objectArray19 = new String[6];
        objectArray19[0] = "stone_monster_egg";
        objectArray19[1] = "cobblestone_monster_egg";
        objectArray19[2] = "stone_brick_monster_egg";
        objectArray19[3] = "mossy_brick_monster_egg";
        objectArray19[4] = "cracked_brick_monster_egg";
        objectArray19[5] = "chiseled_brick_monster_egg";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.sandstone_stairs), Lists.newArrayList((Object[])objectArray19));
        Object[] objectArray20 = new String[4];
        objectArray20[0] = "stonebrick";
        objectArray20[1] = "mossy_stonebrick";
        objectArray20[2] = "cracked_stonebrick";
        objectArray20[3] = "chiseled_stonebrick";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.lit_redstone_lamp), Lists.newArrayList((Object[])objectArray20));
        Object[] objectArray21 = new String[6];
        objectArray21[0] = "oak_slab";
        objectArray21[1] = "spruce_slab";
        objectArray21[2] = "birch_slab";
        objectArray21[3] = "jungle_slab";
        objectArray21[4] = "acacia_slab";
        objectArray21[5] = "dark_oak_slab";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.wooden_slab), Lists.newArrayList((Object[])objectArray21));
        Object[] objectArray22 = new String[2];
        objectArray22[0] = "cobblestone_wall";
        objectArray22[1] = "mossy_cobblestone_wall";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.stone), Lists.newArrayList((Object[])objectArray22));
        Object[] objectArray23 = new String[3];
        objectArray23[0] = "anvil_intact";
        objectArray23[1] = "anvil_slightly_damaged";
        objectArray23[2] = "anvil_very_damaged";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.lever), Lists.newArrayList((Object[])objectArray23));
        Object[] objectArray24 = new String[3];
        objectArray24[0] = "quartz_block";
        objectArray24[1] = "chiseled_quartz_block";
        objectArray24[2] = "quartz_column";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.redstone_block), Lists.newArrayList((Object[])objectArray24));
        Object[] objectArray25 = new String[16];
        objectArray25[0] = "black_stained_hardened_clay";
        objectArray25[1] = "red_stained_hardened_clay";
        objectArray25[2] = "green_stained_hardened_clay";
        objectArray25[3] = "brown_stained_hardened_clay";
        objectArray25[4] = "blue_stained_hardened_clay";
        objectArray25[5] = "purple_stained_hardened_clay";
        objectArray25[6] = "cyan_stained_hardened_clay";
        objectArray25[7] = "silver_stained_hardened_clay";
        objectArray25[8] = "gray_stained_hardened_clay";
        objectArray25[9] = "pink_stained_hardened_clay";
        objectArray25[10] = "lime_stained_hardened_clay";
        objectArray25[11] = "yellow_stained_hardened_clay";
        objectArray25[12] = "light_blue_stained_hardened_clay";
        objectArray25[13] = "magenta_stained_hardened_clay";
        objectArray25[14] = "orange_stained_hardened_clay";
        objectArray25[15] = "white_stained_hardened_clay";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.end_portal_frame), Lists.newArrayList((Object[])objectArray25));
        Object[] objectArray26 = new String[16];
        objectArray26[0] = "black_stained_glass_pane";
        objectArray26[1] = "red_stained_glass_pane";
        objectArray26[2] = "green_stained_glass_pane";
        objectArray26[3] = "brown_stained_glass_pane";
        objectArray26[4] = "blue_stained_glass_pane";
        objectArray26[5] = "purple_stained_glass_pane";
        objectArray26[6] = "cyan_stained_glass_pane";
        objectArray26[7] = "silver_stained_glass_pane";
        objectArray26[8] = "gray_stained_glass_pane";
        objectArray26[9] = "pink_stained_glass_pane";
        objectArray26[10] = "lime_stained_glass_pane";
        objectArray26[11] = "yellow_stained_glass_pane";
        objectArray26[12] = "light_blue_stained_glass_pane";
        objectArray26[13] = "magenta_stained_glass_pane";
        objectArray26[14] = "orange_stained_glass_pane";
        objectArray26[15] = "white_stained_glass_pane";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.stained_glass_pane), Lists.newArrayList((Object[])objectArray26));
        Object[] objectArray27 = new String[2];
        objectArray27[0] = "acacia_leaves";
        objectArray27[1] = "dark_oak_leaves";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.leaves), Lists.newArrayList((Object[])objectArray27));
        Object[] objectArray28 = new String[2];
        objectArray28[0] = "acacia_log";
        objectArray28[1] = "dark_oak_log";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.spruce_fence_gate), Lists.newArrayList((Object[])objectArray28));
        Object[] objectArray29 = new String[3];
        objectArray29[0] = "prismarine";
        objectArray29[1] = "prismarine_bricks";
        objectArray29[2] = "dark_prismarine";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.command_block), Lists.newArrayList((Object[])objectArray29));
        Object[] objectArray30 = new String[16];
        objectArray30[0] = "black_carpet";
        objectArray30[1] = "red_carpet";
        objectArray30[2] = "green_carpet";
        objectArray30[3] = "brown_carpet";
        objectArray30[4] = "blue_carpet";
        objectArray30[5] = "purple_carpet";
        objectArray30[6] = "cyan_carpet";
        objectArray30[7] = "silver_carpet";
        objectArray30[8] = "gray_carpet";
        objectArray30[9] = "pink_carpet";
        objectArray30[10] = "lime_carpet";
        objectArray30[11] = "yellow_carpet";
        objectArray30[12] = "light_blue_carpet";
        objectArray30[13] = "magenta_carpet";
        objectArray30[14] = "orange_carpet";
        objectArray30[15] = "white_carpet";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.anvil), Lists.newArrayList((Object[])objectArray30));
        Object[] objectArray31 = new String[6];
        objectArray31[0] = "sunflower";
        objectArray31[1] = "syringa";
        objectArray31[2] = "double_grass";
        objectArray31[3] = "double_fern";
        objectArray31[4] = "double_rose";
        objectArray31[5] = "paeonia";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.double_plant), Lists.newArrayList((Object[])objectArray31));
        Object[] objectArray32 = new String[4];
        objectArray32[0] = "bow";
        objectArray32[1] = "bow_pulling_0";
        objectArray32[2] = "bow_pulling_1";
        objectArray32[3] = "bow_pulling_2";
        a.BUILT_IN_MODELS.put(Items.bow, Lists.newArrayList((Object[])objectArray32));
        Object[] objectArray33 = new String[2];
        objectArray33[0] = "coal";
        objectArray33[1] = "charcoal";
        a.BUILT_IN_MODELS.put(Items.slime_ball, Lists.newArrayList((Object[])objectArray33));
        Object[] objectArray34 = new String[2];
        objectArray34[0] = "fishing_rod";
        objectArray34[1] = "fishing_rod_cast";
        a.BUILT_IN_MODELS.put(Items.fishing_rod, Lists.newArrayList((Object[])objectArray34));
        Object[] objectArray35 = new String[4];
        objectArray35[0] = "cod";
        objectArray35[1] = "salmon";
        objectArray35[2] = "clownfish";
        objectArray35[3] = "pufferfish";
        a.BUILT_IN_MODELS.put(Items.brick, Lists.newArrayList((Object[])objectArray35));
        Object[] objectArray36 = new String[2];
        objectArray36[0] = "cooked_cod";
        objectArray36[1] = "cooked_salmon";
        a.BUILT_IN_MODELS.put(Items.snowball, Lists.newArrayList((Object[])objectArray36));
        Object[] objectArray37 = new String[16];
        objectArray37[0] = "dye_black";
        objectArray37[1] = "dye_red";
        objectArray37[2] = "dye_green";
        objectArray37[3] = "dye_brown";
        objectArray37[4] = "dye_blue";
        objectArray37[5] = "dye_purple";
        objectArray37[6] = "dye_cyan";
        objectArray37[7] = "dye_silver";
        objectArray37[8] = "dye_gray";
        objectArray37[9] = "dye_pink";
        objectArray37[10] = "dye_lime";
        objectArray37[11] = "dye_yellow";
        objectArray37[12] = "dye_light_blue";
        objectArray37[13] = "dye_magenta";
        objectArray37[14] = "dye_orange";
        objectArray37[15] = "dye_white";
        a.BUILT_IN_MODELS.put(Items.flint_and_steel, Lists.newArrayList((Object[])objectArray37));
        Object[] objectArray38 = new String[2];
        objectArray38[0] = "bottle_drinkable";
        objectArray38[1] = "bottle_splash";
        a.BUILT_IN_MODELS.put(Items.potionitem, Lists.newArrayList((Object[])objectArray38));
        Object[] objectArray39 = new String[5];
        objectArray39[0] = "skull_skeleton";
        objectArray39[1] = "skull_wither";
        objectArray39[2] = "skull_zombie";
        objectArray39[3] = "skull_char";
        objectArray39[4] = "skull_creeper";
        a.BUILT_IN_MODELS.put(Items.record_strad, Lists.newArrayList((Object[])objectArray39));
        Object[] objectArray40 = new String[1];
        objectArray40[0] = "oak_fence_gate";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.acacia_fence), Lists.newArrayList((Object[])objectArray40));
        Object[] objectArray41 = new String[1];
        objectArray41[0] = "oak_fence";
        a.BUILT_IN_MODELS.put(Item.getItemFromBlock(Blocks.nether_brick), Lists.newArrayList((Object[])objectArray41));
        Object[] objectArray42 = new String[1];
        objectArray42[0] = "oak_door";
        a.BUILT_IN_MODELS.put(Items.stone_pickaxe, Lists.newArrayList((Object[])objectArray42));
    }

    public IRegistry setupModelRegistry() {
        ModelBakery a;
        ModelBakery modelBakery = a;
        modelBakery.<clinit>();
        modelBakery.registerVariantNames();
        modelBakery.loadModels();
        modelBakery.loadSprites();
        modelBakery.loadVariantItemModels();
        return modelBakery.bakedRegistry;
    }

    private ModelBlock makeItemModel(ModelBlock a) {
        ModelBakery a2;
        ModelBakery modelBakery = a2;
        return modelBakery.itemModelGenerator.makeItemModel(modelBakery.textureMap, a);
    }

    /*
     * WARNING - void declaration
     */
    private void loadModels() {
        void a;
        ModelBakery a2;
        Set a3 = a2.getVariantsTextureLocations();
        a3.addAll(a2.getItemsTextureLocations());
        a3.remove(TextureMap.LOCATION_MISSING_TEXTURE);
        ModelBakery$2 modelBakery$2 = new ModelBakery$2(a2, a3);
        ModelBakery modelBakery = a2;
        a2.textureMap.method1978(modelBakery.resourceManager, (Class1238)a);
        modelBakery.variants.put(new ResourceLocation("missingno"), a2.textureMap.getMissingSprite());
    }

    private List getParentPath(ResourceLocation a) {
        ModelBakery a2;
        Object[] objectArray = new ResourceLocation[1];
        objectArray[0] = a;
        ArrayList a3 = Lists.newArrayList((Object[])objectArray);
        ResourceLocation a4 = a;
        ModelBakery modelBakery = a2;
        while ((a4 = modelBakery.getBlockStateLocation(a4)) != null) {
            modelBakery = a2;
            a3.add(0, a4);
        }
        return a3;
    }

    private void loadSprites() {
        ModelBakery a;
        for (Object a2 : a.models.values()) {
            ModelBlock a3 = (ModelBlock)a.sprites.get(a2);
            if (a.hasItemModel(a3)) {
                ModelBlock a4 = a.makeItemModel(a3);
                if (a4 != null) {
                    a4.name = ((ResourceLocation)a2).getResourcePath();
                }
                a.sprites.put(a2, a4);
                continue;
            }
            if (!a.isCustomRenderer(a3)) continue;
            a.sprites.put(a2, a3);
        }
        for (Object a2 : a.variants.values()) {
            if (((TextureAtlasSprite)a2).hasAnimationMetadata()) continue;
            ((TextureAtlasSprite)a2).updateAnimation();
        }
    }

    private ResourceLocation getItemLocation(String a) {
        ResourceLocation a2 = new ResourceLocation(a);
        return new ResourceLocation(a2.toString(), new StringBuilder().insert(0, "item/").append(a2.getResourceDomain()).toString());
    }

    private IBakedModel bakeModel(ModelBlock a, ModelRotation a2, boolean a3) {
        ModelBakery a4;
        TextureAtlasSprite a5 = (TextureAtlasSprite)a4.variants.get(new ResourceLocation(a.resolveTextureName("particle")));
        SimpleBakedModel$Builder a6 = new SimpleBakedModel$Builder(a).setTexture(a5);
        for (BlockPart a7 : a.getElements()) {
            for (EnumFacing a8 : a7.mapFaces.keySet()) {
                BlockPartFace a9 = (BlockPartFace)a7.mapFaces.get(a8);
                TextureAtlasSprite a10 = (TextureAtlasSprite)a4.variants.get(new ResourceLocation(a.resolveTextureName(a9.texture)));
                if (a9.cullFace == null) {
                    a6.addGeneralQuad(a4.makeBakedQuad(a7, a9, a10, a8, a2, a3));
                    continue;
                }
                a6.addFaceQuad(a2.rotateFace(a9.cullFace), a4.makeBakedQuad(a7, a9, a10, a8, a2, a3));
            }
        }
        return a6.makeBakedModel();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private ModelBlock loadModel(ResourceLocation a) throws IOException {
        block8: {
            a = a.getResourceDomain();
            if ("builtin/generated".equals(a)) {
                return ModelBakery.MODEL_ENTITY;
            }
            if ("builtin/compass".equals(a)) {
                return ModelBakery.MODEL_CLOCK;
            }
            if ("builtin/clock".equals(a)) {
                return ModelBakery.MODEL_GENERATED;
            }
            if ("builtin/entity".equals(a)) {
                return ModelBakery.MODEL_COMPASS;
            }
            if (!a.startsWith("builtin/")) break block8;
            a = a.substring("builtin/".length());
            a = (String)ModelBakery.variantNames.get(a);
            if (a == null) {
                throw new FileNotFoundException(a.getResourcePath());
            }
            a = new StringReader((String)a);
            v0 /* !! */  = a;
            ** GOTO lbl23
        }
        a = a.resourceManager.getResource(a.getParentLocation(a));
        a = new InputStreamReader(a.getInputStream(), Charsets.UTF_8);
        try {
            v0 /* !! */  = a;
lbl23:
            // 2 sources

            a = ModelBlock.deserialize(v0 /* !! */ );
            a.name = a.getResourcePath();
            a = a;
            return a;
        }
        finally {
            a.close();
        }
    }

    private void bakeItemModels() {
        ModelBakery a;
        a.loadModelsCheck();
        for (Item a2 : Item.itemRegistry) {
            for (String a3 : a.getVariantNames(a2)) {
                ModelBakery modelBakery = a;
                ResourceLocation a4 = modelBakery.getItemLocation(a3);
                modelBakery.models.put(a3, a4);
                if (modelBakery.sprites.get(a4) != null) continue;
                try {
                    ModelBakery modelBakery2 = a;
                    ModelBlock a5 = modelBakery2.loadModel(a4);
                    modelBakery2.sprites.put(a4, a5);
                }
                catch (Exception a6) {
                    LOGGER.warn(new StringBuilder().insert(0, "Unable to load item model: '").append(a4).append("' for item: '").append(Item.itemRegistry.getNameForObject(a2)).append("'").toString(), (Throwable)a6);
                }
            }
        }
    }

    private void registerVariant(ModelBlockDefinition a, ModelResourceLocation a2) {
        ModelBakery a3;
        ModelResourceLocation modelResourceLocation = a2;
        a3.blockDefinitions.put(modelResourceLocation, a.getVariants(modelResourceLocation.getVariant()));
    }

    private ResourceLocation getModelLocation(ResourceLocation a) {
        return new ResourceLocation(a.toString(), new StringBuilder().insert(0, "blockstates/").append(a.getResourceDomain()).append(".json").toString());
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

    /*
     * WARNING - void declaration
     */
    private Set getTextureLocations(ModelBlock a) {
        HashSet a2 = Sets.newHashSet();
        Iterator iterator = a.getElements().iterator();
        while (iterator.hasNext()) {
            Iterator iterator2 = ((BlockPart)iterator.next()).mapFaces.values().iterator();
            while (iterator2.hasNext()) {
                void a3;
                Iterator iterator3;
                BlockPartFace a4 = (BlockPartFace)iterator3.next();
                ResourceLocation resourceLocation = new ResourceLocation(a.resolveTextureName(a4.texture));
                iterator2 = iterator3;
                a2.add(a3);
            }
        }
        HashSet hashSet = a2;
        hashSet.add(new ResourceLocation(a.resolveTextureName("particle")));
        return hashSet;
    }

    /*
     * Loose catch block
     */
    private ModelBlockDefinition getModelBlockDefinition(ResourceLocation a) {
        ModelBakery a2;
        ModelBakery modelBakery = a2;
        ResourceLocation a3 = modelBakery.getModelLocation(a);
        ModelBlockDefinition a4 = (ModelBlockDefinition)modelBakery.itemLocations.get(a3);
        if (a4 == null) {
            ArrayList a5 = Lists.newArrayList();
            for (IResource a6 : a2.resourceManager.getAllResources(a3)) {
                InputStream a7 = null;
                try {
                    a7 = a6.getInputStream();
                    ModelBlockDefinition a8 = ModelBlockDefinition.parseFromReader(new InputStreamReader(a7, Charsets.UTF_8));
                    a5.add(a8);
                    continue;
                }
                catch (Exception a9) {
                    throw new RuntimeException(new StringBuilder().insert(0, "Encountered an exception when loading model definition of '").append(a).append("' from: '").append(a6.getResourceLocation()).append("' in resourcepack: '").append(a6.getResourcePackName()).append("'").toString(), a9);
                }
                finally {
                    IOUtils.closeQuietly((InputStream)a7);
                    continue;
                }
                {
                    catch (IOException a10) {
                        throw new RuntimeException(new StringBuilder().insert(0, "Encountered an exception when loading model definition of model ").append(a3.getResourcePath()).toString(), a10);
                    }
                }
            }
            a4 = new ModelBlockDefinition(a5);
            a2.itemLocations.put(a3, a4);
        }
        return a4;
    }

    /*
     * WARNING - void declaration
     */
    private Set getItemsTextureLocations() {
        ModelBakery a;
        HashSet a2 = Sets.newHashSet();
        for (ResourceLocation a3 : a.models.values()) {
            Object a4;
            Iterator iterator;
            ModelBlock a5 = (ModelBlock)a.sprites.get(a3);
            if (a5 == null) continue;
            a2.add(new ResourceLocation(a5.resolveTextureName("particle")));
            if (a.hasItemModel(a5)) {
                Iterator iterator2 = ItemModelGenerator.LAYERS.iterator();
                while (iterator2.hasNext()) {
                    HashSet hashSet;
                    a4 = (String)iterator.next();
                    ResourceLocation a6 = new ResourceLocation(a5.resolveTextureName((String)a4));
                    if (a5.getRootModel() == MODEL_CLOCK && !TextureMap.LOCATION_MISSING_TEXTURE.equals(a6)) {
                        hashSet = a2;
                        TextureAtlasSprite.setLocationNameClock(a6.getResourcePath());
                    } else {
                        if (a5.getRootModel() == MODEL_GENERATED && !TextureMap.LOCATION_MISSING_TEXTURE.equals(a6)) {
                            TextureAtlasSprite.<init>(a6.getResourcePath());
                        }
                        hashSet = a2;
                    }
                    hashSet.add(a6);
                    iterator2 = iterator;
                }
                continue;
            }
            if (a.isCustomRenderer(a5)) continue;
            iterator = a5.getElements().iterator();
            while (iterator.hasNext()) {
                a4 = (BlockPart)iterator.next();
                Iterator iterator3 = ((BlockPart)a4).mapFaces.values().iterator();
                while (iterator3.hasNext()) {
                    void a7;
                    Iterator iterator4;
                    BlockPartFace a8 = (BlockPartFace)iterator4.next();
                    ResourceLocation resourceLocation = new ResourceLocation(a5.resolveTextureName(a8.texture));
                    iterator3 = iterator4;
                    a2.add(a7);
                }
            }
        }
        return a2;
    }

    private ResourceLocation getParentLocation(ResourceLocation a) {
        return new ResourceLocation(a.toString(), new StringBuilder().insert(0, "models/").append(a.getResourceDomain()).append(".json").toString());
    }
}

