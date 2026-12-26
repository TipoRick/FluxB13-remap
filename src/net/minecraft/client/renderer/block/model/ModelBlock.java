/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer.block.model;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.Reader;
import java.io.StringReader;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockFaceUV$Deserializer;
import net.minecraft.client.renderer.block.model.BlockPart;
import net.minecraft.client.renderer.block.model.BlockPart$Deserializer;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartFace$Deserializer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$Deserializer;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms$TransformType;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f;
import net.minecraft.client.renderer.block.model.ItemTransformVec3f$Deserializer;
import net.minecraft.client.renderer.block.model.ModelBlock$Bookkeep;
import net.minecraft.client.renderer.block.model.ModelBlock$Deserializer;
import net.minecraft.client.renderer.block.model.ModelBlock$LoopException;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ModelBlock {
    public ResourceLocation parentLocation;
    public final Map textures;
    public static final Gson SERIALIZER;
    private static final Logger LOGGER;
    private ItemCameraTransforms cameraTransforms;
    private final boolean gui3d;
    private final List elements;
    private final boolean ambientOcclusion;
    public String name;
    public ModelBlock parent;

    public ModelBlock(List a, Map a2, boolean a3, boolean a4, ItemCameraTransforms a5) {
        a6(null, a, a2, a3, a4, a5);
        ModelBlock a6;
    }

    public static ModelBlock deserialize(String a) {
        return ModelBlock.deserialize(new StringReader(a));
    }

    public String resolveTextureName(String a) {
        ModelBlock a2;
        if (!a2.isTexturePresent(a)) {
            a = '#' + a;
        }
        return a2.resolveTextureName(a, new ModelBlock$Bookkeep(a2, null));
    }

    private boolean isTexturePresent(String a) {
        if (a.charAt(0) == '#') {
            return true;
        }
        return false;
    }

    private boolean hasParent() {
        ModelBlock a;
        if (a.parent != null) {
            return true;
        }
        return false;
    }

    public static void getParentFromMap(Map a) {
        Iterator iterator;
        Iterator iterator2 = iterator = a.values().iterator();
        while (iterator2.hasNext()) {
            ModelBlock a2 = (ModelBlock)iterator.next();
            try {
                ModelBlock a3;
                ModelBlock modelBlock = a3 = a2.parent;
                ModelBlock a4 = a3.parent;
                while (modelBlock != a4) {
                    a3 = a3.parent;
                    a4 = a4.parent.parent;
                    modelBlock = a3;
                }
            }
            catch (NullPointerException a3) {
                iterator2 = iterator;
                continue;
            }
            throw new ModelBlock$LoopException();
        }
    }

    private ItemTransformVec3f func_181681_a(ItemCameraTransforms$TransformType a) {
        ModelBlock a2;
        if (a2.parent != null && !a2.cameraTransforms.func_181687_c(a)) {
            return a2.parent.func_181681_a(a);
        }
        return a2.cameraTransforms.getTransform(a);
    }

    public ItemCameraTransforms func_181682_g() {
        ModelBlock a;
        ModelBlock modelBlock = a;
        ItemTransformVec3f a2 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.NONE);
        ItemTransformVec3f a3 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.GUI);
        ItemTransformVec3f a4 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.FIRST_PERSON);
        ItemTransformVec3f a5 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.THIRD_PERSON);
        ItemTransformVec3f a6 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.FIXED);
        ItemTransformVec3f a7 = modelBlock.func_181681_a(ItemCameraTransforms$TransformType.GROUND);
        return new ItemCameraTransforms(a2, a3, a4, a5, a6, a7);
    }

    private String resolveTextureName(String a, ModelBlock$Bookkeep a2) {
        ModelBlock a3;
        if (a3.isTexturePresent(a)) {
            if (a3 == a2.modelExt) {
                LOGGER.warn(new StringBuilder().insert(0, "Unable to resolve texture due to upward reference: ").append(a).append(" in ").append(a3.name).toString());
                return "missingno";
            }
            String a4 = (String)a3.textures.get(a.substring(1));
            if (a4 == null && a3.hasParent()) {
                a4 = a3.parent.resolveTextureName(a, a2);
            }
            a2.modelExt = a3;
            if (a4 != null && a3.isTexturePresent(a4)) {
                a4 = a2.model.resolveTextureName(a4, a2);
            }
            if (a4 != null && !a3.isTexturePresent(a4)) {
                return a4;
            }
            return "missingno";
        }
        return a;
    }

    public ModelBlock getRootModel() {
        ModelBlock a;
        if (a.hasParent()) {
            return a.parent.getRootModel();
        }
        return a;
    }

    /*
     * WARNING - void declaration
     */
    private ModelBlock(ResourceLocation resourceLocation, List list, Map map, boolean bl, boolean bl2, ItemCameraTransforms itemCameraTransforms) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        ModelBlock a6;
        ModelBlock modelBlock = a6;
        ModelBlock modelBlock2 = a6;
        ModelBlock modelBlock3 = a6;
        a6.name = "";
        modelBlock3.elements = a5;
        modelBlock3.ambientOcclusion = a4;
        modelBlock2.gui3d = a3;
        modelBlock2.textures = a2;
        modelBlock.parentLocation = a;
        modelBlock.cameraTransforms = itemCameraTransforms;
    }

    public static ModelBlock deserialize(Reader a) {
        return (ModelBlock)SERIALIZER.fromJson(a, ModelBlock.class);
    }

    public void checkModelHierarchy(Map a) {
        ModelBlock a2;
        if (a2.parentLocation != null) {
            a2.parent = (ModelBlock)a.get(a2.parentLocation);
        }
    }

    static {
        ItemTransformVec3f$Deserializer itemTransformVec3f$Deserializer;
        LOGGER = LogManager.getLogger();
        GsonBuilder gsonBuilder = new GsonBuilder().registerTypeAdapter(ModelBlock.class, (Object)new ModelBlock$Deserializer()).registerTypeAdapter(BlockPart.class, (Object)new BlockPart$Deserializer()).registerTypeAdapter(BlockPartFace.class, (Object)new BlockPartFace$Deserializer()).registerTypeAdapter(BlockFaceUV.class, (Object)new BlockFaceUV$Deserializer());
        itemTransformVec3f$Deserializer.<clinit>();
        SERIALIZER = gsonBuilder.registerTypeAdapter(ItemTransformVec3f.class, (Object)itemTransformVec3f$Deserializer).registerTypeAdapter(ItemCameraTransforms.class, (Object)new ItemCameraTransforms$Deserializer()).create();
    }

    public List getElements() {
        ModelBlock a;
        if (a.hasParent()) {
            return a.parent.getElements();
        }
        return a.elements;
    }

    public ResourceLocation getParentLocation() {
        ModelBlock a;
        return a.parentLocation;
    }

    public ModelBlock(ResourceLocation a, Map a2, boolean a3, boolean a4, ItemCameraTransforms a5) {
        a6(a, Collections.emptyList(), a2, a3, a4, a5);
        ModelBlock a6;
    }

    public boolean isAmbientOcclusion() {
        ModelBlock a;
        return a.gui3d;
    }

    public boolean startsWithHash(String a) {
        ModelBlock a2;
        if (!"missingno".equals(a2.resolveTextureName(a))) {
            return true;
        }
        return false;
    }

    public boolean isGui3d() {
        ModelBlock a;
        if (a.hasParent()) {
            return a.parent.isGui3d();
        }
        return a.ambientOcclusion;
    }

    public boolean isResolved() {
        ModelBlock a;
        if (a.parentLocation == null || a.parent != null && a.parent.isResolved()) {
            return true;
        }
        return false;
    }
}

