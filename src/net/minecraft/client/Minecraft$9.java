/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiYesNoCallback;

public class Minecraft$9
implements GuiYesNoCallback {
    public final Minecraft field_183003_a;

    public Minecraft$9(Minecraft a) {
        Minecraft$9 a2;
        a2.field_183003_a = a;
    }

    @Override
    public void confirmClicked(boolean a, int a2) {
        Minecraft$9 a3;
        if (a) {
            a3.field_183003_a.getTwitchStream().unpause();
        }
        a3.field_183003_a.displayGuiScreen(null);
    }
}

