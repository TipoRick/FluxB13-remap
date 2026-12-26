/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.HashBiMap
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 */
package net.minecraft.network;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.network.EnumConnectionState$1;
import net.minecraft.network.EnumConnectionState$2;
import net.minecraft.network.EnumConnectionState$3;
import net.minecraft.network.EnumConnectionState$4;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.Packet;
import org.apache.logging.log4j.LogManager;

public class EnumConnectionState
extends Enum {
    private static int field_181136_e;
    private final Map STATES_BY_CLASS;
    private static final EnumConnectionState[] STATES_BY_ID;
    public static final /* enum */ EnumConnectionState HANDSHAKING;
    private static final EnumConnectionState[] $VALUES;
    private static int field_181137_f;
    public static final /* enum */ EnumConnectionState PLAY;
    private static final Map directionMaps;
    public static final /* enum */ EnumConnectionState STATUS;
    private final int id;
    public static final /* enum */ EnumConnectionState LOGIN;

    public static EnumConnectionState getById(int a) {
        if (a >= field_181137_f && a <= field_181136_e) {
            return STATES_BY_ID[a - field_181137_f];
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    public EnumConnectionState() {
        a4((String)a, (int)a2, (int)a3);
        void a3;
        EnumConnectionState a4;
    }

    public Integer getPacketId(EnumPacketDirection a, Packet a2) {
        EnumConnectionState a3;
        return (Integer)((BiMap)a3.STATES_BY_CLASS.get((Object)a)).inverse().get(a2.getClass());
    }

    public static EnumConnectionState[] values() {
        return (EnumConnectionState[])$VALUES.clone();
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private EnumConnectionState() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        EnumConnectionState a;
        EnumConnectionState enumConnectionState = a;
        enumConnectionState.STATES_BY_CLASS = Maps.newEnumMap(EnumPacketDirection.class);
        enumConnectionState.id = var3_2;
    }

    public int getId() {
        EnumConnectionState a;
        return a.id;
    }

    public static EnumConnectionState getFromPacket(Packet a) {
        return (EnumConnectionState)((Object)directionMaps.get(a.getClass()));
    }

    static {
        int n;
        STATUS = new EnumConnectionState$1(-1);
        HANDSHAKING = new EnumConnectionState$2(0);
        PLAY = new EnumConnectionState$3(1);
        LOGIN = new EnumConnectionState$4(2);
        EnumConnectionState[] enumConnectionStateArray = new EnumConnectionState[4];
        enumConnectionStateArray[0] = STATUS;
        enumConnectionStateArray[1] = HANDSHAKING;
        enumConnectionStateArray[2] = PLAY;
        enumConnectionStateArray[3] = LOGIN;
        $VALUES = enumConnectionStateArray;
        field_181137_f = -1;
        field_181136_e = 2;
        STATES_BY_ID = new EnumConnectionState[field_181136_e - field_181137_f + 1];
        directionMaps = Maps.newHashMap();
        EnumConnectionState[] enumConnectionStateArray2 = EnumConnectionState.values();
        int n2 = enumConnectionStateArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            EnumConnectionState a = enumConnectionStateArray2[n];
            int a2 = a.getId();
            if (a2 < field_181137_f || a2 > field_181136_e) {
                throw new Error(new StringBuilder().insert(0, "Invalid protocol ID ").append(Integer.toString(a2)).toString());
            }
            EnumConnectionState.STATES_BY_ID[a2 - EnumConnectionState.field_181137_f] = a;
            for (EnumPacketDirection a3 : a.STATES_BY_CLASS.keySet()) {
                Iterator iterator = ((BiMap)a.STATES_BY_CLASS.get((Object)a3)).values().iterator();
                while (iterator.hasNext()) {
                    Iterator iterator2;
                    Class a4 = (Class)iterator2.next();
                    if (directionMaps.containsKey(a4) && directionMaps.get(a4) != a) {
                        throw new Error(new StringBuilder().insert(0, "Packet ").append(a4).append(" is already assigned to protocol ").append(directionMaps.get(a4)).append(" - can't reassign to ").append((Object)a).toString());
                    }
                    try {
                        a4.newInstance();
                    }
                    catch (Throwable a5) {
                        throw new Error(new StringBuilder().insert(0, "Packet ").append(a4).append(" fails instantiation checks! ").append(a4).toString());
                    }
                    directionMaps.put(a4, a);
                    iterator = iterator2;
                }
            }
            n3 = ++n;
        }
    }

    public Packet getPacket(EnumPacketDirection a, int a2) throws InstantiationException, IllegalAccessException {
        EnumConnectionState a3;
        Class a4 = (Class)((BiMap)a3.STATES_BY_CLASS.get((Object)a)).get((Object)a2);
        if (a4 == null) {
            return null;
        }
        return (Packet)a4.newInstance();
    }

    public static EnumConnectionState valueOf(String a) {
        return Enum.valueOf(EnumConnectionState.class, a);
    }

    public EnumConnectionState registerPacket(EnumPacketDirection a, Class a2) {
        EnumConnectionState a3;
        BiMap a4 = (BiMap)a3.STATES_BY_CLASS.get((Object)a);
        if (a4 == null) {
            a4 = HashBiMap.create();
            a3.STATES_BY_CLASS.put(a, a4);
        }
        if (a4.containsValue((Object)a2)) {
            String a5 = (Object)((Object)a) + " packet " + a2 + " is already known to ID " + a4.inverse().get((Object)a2);
            LogManager.getLogger().fatal(a5);
            throw new IllegalArgumentException(a5);
        }
        BiMap biMap = a4;
        biMap.put((Object)biMap.size(), (Object)a2);
        return a3;
    }
}

