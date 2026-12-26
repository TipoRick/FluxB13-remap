/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer.chunk;

import java.util.BitSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.util.EnumFacing;

public class SetVisibility {
    private static final int COUNT_FACES = EnumFacing.values().length;
    private final BitSet bitSet;

    public SetVisibility() {
        SetVisibility a;
        SetVisibility setVisibility = a;
        setVisibility.bitSet = new BitSet(COUNT_FACES * COUNT_FACES);
    }

    public void setAllVisible(boolean a) {
        SetVisibility a2;
        a2.bitSet.set(0, a2.bitSet.size(), a);
    }

    public boolean isVisible(EnumFacing a, EnumFacing a2) {
        SetVisibility a3;
        return a3.bitSet.get(a.ordinal() + a2.ordinal() * COUNT_FACES);
    }

    public String toString() {
        EnumFacing a;
        int n;
        StringBuilder a2 = new StringBuilder();
        a2.append(' ');
        EnumFacing[] enumFacingArray = EnumFacing.values();
        int n2 = enumFacingArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a = enumFacingArray[n];
            a2.append(' ').append(a.toString().toUpperCase().charAt(0));
            n3 = ++n;
        }
        a2.append('\n');
        enumFacingArray = EnumFacing.values();
        n2 = enumFacingArray.length;
        int n4 = n = 0;
        while (n4 < n2) {
            int n5;
            a = enumFacingArray[n];
            a2.append(a.toString().toUpperCase().charAt(0));
            EnumFacing[] enumFacingArray2 = EnumFacing.values();
            int n6 = enumFacingArray2.length;
            int n7 = n5 = 0;
            while (n7 < n6) {
                EnumFacing a3 = enumFacingArray2[n5];
                if (a == a3) {
                    a2.append("  ");
                } else {
                    SetVisibility a4;
                    boolean a5 = a4.isVisible(a, a3);
                    a2.append(' ').append(a5 ? (char)'Y' : 'n');
                }
                n7 = ++n5;
            }
            a2.append('\n');
            n4 = ++n;
        }
        return a2.toString();
    }

    public void setVisible(EnumFacing a, EnumFacing a2, boolean a3) {
        SetVisibility a4;
        SetVisibility setVisibility = a4;
        setVisibility.bitSet.set(a.ordinal() + a2.ordinal() * COUNT_FACES, a3);
        setVisibility.bitSet.set(a2.ordinal() + a.ordinal() * COUNT_FACES, a3);
    }

    /*
     * WARNING - void declaration
     */
    public void setManyVisible(Set a) {
        for (EnumFacing a2 : a) {
            Iterator iterator = a.iterator();
            while (iterator.hasNext()) {
                void a3;
                SetVisibility a4;
                Iterator iterator2;
                EnumFacing enumFacing = (EnumFacing)iterator2.next();
                iterator = iterator2;
                a4.setVisible(a2, (EnumFacing)a3, true);
            }
        }
    }
}

