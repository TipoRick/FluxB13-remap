/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.util;

import com.google.common.collect.Maps;
import java.util.Map;

public final class Session$Type
extends Enum {
    private final String sessionType;
    private static final Map SESSION_TYPES;
    private static final Session$Type[] $VALUES;
    public static final /* enum */ Session$Type LEGACY;
    public static final /* enum */ Session$Type MOJANG;

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private Session$Type() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        Session$Type a;
        a.sessionType = var3_2;
    }

    static {
        int n;
        MOJANG = new Session$Type("LEGACY", 0, "legacy");
        LEGACY = new Session$Type("MOJANG", 1, "mojang");
        Session$Type[] session$TypeArray = new Session$Type[2];
        session$TypeArray[0] = MOJANG;
        session$TypeArray[1] = LEGACY;
        $VALUES = session$TypeArray;
        SESSION_TYPES = Maps.newHashMap();
        Session$Type[] session$TypeArray2 = Session$Type.values();
        int n2 = session$TypeArray2.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Session$Type a = session$TypeArray2[n];
            SESSION_TYPES.put(a.sessionType, a);
            n3 = ++n;
        }
    }

    public static Session$Type setSessionType(String a) {
        return (Session$Type)((Object)SESSION_TYPES.get(a.toLowerCase()));
    }

    public static Session$Type valueOf(String a) {
        return Enum.valueOf(Session$Type.class, a);
    }

    public static Session$Type[] values() {
        return (Session$Type[])$VALUES.clone();
    }
}

