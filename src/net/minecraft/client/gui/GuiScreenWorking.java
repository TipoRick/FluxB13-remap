/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.util.IProgressUpdate;

public class GuiScreenWorking
extends GuiScreen
implements IProgressUpdate {
    private String field_146591_a;
    private int progress;
    private boolean doneWorking = true;
    private String field_146589_f;

    /*
     * WARNING - void declaration
     */
    @Override
    public void displaySavingString(String string) {
        GuiScreenWorking a;
        void a2;
        a.field_146589_f = a2;
        a.displayLoadingString("Working...");
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiScreenWorking a4;
        if (a4.doneWorking) {
            if (!a4.mc.func_181540_al()) {
                a4.mc.displayGuiScreen(null);
                return;
            }
        } else {
            GuiScreenWorking guiScreenWorking = a4;
            guiScreenWorking();
            GuiScreenWorking guiScreenWorking2 = a4;
            guiScreenWorking2.drawCenteredString(guiScreenWorking.fontRendererObj, a4.field_146589_f, guiScreenWorking2.eventButton / 2, 70, 0xFFFFFF);
            guiScreenWorking.drawCenteredString(guiScreenWorking.fontRendererObj, new StringBuilder().insert(0, a4.field_146591_a).append(" ").append(a4.progress).append("%").toString(), a4.eventButton / 2, 90, 0xFFFFFF);
            super.drawScreen(a, a2, a3);
        }
    }

    @Override
    public void resetProgressAndMessage(String a) {
        GuiScreenWorking a2;
        a2.displaySavingString(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void displayLoadingString(String string) {
        GuiScreenWorking a;
        void a2;
        a.field_146591_a = a2;
        a.setLoadingProgress(0);
    }

    @Override
    public void setLoadingProgress(int a) {
        a.progress = a;
    }

    @Override
    public void setDoneWorking() {
        GuiScreenWorking a;
        GuiScreenWorking guiScreenWorking = a;
        super.handleMouseInput();
        guiScreenWorking.field_146589_f = "";
        guiScreenWorking.field_146591_a = "";
    }
}

