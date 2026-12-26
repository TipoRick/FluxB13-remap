/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  org.apache.commons.io.FilenameUtils
 */
package net.minecraft.client.entity;

import com.mojang.authlib.GameProfile;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;
import net.minecraft.world.WorldSettings$GameType;
import org.apache.commons.io.FilenameUtils;
import today.flux.Flux;
import today.flux.misc.Class2798;
import today.flux.misc.Class34;
import today.flux.misc.Class855;
import today.flux.module.implement.Render.NameProtect;
import today.flux.utility.ReflectionUtil;
import today.flux.utility.Resources;
import today.flux.utility.SystemInfo;
import today.flux.utility.Wrapper;

public abstract class AbstractClientPlayer
extends EntityPlayer {
    private NetworkPlayerInfo playerInfo;
    private ResourceLocation resourceLocation;

    public static ThreadDownloadImageData getDownloadImageSkin(ResourceLocation a, String a2) {
        TextureManager a3 = Minecraft.getMinecraft().getTextureManager();
        ITextureObject a4 = a3.getTexture(a);
        if (a4 == null) {
            Object[] objectArray = new Object[1];
            objectArray[0] = StringUtils.stripControlCodes(a2);
            a4 = new ThreadDownloadImageData(null, String.format("http://skins.minecraft.net/MinecraftSkins/%s.png", objectArray), DefaultPlayerSkin.getDefaultSkin(AbstractClientPlayer.getOfflineUUID(a2)), new ImageBufferDownload());
            a3.loadTexture(a, a4);
        }
        return (ThreadDownloadImageData)a4;
    }

    @Override
    public boolean isSpectator() {
        AbstractClientPlayer a;
        NetworkPlayerInfo a2 = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(a.getGameProfile().getId());
        if (a2 != null && a2.getGameType() == WorldSettings$GameType.SPECTATOR) {
            return true;
        }
        return false;
    }

    public static BufferedImage method1786(AbstractClientPlayer a, BufferedImage a2) {
        return a.method1787(a2);
    }

    public String getSkinType() {
        AbstractClientPlayer a;
        if ((a == Wrapper.mc.thePlayer || NameProtect.others.getValue().booleanValue()) && Class2798.nameProtect.isEnabled() && NameProtect.skin.getValue().booleanValue()) {
            return "default";
        }
        NetworkPlayerInfo a2 = a.getPlayerInfo();
        if (a2 == null) {
            return DefaultPlayerSkin.getSkinType(a.getUniqueID());
        }
        return a2.getSkinType();
    }

    public boolean hasPlayerInfo() {
        AbstractClientPlayer a;
        NetworkPlayerInfo a2 = a.getPlayerInfo();
        if (a2 != null && a2.hasLocationSkin()) {
            return true;
        }
        return false;
    }

    public ResourceLocation getLocationSkin() {
        AbstractClientPlayer a;
        if (!SystemInfo.method2470()) {
            return null;
        }
        if (a.resourceLocation != null) {
            return a.resourceLocation;
        }
        if (a == Wrapper.mc.thePlayer && Flux.cape.getValue().booleanValue()) {
            return Resources.resourceLocation3;
        }
        NetworkPlayerInfo a2 = a.getPlayerInfo();
        if (a2 == null) {
            return null;
        }
        return a2.getLocationSkin();
    }

    public NetworkPlayerInfo getPlayerInfo() {
        AbstractClientPlayer a;
        if (a.playerInfo == null) {
            a.playerInfo = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(a.getUniqueID());
        }
        return a.playerInfo;
    }

    public boolean hasSkin() {
        AbstractClientPlayer a;
        if (a.getPlayerInfo() != null) {
            return true;
        }
        return false;
    }

    public ResourceLocation getLocationCape() {
        AbstractClientPlayer a;
        if ((a == Wrapper.mc.thePlayer || NameProtect.others.getValue().booleanValue()) && Class2798.nameProtect.isEnabled() && NameProtect.skin.getValue().booleanValue()) {
            return DefaultPlayerSkin.getDefaultSkinLegacy();
        }
        NetworkPlayerInfo a2 = a.getPlayerInfo();
        if (a2 == null) {
            return DefaultPlayerSkin.getDefaultSkin(a.getUniqueID());
        }
        return a2.getLocationCape();
    }

    private BufferedImage method1787(BufferedImage a) {
        int a2;
        int a3 = 64;
        BufferedImage bufferedImage = a;
        int a4 = bufferedImage.getWidth();
        int a5 = bufferedImage.getHeight();
        int n = a3;
        for (a2 = 32; n < a4 || a2 < a5; a2 *= 2) {
            n = a3 *= 2;
        }
        BufferedImage a22 = new BufferedImage(a3, a2, 2);
        Graphics a6 = a22.getGraphics();
        a6.drawImage(a, 0, 0, null);
        a6.dispose();
        return a22;
    }

    public float getFovModifier() {
        AbstractClientPlayer a;
        float a2 = 1.0f;
        if (a.capabilities.disableDamage) {
            a2 *= 1.1f;
        }
        AbstractClientPlayer abstractClientPlayer = a;
        IAttributeInstance a3 = abstractClientPlayer.getEntityAttribute(SharedMonsterAttributes.knockbackResistance);
        a2 = (float)((double)a2 * ((a3.getAttributeValue() / (double)a.capabilities.getWalkSpeed() + 1.0) / 2.0));
        if (abstractClientPlayer.capabilities.getWalkSpeed() == 0.0f || Float.isNaN(a2) || Float.isInfinite(a2)) {
            a2 = 1.0f;
        }
        if (a.isPlayerFullyAsleep() && a.getCurrentEquippedItem().getItem() == Items.bow) {
            float f;
            float f2;
            float a4 = (float)a.xpBarCap() / 20.0f;
            if (f2 > 1.0f) {
                a4 = 1.0f;
                f = a2;
            } else {
                float f3 = a4;
                a4 = f3 * f3;
                f = a2;
            }
            a2 = f * (1.0f - a4 * 0.15f);
        }
        if (ReflectionUtil.class708.method311()) {
            Object[] objectArray = new Object[2];
            objectArray[0] = a;
            objectArray[1] = Float.valueOf(a2);
            return ReflectionUtil.method2667(ReflectionUtil.class708, objectArray);
        }
        return a2;
    }

    public static ResourceLocation method1788(AbstractClientPlayer a, ResourceLocation a2) {
        a.resourceLocation = a2;
        return a.resourceLocation;
    }

    public static ResourceLocation getLocationSkin(String a) {
        return new ResourceLocation(new StringBuilder().insert(0, "skins/").append(StringUtils.stripControlCodes(a)).toString());
    }

    private void method1789(String a) {
        if (a != null && !a.isEmpty()) {
            AbstractClientPlayer a2;
            Object a3;
            a = StringUtils.stripControlCodes(a);
            String a4 = new StringBuilder().insert(0, "http://s.optifine.net/capes/").append(a).append(".png").toString();
            String a5 = FilenameUtils.getBaseName((String)a4);
            ResourceLocation a6 = new ResourceLocation(new StringBuilder().insert(0, "capeof/").append(a5).toString());
            TextureManager a7 = Minecraft.getMinecraft().getTextureManager();
            ITextureObject a8 = a7.getTexture(a6);
            if (a8 != null && a8 instanceof ThreadDownloadImageData) {
                a3 = (ThreadDownloadImageData)a8;
                if (((ThreadDownloadImageData)a3).boolean != null) {
                    if (((ThreadDownloadImageData)a3).boolean.booleanValue()) {
                        a2.resourceLocation = a6;
                    }
                    return;
                }
            }
            a3 = new Class34(a2, a6);
            ThreadDownloadImageData a9 = new ThreadDownloadImageData(null, a4, null, (IImageBuffer)a3);
            a7.loadTexture(a6, a9);
        }
    }

    /*
     * WARNING - void declaration
     */
    public AbstractClientPlayer(World world, GameProfile gameProfile) {
        void a;
        void a2;
        AbstractClientPlayer a3;
        AbstractClientPlayer abstractClientPlayer = a3;
        super((World)a2, (GameProfile)a);
        abstractClientPlayer.resourceLocation = null;
        abstractClientPlayer.method1789(gameProfile.getName());
        Class855.method2267(abstractClientPlayer);
    }
}

