/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.JsonParseException
 *  io.netty.buffer.Unpooled
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.gson.JsonParseException;
import io.netty.buffer.Unpooled;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenBook$NextPageButton;
import net.minecraft.client.gui.GuiUtilRenderComponents;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.event.ClickEvent;
import net.minecraft.event.ClickEvent$Action;
import net.minecraft.init.Items;
import net.minecraft.item.ItemEditableBook;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.util.MovementInput;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import today.flux.misc.Class1406;

public class GuiScreenBook
extends GuiScreen {
    private GuiScreenBook$NextPageButton buttonNextPage;
    private int updateCount;
    private static final Logger logger = LogManager.getLogger();
    private int bookImageWidth;
    private boolean bookIsUnsigned;
    private boolean bookIsModified;
    private GuiButton buttonDone;
    private final ItemStack bookObj;
    private int bookImageHeight;
    private final boolean bookGettingSigned;
    private NBTTagList bookPages;
    private final EntityPlayer editingPlayer;
    private GuiScreenBook$NextPageButton buttonPreviousPage;
    private int bookTotalPages;
    private String bookTitle;
    private static final ResourceLocation bookGuiTextures = new ResourceLocation(MovementInput.method163("r\u0004~\u0015s\u0013c\u0012)\u0006s\b)\u0003i\u000emOv\u000fa"));
    private GuiButton buttonSign;
    private List field_175386_A;
    private GuiButton buttonFinalize;
    private int currPage;
    private GuiButton buttonCancel;
    private int field_175387_B;

    private void pageSetCurrent(String a) {
        GuiScreenBook a2;
        GuiScreenBook guiScreenBook = a2;
        String a3 = guiScreenBook.pageGetCurrent();
        String a4 = new StringBuilder().insert(0, a3).append(a).toString();
        if (guiScreenBook.bookIsModified.sizeStringToWidth(new StringBuilder().insert(0, a4).append("").append((Object)EnumChatFormatting.LIGHT_PURPLE).append(MovementInput.method163("Y")).toString(), 118) <= 128) {
            if (a4.length() < 256) {
                a2.pageInsertIntoCurrent(a4);
            }
        }
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiScreenBook guiScreenBook;
        GuiScreenBook a4;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GuiScreenBook guiScreenBook2 = a4;
        ((Minecraft)((Object)guiScreenBook2.buttonSign)).getTextureManager().deleteTexture(bookGuiTextures);
        GuiScreenBook guiScreenBook3 = a4;
        reference var4_4 = (guiScreenBook2.buttonPreviousPage - guiScreenBook3.bookImageWidth) / 2;
        int a6 = 2;
        GuiScreenBook guiScreenBook4 = a4;
        guiScreenBook3.method2949((int)var4_4, a6, 0, 0, guiScreenBook4.bookImageWidth, guiScreenBook4.field_175387_B);
        if (guiScreenBook2.bookIsUnsigned) {
            GuiScreenBook guiScreenBook5 = a4;
            String a7 = guiScreenBook5.bookTitle;
            if (guiScreenBook5.bookGettingSigned) {
                a7 = a4.currPage / 6 % 2 == 0 ? new StringBuilder().insert(0, a7).append("").append((Object)EnumChatFormatting.LIGHT_PURPLE).append("_").toString() : new StringBuilder().insert(0, a7).append("").append((Object)EnumChatFormatting.GOLD).append(MovementInput.method163("Y")).toString();
            }
            String a8 = I18n.format("book.editTitle", new Object[0]);
            GuiScreenBook guiScreenBook6 = a4;
            int a9 = guiScreenBook6.bookIsModified.getStringWidth(a8);
            guiScreenBook6.bookIsModified.drawString(a8, (int)(var4_4 + 36 + (116 - a9) / 2), a6 + 16 + 16, 0);
            GuiScreenBook guiScreenBook7 = a4;
            int a10 = guiScreenBook7.bookIsModified.getStringWidth(a7);
            guiScreenBook7.bookIsModified.drawString(a7, (int)(var4_4 + 36 + (116 - a10) / 2), a6 + 48, 0);
            Object[] objectArray = new Object[1];
            objectArray[0] = a4.editingPlayer.getName();
            String a11 = I18n.format(MovementInput.method163("d\u000ei\n(\u0003\u007f s\u0015n\u000et"), objectArray);
            GuiScreenBook guiScreenBook8 = a4;
            int a12 = guiScreenBook8.bookIsModified.getStringWidth(a11);
            guiScreenBook8.bookIsModified.drawString((Object)((Object)EnumChatFormatting.RESET) + a11, (int)(var4_4 + 36 + (116 - a12) / 2), a6 + 48 + 10, 0);
            String a13 = I18n.format("book.finalizeWarning", new Object[0]);
            GuiScreenBook guiScreenBook9 = a4;
            guiScreenBook = guiScreenBook9;
            guiScreenBook9.bookIsModified.drawSplitString(a13, (int)(var4_4 + 36), a6 + 80, 116, 0);
        } else {
            GuiScreenBook guiScreenBook10;
            Object[] objectArray = new Object[2];
            objectArray[0] = a4.updateCount + 1;
            objectArray[1] = a4.bookTotalPages;
            String a14 = I18n.format(MovementInput.method163("\u0003i\u000emOv\u0000a\u0004O\u000fb\be\u0000r\u000et"), objectArray);
            String a15 = "";
            if (a4.bookPages != null && a4.updateCount >= 0) {
                GuiScreenBook guiScreenBook11 = a4;
                if (guiScreenBook11.updateCount < guiScreenBook11.bookPages.getTagType()) {
                    GuiScreenBook guiScreenBook12 = a4;
                    a15 = guiScreenBook12.bookPages.getStringTagAt(guiScreenBook12.updateCount);
                }
            }
            if (a4.bookGettingSigned) {
                StringBuilder stringBuilder;
                if (a4.bookIsModified.getUnicodeFlag()) {
                    a15 = new StringBuilder().insert(0, a15).append("_").toString();
                    guiScreenBook10 = a4;
                } else if (a4.currPage / 6 % 2 == 0) {
                    stringBuilder = new StringBuilder();
                    a15 = stringBuilder.insert(0, a15).append("").append((Object)EnumChatFormatting.LIGHT_PURPLE).append(MovementInput.method163("Y")).toString();
                    guiScreenBook10 = a4;
                } else {
                    stringBuilder = new StringBuilder();
                    a15 = stringBuilder.insert(0, a15).append("").append((Object)EnumChatFormatting.GOLD).append("_").toString();
                    guiScreenBook10 = a4;
                }
            } else {
                GuiScreenBook guiScreenBook13 = a4;
                if (guiScreenBook13.bookImageHeight != guiScreenBook13.updateCount) {
                    GuiScreenBook guiScreenBook14;
                    if (ItemEditableBook.validBookTagContents(a4.bookObj.getTagCompound())) {
                        try {
                            IChatComponent a16 = IChatComponent$Serializer.jsonToComponent(a15);
                            a4.field_175386_A = a16 != null ? GuiUtilRenderComponents.func_178908_a(a16, 116, (FontRenderer)a4.bookIsModified, true, true) : null;
                            guiScreenBook14 = a4;
                        }
                        catch (JsonParseException a17) {
                            guiScreenBook14 = a4;
                            a4.field_175386_A = null;
                        }
                    } else {
                        ChatComponentText a5 = new ChatComponentText(new StringBuilder().insert(0, EnumChatFormatting.UNDERLINE.toString()).append(MovementInput.method163("K&(h\u0017g\ro\u0005&\u0003i\u000emAr\u0000aA,")).toString());
                        guiScreenBook14 = a4;
                        a4.field_175386_A = Lists.newArrayList((Iterable)a5);
                    }
                    guiScreenBook14.bookImageHeight = a4.updateCount;
                }
                guiScreenBook10 = a4;
            }
            int a18 = guiScreenBook10.bookIsModified.getStringWidth(a14);
            GuiScreenBook guiScreenBook15 = a4;
            guiScreenBook15.bookIsModified.drawString(a14, (int)(var4_4 - a18 + a4.bookImageWidth - 44), a6 + 16, 0);
            if (guiScreenBook15.field_175386_A == null) {
                GuiScreenBook guiScreenBook16 = a4;
                guiScreenBook = guiScreenBook16;
                guiScreenBook16.bookIsModified.drawSplitString(a15, (int)(var4_4 + 36), a6 + 16 + 16, 116, 0);
            } else {
                int a19;
                int a20 = Math.min(128 / a4.bookIsModified.FONT_HEIGHT, a4.field_175386_A.size());
                int n = a19 = 0;
                while (n < a20) {
                    IChatComponent a21 = (IChatComponent)a4.field_175386_A.get(a19);
                    int n2 = a6 + 16 + 16 + a19 * a4.bookIsModified.FONT_HEIGHT;
                    a4.bookIsModified.drawString(a21.getFormattedText(), (int)(var4_4 + 36), n2, 0);
                    n = ++a19;
                }
                IChatComponent a22 = a4.func_175385_b(a, a2);
                if (a22 != null) {
                    a4.handleComponentHover(a22, a, a2);
                }
                guiScreenBook = a4;
            }
        }
        super.drawScreen(a, a2, a3);
    }

    @Override
    private void updateScreen() {
        GuiScreenBook a;
        if (a.bookPages != null) {
            if (a.bookPages.getTagType() < 50) {
                GuiScreenBook guiScreenBook = a;
                guiScreenBook.bookPages.appendTag(new NBTTagString(""));
                ++guiScreenBook.bookTotalPages;
                guiScreenBook.bookIsModified = true;
            }
        }
    }

    public IChatComponent func_175385_b(int a, int a2) {
        GuiScreenBook a3;
        if (a3.field_175386_A == null) {
            return null;
        }
        GuiScreenBook guiScreenBook = a3;
        int a4 = a - (guiScreenBook.buttonPreviousPage - guiScreenBook.bookImageWidth) / 2 - 36;
        int a5 = a2 - 2 - 16 - 16;
        if (a4 >= 0 && a5 >= 0) {
            int a6 = Math.min(128 / a3.bookIsModified.FONT_HEIGHT, a3.field_175386_A.size());
            if (a4 <= 116 && a5 < ((Minecraft)((Object)a3.buttonSign)).standardGalacticFontRenderer.FONT_HEIGHT * a6 + a6) {
                int a7 = a5 / ((Minecraft)((Object)a3.buttonSign)).standardGalacticFontRenderer.FONT_HEIGHT;
                if (a7 >= 0 && a7 < a3.field_175386_A.size()) {
                    IChatComponent a8 = (IChatComponent)a3.field_175386_A.get(a7);
                    int a9 = 0;
                    for (IChatComponent a10 : a8) {
                        if (!(a10 instanceof ChatComponentText) || (a9 += ((Minecraft)((Object)a3.buttonSign)).standardGalacticFontRenderer.getStringWidth(((ChatComponentText)a10).toString())) <= a4) continue;
                        return a10;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override
    public void initGui() {
        GuiScreenBook a;
        GuiScreenBook guiScreenBook = a;
        super.handleInput();
        ++guiScreenBook.currPage;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    private void keyTyped(char a, int a2) {
        GuiScreenBook a3;
        if (GuiScreen.isKeyComboCtrlA(a2)) {
            a3.pageSetCurrent(GuiScreen.getClipboardString());
            return;
        }
        switch (a2) {
            case 14: {
                String a4 = a3.pageGetCurrent();
                if (a4.length() > 0) {
                    String string = a4;
                    a3.pageInsertIntoCurrent(string.substring(0, string.length() - 1));
                }
                return;
            }
            case 28: 
            case 156: {
                a3.pageSetCurrent("\n");
                return;
            }
        }
        if (Class1406.method910(a)) {
            a3.pageSetCurrent(Character.toString(a));
        }
    }

    private void pageInsertIntoCurrent(String a) {
        GuiScreenBook a2;
        if (a2.bookPages != null && a2.updateCount >= 0) {
            GuiScreenBook guiScreenBook = a2;
            if (guiScreenBook.updateCount < guiScreenBook.bookPages.getTagType()) {
                a2.bookPages.set(a2.updateCount, new NBTTagString(a));
                a2.bookIsModified = true;
            }
        }
    }

    @Override
    public void onGuiClosed() {
        GuiScreenBook guiScreenBook;
        GuiScreenBook a;
        GuiScreenBook guiScreenBook2 = a;
        guiScreenBook2.buttonDone.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        if (guiScreenBook2.bookGettingSigned) {
            a.buttonDone = new GuiButton(3, (int)(a.buttonPreviousPage / 2 - 100), 4 + a.field_175387_B, 98, 20, I18n.format(MovementInput.method163("d\u000ei\n(\u0012o\u0006h#s\u0015r\u000eh"), new Object[0]));
            a.buttonDone.add(a.buttonDone);
            a.buttonSign = new GuiButton(0, (int)(a.buttonPreviousPage / 2 + 2), 4 + a.field_175387_B, 98, 20, I18n.format("gui.done", new Object[0]));
            a.buttonDone.add(a.buttonSign);
            a.buttonFinalize = new GuiButton(5, (int)(a.buttonPreviousPage / 2 - 100), 4 + a.field_175387_B, 98, 20, I18n.format(MovementInput.method163("d\u000ei\n(\u0007o\u000fg\ro\u001bc#s\u0015r\u000eh"), new Object[0]));
            a.buttonDone.add(a.buttonFinalize);
            a.buttonCancel = new GuiButton(4, (int)(a.buttonPreviousPage / 2 + 2), 4 + a.field_175387_B, 98, 20, I18n.format("gui.cancel", new Object[0]));
            a.buttonDone.add(a.buttonCancel);
            guiScreenBook = a;
        } else {
            a.buttonSign = new GuiButton(0, (int)(a.buttonPreviousPage / 2 - 100), 4 + a.field_175387_B, 200, 20, I18n.format(MovementInput.method163("\u0006s\b(\u0005i\u000fc"), new Object[0]));
            a.buttonDone.add(a.buttonSign);
            guiScreenBook = a;
        }
        reference var1_1 = (guiScreenBook.buttonPreviousPage - a.bookImageWidth) / 2;
        int a3 = 2;
        a.buttonNextPage = new GuiScreenBook$NextPageButton(1, (int)(var1_1 + 120), a3 + 154, true);
        a.buttonDone.add(a.buttonNextPage);
        a.buttonPreviousPage = new GuiScreenBook$NextPageButton(2, (int)(var1_1 + 38), a3 + 154, false);
        a.buttonDone.add(a.buttonPreviousPage);
        a.addNewPage();
    }

    public void updateButtons() {
        Keyboard.enableRepeatEvents((boolean)false);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        block3: {
            block5: {
                block9: {
                    block7: {
                        block8: {
                            block6: {
                                block4: {
                                    if (!a.enabled) break block3;
                                    if (a.width != 0) break block4;
                                    a.buttonSign.displayGuiScreen(null);
                                    v0 = a;
                                    v1 = v0;
                                    v0.sendBookToServer(false);
                                    break block5;
                                }
                                if (a.width != 3 || !a.bookGettingSigned) break block6;
                                v1 = a;
                                a.bookIsUnsigned = true;
                                break block5;
                            }
                            if (a.width != 1) break block7;
                            v2 = a;
                            if (v2.updateCount >= v2.bookTotalPages - 1) break block8;
                            v3 = a;
                            v1 = v3;
                            ++v3.updateCount;
                            break block5;
                        }
                        if (!a.bookGettingSigned) ** GOTO lbl64
                        v4 = a;
                        v4.updateScreen();
                        if (v4.updateCount >= a.bookTotalPages - 1) ** GOTO lbl64
                        v5 = a;
                        v1 = v5;
                        ++v5.updateCount;
                        break block5;
                    }
                    if (a.width != 2) break block9;
                    if (a.updateCount <= 0) ** GOTO lbl64
                    v6 = a;
                    v1 = v6;
                    --v6.updateCount;
                    break block5;
                }
                if (a.width == 5 && a.bookIsUnsigned) {
                    v7 = a;
                    v7.sendBookToServer(true);
                    v7.buttonSign.displayGuiScreen(null);
                    v1 = a;
                } else {
                    if (a.width == 4 && a.bookIsUnsigned) {
                        a.bookIsUnsigned = false;
                    }
lbl64:
                    // 6 sources

                    v1 = a;
                }
            }
            v1.addNewPage();
        }
    }

    private void sendBookToServer(boolean a) throws IOException {
        GuiScreenBook a2;
        if (a2.bookGettingSigned && a2.bookIsModified && a2.bookPages != null) {
            GuiScreenBook guiScreenBook;
            Object a3;
            block7: {
                GuiScreenBook guiScreenBook2 = a2;
                while (true) {
                    if (guiScreenBook2.bookPages.getTagType() <= 1) break;
                    GuiScreenBook guiScreenBook3 = a2;
                    a3 = guiScreenBook3.bookPages.getStringTagAt(guiScreenBook3.bookPages.getTagType() - 1);
                    if (((String)a3).length() != 0) {
                        guiScreenBook = a2;
                        break block7;
                    }
                    GuiScreenBook guiScreenBook4 = a2;
                    guiScreenBook2 = guiScreenBook4;
                    guiScreenBook4.bookPages.removeTag(guiScreenBook4.bookPages.getTagType() - 1);
                }
                guiScreenBook = a2;
            }
            GuiScreenBook guiScreenBook5 = a2;
            if (guiScreenBook.bookObj.isItemEnchantable()) {
                a3 = guiScreenBook5.bookObj.getTagCompound();
                ((NBTTagCompound)a3).setTag("pages", a2.bookPages);
            } else {
                guiScreenBook5.bookObj.setTagInfo(MovementInput.method163("v\u0000a\u0004u"), a2.bookPages);
            }
            a3 = "MC|BEdit";
            if (a) {
                int a4;
                a3 = MovementInput.method163(",E\u001dD2o\u0006h");
                GuiScreenBook guiScreenBook6 = a2;
                guiScreenBook6.bookObj.setTagInfo("author", new NBTTagString(a2.editingPlayer.getName()));
                guiScreenBook6.bookObj.setTagInfo(MovementInput.method163("r\br\rc"), new NBTTagString(a2.bookTitle.trim()));
                int n = a4 = 0;
                while (n < a2.bookPages.getTagType()) {
                    GuiScreenBook guiScreenBook7 = a2;
                    String a5 = guiScreenBook7.bookPages.getStringTagAt(a4);
                    a5 = IChatComponent$Serializer.componentToJson(new ChatComponentText(a5));
                    guiScreenBook7.bookPages.set(a4++, new NBTTagString(a5));
                    n = a4;
                }
                a2.bookObj(Items.spawn_egg);
            }
            PacketBuffer a6 = new PacketBuffer(Unpooled.buffer());
            GuiScreenBook guiScreenBook8 = a2;
            a6.writeItemStackToBuffer(guiScreenBook8.bookObj);
            ((Minecraft)((Object)guiScreenBook8.buttonSign)).getNetHandler().addToSendQueue(new C17PacketCustomPayload((String)a3, a6));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void keyTypedInBook(char a, int a2) throws IOException {
        GuiScreenBook a3;
        switch (a2) {
            case 14: {
                if (!a3.bookTitle.isEmpty()) {
                    GuiScreenBook guiScreenBook = a3;
                    a3.bookTitle = guiScreenBook.bookTitle.substring(0, a3.bookTitle.length() - 1);
                    guiScreenBook.addNewPage();
                }
                return;
            }
            case 28: 
            case 156: {
                if (!a3.bookTitle.isEmpty()) {
                    GuiScreenBook guiScreenBook = a3;
                    guiScreenBook.sendBookToServer(true);
                    ((Minecraft)((Object)guiScreenBook.buttonSign)).displayGuiScreen(null);
                }
                return;
            }
        }
        if (a3.bookTitle.length() < 16 && Class1406.method910(a)) {
            GuiScreenBook guiScreenBook = a3;
            a3.bookTitle = a3.bookTitle + Character.toString(a);
            a3.addNewPage();
            a3.bookIsModified = true;
        }
    }

    @Override
    public boolean handleComponentClick(IChatComponent a) {
        GuiScreenBook a2;
        ClickEvent a3;
        ClickEvent clickEvent = a3 = a == null ? null : a.getChatStyle().getChatClickEvent();
        if (a3 == null) {
            return false;
        }
        if (a3.getAction() == ClickEvent$Action.TWITCH_USER_INFO) {
            block5: {
                boolean bl;
                String a4 = a3.toString();
                try {
                    int a5 = Integer.parseInt(a4) - 1;
                    if (a5 < 0 || a5 >= a2.bookTotalPages || a5 == a2.updateCount) break block5;
                    a2.updateCount = a5;
                    a2.addNewPage();
                    bl = true;
                }
                catch (Throwable a5) {
                    // empty catch block
                }
                return bl;
            }
            return false;
        }
        boolean a6 = super.handleComponentClick(a);
        if (a6 && a3.getAction() == ClickEvent$Action.OPEN_FILE) {
            ((Minecraft)((Object)a2.buttonSign)).displayGuiScreen(null);
        }
        return a6;
    }

    /*
     * WARNING - void declaration
     */
    public GuiScreenBook(EntityPlayer entityPlayer, ItemStack itemStack, boolean bl) {
        void a;
        void a2;
        void a3;
        GuiScreenBook a4;
        GuiScreenBook guiScreenBook = a4;
        GuiScreenBook guiScreenBook2 = a4;
        GuiScreenBook guiScreenBook3 = a4;
        GuiScreenBook guiScreenBook4 = a4;
        guiScreenBook4.bookImageWidth = 192;
        guiScreenBook4.field_175387_B = 192;
        guiScreenBook3.bookTotalPages = 1;
        guiScreenBook3.bookTitle = "";
        guiScreenBook2.bookImageHeight = -1;
        guiScreenBook2.editingPlayer = a3;
        guiScreenBook.bookObj = a2;
        guiScreenBook.bookGettingSigned = a;
        if (itemStack.isItemEnchantable()) {
            NBTTagCompound a5 = a2.getTagCompound();
            a4.bookPages = a5.getTagList("pages", 8);
            if (a4.bookPages != null) {
                a4.bookPages = (NBTTagList)a4.bookPages.copy();
                GuiScreenBook guiScreenBook5 = a4;
                guiScreenBook5.bookTotalPages = guiScreenBook5.bookPages.getTagType();
                if (guiScreenBook5.bookTotalPages < 1) {
                    a4.bookTotalPages = 1;
                }
            }
        }
        if (a4.bookPages == null && a != false) {
            GuiScreenBook guiScreenBook6 = a4;
            a4.bookPages = new NBTTagList();
            a4.bookPages.appendTag(new NBTTagString(""));
            a4.bookTotalPages = 1;
        }
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) throws IOException {
        GuiScreenBook a4;
        if (a3 == 0) {
            GuiScreenBook guiScreenBook = a4;
            if (guiScreenBook.handleComponentClick(guiScreenBook.func_175385_b(a, a2))) {
                return;
            }
        }
        super.mouseClicked(a, a2, a3);
    }

    /*
     * Unable to fully structure code
     */
    private void addNewPage() {
        if (a.bookIsUnsigned) ** GOTO lbl-1000
        v0 = a;
        if (v0.updateCount < v0.bookTotalPages - 1 || a.bookGettingSigned) {
            v1 = true;
        } else lbl-1000:
        // 2 sources

        {
            v1 = false;
        }
        a.buttonNextPage.visible = v1;
        a.buttonPreviousPage.visible = !a.bookIsUnsigned && a.updateCount > 0;
        a.buttonSign.visible = !a.bookGettingSigned || !a.bookIsUnsigned;
        if (a.bookGettingSigned) {
            a.buttonDone.visible = !a.bookIsUnsigned;
            v2 = a;
            v2.buttonCancel.visible = a.bookIsUnsigned;
            v2.buttonFinalize.visible = a.bookIsUnsigned;
            a.buttonFinalize.enabled = a.bookTitle.trim().length() > 0;
        }
    }

    private String pageGetCurrent() {
        GuiScreenBook a;
        if (a.bookPages != null && a.updateCount >= 0) {
            GuiScreenBook guiScreenBook = a;
            if (guiScreenBook.updateCount < guiScreenBook.bookPages.getTagType()) {
                GuiScreenBook guiScreenBook2 = a;
                return guiScreenBook2.bookPages.getStringTagAt(guiScreenBook2.updateCount);
            }
        }
        return "";
    }

    public static ResourceLocation access$000() {
        return bookGuiTextures;
    }

    public void keyTypedInTitle(char a, int a2) throws IOException {
        GuiScreenBook a3;
        GuiScreenBook guiScreenBook = a3;
        super.keyTyped(a, a2);
        if (guiScreenBook.bookGettingSigned) {
            if (a3.bookIsUnsigned) {
                a3.keyTypedInBook(a, a2);
                return;
            }
            a3.keyTyped(a, a2);
        }
    }
}

