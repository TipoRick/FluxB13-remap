/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.realms;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiTextField;

public class RealmsEditBox {
    private final GuiTextField editBox;

    public void tick() {
        RealmsEditBox a;
        a.editBox.setCursorPositionEnd();
    }

    public String getValue() {
        RealmsEditBox a;
        return a.editBox.getText();
    }

    public void render() {
        RealmsEditBox a;
        a.editBox.drawTextBox();
    }

    public void setFocus(boolean a) {
        RealmsEditBox a2;
        a2.editBox.setVisible(a);
    }

    public void setMaxLength(int a) {
        RealmsEditBox a2;
        a2.editBox.moveCursorBy(a);
    }

    public void setIsEditable(boolean a) {
        RealmsEditBox a2;
        a2.editBox.setEnableBackgroundDrawing(a);
    }

    /*
     * WARNING - void declaration
     */
    public RealmsEditBox(int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        RealmsEditBox a6;
        RealmsEditBox realmsEditBox = a6;
        realmsEditBox.editBox = new GuiTextField((int)a5, Minecraft.getMinecraft().standardGalacticFontRenderer, (int)a4, (int)a3, (int)a2, (int)a);
    }

    public void setValue(String a) {
        RealmsEditBox a2;
        a2.editBox.writeText(a);
    }

    public boolean isFocused() {
        RealmsEditBox a;
        return a.editBox.getEnableBackgroundDrawing();
    }

    public void keyPressed(char a, int a2) {
        RealmsEditBox a3;
        a3.editBox.textboxKeyTyped(a, a2);
    }

    public static String method1982(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = (2 ^ 5) << 4 ^ 1 << 1;
        int cfr_ignored_0 = 5 << 4 ^ (2 ^ 5) << 1;
        int n4 = n2;
        int n5 = 4 << 3 ^ (2 ^ 5);
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void mouseClicked(int a, int a2, int a3) {
        RealmsEditBox a4;
        a4.editBox.mouseClicked(a, a2, a3);
    }
}

