/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.renderer;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class ItemModelMesher {
    private final Map simpleShapes;
    private final Map simpleShapesCache;
    private final Map shapers;
    private final ModelManager modelManager;

    private int getIndex(Item a, int a2) {
        return Item.getIdFromItem(a) << 16 | a2;
    }

    public ItemModelMesher(ModelManager modelManager) {
        ItemModelMesher a;
        ItemModelMesher itemModelMesher = a;
        a.simpleShapesCache = Maps.newHashMap();
        itemModelMesher.shapers = Maps.newHashMap();
        itemModelMesher.simpleShapes = Maps.newHashMap();
        itemModelMesher.modelManager = modelManager;
    }

    public int getMetadata(ItemStack a) {
        if (a.isItemStackDamageable()) {
            return 0;
        }
        return a.getMetadata();
    }

    public IBakedModel getItemModel(Item a, int a2) {
        ItemModelMesher a3;
        return (IBakedModel)a3.shapers.get(a3.getIndex(a, a2));
    }

    public void register(Item a, ItemMeshDefinition a2) {
        ItemModelMesher a3;
        a3.simpleShapes.put(a, a2);
    }

    public IBakedModel getItemModel(ItemStack a) {
        ItemMeshDefinition a2;
        ItemModelMesher a3;
        Item a4 = a.getItem();
        ItemModelMesher itemModelMesher = a3;
        IBakedModel a5 = itemModelMesher.getItemModel(a4, itemModelMesher.getMetadata(a));
        if (a5 == null && (a2 = (ItemMeshDefinition)a3.simpleShapes.get(a4)) != null) {
            a5 = a3.modelManager.getModel(a2.getModelLocation(a));
        }
        if (a5 == null) {
            a5 = a3.modelManager.getMissingModel();
        }
        return a5;
    }

    public ModelManager getModelManager() {
        ItemModelMesher a;
        return a.modelManager;
    }

    public void register(Item a, int a2, ModelResourceLocation a3) {
        ItemModelMesher a4;
        a4.simpleShapesCache.put(a4.getIndex(a, a2), a3);
        a4.shapers.put(a4.getIndex(a, a2), a4.modelManager.getModel(a3));
    }

    public TextureAtlasSprite getParticleIcon(Item a) {
        ItemModelMesher a2;
        return a2.getParticleIcon(a, 0);
    }

    /*
     * WARNING - void declaration
     */
    public TextureAtlasSprite getParticleIcon(Item item, int n) {
        void a;
        void a2;
        ItemModelMesher a3;
        return a3.getItemModel(new ItemStack((Item)a2, 1, (int)a)).getParticleTexture();
    }

    public void rebuildCache() {
        Iterator iterator;
        ItemModelMesher a;
        ItemModelMesher itemModelMesher = a;
        itemModelMesher.shapers.clear();
        Iterator iterator2 = iterator = itemModelMesher.simpleShapesCache.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a2 = iterator.next();
            a.shapers.put(a2.getKey(), a.modelManager.getModel((ModelResourceLocation)a2.getValue()));
            iterator2 = iterator;
        }
    }

    public static String method1902(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getClassName()).append(stackTraceElement.getMethodName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = 4 << 4 ^ 3;
        int cfr_ignored_0 = 5 << 3 ^ (2 ^ 5);
        int n5 = 4 << 3 ^ (2 ^ 5);
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }
}

