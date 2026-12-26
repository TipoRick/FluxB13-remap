/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.network.play.server;

public final class S42PacketCombatEvent$Event
extends Enum {
    private static final S42PacketCombatEvent$Event[] $VALUES;
    public static final /* enum */ S42PacketCombatEvent$Event ENTER_COMBAT;
    public static final /* enum */ S42PacketCombatEvent$Event END_COMBAT;
    public static final /* enum */ S42PacketCombatEvent$Event ENTITY_DIED;

    public static S42PacketCombatEvent$Event[] values() {
        return (S42PacketCombatEvent$Event[])$VALUES.clone();
    }

    static {
        ENTER_COMBAT = new S42PacketCombatEvent$Event("ENTER_COMBAT", 0);
        ENTITY_DIED = new S42PacketCombatEvent$Event("END_COMBAT", 1);
        END_COMBAT = new S42PacketCombatEvent$Event("ENTITY_DIED", 2);
        S42PacketCombatEvent$Event[] s42PacketCombatEvent$EventArray = new S42PacketCombatEvent$Event[3];
        s42PacketCombatEvent$EventArray[0] = ENTER_COMBAT;
        s42PacketCombatEvent$EventArray[1] = ENTITY_DIED;
        s42PacketCombatEvent$EventArray[2] = END_COMBAT;
        $VALUES = s42PacketCombatEvent$EventArray;
    }

    public static S42PacketCombatEvent$Event valueOf(String a) {
        return Enum.valueOf(S42PacketCombatEvent$Event.class, a);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private S42PacketCombatEvent$Event() {
        void var2_-1;
        void var1_-1;
        S42PacketCombatEvent$Event a;
    }
}

