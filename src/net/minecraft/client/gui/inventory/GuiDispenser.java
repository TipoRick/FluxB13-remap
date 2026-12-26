/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerDispenser;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiDispenser
extends GuiContainer {
    public IInventory dispenserInventory;
    private static final ResourceLocation dispenserGuiTextures = new ResourceLocation("textures/gui/container/dispenser.png");
    private final InventoryPlayer playerInventory;

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiDispenser a3;
        GuiDispenser guiDispenser = a3;
        String a4 = guiDispenser.dispenserInventory.getDisplayName().getFormattedText();
        String string = a4;
        guiDispenser.guiLeft.drawString(string, a3.touchUpY / 2 - a3.guiLeft.getStringWidth(string) / 2, 6, 0x404040);
        GuiDispenser guiDispenser2 = a3;
        guiDispenser2.guiLeft.drawString(guiDispenser2.playerInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiDispenser a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiDispenser guiDispenser = a4;
        guiDispenser.lastClickSlot.getTextureManager().deleteTexture(dispenserGuiTextures);
        GuiDispenser guiDispenser2 = a4;
        int a5 = (guiDispenser.ignoreMouseUp - guiDispenser2.touchUpY) / 2;
        int a6 = (guiDispenser2.width - a4.touchUpX) / 2;
        GuiDispenser guiDispenser3 = a4;
        guiDispenser.method2949(a5, a6, 0, 0, guiDispenser3.touchUpY, guiDispenser3.touchUpX);
    }

    /*
     * WARNING - void declaration
     */
    public GuiDispenser(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        void a;
        void a2;
        GuiDispenser a3;
        GuiDispenser guiDispenser = a3;
        super(new ContainerDispenser((IInventory)a2, (IInventory)a));
        guiDispenser.playerInventory = a2;
        guiDispenser.dispenserInventory = iInventory;
    }
}

