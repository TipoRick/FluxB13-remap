/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.inventory;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.inventory.ContainerHorseInventory;
import net.minecraft.inventory.IInventory;
import net.minecraft.util.ResourceLocation;

public class GuiScreenHorseInventory
extends GuiContainer {
    private EntityHorse horseEntity;
    private float mousePosx;
    private float mousePosY;
    private static final ResourceLocation horseGuiTextures = new ResourceLocation("textures/gui/container/horse.png");
    private IInventory playerInventory;
    private IInventory horseInventory;

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiScreenHorseInventory a3;
        GuiScreenHorseInventory guiScreenHorseInventory = a3;
        guiScreenHorseInventory.guiLeft.drawString(guiScreenHorseInventory.horseInventory.getDisplayName().getFormattedText(), 8, 6, 0x404040);
        GuiScreenHorseInventory guiScreenHorseInventory2 = a3;
        guiScreenHorseInventory2.guiLeft.drawString(guiScreenHorseInventory2.playerInventory.getDisplayName().getFormattedText(), 8, a3.touchUpX - 96 + 2, 0x404040);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiScreenHorseInventory a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiScreenHorseInventory guiScreenHorseInventory = a4;
        guiScreenHorseInventory.mousePosY.getTextureManager().deleteTexture(horseGuiTextures);
        GuiScreenHorseInventory guiScreenHorseInventory2 = a4;
        int a5 = (guiScreenHorseInventory.ignoreMouseUp - guiScreenHorseInventory2.touchUpY) / 2;
        int a6 = (guiScreenHorseInventory2.width - a4.touchUpX) / 2;
        GuiScreenHorseInventory guiScreenHorseInventory3 = a4;
        guiScreenHorseInventory.method2949(a5, a6, 0, 0, guiScreenHorseInventory3.touchUpY, guiScreenHorseInventory3.touchUpX);
        if (guiScreenHorseInventory.horseEntity.allowLeashing()) {
            a4.method2949(a5 + 79, a6 + 17, 0, a4.touchUpX, 90, 54);
        }
        if (a4.horseEntity.isHorseSaddled()) {
            a4.method2949(a5 + 7, a6 + 35, 0, a4.touchUpX + 54, 18, 18);
        }
        GuiInventory.drawEntityOnScreen(a5 + 51, a6 + 60, 17, (float)(a5 + 51) - a4.mousePosY, (float)(a6 + 75 - 50) - a4.mousePosx, a4.horseEntity);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        GuiScreenHorseInventory a2;
        void a3;
        void a4;
        a2.mousePosY = (float)a4;
        a2.mousePosx = (float)a3;
        super.drawScreen(n, (int)a3, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenHorseInventory(IInventory iInventory, IInventory iInventory2, EntityHorse entityHorse) {
        void a;
        void a2;
        void a3;
        GuiScreenHorseInventory a4;
        GuiScreenHorseInventory guiScreenHorseInventory = a4;
        GuiScreenHorseInventory guiScreenHorseInventory2 = a4;
        super(new ContainerHorseInventory((IInventory)a3, (IInventory)a2, (EntityHorse)a, Minecraft.getMinecraft().thePlayer));
        guiScreenHorseInventory2.playerInventory = a3;
        guiScreenHorseInventory2.horseInventory = a2;
        guiScreenHorseInventory.horseEntity = a;
        guiScreenHorseInventory.horseInventory = (IInventory)false;
    }
}

