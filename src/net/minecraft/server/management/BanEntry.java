/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonObject
 */
package net.minecraft.server.management;

import com.google.gson.JsonObject;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.minecraft.server.management.UserListEntry;

public abstract class BanEntry
extends UserListEntry {
    public final String bannedBy;
    public static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss Z");
    public final Date banStartDate;
    public final Date banEndDate;
    public final String reason;

    @Override
    public boolean hasBanExpired() {
        BanEntry a;
        if (a.banEndDate == null) {
            return false;
        }
        return a.banEndDate.before(new Date());
    }

    /*
     * WARNING - void declaration
     */
    public BanEntry(Object object, Date date, String string, Date date2, String string2) {
        super(a5);
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        BanEntry a6;
        a6.banStartDate = date == null ? new Date() : a4;
        a6.reason = a3 == null ? "(Unknown)" : a3;
        BanEntry banEntry = a6;
        banEntry.banEndDate = a2;
        banEntry.bannedBy = a == null ? "Banned by an operator." : a;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BanEntry(Object a, JsonObject a2) {
        BanEntry banEntry;
        Date a3;
        Date a4;
        BanEntry a5;
        block5: {
            BanEntry banEntry2;
            Date date;
            super(a, a2);
            try {
                date = a2.has("created") ? dateFormat.parse(a2.get("created").getAsString()) : new Date();
            }
            catch (ParseException a6) {
                a4 = new Date();
                banEntry2 = a5;
                break block5;
            }
            {
                a4 = date;
                banEntry2 = a5;
            }
        }
        banEntry2.banStartDate = a4;
        a5.reason = a2.has("source") ? a2.get("source").getAsString() : "(Unknown)";
        try {
            a3 = a2.has("expires") ? dateFormat.parse(a2.get("expires").getAsString()) : null;
            banEntry = a5;
        }
        catch (ParseException a7) {
            a3 = null;
            banEntry = a5;
        }
        banEntry.banEndDate = a3;
        a5.bannedBy = a2.has("reason") ? a2.get("reason").getAsString() : "Banned by an operator.";
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void onSerialization(JsonObject jsonObject) {
        BanEntry a;
        void a2;
        void v0 = a2;
        a2.addProperty("created", dateFormat.format(a.banStartDate));
        v0.addProperty("source", a.reason);
        v0.addProperty("expires", a.banEndDate == null ? "forever" : dateFormat.format(a.banEndDate));
        a2.addProperty("reason", a.bannedBy);
    }

    public Date getBanEndDate() {
        BanEntry a;
        return a.banEndDate;
    }

    public String getBanReason() {
        BanEntry a;
        return a.bannedBy;
    }
}

