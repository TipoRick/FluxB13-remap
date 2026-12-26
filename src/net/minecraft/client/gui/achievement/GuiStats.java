/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui.achievement;

import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.gui.achievement.GuiStats$StatsBlock;
import net.minecraft.client.gui.achievement.GuiStats$StatsGeneral;
import net.minecraft.client.gui.achievement.GuiStats$StatsItem;
import net.minecraft.client.gui.achievement.GuiStats$StatsMobsList;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.ResourceLocation;

public class GuiStats
extends GuiScreen
implements IProgressMeter {
    private GuiStats$StatsBlock blockStats;
    private boolean doesGuiPauseGame;
    private GuiSlot displaySlot;
    private GuiStats$StatsItem itemStats;
    public String screenTitle;
    private StatFileWriter field_146546_t;
    private GuiStats$StatsGeneral generalStats;
    public GuiScreen parentScreen;
    private GuiStats$StatsMobsList mobStats;

    public static FontRenderer access$000(GuiStats a) {
        return a.fontRendererObj;
    }

    public static StatFileWriter access$100(GuiStats a) {
        return a.field_146546_t;
    }

    @Override
    public void initGui() {
        GuiStats a;
        a.buttonList.add(new GuiButton(0, a.eventButton / 2 + 4, a.width - 28, 150, 20, I18n.format("gui.done", new Object[0])));
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 - 160, a.width - 52, 80, 20, I18n.format("stat.generalButton", new Object[0])));
        GuiButton a2 = new GuiButton(2, a.eventButton / 2 - 80, a.width - 52, 80, 20, I18n.format("stat.blocksButton", new Object[0]));
        a.buttonList.add(a2);
        GuiButton a3 = new GuiButton(3, a.eventButton / 2, a.width - 52, 80, 20, I18n.format("stat.itemsButton", new Object[0]));
        a.buttonList.add(a3);
        GuiButton a4 = new GuiButton(4, a.eventButton / 2 + 80, a.width - 52, 80, 20, I18n.format("stat.mobsButton", new Object[0]));
        a.buttonList.add(a4);
        if (a.blockStats.getSize() == 0) {
            a2.enabled = false;
        }
        if (a.itemStats.getSize() == 0) {
            a3.enabled = false;
        }
        if (a.mobStats.getSize() == 0) {
            a4.enabled = false;
        }
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats(GuiScreen guiScreen, StatFileWriter statFileWriter) {
        void a;
        GuiStats a2;
        GuiStats guiStats = a2;
        GuiStats guiStats2 = a2;
        guiStats2.screenTitle = "Select world";
        guiStats2.doesGuiPauseGame = true;
        guiStats.parentScreen = a;
        guiStats.field_146546_t = statFileWriter;
    }

    @Override
    public void handleMouseInput() {
        GuiStats a;
        GuiStats guiStats = a;
        GuiStats guiStats2 = a;
        a.generalStats = new GuiStats$StatsGeneral(a, (Minecraft)((Object)a.itemStats));
        guiStats.generalStats.func_148132_a(1, 1);
        GuiStats guiStats3 = a;
        a.itemStats = new GuiStats$StatsItem(a, (Minecraft)((Object)a.itemStats));
        guiStats.itemStats.func_148132_a(1, 1);
        GuiStats guiStats4 = a;
        GuiStats guiStats5 = a;
        guiStats.blockStats = new GuiStats$StatsBlock(guiStats5, (Minecraft)((Object)guiStats5.itemStats));
        guiStats.blockStats.func_148132_a(1, 1);
        GuiStats guiStats6 = a;
        GuiStats guiStats7 = a;
        guiStats.mobStats = new GuiStats$StatsMobsList(guiStats7, (Minecraft)((Object)guiStats7.itemStats));
        guiStats.mobStats.func_148132_a(1, 1);
    }

    public static FontRenderer access$200(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$300(GuiStats a) {
        return a.fontRendererObj;
    }

    private void drawStatsScreen(int a, int a2, Item a3) {
        GuiStats a4;
        GuiStats guiStats = a4;
        guiStats.drawButtonBackground(a + 1, a2 + 1);
        GlStateManager.enableAlpha();
        RenderHelper.disableStandardItemLighting();
        ((RenderItem)((Object)guiStats.generalStats)).renderItemAndEffectIntoGUI(new ItemStack(a3, 1, 0), a + 2, a2 + 2);
        RenderHelper.<clinit>();
        GlStateManager.enableCull();
    }

    public static FontRenderer access$500(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$600(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$700(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$800(GuiStats a) {
        return a.fontRendererObj;
    }

    public static void access$400(GuiStats a, int a2, int a3, int a4, int a5) {
        a.drawSprite(a2, a3, a4, a5);
    }

    public static FontRenderer access$900(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$1100(GuiStats a) {
        return a.fontRendererObj;
    }

    public void func_175366_f() throws IOException {
        GuiStats a;
        GuiStats guiStats = a;
        super.handleKeyboardInput();
        if (guiStats.displaySlot != null) {
            a.displaySlot.bindAmountScrolled();
        }
    }

    public static FontRenderer access$1200(GuiStats a) {
        return a.fontRendererObj;
    }

    private void drawButtonBackground(int a, int a2) {
        GuiStats a3;
        a3.drawSprite(a, a2, 0, 0);
    }

    public static FontRenderer access$1400(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$1600(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$1700(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$1800(GuiStats a) {
        return a.fontRendererObj;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiStats a4;
        if (a4.doesGuiPauseGame) {
            GuiStats guiStats = a4;
            guiStats();
            guiStats.drawCenteredString(guiStats.fontRendererObj, I18n.format("multiplayer.downloadingStats", new Object[0]), a4.eventButton / 2, a4.width / 2, 0xFFFFFF);
            GuiStats guiStats2 = a4;
            guiStats2.drawCenteredString(guiStats2.fontRendererObj, (String)((Object)mobStats[(int)(Minecraft.getSystemTime() / 150L % (long)((GuiStats$StatsMobsList)mobStats).length)]), a4.eventButton / 2, a4.width / 2 + a4.fontRendererObj.FONT_HEIGHT * 2, 0xFFFFFF);
            return;
        }
        GuiStats guiStats = a4;
        int n = a;
        guiStats.displaySlot.drawScreen(n, a2, a3);
        GuiStats guiStats3 = a4;
        guiStats3.drawCenteredString(guiStats.fontRendererObj, a4.screenTitle, guiStats3.eventButton / 2, 20, 0xFFFFFF);
        super.drawScreen(n, a2, a3);
    }

    public static FontRenderer access$1900(GuiStats a) {
        return a.fontRendererObj;
    }

    /*
     * WARNING - void declaration
     */
    private void drawSprite(int a, int a2, int a3, int a4) {
        void a5;
        GuiStats a6;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        ((Minecraft)((Object)a6.itemStats)).getTextureManager().deleteTexture((ResourceLocation)((Object)mobStats));
        float a7 = 0.0078125f;
        float a8 = 0.0078125f;
        int a9 = 18;
        int a10 = 18;
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v1 = a5;
        int n = a;
        void v3 = a5;
        v3.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v3.pos(a + 0, a2 + 18, (double)a6.parentScreen).tex((float)(a3 + 0) * 0.0078125f, (float)(a4 + 18) * 0.0078125f).noColor();
        a5.pos(n + 18, a2 + 18, (double)a6.parentScreen).tex((float)(a3 + 18) * 0.0078125f, (float)(a4 + 18) * 0.0078125f).noColor();
        v1.pos(n + 18, a2 + 0, (double)a6.parentScreen).tex((float)(a3 + 18) * 0.0078125f, (float)(a4 + 0) * 0.0078125f).noColor();
        v1.pos(a + 0, a2 + 0, (double)a6.parentScreen).tex((float)(a3 + 0) * 0.0078125f, (float)(a4 + 0) * 0.0078125f).noColor();
        tessellator.<clinit>();
    }

    public static void access$1500(GuiStats a, int a2, int a3, Item a4) {
        a.drawStatsScreen(a2, a3, a4);
    }

    public void createButtons() {
        GuiStats a;
        if (a.doesGuiPauseGame) {
            GuiStats guiStats = a;
            guiStats.handleMouseInput();
            guiStats.initGui();
            a.displaySlot = a.generalStats;
            a.doesGuiPauseGame = false;
        }
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiStats a2;
            if (a.width == 0) {
                GuiStats guiStats = a2;
                ((Minecraft)((Object)guiStats.itemStats)).displayGuiScreen(guiStats.parentScreen);
                return;
            }
            if (a.width == 1) {
                a2.displaySlot = a2.generalStats;
                return;
            }
            if (a.width == 3) {
                a2.displaySlot = a2.itemStats;
                return;
            }
            if (a.width == 2) {
                a2.displaySlot = a2.blockStats;
                return;
            }
            if (a.width == 4) {
                a2.displaySlot = a2.mobStats;
                return;
            }
            a2.displaySlot.actionPerformed(a);
        }
    }

    public static FontRenderer access$2000(GuiStats a) {
        return a.fontRendererObj;
    }

    @Override
    public boolean doesGuiPauseGame() {
        GuiStats a;
        if (!a.doesGuiPauseGame) {
            return true;
        }
        return false;
    }

    @Override
    public void doneLoading() {
        GuiStats a;
        a.screenTitle = I18n.format("gui.stats", new Object[0]);
        a.doesGuiPauseGame = true;
        ((Minecraft)((Object)a.itemStats)).getNetHandler().addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus$EnumState.REQUEST_STATS));
    }

    public static FontRenderer access$2100(GuiStats a) {
        return a.fontRendererObj;
    }

    public static FontRenderer access$2200(GuiStats a) {
        return a.fontRendererObj;
    }
}

