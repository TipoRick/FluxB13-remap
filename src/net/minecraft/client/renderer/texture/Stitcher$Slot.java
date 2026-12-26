/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.renderer.texture;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.renderer.texture.Stitcher$Holder;

public class Stitcher$Slot {
    private final int originX;
    private final int originY;
    private List subSlots;
    private Stitcher$Holder holder;
    private final int width;
    private final int height;

    public String toString() {
        Stitcher$Slot a;
        return new StringBuilder().insert(0, "Slot{originX=").append(a.originX).append(", originY=").append(a.height).append(", width=").append(a.width).append(", height=").append(a.originY).append(", texture=").append(a.holder).append(", subSlots=").append(a.subSlots).append('}').toString();
    }

    /*
     * WARNING - void declaration
     */
    public Stitcher$Slot(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        Stitcher$Slot a4;
        Stitcher$Slot stitcher$Slot = a4;
        Stitcher$Slot stitcher$Slot2 = a4;
        stitcher$Slot2.originX = a3;
        stitcher$Slot2.height = a2;
        stitcher$Slot.width = a;
        stitcher$Slot.originY = n4;
    }

    /*
     * Unable to fully structure code
     */
    public boolean addSlot(Stitcher$Holder a) {
        block8: {
            block9: {
                if (a.holder != null) {
                    return false;
                }
                v0 = a;
                a = v0.getWidth();
                a = v0.getHeight();
                if (a > a.width || a > a.originY) break block8;
                if (a == a.width && a == a.originY) {
                    a.holder = a;
                    return true;
                }
                if (a.subSlots != null) ** GOTO lbl51
                a.subSlots = Lists.newArrayListWithCapacity((int)1);
                v1 = a;
                a.subSlots.add(new Stitcher$Slot(v1.originX, v1.height, a, a));
                v2 = a;
                a = v2.width - a;
                var5_6 = v2.originY - a;
                if (a <= 0 || a <= 0) break block9;
                v3 = a;
                a = Math.max(v3.originY, a);
                if (a >= (a = Math.max(v3.width, (int)a))) {
                    v4 = a;
                    a.subSlots.add(new Stitcher$Slot(v4.originX, v4.height + a, a, (int)a));
                    a.subSlots.add(new Stitcher$Slot(a.originX + a, a.height, a, a.originY));
                } else {
                    a.subSlots.add(new Stitcher$Slot(a.originX + a, a.height, a, a));
                    v5 = a;
                    a.subSlots.add(new Stitcher$Slot(v5.originX, v5.height + a, a.width, (int)a));
                }
                ** GOTO lbl51
            }
            if (a == 0) {
                v6 = a;
                v7 = v6;
                v8 = a;
                v6.subSlots.add(new Stitcher$Slot(v8.originX, v8.height + a, a, (int)a));
            } else {
                if (a == false) {
                    a.subSlots.add(new Stitcher$Slot(a.originX + a, a.height, a, a));
                }
lbl51:
                // 6 sources

                v7 = a;
            }
            a = v7.subSlots.iterator();
            while (a.hasNext()) {
                a = var4_5.next();
                if (!((Stitcher$Slot)a).addSlot(a)) continue;
                return true;
            }
            return false;
        }
        return false;
    }

    public void getAllStitchSlots(List a) {
        Stitcher$Slot a2;
        if (a2.holder != null) {
            a.add(a2);
            return;
        }
        if (a2.subSlots != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a2.subSlots.iterator();
            while (iterator2.hasNext()) {
                ((Stitcher$Slot)iterator.next()).getAllStitchSlots(a);
                iterator2 = iterator;
            }
        }
    }

    public int getOriginX() {
        Stitcher$Slot a;
        return a.height;
    }

    public Stitcher$Holder getStitchHolder() {
        Stitcher$Slot a;
        return a.holder;
    }

    public int getOriginY() {
        Stitcher$Slot a;
        return a.originX;
    }
}

