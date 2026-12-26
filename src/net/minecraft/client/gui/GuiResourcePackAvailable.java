/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiResourcePackList;
import net.minecraft.client.resources.I18n;

public class GuiResourcePackAvailable
extends GuiResourcePackList {
    @Override
    public String getListHeader() {
        return I18n.format("resourcePack.available.title", new Object[0]);
    }

    public GuiResourcePackAvailable(Minecraft a, int a2, int a3, List a4) {
        super(a, a2, a3, a4);
        GuiResourcePackAvailable a5;
    }
}

