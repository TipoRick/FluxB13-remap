/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package net.minecraft.profiler;

import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.Map;
import java.util.TimerTask;
import net.minecraft.profiler.PlayerUsageSnooper;
import net.minecraft.util.HttpUtil;

public class PlayerUsageSnooper$1
extends TimerTask {
    public final PlayerUsageSnooper field_76344_a;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        PlayerUsageSnooper$1 a;
        if (PlayerUsageSnooper.access$000(a.field_76344_a).isSnooperEnabled()) {
            HashMap a2;
            Object object = PlayerUsageSnooper.access$100(a.field_76344_a);
            synchronized (object) {
                PlayerUsageSnooper$1 playerUsageSnooper$1 = a;
                a2 = Maps.newHashMap((Map)PlayerUsageSnooper.access$400(playerUsageSnooper$1.field_76344_a));
                if (PlayerUsageSnooper.access$308(playerUsageSnooper$1.field_76344_a) == 0) {
                    a2.putAll(PlayerUsageSnooper.access$200(a.field_76344_a));
                }
                a2.put("snooper_count", PlayerUsageSnooper.access$300(a.field_76344_a));
                a2.put("snooper_token", PlayerUsageSnooper.access$500(a.field_76344_a));
            }
            HttpUtil.postMap(PlayerUsageSnooper.access$600(a.field_76344_a), a2, true);
        }
    }

    public PlayerUsageSnooper$1(PlayerUsageSnooper a) {
        PlayerUsageSnooper$1 a2;
        a2.field_76344_a = a;
    }
}

