/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.spectator;

import com.google.common.base.Objects;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.spectator.BaseSpectatorGroup;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuRecipient;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu$1;
import net.minecraft.client.gui.spectator.SpectatorMenu$EndSpectatorObject;
import net.minecraft.client.gui.spectator.SpectatorMenu$MoveMenuObject;
import net.minecraft.client.gui.spectator.categories.SpectatorDetails;

public class SpectatorMenu {
    private int field_178660_i;
    public static final ISpectatorMenuObject field_178655_b;
    private ISpectatorMenuView field_178659_h;
    private int field_178658_j;
    private static final ISpectatorMenuObject field_178656_c;
    private final List field_178652_g;
    private static final ISpectatorMenuObject field_178653_d;
    private static final ISpectatorMenuObject field_178654_e;
    private final ISpectatorMenuRecipient field_178651_f;
    private static final ISpectatorMenuObject field_178657_a;

    public void func_178641_d() {
        SpectatorMenu a;
        a.field_178651_f.func_175257_a(a);
    }

    public void func_178644_b(int a) {
        SpectatorMenu a2;
        ISpectatorMenuObject a3 = a2.func_178643_a(a);
        if (a3 != field_178655_b) {
            if (a2.field_178660_i == a && a3.func_178662_A_()) {
                a3.func_178661_a(a2);
                return;
            }
            a2.field_178660_i = a;
        }
    }

    public ISpectatorMenuObject func_178643_a(int a) {
        SpectatorMenu a2;
        int a3 = a + a2.field_178658_j * 6;
        if (a2.field_178658_j > 0 && a == 0) {
            return field_178657_a;
        }
        if (a == 7) {
            if (a3 < a2.field_178659_h.func_178669_a().size()) {
                return field_178653_d;
            }
            return field_178656_c;
        }
        if (a == 8) {
            return field_178654_e;
        }
        if (a3 >= 0 && a3 < a2.field_178659_h.func_178669_a().size()) {
            return (ISpectatorMenuObject)Objects.firstNonNull(a2.field_178659_h.func_178669_a().get(a3), (Object)field_178655_b);
        }
        return field_178655_b;
    }

    public List func_178642_a() {
        int a;
        ArrayList a2 = Lists.newArrayList();
        int n = a = 0;
        while (true) {
            SpectatorMenu a3;
            if (n > 8) break;
            a2.add(a3.func_178643_a(a++));
            n = a;
        }
        return a2;
    }

    public int func_178648_e() {
        SpectatorMenu a;
        return a.field_178660_i;
    }

    public SpectatorDetails func_178646_f() {
        SpectatorMenu a;
        return new SpectatorDetails(a.field_178659_h, a.func_178642_a(), a.field_178660_i);
    }

    public static int access$112(SpectatorMenu a, int a2) {
        a.field_178658_j = a2;
        return a.field_178658_j;
    }

    public void func_178647_a(ISpectatorMenuView a) {
        SpectatorMenu a2;
        a2.field_178652_g.add(a2.func_178646_f());
        SpectatorMenu spectatorMenu = a2;
        a2.field_178659_h = a;
        spectatorMenu.field_178660_i = -1;
        spectatorMenu.field_178658_j = 0;
    }

    static {
        field_178654_e = new SpectatorMenu$EndSpectatorObject(null);
        field_178657_a = new SpectatorMenu$MoveMenuObject(-1, true);
        field_178653_d = new SpectatorMenu$MoveMenuObject(1, true);
        field_178656_c = new SpectatorMenu$MoveMenuObject(1, false);
        field_178655_b = new SpectatorMenu$1();
    }

    public ISpectatorMenuView func_178650_c() {
        SpectatorMenu a;
        return a.field_178659_h;
    }

    public ISpectatorMenuObject func_178645_b() {
        SpectatorMenu a;
        SpectatorMenu spectatorMenu = a;
        return spectatorMenu.func_178643_a(spectatorMenu.field_178660_i);
    }

    public SpectatorMenu(ISpectatorMenuRecipient iSpectatorMenuRecipient) {
        SpectatorMenu a;
        SpectatorMenu spectatorMenu = a;
        a.field_178652_g = Lists.newArrayList();
        SpectatorMenu spectatorMenu2 = a;
        spectatorMenu2.field_178659_h = new BaseSpectatorGroup();
        spectatorMenu.field_178660_i = -1;
        spectatorMenu.field_178651_f = iSpectatorMenuRecipient;
    }
}

