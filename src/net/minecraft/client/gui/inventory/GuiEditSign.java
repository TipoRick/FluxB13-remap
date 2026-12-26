/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui.inventory;

import java.io.IOException;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C12PacketUpdateSign;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.util.ChatComponentText;
import org.lwjgl.input.Keyboard;
import today.flux.misc.Class1406;

public class GuiEditSign
extends GuiScreen {
    private GuiButton doneBtn;
    private int updateCounter;
    private TileEntitySign tileSign;
    private int editLine;

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled && a.width == 0) {
            GuiEditSign a2;
            GuiEditSign guiEditSign = a2;
            guiEditSign.tileSign.updateContainingBlockInfo();
            guiEditSign.mc.displayGuiScreen(null);
        }
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiEditSign a3;
        block9: {
            block8: {
                if (a2 == 200) {
                    a3.editLine = a3.editLine - 1 & 3;
                }
                if (a2 == 208) break block8;
                if (a2 == 28) break block8;
                if (a2 != 156) break block9;
            }
            a3.editLine = a3.editLine + 1 & 3;
        }
        String a4 = a3.tileSign.signText[a3.editLine].getFormattedText();
        if (a2 == 14 && a4.length() > 0) {
            String string = a4;
            a4 = string.substring(0, string.length() - 1);
        }
        if (Class1406.method910(a)) {
            if (a3.fontRendererObj.getStringWidth(new StringBuilder().insert(0, a4).append(a).toString()) <= 90) {
                a4 = new StringBuilder().insert(0, a4).append(a).toString();
            }
        }
        a3.tileSign.signText[a3.editLine] = new ChatComponentText(a4);
        if (a2 == 1) {
            GuiEditSign guiEditSign = a3;
            guiEditSign.actionPerformed(guiEditSign.doneBtn);
        }
    }

    @Override
    public void initGui() {
        GuiEditSign a;
        Keyboard.enableRepeatEvents((boolean)false);
        NetHandlerPlayClient a2 = a.mc.getNetHandler();
        if (a2 != null) {
            a2.addToSendQueue(new C12PacketUpdateSign(a.tileSign.getPos(), a.tileSign.signText));
        }
        a.tileSign.setEditable(true);
    }

    @Override
    public void onGuiClosed() {
        GuiEditSign a;
        GuiEditSign guiEditSign = a;
        guiEditSign.buttonList.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        a.doneBtn = new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 120, I18n.format("gui.done", new Object[0]));
        guiEditSign.buttonList.add(a.doneBtn);
        a.tileSign.setEditable(false);
    }

    public GuiEditSign(TileEntitySign tileEntitySign) {
        GuiEditSign a;
        a.tileSign = tileEntitySign;
    }

    @Override
    public void updateScreen() {
        GuiEditSign a;
        ++a.updateCounter;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiEditSign guiEditSign;
        GuiEditSign a4;
        GuiEditSign guiEditSign2 = a4;
        guiEditSign2();
        guiEditSign2.drawCenteredString(guiEditSign2.fontRendererObj, I18n.format("sign.edit", new Object[0]), a4.eventButton / 2, 40, 0xFFFFFF);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableRescaleNormal();
        GuiEditSign guiEditSign3 = a4;
        GlStateManager.translate(guiEditSign3.eventButton / 2, 0.0f, 50.0f);
        float a5 = 93.75f;
        GlStateManager.scale(-93.75f, -a5, -a5);
        GlStateManager.clearColor(180.0f, 0.0f, 1.0f, 0.0f);
        if (guiEditSign3.tileSign.getBlockType() == Blocks.brown_mushroom_block) {
            GuiEditSign guiEditSign4 = a4;
            guiEditSign = guiEditSign4;
            float a6 = (float)(guiEditSign4.tileSign.getBlockMetadata() * 360) / 16.0f;
            GlStateManager.clearColor(a6, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
        } else {
            int a7 = a4.tileSign.getBlockMetadata();
            float a8 = 0.0f;
            if (a7 == 2) {
                a8 = 180.0f;
            }
            if (a7 == 4) {
                a8 = 90.0f;
            }
            if (a7 == 5) {
                a8 = -90.0f;
            }
            GlStateManager.clearColor(a8, 0.0f, 1.0f, 0.0f);
            GlStateManager.translate(0.0f, -1.0625f, 0.0f);
            guiEditSign = a4;
        }
        if (guiEditSign.updateCounter / 6 % 2 == 0) {
            a4.tileSign.lineBeingEdited = a4.editLine;
        }
        TileEntityRendererDispatcher.instance.renderTileEntityAt(a4.tileSign, -0.5, -0.75, -0.5, 0.0f);
        a4.tileSign.lineBeingEdited = -1;
        GlStateManager.pushMatrix();
        super.drawScreen(a, a2, a3);
    }
}

