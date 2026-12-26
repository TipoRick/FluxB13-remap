/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 *  tv.twitch.chat.ChatUserInfo
 */
package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import java.awt.Toolkit;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.StringSelection;
import java.awt.datatransfer.Transferable;
import java.io.File;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiConfirmOpenLink;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.stream.GuiTwitchUserMode;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.EntityList;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.event.HoverEvent;
import net.minecraft.event.HoverEvent$Action;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.JsonToNBT;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.MinecraftException;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import today.flux.utility.Resources;
import tv.twitch.chat.ChatUserInfo;

public abstract class GuiScreen
extends Gui
implements GuiYesNoCallback {
    public FontRenderer fontRendererObj;
    public List buttonList;
    private long lastMouseEvent;
    public boolean allowUserInput;
    private static final Splitter NEWLINE_SPLITTER;
    public int width;
    private int height;
    public int eventButton;
    private static final Logger LOGGER;
    public List labelList;
    private static final Set PROTOCOLS;
    public Minecraft mc;
    private int touchValue;
    private GuiButton selectedButton;
    public RenderItem itemRender;
    private URI clickedLinkURI;
    public boolean flag;

    public void setText(String a, boolean a2) {
        GuiScreen a3;
        if (a2) {
            a3.mc.ingameGUI.getChatGUI().addToSentMessages(a);
        }
        a3.mc.thePlayer.sendChatMessage(a);
    }

    public GuiScreen() {
        GuiScreen a;
        a.drawBackground(0);
    }

    public static boolean isKeyComboCtrlX(int a) {
        if (a == 46 && GuiScreen.isAltKeyDown() && !GuiScreen.doesGuiPauseGame() && !GuiScreen.isShiftKeyDown()) {
            return true;
        }
        return false;
    }

    public static String getClipboardString() {
        try {
            Transferable a = Toolkit.getDefaultToolkit().getSystemClipboard().getContents(null);
            if (a != null && a.isDataFlavorSupported(DataFlavor.stringFlavor)) {
                return (String)a.getTransferData(DataFlavor.stringFlavor);
            }
        }
        catch (Exception a) {
            // empty catch block
        }
        return "";
    }

    public void renderToolTip(ItemStack a, int a2, int a3) {
        int a4;
        GuiScreen a5;
        List a6 = a.getTooltip(a5.mc.thePlayer, a5.mc.gameSettings.hideServerAddress);
        int n = a4 = 0;
        while (n < a6.size()) {
            if (a4 == 0) {
                List list = a6;
                list.set(a4, (Object)((Object)a.getRarity().rarityColor) + (String)list.get(a4));
            } else {
                int n2 = a4;
                int n3 = a4;
                a6.set(n3, (Object)((Object)EnumChatFormatting.GOLD) + (String)a6.get(n3));
            }
            n = ++a4;
        }
        a5.drawHoveringText(a6, a2, a3);
    }

    public void initGui() {
    }

    public static boolean doesGuiPauseGame() {
        block3: {
            block2: {
                if (Keyboard.isKeyDown((int)42)) break block2;
                if (!Keyboard.isKeyDown((int)54)) break block3;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void drawHoveringText(List a, int a2, int a3) {
        if (!a.isEmpty()) {
            int a4;
            int a5;
            GuiScreen a6;
            GlStateManager.enableCull();
            RenderHelper.<clinit>();
            GlStateManager.disableAlpha();
            GlStateManager.enableColorMaterial();
            int a7 = 0;
            for (String a8 : a) {
                a5 = a6.fontRendererObj.getStringWidth(a8);
                if (a5 <= a7) continue;
                a7 = a5;
            }
            int a9 = a2 + 12;
            int a10 = a3 - 12;
            a5 = 8;
            if (a.size() > 1) {
                a5 += 2 + (a.size() - 1) * 10;
            }
            if (a9 + a7 > a6.eventButton) {
                a9 -= 28 + a7;
            }
            if (a10 + a5 + 6 > a6.width) {
                a10 = a6.width - a5 - 6;
            }
            GuiScreen guiScreen = a6;
            a6.clickedLinkURI = (URI)300.0f;
            a6.itemRender.zLevel = 300.0f;
            int a11 = -267386864;
            int n = a11;
            guiScreen.drawTexturedModalRect(a9 - 3, a10 - 4, a9 + a7 + 3, a10 - 3, n, n);
            int n2 = a11;
            a6.drawTexturedModalRect(a9 - 3, a10 + a5 + 3, a9 + a7 + 3, a10 + a5 + 4, n2, n2);
            int n3 = a11;
            guiScreen.drawTexturedModalRect(a9 - 3, a10 - 3, a9 + a7 + 3, a10 + a5 + 3, n3, n3);
            int n4 = a11;
            guiScreen.drawTexturedModalRect(a9 - 4, a10 - 3, a9 - 3, a10 + a5 + 3, n4, n4);
            int n5 = a11;
            guiScreen.drawTexturedModalRect(a9 + a7 + 3, a10 - 3, a9 + a7 + 4, a10 + a5 + 3, n5, n5);
            int a12 = 0x505000FF;
            int a13 = (0x505000FF & 0xFEFEFE) >> 1 | a12 & 0xFF000000;
            guiScreen.drawTexturedModalRect(a9 - 3, a10 - 3 + 1, a9 - 3 + 1, a10 + a5 + 3 - 1, a12, a13);
            guiScreen.drawTexturedModalRect(a9 + a7 + 2, a10 - 3 + 1, a9 + a7 + 3, a10 + a5 + 3 - 1, a12, a13);
            int n6 = a12;
            guiScreen.drawTexturedModalRect(a9 - 3, a10 - 3, a9 + a7 + 3, a10 - 3 + 1, n6, n6);
            int n7 = a13;
            guiScreen.drawTexturedModalRect(a9 - 3, a10 + a5 + 2, a9 + a7 + 3, a10 + a5 + 3, n7, n7);
            int n8 = a4 = 0;
            while (n8 < a.size()) {
                void a14;
                String string = (String)a.get(a4);
                a6.fontRendererObj.drawStringWithShadow((String)a14, a9, a10, -1);
                if (a4 == 0) {
                    a10 += 2;
                }
                a10 += 10;
                n8 = ++a4;
            }
            GuiScreen guiScreen2 = a6;
            guiScreen2.clickedLinkURI = (URI)0.0f;
            guiScreen2.itemRender.zLevel = 0.0f;
            GlStateManager.enableColorLogic();
            GlStateManager.disableLighting();
            RenderHelper.enableGUIStandardItemLighting();
            GlStateManager.enableAlpha();
        }
    }

    public void drawScreen(int a, int a2, float a3) {
        GuiScreen a4;
        int a5;
        int n = a5 = 0;
        while (n < a4.buttonList.size()) {
            GuiButton guiButton = (GuiButton)a4.buttonList.get(a5);
            guiButton.drawButton(a4.mc, a, a2);
            n = ++a5;
        }
        int n2 = a5 = 0;
        while (n2 < a4.labelList.size()) {
            GuiLabel guiLabel = (GuiLabel)a4.labelList.get(a5);
            guiLabel.drawLabelBackground(a4.mc, a, a2);
            n2 = ++a5;
        }
    }

    public void drawCreativeTabHoveringText(String a, int a2, int a3) {
        GuiScreen a4;
        String[] stringArray = new String[1];
        stringArray[0] = a;
        a4.drawHoveringText(Arrays.asList(stringArray), a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public void handleComponentHover(IChatComponent a, int a2, int a3) {
        if (a != null && a.getChatStyle().getChatHoverEvent() != null) {
            block21: {
                GuiScreen a4;
                HoverEvent a5 = a.getChatStyle().getChatHoverEvent();
                if (a5.getAction() == HoverEvent$Action.SHOW_ITEM) {
                    ItemStack a6 = null;
                    try {
                        NBTTagCompound a7 = JsonToNBT.getTagFromJson(a5.getValue().getFormattedText());
                        if (a7 instanceof NBTTagCompound) {
                            a6 = ItemStack.loadItemStackFromNBT(a7);
                        }
                    }
                    catch (MinecraftException a7) {
                        // empty catch block
                    }
                    if (a6 != null) {
                        a4.renderToolTip(a6, a2, a3);
                    } else {
                        a4.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Item!", a2, a3);
                    }
                } else if (a5.getAction() == HoverEvent$Action.SHOW_TEXT) {
                    if (a4.mc.gameSettings.hideServerAddress) {
                        try {
                            NBTTagCompound a8 = JsonToNBT.getTagFromJson(a5.getValue().getFormattedText());
                            if (a8 instanceof NBTTagCompound) {
                                void a9;
                                ArrayList a10 = Lists.newArrayList();
                                NBTTagCompound nBTTagCompound = a8;
                                void v0 = a9;
                                a10.add(v0.getString("name"));
                                if (v0.hasKey("type", 8)) {
                                    void a11;
                                    String string = a9.getString("type");
                                    a10.add("Type: " + (String)a11 + " (" + EntityList.getIDFromString((String)a11) + ")");
                                }
                                a10.add(a9.getString("id"));
                                a4.drawHoveringText(a10, a2, a3);
                                break block21;
                            }
                            a4.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Entity!", a2, a3);
                        }
                        catch (MinecraftException a8) {
                            a4.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid Entity!", a2, a3);
                        }
                    }
                } else if (a5.getAction() == HoverEvent$Action.SHOW_ENTITY) {
                    a4.drawHoveringText(NEWLINE_SPLITTER.splitToList((CharSequence)a5.getValue().getUnformattedTextForChat()), a2, a3);
                } else if (a5.getAction() == HoverEvent$Action.SHOW_ACHIEVEMENT) {
                    StatBase a12 = StatList.getOneShotStat(a5.getValue().getFormattedText());
                    if (a12 != null) {
                        IChatComponent a13 = a12.getStatName();
                        ChatComponentTranslation a9 = new ChatComponentTranslation(new StringBuilder().insert(0, "stats.tooltip.type.").append(a12.isAchievement() ? "achievement" : "statistic").toString(), new Object[0]);
                        a9.getChatStyle().setObfuscated(true);
                        String a14 = a12 instanceof Achievement ? ((Achievement)a12).getDescription() : null;
                        Object[] objectArray = new String[2];
                        objectArray[0] = a13.getUnformattedTextForChat();
                        objectArray[1] = a9.getUnformattedTextForChat();
                        ArrayList a15 = Lists.newArrayList((Object[])objectArray);
                        if (a14 != null) {
                            a15.addAll(a4.fontRendererObj.listFormattedStringToWidth(a14, 150));
                        }
                        a4.drawHoveringText(a15, a2, a3);
                    } else {
                        a4.drawCreativeTabHoveringText((Object)((Object)EnumChatFormatting.RED) + "Invalid statistic/achievement!", a2, a3);
                    }
                }
            }
            GlStateManager.disableAlpha();
        }
    }

    public void setClipboardString(String a) {
        GuiScreen a2;
        a2.setText(a, true);
    }

    @Override
    public void confirmClicked(boolean a, int a2) {
        if (a2 == 31102009) {
            GuiScreen a3;
            if (a) {
                GuiScreen guiScreen = a3;
                guiScreen.openWebLink(guiScreen.clickedLinkURI);
            }
            a3.clickedLinkURI = null;
            a3.mc.displayGuiScreen(a3);
        }
    }

    public boolean isCtrlKeyDown() {
        return true;
    }

    public static boolean isShiftKeyDown() {
        block3: {
            block2: {
                if (Keyboard.isKeyDown((int)56)) break block2;
                if (!Keyboard.isKeyDown((int)184)) break block3;
            }
            return true;
        }
        return false;
    }

    private void openWebLink(URI a) {
        try {
            Class<?> a2 = Class.forName("java.awt.Desktop");
            Object a3 = a2.getMethod("getDesktop", new Class[0]).invoke(null, new Object[0]);
            Class[] classArray = new Class[1];
            classArray[0] = URI.class;
            Object[] objectArray = new Object[1];
            objectArray[0] = a;
            a2.getMethod("browse", classArray).invoke(a3, objectArray);
            return;
        }
        catch (Throwable a4) {
            LOGGER.error("Couldn't open link", a4);
            return;
        }
    }

    public void actionPerformed(GuiButton a) throws IOException {
    }

    public void keyTyped(char a, int a2) throws IOException {
        if (a2 == 1) {
            GuiScreen a3;
            a3.mc.displayGuiScreen(null);
            if (a3.mc.currentScreen == null) {
                a3.mc.startTimerHackThread();
            }
        }
    }

    public static void sendChatMessage(String a) {
        if (!StringUtils.isEmpty((CharSequence)a)) {
            try {
                StringSelection a2 = new StringSelection(a);
                Toolkit.getDefaultToolkit().getSystemClipboard().setContents(a2, null);
                return;
            }
            catch (Exception a2) {
                // empty catch block
            }
        }
    }

    public void sendChatMessage(String a, boolean a2) {
    }

    public void handleInput() {
    }

    public void handleMouseInput() {
        GuiScreen a;
        GuiScreen guiScreen = a;
        ((Gui)a)();
        guiScreen.buttonList = Lists.newArrayList();
        guiScreen.labelList = Lists.newArrayList();
        guiScreen.allowUserInput = false;
    }

    public void mouseClicked(int a, int a2, int a3) throws IOException {
        if (a3 == 0) {
            GuiScreen a4;
            int a5;
            int n = a5 = 0;
            while (n < a4.buttonList.size()) {
                GuiButton a6 = (GuiButton)a4.buttonList.get(a5);
                if (a6.mousePressed(a4.mc, a, a2)) {
                    GuiButton guiButton = a4.selectedButton = a6;
                    guiButton.playPressSound(a4.mc.getSoundHandler());
                    a4.actionPerformed(guiButton);
                }
                n = ++a5;
            }
        }
    }

    public static boolean isKeyComboCtrlV(int a) {
        if (a == 30 && GuiScreen.isAltKeyDown() && !GuiScreen.doesGuiPauseGame() && !GuiScreen.isShiftKeyDown()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public void handleKeyboardInput() throws IOException {
        GuiScreen a;
        int a2 = Mouse.getEventX() * a.eventButton / a.mc.leftClickCounter;
        int a3 = a.width - Mouse.getEventY() * a.width / a.mc.tempDisplayHeight - 1;
        int a4 = Mouse.getEventButton();
        if (Mouse.getEventButtonState()) {
            if (a.mc.gameSettings.flag21) {
                int n = a.height;
                a.height = n + 1;
                if (n > 0) {
                    return;
                }
            }
            GuiScreen guiScreen = a;
            guiScreen.touchValue = a4;
            guiScreen.lastMouseEvent = Minecraft.getSystemTime();
            a.mouseClicked(a2, a3, a.touchValue);
            return;
        }
        if (a4 != -1) {
            if (a.mc.gameSettings.flag21) {
                if (--a.height > 0) {
                    return;
                }
            }
            a.touchValue = -1;
            a.mouseReleased(a2, a3, a4);
            return;
        }
        if (a.touchValue != -1 && a.lastMouseEvent > 0L) {
            void a5;
            long l = Minecraft.getSystemTime() - a.lastMouseEvent;
            GuiScreen guiScreen = a;
            guiScreen.mouseClickMove(a2, a3, guiScreen.touchValue, (long)a5);
        }
    }

    public boolean handleComponentClick(IChatComponent a) {
        GuiScreen a2;
        if (a == null) {
            return false;
        }
        ClickEvent a3 = a.getChatStyle().getChatClickEvent();
        if (GuiScreen.doesGuiPauseGame()) {
            if (a.getChatStyle().getFormattingCode() != null) {
                a2.sendChatMessage(a.getChatStyle().getFormattingCode(), false);
            }
        } else if (a3 != null) {
            block23: {
                if (a3.getAction() == ClickEvent$Action.OPEN_URL) {
                    if (!a2.mc.gameSettings.fancyGraphics) {
                        return false;
                    }
                    try {
                        URI a4 = new URI(a3.toString());
                        String a5 = a4.getScheme();
                        if (a5 == null) {
                            throw new URISyntaxException(a3.toString(), "Missing protocol");
                        }
                        if (!PROTOCOLS.contains(a5.toLowerCase())) {
                            throw new URISyntaxException(a3.toString(), new StringBuilder().insert(0, "Unsupported protocol: ").append(a5.toLowerCase()).toString());
                        }
                        if (a2.mc.gameSettings.reducedDebugInfo) {
                            a2.clickedLinkURI = a4;
                            a2.mc.displayGuiScreen(new GuiConfirmOpenLink((GuiYesNoCallback)a2, a3.toString(), 31102009, false));
                            break block23;
                        }
                        a2.openWebLink(a4);
                    }
                    catch (URISyntaxException a6) {
                        LOGGER.error(new StringBuilder().insert(0, "Can't open url for ").append(a3).toString(), (Throwable)a6);
                    }
                } else if (a3.getAction() == ClickEvent$Action.CHANGE_PAGE) {
                    URI a7 = new File(a3.toString()).toURI();
                    a2.openWebLink(a7);
                } else if (a3.getAction() == ClickEvent$Action.RUN_COMMAND) {
                    a2.sendChatMessage(a3.toString(), true);
                } else if (a3.getAction() == ClickEvent$Action.OPEN_FILE) {
                    a2.setText(a3.toString(), false);
                } else if (a3.getAction() == ClickEvent$Action.SUGGEST_COMMAND) {
                    ChatUserInfo a8 = a2.mc.getTwitchStream().func_152926_a(a3.toString());
                    if (a8 != null) {
                        a2.mc.displayGuiScreen(new GuiTwitchUserMode(a2.mc.getTwitchStream(), a8));
                    } else {
                        LOGGER.error("Tried to handle twitch user but couldn't find them!");
                    }
                } else {
                    LOGGER.error(new StringBuilder().insert(0, "Don't know how to handle ").append(a3).toString());
                }
            }
            return true;
        }
        return false;
    }

    public void drawWorldBackground(int a) {
        GuiScreen a2;
        if (!a2.allowUserInput) {
            a2.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
            GuiScreen guiScreen = a2;
            GuiScreen guiScreen2 = a2;
            GuiScreen.drawScaledCustomSizeModalRect(0, 0, 0.0f, 0.0f, guiScreen.eventButton, guiScreen.width, guiScreen2.eventButton, guiScreen2.width, a2.eventButton, a2.width);
            return;
        }
        GlStateManager.disableAlpha();
        GlStateManager.disableCull();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a3 = tessellator.getWorldRenderer();
        a2.mc.getTextureManager().deleteTexture((ResourceLocation)((Object)itemRender));
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float f = 32.0f;
        WorldRenderer worldRenderer = a3;
        WorldRenderer worldRenderer2 = a3;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer2.pos(0.0, a2.width, 0.0).tex(0.0, (float)a2.width / 32.0f + (float)a).color(64, 64, 64, 255).noColor();
        GuiScreen guiScreen = a2;
        a3.pos(a2.eventButton, a2.width, 0.0).tex((float)guiScreen.eventButton / 32.0f, (float)a2.width / 32.0f + (float)a).color(64, 64, 64, 255).noColor();
        worldRenderer.pos(guiScreen.eventButton, 0.0, 0.0).tex((float)a2.eventButton / 32.0f, a).color(64, 64, 64, 255).noColor();
        worldRenderer.pos(0.0, 0.0, 0.0).tex(0.0, a).color(64, 64, 64, 255).noColor();
        tessellator.<clinit>();
    }

    public void drawBackground(int a) {
        GuiScreen a2;
        if (a2.mc.theWorld != null) {
            GuiScreen guiScreen = a2;
            guiScreen.drawTexturedModalRect(0, 0, guiScreen.eventButton, a2.width, -1072689136, -804253680);
            return;
        }
        a2.drawWorldBackground(a);
    }

    public void updateScreen() throws IOException {
        GuiScreen a;
        if (Mouse.isCreated()) {
            while (Mouse.next()) {
                a.handleKeyboardInput();
            }
        }
        if (Keyboard.isCreated()) {
            while (Keyboard.next()) {
                a.drawDefaultBackground();
            }
        }
    }

    public void setWorldAndResolution(Minecraft a, int a2, int a3) {
        GuiScreen a4;
        a4.onResize(a, a2, a3);
    }

    public void onGuiClosed() {
    }

    public static boolean isAltKeyDown() {
        block8: {
            block7: {
                block4: {
                    block6: {
                        block5: {
                            if (!Minecraft.inGameHasFocus) break block4;
                            if (Keyboard.isKeyDown((int)219)) break block5;
                            if (!Keyboard.isKeyDown((int)220)) break block6;
                        }
                        return true;
                    }
                    return false;
                }
                if (Keyboard.isKeyDown((int)29)) break block7;
                if (!Keyboard.isKeyDown((int)157)) break block8;
            }
            return true;
        }
        return false;
    }

    public static boolean isKeyComboCtrlC(int a) {
        if (a == 45 && GuiScreen.isAltKeyDown() && !GuiScreen.doesGuiPauseGame() && !GuiScreen.isShiftKeyDown()) {
            return true;
        }
        return false;
    }

    public void mouseClickMove(int a, int a2, int a3, long a4) {
    }

    public void drawDefaultBackground() throws IOException {
        GuiScreen a;
        if (Keyboard.getEventKeyState()) {
            a.keyTyped(Keyboard.getEventCharacter(), Keyboard.getEventKey());
        }
        a.mc.refreshResources();
    }

    static {
        LOGGER = LogManager.getLogger();
        Object[] objectArray = new String[2];
        objectArray[0] = "http";
        objectArray[1] = "https";
        PROTOCOLS = Sets.newHashSet((Object[])objectArray);
        NEWLINE_SPLITTER = Splitter.on((char)'\n');
    }

    public static boolean isKeyComboCtrlA(int a) {
        if (a == 47 && GuiScreen.isAltKeyDown() && !GuiScreen.doesGuiPauseGame() && !GuiScreen.isShiftKeyDown()) {
            return true;
        }
        return false;
    }

    public void onResize(Minecraft a, int a2, int a3) {
        GuiScreen a4;
        GuiScreen guiScreen = a4;
        a4.mc = a;
        guiScreen.itemRender = a4.mc.getRenderItem();
        guiScreen.fontRendererObj = a.standardGalacticFontRenderer;
        a4.eventButton = a2;
        a4.width = a3;
        a4.buttonList.clear();
        a4.initGui();
    }

    public void mouseReleased(int a, int a2, int a3) {
        GuiScreen a4;
        if (a4.selectedButton != null && a3 == 0) {
            a4.selectedButton.drawButtonForegroundLayer(a, a2);
            a4.selectedButton = null;
        }
    }
}

