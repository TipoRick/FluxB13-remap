/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerHopper;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiHopper
extends GuiContainer {
    private IInventory playerInventory;
    private static final ResourceLocation HOPPER_GUI_TEXTURE = new ResourceLocation("textures/gui/container/hopper.png");
    private IInventory hopperInventory;

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiHopper a3;
        GuiHopper guiHopper = a3;
        guiHopper.guiLeft.drawString(guiHopper.hopperInventory.getDisplayName().getFormattedText(), 8, 6, 0x404040);
        GuiHopper guiHopper2 = a3;
        guiHopper2.guiLeft.drawString(guiHopper2.playerInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiHopper a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiHopper guiHopper = a4;
        guiHopper.lastClickSlot.getTextureManager().deleteTexture(HOPPER_GUI_TEXTURE);
        GuiHopper guiHopper2 = a4;
        int a5 = (guiHopper.ignoreMouseUp - guiHopper2.touchUpY) / 2;
        int a6 = (guiHopper2.width - a4.touchUpX) / 2;
        GuiHopper guiHopper3 = a4;
        guiHopper.method2949(a5, a6, 0, 0, guiHopper3.touchUpY, guiHopper3.touchUpX);
    }

    /*
     * WARNING - void declaration
     */
    public GuiHopper(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        void a;
        void a2;
        GuiHopper a3;
        GuiHopper guiHopper = a3;
        GuiHopper guiHopper2 = a3;
        super(new ContainerHopper((InventoryPlayer)a2, (IInventory)a, Minecraft.getMinecraft().thePlayer));
        guiHopper2.playerInventory = a2;
        guiHopper2.hopperInventory = a;
        guiHopper.hopperInventory = (IInventory)false;
        guiHopper.touchUpX = 133;
    }
}

