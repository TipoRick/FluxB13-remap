/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.ContainerRepair;
import net.minecraft.inventory.ICrafting;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import org.lwjgl.input.Keyboard;

public class GuiRepair
extends GuiContainer
implements ICrafting {
    private GuiTextField nameField;
    private ContainerRepair anvil;
    private static final ResourceLocation anvilResource;
    private InventoryPlayer playerInventory;

    @Override
    public void sendSlotContents(Container a, int a2, ItemStack a3) {
        if (a2 == 0) {
            GuiRepair a4;
            a4.nameField.writeText(a3 == null ? "" : a3.getDisplayName());
            a4.nameField.setEnableBackgroundDrawing(a3 != null);
            if (a3 != null) {
                a4.renameItem();
            }
        }
    }

    @Override
    public void sendProgressBarUpdate(Container a, int a2, int a3) {
    }

    @Override
    public void initGui() {
        GuiRepair a;
        GuiRepair guiRepair = a;
        GuiRepair guiRepair2 = a;
        super.initGui();
        Keyboard.enableRepeatEvents((boolean)true);
        int a2 = (guiRepair2.ignoreMouseUp - a.touchUpY) / 2;
        int a3 = (guiRepair.width - a.touchUpX) / 2;
        GuiRepair guiRepair3 = a;
        a.nameField = new GuiTextField(0, a.guiLeft, a2 + 62, a3 + 24, 103, 12);
        guiRepair.nameField.deleteWords(-1);
        guiRepair.nameField.setDisabledTextColour(-1);
        guiRepair.nameField.setFocused(false);
        guiRepair.nameField.moveCursorBy(30);
        guiRepair.inventorySlots.removeCraftingFromCrafters(a);
        guiRepair.inventorySlots.onCraftGuiOpened(a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiRepair a3;
        GlStateManager.disableAlpha();
        GlStateManager.<clinit>();
        a3.guiLeft.drawString(I18n.format("container.repair", new Object[0]), 60, 6, 0x404040);
        if (a3.anvil.materialCost > 0) {
            boolean bl;
            int a4 = 8453920;
            boolean a5 = true;
            Object[] objectArray = new Object[1];
            objectArray[0] = a3.anvil.materialCost;
            String a6 = I18n.format("container.repair.cost", objectArray);
            if (a3.anvil.materialCost >= 40 && !a3.lastClickSlot.thePlayer.prevRenderArmPitch.isCreativeMode) {
                a6 = I18n.format("container.repair.expensive", new Object[0]);
                a4 = 0xFF6060;
                bl = a5;
            } else if (!a3.anvil.getSlot(2).getHasStack()) {
                bl = a5 = false;
            } else {
                if (!a3.anvil.getSlot(2).canTakeStack(a3.playerInventory.player)) {
                    a4 = 0xFF6060;
                }
                bl = a5;
            }
            if (bl) {
                GuiRepair guiRepair;
                int n = 0xFF000000 | (a4 & 0xFCFCFC) >> 2 | a4 & 0xFF000000;
                GuiRepair guiRepair2 = a3;
                int a7 = a3.touchUpY - 8 - guiRepair2.guiLeft.getStringWidth(a6);
                int a8 = 67;
                if (guiRepair2.guiLeft.getBidiFlag()) {
                    GuiRepair.drawRect(a7 - 3, a8 - 2, a3.touchUpY - 7, a8 + 10, -16777216);
                    GuiRepair.drawRect(a7 - 2, a8 - 1, a3.touchUpY - 8, a8 + 9, -12895429);
                    guiRepair = a3;
                } else {
                    void a9;
                    GuiRepair guiRepair3 = a3;
                    guiRepair = guiRepair3;
                    guiRepair3.guiLeft.drawString(a6, a7, a8 + 1, (int)a9);
                    a3.guiLeft.drawString(a6, a7 + 1, a8, (int)a9);
                    a3.guiLeft.drawString(a6, a7 + 1, a8 + 1, (int)a9);
                }
                guiRepair.guiLeft.drawString(a6, a7, a8, a4);
            }
        }
        GlStateManager.enableColorLogic();
    }

    public static void onGuiClosed() {
        anvilResource = new ResourceLocation("textures/gui/container/anvil.png");
    }

    private void renameItem() {
        GuiRepair a;
        GuiRepair guiRepair = a;
        String a2 = guiRepair.nameField.getText();
        Slot a3 = guiRepair.anvil.getSlot(0);
        if (a3 != null && a3.getHasStack() && !a3.getStack().hasEffect() && a2.equals(a3.getStack().getDisplayName())) {
            a2 = "";
        }
        GuiRepair guiRepair2 = a;
        guiRepair2.anvil.updateItemName(a2);
        guiRepair2.lastClickSlot.thePlayer.sendQueue.addToSendQueue(new C17PacketCustomPayload("MC|ItemName", new PacketBuffer(Unpooled.buffer()).writeString(a2)));
    }

    @Override
    public void updateCraftingInventory(Container a, List a2) {
        GuiRepair a3;
        Container container = a;
        a3.sendSlotContents(container, 0, container.getSlot(0).getStack());
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        block5: {
            int a4;
            int a5;
            GuiRepair a6;
            block4: {
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GuiRepair guiRepair = a6;
                guiRepair.lastClickSlot.getTextureManager().deleteTexture(anvilResource);
                GuiRepair guiRepair2 = a6;
                a5 = (guiRepair.ignoreMouseUp - guiRepair2.touchUpY) / 2;
                a4 = (guiRepair2.width - a6.touchUpX) / 2;
                GuiRepair guiRepair3 = a6;
                guiRepair.method2949(a5, a4, 0, 0, guiRepair3.touchUpY, guiRepair3.touchUpX);
                GuiRepair guiRepair4 = a6;
                guiRepair.method2949(a5 + 59, a4 + 20, 0, guiRepair4.touchUpX + (guiRepair4.anvil.getSlot(0).getHasStack() ? 0 : 16), 110, 16);
                if (a6.anvil.getSlot(0).getHasStack()) break block4;
                if (!a6.anvil.getSlot(1).getHasStack()) break block5;
            }
            if (!a6.anvil.getSlot(2).getHasStack()) {
                GuiRepair guiRepair = a6;
                guiRepair.method2949(a5 + 99, a4 + 45, guiRepair.touchUpY, 0, 28, 21);
            }
        }
    }

    public GuiRepair(InventoryPlayer a, World a2) {
        GuiRepair a3;
        GuiRepair guiRepair = a3;
        GuiRepair guiRepair2 = a3;
        GuiRepair guiRepair3 = a3;
        super(new ContainerRepair(a, a2, Minecraft.getMinecraft().thePlayer));
        guiRepair.playerInventory = a;
        guiRepair.anvil = (ContainerRepair)guiRepair2.inventorySlots;
    }

    @Override
    public void sendAllWindowProperties(Container a, IInventory a2) {
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiRepair a3;
        if (a3.nameField.textboxKeyTyped(a, a2)) {
            a3.renameItem();
            return;
        }
        super.keyTyped(a, a2);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiRepair a4;
        GuiRepair guiRepair = a4;
        super.drawScreen(a, a2, a3);
        GlStateManager.disableAlpha();
        GlStateManager.<clinit>();
        guiRepair.nameField.drawTextBox();
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiRepair a4;
        GuiRepair guiRepair = a4;
        super.mouseReleased(a, a2, a3);
        guiRepair.nameField.mouseClicked(a, a2, a3);
    }
}

