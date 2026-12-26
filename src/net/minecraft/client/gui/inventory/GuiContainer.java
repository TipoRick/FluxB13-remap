/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui.inventory;

import com.google.common.collect.Sets;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;

public abstract class GuiContainer
extends GuiScreen {
    private ItemStack draggedStack;
    private long returningStackTime;
    public int xSize;
    private Slot theSlot;
    private long dragItemDropDelay;
    private Slot clickedSlot;
    private ItemStack returningStack;
    private Slot returningStackDestSlot;
    public static final ResourceLocation inventoryBackground = new ResourceLocation("textures/gui/container/inventory.png");
    private int ySize;
    public Container inventorySlots;
    private Slot currentDragTargetSlot;
    private boolean isRightMouseClick;
    public final Set dragSplittingSlots;
    private int guiLeft;
    public int guiTop;
    private boolean dragSplitting;
    public int touchUpX;
    public int touchUpY;
    private boolean ignoreMouseUp;
    private int dragSplittingLimit;
    private int dragSplittingButton;
    private int dragSplittingRemnant;
    private Slot lastClickSlot;
    private ItemStack shiftClickedSlot;
    private int lastClickButton;
    private long lastClickTime;
    public boolean doubleClick;

    @Override
    public void initGui() {
        GuiContainer a;
        GuiContainer guiContainer = a;
        super.initGui();
        GuiContainer guiContainer2 = a;
        ((Minecraft)((Object)guiContainer.lastClickSlot)).thePlayer.inventoryContainer = guiContainer2.inventorySlots;
        guiContainer.guiTop = (guiContainer2.ignoreMouseUp - a.touchUpY) / 2;
        guiContainer.xSize = (guiContainer.width - a.touchUpX) / 2;
    }

    /*
     * WARNING - void declaration
     */
    public GuiContainer(Container container) {
        void a;
        GuiContainer a2;
        GuiContainer guiContainer = a2;
        GuiContainer guiContainer2 = a2;
        guiContainer2.touchUpY = 176;
        guiContainer2.touchUpX = 166;
        guiContainer2.dragSplittingSlots = Sets.newHashSet();
        guiContainer.inventorySlots = a;
        guiContainer.dragSplitting = true;
    }

    public abstract void drawGuiContainerBackgroundLayer(float var1, int var2, int var3);

    private void drawItemStack(ItemStack a, int a2, int a3, String a4) {
        GuiContainer a5;
        GlStateManager.translate(0.0f, 0.0f, 32.0f);
        GuiContainer guiContainer = a5;
        guiContainer.doubleClick = 200.0f;
        guiContainer.lastClickTime.zLevel = 200.0f;
        guiContainer.lastClickTime.renderItemIntoGUI(a, a2, a3);
        guiContainer.lastClickTime.renderItemOverlayIntoGUI((FontRenderer)a5.guiLeft, a, a2, a3 - (a5.draggedStack == null ? 0 : 8), a4);
        GuiContainer guiContainer2 = a5;
        guiContainer2.doubleClick = 0.0f;
        guiContainer2.lastClickTime.zLevel = 0.0f;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        int a4;
        int a5;
        ItemStack a6;
        int a7;
        GuiContainer a8;
        GuiContainer guiContainer = a8;
        guiContainer();
        int a9 = guiContainer.guiTop;
        int a10 = guiContainer.xSize;
        guiContainer.drawGuiContainerBackgroundLayer(a3, a, a2);
        GlStateManager.enableCull();
        RenderHelper.<clinit>();
        GlStateManager.disableAlpha();
        GlStateManager.enableColorMaterial();
        super.drawScreen(a, a2, a3);
        RenderHelper.disableStandardItemLighting();
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(a9, a10, 0.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.enableAlpha();
        guiContainer.currentDragTargetSlot = null;
        int a11 = 240;
        int a12 = 240;
        OpenGlHelper.setLightmapTextureCoords(OpenGlHelper.GL_FB_INCOMPLETE_READ_BUFFER, (float)a11 / 1.0f, (float)a12 / 1.0f);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        int n = a7 = 0;
        while (n < a8.inventorySlots.crafters.size()) {
            Slot slot = (Slot)a8.inventorySlots.crafters.get(a7);
            GuiContainer guiContainer2 = a8;
            guiContainer2.drawSlot((Slot)((Object)a6));
            if (guiContainer2.isMouseOverSlot(slot, a, a2) && ((Slot)((Object)a6)).canBeHovered()) {
                Object object = a8.currentDragTargetSlot = a6;
                GlStateManager.disableAlpha();
                GlStateManager.enableColorMaterial();
                a5 = ((Slot)object).slotIndex;
                int n2 = ((Slot)object).yDisplayPosition;
                GlStateManager.colorMask(true, true, true, false);
                int n3 = a5;
                a8.drawTexturedModalRect(n3, a4, n3 + 16, a4 + 16, -2130706433, -2130706433);
                GlStateManager.colorMask(true, true, true, true);
                GlStateManager.enableColorLogic();
                GlStateManager.disableLighting();
            }
            n = ++a7;
        }
        RenderHelper.<clinit>();
        GuiContainer guiContainer3 = a8;
        guiContainer3.drawGuiContainerForegroundLayer(a, a2);
        RenderHelper.disableStandardItemLighting();
        InventoryPlayer a22 = ((Minecraft)((Object)guiContainer3.lastClickSlot)).thePlayer.inventory;
        ItemStack itemStack = a6 = guiContainer3.draggedStack == null ? a22.getCurrentItem() : a8.draggedStack;
        if (a6 != null) {
            GuiContainer guiContainer4;
            a5 = 8;
            a4 = a8.draggedStack == null ? 8 : 16;
            String a13 = null;
            if (a8.draggedStack != null && a8.isRightMouseClick) {
                a6 = a6.copy();
                guiContainer4 = a8;
                a6.itemDamage = MathHelper.ceiling_float_int((float)a6.itemDamage / 2.0f);
            } else {
                if (a8.doubleClick) {
                    if (a8.dragSplittingSlots.size() > 1) {
                        a6 = a6.copy();
                        a6.itemDamage = a8.dragSplittingRemnant;
                        if (a6.itemDamage == 0) {
                            a13 = new StringBuilder().insert(0, "").append((Object)EnumChatFormatting.DARK_GRAY).append("0").toString();
                        }
                    }
                }
                guiContainer4 = a8;
            }
            guiContainer4.drawItemStack(a6, a - a9 - a5, a2 - a10 - a4, a13);
        }
        if (a8.returningStack != null) {
            float f;
            float a14 = (float)(Minecraft.getSystemTime() - a8.returningStackTime) / 100.0f;
            if (f >= 1.0f) {
                a14 = 1.0f;
                a8.returningStack = null;
            }
            GuiContainer guiContainer5 = a8;
            GuiContainer guiContainer6 = a8;
            a4 = guiContainer5.lastClickSlot.slotIndex - guiContainer6.dragSplittingLimit;
            int a15 = guiContainer5.lastClickSlot.yDisplayPosition - a8.ySize;
            int a16 = guiContainer6.dragSplittingLimit + (int)((float)a4 * a14);
            int a17 = guiContainer5.ySize + (int)((float)a15 * a14);
            guiContainer5.drawItemStack(guiContainer5.returningStack, a16, a17, null);
        }
        GlStateManager.pushMatrix();
        if (a22.getCurrentItem() == null && a8.currentDragTargetSlot != null && a8.currentDragTargetSlot.getHasStack()) {
            GuiContainer guiContainer7 = a8;
            ItemStack a18 = guiContainer7.currentDragTargetSlot.getStack();
            guiContainer7.renderToolTip(a18, a, a2);
        }
        GlStateManager.enableColorLogic();
        GlStateManager.disableLighting();
        RenderHelper.enableGUIStandardItemLighting();
    }

    private void drawSlot(Slot a) {
        String a2;
        String a3;
        boolean a4;
        GuiContainer a5;
        boolean a6;
        ItemStack a7;
        int a8;
        int a9;
        block6: {
            GuiContainer guiContainer;
            block7: {
                block8: {
                    ItemStack a10;
                    block5: {
                        Slot slot = a;
                        a9 = slot.slotIndex;
                        a8 = slot.yDisplayPosition;
                        a7 = slot.getStack();
                        a6 = false;
                        a4 = slot == a5.returningStackDestSlot && a5.draggedStack != null && !a5.isRightMouseClick;
                        a10 = ((Minecraft)((Object)a5.lastClickSlot)).thePlayer.inventory.getCurrentItem();
                        a3 = null;
                        if (a != a5.returningStackDestSlot || a5.draggedStack == null || !a5.isRightMouseClick || a7 == null) break block5;
                        a7 = a7.copy();
                        guiContainer = a5;
                        a7.itemDamage /= 2;
                        break block6;
                    }
                    if (!a5.doubleClick || !a5.dragSplittingSlots.contains(a) || a10 == null) break block7;
                    if (a5.dragSplittingSlots.size() == 1) {
                        return;
                    }
                    if (!Container.canAddItemToSlot(a, a10, true) || !a5.inventorySlots.canDragIntoSlot(a)) break block8;
                    a7 = a10.copy();
                    a6 = true;
                    GuiContainer guiContainer2 = a5;
                    Container.computeStackSize(guiContainer2.dragSplittingSlots, guiContainer2.lastClickButton, a7, a.getStack() == null ? 0 : a.getStack().itemDamage);
                    if (a7.itemDamage > a7.getMaxDamage()) {
                        a3 = (Object)((Object)EnumChatFormatting.DARK_GRAY) + "" + a7.getMaxDamage();
                        a7.itemDamage = a7.getMaxDamage();
                    }
                    if (a7.itemDamage <= a.getItemStackLimit(a7)) break block7;
                    a3 = (Object)((Object)EnumChatFormatting.DARK_GRAY) + "" + a.getItemStackLimit(a7);
                    guiContainer = a5;
                    a7.itemDamage = a.getItemStackLimit(a7);
                    break block6;
                }
                a5.dragSplittingSlots.remove(a);
                a5.onGuiClosed();
            }
            guiContainer = a5;
        }
        guiContainer.doubleClick = 100.0f;
        a5.lastClickTime.zLevel = 100.0f;
        if (a7 == null && (a2 = a.getSlotTexture()) != null) {
            GuiContainer guiContainer = a5;
            TextureAtlasSprite a11 = ((Minecraft)((Object)guiContainer.lastClickSlot)).getTextureMapBlocks().method1981(a2);
            GlStateManager.disableAlpha();
            ((Minecraft)((Object)guiContainer.lastClickSlot)).getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
            guiContainer.drawTexturedModalRect(a9, a8, a11, 16, 16);
            GlStateManager.enableColorLogic();
            a4 = true;
        }
        if (!a4) {
            if (a6) {
                int n = a9;
                GuiContainer.drawRect(n, a8, n + 16, a8 + 16, -2130706433);
            }
            GlStateManager.disableLighting();
            GuiContainer guiContainer = a5;
            guiContainer.lastClickTime.renderItemIntoGUI(a7, a9, a8);
            guiContainer.lastClickTime.renderItemOverlayIntoGUI((FontRenderer)a5.guiLeft, a7, a9, a8, a3);
        }
        a5.lastClickTime.zLevel = 0.0f;
        a5.doubleClick = 0.0f;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void mouseClicked(int a, int a, int a) {
        block20: {
            block23: {
                block25: {
                    block24: {
                        block21: {
                            block22: {
                                block19: {
                                    v0 = a;
                                    a = v0.getSlotAtPosition(a, a);
                                    a = v0.guiTop;
                                    a = v0.xSize;
                                    a = a < a || a < a || a >= a + a.touchUpY || a >= a + a.touchUpX;
                                    a = -1;
                                    if (a != null) {
                                        a = a.slotNumber;
                                    }
                                    if (a) {
                                        a = -999;
                                    }
                                    if (!a.ignoreMouseUp || a == null || a != 0 || !a.inventorySlots.canMergeSlot(null, a)) break block19;
                                    if (GuiContainer.doesGuiPauseGame()) {
                                        if (a != null && a.inventory != null && a.shiftClickedSlot != null) {
                                            for (Slot a : a.inventorySlots.crafters) {
                                                if (a == null || !a.canTakeStack(a.lastClickSlot.thePlayer) || !a.getHasStack() || a.inventory != a.inventory) continue;
                                                if (!Container.canAddItemToSlot(a, a.shiftClickedSlot, true)) continue;
                                                v1 = a;
                                                a.handleMouseClick(v1, v1.slotNumber, a, 1);
                                            }
                                        }
                                    } else {
                                        a.handleMouseClick(a, a, a, 6);
                                    }
                                    v2 = a;
                                    v3 = a;
                                    v3.ignoreMouseUp = false;
                                    v3.dragItemDropDelay = 0L;
                                    break block20;
                                }
                                if (a.doubleClick && a.guiLeft != a) {
                                    a.doubleClick = false;
                                    a.dragSplittingSlots.clear();
                                    a.dragSplitting = true;
                                    return;
                                }
                                if (a.dragSplitting) {
                                    a.dragSplitting = false;
                                    return;
                                }
                                if (a.returningStackDestSlot == null || !a.lastClickSlot.gameSettings.flag21) break block21;
                                if (a == 0) break block22;
                                if (a != 1) break block23;
                            }
                            if (a.draggedStack == null && a != a.returningStackDestSlot) {
                                a.draggedStack = a.returningStackDestSlot.getStack();
                            }
                            a = Container.canAddItemToSlot(a, a.draggedStack, false);
                            if (a != -1 && a.draggedStack != null && a) {
                                v4 = a;
                                v5 = a;
                                v4.handleMouseClick(v5.returningStackDestSlot, v5.returningStackDestSlot.slotNumber, a, 0);
                                v4.handleMouseClick(a, a, 0, 0);
                                if (v4.lastClickSlot.thePlayer.inventory.getCurrentItem() != null) {
                                    v6 = a;
                                    a.handleMouseClick(v6.returningStackDestSlot, v6.returningStackDestSlot.slotNumber, a, 0);
                                    v7 = a;
                                    v8 = v7;
                                    a.dragSplittingLimit = a - a;
                                    v7.ySize = a - a;
                                    v7.lastClickSlot = a.returningStackDestSlot;
                                    v7.returningStack = v7.draggedStack;
                                    v7.returningStackTime = Minecraft.getSystemTime();
                                } else {
                                    a.returningStack = null;
                                    v8 = a;
                                }
                            } else {
                                if (a.draggedStack != null) {
                                    a.dragSplittingLimit = a - a;
                                    a.ySize = a - a;
                                    a.lastClickSlot = a.returningStackDestSlot;
                                    a.returningStack = a.draggedStack;
                                    a.returningStackTime = Minecraft.getSystemTime();
                                }
                                v8 = a;
                            }
                            v8.draggedStack = null;
                            v2 = a;
                            a.returningStackDestSlot = null;
                            break block20;
                        }
                        if (!a.doubleClick || a.dragSplittingSlots.isEmpty()) break block24;
                        a.handleMouseClick(null, -999, Container.func_94534_d(0, a.lastClickButton), 5);
                        v9 = a = a.dragSplittingSlots.iterator();
                        while (v9.hasNext()) {
                            a = (Slot)a.next();
                            v9 = a;
                            v10 = a;
                            a.handleMouseClick(v10, v10.slotNumber, Container.func_94534_d(1, a.lastClickButton), 5);
                        }
                        a.handleMouseClick(null, -999, Container.func_94534_d(2, a.lastClickButton), 5);
                        v2 = a;
                        break block20;
                    }
                    if (a.lastClickSlot.thePlayer.inventory.getCurrentItem() == null) break block23;
                    if (a != a.lastClickSlot.gameSettings.keyBindSmoothCamera.getKeyCode() + 100) break block25;
                    v11 = a;
                    v2 = v11;
                    v11.handleMouseClick(a, a, a, 3);
                    break block20;
                }
                if (a == -999) ** GOTO lbl-1000
                if (Keyboard.isKeyDown((int)42)) ** GOTO lbl-1000
                if (Keyboard.isKeyDown((int)54)) lbl-1000:
                // 2 sources

                {
                    v12 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v12 = false;
                }
                a = v12;
                if (a) {
                    v13 = a.shiftClickedSlot = a != null && a.getHasStack() != false ? a.getStack() : null;
                }
                a.handleMouseClick(a, a, a, a ? 1 : 0);
            }
            v2 = a;
        }
        if (v2.lastClickSlot.thePlayer.inventory.getCurrentItem() == null) {
            a.dragItemDropDelay = 0L;
        }
        a.doubleClick = false;
    }

    public void updateDragSplitting() {
        GuiContainer a;
        GuiContainer guiContainer = a;
        super.handleInput();
        if (!((Minecraft)((Object)guiContainer.lastClickSlot)).thePlayer.isPlayerSleeping() || ((Minecraft)((Object)a.lastClickSlot)).thePlayer.startMinecartRidingCoordinate) {
            ((Minecraft)((Object)a.lastClickSlot)).thePlayer.closeScreen();
        }
    }

    @Override
    private void onGuiClosed() {
        GuiContainer a;
        ItemStack a2 = ((Minecraft)((Object)a.lastClickSlot)).thePlayer.inventory.getCurrentItem();
        if (a2 != null && a.doubleClick) {
            Iterator iterator;
            a.dragSplittingRemnant = a2.itemDamage;
            Iterator iterator2 = iterator = a.dragSplittingSlots.iterator();
            while (iterator2.hasNext()) {
                Slot a3 = (Slot)iterator.next();
                ItemStack a4 = a2.copy();
                int a5 = a3.getStack() == null ? 0 : a3.getStack().itemDamage;
                GuiContainer guiContainer = a;
                ItemStack itemStack = a4;
                Container.computeStackSize(guiContainer.dragSplittingSlots, guiContainer.lastClickButton, itemStack, a5);
                if (itemStack.itemDamage > a4.getMaxDamage()) {
                    a4.itemDamage = a4.getMaxDamage();
                }
                if (a4.itemDamage > a3.getItemStackLimit(a4)) {
                    a4.itemDamage = a3.getItemStackLimit(a4);
                }
                a.dragSplittingRemnant -= a4.itemDamage - a5;
                iterator2 = iterator;
            }
        }
    }

    private Slot getSlotAtPosition(int a, int a2) {
        GuiContainer a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.inventorySlots.crafters.size()) {
            Slot a5 = (Slot)a3.inventorySlots.crafters.get(a4);
            if (a3.isMouseOverSlot(a5, a, a2)) {
                return a5;
            }
            n = ++a4;
        }
        return null;
    }

    public boolean checkHotbarKeys(int a) {
        GuiContainer a2;
        if (((Minecraft)((Object)a2.lastClickSlot)).thePlayer.inventory.getCurrentItem() == null && a2.currentDragTargetSlot != null) {
            int a3;
            int n = a3 = 0;
            while (true) {
                if (n >= 9) break;
                if (a == ((Minecraft)((Object)a2.lastClickSlot)).gameSettings.keyBindings[a3].getKeyCode()) {
                    GuiContainer guiContainer = a2;
                    guiContainer.handleMouseClick(a2.currentDragTargetSlot, guiContainer.currentDragTargetSlot.slotNumber, a3, 2);
                    return true;
                }
                n = ++a3;
            }
        }
        return false;
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void mouseClickMove(int a, int a2, int a3, long a4) {
        GuiContainer a5;
        GuiContainer guiContainer = a5;
        Slot a6 = guiContainer.getSlotAtPosition(a, a2);
        ItemStack a7 = ((Minecraft)((Object)guiContainer.lastClickSlot)).thePlayer.inventory.getCurrentItem();
        if (guiContainer.returningStackDestSlot != null && ((Minecraft)((Object)a5.lastClickSlot)).gameSettings.flag21) {
            if (a3 != 0) {
                if (a3 != 1) return;
            }
            if (a5.draggedStack == null) {
                if (a6 == a5.returningStackDestSlot || a5.returningStackDestSlot.getStack() == null) return;
                a5.draggedStack = a5.returningStackDestSlot.getStack().copy();
                return;
            }
            if (a5.draggedStack.itemDamage <= 1 || a6 == null) return;
            if (!Container.canAddItemToSlot(a6, a5.draggedStack, false)) return;
            long a8 = Minecraft.getSystemTime();
            if (a5.clickedSlot == a6) {
                if (a8 - a5.lastClickTime <= 500L) return;
                GuiContainer guiContainer2 = a5;
                Slot slot = a6;
                GuiContainer guiContainer3 = a5;
                GuiContainer guiContainer4 = a5;
                guiContainer3.handleMouseClick(guiContainer4.returningStackDestSlot, guiContainer4.returningStackDestSlot.slotNumber, 0, 0);
                guiContainer3.handleMouseClick(slot, slot.slotNumber, 1, 0);
                guiContainer2.handleMouseClick(guiContainer3.returningStackDestSlot, a5.returningStackDestSlot.slotNumber, 0, 0);
                guiContainer2.lastClickTime = a8 + 750L;
                --guiContainer2.draggedStack.itemDamage;
                return;
            }
            a5.clickedSlot = a6;
            a5.lastClickTime = a8;
            return;
        }
        if (!a5.doubleClick || a6 == null || a7 == null || a7.itemDamage <= a5.dragSplittingSlots.size()) return;
        if (!Container.canAddItemToSlot(a6, a7, true) || !a6.isItemValid(a7) || !a5.inventorySlots.canDragIntoSlot(a6)) return;
        a5.dragSplittingSlots.add(a6);
        a5.onGuiClosed();
    }

    @Override
    public void updateScreen() {
        GuiContainer a;
        if (((Minecraft)((Object)a.lastClickSlot)).thePlayer != null) {
            GuiContainer guiContainer = a;
            guiContainer.inventorySlots.onContainerClosed(((Minecraft)((Object)guiContainer.lastClickSlot)).thePlayer);
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void mouseReleased(int var1_1, int var2_2, int var3_3) throws IOException {
        block17: {
            block18: {
                block20: {
                    block19: {
                        block16: {
                            block15: {
                                super.mouseClicked((int)a, (int)a, (int)a);
                                a = var3_3 == a.lastClickSlot.gameSettings.keyBindSmoothCamera.getKeyCode() + 100;
                                v0 = a;
                                a = v0.getSlotAtPosition((int)a, (int)a);
                                a = Minecraft.getSystemTime();
                                v0.ignoreMouseUp = v0.theSlot == a && a - a.dragItemDropDelay < 250L && a.dragSplittingButton == a;
                                a.dragSplitting = false;
                                if (a == false) break block15;
                                if (a != true && !a) ** GOTO lbl121
                            }
                            v1 = a;
                            a = v1.guiTop;
                            a = v1.xSize;
                            a = a < a || a < a || a >= a + a.touchUpY || a >= a + a.touchUpX;
                            a = -1;
                            if (a != null) {
                                a = a.slotNumber;
                            }
                            if (a) {
                                a = -999;
                            }
                            if (a.lastClickSlot.gameSettings.flag21 && a && a.lastClickSlot.thePlayer.inventory.getCurrentItem() == null) {
                                a.lastClickSlot.displayGuiScreen(null);
                                return;
                            }
                            if (a == -1) ** GOTO lbl121
                            if (!a.lastClickSlot.gameSettings.flag21) break block16;
                            if (a != null && a.getHasStack()) {
                                v2 = a;
                                a.returningStackDestSlot = a;
                                v2.draggedStack = null;
                                v2.isRightMouseClick = a == true;
                                v3 = a;
                            } else {
                                v3 = a;
                                a.returningStackDestSlot = null;
                            }
                            break block17;
                        }
                        if (a.doubleClick) ** GOTO lbl121
                        if (a.lastClickSlot.thePlayer.inventory.getCurrentItem() != null) break block18;
                        if (a != a.lastClickSlot.gameSettings.keyBindSmoothCamera.getKeyCode() + 100) break block19;
                        v4 = a;
                        v5 = v4;
                        v4.handleMouseClick(a, a, (int)a, 3);
                        break block20;
                    }
                    if (a == -999) ** GOTO lbl-1000
                    if (Keyboard.isKeyDown((int)42)) ** GOTO lbl-1000
                    if (Keyboard.isKeyDown((int)54)) lbl-1000:
                    // 2 sources

                    {
                        v6 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v6 = false;
                    }
                    a = v6;
                    a = 0;
                    if (a) {
                        a.shiftClickedSlot = a != null && a.getHasStack() != false ? a.getStack() : null;
                        a = 1;
                        v7 = a;
                    } else {
                        if (a == -999) {
                            a = 4;
                        }
                        v7 = a;
                    }
                    v7.handleMouseClick(a, a, (int)a, a);
                    v5 = a;
                }
                v5.dragSplitting = true;
                v3 = a;
                break block17;
            }
            v8 = a;
            v8.doubleClick = true;
            v8.guiLeft = a;
            a.dragSplittingSlots.clear();
            if (a == false) {
                v3 = a;
                a.lastClickButton = 0;
            } else if (a == true) {
                v3 = a;
                a.lastClickButton = 1;
            } else {
                if (a == a.lastClickSlot.gameSettings.keyBindSmoothCamera.getKeyCode() + 100) {
                    a.lastClickButton = 2;
                }
lbl121:
                // 6 sources

                v3 = a;
            }
        }
        v3.theSlot = a;
        v9 = a;
        v9.dragItemDropDelay = a;
        v9.dragSplittingButton = a;
    }

    private boolean isMouseOverSlot(Slot a, int a2, int a3) {
        GuiContainer a4;
        Slot slot = a;
        return a4.isPointInRegion(slot.slotIndex, slot.yDisplayPosition, 16, 16, a2, a3);
    }

    public void handleMouseClick(Slot a, int a2, int a3, int a4) {
        GuiContainer a5;
        if (a != null) {
            a2 = a.slotNumber;
        }
        ((Minecraft)((Object)a5.lastClickSlot)).playerController.windowClick(a5.inventorySlots.dragMode, a2, a3, a4, ((Minecraft)((Object)a5.lastClickSlot)).thePlayer);
    }

    public void drawGuiContainerForegroundLayer(int a, int a2) {
    }

    public boolean isPointInRegion(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiContainer a7;
        GuiContainer guiContainer = a7;
        int a8 = guiContainer.guiTop;
        int a9 = guiContainer.xSize;
        a6 -= a9;
        if ((a5 -= a8) >= a - 1) {
            if (a5 < a + a3 + 1) {
                if (a6 >= a2 - 1) {
                    if (a6 < a2 + a4 + 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiContainer a3;
        if (a2 == 1 || a2 == ((Minecraft)((Object)a3.lastClickSlot)).gameSettings.keyBindStreamCommercials.getKeyCode()) {
            ((Minecraft)((Object)a3.lastClickSlot)).thePlayer.closeScreen();
        }
        GuiContainer guiContainer = a3;
        guiContainer.checkHotbarKeys(a2);
        if (guiContainer.currentDragTargetSlot != null && a3.currentDragTargetSlot.getHasStack()) {
            if (a2 == ((Minecraft)((Object)a3.lastClickSlot)).gameSettings.keyBindSmoothCamera.getKeyCode()) {
                GuiContainer guiContainer2 = a3;
                guiContainer2.handleMouseClick(a3.currentDragTargetSlot, guiContainer2.currentDragTargetSlot.slotNumber, 0, 3);
                return;
            }
            if (a2 == ((Minecraft)((Object)a3.lastClickSlot)).gameSettings.keyBindRight.getKeyCode()) {
                GuiContainer guiContainer3 = a3;
                guiContainer3.handleMouseClick(a3.currentDragTargetSlot, guiContainer3.currentDragTargetSlot.slotNumber, GuiContainer.isAltKeyDown() ? 1 : 0, 4);
            }
        }
    }
}

