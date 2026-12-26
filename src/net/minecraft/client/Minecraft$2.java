/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client;

import java.util.concurrent.Callable;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;

public class Minecraft$2
implements Callable {
    public final Minecraft field_90051_a;

    public Minecraft$2(Minecraft a) {
        Minecraft$2 a2;
        a2.field_90051_a = a;
    }

    public String call() throws Exception {
        String a = ClientBrandRetriever.getClientModName();
        if (!a.equals("vanilla")) {
            return new StringBuilder().insert(0, "Definitely; Client brand changed to '").append(a).append("'").toString();
        }
        if (Minecraft.class.getSigners() == null) {
            return "Very likely; Jar signature invalidated";
        }
        return "Probably not. Jar signature remains and client brand is untouched.";
    }
}

