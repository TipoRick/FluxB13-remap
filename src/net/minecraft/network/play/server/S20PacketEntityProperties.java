/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.network.play.server;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.ai.attributes.IAttributeInstance;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.network.play.server.S20PacketEntityProperties$Snapshot;

public class S20PacketEntityProperties
implements Packet {
    private final List field_149444_b;
    private int entityId;

    /*
     * WARNING - void declaration
     */
    @Override
    public void readPacketData(PacketBuffer packetBuffer) throws IOException {
        S20PacketEntityProperties a;
        void a2;
        void v0 = a2;
        v0.writeVarIntToBuffer(a.entityId);
        v0.writeInt(this.field_149444_b.size());
        Iterator iterator = a.field_149444_b.iterator();
        while (iterator.hasNext()) {
            S20PacketEntityProperties$Snapshot a3 = (S20PacketEntityProperties$Snapshot)iterator.next();
            a2.writeString(a3.func_151409_a());
            a2.writeDouble(a3.func_151410_b());
            S20PacketEntityProperties$Snapshot s20PacketEntityProperties$Snapshot = a3;
            a2.writeVarIntToBuffer(s20PacketEntityProperties$Snapshot.func_151408_c().size());
            Iterator iterator2 = s20PacketEntityProperties$Snapshot.func_151408_c().iterator();
            Iterator iterator3 = iterator2;
            while (iterator3.hasNext()) {
                void a4;
                AttributeModifier attributeModifier = (AttributeModifier)iterator2.next();
                iterator3 = iterator2;
                void v3 = a2;
                v3.writeUuid(a4.getID());
                v3.writeDouble(a4.getAmount());
                a2.writeByte(a4.hashCode());
            }
        }
    }

    public int getEntityId() {
        S20PacketEntityProperties a;
        return a.entityId;
    }

    public S20PacketEntityProperties() {
        S20PacketEntityProperties a;
        a.field_149444_b = Lists.newArrayList();
    }

    /*
     * WARNING - void declaration
     */
    public S20PacketEntityProperties(int n, Collection collection) {
        Iterator iterator;
        void a;
        S20PacketEntityProperties a2;
        a2.field_149444_b = Lists.newArrayList();
        a2.entityId = a;
        Iterator iterator2 = iterator = collection.iterator();
        while (iterator2.hasNext()) {
            void a3;
            IAttributeInstance iAttributeInstance = (IAttributeInstance)iterator.next();
            iterator2 = iterator;
            a2.field_149444_b.add(new S20PacketEntityProperties$Snapshot(a2, a3.getAttribute().getAttributeUnlocalizedName(), a3.getBaseValue(), a3.func_111122_c()));
        }
    }

    public List func_149441_d() {
        S20PacketEntityProperties a;
        return a.field_149444_b;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S20PacketEntityProperties a2;
        a.handleEntityProperties(a2);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer a) throws IOException {
        int a2;
        PacketBuffer packetBuffer = a;
        a4.entityId = packetBuffer.readVarIntFromBuffer();
        int a3 = packetBuffer.readInt();
        int n = a2 = 0;
        while (n < a3) {
            S20PacketEntityProperties a4;
            int a5;
            PacketBuffer packetBuffer2 = a;
            String a6 = packetBuffer2.readStringFromBuffer(64);
            double a7 = packetBuffer2.readDouble();
            ArrayList a8 = Lists.newArrayList();
            int a9 = packetBuffer2.readVarIntFromBuffer();
            int n2 = a5 = 0;
            while (n2 < a9) {
                void a10;
                UUID uUID = a.readUuid();
                a8.add(new AttributeModifier((UUID)a10, "Unknown synced attribute modifier", a.readDouble(), a.readByte()));
                n2 = ++a5;
            }
            a4.field_149444_b.add(new S20PacketEntityProperties$Snapshot(a4, a6, a7, a8));
            n = ++a2;
        }
    }
}

