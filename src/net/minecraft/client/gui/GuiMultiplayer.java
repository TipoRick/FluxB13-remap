/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.Lists
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenAddServer;
import net.minecraft.client.gui.GuiScreenServerList;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.gui.ServerListEntryLanDetected;
import net.minecraft.client.gui.ServerListEntryLanScan;
import net.minecraft.client.gui.ServerListEntryNormal;
import net.minecraft.client.gui.ServerSelectionList;
import net.minecraft.client.multiplayer.GuiConnecting;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.ServerList;
import net.minecraft.client.network.LanServerDetector$LanServer;
import net.minecraft.client.network.LanServerDetector$LanServerList;
import net.minecraft.client.network.LanServerDetector$ThreadLanServerFind;
import net.minecraft.client.network.OldServerPinger;
import net.minecraft.client.resources.I18n;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import today.flux.gui.Class566;

public class GuiMultiplayer
extends GuiScreen
implements GuiYesNoCallback {
    private final OldServerPinger oldServerPinger;
    private boolean deletingServer;
    private LanServerDetector$ThreadLanServerFind lanServerDetector;
    private ServerSelectionList serverListSelector;
    private boolean addingServer;
    private static final Logger logger;
    private ServerData selectedServer;
    private boolean editingServer;
    private GuiScreen parentScreen;
    private GuiButton btnEditServer;
    private GuiButton btnSelectServer;
    private String hoveringText;
    private boolean directConnect;
    private ServerList savedServerList;
    private LanServerDetector$LanServerList lanServerList;
    private GuiButton btnDeleteServer;
    private boolean initialized;

    @Override
    public void mouseClicked(int a, int a2, int a3) {
        GuiMultiplayer a4;
        GuiMultiplayer guiMultiplayer = a4;
        super.mouseReleased(a, a2, a3);
        guiMultiplayer.serverListSelector.method299(a, a2, a3);
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiMultiplayer a4;
        GuiMultiplayer guiMultiplayer = a4;
        guiMultiplayer.hoveringText = null;
        guiMultiplayer();
        guiMultiplayer.serverListSelector.drawScreen(a, a2, a3);
        guiMultiplayer.drawCenteredString((FontRenderer)((Object)guiMultiplayer.lanServerDetector), I18n.format("multiplayer.title", new Object[0]), (int)(a4.parentScreen / 2), 20, 0xFFFFFF);
        GuiMultiplayer guiMultiplayer2 = a4;
        super.drawScreen(a, a2, a3);
        if (guiMultiplayer2.hoveringText != null) {
            GuiMultiplayer guiMultiplayer3 = a4;
            guiMultiplayer3.drawHoveringText(Lists.newArrayList((Iterable)Splitter.on((String)"\n").split((CharSequence)guiMultiplayer3.hoveringText)), a, a2);
        }
    }

    private void connectToServer(ServerData a) {
        GuiMultiplayer a2;
        GuiMultiplayer guiMultiplayer = a2;
        a2.directConnect.displayGuiScreen(new GuiConnecting(guiMultiplayer, (Minecraft)guiMultiplayer.directConnect, a));
    }

    public OldServerPinger getOldServerPinger() {
        GuiMultiplayer a;
        return a.oldServerPinger;
    }

    public ServerList getServerList() {
        GuiMultiplayer a;
        return a.savedServerList;
    }

    public void func_175391_a(ServerListEntryNormal a, int a2, boolean a3) {
        GuiMultiplayer a4;
        int a5 = a3 ? 0 : a2 - 1;
        GuiMultiplayer guiMultiplayer = a4;
        guiMultiplayer.savedServerList.swapServers(a2, a5);
        if (guiMultiplayer.serverListSelector.getScrollBarX() == a2) {
            a4.selectServer(a5);
        }
        GuiMultiplayer guiMultiplayer2 = a4;
        guiMultiplayer2.serverListSelector.func_148195_a(guiMultiplayer2.savedServerList);
    }

    public boolean func_175392_a(ServerListEntryNormal a, int a2) {
        GuiMultiplayer a3;
        if (a2 < a3.savedServerList.countServers() - 1) {
            return true;
        }
        return false;
    }

    public GuiMultiplayer(GuiScreen guiScreen) {
        GuiMultiplayer a;
        GuiMultiplayer guiMultiplayer = a;
        a.oldServerPinger = new OldServerPinger();
        a.parentScreen = guiScreen;
    }

    @Override
    private void initGui() {
        GuiMultiplayer a;
        a.directConnect.displayGuiScreen(new GuiMultiplayer(a.parentScreen));
    }

    public void func_175393_b(ServerListEntryNormal a, int a2, boolean a3) {
        GuiMultiplayer a4;
        int a5 = a3 ? a4.savedServerList.countServers() - 1 : a2 + 1;
        GuiMultiplayer guiMultiplayer = a4;
        guiMultiplayer.savedServerList.swapServers(a2, a5);
        if (guiMultiplayer.serverListSelector.getScrollBarX() == a2) {
            a4.selectServer(a5);
        }
        GuiMultiplayer guiMultiplayer2 = a4;
        guiMultiplayer2.serverListSelector.func_148195_a(guiMultiplayer2.savedServerList);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3) throws IOException {
        GuiMultiplayer a4;
        GuiMultiplayer guiMultiplayer = a4;
        super.mouseClicked(a, a2, a3);
        guiMultiplayer.serverListSelector.method305(a, a2, a3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiMultiplayer a3;
        int a4 = a3.serverListSelector.getScrollBarX();
        GuiListExtended$IGuiListEntry a5 = a4 < 0 ? null : a3.serverListSelector.getListEntry(a4);
        if (a2 == 63) {
            a3.initGui();
            return;
        }
        if (a4 >= 0) {
            if (a2 == 200) {
                if (GuiMultiplayer.doesGuiPauseGame()) {
                    if (a4 <= 0 || !(a5 instanceof ServerListEntryNormal)) return;
                    GuiMultiplayer guiMultiplayer = a3;
                    int n = a4;
                    guiMultiplayer.savedServerList.swapServers(n, n - 1);
                    guiMultiplayer.selectServer(guiMultiplayer.serverListSelector.getScrollBarX() - 1);
                    guiMultiplayer.serverListSelector.setSlotXBoundsFromLeft(-a3.serverListSelector.func_148135_f());
                    guiMultiplayer.serverListSelector.func_148195_a(a3.savedServerList);
                    return;
                }
                if (a4 > 0) {
                    GuiMultiplayer guiMultiplayer = a3;
                    guiMultiplayer.selectServer(guiMultiplayer.serverListSelector.getScrollBarX() - 1);
                    guiMultiplayer.serverListSelector.setSlotXBoundsFromLeft(-a3.serverListSelector.func_148135_f());
                    if (!(guiMultiplayer.serverListSelector.getListEntry(a3.serverListSelector.getScrollBarX()) instanceof ServerListEntryLanScan)) return;
                    GuiMultiplayer guiMultiplayer2 = a3;
                    if (a3.serverListSelector.getScrollBarX() > 0) {
                        guiMultiplayer2.selectServer(a3.serverListSelector.getSize() - 1);
                        GuiMultiplayer guiMultiplayer3 = a3;
                        guiMultiplayer3.serverListSelector.setSlotXBoundsFromLeft(-guiMultiplayer3.serverListSelector.func_148135_f());
                        return;
                    }
                    guiMultiplayer2.selectServer(-1);
                    return;
                }
                a3.selectServer(-1);
                return;
            }
            if (a2 == 208) {
                if (GuiMultiplayer.doesGuiPauseGame()) {
                    if (a4 >= a3.savedServerList.countServers() - 1) return;
                    GuiMultiplayer guiMultiplayer = a3;
                    int n = a4;
                    guiMultiplayer.savedServerList.swapServers(n, n + 1);
                    guiMultiplayer.selectServer(a4 + 1);
                    GuiMultiplayer guiMultiplayer4 = a3;
                    guiMultiplayer.serverListSelector.setSlotXBoundsFromLeft(guiMultiplayer4.serverListSelector.func_148135_f());
                    guiMultiplayer4.serverListSelector.func_148195_a(a3.savedServerList);
                    return;
                }
                if (a4 < a3.serverListSelector.getSize()) {
                    GuiMultiplayer guiMultiplayer = a3;
                    guiMultiplayer.selectServer(guiMultiplayer.serverListSelector.getScrollBarX() + 1);
                    guiMultiplayer.serverListSelector.setSlotXBoundsFromLeft(a3.serverListSelector.func_148135_f());
                    if (!(guiMultiplayer.serverListSelector.getListEntry(a3.serverListSelector.getScrollBarX()) instanceof ServerListEntryLanScan)) return;
                    if (a3.serverListSelector.getScrollBarX() < a3.serverListSelector.getSize() - 1) {
                        GuiMultiplayer guiMultiplayer5 = a3;
                        guiMultiplayer5.selectServer(guiMultiplayer5.serverListSelector.getSize() + 1);
                        guiMultiplayer5.serverListSelector.setSlotXBoundsFromLeft(a3.serverListSelector.func_148135_f());
                        return;
                    }
                    a3.selectServer(-1);
                    return;
                }
                a3.selectServer(-1);
                return;
            }
            if (a2 != 28) {
                if (a2 != 156) {
                    super.keyTyped(a, a2);
                    return;
                }
            }
            GuiMultiplayer guiMultiplayer = a3;
            guiMultiplayer.actionPerformed((GuiButton)guiMultiplayer.serverListSelector.get(2));
            return;
        }
        super.keyTyped(a, a2);
    }

    public boolean func_175394_b(ServerListEntryNormal a, int a2) {
        if (a2 > 0) {
            return true;
        }
        return false;
    }

    @Override
    public void handleMouseInput() throws IOException {
        GuiMultiplayer a;
        GuiMultiplayer guiMultiplayer = a;
        super.handleKeyboardInput();
        guiMultiplayer.serverListSelector.bindAmountScrolled();
    }

    public void createButtons() {
        GuiMultiplayer a;
        Keyboard.enableRepeatEvents((boolean)false);
        if (a.lanServerDetector != null) {
            a.lanServerDetector.interrupt();
            a.lanServerDetector = null;
        }
        a.oldServerPinger.pingPendingNetworks();
    }

    public void selectServer(int a) {
        GuiMultiplayer a2;
        int n = a;
        a2.serverListSelector.setSelectedSlotIndex(n);
        GuiListExtended$IGuiListEntry a3 = n < 0 ? null : a2.serverListSelector.getListEntry(a);
        GuiMultiplayer guiMultiplayer = a2;
        guiMultiplayer.btnEditServer.enabled = false;
        guiMultiplayer.btnDeleteServer.enabled = false;
        guiMultiplayer.btnSelectServer.enabled = false;
        if (a3 != null && !(a3 instanceof ServerListEntryLanScan)) {
            a2.btnEditServer.enabled = true;
            if (a3 instanceof ServerListEntryNormal) {
                GuiMultiplayer guiMultiplayer2 = a2;
                guiMultiplayer2.btnDeleteServer.enabled = true;
                guiMultiplayer2.btnSelectServer.enabled = true;
            }
        }
    }

    @Override
    public void updateScreen() {
        GuiMultiplayer a;
        GuiMultiplayer guiMultiplayer = a;
        super.handleInput();
        if (guiMultiplayer.lanServerList.getWasUpdated()) {
            GuiMultiplayer guiMultiplayer2 = a;
            List a2 = guiMultiplayer2.lanServerList.getLanServers();
            guiMultiplayer2.lanServerList();
            guiMultiplayer2.serverListSelector.func_148194_a(a2);
        }
        a.oldServerPinger.<clinit>();
    }

    @Override
    public void onGuiClosed() {
        GuiMultiplayer a;
        a.btnDeleteServer = new GuiButton(7, (int)(a.parentScreen / 2 - 154), (int)(a.selectedServer - 28), 70, 20, I18n.format("selectServer.edit", new Object[0]));
        a.serverListSelector.add(a.btnDeleteServer);
        a.btnSelectServer = new GuiButton(2, (int)(a.parentScreen / 2 - 74), (int)(a.selectedServer - 28), 70, 20, I18n.format("selectServer.delete", new Object[0]));
        a.serverListSelector.add(a.btnSelectServer);
        a.btnEditServer = new GuiButton(1, (int)(a.parentScreen / 2 - 154), (int)(a.selectedServer - 52), 100, 20, I18n.format("selectServer.select", new Object[0]));
        a.serverListSelector.add(a.btnEditServer);
        a.serverListSelector.add(new GuiButton(4, (int)(a.parentScreen / 2 - 50), (int)(a.selectedServer - 52), 100, 20, I18n.format("selectServer.direct", new Object[0])));
        a.serverListSelector.add(new GuiButton(3, (int)(a.parentScreen / 2 + 4 + 50), (int)(a.selectedServer - 52), 100, 20, I18n.format("selectServer.add", new Object[0])));
        a.serverListSelector.add(new GuiButton(8, (int)(a.parentScreen / 2 + 4), (int)(a.selectedServer - 28), 70, 20, I18n.format("selectServer.refresh", new Object[0])));
        a.serverListSelector.add(new GuiButton(0, (int)(a.parentScreen / 2 + 4 + 76), (int)(a.selectedServer - 28), 75, 20, I18n.format("gui.cancel", new Object[0])));
        a.serverListSelector.add(new GuiButton(1337, (int)(a.parentScreen - 108), 7, 100, 20, "Proxy"));
        GuiMultiplayer guiMultiplayer = a;
        guiMultiplayer.selectServer(guiMultiplayer.serverListSelector.getScrollBarX());
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.enabled) {
            GuiListExtended$IGuiListEntry guiListExtended$IGuiListEntry;
            GuiMultiplayer a2;
            if (a2.serverListSelector.getScrollBarX() < 0) {
                guiListExtended$IGuiListEntry = null;
            } else {
                GuiMultiplayer guiMultiplayer = a2;
                guiListExtended$IGuiListEntry = guiMultiplayer.serverListSelector.getListEntry(guiMultiplayer.serverListSelector.getScrollBarX());
            }
            GuiListExtended$IGuiListEntry a3 = guiListExtended$IGuiListEntry;
            if (a.width == 2 && a3 instanceof ServerListEntryNormal) {
                String a4 = ((ServerListEntryNormal)a3).getServerData().serverIcon;
                if (a4 != null) {
                    a2.deletingServer = true;
                    String a5 = I18n.format("selectServer.deleteQuestion", new Object[0]);
                    String a6 = new StringBuilder().insert(0, "'").append(a4).append("' ").append(I18n.format("selectServer.deleteWarning", new Object[0])).toString();
                    String a7 = I18n.format("selectServer.deleteButton", new Object[0]);
                    String a8 = I18n.format("gui.cancel", new Object[0]);
                    GuiYesNo a9 = new GuiYesNo(a2, a5, a6, a7, a8, a2.serverListSelector.getScrollBarX());
                    a2.directConnect.displayGuiScreen(a9);
                    return;
                }
            } else {
                if (a.width == 1) {
                    a2.refreshServerList();
                    return;
                }
                if (a.width == 4) {
                    a2.directConnect = true;
                    GuiMultiplayer guiMultiplayer = a2;
                    guiMultiplayer.selectedServer = new ServerData(I18n.format("selectServer.defaultName", new Object[0]), "", false);
                    a2.directConnect.displayGuiScreen(new GuiScreenServerList(guiMultiplayer, guiMultiplayer.selectedServer));
                    return;
                }
                if (a.width == 3) {
                    a2.editingServer = true;
                    GuiMultiplayer guiMultiplayer = a2;
                    guiMultiplayer.selectedServer = new ServerData(I18n.format("selectServer.defaultName", new Object[0]), "", false);
                    a2.directConnect.displayGuiScreen(new GuiScreenAddServer(guiMultiplayer, guiMultiplayer.selectedServer));
                    return;
                }
                if (a.width == 7 && a3 instanceof ServerListEntryNormal) {
                    a2.initialized = true;
                    ServerData a10 = ((ServerListEntryNormal)a3).getServerData();
                    ServerData serverData = a10;
                    a2.selectedServer = new ServerData(serverData.serverIcon, serverData.gameVersion, false);
                    a2.selectedServer.copyFrom(a10);
                    GuiMultiplayer guiMultiplayer = a2;
                    a2.directConnect.displayGuiScreen(new GuiScreenAddServer(guiMultiplayer, guiMultiplayer.selectedServer));
                    return;
                }
                if (a.width == 0) {
                    GuiMultiplayer guiMultiplayer = a2;
                    guiMultiplayer.directConnect.displayGuiScreen(guiMultiplayer.parentScreen);
                    return;
                }
                if (a.width == 8) {
                    a2.initGui();
                    return;
                }
                if (a.width == 1337) {
                    a2.directConnect.displayGuiScreen(new Class566(a2));
                }
            }
        }
    }

    @Override
    public void confirmClicked(boolean a, int a2) {
        GuiListExtended$IGuiListEntry a3;
        GuiListExtended$IGuiListEntry guiListExtended$IGuiListEntry;
        GuiMultiplayer a4;
        if (a4.serverListSelector.getScrollBarX() < 0) {
            guiListExtended$IGuiListEntry = null;
        } else {
            GuiMultiplayer guiMultiplayer = a4;
            guiListExtended$IGuiListEntry = a3 = guiMultiplayer.serverListSelector.getListEntry(guiMultiplayer.serverListSelector.getScrollBarX());
        }
        if (a4.deletingServer) {
            a4.deletingServer = false;
            if (a && a3 instanceof ServerListEntryNormal) {
                GuiMultiplayer guiMultiplayer = a4;
                GuiMultiplayer guiMultiplayer2 = a4;
                guiMultiplayer.savedServerList.removeServerData(guiMultiplayer2.serverListSelector.getScrollBarX());
                guiMultiplayer.savedServerList.saveServerList();
                guiMultiplayer2.serverListSelector.setSelectedSlotIndex(-1);
                guiMultiplayer.serverListSelector.func_148195_a(a4.savedServerList);
            }
            a4.directConnect.displayGuiScreen(a4);
            return;
        }
        if (a4.directConnect) {
            a4.directConnect = false;
            GuiMultiplayer guiMultiplayer = a4;
            if (a) {
                guiMultiplayer.connectToServer(a4.selectedServer);
                return;
            }
            guiMultiplayer.directConnect.displayGuiScreen(a4);
            return;
        }
        if (a4.editingServer) {
            a4.editingServer = false;
            if (a) {
                GuiMultiplayer guiMultiplayer = a4;
                GuiMultiplayer guiMultiplayer3 = a4;
                guiMultiplayer.savedServerList.addServerData(guiMultiplayer3.selectedServer);
                guiMultiplayer.savedServerList.saveServerList();
                guiMultiplayer3.serverListSelector.setSelectedSlotIndex(-1);
                guiMultiplayer.serverListSelector.func_148195_a(a4.savedServerList);
            }
            a4.directConnect.displayGuiScreen(a4);
            return;
        }
        if (a4.initialized) {
            a4.initialized = false;
            if (a && a3 instanceof ServerListEntryNormal) {
                ServerData a5 = ((ServerListEntryNormal)a3).getServerData();
                GuiMultiplayer guiMultiplayer = a4;
                ServerData serverData = a5;
                serverData.serverIcon = a4.selectedServer.serverIcon;
                serverData.gameVersion = a4.selectedServer.gameVersion;
                a5.copyFrom(guiMultiplayer.selectedServer);
                guiMultiplayer.savedServerList.saveServerList();
                guiMultiplayer.serverListSelector.func_148195_a(a4.savedServerList);
            }
            a4.directConnect.displayGuiScreen(a4);
        }
    }

    public void setHoveringText(String a) {
        a.hoveringText = a;
    }

    /*
     * WARNING - void declaration
     */
    public void refreshServerList() {
        GuiListExtended$IGuiListEntry a;
        GuiListExtended$IGuiListEntry guiListExtended$IGuiListEntry;
        GuiMultiplayer a2;
        if (a2.serverListSelector.getScrollBarX() < 0) {
            guiListExtended$IGuiListEntry = null;
        } else {
            GuiMultiplayer guiMultiplayer = a2;
            guiListExtended$IGuiListEntry = a = guiMultiplayer.serverListSelector.getListEntry(guiMultiplayer.serverListSelector.getScrollBarX());
        }
        if (a instanceof ServerListEntryNormal) {
            a2.connectToServer(((ServerListEntryNormal)a).getServerData());
            return;
        }
        if (a instanceof ServerListEntryLanDetected) {
            void a3;
            LanServerDetector$LanServer lanServerDetector$LanServer = ((ServerListEntryLanDetected)a).getLanServer();
            a2.connectToServer(new ServerData(a3.getServerIpPort(), a3.getServerMotd(), true));
        }
    }

    public static void connectToSelected() {
        logger = LogManager.getLogger();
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

