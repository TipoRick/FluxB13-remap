/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.base.Predicates
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import java.awt.Color;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import today.flux.misc.Class1406;
import today.flux.utility.GLUtils;

public class GuiTextField
extends Gui {
    private boolean enableBackgroundDrawing;
    private boolean canLoseFocus;
    private final int id;
    public int xPosition;
    private GuiPageButtonList$GuiResponder field_175210_x;
    private int yPosition;
    public int width;
    private int height;
    private int maxStringLength;
    private boolean isFocused;
    private int cursorCounter;
    private final FontRenderer fontRendererInstance;
    private int lineScrollOffset;
    private String text;
    private final int cursorPosition;
    private int selectionEnd;
    private boolean isEnabled;
    private Predicate field_175209_y;
    private int enabledColor;
    private final int disabledColor;
    private boolean visible;

    public int getId() {
        GuiTextField a;
        return a.enabledColor;
    }

    public int getMaxStringLength() {
        GuiTextField a;
        return a.cursorPosition;
    }

    public int getCursorPosition() {
        GuiTextField a;
        if (a.isFocused()) {
            return a.disabledColor - 8;
        }
        return a.disabledColor;
    }

    /*
     * WARNING - void declaration
     */
    public GuiTextField(int n, FontRenderer fontRenderer, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        GuiTextField a6;
        GuiTextField guiTextField = a6;
        GuiTextField guiTextField2 = a6;
        GuiTextField guiTextField3 = a6;
        GuiTextField guiTextField4 = a6;
        GuiTextField guiTextField5 = a6;
        GuiTextField guiTextField6 = a6;
        GuiTextField guiTextField7 = a6;
        guiTextField7.text = "";
        guiTextField7.enabledColor = 32;
        guiTextField6.isFocused = true;
        guiTextField6.visible = true;
        guiTextField5.isEnabled = true;
        guiTextField5.selectionEnd = 0xFFFFFF;
        guiTextField4.cursorCounter = 0x707070;
        guiTextField4.enableBackgroundDrawing = true;
        guiTextField4.field_175209_y = Predicates.alwaysTrue();
        guiTextField3.cursorPosition = a5;
        guiTextField3.fontRendererInstance = a4;
        guiTextField2.width = a3;
        guiTextField2.xPosition = a2;
        guiTextField.disabledColor = a;
        guiTextField.id = n5;
    }

    public void deleteWords(int a) {
        a.selectionEnd = a;
    }

    public void func_175205_a(Predicate a) {
        a.field_175209_y = a;
    }

    public int getSelectionEnd() {
        GuiTextField a;
        return a.height;
    }

    public int getWidth() {
        GuiTextField a;
        return a.yPosition;
    }

    public void deleteFromCursor(int a) {
        GuiTextField a2;
        int a3 = a2.text.length();
        if (a > a3) {
            a = a3;
        }
        if (a < 0) {
            a = 0;
        }
        a2.height = a;
        if (a2.fontRendererInstance != null) {
            GuiTextField guiTextField;
            if (a2.maxStringLength > a3) {
                a2.maxStringLength = a3;
            }
            GuiTextField guiTextField2 = a2;
            int a4 = guiTextField2.getCursorPosition();
            GuiTextField guiTextField3 = a2;
            int a5 = guiTextField2.fontRendererInstance.wrapFormattedStringToWidth(guiTextField3.text.substring(guiTextField3.maxStringLength), a4).length() + a2.maxStringLength;
            if (a == a2.maxStringLength) {
                GuiTextField guiTextField4 = a2;
                a2.maxStringLength -= guiTextField4.fontRendererInstance.trimStringToWidth(guiTextField4.text, a4, true).length();
            }
            if (a > a5) {
                GuiTextField guiTextField5 = a2;
                guiTextField = guiTextField5;
                guiTextField5.maxStringLength += a - a5;
            } else {
                if (a <= a2.maxStringLength) {
                    a2.maxStringLength -= a2.maxStringLength - a;
                }
                guiTextField = a2;
            }
            guiTextField.maxStringLength = MathHelper.clamp_int(a2.maxStringLength, 0, a3);
        }
    }

    public void func_175207_a(GuiPageButtonList$GuiResponder a) {
        a.field_175210_x = a;
    }

    public void updateCursorCounter() {
        GuiTextField a;
        GuiTextField guiTextField = a;
        guiTextField.setMaxStringLength(guiTextField.text.length());
    }

    /*
     * WARNING - void declaration
     */
    public void setText(String a) {
        GuiTextField guiTextField;
        void a2;
        GuiTextField a3;
        String a4 = "";
        String a5 = Class1406.method911(a);
        GuiTextField guiTextField2 = a3;
        int a6 = guiTextField2.yPosition < guiTextField2.height ? a3.yPosition : a3.height;
        GuiTextField guiTextField3 = a3;
        int n = guiTextField3.yPosition < guiTextField3.height ? a3.height : a3.yPosition;
        GuiTextField guiTextField4 = a3;
        int a7 = a3.enabledColor - guiTextField4.text.length() - (a6 - a2);
        int a8 = 0;
        if (guiTextField4.text.length() > 0) {
            a4 = new StringBuilder().insert(0, a4).append(a3.text.substring(0, a6)).toString();
        }
        if (a7 < a5.length()) {
            a4 = new StringBuilder().insert(0, a4).append(a5.substring(0, a7)).toString();
            a8 = a7;
            guiTextField = a3;
        } else {
            a4 = new StringBuilder().insert(0, a4).append(a5).toString();
            guiTextField = a3;
            a8 = a5.length();
        }
        if (guiTextField.text.length() > 0 && a2 < a3.text.length()) {
            a4 = new StringBuilder().insert(0, a4).append(a3.text.substring((int)a2)).toString();
        }
        if (a3.field_175209_y.apply((Object)a4)) {
            GuiTextField guiTextField5 = a3;
            guiTextField5.text = a4;
            guiTextField5.setTextColor(a6 - a3.height + a8);
            if (guiTextField5.field_175210_x != null) {
                GuiTextField guiTextField6 = a3;
                guiTextField6.field_175210_x.func_175319_a(guiTextField6.cursorPosition, a3.text);
            }
        }
    }

    public void moveCursorBy(int a) {
        GuiTextField a2;
        a2.enabledColor = a;
        if (a2.text.length() > a) {
            a2.text = a2.text.substring(0, a);
        }
    }

    public int getNthWordFromPos(int a, int a2) {
        GuiTextField a3;
        return a3.func_146197_a(a, a2, true);
    }

    public String getText() {
        GuiTextField a;
        return a.text;
    }

    public boolean getEnableBackgroundDrawing() {
        GuiTextField a;
        return a.canLoseFocus;
    }

    public boolean isFocused() {
        GuiTextField a;
        return a.isFocused;
    }

    public int getNthWordFromCursor(int n) {
        GuiTextField a;
        GuiTextField guiTextField = a;
        return guiTextField.getNthWordFromPos(n, guiTextField.getWidth());
    }

    public void setCursorPosition(int a) {
        GuiTextField a2;
        if (a2.text.length() != 0) {
            GuiTextField guiTextField = a2;
            if (guiTextField.height != guiTextField.yPosition) {
                a2.setText("");
                return;
            }
            GuiTextField guiTextField2 = a2;
            guiTextField2.setSelectionPos(guiTextField2.getNthWordFromCursor(a) - a2.yPosition);
        }
    }

    public void setEnableBackgroundDrawing(boolean a) {
        a.isEnabled = a;
    }

    public int func_146197_a(int a, int a2, boolean a3) {
        int a4;
        int a5 = a2;
        boolean a6 = a < 0;
        int a7 = Math.abs(a);
        int n = a4 = 0;
        while (n < a7) {
            GuiTextField a8;
            if (!a6) {
                int a9 = a8.text.length();
                if (a5 == -1) {
                    a5 = a9;
                } else {
                    boolean bl = a3;
                    for (a5 = (v1495057).text.indexOf(32, a5); bl && a5 < a9; ++a5) {
                        if (a8.text.charAt(a5) == ' ') {
                            bl = a3;
                            continue;
                        }
                        break;
                    }
                }
            } else {
                boolean bl = a3;
                while (bl && a5 > 0) {
                    if (a8.text.charAt(a5 - 1) != ' ') break;
                    bl = a3;
                    --a5;
                }
                int n2 = a5;
                while (n2 > 0) {
                    if (a8.text.charAt(a5 - 1) != ' ') {
                        n2 = --a5;
                        continue;
                    }
                    break;
                }
            }
            n = ++a4;
        }
        return a5;
    }

    public void setCursorPositionZero() {
        GuiTextField a;
        a.setMaxStringLength(0);
    }

    public void setMaxStringLength(int a) {
        GuiTextField a2;
        GuiTextField guiTextField = a2;
        guiTextField.yPosition = a;
        int a3 = guiTextField.text.length();
        guiTextField.yPosition = MathHelper.clamp_int(guiTextField.yPosition, 0, a3);
        guiTextField.deleteFromCursor(guiTextField.yPosition);
    }

    public void writeText(String a) {
        GuiTextField a2;
        if (a2.field_175209_y.apply((Object)a)) {
            GuiTextField guiTextField;
            if (a.length() > a2.enabledColor) {
                GuiTextField guiTextField2 = a2;
                guiTextField = guiTextField2;
                guiTextField2.text = a.substring(0, guiTextField2.enabledColor);
            } else {
                guiTextField = a2;
                a2.text = a;
            }
            guiTextField.updateCursorCounter();
        }
    }

    public String getSelectedText() {
        GuiTextField a;
        GuiTextField guiTextField = a;
        int a2 = guiTextField.yPosition < guiTextField.height ? a.yPosition : a.height;
        GuiTextField guiTextField2 = a;
        int a3 = guiTextField2.yPosition < guiTextField2.height ? a.height : a.yPosition;
        return a.text.substring(a2, a3);
    }

    public void setCursorPositionEnd() {
        GuiTextField a;
        ++a.lineScrollOffset;
    }

    public void setFocused(boolean a) {
        a.isFocused = a;
    }

    public void setTextColor(int a) {
        GuiTextField a2;
        GuiTextField guiTextField = a2;
        guiTextField.setMaxStringLength(guiTextField.height + a);
    }

    /*
     * Unable to fully structure code
     */
    public void drawTextBox() {
        block12: {
            if (!a.getVisible()) break block12;
            if (a.isFocused()) {
                GLUtils.method3121(a.width - 1, a.xPosition - 1, a.disabledColor + 1, a.id + 1, 1.0f, new Color(0, 0, 0, 1).getRGB(), -6250336);
            }
            var1_1 = a.isEnabled != false ? a.selectionEnd : a.cursorCounter;
            v0 = a;
            v1 = a;
            a = v0.yPosition - v1.maxStringLength;
            a = v0.height - a.maxStringLength;
            v2 = a;
            a = v1.fontRendererInstance.wrapFormattedStringToWidth(v2.text.substring(v2.maxStringLength), a.getCursorPosition());
            a = a >= 0 && a <= a.length();
            if (!a.canLoseFocus) ** GOTO lbl-1000
            if (a.lineScrollOffset / 6 % 2 == 0 && a) {
                v3 = true;
            } else lbl-1000:
            // 2 sources

            {
                v3 = false;
            }
            a = v3;
            v4 = a;
            a = a.isFocused ? v4.width + 4 : v4.width;
            v5 = a;
            a = a.isFocused ? v5.xPosition + (a.id - 8) / 2 : v5.xPosition;
            a = a;
            if (a > a.length()) {
                a = a.length();
            }
            if (a.length() > 0) {
                a = a ? a.substring(0, a) : a;
                a = a.fontRendererInstance.drawStringWithShadow(a, a, a, (int)a);
            }
            v6 = a;
            a = v6.yPosition < v6.text.length() || a.text.length() >= a.getId();
            a = a;
            if (!a) {
                a = a > 0 ? a + a.disabledColor : a;
                v7 = a;
            } else {
                if (a) {
                    v8 = a--;
                    a = v8 - 1;
                }
                v7 = a;
            }
            if (v7.length() > 0 && a && a < a.length()) {
                a = a.fontRendererInstance.drawStringWithShadow(a.substring(a), a, a, (int)a);
            }
            if (!a) ** GOTO lbl81
            if (a) {
                v9 = a;
                Gui.drawRect(v9, a - 1, v9 + 1, a + 1 + a.fontRendererInstance.FONT_HEIGHT, -3092272);
                v10 = a;
            } else {
                a.fontRendererInstance.drawStringWithShadow("_", a, a, (int)a);
lbl81:
                // 2 sources

                v10 = a;
            }
            if (v10 != a) {
                a = a + a.fontRendererInstance.getStringWidth(a.substring(0, a));
                a.drawCursorVertical(a, a - 1, a - 1, a + 1 + a.fontRendererInstance.FONT_HEIGHT);
            }
        }
    }

    private void drawCursorVertical(int a, int a2, int a3, int a4) {
        GuiTextField a5;
        if (a < a3) {
            int n = a;
            a = a3;
            a3 = n;
        }
        if (a2 < a4) {
            int n = a2;
            a2 = a4;
            a4 = n;
        }
        GuiTextField guiTextField = a5;
        if (a3 > guiTextField.width + guiTextField.disabledColor) {
            GuiTextField guiTextField2 = a5;
            a3 = guiTextField2.width + guiTextField2.disabledColor;
        }
        GuiTextField guiTextField3 = a5;
        if (a > guiTextField3.width + guiTextField3.disabledColor) {
            GuiTextField guiTextField4 = a5;
            a = guiTextField4.width + guiTextField4.disabledColor;
        }
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer a6 = tessellator.getWorldRenderer();
        GlStateManager.color(0.0f, 0.0f, 255.0f, 255.0f);
        GlStateManager.enableRescaleNormal();
        GlStateManager.enableNormalize();
        GlStateManager.depthFunc(5387);
        WorldRenderer worldRenderer = a6;
        int n = a3;
        WorldRenderer worldRenderer2 = a6;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX);
        worldRenderer2.pos(a, a4, 0.0).noColor();
        a6.pos(n, a4, 0.0).noColor();
        worldRenderer.pos(n, a2, 0.0).noColor();
        worldRenderer.pos(a, a2, 0.0).noColor();
        tessellator.<clinit>();
        GlStateManager.enableLighting();
        GlStateManager.disableNormalize();
    }

    public void setDisabledTextColour(int a) {
        a.cursorCounter = a;
    }

    /*
     * Unable to fully structure code
     */
    public void mouseClicked(int a, int a, int a) {
        if (a < a.width) ** GOTO lbl-1000
        v0 = a;
        if (a >= v0.width + v0.disabledColor || a < a.xPosition) ** GOTO lbl-1000
        v1 = a;
        if (a < v1.xPosition + v1.id) {
            v2 = true;
        } else lbl-1000:
        // 3 sources

        {
            v2 = false;
        }
        a = v2;
        if (a.visible) {
            a.setVisible(a);
        }
        if (a.canLoseFocus && a && a == 0) {
            a = a - a.width;
            if (a.isFocused) {
                a -= 4;
            }
            v3 = a;
            v4 = a;
            a = v3.fontRendererInstance.wrapFormattedStringToWidth(v3.text.substring(v4.maxStringLength), a.getCursorPosition());
            v3.setMaxStringLength(v4.fontRendererInstance.wrapFormattedStringToWidth(a, a).length() + a.maxStringLength);
        }
    }

    public boolean getVisible() {
        GuiTextField a;
        return a.enableBackgroundDrawing;
    }

    public void setEnabled(boolean a) {
        a.visible = a;
    }

    public boolean textboxKeyTyped(char a, int a2) {
        GuiTextField a3;
        if (!a3.canLoseFocus) {
            return false;
        }
        if (GuiScreen.isKeyComboCtrlV(a2)) {
            GuiTextField guiTextField = a3;
            guiTextField.updateCursorCounter();
            guiTextField.deleteFromCursor(0);
            return true;
        }
        if (GuiScreen.isKeyComboCtrlX(a2)) {
            GuiScreen.sendChatMessage(a3.getSelectedText());
            return true;
        }
        if (GuiScreen.isKeyComboCtrlA(a2)) {
            if (a3.isEnabled) {
                a3.setText(GuiScreen.getClipboardString());
            }
            return true;
        }
        if (GuiScreen.isKeyComboCtrlC(a2)) {
            GuiTextField guiTextField = a3;
            GuiScreen.sendChatMessage(guiTextField.getSelectedText());
            if (guiTextField.isEnabled) {
                a3.setText("");
            }
            return true;
        }
        switch (a2) {
            case 14: {
                boolean bl = GuiScreen.isAltKeyDown();
                while (false) {
                }
                if (bl) {
                    if (a3.isEnabled) {
                        a3.setCursorPosition(-1);
                    }
                } else if (a3.isEnabled) {
                    a3.setSelectionPos(-1);
                }
                return true;
            }
            case 199: {
                GuiTextField guiTextField = a3;
                if (GuiScreen.doesGuiPauseGame()) {
                    guiTextField.deleteFromCursor(0);
                } else {
                    guiTextField.setCursorPositionZero();
                }
                return true;
            }
            case 203: {
                if (GuiScreen.doesGuiPauseGame()) {
                    GuiTextField guiTextField = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        GuiTextField guiTextField2 = a3;
                        guiTextField.deleteFromCursor(guiTextField2.getNthWordFromPos(-1, guiTextField2.getSelectionEnd()));
                    } else {
                        guiTextField.deleteFromCursor(a3.getSelectionEnd() - 1);
                    }
                } else {
                    GuiTextField guiTextField = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        guiTextField.setMaxStringLength(a3.getNthWordFromCursor(-1));
                    } else {
                        guiTextField.setTextColor(-1);
                    }
                }
                return true;
            }
            case 205: {
                if (GuiScreen.doesGuiPauseGame()) {
                    GuiTextField guiTextField = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        GuiTextField guiTextField3 = a3;
                        guiTextField.deleteFromCursor(guiTextField3.getNthWordFromPos(1, guiTextField3.getSelectionEnd()));
                    } else {
                        guiTextField.deleteFromCursor(a3.getSelectionEnd() + 1);
                    }
                } else {
                    GuiTextField guiTextField = a3;
                    if (GuiScreen.isAltKeyDown()) {
                        guiTextField.setMaxStringLength(a3.getNthWordFromCursor(1));
                    } else {
                        guiTextField.setTextColor(1);
                    }
                }
                return true;
            }
            case 207: {
                GuiTextField guiTextField = a3;
                if (GuiScreen.doesGuiPauseGame()) {
                    guiTextField.deleteFromCursor(a3.text.length());
                } else {
                    guiTextField.updateCursorCounter();
                }
                return true;
            }
            case 211: {
                if (GuiScreen.isAltKeyDown()) {
                    if (a3.isEnabled) {
                        a3.setCursorPosition(1);
                    }
                } else if (a3.isEnabled) {
                    a3.setSelectionPos(1);
                }
                return true;
            }
        }
        if (Class1406.method910(a)) {
            if (a3.isEnabled) {
                a3.setText(Character.toString(a));
            }
            return true;
        }
        return false;
    }

    public void setCanLoseFocus(boolean a) {
        a.enableBackgroundDrawing = a;
    }

    public void setVisible(boolean a) {
        GuiTextField a2;
        if (a && !a2.canLoseFocus) {
            a2.lineScrollOffset = 0;
        }
        a2.canLoseFocus = a;
    }

    public void setSelectionPos(int a) {
        GuiTextField a2;
        if (a2.text.length() != 0) {
            GuiTextField guiTextField = a2;
            if (guiTextField.height != guiTextField.yPosition) {
                a2.setText("");
                return;
            }
            boolean a3 = a < 0;
            GuiTextField guiTextField2 = a2;
            int a4 = a3 ? guiTextField2.yPosition + a : guiTextField2.yPosition;
            GuiTextField guiTextField3 = a2;
            int a5 = a3 ? guiTextField3.yPosition : guiTextField3.yPosition + a;
            String a6 = "";
            if (a4 >= 0) {
                a6 = a2.text.substring(0, a4);
            }
            if (a5 < a2.text.length()) {
                a6 = new StringBuilder().insert(0, a6).append(a2.text.substring(a5)).toString();
            }
            if (a2.field_175209_y.apply((Object)a6)) {
                a2.text = a6;
                if (a3) {
                    a2.setTextColor(a);
                }
                if (a2.field_175210_x != null) {
                    GuiTextField guiTextField4 = a2;
                    guiTextField4.field_175210_x.func_175319_a(guiTextField4.cursorPosition, a2.text);
                }
            }
        }
    }
}

