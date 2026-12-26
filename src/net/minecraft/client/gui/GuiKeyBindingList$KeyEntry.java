/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.gui;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomizeSkin$1;
import net.minecraft.client.gui.GuiKeyBindingList;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.EnumChatFormatting;

public class GuiKeyBindingList$KeyEntry
implements GuiListExtended$IGuiListEntry {
    private final GuiButton btnChangeKeyBinding;
    private final String keyDesc;
    private final GuiButton btnReset;
    public final GuiKeyBindingList field_148284_a;
    private final KeyBinding keybinding;

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    public GuiKeyBindingList$KeyEntry(GuiKeyBindingList a, KeyBinding a2, GuiCustomizeSkin$1 a3) {
        a4(a, a2);
        GuiKeyBindingList$KeyEntry a4;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawEntry(int a, int a2, int a3, int a4, int a5, int a6, int a7, boolean a8) {
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry;
        void v1;
        boolean a9;
        GuiKeyBindingList$KeyEntry a10;
        block6: {
            void a11;
            boolean bl = GuiKeyBindingList.access$200((GuiKeyBindingList)a10.field_148284_a).buttonId == a10.keybinding;
            GuiKeyBindingList.access$100((GuiKeyBindingList)a10.field_148284_a).standardGalacticFontRenderer.drawString(a10.keyDesc, a2 + 90 - GuiKeyBindingList.access$300(a10.field_148284_a), a3 + a5 / 2 - GuiKeyBindingList.access$100((GuiKeyBindingList)a10.field_148284_a).standardGalacticFontRenderer.FONT_HEIGHT / 2, 0xFFFFFF);
            a10.btnReset.height = a2 + 190;
            a10.btnReset.id = a3;
            a10.btnReset.enabled = a10.keybinding.getKeyCode() != a10.keybinding.getKeyCodeDefault();
            a10.btnReset.drawButton(GuiKeyBindingList.access$100(a10.field_148284_a), a6, a7);
            a10.btnChangeKeyBinding.height = a2 + 105;
            a10.btnChangeKeyBinding.id = a3;
            a10.btnChangeKeyBinding.displayString = GameSettings.getKeyDisplayString(a10.keybinding.getKeyCode());
            a9 = false;
            if (a10.keybinding.getKeyCode() != 0) {
                int n;
                KeyBinding[] keyBindingArray = GuiKeyBindingList.access$100((GuiKeyBindingList)a10.field_148284_a).gameSettings.keyBindsHotbar;
                int n2 = GuiKeyBindingList.access$100((GuiKeyBindingList)a10.field_148284_a).gameSettings.keyBindsHotbar.length;
                int n3 = n = 0;
                while (n3 < n2) {
                    KeyBinding a12 = keyBindingArray[n];
                    if (a12 != a10.keybinding && a12.getKeyCode() == a10.keybinding.getKeyCode()) {
                        a9 = true;
                        v1 = a11;
                        break block6;
                    }
                    n3 = ++n;
                }
            }
            v1 = a11;
        }
        if (v1 != false) {
            GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry2 = a10;
            guiKeyBindingList$KeyEntry = guiKeyBindingList$KeyEntry2;
            a10.btnChangeKeyBinding.displayString = (Object)((Object)EnumChatFormatting.DARK_RED) + "> " + (Object)((Object)EnumChatFormatting.DARK_GRAY) + guiKeyBindingList$KeyEntry2.btnChangeKeyBinding.displayString + (Object)((Object)EnumChatFormatting.DARK_RED) + " <";
        } else {
            if (a9) {
                a10.btnChangeKeyBinding.displayString = (Object)((Object)EnumChatFormatting.RED) + a10.btnChangeKeyBinding.displayString;
            }
            guiKeyBindingList$KeyEntry = a10;
        }
        guiKeyBindingList$KeyEntry.btnChangeKeyBinding.drawButton(GuiKeyBindingList.access$100(a10.field_148284_a), a6, a7);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiKeyBindingList$KeyEntry a7;
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry = a7;
        guiKeyBindingList$KeyEntry.btnChangeKeyBinding.drawButtonForegroundLayer(a2, a3);
        guiKeyBindingList$KeyEntry.btnReset.drawButtonForegroundLayer(a2, a3);
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        GuiKeyBindingList$KeyEntry a7;
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry = a7;
        if (guiKeyBindingList$KeyEntry.btnChangeKeyBinding.mousePressed(GuiKeyBindingList.access$100(guiKeyBindingList$KeyEntry.field_148284_a), a2, a3)) {
            GuiKeyBindingList.access$200((GuiKeyBindingList)a7.field_148284_a).buttonId = a7.keybinding;
            return true;
        }
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry2 = a7;
        if (guiKeyBindingList$KeyEntry2.btnReset.mousePressed(GuiKeyBindingList.access$100(guiKeyBindingList$KeyEntry2.field_148284_a), a2, a3)) {
            GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry3 = a7;
            GuiKeyBindingList.access$100((GuiKeyBindingList)a7.field_148284_a).gameSettings.setOptionKeyBinding(guiKeyBindingList$KeyEntry3.keybinding, guiKeyBindingList$KeyEntry3.keybinding.getKeyCodeDefault());
            KeyBinding.<clinit>();
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private GuiKeyBindingList$KeyEntry(GuiKeyBindingList guiKeyBindingList, KeyBinding keyBinding) {
        void a;
        void a2;
        GuiKeyBindingList$KeyEntry a3;
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry = a3;
        a3.field_148284_a = a2;
        guiKeyBindingList$KeyEntry.keybinding = a;
        guiKeyBindingList$KeyEntry.keyDesc = I18n.format(keyBinding.getKeyDescription(), new Object[0]);
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry2 = a3;
        guiKeyBindingList$KeyEntry2.btnChangeKeyBinding = new GuiButton(0, 0, 0, 75, 20, I18n.format(a.getKeyDescription(), new Object[0]));
        GuiKeyBindingList$KeyEntry guiKeyBindingList$KeyEntry3 = a3;
        guiKeyBindingList$KeyEntry3.btnReset = new GuiButton(0, 0, 0, 50, 20, I18n.format("controls.reset", new Object[0]));
    }
}

