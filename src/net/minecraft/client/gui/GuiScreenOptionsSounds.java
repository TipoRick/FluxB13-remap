/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.audio.SoundCategory;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenOptionsSounds$Button;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;

public class GuiScreenOptionsSounds
extends GuiScreen {
    private final GameSettings game_settings_4;
    private final GuiScreen field_146505_f;
    public String field_146507_a;
    private String field_146508_h;

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        GuiScreenOptionsSounds a3;
        GuiScreenOptionsSounds guiScreenOptionsSounds = a3;
        a3();
        GuiScreenOptionsSounds guiScreenOptionsSounds2 = a3;
        guiScreenOptionsSounds.drawCenteredString(guiScreenOptionsSounds.fontRendererObj, guiScreenOptionsSounds2.field_146507_a, guiScreenOptionsSounds2.eventButton / 2, 15, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
    }

    public String getSoundVolume(SoundCategory a) {
        GuiScreenOptionsSounds a2;
        float a3 = a2.game_settings_4.getSoundLevel(a);
        if (a3 == 0.0f) {
            return a2.field_146508_h;
        }
        return (int)(a3 * 100.0f) + "%";
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            if (a.width == 200) {
                GuiScreenOptionsSounds a2;
                GuiScreenOptionsSounds guiScreenOptionsSounds = a2;
                guiScreenOptionsSounds.mc.gameSettings.loadOptions();
                guiScreenOptionsSounds.mc.displayGuiScreen(a2.field_146505_f);
            }
        }
    }

    public static GameSettings access$000(GuiScreenOptionsSounds a) {
        return a.game_settings_4;
    }

    @Override
    public void initGui() {
        int n;
        GuiScreenOptionsSounds a;
        int a2 = 0;
        a.field_146507_a = I18n.format("options.sounds.title", new Object[0]);
        a.field_146508_h = I18n.format("options.off", new Object[0]);
        GuiScreenOptionsSounds guiScreenOptionsSounds = a;
        a.buttonList.add(new GuiScreenOptionsSounds$Button(guiScreenOptionsSounds, SoundCategory.MASTER.getCategoryId(), a.eventButton / 2 - 155 + a2 % 2 * 160, guiScreenOptionsSounds.width / 6 - 12 + 24 * (a2 >> 1), SoundCategory.MASTER, true));
        a2 += 2;
        SoundCategory[] soundCategoryArray = SoundCategory.values();
        int n2 = soundCategoryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            SoundCategory a3 = soundCategoryArray[n];
            if (a3 != SoundCategory.MASTER) {
                GuiScreenOptionsSounds guiScreenOptionsSounds2 = a;
                a.buttonList.add(new GuiScreenOptionsSounds$Button(guiScreenOptionsSounds2, a3.getCategoryId(), a.eventButton / 2 - 155 + ++a2 % 2 * 160, guiScreenOptionsSounds2.width / 6 - 12 + 24 * (a2 >> 1), a3, false));
            }
            n3 = ++n;
        }
        a.buttonList.add(new GuiButton(200, a.eventButton / 2 - 100, a.width / 6 + 168, I18n.format("gui.done", new Object[0])));
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenOptionsSounds(GuiScreen guiScreen, GameSettings gameSettings) {
        void a;
        GuiScreenOptionsSounds a2;
        GuiScreenOptionsSounds guiScreenOptionsSounds = a2;
        a2.field_146507_a = "Options";
        guiScreenOptionsSounds.field_146505_f = a;
        guiScreenOptionsSounds.game_settings_4 = gameSettings;
    }
}

