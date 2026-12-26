/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import net.minecraft.network.Packet;

public class PacketSendEvent
extends EventCancellable {
    private Packet packet;

    public PacketSendEvent(Packet packet) {
        PacketSendEvent a;
        a.packet = packet;
    }

    public Packet getPacket() {
        PacketSendEvent a;
        return a.packet;
    }

    public void setPacket(Packet a) {
        a.packet = a;
    }
}

