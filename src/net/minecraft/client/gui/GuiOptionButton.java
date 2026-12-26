/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.settings.GameSettings$Options;

public class GuiOptionButton
extends GuiButton {
    private final GameSettings.Options enumOptions;

    /*
     * WARNING - void declaration
     */
    public GuiOptionButton(int n, int n2, int n3, GameSettings.Options options, String string) {
        super((int)a4, (int)a3, (int)a2, 150, 20, (String)a);
        void a;
        void a2;
        void a3;
        void a4;
        GuiOptionButton a5;
        a5.enumOptions = options;
    }

    /*
     * WARNING - void declaration
     */
    public GuiOptionButton(int n, int n2, int n3, int n4, int n5, String string) {
        super((int)a6, (int)a5, (int)a4, (int)a3, (int)a2, (String)a);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        GuiOptionButton a7;
        a7.enumOptions = null;
    }

    public GameSettings.Options returnEnumOptions() {
        GuiOptionButton a;
        return a.enumOptions;
    }

    public GuiOptionButton(int a, int a2, int a3, String a4) {
        a5(a, a2, a3, null, a4);
        GuiOptionButton a5;
    }
}

