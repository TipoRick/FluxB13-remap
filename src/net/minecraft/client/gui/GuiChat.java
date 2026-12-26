/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.apache.commons.lang3.StringUtils
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChat
extends GuiScreen {
    private static final Logger logger = LogManager.getLogger();
    public GuiTextField inputField;
    private String historyBuffer;
    private boolean playerNamesFound;
    private int sentHistoryCursor;
    private List foundPlayerNames;
    private int autocompleteIndex;
    private boolean waitingOnAutocomplete;
    private String defaultInputFieldText;

    public GuiChat() {
        GuiChat a;
        Keyboard.enableRepeatEvents((boolean)true);
        GuiChat guiChat = a;
        guiChat.autocompleteIndex = guiChat.playerNamesFound.ingameGUI.getChatGUI().getSentMessages().size();
        GuiChat guiChat2 = a;
        guiChat2.inputField = new GuiTextField(0, a.fontRendererObj, 4, a.width - 12, a.eventButton - 4, 12);
        guiChat.inputField.moveCursorBy(100);
        guiChat.inputField.setFocused(false);
        guiChat.inputField.setVisible(true);
        guiChat.inputField.writeText(a.defaultInputFieldText);
        guiChat.inputField.setEnabled(false);
    }

    @Override
    public void initGui() {
        GuiChat a;
        Keyboard.enableRepeatEvents((boolean)false);
        a.playerNamesFound.ingameGUI.getChatGUI().refreshChat();
    }

    public void onAutocompleteResponse(String[] a) {
        GuiChat a2;
        if (a2.waitingOnAutocomplete) {
            int n;
            a2.playerNamesFound = false;
            a2.foundPlayerNames.clear();
            String[] stringArray = a;
            int n2 = a.length;
            int n3 = n = 0;
            while (n3 < n2) {
                String a3 = stringArray[n];
                if (a3.length() > 0) {
                    a2.foundPlayerNames.add(a3);
                }
                n3 = ++n;
            }
            String a4 = a2.inputField.getText().substring(a2.inputField.func_146197_a(-1, a2.inputField.getWidth(), false));
            String a5 = StringUtils.getCommonPrefix((String[])a);
            if (a5.length() > 0 && !a4.equalsIgnoreCase(a5)) {
                GuiChat guiChat = a2;
                GuiChat guiChat2 = a2;
                guiChat.inputField.setSelectionPos(guiChat.inputField.func_146197_a(-1, a2.inputField.getWidth(), false) - guiChat2.inputField.getWidth());
                guiChat2.inputField.setText(a5);
                return;
            }
            if (a2.foundPlayerNames.size() > 0) {
                a2.playerNamesFound = true;
                a2.updateScreen();
            }
        }
    }

    @Override
    public void onGuiClosed() {
        GuiChat a;
        a.inputField.setCursorPositionEnd();
    }

    @Override
    public void updateScreen() {
        String a;
        GuiChat guiChat;
        GuiChat a2;
        block6: {
            block5: {
                block4: {
                    if (!a2.playerNamesFound) break block4;
                    GuiChat guiChat2 = a2;
                    GuiChat guiChat3 = a2;
                    guiChat2.inputField.setSelectionPos(guiChat2.inputField.func_146197_a(-1, a2.inputField.getWidth(), false) - guiChat3.inputField.getWidth());
                    if (guiChat3.sentHistoryCursor < a2.foundPlayerNames.size()) break block5;
                    guiChat = a2;
                    a2.sentHistoryCursor = 0;
                    break block6;
                }
                GuiChat guiChat4 = a2;
                GuiChat guiChat5 = a2;
                int a3 = guiChat4.inputField.func_146197_a(-1, guiChat5.inputField.getWidth(), false);
                guiChat5.foundPlayerNames.clear();
                guiChat4.sentHistoryCursor = 0;
                String a4 = guiChat4.inputField.getText().substring(a3).toLowerCase();
                a = guiChat4.inputField.getText().substring(0, a2.inputField.getWidth());
                guiChat4.sendAutocompleteRequest(a, a4);
                if (guiChat4.foundPlayerNames.isEmpty()) {
                    return;
                }
                a2.playerNamesFound = true;
                a2.inputField.setSelectionPos(a3 - a2.inputField.getWidth());
            }
            guiChat = a2;
        }
        if (guiChat.foundPlayerNames.size() > 1) {
            Iterator iterator;
            StringBuilder a5 = new StringBuilder();
            Iterator iterator2 = iterator = a2.foundPlayerNames.iterator();
            while (iterator2.hasNext()) {
                a = (String)iterator.next();
                if (a5.length() > 0) {
                    a5.append(", ");
                }
                a5.append(a);
                iterator2 = iterator;
            }
            a2.playerNamesFound.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(a5.toString()), 1);
        }
        GuiChat guiChat6 = a2;
        int n = a2.sentHistoryCursor;
        a2.sentHistoryCursor = n + 1;
        guiChat6.inputField.setText((String)guiChat6.foundPlayerNames.get(n));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiChat a4;
        GuiChat.drawRect(2, this.width - 14, this.eventButton - 2, a4.width - 2, Integer.MIN_VALUE);
        GuiChat guiChat = a4;
        guiChat.inputField.drawTextBox();
        IChatComponent a5 = guiChat.playerNamesFound.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
        if (a5 != null && a5.getChatStyle().getChatHoverEvent() != null) {
            a4.handleComponentHover(a5, (int)a3, (int)a2);
        }
        super.drawScreen((int)a3, (int)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void keyTyped(char c, int n) throws IOException {
        String a;
        GuiChat a2;
        void v0;
        void a3;
        a2.waitingOnAutocomplete = false;
        if (n == 15) {
            v0 = a3;
            a2.updateScreen();
        } else {
            a2.playerNamesFound = false;
            v0 = a3;
        }
        if (v0 == true) {
            a2.playerNamesFound.displayGuiScreen(null);
            return;
        }
        if (a3 != 28) {
            if (a3 != 156) {
                void a4;
                if (a3 == 200) {
                    a2.getSentHistory(-1);
                    return;
                }
                if (a3 == 208) {
                    a2.getSentHistory(1);
                    return;
                }
                if (a3 == 201) {
                    a2.playerNamesFound.ingameGUI.getChatGUI().scroll(a2.playerNamesFound.ingameGUI.getChatGUI().getChatWidth() - 1);
                    return;
                }
                if (a3 == 209) {
                    a2.playerNamesFound.ingameGUI.getChatGUI().scroll(-a2.playerNamesFound.ingameGUI.getChatGUI().getChatWidth() + 1);
                    return;
                }
                a2.inputField.textboxKeyTyped((char)a4, (int)a3);
                return;
            }
        }
        if ((a = a2.inputField.getText().trim()).length() > 0) {
            a2.setClipboardString(a);
        }
        a2.playerNamesFound.displayGuiScreen(null);
    }

    @Override
    public void handleMouseInput() throws IOException {
        GuiChat a;
        super.handleKeyboardInput();
        int a2 = Mouse.getEventDWheel();
        if (a2 != 0) {
            if (a2 > 1) {
                a2 = 1;
            }
            if (a2 < -1) {
                a2 = -1;
            }
            if (!GuiChat.doesGuiPauseGame()) {
                a2 *= 7;
            }
            a.playerNamesFound.ingameGUI.getChatGUI().scroll(a2);
        }
    }

    @Override
    public void setText(String a, boolean a2) {
        GuiChat a3;
        if (a2) {
            a3.inputField.writeText(a);
            return;
        }
        a3.inputField.setText(a);
    }

    public void getSentHistory(int a) {
        GuiChat a2;
        GuiChat guiChat = a2;
        int a3 = guiChat.autocompleteIndex + a;
        int a4 = guiChat.playerNamesFound.ingameGUI.getChatGUI().getSentMessages().size();
        if ((a3 = MathHelper.clamp_int(a3, 0, a4)) != a2.autocompleteIndex) {
            if (a3 == a4) {
                a2.autocompleteIndex = a4;
                a2.inputField.writeText(a2.historyBuffer);
                return;
            }
            if (a2.autocompleteIndex == a4) {
                a2.historyBuffer = a2.inputField.getText();
            }
            GuiChat guiChat2 = a2;
            guiChat2.inputField.writeText((String)guiChat2.playerNamesFound.ingameGUI.getChatGUI().getSentMessages().get(a3));
            a2.autocompleteIndex = a3;
        }
    }

    private void sendAutocompleteRequest(String a, String a2) {
        if (a.length() >= 1) {
            GuiChat a3;
            BlockPos a4 = null;
            if (a3.playerNamesFound.objectMouseOver != null && a3.playerNamesFound.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
                a4 = a3.playerNamesFound.objectMouseOver.getBlockPos();
            }
            a3.playerNamesFound.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(a, a4));
            a3.waitingOnAutocomplete = true;
        }
    }

    public void autocompletePlayerNames() {
        GuiChat a;
        GuiChat guiChat = a;
        super.handleMouseInput();
        a.historyBuffer = "";
        guiChat.autocompleteIndex = -1;
        guiChat.foundPlayerNames = Lists.newArrayList();
        guiChat.defaultInputFieldText = "";
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiChat a4;
        if (a3 == 0) {
            GuiChat guiChat = a4;
            if (guiChat.handleComponentClick(guiChat.playerNamesFound.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY()))) {
                return;
            }
        }
        GuiChat guiChat = a4;
        int n = a;
        guiChat.inputField.mouseClicked(n, a2, a3);
        super.mouseClicked(n, a2, a3);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }

    public GuiChat(String string) {
        GuiChat a;
        GuiChat guiChat = a;
        GuiChat guiChat2 = a;
        guiChat2.historyBuffer = "";
        guiChat2.autocompleteIndex = -1;
        guiChat2.foundPlayerNames = Lists.newArrayList();
        guiChat.defaultInputFieldText = "";
        guiChat.defaultInputFieldText = string;
    }
}

