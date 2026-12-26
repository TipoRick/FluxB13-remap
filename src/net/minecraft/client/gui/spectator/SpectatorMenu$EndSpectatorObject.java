/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.spectator;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.SpectatorMenu$1;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class SpectatorMenu$EndSpectatorObject
implements ISpectatorMenuObject {
    @Override
    public void func_178661_a(SpectatorMenu a) {
        a.func_178641_d();
    }

    @Override
    public boolean func_178662_A_() {
        return true;
    }

    private SpectatorMenu$EndSpectatorObject() {
        SpectatorMenu$EndSpectatorObject a;
    }

    @Override
    public void func_178663_a(float a, int a2) {
        Minecraft.getMinecraft().getTextureManager().deleteTexture(GuiSpectator.field_175267_f);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 128.0f, 0.0f, 16, 16, 256.0f, 256.0f);
    }

    public SpectatorMenu$EndSpectatorObject(SpectatorMenu$1 a) {
        a2();
        SpectatorMenu$EndSpectatorObject a2;
    }

    @Override
    public IChatComponent getSpectatorName() {
        return new ChatComponentText("Close menu");
    }
}

