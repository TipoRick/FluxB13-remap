/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateFlatWorld$Details;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiFlatPresets;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.resources.I18n;
import net.minecraft.world.gen.FlatGeneratorInfo;

public class GuiCreateFlatWorld
extends GuiScreen {
    private GuiButton field_146389_t;
    private GuiButton field_146388_u;
    private String flatWorldTitle;
    private String field_146394_i;
    private GuiCreateFlatWorld$Details createFlatWorldListSlotGui;
    private GuiButton field_146386_v;
    private String field_146391_r;
    private FlatGeneratorInfo theFlatGeneratorInfo = FlatGeneratorInfo.getDefaultFlatGenerator();
    private final GuiCreateWorld createWorldGui;

    public String func_146384_e() {
        GuiCreateFlatWorld a;
        return a.theFlatGeneratorInfo.toString();
    }

    @Override
    public void initGui() throws IOException {
        GuiCreateFlatWorld a;
        GuiCreateFlatWorld guiCreateFlatWorld = a;
        super.handleKeyboardInput();
        guiCreateFlatWorld.createFlatWorldListSlotGui.bindAmountScrolled();
    }

    @Override
    public void handleMouseInput() {
        GuiCreateFlatWorld a;
        boolean a2;
        a.field_146389_t.enabled = a2 = a.func_146382_i();
        a.field_146388_u.enabled = a2;
        a.field_146388_u.enabled = false;
        a.field_146386_v.enabled = false;
    }

    private boolean func_146382_i() {
        GuiCreateFlatWorld a;
        if (a.createFlatWorldListSlotGui.field_148228_k > -1 && a.createFlatWorldListSlotGui.field_148228_k < a.theFlatGeneratorInfo.getFlatLayers().size()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiCreateFlatWorld(GuiCreateWorld guiCreateWorld, String string) {
        void a;
        GuiCreateFlatWorld a2;
        a2.createWorldGui = a;
        a2.func_146383_a(string);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void actionPerformed(GuiButton guiButton) throws IOException {
        void a;
        GuiCreateFlatWorld guiCreateFlatWorld;
        GuiCreateFlatWorld a2;
        int a3 = a2.theFlatGeneratorInfo.getFlatLayers().size() - a2.createFlatWorldListSlotGui.field_148228_k - 1;
        if (guiButton.width == 1) {
            GuiCreateFlatWorld guiCreateFlatWorld2 = a2;
            guiCreateFlatWorld = guiCreateFlatWorld2;
            ((Minecraft)((Object)a2.field_146394_i)).displayGuiScreen(guiCreateFlatWorld2.createWorldGui);
        } else if (a.width == 0) {
            GuiCreateFlatWorld guiCreateFlatWorld3 = a2;
            guiCreateFlatWorld = guiCreateFlatWorld3;
            a2.createWorldGui.field_146328_H = guiCreateFlatWorld3.func_146384_e();
            ((Minecraft)((Object)a2.field_146394_i)).displayGuiScreen(a2.createWorldGui);
        } else if (a.width == 5) {
            GuiCreateFlatWorld guiCreateFlatWorld4 = a2;
            guiCreateFlatWorld = guiCreateFlatWorld4;
            ((Minecraft)((Object)guiCreateFlatWorld4.field_146394_i)).displayGuiScreen(new GuiFlatPresets(a2));
        } else {
            if (a.width == 4 && a2.func_146382_i()) {
                a2.theFlatGeneratorInfo.getFlatLayers().remove(a3);
                a2.createFlatWorldListSlotGui.field_148228_k = Math.min(a2.createFlatWorldListSlotGui.field_148228_k, a2.theFlatGeneratorInfo.getFlatLayers().size() - 1);
            }
            guiCreateFlatWorld = a2;
        }
        guiCreateFlatWorld.theFlatGeneratorInfo.func_82645_d();
        a2.handleMouseInput();
    }

    public void func_146375_g() {
        GuiCreateFlatWorld a;
        a.buttonList.clear();
        a.field_146391_r = I18n.format("createWorld.customize.flat.title", new Object[0]);
        a.flatWorldTitle = I18n.format("createWorld.customize.flat.tile", new Object[0]);
        a.field_146394_i = I18n.format("createWorld.customize.flat.height", new Object[0]);
        a.createFlatWorldListSlotGui = new GuiCreateFlatWorld$Details(a);
        a.field_146386_v = new GuiButton(2, a.eventButton / 2 - 154, a.width - 52, 100, 20, I18n.format("createWorld.customize.flat.addLayer", new Object[0]) + " (NYI)");
        a.buttonList.add(a.field_146386_v);
        a.field_146388_u = new GuiButton(3, a.eventButton / 2 - 50, a.width - 52, 100, 20, I18n.format("createWorld.customize.flat.editLayer", new Object[0]) + " (NYI)");
        a.buttonList.add(a.field_146388_u);
        a.field_146389_t = new GuiButton(4, a.eventButton / 2 - 155, a.width - 52, 150, 20, I18n.format("createWorld.customize.flat.removeLayer", new Object[0]));
        a.buttonList.add(a.field_146389_t);
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 - 155, a.width - 28, 150, 20, I18n.format("gui.done", new Object[0])));
        a.buttonList.add(new GuiButton(5, a.eventButton / 2 + 5, a.width - 52, 150, 20, I18n.format("createWorld.customize.presets", new Object[0])));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 + 5, a.width - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        GuiCreateFlatWorld guiCreateFlatWorld = a;
        guiCreateFlatWorld.field_146388_u.visible = false;
        guiCreateFlatWorld.field_146386_v.visible = false;
        GuiCreateFlatWorld guiCreateFlatWorld2 = a;
        guiCreateFlatWorld2.theFlatGeneratorInfo.func_82645_d();
        guiCreateFlatWorld2.handleMouseInput();
    }

    public static FlatGeneratorInfo access$400(GuiCreateFlatWorld a) {
        return a.theFlatGeneratorInfo;
    }

    public void func_146383_a(String a) {
        a.theFlatGeneratorInfo = FlatGeneratorInfo.createFlatGeneratorFromString(a);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiCreateFlatWorld a4;
        GuiCreateFlatWorld guiCreateFlatWorld = a4;
        guiCreateFlatWorld();
        guiCreateFlatWorld.createFlatWorldListSlotGui.drawScreen(a, a2, a3);
        GuiCreateFlatWorld guiCreateFlatWorld2 = a4;
        guiCreateFlatWorld.drawCenteredString(guiCreateFlatWorld.fontRendererObj, guiCreateFlatWorld2.field_146391_r, guiCreateFlatWorld2.eventButton / 2, 8, 0xFFFFFF);
        int a5 = guiCreateFlatWorld.eventButton / 2 - 92 - 16;
        guiCreateFlatWorld.drawString(guiCreateFlatWorld.fontRendererObj, a4.flatWorldTitle, a5, 32, 0xFFFFFF);
        GuiCreateFlatWorld guiCreateFlatWorld3 = a4;
        guiCreateFlatWorld.drawString(guiCreateFlatWorld.fontRendererObj, a4.field_146394_i, a5 + 2 + 213 - guiCreateFlatWorld3.fontRendererObj.getStringWidth(guiCreateFlatWorld3.field_146394_i), 32, 0xFFFFFF);
        super.drawScreen(a, a2, a3);
    }
}

