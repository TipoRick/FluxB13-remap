/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;

public class S09PacketHeldItemChange
implements Packet {
    private int heldItemHotbarIndex;

    public S09PacketHeldItemChange(int n) {
        S09PacketHeldItemChange a;
        a.heldItemHotbarIndex = n;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S09PacketHeldItemChange a2;
        a.handleHeldItemChange(a2);
    }

    public S09PacketHeldItemChange() {
        S09PacketHeldItemChange a;
    }

    public int getHeldItemHotbarIndex() {
        S09PacketHeldItemChange a;
        return a.heldItemHotbarIndex;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        a.heldItemHotbarIndex = a.readByte();
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S09PacketHeldItemChange a2;
        a.writeByte(a2.heldItemHotbarIndex);
    }
}

