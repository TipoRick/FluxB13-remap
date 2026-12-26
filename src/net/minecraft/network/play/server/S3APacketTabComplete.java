/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S3APacketTabComplete
implements Packet {
    private String[] matches;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        int n;
        S3APacketTabComplete a2;
        a.writeVarIntToBuffer(a2.matches.length);
        String[] stringArray = a2.matches;
        int n2 = a2.matches.length;
        int n3 = n = 0;
        while (n3 < n2) {
            void a3;
            String string = stringArray[n];
            a.writeString((String)a3);
            n3 = ++n;
        }
    }

    public S3APacketTabComplete() {
        S3APacketTabComplete a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S3APacketTabComplete a2;
        a.handleTabComplete(a2);
    }

    public String[] func_149630_c() {
        S3APacketTabComplete a;
        return a.matches;
    }

    public S3APacketTabComplete(String[] stringArray) {
        S3APacketTabComplete a;
        a.matches = stringArray;
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S3APacketTabComplete a2;
        int a3;
        a2.matches = new String[a.readVarIntFromBuffer()];
        int n = a3 = 0;
        while (n < a2.matches.length) {
            a2.matches[a3++] = a.readStringFromBuffer(Short.MAX_VALUE);
            n = a3;
        }
    }
}

