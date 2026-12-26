/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.multiplayer;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.multiplayer.GuiConnecting$1;
import net.minecraft.client.multiplayer.ServerAddress;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.resources.I18n;
import net.minecraft.network.NetworkManager;
import net.minecraft.util.ChatComponentText;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import today.flux.Flux;

public class GuiConnecting
extends GuiScreen {
    private static final AtomicInteger CONNECTION_ID;
    private final GuiScreen previousGuiScreen;
    private static final Logger logger;
    private boolean cancel;
    private NetworkManager networkManager;

    /*
     * WARNING - void declaration
     */
    public GuiConnecting(GuiScreen guiScreen, Minecraft minecraft, ServerData serverData) {
        void a;
        void a2;
        void a3;
        GuiConnecting a4;
        GuiConnecting guiConnecting = a4;
        guiConnecting.mc = a3;
        guiConnecting.previousGuiScreen = a2;
        ServerAddress a5 = ServerAddress.fromString(serverData.gameVersion);
        a3.loadWorld(null);
        a3.setServerData((ServerData)a);
        a4.connect(a5.getIP(), a5.getPort());
        Flux.fluxClient.serverData = a;
    }

    public static NetworkManager access$100(GuiConnecting a) {
        return a.networkManager;
    }

    public static Logger access$300() {
        return logger;
    }

    public static void updateScreen() {
        CONNECTION_ID = new AtomicInteger(0);
        logger = LogManager.getLogger();
    }

    public static GuiScreen access$200(GuiConnecting a) {
        return a.previousGuiScreen;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiConnecting guiConnecting;
        GuiConnecting a4;
        GuiConnecting guiConnecting2 = a4;
        guiConnecting2();
        if (guiConnecting2.networkManager == null) {
            GuiConnecting guiConnecting3 = a4;
            guiConnecting3.drawCenteredString(guiConnecting3.fontRendererObj, I18n.format("connect.connecting", new Object[0]), a4.eventButton / 2, a4.width / 2 - 50, 0xFFFFFF);
            guiConnecting = a4;
        } else {
            GuiConnecting guiConnecting4 = a4;
            guiConnecting4.drawCenteredString(guiConnecting4.fontRendererObj, I18n.format("connect.authorizing", new Object[0]), a4.eventButton / 2, a4.width / 2 - 50, 0xFFFFFF);
            guiConnecting = a4;
        }
        super.drawScreen(a, a2, a3);
    }

    public static boolean access$000(GuiConnecting a) {
        return a.cancel;
    }

    @Override
    public void initGui() {
        GuiConnecting a;
        GuiConnecting guiConnecting = a;
        guiConnecting.buttonList.clear();
        guiConnecting.buttonList.add(new GuiButton(0, a.eventButton / 2 - 100, a.width / 4 + 120 + 12, I18n.format("gui.cancel", new Object[0])));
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

    public static NetworkManager access$102(GuiConnecting a, NetworkManager a2) {
        a.networkManager = a2;
        return a.networkManager;
    }

    public static Minecraft method191(GuiConnecting a) {
        return a.mc;
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
    }

    private void connect(String a, int a2) {
        GuiConnecting a3;
        logger.info(new StringBuilder().insert(0, "Connecting to ").append(a).append(", ").append(a2).toString());
        new GuiConnecting$1(a3, "Server Connector #" + CONNECTION_ID.incrementAndGet(), a, a2).start();
    }

    public static Minecraft method192(GuiConnecting a) {
        return a.mc;
    }

    /*
     * WARNING - void declaration
     */
    public GuiConnecting(GuiScreen guiScreen, Minecraft minecraft, String string, int n) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiConnecting a5;
        GuiConnecting guiConnecting = a5;
        guiConnecting.mc = a4;
        guiConnecting.previousGuiScreen = a3;
        minecraft.loadWorld(null);
        a5.connect((String)a2, (int)a);
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        if (a.width == 0) {
            GuiConnecting a2;
            a2.cancel = true;
            if (a2.networkManager != null) {
                a2.networkManager.closeChannel(new ChatComponentText("Aborted"));
            }
            GuiConnecting guiConnecting = a2;
            guiConnecting.mc.displayGuiScreen(guiConnecting.previousGuiScreen);
        }
    }

    public static Minecraft method193(GuiConnecting a) {
        return a.mc;
    }

    public static Minecraft method194(GuiConnecting a) {
        return a.mc;
    }

    public static Minecraft method195(GuiConnecting a) {
        return a.mc;
    }
}

