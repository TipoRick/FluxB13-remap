/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.inventory.ContainerChest;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiChest
extends GuiContainer {
    private IInventory upperChestInventory;
    private int inventoryRows;
    private static final ResourceLocation CHEST_GUI_TEXTURE = new ResourceLocation("textures/gui/container/generic_54.png");
    private IInventory lowerChestInventory;

    public IInventory getLowerChestInventory() {
        GuiChest a;
        return a.lowerChestInventory;
    }

    public GuiChest(IInventory iInventory, IInventory iInventory2) {
        GuiChest a;
        GuiChest guiChest = this;
        GuiChest guiChest2 = this;
        super(new ContainerChest(iInventory, iInventory2, Minecraft.getMinecraft().thePlayer));
        this.upperChestInventory = iInventory;
        guiChest.lowerChestInventory = iInventory2;
        guiChest.lowerChestInventory = (IInventory)false;
        int a2 = 222 - 108;
        this.inventoryRows = iInventory2.getInventoryStackLimit() / 9;
        a.touchUpX = a2 + a.inventoryRows * 18;
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiChest a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiChest guiChest = a4;
        guiChest.lastClickSlot.getTextureManager().deleteTexture(CHEST_GUI_TEXTURE);
        GuiChest guiChest2 = a4;
        int a5 = (guiChest.ignoreMouseUp - guiChest2.touchUpY) / 2;
        int a6 = (guiChest2.width - a4.touchUpX) / 2;
        GuiChest guiChest3 = a4;
        guiChest.method2949(a5, a6, 0, 0, guiChest3.touchUpY, guiChest3.inventoryRows * 18 + 17);
        guiChest.method2949(a5, a6 + a4.inventoryRows * 18 + 17, 0, 126, a4.touchUpY, 96);
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiChest a3;
        GuiChest guiChest = a3;
        guiChest.guiLeft.drawString(guiChest.lowerChestInventory.getDisplayName().getFormattedText(), 8, 6, 0x404040);
        GuiChest guiChest2 = a3;
        guiChest2.guiLeft.drawString(guiChest2.upperChestInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }
}

