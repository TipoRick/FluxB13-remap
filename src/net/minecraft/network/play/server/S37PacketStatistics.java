/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.network.play.server;

import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.network.Packet;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;

public class S37PacketStatistics
implements Packet {
    private Map field_148976_a;

    public S37PacketStatistics(Map map) {
        S37PacketStatistics a;
        a.field_148976_a = map;
    }

    public S37PacketStatistics() {
        S37PacketStatistics a;
    }

    public void processPacket(INetHandlerPlayClient a) {
        S37PacketStatistics a2;
        a.handleStatistics(a2);
    }

    @Override
    public void readPacketData(PacketBuffer a) throws IOException {
        Iterator iterator;
        S37PacketStatistics a2;
        S37PacketStatistics s37PacketStatistics = a2;
        a.writeVarIntToBuffer(s37PacketStatistics.field_148976_a.size());
        Iterator iterator2 = iterator = s37PacketStatistics.field_148976_a.entrySet().iterator();
        while (iterator2.hasNext()) {
            Map.Entry a3 = iterator.next();
            a.writeString(((StatBase)a3.getKey()).statId);
            a.writeVarIntToBuffer((Integer)a3.getValue());
            iterator2 = iterator;
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void writePacketData(PacketBuffer packetBuffer) throws IOException {
        int a;
        void a2;
        int a3 = a2.readVarIntFromBuffer();
        this.field_148976_a = Maps.newHashMap();
        int n = a = 0;
        while (n < a3) {
            void v1 = a2;
            StatBase a4 = StatList.getOneShotStat(v1.readStringFromBuffer(Short.MAX_VALUE));
            int a5 = v1.readVarIntFromBuffer();
            if (a4 != null) {
                S37PacketStatistics a6;
                a6.field_148976_a.put(a4, a5);
            }
            n = ++a;
        }
    }

    public Map func_148974_c() {
        S37PacketStatistics a;
        return a.field_148976_a;
    }
}

