/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.realms;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.handshake.client.C00Handshake;
import net.minecraft.network.status.client.C00PacketServerQuery;
import net.minecraft.realms.RealmsServerAddress;
import net.minecraft.realms.RealmsServerPing;
import net.minecraft.realms.RealmsServerStatusPinger$1;
import net.minecraft.realms.RealmsSharedConstants;
import net.minecraft.util.ChatComponentText;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class RealmsServerStatusPinger {
    private static final Logger LOGGER;
    private final List connections;

    public static Logger access$000() {
        return LOGGER;
    }

    public static RealmsServerStatusPinger() {
        LOGGER = LogManager.getLogger();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void tick() {
        RealmsServerStatusPinger a;
        List list = a.connections;
        synchronized (list) {
            Iterator a2 = a.connections.iterator();
            while (a2.hasNext()) {
                NetworkManager a3 = (NetworkManager)((Object)a2.next());
                if (!a3.getIsencrypted()) continue;
                a2.remove();
                a3.closeChannel(new ChatComponentText("Cancelled"));
            }
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void removeAll() {
        RealmsServerStatusPinger a;
        List list = a.connections;
        synchronized (list) {
            Iterator a2 = a.connections.iterator();
            while (a2.hasNext()) {
                NetworkManager a3 = (NetworkManager)((Object)a2.next());
                if (a3.getIsencrypted()) {
                    a3.disableAutoRead();
                    continue;
                }
                a2.remove();
                a3.processReceivedPackets();
            }
            return;
        }
    }

    public void pingServer(String a, RealmsServerPing a2) throws UnknownHostException {
        if (a != null && !a.startsWith("0.0.0.0") && !a.isEmpty()) {
            RealmsServerStatusPinger a3;
            RealmsServerAddress a4 = RealmsServerAddress.parseString(a);
            NetworkManager a5 = NetworkManager.func_181124_a(InetAddress.getByName(a4.getHost()), a4.getPort(), false);
            a3.connections.add(a5);
            a5.setNetHandler(new RealmsServerStatusPinger$1(a3, a2, a5, a));
            try {
                NetworkManager networkManager = a5;
                networkManager.sendPacket(new C00Handshake(RealmsSharedConstants.NETWORK_PROTOCOL_VERSION, a4.getHost(), a4.getPort(), EnumConnectionState.PLAY));
                NetworkManager networkManager2 = a5;
                networkManager.sendPacket(new C00PacketServerQuery());
                return;
            }
            catch (Throwable a6) {
                LOGGER.error((Object)a6);
            }
        }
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

