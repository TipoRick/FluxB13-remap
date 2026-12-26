/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.gui.GuiOptionsRowList$Row;
import net.minecraft.client.settings.GameSettings$Options;
import today.flux.misc.Class699;

public class GuiOptionsRowList
extends Class699 {
    private final List field_148184_k = Lists.newArrayList();

    @Override
    public int getSize() {
        GuiOptionsRowList a;
        return super.getAmountScrolled() + 32;
    }

    /*
     * WARNING - void declaration
     */
    public GuiOptionsRowList(Minecraft minecraft, int n, int n2, int n3, int n4, int n5, GameSettings$Options ... gameSettings$OptionsArray) {
        super((Minecraft)a8, (int)a7, (int)a6, (int)a5, (int)a4, (int)a3);
        void a;
        int a2;
        void a3;
        void a4;
        void a5;
        void a6;
        void a7;
        void a8;
        GuiOptionsRowList a9;
        a9.showSelectionBox = 0;
        int n6 = a2 = 0;
        while (n6 < ((void)a).length) {
            void a10 = a[a2];
            GameSettings$Options a11 = a2 < ((void)a).length - 1 ? a[a2 + 1] : null;
            GuiOptionsRowList guiOptionsRowList = a9;
            GuiButton a12 = guiOptionsRowList.func_148182_a((Minecraft)a8, (int)(a7 / 2 - 155), 0, (GameSettings$Options)a10);
            GuiButton a13 = guiOptionsRowList.func_148182_a((Minecraft)a8, (int)(a7 / 2 - 155 + 160), 0, a11);
            guiOptionsRowList.field_148184_k.add(new GuiOptionsRowList$Row(a12, a13));
            n6 = a2 += 2;
        }
    }

    @Override
    public int getListWidth() {
        GuiOptionsRowList a;
        return a.field_148184_k.size();
    }

    public GuiOptionsRowList$Row getListEntry(int a) {
        GuiOptionsRowList a2;
        return (GuiOptionsRowList$Row)a2.field_148184_k.get(a);
    }

    private GuiButton func_148182_a(Minecraft a, int a2, int a3, GameSettings$Options a4) {
        if (a4 == null) {
            return null;
        }
        GameSettings$Options gameSettings$Options = a4;
        int a5 = gameSettings$Options.returnEnumOrdinal();
        if (gameSettings$Options.getEnumFloat()) {
            return new GuiOptionSlider(a5, a2, a3, a4);
        }
        GameSettings$Options gameSettings$Options2 = a4;
        return new GuiOptionButton(a5, a2, a3, gameSettings$Options2, a.gameSettings.getKeyBinding(gameSettings$Options2));
    }

    @Override
    public int getScrollBarX() {
        return 400;
    }
}

