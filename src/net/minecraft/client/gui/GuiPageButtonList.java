/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLabel;
import net.minecraft.client.gui.GuiListButton;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiPageButtonList$EditBoxEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiButtonEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiLabelEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiListEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.gui.GuiPageButtonList$GuiSlideEntry;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSlider;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.util.IntHashMap;
import today.flux.misc.Class699;

public class GuiPageButtonList
extends Class699 {
    private final GuiPageButtonList$GuiListEntry[][] field_178078_x;
    private final List field_178074_u;
    private int field_178077_y;
    private Gui field_178075_A;
    private final IntHashMap field_178073_v;
    private final List field_178072_w;
    private GuiPageButtonList$GuiResponder field_178076_z;

    /*
     * WARNING - void declaration
     */
    private void func_178069_s() {
        int n;
        GuiPageButtonList a;
        GuiPageButtonList$GuiListEntry[][] guiPageButtonList$GuiListEntryArray = a.field_178078_x;
        int n2 = a.field_178078_x.length;
        int n3 = n = 0;
        while (n3 < n2) {
            int a2;
            GuiPageButtonList$GuiListEntry[] a3 = guiPageButtonList$GuiListEntryArray[n];
            int n4 = a2 = 0;
            while (n4 < a3.length) {
                void a4;
                GuiPageButtonList$GuiListEntry a5 = a3[a2];
                GuiPageButtonList$GuiListEntry a6 = a2 < a3.length - 1 ? a3[a2 + 1] : null;
                Gui a7 = a.func_178058_a(a5, 0, a6 == null);
                Gui a8 = a.func_178058_a(a6, 160, a5 == null);
                GuiPageButtonList$GuiEntry guiPageButtonList$GuiEntry = new GuiPageButtonList$GuiEntry(a7, a8);
                a.field_178074_u.add(a4);
                if (a5 != null && a7 != null) {
                    Gui gui = a7;
                    a.field_178073_v.addKey(a5.func_178935_b(), gui);
                    if (gui instanceof GuiTextField) {
                        a.field_178072_w.add((GuiTextField)a7);
                    }
                }
                if (a6 != null && a8 != null) {
                    Gui gui = a8;
                    a.field_178073_v.addKey(a6.func_178935_b(), gui);
                    if (gui instanceof GuiTextField) {
                        a.field_178072_w.add((GuiTextField)a8);
                    }
                }
                n4 = a2 += 2;
            }
            n3 = ++n;
        }
    }

    public int func_178059_e() {
        return 400;
    }

    public void func_178055_t() {
        GuiPageButtonList a;
        if (a.field_178077_y > 0) {
            GuiPageButtonList guiPageButtonList = a;
            guiPageButtonList.func_181156_c(guiPageButtonList.field_178077_y - 1);
        }
    }

    public void func_181156_c(int a) {
        GuiPageButtonList a2;
        if (a != a2.field_178077_y) {
            GuiPageButtonList guiPageButtonList = a2;
            int a3 = guiPageButtonList.field_178077_y;
            guiPageButtonList.field_178077_y = a;
            guiPageButtonList.func_178071_h();
            guiPageButtonList.func_178060_e(a3, a);
            guiPageButtonList.amountScrolled = 0.0f;
        }
    }

    private void func_178060_e(int a, int a2) {
        GuiPageButtonList$GuiListEntry a3;
        int n;
        GuiPageButtonList a4;
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray = a4.field_178078_x[a];
        int n2 = guiPageButtonList$GuiListEntryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a3 = guiPageButtonList$GuiListEntryArray[n];
            if (a3 != null) {
                GuiPageButtonList guiPageButtonList = a4;
                guiPageButtonList.func_178066_a((Gui)guiPageButtonList.field_178073_v.lookup(a3.func_178935_b()), false);
            }
            n3 = ++n;
        }
        guiPageButtonList$GuiListEntryArray = a4.field_178078_x[a2];
        n2 = guiPageButtonList$GuiListEntryArray.length;
        int n4 = n = 0;
        while (n4 < n2) {
            a3 = guiPageButtonList$GuiListEntryArray[n];
            if (a3 != null) {
                GuiPageButtonList guiPageButtonList = a4;
                guiPageButtonList.func_178066_a((Gui)guiPageButtonList.field_178073_v.lookup(a3.func_178935_b()), true);
            }
            n4 = ++n;
        }
    }

    public Gui func_178061_c(int a) {
        GuiPageButtonList a2;
        return (Gui)a2.field_178073_v.lookup(a);
    }

    private GuiListButton func_178065_a(int a, int a2, GuiPageButtonList$GuiButtonEntry a3) {
        GuiPageButtonList a4;
        new GuiListButton(a4.field_178076_z, a3.func_178935_b(), a, a2, a3.func_178936_c(), a3.func_178940_a()).visible = a3.func_178934_d();
        return new GuiListButton(a4.field_178076_z, a3.func_178935_b(), a, a2, a3.func_178936_c(), a3.func_178940_a());
    }

    public boolean mouseClicked(int a, int a2, int a3) {
        GuiPageButtonList a4;
        GuiPageButtonList guiPageButtonList = a4;
        boolean a5 = super.method305(a, a2, a3);
        int a6 = guiPageButtonList.getSlotIndexFromScreenCoords(a, a2);
        if (a6 >= 0) {
            GuiPageButtonList guiPageButtonList2 = a4;
            GuiListExtended$IGuiListEntry a7 = guiPageButtonList2.getListEntry(a6);
            if (guiPageButtonList2.field_178075_A != GuiPageButtonList$GuiEntry.access$100((GuiPageButtonList$GuiEntry)a7) && a4.field_178075_A != null && a4.field_178075_A instanceof GuiTextField) {
                ((GuiTextField)a4.field_178075_A).setVisible(false);
            }
            a4.field_178075_A = GuiPageButtonList$GuiEntry.access$100((GuiPageButtonList$GuiEntry)a7);
        }
        return a5;
    }

    public int func_178057_f() {
        GuiPageButtonList a;
        return a.field_178074_u.size();
    }

    public Gui func_178056_g() {
        GuiPageButtonList a;
        return a.field_178075_A;
    }

    private Gui func_178058_a(GuiPageButtonList$GuiListEntry a, int a2, boolean a3) {
        GuiPageButtonList a4;
        if (a instanceof GuiPageButtonList$GuiSlideEntry) {
            GuiPageButtonList guiPageButtonList = a4;
            return guiPageButtonList.func_178067_a(guiPageButtonList.left / 2 - 155 + a2, 0, (GuiPageButtonList$GuiSlideEntry)a);
        }
        if (a instanceof GuiPageButtonList$GuiButtonEntry) {
            GuiPageButtonList guiPageButtonList = a4;
            return guiPageButtonList.func_178065_a(guiPageButtonList.left / 2 - 155 + a2, 0, (GuiPageButtonList$GuiButtonEntry)a);
        }
        if (a instanceof GuiPageButtonList$EditBoxEntry) {
            GuiPageButtonList guiPageButtonList = a4;
            return guiPageButtonList.func_178068_a(guiPageButtonList.left / 2 - 155 + a2, 0, (GuiPageButtonList$EditBoxEntry)a);
        }
        if (a instanceof GuiPageButtonList$GuiLabelEntry) {
            GuiPageButtonList guiPageButtonList = a4;
            return guiPageButtonList.func_178063_a(guiPageButtonList.left / 2 - 155 + a2, 0, (GuiPageButtonList$GuiLabelEntry)a, a3);
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void func_178062_a(char a, int a2) {
        int n;
        int a3;
        GuiPageButtonList a4;
        if (!(a4.field_178075_A instanceof GuiTextField)) return;
        GuiTextField a5 = (GuiTextField)a4.field_178075_A;
        if (!GuiScreen.isKeyComboCtrlA(a2)) {
            if (a2 == 15) {
                GuiPageButtonList guiPageButtonList;
                a5.setVisible(false);
                int a6 = a4.field_178072_w.indexOf(a4.field_178075_A);
                if (GuiScreen.doesGuiPauseGame()) {
                    if (a6 == 0) {
                        GuiPageButtonList guiPageButtonList2 = a4;
                        guiPageButtonList = guiPageButtonList2;
                        a6 = guiPageButtonList2.field_178072_w.size() - 1;
                    } else {
                        --a6;
                        guiPageButtonList = a4;
                    }
                } else if (a6 == a4.field_178072_w.size() - 1) {
                    a6 = 0;
                    guiPageButtonList = a4;
                } else {
                    ++a6;
                    guiPageButtonList = a4;
                }
                guiPageButtonList.field_178075_A = (Gui)a4.field_178072_w.get(a6);
                a5 = (GuiTextField)a4.field_178075_A;
                a5.setVisible(true);
                int a7 = a5.xPosition + a4.field_178072_w;
                int a8 = a5.xPosition;
                if (a7 > a4.width) {
                    a4.amountScrolled += (float)(a7 - a4.width);
                    return;
                }
                if (a8 >= a4.slotHeight) return;
                a4.amountScrolled = a8;
                return;
            }
            a5.textboxKeyTyped(a, a2);
            return;
        }
        String a9 = GuiScreen.getClipboardString();
        String[] a10 = a9.split(";");
        GuiPageButtonList guiPageButtonList = a4;
        int a11 = a3 = guiPageButtonList.field_178072_w.indexOf(guiPageButtonList.field_178075_A);
        String[] stringArray = a10;
        int n2 = a10.length;
        int n3 = n = 0;
        while (n3 < n2) {
            String a12 = stringArray[n];
            ((GuiTextField)a4.field_178072_w.get(a11)).writeText(a12);
            if ((a11 == a4.field_178072_w.size() - 1 ? (a11 = 0) : ++a11) == a3) {
                return;
            }
            n3 = ++n;
        }
    }

    private void func_178071_h() {
        int a;
        GuiPageButtonList a2;
        a2.field_178074_u.clear();
        int n = a = 0;
        while (true) {
            GuiPageButtonList$GuiListEntry guiPageButtonList$GuiListEntry;
            GuiPageButtonList guiPageButtonList = a2;
            if (n >= guiPageButtonList.field_178078_x[guiPageButtonList.field_178077_y].length) break;
            GuiPageButtonList guiPageButtonList2 = a2;
            GuiPageButtonList$GuiListEntry a3 = guiPageButtonList2.field_178078_x[guiPageButtonList2.field_178077_y][a];
            GuiPageButtonList guiPageButtonList3 = a2;
            if (a < guiPageButtonList3.field_178078_x[guiPageButtonList3.field_178077_y].length - 1) {
                GuiPageButtonList guiPageButtonList4 = a2;
                guiPageButtonList$GuiListEntry = guiPageButtonList4.field_178078_x[guiPageButtonList4.field_178077_y][a + 1];
            } else {
                guiPageButtonList$GuiListEntry = null;
            }
            GuiPageButtonList$GuiListEntry a4 = guiPageButtonList$GuiListEntry;
            Gui a5 = (Gui)a2.field_178073_v.lookup(a3.func_178935_b());
            Gui a6 = a4 != null ? (Gui)a2.field_178073_v.lookup(a4.func_178935_b()) : null;
            GuiPageButtonList$GuiEntry a7 = new GuiPageButtonList$GuiEntry(a5, a6);
            a2.field_178074_u.add(a7);
            n = a += 2;
        }
    }

    @Override
    public int getSize() {
        GuiPageButtonList a;
        return a.field_178077_y;
    }

    @Override
    public int getListWidth() {
        GuiPageButtonList a;
        return super.getAmountScrolled() + 32;
    }

    public GuiPageButtonList$GuiEntry getListEntry(int a) {
        GuiPageButtonList a2;
        return (GuiPageButtonList$GuiEntry)a2.field_178074_u.get(a);
    }

    public void func_181155_a(boolean a) {
        GuiPageButtonList a2;
        for (GuiPageButtonList$GuiEntry a3 : a2.field_178074_u) {
            if (GuiPageButtonList$GuiEntry.access$200(a3) instanceof GuiButton) {
                ((GuiButton)GuiPageButtonList$GuiEntry.access$200((GuiPageButtonList$GuiEntry)a3)).enabled = a;
            }
            if (!(GuiPageButtonList$GuiEntry.access$000(a3) instanceof GuiButton)) continue;
            ((GuiButton)GuiPageButtonList$GuiEntry.access$000((GuiPageButtonList$GuiEntry)a3)).enabled = a;
        }
    }

    public GuiPageButtonList(Minecraft a, int a2, int a3, int a4, int a5, int a6, GuiPageButtonList$GuiResponder a7, GuiPageButtonList$GuiListEntry[] ... a8) {
        GuiPageButtonList a9;
        GuiPageButtonList guiPageButtonList = a9;
        super(a, a2, a3, a4, a5, a6);
        a9.field_178074_u = Lists.newArrayList();
        GuiPageButtonList guiPageButtonList2 = a9;
        guiPageButtonList.field_178073_v = new IntHashMap();
        guiPageButtonList.field_178072_w = Lists.newArrayList();
        guiPageButtonList.field_178076_z = a7;
        a9.field_178078_x = a8;
        a9.showSelectionBox = false;
        a9.func_178069_s();
        a9.func_178071_h();
    }

    /*
     * WARNING - void declaration
     */
    private GuiTextField func_178068_a(int a, int a2, GuiPageButtonList$EditBoxEntry a3) {
        void a4;
        GuiPageButtonList a5;
        GuiTextField guiTextField = new GuiTextField(a3.func_178935_b(), a5.mc.standardGalacticFontRenderer, a, a2, 150, 20);
        void v0 = a4;
        void v1 = a4;
        v1.writeText(a3.func_178936_c());
        v1.func_175207_a(a5.field_178076_z);
        v0.setCanLoseFocus(a3.func_178934_d());
        v0.func_175205_a(a3.func_178950_a());
        return v0;
    }

    private void func_178066_a(Gui a, boolean a2) {
        if (a instanceof GuiButton) {
            ((GuiButton)a).visible = a2;
            return;
        }
        if (a instanceof GuiTextField) {
            ((GuiTextField)a).setCanLoseFocus(a2);
            return;
        }
        if (a instanceof GuiLabel) {
            ((GuiLabel)a).labelBgEnabled = a2;
        }
    }

    public void func_178064_i() {
        GuiPageButtonList a;
        GuiPageButtonList guiPageButtonList = a;
        if (guiPageButtonList.field_178077_y < guiPageButtonList.field_178078_x.length - 1) {
            GuiPageButtonList guiPageButtonList2 = a;
            guiPageButtonList2.func_181156_c(guiPageButtonList2.field_178077_y + 1);
        }
    }

    private GuiSlider func_178067_a(int a, int a2, GuiPageButtonList$GuiSlideEntry a3) {
        GuiPageButtonList a4;
        new GuiSlider(a4.field_178076_z, a3.func_178935_b(), a, a2, a3.func_178936_c(), a3.func_178944_f(), a3.func_178942_g(), a3.func_178943_e(), a3.func_178945_a()).visible = a3.func_178934_d();
        return new GuiSlider(a4.field_178076_z, a3.func_178935_b(), a, a2, a3.func_178936_c(), a3.func_178944_f(), a3.func_178942_g(), a3.func_178943_e(), a3.func_178945_a());
    }

    private GuiLabel func_178063_a(int a, int a2, GuiPageButtonList$GuiLabelEntry a3, boolean a4) {
        GuiLabel guiLabel;
        GuiPageButtonList a5;
        GuiLabel a6;
        if (a4) {
            int n = a;
            guiLabel = a6 = new GuiLabel(a5.mc.standardGalacticFontRenderer, a3.func_178935_b(), n, a2, a5.left - n * 2, 20, -1);
        } else {
            guiLabel = a6 = new GuiLabel(a5.mc.standardGalacticFontRenderer, a3.func_178935_b(), a, a2, 150, 20, -1);
        }
        guiLabel.labelBgEnabled = a3.func_178934_d();
        GuiLabel guiLabel2 = a6;
        guiLabel2.func_175202_a(a3.func_178936_c());
        guiLabel2.setCentered();
        return guiLabel2;
    }

    @Override
    public int getScrollBarX() {
        GuiPageButtonList a;
        return a.field_178078_x.length;
    }
}

