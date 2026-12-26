/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomizeSkin;
import net.minecraft.client.gui.GuiPlayerTabOverlay$1;
import net.minecraft.entity.player.EnumPlayerModelParts;

public class GuiCustomizeSkin$ButtonPart
extends GuiButton {
    private final EnumPlayerModelParts playerModelParts;
    public final GuiCustomizeSkin field_175235_o;

    /*
     * WARNING - void declaration
     */
    private GuiCustomizeSkin$ButtonPart(GuiCustomizeSkin guiCustomizeSkin, int n, int n2, int n3, int n4, int n5, EnumPlayerModelParts enumPlayerModelParts) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        GuiCustomizeSkin$ButtonPart a7;
        void a8;
        a7.field_175235_o = a8;
        super((int)a6, (int)a5, (int)a4, (int)a3, (int)a2, GuiCustomizeSkin.access$200((GuiCustomizeSkin)a8, (EnumPlayerModelParts)a));
        a7.playerModelParts = enumPlayerModelParts;
    }

    public static EnumPlayerModelParts access$100(GuiCustomizeSkin$ButtonPart a) {
        return a.playerModelParts;
    }

    public GuiCustomizeSkin$ButtonPart(GuiCustomizeSkin a, int a2, int a3, int a4, int a5, int a6, EnumPlayerModelParts a7, GuiPlayerTabOverlay$1 a8) {
        a9(a, a2, a3, a4, a5, a6, a7);
        GuiCustomizeSkin$ButtonPart a9;
    }
}

