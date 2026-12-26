/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources.model;

import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import today.flux.misc.Class1238;

public class ModelBakery$2
implements Class1238 {
    public final Set field_177061_a;
    public final ModelBakery field_177060_b;

    /*
     * WARNING - void declaration
     */
    public ModelBakery$2(ModelBakery modelBakery, Set set) {
        ModelBakery$2 a;
        void a2;
        a.field_177060_b = a2;
        a.field_177061_a = set;
    }

    /*
     * WARNING - void declaration
     */
    public void registerSprites(TextureMap a) {
        ModelBakery$2 a2;
        Iterator iterator;
        Iterator iterator2 = iterator = a2.field_177061_a.iterator();
        while (iterator2.hasNext()) {
            void a3;
            ResourceLocation a4 = (ResourceLocation)iterator.next();
            TextureAtlasSprite textureAtlasSprite = a.registerSprite(a4);
            iterator2 = iterator;
            ModelBakery.access$000(a2.field_177060_b).put(a4, a3);
        }
    }
}

