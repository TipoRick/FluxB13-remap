/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Objects
 */
package net.minecraft.client.gui.spectator.categories;

import com.google.common.base.Objects;
import java.util.List;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.ISpectatorMenuView;
import net.minecraft.client.gui.spectator.SpectatorMenu;

public class SpectatorDetails {
    private final List field_178682_b;
    private final int field_178683_c;
    private final ISpectatorMenuView field_178684_a;

    public static String method385(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).append(stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ 3 << 1;
        int cfr_ignored_0 = 5 << 3 ^ 1;
        int n5 = 2 << 3 ^ 1;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public ISpectatorMenuObject func_178680_a(int a) {
        SpectatorDetails a2;
        if (a >= 0 && a < a2.field_178682_b.size()) {
            return (ISpectatorMenuObject)Objects.firstNonNull(a2.field_178682_b.get(a), (Object)SpectatorMenu.field_178655_b);
        }
        return SpectatorMenu.field_178655_b;
    }

    public int func_178681_b() {
        SpectatorDetails a;
        return a.field_178683_c;
    }

    /*
     * WARNING - void declaration
     */
    public SpectatorDetails(ISpectatorMenuView iSpectatorMenuView, List list, int n) {
        void a;
        void a2;
        SpectatorDetails a3;
        SpectatorDetails spectatorDetails = a3;
        a3.field_178684_a = a2;
        spectatorDetails.field_178682_b = a;
        spectatorDetails.field_178683_c = n;
    }
}

