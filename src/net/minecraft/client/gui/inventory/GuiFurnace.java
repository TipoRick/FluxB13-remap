/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerFurnace;
import net.minecraft.inventory.IInventory;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.util.ResourceLocation;

public class GuiFurnace
extends GuiContainer {
    private IInventory tileFurnace;
    private final InventoryPlayer playerInventory;
    private static final ResourceLocation furnaceGuiTextures = new ResourceLocation("textures/gui/container/furnace.png");

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiFurnace a3;
        GuiFurnace guiFurnace = a3;
        String a4 = guiFurnace.tileFurnace.getDisplayName().getFormattedText();
        String string = a4;
        guiFurnace.guiLeft.drawString(string, a3.touchUpY / 2 - a3.guiLeft.getStringWidth(string) / 2, 6, 0x404040);
        GuiFurnace guiFurnace2 = a3;
        guiFurnace2.guiLeft.drawString(guiFurnace2.playerInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    /*
     * WARNING - void declaration
     */
    public GuiFurnace(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        void a;
        void a2;
        GuiFurnace a3;
        GuiFurnace guiFurnace = a3;
        super(new ContainerFurnace((InventoryPlayer)a2, (IInventory)a));
        guiFurnace.playerInventory = a2;
        guiFurnace.tileFurnace = iInventory;
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        int a4;
        GuiFurnace a5;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiFurnace guiFurnace = a5;
        guiFurnace.lastClickSlot.getTextureManager().deleteTexture(furnaceGuiTextures);
        GuiFurnace guiFurnace2 = a5;
        int a6 = (guiFurnace.ignoreMouseUp - guiFurnace2.touchUpY) / 2;
        int a7 = (guiFurnace2.width - a5.touchUpX) / 2;
        GuiFurnace guiFurnace3 = a5;
        guiFurnace.method2949(a6, a7, 0, 0, guiFurnace3.touchUpY, guiFurnace3.touchUpX);
        if (TileEntityFurnace.isBurning(guiFurnace.tileFurnace)) {
            GuiFurnace guiFurnace4 = a5;
            a4 = guiFurnace4.getBurnLeftScaled(13);
            guiFurnace4.method2949(a6 + 56, a7 + 36 + 12 - a4, 176, 12 - a4, 14, a4 + 1);
        }
        GuiFurnace guiFurnace5 = a5;
        a4 = guiFurnace5.getCookProgressScaled(24);
        guiFurnace5.method2949(a6 + 79, a7 + 34, 176, 14, a4 + 1, 16);
    }

    private int getCookProgressScaled(int a) {
        GuiFurnace a2;
        GuiFurnace guiFurnace = a2;
        int a3 = guiFurnace.tileFurnace.getField(2);
        int a4 = guiFurnace.tileFurnace.getField(3);
        if (a4 != 0 && a3 != 0) {
            return a3 * a / a4;
        }
        return 0;
    }

    private int getBurnLeftScaled(int a) {
        GuiFurnace a2;
        int a3 = a2.tileFurnace.getField(1);
        if (a3 == 0) {
            a3 = 200;
        }
        return a2.tileFurnace.getField(0) * a / a3;
    }
}

