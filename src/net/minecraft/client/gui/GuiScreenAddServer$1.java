/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import java.net.IDN;
import net.minecraft.client.gui.GuiScreenAddServer;

public class GuiScreenAddServer$1
implements Predicate {
    public final GuiScreenAddServer field_181167_a;

    public boolean apply(String a) {
        boolean bl;
        if (a.length() == 0) {
            return true;
        }
        String[] a2 = a.split(":");
        if (a2.length == 0) {
            return true;
        }
        try {
            String a3 = IDN.toASCII(a2[0]);
            bl = true;
        }
        catch (IllegalArgumentException a4) {
            return false;
        }
        return bl;
    }

    public GuiScreenAddServer$1(GuiScreenAddServer a) {
        GuiScreenAddServer$1 a2;
        a2.field_181167_a = a;
    }
}

