/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S46PacketSetCompressionLevel
implements Packet {
    private int field_179761_a;

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S46PacketSetCompressionLevel a2;
        a.writeVarIntToBuffer(a2.field_179761_a);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.field_179761_a = a.readVarIntFromBuffer();
    }

    public void processPacket(INetHandlerPlayClient a) {
        S46PacketSetCompressionLevel a2;
        a.handleSetCompressionLevel(a2);
    }

    public int func_179760_a() {
        S46PacketSetCompressionLevel a;
        return a.field_179761_a;
    }

    public S46PacketSetCompressionLevel() {
        S46PacketSetCompressionLevel a;
    }
}

