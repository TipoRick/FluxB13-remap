/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.I18n;

public class GuiYesNo
extends GuiScreen {
    public int parentButtonClickedId;
    public String messageLine1;
    public GuiYesNoCallback parentScreen;
    public String messageLine2;
    public String confirmButtonText;
    private final List field_175298_s;
    private int ticksUntilEnable;
    private String cancelButtonText;

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiYesNo guiYesNo;
        boolean bl;
        GuiYesNo a2;
        GuiYesNoCallback guiYesNoCallback = a2.parentScreen;
        if (a.width == 0) {
            bl = true;
            guiYesNo = a2;
        } else {
            bl = false;
            guiYesNo = a2;
        }
        guiYesNoCallback.confirmClicked(bl, guiYesNo.parentButtonClickedId);
    }

    @Override
    public void initGui() {
        GuiYesNo a;
        GuiYesNo guiYesNo = a;
        super.handleInput();
        if (--guiYesNo.ticksUntilEnable == 0) {
            Iterator iterator;
            Iterator iterator2 = iterator = a.buttonList.iterator();
            while (iterator2.hasNext()) {
                ((GuiButton)iterator.next()).enabled = true;
                iterator2 = iterator;
            }
        }
    }

    @Override
    public void updateScreen() {
        GuiYesNo a;
        a.buttonList.add(new GuiOptionButton(0, a.eventButton / 2 - 155, a.width / 6 + 96, a.messageLine1));
        a.buttonList.add(new GuiOptionButton(1, a.eventButton / 2 - 155 + 160, a.width / 6 + 96, a.confirmButtonText));
        GuiYesNo guiYesNo = a;
        guiYesNo.field_175298_s.clear();
        GuiYesNo guiYesNo2 = a;
        guiYesNo.field_175298_s.addAll(guiYesNo2.fontRendererObj.listFormattedStringToWidth(guiYesNo2.cancelButtonText, a.eventButton - 50));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        Iterator iterator;
        GuiYesNo a4;
        GuiYesNo guiYesNo = a4;
        a4();
        GuiYesNo guiYesNo2 = a4;
        guiYesNo.drawCenteredString(guiYesNo.fontRendererObj, guiYesNo2.messageLine2, guiYesNo2.eventButton / 2, 70, 0xFFFFFF);
        int a5 = 90;
        Iterator iterator2 = iterator = guiYesNo.field_175298_s.iterator();
        while (iterator2.hasNext()) {
            void a6;
            String string = (String)iterator.next();
            iterator2 = iterator;
            GuiYesNo guiYesNo3 = a4;
            guiYesNo3.drawCenteredString(a4.fontRendererObj, (String)a6, guiYesNo3.eventButton / 2, a5, 0xFFFFFF);
            a5 += a4.fontRendererObj.FONT_HEIGHT;
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    public GuiYesNo(GuiYesNoCallback guiYesNoCallback, String string, String string2, String string3, String string4, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiYesNo a6;
        GuiYesNo guiYesNo = a6;
        GuiYesNo guiYesNo2 = a6;
        GuiYesNo guiYesNo3 = a6;
        a6.field_175298_s = Lists.newArrayList();
        guiYesNo3.parentScreen = a5;
        guiYesNo3.messageLine2 = a4;
        guiYesNo2.cancelButtonText = a3;
        guiYesNo2.messageLine1 = a2;
        guiYesNo.confirmButtonText = a;
        guiYesNo.parentButtonClickedId = n;
    }

    /*
     * WARNING - void declaration
     */
    public GuiYesNo(GuiYesNoCallback guiYesNoCallback, String string, String string2, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiYesNo a5;
        GuiYesNo guiYesNo = a5;
        GuiYesNo guiYesNo2 = a5;
        a5.field_175298_s = Lists.newArrayList();
        a5.parentScreen = a4;
        guiYesNo2.messageLine2 = a3;
        guiYesNo2.cancelButtonText = a2;
        guiYesNo.parentButtonClickedId = a;
        guiYesNo.messageLine1 = I18n.format("gui.yes", new Object[0]);
        a5.confirmButtonText = I18n.format("gui.no", new Object[0]);
    }

    public void setButtonDelay(int a) {
        GuiYesNo a2;
        Iterator iterator;
        a2.ticksUntilEnable = a;
        Iterator iterator2 = iterator = a2.buttonList.iterator();
        while (iterator2.hasNext()) {
            ((GuiButton)iterator.next()).enabled = false;
            iterator2 = iterator;
        }
    }
}

