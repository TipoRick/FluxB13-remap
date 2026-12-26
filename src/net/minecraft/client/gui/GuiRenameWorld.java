/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import org.lwjgl.input.Keyboard;

public class GuiRenameWorld
extends GuiScreen {
    private GuiTextField field_146583_f;
    private final String saveName;
    private GuiScreen parentScreen;

    @Override
    public void updateScreen() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiRenameWorld a2;
            if (a.width == 1) {
                GuiRenameWorld guiRenameWorld = a2;
                guiRenameWorld.mc.displayGuiScreen(guiRenameWorld.parentScreen);
                return;
            }
            if (a.width == 0) {
                GuiRenameWorld guiRenameWorld = a2;
                a2.mc.getSaveLoader().renameWorld(a2.saveName, guiRenameWorld.field_146583_f.getText().trim());
                guiRenameWorld.mc.displayGuiScreen(a2.parentScreen);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public GuiRenameWorld(GuiScreen guiScreen, String string) {
        void a;
        GuiRenameWorld a2;
        GuiRenameWorld guiRenameWorld = a2;
        guiRenameWorld.parentScreen = a;
        guiRenameWorld.saveName = string;
    }

    @Override
    public void initGui() {
        GuiRenameWorld a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiRenameWorld guiRenameWorld = a;
        guiRenameWorld.buttonList.clear();
        guiRenameWorld.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 96 + 12, I18n.format("selectWorld.renameButton", new Object[0])));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 100, a.width / 4 + 120 + 12, I18n.format("gui.cancel", new Object[0])));
        GuiRenameWorld guiRenameWorld2 = a;
        GuiRenameWorld guiRenameWorld3 = a;
        String a2 = guiRenameWorld2.mc.getSaveLoader().getWorldInfo(guiRenameWorld3.saveName).getGeneratorOptions();
        GuiRenameWorld guiRenameWorld4 = a;
        GuiRenameWorld guiRenameWorld5 = a;
        guiRenameWorld2.field_146583_f = new GuiTextField(2, guiRenameWorld5.fontRendererObj, guiRenameWorld5.eventButton / 2 - 100, 60, 200, 20);
        guiRenameWorld3.field_146583_f.setVisible(true);
        guiRenameWorld2.field_146583_f.writeText(a2);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiRenameWorld a4;
        GuiRenameWorld guiRenameWorld = a4;
        guiRenameWorld();
        guiRenameWorld.drawCenteredString(guiRenameWorld.fontRendererObj, I18n.format("selectWorld.renameTitle", new Object[0]), a4.eventButton / 2, 20, 0xFFFFFF);
        GuiRenameWorld guiRenameWorld2 = a4;
        guiRenameWorld2.drawString(guiRenameWorld2.fontRendererObj, I18n.format("selectWorld.enterName", new Object[0]), a4.eventButton / 2 - 100, 47, 0xA0A0A0);
        GuiRenameWorld guiRenameWorld3 = a4;
        guiRenameWorld3.field_146583_f.drawTextBox();
        super.drawScreen(a, a2, a3);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        block4: {
            GuiRenameWorld a3;
            block3: {
                a3.field_146583_f.textboxKeyTyped(a, a2);
                ((GuiButton)a3.buttonList.get((int)0)).enabled = a3.field_146583_f.getText().trim().length() > 0;
                if (a2 == 28) break block3;
                if (a2 != 156) break block4;
            }
            GuiRenameWorld guiRenameWorld = a3;
            guiRenameWorld.actionPerformed((GuiButton)guiRenameWorld.buttonList.get(0));
        }
    }

    @Override
    public void onGuiClosed() {
        GuiRenameWorld a;
        a.field_146583_f.setCursorPositionEnd();
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiRenameWorld a4;
        GuiRenameWorld guiRenameWorld = a4;
        super.mouseClicked(a, a2, a3);
        guiRenameWorld.field_146583_f.mouseClicked(a, a2, a3);
    }
}

