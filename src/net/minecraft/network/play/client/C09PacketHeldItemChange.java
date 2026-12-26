/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.client;

import java.io.IOException;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayServer;

public class C09PacketHeldItemChange
implements Packet {
    private int slotId;

    public int getSlotId() {
        C09PacketHeldItemChange a;
        return a.slotId;
    }

    public C09PacketHeldItemChange(int n) {
        C09PacketHeldItemChange a;
        a.slotId = n;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        C09PacketHeldItemChange a2;
        a.writeShort(a2.slotId);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        a.slotId = a.readShort();
    }

    public C09PacketHeldItemChange() {
        C09PacketHeldItemChange a;
    }

    public void processPacket(INetHandlerPlayServer a) {
        C09PacketHeldItemChange a2;
        a.processHeldItemChange(a2);
    }
}

