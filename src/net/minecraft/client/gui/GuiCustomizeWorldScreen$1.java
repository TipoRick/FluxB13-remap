/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.primitives.Floats
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import net.minecraft.client.gui.GuiCustomizeWorldScreen;

public class GuiCustomizeWorldScreen$1
implements Predicate {
    public final GuiCustomizeWorldScreen field_178957_a;

    public GuiCustomizeWorldScreen$1(GuiCustomizeWorldScreen a) {
        GuiCustomizeWorldScreen$1 a2;
        a2.field_178957_a = a;
    }

    public boolean apply(String a) {
        String string = a;
        Float a2 = Floats.tryParse((String)string);
        if (string.length() == 0 || a2 != null && Floats.isFinite((float)a2.floatValue()) && a2.floatValue() >= 0.0f) {
            return true;
        }
        return false;
    }
}

