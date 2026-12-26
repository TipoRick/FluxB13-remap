/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.client.gui;

import com.google.common.base.Objects;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import net.minecraft.client.gui.GuiPageButtonList$GuiListEntry;

public class GuiPageButtonList$EditBoxEntry
extends GuiPageButtonList$GuiListEntry {
    private final Predicate field_178951_a;

    /*
     * WARNING - void declaration
     */
    public GuiPageButtonList$EditBoxEntry(int n, String string, boolean bl, Predicate predicate) {
        super((int)a3, (String)a2, (boolean)a);
        void a;
        void a2;
        void a3;
        GuiPageButtonList$EditBoxEntry a4;
        a4.field_178951_a = (Predicate)Objects.firstNonNull((Object)predicate, (Object)Predicates.alwaysTrue());
    }

    public Predicate func_178950_a() {
        GuiPageButtonList$EditBoxEntry a;
        return a.field_178951_a;
    }
}

