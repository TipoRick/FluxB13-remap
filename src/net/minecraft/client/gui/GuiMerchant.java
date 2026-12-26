/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.ArrayList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMerchant$MerchantButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.IMerchant;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerMerchant;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.village.MerchantRecipe;
import net.minecraft.village.MerchantRecipeList;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiMerchant
extends GuiContainer {
    private IMerchant merchant;
    private static final ResourceLocation MERCHANT_GUI_TEXTURE;
    private GuiMerchant$MerchantButton nextButton;
    private int selectedMerchantRecipe;
    private static final Logger logger;
    private IChatComponent chatComponent;
    private GuiMerchant$MerchantButton previousButton;

    @Override
    public void initGui() {
        GuiMerchant a;
        GuiMerchant guiMerchant = a;
        super.initGui();
        GuiMerchant guiMerchant2 = a;
        int a2 = (guiMerchant.ignoreMouseUp - guiMerchant2.touchUpY) / 2;
        int a3 = (guiMerchant2.width - a.touchUpX) / 2;
        a.previousButton = new GuiMerchant$MerchantButton(1, a2 + 120 + 27, a3 + 24 - 1, true);
        guiMerchant.guiTop.add(a.previousButton);
        a.nextButton = new GuiMerchant$MerchantButton(2, a2 + 36 - 19, a3 + 24 - 1, false);
        a.guiTop.add(a.nextButton);
        GuiMerchant guiMerchant3 = a;
        guiMerchant3.previousButton.enabled = false;
        guiMerchant3.nextButton.enabled = false;
    }

    public static ResourceLocation access$000() {
        return MERCHANT_GUI_TEXTURE;
    }

    @Override
    public void updateScreen() {
        GuiMerchant a;
        GuiMerchant guiMerchant = a;
        super.updateDragSplitting();
        MerchantRecipeList a2 = guiMerchant.merchant.getRecipes(((Minecraft)((Object)a.MERCHANT_GUI_TEXTURE)).thePlayer);
        if (a2 != null) {
            a.previousButton.enabled = a.selectedMerchantRecipe < a2.size() - 1;
            a.nextButton.enabled = a.selectedMerchantRecipe > 0;
        }
    }

    @Override
    public void drawGuiContainerForegroundLayer(int n, int n2) {
        GuiMerchant a;
        GuiMerchant guiMerchant = this;
        String a2 = guiMerchant.chatComponent.getFormattedText();
        GuiMerchant guiMerchant2 = a;
        guiMerchant.guiLeft.drawString(a2, guiMerchant2.touchUpY / 2 - a.guiLeft.getStringWidth(a2) / 2, 6, 0x404040);
        guiMerchant2.guiLeft.drawString(I18n.format("container.inventory", new Object[0]), 8, a.touchUpX - 96 + 2, 0x404040);
    }

    static {
        logger = LogManager.getLogger();
        MERCHANT_GUI_TEXTURE = new ResourceLocation("textures/gui/container/villager.png");
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        block4: {
            block6: {
                GuiMerchant a4;
                block9: {
                    MerchantRecipe a5;
                    block8: {
                        ItemStack a6;
                        block7: {
                            ItemStack a7;
                            block5: {
                                GuiMerchant guiMerchant = a4;
                                super.drawScreen(a, a2, a3);
                                MerchantRecipeList a8 = guiMerchant.merchant.getRecipes(((Minecraft)((Object)a4.MERCHANT_GUI_TEXTURE)).thePlayer);
                                if (a8 == null || a8.isEmpty()) break block4;
                                GuiMerchant guiMerchant2 = a4;
                                GuiMerchant guiMerchant3 = a4;
                                int a9 = (guiMerchant2.ignoreMouseUp - guiMerchant3.touchUpY) / 2;
                                int a10 = (guiMerchant2.width - a4.touchUpX) / 2;
                                a5 = (MerchantRecipe)a8.get(guiMerchant3.selectedMerchantRecipe);
                                ItemStack a11 = a5.getItemToSell();
                                a7 = a5.getSecondItemToBuy();
                                a6 = a5.getItemToBuy();
                                GlStateManager.disableRescaleNormal();
                                RenderHelper.disableStandardItemLighting();
                                GlStateManager.disableAlpha();
                                GlStateManager.enableAlpha();
                                GlStateManager.disableColorLogic();
                                GlStateManager.enableColorLogic();
                                GuiMerchant guiMerchant4 = a4;
                                guiMerchant4.logger.zLevel = 100.0f;
                                guiMerchant4.logger.renderItemIntoGUI(a11, a9 + 36, a10 + 24);
                                guiMerchant4.logger.renderItemOverlays(a4.guiLeft, a11, a9 + 36, a10 + 24);
                                if (a7 != null) {
                                    GuiMerchant guiMerchant5 = a4;
                                    guiMerchant5.logger.renderItemIntoGUI(a7, a9 + 62, a10 + 24);
                                    guiMerchant5.logger.renderItemOverlays(a4.guiLeft, a7, a9 + 62, a10 + 24);
                                }
                                GuiMerchant guiMerchant6 = a4;
                                guiMerchant6.logger.renderItemIntoGUI(a6, a9 + 120, a10 + 24);
                                guiMerchant6.logger.renderItemOverlays(a4.guiLeft, a6, a9 + 120, a10 + 24);
                                a4.logger.zLevel = 0.0f;
                                GlStateManager.disableAlpha();
                                if (!a4.isPointInRegion(36, 24, 16, 16, a, a2) || a11 == null) break block5;
                                a4.renderToolTip(a11, a, a2);
                                break block6;
                            }
                            if (a7 == null) break block7;
                            if (!a4.isPointInRegion(62, 24, 16, 16, a, a2) || a7 == null) break block7;
                            a4.renderToolTip(a7, a, a2);
                            break block6;
                        }
                        if (a6 == null) break block8;
                        if (!a4.isPointInRegion(120, 24, 16, 16, a, a2) || a6 == null) break block8;
                        a4.renderToolTip(a6, a, a2);
                        break block6;
                    }
                    if (!a5.hasSecondItemToBuy()) break block6;
                    if (a4.isPointInRegion(83, 21, 28, 21, a, a2)) break block9;
                    if (!a4.isPointInRegion(83, 51, 28, 21, a, a2)) break block6;
                }
                a4.drawCreativeTabHoveringText(I18n.format("merchant.deprecated", new Object[0]), a, a2);
            }
            GlStateManager.pushMatrix();
            GlStateManager.enableColorLogic();
            GlStateManager.disableLighting();
            RenderHelper.enableGUIStandardItemLighting();
        }
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        boolean bl;
        Object a2;
        GuiMerchant a3;
        boolean a4 = false;
        if (a == a3.previousButton) {
            GuiMerchant guiMerchant = a3;
            ++guiMerchant.selectedMerchantRecipe;
            a2 = guiMerchant.merchant.getRecipes(((Minecraft)((Object)a3.MERCHANT_GUI_TEXTURE)).thePlayer);
            if (a2 != null && a3.selectedMerchantRecipe >= ((ArrayList)a2).size()) {
                a3.selectedMerchantRecipe = ((ArrayList)a2).size() - 1;
            }
            bl = a4 = true;
        } else {
            if (a == a3.nextButton) {
                GuiMerchant guiMerchant = a3;
                --guiMerchant.selectedMerchantRecipe;
                if (guiMerchant.selectedMerchantRecipe < 0) {
                    a3.selectedMerchantRecipe = 0;
                }
                a4 = true;
            }
            bl = a4;
        }
        if (bl) {
            ((ContainerMerchant)a3.inventorySlots).setCurrentRecipeIndex(a3.selectedMerchantRecipe);
            a2 = new PacketBuffer(Unpooled.buffer());
            ((PacketBuffer)((Object)a2)).writeInt(a3.selectedMerchantRecipe);
            ((Minecraft)((Object)a3.MERCHANT_GUI_TEXTURE)).getNetHandler().addToSendQueue(new C17PacketCustomPayload("MC|TrSel", (PacketBuffer)((Object)a2)));
        }
    }

    /*
     * WARNING - void declaration
     */
    public GuiMerchant(InventoryPlayer inventoryPlayer, IMerchant iMerchant, World world) {
        void a;
        void a2;
        void a3;
        GuiMerchant a4;
        GuiMerchant guiMerchant = a4;
        super(new ContainerMerchant((InventoryPlayer)a3, (IMerchant)a2, (World)a));
        guiMerchant.merchant = a2;
        guiMerchant.chatComponent = iMerchant.getDisplayName();
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiMerchant a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiMerchant guiMerchant = a4;
        ((Minecraft)((Object)guiMerchant.MERCHANT_GUI_TEXTURE)).getTextureManager().deleteTexture(MERCHANT_GUI_TEXTURE);
        GuiMerchant guiMerchant2 = a4;
        int a5 = (guiMerchant.ignoreMouseUp - guiMerchant2.touchUpY) / 2;
        int a6 = (guiMerchant2.width - a4.touchUpX) / 2;
        GuiMerchant guiMerchant3 = a4;
        guiMerchant.method2949(a5, a6, 0, 0, guiMerchant3.touchUpY, guiMerchant3.touchUpX);
        MerchantRecipeList a7 = guiMerchant.merchant.getRecipes(((Minecraft)((Object)a4.MERCHANT_GUI_TEXTURE)).thePlayer);
        if (a7 != null && !a7.isEmpty()) {
            int a8 = a4.selectedMerchantRecipe;
            if (a8 < 0 || a8 >= a7.size()) {
                return;
            }
            if (((MerchantRecipe)a7.get(a8)).hasSecondItemToBuy()) {
                GuiMerchant guiMerchant4 = a4;
                GuiMerchant guiMerchant5 = a4;
                ((Minecraft)((Object)guiMerchant5.MERCHANT_GUI_TEXTURE)).getTextureManager().deleteTexture(MERCHANT_GUI_TEXTURE);
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.disableAlpha();
                GuiMerchant guiMerchant6 = a4;
                guiMerchant4.method2949(guiMerchant5.guiTop + 83, guiMerchant6.xSize + 21, 212, 0, 28, 21);
                guiMerchant4.method2949(guiMerchant6.guiTop + 83, a4.xSize + 51, 212, 0, 28, 21);
            }
        }
    }

    public IMerchant getMerchant() {
        GuiMerchant a;
        return a.merchant;
    }
}

