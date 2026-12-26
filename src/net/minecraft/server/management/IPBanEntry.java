/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.util.Date;
import net.minecraft.server.management.BanEntry;

public class IPBanEntry
extends BanEntry {
    public IPBanEntry(JsonObject a) {
        IPBanEntry a2;
        if (a2.getValue() != null) {
            a.addProperty("ip", (String)a2.getValue());
            super.onSerialization(a);
        }
    }

    private static String getIPFromJson(JsonObject a) {
        if (a.has("ip")) {
            return a.get("ip").getAsString();
        }
        return null;
    }

    public IPBanEntry(String a, Date a2, String a3, Date a4, String a5) {
        super(a, a2, a3, a4, a5);
        IPBanEntry a6;
    }

    public IPBanEntry(String a) {
        a2(a, (Date)null, (String)null, (Date)null, (String)null);
        IPBanEntry a2;
    }

    @Override
    public void onSerialization(JsonObject a) {
        IPBanEntry a2;
        a2(IPBanEntry.getIPFromJson(a), a);
    }
}

