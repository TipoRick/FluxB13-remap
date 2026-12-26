/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomizeSkin$ButtonPart;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EnumPlayerModelParts;

public class GuiCustomizeSkin
extends GuiScreen {
    private final GuiScreen parentScreen;
    private String title;

    @Override
    public void initGui() {
        GuiCustomizeSkin a;
        int n;
        int a2 = 0;
        a.title = I18n.format("options.skinCustomisation.title", new Object[0]);
        EnumPlayerModelParts[] enumPlayerModelPartsArray = EnumPlayerModelParts.values();
        int n2 = enumPlayerModelPartsArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumPlayerModelParts a3 = enumPlayerModelPartsArray[n];
            GuiCustomizeSkin guiCustomizeSkin = a;
            a.buttonList.add(new GuiCustomizeSkin$ButtonPart(guiCustomizeSkin, a3.getPartMask(), a.eventButton / 2 - 155 + ++a2 % 2 * 160, guiCustomizeSkin.width / 6 + 24 * (a2 >> 1), 150, 20, a3, null));
            n3 = ++n;
        }
        if (a2 % 2 == 1) {
            ++a2;
        }
        a.buttonList.add(new GuiButton(200, a.eventButton / 2 - 100, a.width / 6 + 24 * (a2 >> 1), I18n.format("gui.done", new Object[0])));
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiCustomizeSkin a2;
            if (a.width == 200) {
                GuiCustomizeSkin guiCustomizeSkin = a2;
                guiCustomizeSkin.mc.gameSettings.loadOptions();
                guiCustomizeSkin.mc.displayGuiScreen(a2.parentScreen);
                return;
            }
            if (a instanceof GuiCustomizeSkin$ButtonPart) {
                EnumPlayerModelParts a3 = GuiCustomizeSkin$ButtonPart.access$100((GuiCustomizeSkin$ButtonPart)a);
                GuiCustomizeSkin guiCustomizeSkin = a2;
                guiCustomizeSkin.mc.gameSettings.switchModelPartEnabled(a3);
                a.displayString = guiCustomizeSkin.func_175358_a(a3);
            }
        }
    }

    private String func_175358_a(EnumPlayerModelParts a) {
        GuiCustomizeSkin a2;
        String a3 = a2.mc.gameSettings.getModelParts().contains((Object)a) ? I18n.format("options.on", new Object[0]) : I18n.format("options.off", new Object[0]);
        return new StringBuilder().insert(0, a.func_179326_d().getUnformattedTextForChat()).append(": ").append(a3).toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        GuiCustomizeSkin a3;
        GuiCustomizeSkin guiCustomizeSkin = a3;
        a3();
        GuiCustomizeSkin guiCustomizeSkin2 = a3;
        guiCustomizeSkin.drawCenteredString(guiCustomizeSkin.fontRendererObj, guiCustomizeSkin2.title, guiCustomizeSkin2.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    public static String access$200(GuiCustomizeSkin a, EnumPlayerModelParts a2) {
        return a.func_175358_a(a2);
    }

    public GuiCustomizeSkin(GuiScreen guiScreen) {
        GuiCustomizeSkin a;
        a.parentScreen = guiScreen;
    }
}

