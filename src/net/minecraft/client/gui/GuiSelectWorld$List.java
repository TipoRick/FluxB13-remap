/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.StringUtils
 */
package net.minecraft.client.gui;

import java.util.Date;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.world.storage.SaveFormatComparator;
import org.apache.commons.lang3.StringUtils;

public class GuiSelectWorld$List
extends GuiSlot {
    public final GuiSelectWorld field_148207_k;

    /*
     * WARNING - void declaration
     */
    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
        void a5;
        GuiSelectWorld$List a6;
        GuiSelectWorld$List guiSelectWorld$List = a6;
        GuiSelectWorld.access$102(guiSelectWorld$List.field_148207_k, a);
        boolean bl = GuiSelectWorld.access$100(guiSelectWorld$List.field_148207_k) >= 0 && GuiSelectWorld.access$100(a6.field_148207_k) < a6.getSize();
        GuiSelectWorld$List guiSelectWorld$List2 = a6;
        GuiSelectWorld.access$300((GuiSelectWorld)guiSelectWorld$List2.field_148207_k).enabled = a5;
        GuiSelectWorld.access$200((GuiSelectWorld)guiSelectWorld$List2.field_148207_k).enabled = a5;
        GuiSelectWorld.access$500((GuiSelectWorld)guiSelectWorld$List2.field_148207_k).enabled = a5;
        GuiSelectWorld.access$400((GuiSelectWorld)guiSelectWorld$List2.field_148207_k).enabled = a5;
        if (a2 && a5 != false) {
            a6.field_148207_k.func_146615_e(a);
        }
    }

    @Override
    public void drawBackground() {
        GuiSelectWorld$List a;
        a.field_148207_k();
    }

    @Override
    public int getSize() {
        GuiSelectWorld$List a;
        return GuiSelectWorld.access$000(a.field_148207_k).size();
    }

    @Override
    public boolean isSelected(int a) {
        GuiSelectWorld$List a2;
        if (a == GuiSelectWorld.access$100(a2.field_148207_k)) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public GuiSelectWorld$List(GuiSelectWorld guiSelectWorld, Minecraft minecraft) {
        GuiSelectWorld$List a;
        void a2;
        a.field_148207_k = a2;
        super(minecraft, (int)a2.selectButton, (int)a2.deleteButton, 32, (int)(a2.deleteButton - 64), 36);
    }

    @Override
    public void drawSlot(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiSelectWorld$List guiSelectWorld$List;
        GuiSelectWorld$List a7;
        SaveFormatComparator a8 = (SaveFormatComparator)GuiSelectWorld.access$000(a7.field_148207_k).get(a);
        String a9 = a8.getFileName();
        if (StringUtils.isEmpty((CharSequence)a9)) {
            a9 = new StringBuilder().insert(0, GuiSelectWorld.access$600(a7.field_148207_k)).append(" ").append(a + 1).toString();
        }
        SaveFormatComparator saveFormatComparator = a8;
        String a10 = saveFormatComparator.getDisplayName();
        a10 = new StringBuilder().insert(0, a10).append(" (").append(GuiSelectWorld.access$700(a7.field_148207_k).format(new Date(a8.getSizeOnDisk()))).toString();
        a10 = new StringBuilder().insert(0, a10).append(")").toString();
        String a11 = "";
        if (saveFormatComparator.isHardcoreModeEnabled()) {
            a11 = new StringBuilder().insert(0, GuiSelectWorld.access$800(a7.field_148207_k)).append(" ").append(a11).toString();
            guiSelectWorld$List = a7;
        } else {
            a11 = GuiSelectWorld.access$900(a7.field_148207_k)[a8.getEnumGameType().getID()];
            if (a8.getCheatsEnabled()) {
                a11 = (Object)((Object)EnumChatFormatting.UNDERLINE) + I18n.format("gameMode.hardcore", new Object[0]) + (Object)((Object)EnumChatFormatting.BOLD);
            }
            if (a8.requiresConversion()) {
                a11 = new StringBuilder().insert(0, a11).append(", ").append(I18n.format("selectWorld.cheats", new Object[0])).toString();
            }
            guiSelectWorld$List = a7;
        }
        guiSelectWorld$List.field_148207_k.drawString((FontRenderer)((Object)a7.field_148207_k.field_146639_s), a9, a2 + 2, a3 + 1, 0xFFFFFF);
        GuiSelectWorld$List guiSelectWorld$List2 = a7;
        a7.field_148207_k.drawString((FontRenderer)((Object)guiSelectWorld$List2.field_148207_k.field_146639_s), a10, a2 + 2, a3 + 12, 0x808080);
        guiSelectWorld$List2.field_148207_k.drawString((FontRenderer)((Object)a7.field_148207_k.field_146639_s), a11, a2 + 2, a3 + 12 + 10, 0x808080);
    }

    @Override
    public int getContentHeight() {
        GuiSelectWorld$List a;
        return GuiSelectWorld.access$000(a.field_148207_k).size() * 36;
    }
}

