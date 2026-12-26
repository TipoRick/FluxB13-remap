/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

import java.io.IOException;
import net.minecraft.block.BlockPressurePlate$1;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S42PacketCombatEvent$Event;
import net.minecraft.util.CombatTracker;

public class S42PacketCombatEvent
implements Packet {
    public int field_179774_b;
    public int field_179775_c;
    public S42PacketCombatEvent$Event eventType;
    public String deathMessage;
    public int field_179772_d;

    public S42PacketCombatEvent() {
        S42PacketCombatEvent a;
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        S42PacketCombatEvent a2;
        S42PacketCombatEvent s42PacketCombatEvent = a2;
        a.writeEnumValue(s42PacketCombatEvent.eventType);
        if (s42PacketCombatEvent.eventType == S42PacketCombatEvent$Event.ENTITY_DIED) {
            PacketBuffer packetBuffer = a;
            packetBuffer.writeVarIntToBuffer(a2.field_179774_b);
            packetBuffer.writeInt(a2.field_179775_c);
            return;
        }
        if (a2.eventType == S42PacketCombatEvent$Event.END_COMBAT) {
            PacketBuffer packetBuffer = a;
            packetBuffer.writeVarIntToBuffer(a2.field_179772_d);
            packetBuffer.writeInt(a2.field_179775_c);
            a.writeString(a2.deathMessage);
        }
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public S42PacketCombatEvent(CombatTracker combatTracker, S42PacketCombatEvent$Event s42PacketCombatEvent$Event) {
        void a;
        S42PacketCombatEvent a2;
        a2.eventType = a;
        EntityLivingBase a3 = combatTracker.getFighter();
        switch (BlockPressurePlate$1.field_180127_a[a.ordinal()]) {
            case 1: {
                void a4;
                a2.field_179774_b = a4.func_180134_f();
                a2.field_179775_c = a3 == null ? -1 : a3.getPortalCooldown();
                return;
            }
            case 2: {
                void a4;
                a2.field_179772_d = a4.func_94550_c().getPortalCooldown();
                a2.field_179775_c = a3 == null ? -1 : a3.getPortalCooldown();
                a2.deathMessage = a4.getDeathMessage().getFormattedText();
                return;
            }
        }
    }

    public void processPacket(INetHandlerPlayClient a) {
        S42PacketCombatEvent a2;
        a.handleCombatEvent(a2);
    }

    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        S42PacketCombatEvent a2;
        a2.eventType = (S42PacketCombatEvent$Event)a.readEnumValue(S42PacketCombatEvent$Event.class);
        if (a2.eventType == S42PacketCombatEvent$Event.ENTITY_DIED) {
            S42PacketCombatEvent s42PacketCombatEvent = a2;
            s42PacketCombatEvent.field_179774_b = a.readVarIntFromBuffer();
            s42PacketCombatEvent.field_179775_c = a.readInt();
            return;
        }
        if (a2.eventType == S42PacketCombatEvent$Event.END_COMBAT) {
            S42PacketCombatEvent s42PacketCombatEvent = a2;
            PacketBuffer packetBuffer = a;
            a2.field_179772_d = packetBuffer.readVarIntFromBuffer();
            s42PacketCombatEvent.field_179775_c = packetBuffer.readInt();
            s42PacketCombatEvent.deathMessage = a.readStringFromBuffer(Short.MAX_VALUE);
        }
    }
}

