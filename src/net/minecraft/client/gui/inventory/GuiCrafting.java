/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;

public class GuiCrafting
extends GuiContainer {
    private static final ResourceLocation craftingTableGuiTextures = new ResourceLocation("textures/gui/container/crafting_table.png");

    public GuiCrafting(InventoryPlayer a, World a2) {
        a3(a, a2, BlockPos.ORIGIN);
        GuiCrafting a3;
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiCrafting a3;
        a3.guiLeft.drawString(I18n.format("container.crafting", new Object[0]), 28, 6, 0x404040);
        a3.guiLeft.drawString(I18n.format("container.inventory", new Object[0]), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiCrafting a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiCrafting guiCrafting = a4;
        guiCrafting.lastClickSlot.getTextureManager().deleteTexture(craftingTableGuiTextures);
        GuiCrafting guiCrafting2 = a4;
        int a5 = (guiCrafting.ignoreMouseUp - guiCrafting2.touchUpY) / 2;
        int a6 = (guiCrafting2.width - a4.touchUpX) / 2;
        GuiCrafting guiCrafting3 = a4;
        guiCrafting.method2949(a5, a6, 0, 0, guiCrafting3.touchUpY, guiCrafting3.touchUpX);
    }

    /*
     * WARNING - void declaration
     */
    public GuiCrafting(InventoryPlayer inventoryPlayer, World world, BlockPos blockPos) {
        super(new ContainerWorkbench((InventoryPlayer)a3, (World)a2, (BlockPos)a));
        void a;
        void a2;
        void a3;
        GuiCrafting a4;
    }
}

