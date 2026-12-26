/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.CacheBuilder
 *  com.google.common.cache.CacheLoader
 *  com.google.common.cache.LoadingCache
 *  com.mojang.authlib.GameProfile
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture
 *  com.mojang.authlib.minecraft.MinecraftProfileTexture$Type
 *  com.mojang.authlib.minecraft.MinecraftSessionService
 */
package net.minecraft.client.resources;

import com.google.common.cache.CacheBuilder;
import com.google.common.cache.CacheLoader;
import com.google.common.cache.LoadingCache;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.client.resources.SkinManager$1;
import net.minecraft.client.resources.SkinManager$2;
import net.minecraft.client.resources.SkinManager$3;
import net.minecraft.client.resources.SkinManager$SkinAvailableCallback;
import net.minecraft.util.ResourceLocation;

public class SkinManager {
    private final LoadingCache skinCacheLoader;
    private final TextureManager textureManager;
    private static final ExecutorService THREAD_POOL = new ThreadPoolExecutor(0, 2, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<Runnable>());
    private final MinecraftSessionService sessionService;
    private final File skinCacheDir;

    public void loadProfileTextures(GameProfile a, SkinManager$SkinAvailableCallback a2, boolean a3) {
        SkinManager a4;
        THREAD_POOL.submit(new SkinManager$3(a4, a, a3, a2));
    }

    public Map loadSkinFromCache(GameProfile a) {
        SkinManager a2;
        return (Map)a2.skinCacheLoader.getUnchecked((Object)a);
    }

    public ResourceLocation loadSkin(MinecraftProfileTexture a, MinecraftProfileTexture.Type a2, SkinManager$SkinAvailableCallback a3) {
        SkinManager a4;
        ResourceLocation a5 = new ResourceLocation(new StringBuilder().insert(0, "skins/").append(a.getHash()).toString());
        if (a4.textureManager.getTexture(a5) != null) {
            if (a3 != null) {
                ResourceLocation resourceLocation = a5;
                a3.skinAvailable(a2, resourceLocation, a);
                return resourceLocation;
            }
        } else {
            File a6 = new File(a4.skinCacheDir, a.getHash().length() > 2 ? a.getHash().substring(0, 2) : "xx");
            File a7 = new File(a6, a.getHash());
            ImageBufferDownload a8 = a2 == MinecraftProfileTexture.Type.SKIN ? new ImageBufferDownload() : null;
            ThreadDownloadImageData a9 = new ThreadDownloadImageData(a7, a.getUrl(), DefaultPlayerSkin.getDefaultSkinLegacy(), new SkinManager$2(a4, a8, a3, a2, a5, a));
            a4.textureManager.loadTexture(a5, a9);
        }
        return a5;
    }

    /*
     * WARNING - void declaration
     */
    public SkinManager(TextureManager textureManager, File file, MinecraftSessionService minecraftSessionService) {
        void a;
        void a2;
        SkinManager a3;
        SkinManager skinManager = a3;
        a3.textureManager = a2;
        skinManager.skinCacheDir = a;
        skinManager.sessionService = minecraftSessionService;
        skinManager.skinCacheLoader = CacheBuilder.newBuilder().expireAfterAccess(15L, TimeUnit.SECONDS).build((CacheLoader)new SkinManager$1(a3));
    }

    public static MinecraftSessionService access$000(SkinManager a) {
        return a.sessionService;
    }

    public ResourceLocation loadSkin(MinecraftProfileTexture a, MinecraftProfileTexture.Type a2) {
        SkinManager a3;
        return a3.loadSkin(a, a2, null);
    }
}

