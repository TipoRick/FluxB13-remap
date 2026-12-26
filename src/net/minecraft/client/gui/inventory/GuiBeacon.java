/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.gui.inventory;

import io.netty.buffer.Unpooled;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.inventory.GuiBeacon$CancelButton;
import net.minecraft.client.gui.inventory.GuiBeacon$ConfirmButton;
import net.minecraft.client.gui.inventory.GuiBeacon$PowerButton;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.ContainerBeacon;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GuiBeacon
extends GuiContainer {
    private IInventory tileBeacon;
    private GuiBeacon$ConfirmButton beaconConfirmButton;
    private static final ResourceLocation beaconGuiTextures;
    private static final Logger logger;
    private boolean buttonsNotDrawn;

    public static void initGui() {
        logger = LogManager.getLogger();
        beaconGuiTextures = new ResourceLocation("textures/gui/container/beacon.png");
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        ItemStack itemStack;
        ItemStack itemStack2;
        ItemStack itemStack3;
        ItemStack itemStack4;
        GuiBeacon a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiBeacon guiBeacon = a4;
        ((Minecraft)((Object)guiBeacon.beaconConfirmButton)).getTextureManager().deleteTexture(beaconGuiTextures);
        GuiBeacon guiBeacon2 = a4;
        int a5 = (guiBeacon.ignoreMouseUp - guiBeacon2.touchUpY) / 2;
        int a6 = (guiBeacon2.width - a4.touchUpX) / 2;
        GuiBeacon guiBeacon3 = a4;
        guiBeacon.method2949(a5, a6, 0, 0, guiBeacon3.touchUpY, guiBeacon3.touchUpX);
        guiBeacon.buttonsNotDrawn.zLevel = 100.0f;
        boolean bl = guiBeacon.buttonsNotDrawn;
        itemStack4.setItem(Items.iron_sword);
        bl.renderItemIntoGUI(itemStack4, a5 + 42, a6 + 109);
        boolean bl2 = guiBeacon.buttonsNotDrawn;
        itemStack3.setItem(Items.blaze_powder);
        bl2.renderItemIntoGUI(itemStack3, a5 + 42 + 22, a6 + 109);
        boolean bl3 = guiBeacon.buttonsNotDrawn;
        itemStack2.setItem(Items.record_13);
        bl3.renderItemIntoGUI(itemStack2, a5 + 42 + 44, a6 + 109);
        boolean bl4 = guiBeacon.buttonsNotDrawn;
        itemStack.setItem(Items.magma_cream);
        bl4.renderItemIntoGUI(itemStack, a5 + 42 + 66, a6 + 109);
        guiBeacon.buttonsNotDrawn.zLevel = 0.0f;
    }

    public static void access$100(GuiBeacon a, String a2, int a3, int a4) {
        a.drawCreativeTabHoveringText(a2, a3, a4);
    }

    /*
     * WARNING - void declaration
     */
    public GuiBeacon(InventoryPlayer inventoryPlayer, IInventory iInventory) {
        void a;
        void a2;
        GuiBeacon a3;
        GuiBeacon guiBeacon = a3;
        GuiBeacon guiBeacon2 = a3;
        super(new ContainerBeacon((IInventory)a2, (IInventory)a));
        a3.tileBeacon = a;
        guiBeacon.touchUpY = 230;
        guiBeacon.touchUpX = 219;
    }

    public static void access$200(GuiBeacon a, String a2, int a3, int a4) {
        a.drawCreativeTabHoveringText(a2, a3, a4);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiBeacon a2;
        if (a.width == -2) {
            ((Minecraft)((Object)a2.beaconConfirmButton)).displayGuiScreen(null);
            return;
        }
        if (a.width == -1) {
            String a3 = "MC|Beacon";
            PacketBuffer a4 = new PacketBuffer(Unpooled.buffer());
            GuiBeacon guiBeacon = a2;
            a4.writeInt(a2.tileBeacon.getField(1));
            a4.writeInt(guiBeacon.tileBeacon.getField(2));
            ((Minecraft)((Object)a2.beaconConfirmButton)).getNetHandler().addToSendQueue(new C17PacketCustomPayload(a3, a4));
            ((Minecraft)((Object)guiBeacon.beaconConfirmButton)).displayGuiScreen(null);
            return;
        }
        if (a instanceof GuiBeacon$PowerButton) {
            GuiBeacon guiBeacon;
            if (((GuiBeacon$PowerButton)a).func_146141_c()) {
                return;
            }
            int a5 = a.width;
            int a6 = a5 & 0xFF;
            if (a5 >> 8 < 3) {
                GuiBeacon guiBeacon2 = a2;
                guiBeacon = guiBeacon2;
                guiBeacon2.tileBeacon.setField(1, a6);
            } else {
                GuiBeacon guiBeacon3 = a2;
                guiBeacon = guiBeacon3;
                guiBeacon3.tileBeacon.setField(2, a6);
            }
            guiBeacon.guiTop.clear();
            GuiBeacon guiBeacon4 = a2;
            guiBeacon4.updateScreen();
            guiBeacon4.<clinit>();
        }
    }

    @Override
    public void updateScreen() {
        GuiBeacon a;
        GuiBeacon guiBeacon = a;
        super.initGui();
        GuiBeacon guiBeacon2 = a;
        a.beaconConfirmButton = new GuiBeacon$ConfirmButton(a, -1, a.guiTop + 164, a.xSize + 107);
        guiBeacon.guiTop.add(a.beaconConfirmButton);
        GuiBeacon guiBeacon3 = a;
        a.guiTop.add(new GuiBeacon$CancelButton(guiBeacon3, -2, a.guiTop + 190, guiBeacon3.xSize + 107));
        GuiBeacon guiBeacon4 = a;
        guiBeacon4.buttonsNotDrawn = true;
        guiBeacon4.beaconConfirmButton.enabled = false;
    }

    public static void access$300(GuiBeacon a, String a2, int a3, int a4) {
        a.drawCreativeTabHoveringText(a2, a3, a4);
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiBeacon a3;
        RenderHelper.<clinit>();
        GuiBeacon guiBeacon = a3;
        guiBeacon.drawCenteredString(guiBeacon.guiLeft, I18n.format("tile.beacon.primary", new Object[0]), 62, 10, 0xE0E0E0);
        GuiBeacon guiBeacon2 = a3;
        guiBeacon2.drawCenteredString(guiBeacon2.guiLeft, I18n.format("tile.beacon.secondary", new Object[0]), 169, 10, 0xE0E0E0);
        for (GuiButton a4 : a3.guiTop) {
            if (!a4.isMouseOver()) continue;
            a4.mouseReleased(a - a3.guiTop, a2 - a3.xSize);
            break;
        }
        RenderHelper.disableStandardItemLighting();
    }

    public static ResourceLocation access$000() {
        return beaconGuiTextures;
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
}

