/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.server.integrated;

import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.server.integrated.IntegratedServer;

public class IntegratedServer$3
implements Runnable {
    public final IntegratedServer field_177494_a;

    public IntegratedServer$3(IntegratedServer a) {
        IntegratedServer$3 a2;
        a2.field_177494_a = a;
    }

    @Override
    public void run() {
        IntegratedServer$3 a;
        Iterator iterator;
        Iterator iterator2 = iterator = Lists.newArrayList((Iterable)a.field_177494_a.ap().getPlayerList()).iterator();
        while (iterator2.hasNext()) {
            EntityPlayerMP a2 = (EntityPlayerMP)iterator.next();
            iterator2 = iterator;
            a.field_177494_a.ap().playerLoggedOut(a2);
        }
    }
}

