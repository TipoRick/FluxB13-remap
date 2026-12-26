/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.gui.spectator;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.network.play.client.C18PacketSpectate;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public class PlayerMenuObject
implements ISpectatorMenuObject {
    private final GameProfile profile;
    private final ResourceLocation resourceLocation;

    /*
     * WARNING - void declaration
     */
    public PlayerMenuObject(GameProfile gameProfile) {
        void a;
        PlayerMenuObject a2;
        a2.profile = a;
        a2.resourceLocation = AbstractClientPlayer.getLocationSkin(gameProfile.getName());
        AbstractClientPlayer.getDownloadImageSkin(a2.resourceLocation, a.getName());
    }

    @Override
    public void func_178663_a(float a, int a2) {
        PlayerMenuObject a3;
        Minecraft.getMinecraft().getTextureManager().deleteTexture(a3.resourceLocation);
        GlStateManager.color(1.0f, 1.0f, 1.0f, (float)a2 / 255.0f);
        Gui.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, 12, 12, 64.0f, 64.0f);
        Gui.drawScaledCustomSizeModalRect(2, 2, 40.0f, 8.0f, 8, 8, 12, 12, 64.0f, 64.0f);
    }

    @Override
    public IChatComponent getSpectatorName() {
        PlayerMenuObject a;
        return new ChatComponentText(a.profile.getName());
    }

    @Override
    public boolean func_178662_A_() {
        return true;
    }

    @Override
    public void func_178661_a(SpectatorMenu a) {
        PlayerMenuObject a2;
        Minecraft.getMinecraft().getNetHandler().addToSendQueue(new C18PacketSpectate(a2.profile.getId()));
    }
}

