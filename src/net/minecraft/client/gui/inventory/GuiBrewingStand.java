/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerBrewingStand;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiBrewingStand
extends GuiContainer {
    private static final ResourceLocation brewingStandGuiTextures = new ResourceLocation("textures/gui/container/brewing_stand.png");
    private final InventoryPlayer playerInventory;
    private IInventory tileBrewingStand;

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiBrewingStand a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiBrewingStand guiBrewingStand = a4;
        guiBrewingStand.lastClickSlot.getTextureManager().deleteTexture(brewingStandGuiTextures);
        GuiBrewingStand guiBrewingStand2 = a4;
        int a5 = (guiBrewingStand.ignoreMouseUp - guiBrewingStand2.touchUpY) / 2;
        int a6 = (guiBrewingStand2.width - a4.touchUpX) / 2;
        GuiBrewingStand guiBrewingStand3 = a4;
        guiBrewingStand.method2949(a5, a6, 0, 0, guiBrewingStand3.touchUpY, guiBrewingStand3.touchUpX);
        int a7 = guiBrewingStand.tileBrewingStand.getField(0);
        if (a7 > 0) {
            int n;
            int a8 = (int)(28.0f * (1.0f - (float)a7 / 400.0f));
            if (a8 > 0) {
                a4.method2949(a5 + 97, a6 + 16, 176, 0, 9, a8);
            }
            switch (a7 / 2 % 7) {
                case 0: {
                    n = a8 = 29;
                    break;
                }
                case 1: {
                    n = a8 = 24;
                    break;
                }
                case 2: {
                    n = a8 = 20;
                    break;
                }
                case 3: {
                    n = a8 = 16;
                    break;
                }
                case 4: {
                    n = a8 = 11;
                    break;
                }
                case 5: {
                    n = a8 = 6;
                    break;
                }
                case 6: {
                    a8 = 0;
                }
                default: {
                    n = a8;
                }
            }
            if (n > 0) {
                a4.method2949(a5 + 65, a6 + 14 + 29 - a8, 185, 29 - a8, 12, a8);
            }
        }
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiBrewingStand a3;
        GuiBrewingStand guiBrewingStand = a3;
        String a4 = guiBrewingStand.tileBrewingStand.getDisplayName().getFormattedText();
        String string = a4;
        guiBrewingStand.guiLeft.drawString(string, a3.touchUpY / 2 - a3.guiLeft.getStringWidth(string) / 2, 6, 0x404040);
        GuiBrewingStand guiBrewingStand2 = a3;
        guiBrewingStand2.guiLeft.drawString(guiBrewingStand2.playerInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    /*
     * WARNING - void declaration
     */
    public GuiBrewingStand(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        void a;
        void a2;
        GuiBrewingStand a3;
        GuiBrewingStand guiBrewingStand = a3;
        super(new ContainerBrewingStand((InventoryPlayer)a2, (IInventory)a));
        guiBrewingStand.playerInventory = a2;
        guiBrewingStand.tileBrewingStand = iInventory;
    }
}

