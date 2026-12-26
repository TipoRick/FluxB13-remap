/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.server.integrated;

import java.util.concurrent.Callable;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.server.integrated.IntegratedServer;

public class IntegratedServer$2
implements Callable {
    public final IntegratedServer field_76972_a;

    public String call() throws Exception {
        IntegratedServer$2 a;
        String a2 = ClientBrandRetriever.getClientModName();
        if (!a2.equals("vanilla")) {
            return new StringBuilder().insert(0, "Definitely; Client brand changed to '").append(a2).append("'").toString();
        }
        a2 = a.field_76972_a.V();
        if (!a2.equals("vanilla")) {
            return new StringBuilder().insert(0, "Definitely; Server brand changed to '").append(a2).append("'").toString();
        }
        if (Minecraft.class.getSigners() == null) {
            return "Very likely; Jar signature invalidated";
        }
        return "Probably not. Jar signature remains and both client + server brands are untouched.";
    }

    public IntegratedServer$2(IntegratedServer a) {
        IntegratedServer$2 a2;
        a2.field_76972_a = a;
    }
}

