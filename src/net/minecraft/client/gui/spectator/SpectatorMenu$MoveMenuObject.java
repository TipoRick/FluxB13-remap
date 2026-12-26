/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.spectator;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;

public class SpectatorMenu$MoveMenuObject
implements ISpectatorMenuObject {
    private final boolean field_178665_b;
    private final int field_178666_a;

    @Override
    public boolean func_178662_A_() {
        SpectatorMenu$MoveMenuObject a;
        return a.field_178665_b;
    }

    @Override
    public void func_178661_a(SpectatorMenu a) {
        SpectatorMenu$MoveMenuObject a2;
        SpectatorMenu.access$112(a, a2.field_178666_a);
    }

    @Override
    public IChatComponent getSpectatorName() {
        SpectatorMenu$MoveMenuObject a;
        if (a.field_178666_a < 0) {
            return new ChatComponentText("Previous Page");
        }
        return new ChatComponentText("Next Page");
    }

    @Override
    public void func_178663_a(float a, int a2) {
        SpectatorMenu$MoveMenuObject a3;
        Minecraft.getMinecraft().getTextureManager().deleteTexture(GuiSpectator.field_175267_f);
        if (a3.field_178666_a < 0) {
            Gui.drawModalRectWithCustomSizedTexture(0, 0, 144.0f, 0.0f, 16, 16, 256.0f, 256.0f);
            return;
        }
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 160.0f, 0.0f, 16, 16, 256.0f, 256.0f);
    }

    /*
     * WARNING - void declaration
     */
    public SpectatorMenu$MoveMenuObject(int n, boolean bl) {
        void a;
        SpectatorMenu$MoveMenuObject a2;
        SpectatorMenu$MoveMenuObject spectatorMenu$MoveMenuObject = a2;
        spectatorMenu$MoveMenuObject.field_178666_a = a;
        spectatorMenu$MoveMenuObject.field_178665_b = bl;
    }
}

