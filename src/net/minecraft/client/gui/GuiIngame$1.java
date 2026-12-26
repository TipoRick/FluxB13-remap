/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.scoreboard.Score;

public class GuiIngame$1
implements Predicate {
    public final GuiIngame field_178904_a;

    public GuiIngame$1(GuiIngame a) {
        GuiIngame$1 a2;
        a2.field_178904_a = a;
    }

    public boolean apply(Object a) {
        GuiIngame$1 a2;
        return a2.apply((Score)a);
    }

    public boolean apply(Score a) {
        if (a.getPlayerName() != null && !a.getPlayerName().startsWith("#")) {
            return true;
        }
        return false;
    }
}

