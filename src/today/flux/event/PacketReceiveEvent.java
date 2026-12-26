/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import net.minecraft.network.Packet;

public class PacketReceiveEvent
extends EventCancellable {
    public Packet packet;

    public Packet getPacket() {
        PacketReceiveEvent a;
        return a.packet;
    }

    public PacketReceiveEvent(Packet packet) {
        PacketReceiveEvent a;
        a.packet = packet;
    }

    public void setPacket(Packet a) {
        a.packet = a;
    }
}

