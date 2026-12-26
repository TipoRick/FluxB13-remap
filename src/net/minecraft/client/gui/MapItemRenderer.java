/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.client.gui;

import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.gui.MapItemRenderer$Instance;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.MapData;

public class MapItemRenderer {
    private static final ResourceLocation mapIcons = new ResourceLocation("textures/map/map_icons.png");
    private final TextureManager textureManager;
    private final Map loadedMaps = Maps.newHashMap();

    public MapItemRenderer(TextureManager textureManager) {
        MapItemRenderer a;
        a.textureManager = textureManager;
    }

    public static TextureManager access$400(MapItemRenderer a) {
        return a.textureManager;
    }

    public void renderMap(MapData a, boolean a2) {
        MapItemRenderer a3;
        MapItemRenderer$Instance.access$100(a3.getMapRendererInstance(a), a2);
    }

    public void clearLoadedMaps() {
        MapItemRenderer a;
        Iterator iterator;
        Iterator iterator2 = iterator = a.loadedMaps.values().iterator();
        while (iterator2.hasNext()) {
            MapItemRenderer$Instance a2 = (MapItemRenderer$Instance)iterator.next();
            iterator2 = iterator;
            a.textureManager.bindTexture(MapItemRenderer$Instance.access$300(a2));
        }
        a.loadedMaps.clear();
    }

    public static ResourceLocation access$500() {
        return mapIcons;
    }

    public void updateMapTexture(MapData a) {
        MapItemRenderer a2;
        MapItemRenderer$Instance.access$000(a2.getMapRendererInstance(a));
    }

    private MapItemRenderer$Instance getMapRendererInstance(MapData a) {
        MapItemRenderer a2;
        MapItemRenderer$Instance a3 = (MapItemRenderer$Instance)a2.loadedMaps.get(a.playersHashMap);
        if (a3 == null) {
            a3 = new MapItemRenderer$Instance(a2, a, null);
            a2.loadedMaps.put(a.playersHashMap, a3);
        }
        return a3;
    }
}

