/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.input.Keyboard
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.inventory;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.achievement.GuiAchievements;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.gui.inventory.CreativeCrafting;
import net.minecraft.client.gui.inventory.GuiContainerCreative$ContainerCreative;
import net.minecraft.client.gui.inventory.GuiContainerCreative$CreativeSlot;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.InventoryEffectRenderer;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.init.Items;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.InventoryBasic;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiContainerCreative
extends InventoryEffectRenderer {
    private boolean isScrolling;
    private Slot field_147064_C;
    private GuiTextField searchField;
    private CreativeCrafting field_147059_E;
    private List field_147063_B;
    private boolean wasClicking;
    private float currentScroll;
    private static int selectedTabIndex;
    private static InventoryBasic field_147060_v;
    private boolean field_147057_D;
    private static final ResourceLocation creativeInventoryTabs;

    @Override
    public void renderToolTip(ItemStack a, int a2, int a3) {
        GuiContainerCreative a4;
        if (selectedTabIndex == CreativeTabs.tabBlock.getTabIndex()) {
            int a5;
            CreativeTabs creativeTabs;
            CreativeTabs a6;
            List a7;
            block9: {
                ItemStack itemStack = a;
                a7 = itemStack.getTooltip(a4.currentScroll.thePlayer, a4.currentScroll.gameSettings.hideServerAddress);
                a6 = itemStack.getItem().getCreativeTab();
                if (a6 == null && a.getItem() == Items.enchanted_book) {
                    Map a8 = EnchantmentHelper.getEnchantments(a);
                    if (a8.size() == 1) {
                        int n;
                        Enchantment a9 = Enchantment.getEnchantmentById((Integer)a8.keySet().iterator().next());
                        CreativeTabs[] creativeTabsArray = CreativeTabs.creativeTabArray;
                        int n2 = CreativeTabs.creativeTabArray.length;
                        int n3 = n = 0;
                        while (n3 < n2) {
                            CreativeTabs a10 = creativeTabsArray[n];
                            if (a10.hasRelevantEnchantmentType(a9.type)) {
                                creativeTabs = a6 = a10;
                                break block9;
                            }
                            n3 = ++n;
                        }
                    }
                }
                creativeTabs = a6;
            }
            if (creativeTabs != null) {
                a7.add(1, new StringBuilder().insert(0, "").append((Object)EnumChatFormatting.WHITE).append((Object)EnumChatFormatting.BLACK).append(I18n.format(a6.getTranslatedTabLabel(), new Object[0])).toString());
            }
            int n = a5 = 0;
            while (n < a7.size()) {
                List list = a7;
                if (a5 == 0) {
                    int n4 = a5;
                    int n5 = a5;
                    list.set(n5, (Object)((Object)a.getRarity().rarityColor) + (String)a7.get(n5));
                } else {
                    int n6 = a5;
                    list.set(a5, (Object)((Object)EnumChatFormatting.GOLD) + (String)a7.get(a5));
                }
                n = ++a5;
            }
            a4.drawHoveringText(a7, a2, a3);
            return;
        }
        super.renderToolTip(a, a2, a3);
    }

    @Override
    public void updateScreen() {
        GuiContainerCreative a;
        if (a.currentScroll.playerController.func_181040_m()) {
            GuiContainerCreative guiContainerCreative = a;
            GuiContainerCreative guiContainerCreative2 = a;
            super.initGui();
            guiContainerCreative2.guiTop.clear();
            Keyboard.enableRepeatEvents((boolean)true);
            GuiContainerCreative guiContainerCreative3 = a;
            GuiContainerCreative guiContainerCreative4 = a;
            guiContainerCreative.searchField = new GuiTextField(0, guiContainerCreative4.guiLeft, guiContainerCreative4.guiTop + 82, a.xSize + 6, 89, a.guiLeft.FONT_HEIGHT);
            guiContainerCreative2.searchField.moveCursorBy(15);
            guiContainerCreative.searchField.setFocused(false);
            guiContainerCreative.searchField.setCanLoseFocus(false);
            guiContainerCreative.searchField.deleteWords(0xFFFFFF);
            int a2 = selectedTabIndex;
            selectedTabIndex = -1;
            guiContainerCreative.setCurrentCreativeTab(CreativeTabs.creativeTabArray[a2]);
            GuiContainerCreative guiContainerCreative5 = a;
            guiContainerCreative.field_147059_E = new CreativeCrafting((Minecraft)a.currentScroll);
            guiContainerCreative.currentScroll.thePlayer.openContainer.onCraftGuiOpened(a.field_147059_E);
            return;
        }
        a.currentScroll.displayGuiScreen(new GuiInventory(a.currentScroll.thePlayer));
    }

    @Override
    public void updateActivePotionEffects() {
        GuiContainerCreative a;
        GuiContainerCreative guiContainerCreative = a;
        int a2 = guiContainerCreative.guiTop;
        super.updateActivePotionEffects();
        if (guiContainerCreative.searchField != null && a.guiTop != a2) {
            a.searchField.width = a.guiTop + 82;
        }
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        CreativeTabs a3 = CreativeTabs.creativeTabArray[selectedTabIndex];
        if (a3.shouldHidePlayerInventory()) {
            GuiContainerCreative a4;
            GlStateManager.<clinit>();
            a4.guiLeft.drawString(I18n.format(a3.getTranslatedTabLabel(), new Object[0]), 8, 6, 0x404040);
        }
    }

    @Override
    public void initGui() throws IOException {
        GuiContainerCreative a;
        super.handleKeyboardInput();
        int a2 = Mouse.getEventDWheel();
        if (a2 != 0 && a.needsScrollBars()) {
            int a3 = ((GuiContainerCreative$ContainerCreative)a.inventorySlots).itemList.size() / 9 - 5;
            if (a2 > 0) {
                a2 = 1;
            }
            if (a2 < 0) {
                a2 = -1;
            }
            GuiContainerCreative guiContainerCreative = a;
            guiContainerCreative.currentScroll = (float)((double)guiContainerCreative.currentScroll - (double)a2 / (double)a3);
            guiContainerCreative.currentScroll = MathHelper.clamp_float(guiContainerCreative.currentScroll, 0.0f, 1.0f);
            ((GuiContainerCreative$ContainerCreative)guiContainerCreative.inventorySlots).scrollTo(a.currentScroll);
        }
    }

    @Override
    private void onGuiClosed() {
        int n;
        GuiContainerCreative a;
        GuiContainerCreative$ContainerCreative a2 = (GuiContainerCreative$ContainerCreative)a.inventorySlots;
        a2.itemList.clear();
        for (Item a3 : Item.itemRegistry) {
            if (a3 == null || a3.getCreativeTab() == null) continue;
            Item item = a3;
            item.getSubItems(item, null, a2.itemList);
        }
        Enchantment[] enchantmentArray = Enchantment.enchantmentsBookList;
        int a3 = Enchantment.enchantmentsBookList.length;
        int n2 = n = 0;
        while (n2 < a3) {
            Enchantment a4 = enchantmentArray[n];
            if (a4 != null && a4.type != null) {
                Items.enchanted_book.getAll(a4, a2.itemList);
            }
            n2 = ++n;
        }
        Iterator a5 = a2.itemList.iterator();
        String a22 = a.searchField.getText().toLowerCase();
        while (a5.hasNext()) {
            boolean bl;
            block5: {
                ItemStack a6 = (ItemStack)a5.next();
                boolean a7 = false;
                Iterator iterator = a6.getTooltip(a.currentScroll.thePlayer, a.currentScroll.gameSettings.hideServerAddress).iterator();
                while (iterator.hasNext()) {
                    if (!EnumChatFormatting.getTextWithoutFormattingCodes((String)iterator.next()).toLowerCase().contains(a22)) continue;
                    bl = a7 = true;
                    break block5;
                }
                bl = a7;
            }
            if (bl) continue;
            a5.remove();
        }
        a.currentScroll = 0.0f;
        a2.scrollTo(0.0f);
    }

    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a2, int a3) {
        GuiContainerCreative a4;
        int n;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        RenderHelper.disableStandardItemLighting();
        CreativeTabs a5 = CreativeTabs.creativeTabArray[selectedTabIndex];
        CreativeTabs[] creativeTabsArray = CreativeTabs.creativeTabArray;
        int n2 = CreativeTabs.creativeTabArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            CreativeTabs a6 = creativeTabsArray[n];
            a4.currentScroll.getTextureManager().deleteTexture(creativeInventoryTabs);
            if (a6.getTabIndex() != selectedTabIndex) {
                a4.func_147051_a(a6);
            }
            n3 = ++n;
        }
        GuiContainerCreative guiContainerCreative = a4;
        GuiContainerCreative guiContainerCreative2 = a4;
        GuiContainerCreative guiContainerCreative3 = a4;
        guiContainerCreative3.currentScroll.getTextureManager().deleteTexture(new ResourceLocation(new StringBuilder().insert(0, "textures/gui/container/creative_inventory/tab_").append(a5.getTabLabel()).toString()));
        GuiContainerCreative guiContainerCreative4 = a4;
        GuiContainerCreative guiContainerCreative5 = a4;
        guiContainerCreative4.method2949(guiContainerCreative3.guiTop, guiContainerCreative4.xSize, 0, 0, (int)guiContainerCreative5.searchField, guiContainerCreative5.isScrolling ? 1 : 0);
        guiContainerCreative2.searchField.drawTextBox();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        int a7 = guiContainerCreative.guiTop + 175;
        int a8 = guiContainerCreative2.xSize + 18;
        int a9 = a8 + 112;
        guiContainerCreative.currentScroll.getTextureManager().deleteTexture(creativeInventoryTabs);
        if (a5.drawInForegroundOfTab()) {
            int n4 = a8;
            a4.method2949(a7, n4 + (int)((float)(a9 - n4 - 17) * a4.currentScroll), 232 + (a4.needsScrollBars() ? 0 : 12), 0, 12, 15);
        }
        a4.func_147051_a(a5);
        if (a5 == CreativeTabs.tabTools) {
            GuiInventory.drawEntityOnScreen(a4.guiTop + 43, a4.xSize + 45, 20, a4.guiTop + 43 - a2, a4.xSize + 45 - 30 - a3, a4.currentScroll.thePlayer);
        }
    }

    /*
     * Unable to fully structure code
     */
    private void setCurrentCreativeTab(CreativeTabs a) {
        block11: {
            block8: {
                a = GuiContainerCreative.selectedTabIndex;
                GuiContainerCreative.selectedTabIndex = a.getTabIndex();
                var3_3 = (GuiContainerCreative$ContainerCreative)a.inventorySlots;
                v0 = a;
                a.dragSplittingSlots.clear();
                a.itemList.clear();
                v0.displayAllReleventItems(a.itemList);
                if (v0 != CreativeTabs.tabTools) break block8;
                v1 = a;
                a = v1.currentScroll.thePlayer.openContainer;
                if (v1.field_147063_B == null) {
                    a.field_147063_B = a.crafters;
                }
                a.crafters = Lists.newArrayList();
                v2 = a = 0;
                while (v2 < a.crafters.size()) {
                    block10: {
                        block9: {
                            var6_6 = new GuiContainerCreative$CreativeSlot(a, (Slot)a.crafters.get(a), a);
                            a.crafters.add(a);
                            if (a < 5) break block9;
                            if (a >= 9) break block9;
                            a = a - 5;
                            a = a / 2;
                            var9_9 = a % 2;
                            v3 = a;
                            v3.slotIndex = 9 + a * 54;
                            v3.yDisplayPosition = 6 + a * 27;
                            break block10;
                        }
                        if (a < 0) ** GOTO lbl-1000
                        if (a < 5) {
                            v4 = a;
                            v4.yDisplayPosition = -2000;
                            v4.slotIndex = -2000;
                        } else if (a < a.crafters.size()) {
                            a = a - 9;
                            a = a % 9;
                            a = a / 9;
                            a.slotIndex = 9 + a * 18;
                            a.yDisplayPosition = a >= 36 ? 112 : 54 + a * 18;
                        }
                    }
                    v2 = ++a;
                }
                v5 = a;
                a.field_147064_C = new Slot(GuiContainerCreative.field_147060_v, 0, 173, 112);
                a.crafters.add(a.field_147064_C);
                break block11;
            }
            if (a == CreativeTabs.tabTools.getTabIndex()) {
                a.crafters = a.field_147063_B;
                a.field_147063_B = null;
            }
            v5 = a;
        }
        if (v5.searchField == null) ** GOTO lbl125
        if (a == CreativeTabs.tabBlock) {
            v6 = a;
            v7 = v6;
            v6.searchField.setCanLoseFocus(true);
            v6.searchField.setEnabled(false);
            v6.searchField.setVisible(true);
            v6.searchField.writeText("");
            v6.onGuiClosed();
        } else {
            v8 = a;
            v8.searchField.setCanLoseFocus(false);
            v8.searchField.setEnabled(true);
            v8.searchField.setVisible(false);
lbl125:
            // 2 sources

            v7 = a;
        }
        v7.currentScroll = 0.0f;
        a.scrollTo(0.0f);
    }

    public static InventoryBasic access$000() {
        return field_147060_v;
    }

    /*
     * WARNING - void declaration
     */
    public void func_147051_a(CreativeTabs a) {
        void a2;
        boolean bl;
        GuiContainerCreative a3;
        boolean a4 = a.getTabIndex() == selectedTabIndex;
        CreativeTabs creativeTabs = a;
        boolean a5 = creativeTabs.isTabInFirstRow();
        int a6 = creativeTabs.getIconItemDamage();
        int a7 = a6 * 28;
        int a8 = 0;
        int a9 = a3.guiTop + 28 * a6;
        int a10 = a3.xSize;
        int a11 = 32;
        if (a4) {
            a8 += 32;
        }
        if (a6 == 5) {
            GuiContainerCreative guiContainerCreative = a3;
            a9 = guiContainerCreative.guiTop + guiContainerCreative.searchField - 28;
            bl = a5;
        } else {
            if (a6 > 0) {
                a9 += a6;
            }
            bl = a5;
        }
        if (bl) {
            a10 -= 28;
        } else {
            a8 += 64;
            a10 += a3.isScrolling - 4;
        }
        GlStateManager.disableAlpha();
        a3.method2949(a9, a10, a7, a8, 28, a11);
        a3.creativeInventoryTabs = (ResourceLocation)100.0f;
        a3.field_147057_D.zLevel = 100.0f;
        a9 += 6;
        a10 = a10 + 8 + (a5 ? 1 : -1);
        GlStateManager.enableColorLogic();
        GlStateManager.enableAlpha();
        ItemStack itemStack = a.getIconItemStack();
        a3.field_147057_D.renderItemIntoGUI((ItemStack)a2, a9, a10);
        a3.field_147057_D.renderItemOverlays(a3.guiLeft, (ItemStack)a2, a9, a10);
        GlStateManager.disableAlpha();
        a3.field_147057_D.zLevel = 0.0f;
        a3.creativeInventoryTabs = (ResourceLocation)0.0f;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiContainerCreative a2;
        if (a.width == 0) {
            GuiContainerCreative guiContainerCreative = a2;
            a2.currentScroll.displayGuiScreen(new GuiAchievements(guiContainerCreative, guiContainerCreative.currentScroll.thePlayer.getStatFileWriter()));
        }
        if (a.width == 1) {
            GuiContainerCreative guiContainerCreative = a2;
            a2.currentScroll.displayGuiScreen(new GuiStats(guiContainerCreative, guiContainerCreative.currentScroll.thePlayer.getStatFileWriter()));
        }
    }

    private boolean needsScrollBars() {
        GuiContainerCreative a;
        if (selectedTabIndex != CreativeTabs.tabTools.getTabIndex() && CreativeTabs.creativeTabArray[selectedTabIndex].drawInForegroundOfTab() && ((GuiContainerCreative$ContainerCreative)a.inventorySlots).func_148328_e()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public void handleMouseClick(Slot slot, int n, int n2, int n3) {
        void a;
        GuiContainerCreative a2;
        void a3;
        void a4;
        void a5;
        a2.wasClicking = true;
        boolean a6 = n3 == 1;
        int n4 = a5 == -999 && a4 == false ? 4 : (a4 = a4);
        if (a3 == null && selectedTabIndex != CreativeTabs.tabTools.getTabIndex()) {
            if (a4 != 5) {
                InventoryPlayer a7 = a2.currentScroll.thePlayer.inventory;
                if (a7.getCurrentItem() == null) return;
                if (a == false) {
                    InventoryPlayer inventoryPlayer = a7;
                    a2.currentScroll.thePlayer.dropPlayerItemWithRandomChoice(inventoryPlayer.getCurrentItem(), true);
                    a2.currentScroll.playerController.sendPacketDropItem(a7.getCurrentItem());
                    inventoryPlayer.setItemStack(null);
                }
                if (a != true) return;
                InventoryPlayer inventoryPlayer = a7;
                ItemStack a8 = inventoryPlayer.getCurrentItem().splitStack(1);
                a2.currentScroll.thePlayer.dropPlayerItemWithRandomChoice(a8, true);
                a2.currentScroll.playerController.sendPacketDropItem(a8);
                if (inventoryPlayer.getCurrentItem().itemDamage != 0) return;
                a7.setItemStack(null);
                return;
            }
        }
        if (a3 == a2.field_147064_C && a6) {
            int a9;
            int n5 = a9 = 0;
            while (n5 < a2.currentScroll.thePlayer.openContainer.getInventory().size()) {
                a2.currentScroll.playerController.sendSlotPacket(null, a9++);
                n5 = a9;
            }
            return;
        } else {
            void v13;
            int n6;
            if (selectedTabIndex == CreativeTabs.tabTools.getTabIndex()) {
                void v7;
                int n7;
                if (a3 == a2.field_147064_C) {
                    a2.currentScroll.thePlayer.inventory.setItemStack(null);
                    return;
                }
                if (a4 == 4 && a3 != null && a3.getHasStack()) {
                    ItemStack a10 = a3.decrStackSize(a == false ? 1 : a3.getStack().getMaxDamage());
                    a2.currentScroll.thePlayer.dropPlayerItemWithRandomChoice(a10, true);
                    a2.currentScroll.playerController.sendPacketDropItem(a10);
                    return;
                }
                if (a4 == 4 && a2.currentScroll.thePlayer.inventory.getCurrentItem() != null) {
                    GuiContainerCreative guiContainerCreative = a2;
                    a2.currentScroll.thePlayer.dropPlayerItemWithRandomChoice(a2.currentScroll.thePlayer.inventory.getCurrentItem(), true);
                    a2.currentScroll.playerController.sendPacketDropItem(guiContainerCreative.currentScroll.thePlayer.inventory.getCurrentItem());
                    guiContainerCreative.currentScroll.thePlayer.inventory.setItemStack(null);
                    return;
                }
                Container container = a2.currentScroll.thePlayer.openContainer;
                if (a3 == null) {
                    n7 = a5;
                    v7 = a;
                } else {
                    n7 = GuiContainerCreative$CreativeSlot.access$100((GuiContainerCreative$CreativeSlot)((GuiContainerCreative$CreativeSlot)a3)).slotNumber;
                    v7 = a;
                }
                container.slotClick(n7, (int)v7, (int)a4, a2.currentScroll.thePlayer);
                a2.currentScroll.thePlayer.openContainer.resetDrag();
                return;
            }
            if (a4 != 5 && a3.inventory == field_147060_v) {
                InventoryPlayer a11 = a2.currentScroll.thePlayer.inventory;
                ItemStack a12 = a11.getCurrentItem();
                ItemStack a13 = a3.getStack();
                if (a4 == 2) {
                    void a14;
                    if (a13 == null || a < 0) return;
                    if (a >= 9) return;
                    ItemStack itemStack = a13.copy();
                    GuiContainerCreative guiContainerCreative = a2;
                    a14.itemDamage = a14.getMaxDamage();
                    guiContainerCreative.currentScroll.thePlayer.inventory.setInventorySlotContents((int)a, (ItemStack)a14);
                    guiContainerCreative.currentScroll.thePlayer.openContainer.resetDrag();
                    return;
                }
                if (a4 == 3) {
                    ItemStack a14;
                    if (a11.getCurrentItem() != null || !a3.getHasStack()) return;
                    ItemStack itemStack = a14 = a3.getStack().copy();
                    itemStack.itemDamage = itemStack.getMaxDamage();
                    a11.setItemStack(itemStack);
                    return;
                }
                if (a4 == 4) {
                    if (a13 == null) return;
                    ItemStack a15 = a13.copy();
                    a13.copy().itemDamage = a == false ? 1 : a15.getMaxDamage();
                    a2.currentScroll.thePlayer.dropPlayerItemWithRandomChoice(a15, true);
                    a2.currentScroll.playerController.sendPacketDropItem(a15);
                    return;
                }
                if (a12 != null && a13 != null && a12.isItemStackEqual(a13)) {
                    if (a == false) {
                        if (a6) {
                            a12.itemDamage = a12.getMaxDamage();
                            return;
                        }
                        if (a12.itemDamage >= a12.getMaxDamage()) return;
                        ++a12.itemDamage;
                        return;
                    }
                    if (a12.itemDamage <= 1) {
                        a11.setItemStack(null);
                        return;
                    }
                    --a12.itemDamage;
                    return;
                }
                if (a13 != null && a12 == null) {
                    InventoryPlayer inventoryPlayer = a11;
                    inventoryPlayer.setItemStack(ItemStack.copyItemStack(a13));
                    a12 = inventoryPlayer.getCurrentItem();
                    if (!a6) return;
                    a12.itemDamage = a12.getMaxDamage();
                    return;
                }
                a11.setItemStack(null);
                return;
            }
            Container container = a2.inventorySlots;
            if (a3 == null) {
                n6 = a5;
                v13 = a;
            } else {
                n6 = a3.slotNumber;
                v13 = a;
            }
            container.slotClick(n6, (int)v13, (int)a4, a2.currentScroll.thePlayer);
            if (Container.extractDragMode((int)a) == 2) {
                int a16;
                int n8 = a16 = 0;
                while (true) {
                    if (n8 >= 9) return;
                    a2.currentScroll.playerController.sendSlotPacket(a2.inventorySlots.getSlot(45 + a16).getStack(), 36 + a16++);
                    n8 = a16;
                }
            }
            if (a3 == null) return;
            GuiContainerCreative guiContainerCreative = a2;
            ItemStack a17 = guiContainerCreative.inventorySlots.getSlot(a3.slotNumber).getStack();
            guiContainerCreative.currentScroll.playerController.sendSlotPacket(a17, a3.slotNumber - a2.inventorySlots.crafters.size() + 9 + 36);
        }
    }

    @Override
    public void mouseClicked(int a, int a2, int a3) {
        GuiContainerCreative a4;
        if (a3 == 0) {
            int n;
            int a5 = a - a4.guiTop;
            int a6 = a2 - a4.xSize;
            CreativeTabs[] creativeTabsArray = CreativeTabs.creativeTabArray;
            int n2 = CreativeTabs.creativeTabArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                CreativeTabs a7 = creativeTabsArray[n];
                if (a4.func_147049_a(a7, a5, a6)) {
                    a4.setCurrentCreativeTab(a7);
                    return;
                }
                n3 = ++n;
            }
        }
        super.mouseClicked(a, a2, a3);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3) throws IOException {
        GuiContainerCreative a4;
        if (a3 == 0) {
            int n;
            int a5 = a - a4.guiTop;
            int a6 = a2 - a4.xSize;
            CreativeTabs[] creativeTabsArray = CreativeTabs.creativeTabArray;
            int n2 = CreativeTabs.creativeTabArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                CreativeTabs a7 = creativeTabsArray[n];
                if (a4.func_147049_a(a7, a5, a6)) {
                    return;
                }
                n3 = ++n;
            }
        }
        super.mouseReleased(a, a2, a3);
    }

    /*
     * WARNING - void declaration
     */
    public GuiContainerCreative(EntityPlayer entityPlayer) {
        void a;
        GuiContainerCreative a2;
        GuiContainerCreative guiContainerCreative = a2;
        super(new GuiContainerCreative$ContainerCreative((EntityPlayer)a));
        a.inventoryContainer = a2.inventorySlots;
        a2.flag = true;
        guiContainerCreative.isScrolling = 136;
        guiContainerCreative.searchField = (GuiTextField)195;
    }

    public void updateCreativeSearch() {
        GuiContainerCreative a;
        if (!a.currentScroll.playerController.func_181040_m()) {
            a.currentScroll.displayGuiScreen(new GuiInventory(a.currentScroll.thePlayer));
        }
        a.updateActivePotionEffects();
    }

    public static void handleMouseInput() {
        creativeInventoryTabs = new ResourceLocation("textures/gui/container/creative_inventory/tabs.png");
        field_147060_v = new InventoryBasic("tmp", true, 45);
        selectedTabIndex = CreativeTabs.tabDecorations.getTabIndex();
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiContainerCreative a3;
        if (selectedTabIndex != CreativeTabs.tabBlock.getTabIndex()) {
            if (GameSettings.isKeyDown(a3.currentScroll.gameSettings.keyBindSpectatorOutlines)) {
                a3.setCurrentCreativeTab(CreativeTabs.tabBlock);
                return;
            }
            super.keyTyped(a, a2);
            return;
        }
        if (a3.wasClicking) {
            a3.wasClicking = false;
            a3.searchField.writeText("");
        }
        if (!a3.checkHotbarKeys(a2)) {
            GuiContainerCreative guiContainerCreative = a3;
            if (a3.searchField.textboxKeyTyped(a, a2)) {
                guiContainerCreative.onGuiClosed();
                return;
            }
            super.keyTyped(a, a2);
        }
    }

    public boolean func_147049_a(CreativeTabs a, int a2, int a3) {
        int n;
        GuiContainerCreative a4;
        CreativeTabs creativeTabs;
        int a5 = a.getIconItemDamage();
        Object a6 = 28 * a5;
        int a7 = 0;
        if (a5 == 5) {
            creativeTabs = a;
            a6 = a4.searchField - 28 + 2;
        } else {
            if (a5 > 0) {
                a6 += a5;
            }
            creativeTabs = a;
        }
        if (creativeTabs.isTabInFirstRow()) {
            a7 -= 32;
            n = a2;
        } else {
            a7 += a4.isScrolling;
            n = a2;
        }
        if (n >= a6) {
            if (a2 <= a6 + 28 && a3 >= a7) {
                if (a3 <= a7 + 32) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public boolean renderCreativeInventoryHoveringText(CreativeTabs a, int a2, int a3) {
        GuiContainerCreative guiContainerCreative;
        GuiContainerCreative a4;
        CreativeTabs creativeTabs;
        int a5 = a.getIconItemDamage();
        Object a6 = 28 * a5;
        int a7 = 0;
        if (a5 == 5) {
            creativeTabs = a;
            a6 = a4.searchField - 28 + 2;
        } else {
            if (a5 > 0) {
                a6 += a5;
            }
            creativeTabs = a;
        }
        if (creativeTabs.isTabInFirstRow()) {
            a7 -= 32;
            guiContainerCreative = a4;
        } else {
            a7 += a4.isScrolling;
            guiContainerCreative = a4;
        }
        if (guiContainerCreative.isPointInRegion(a6 + 3, a7 + 3, 23, 27, a2, a3)) {
            a4.drawCreativeTabHoveringText(I18n.format(a.getTranslatedTabLabel(), new Object[0]), a2, a3);
            return true;
        }
        return false;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiContainerCreative guiContainerCreative;
        GuiContainerCreative a4;
        block7: {
            int n;
            boolean a5 = Mouse.isButtonDown((int)0);
            GuiContainerCreative guiContainerCreative2 = a4;
            int a6 = guiContainerCreative2.guiTop;
            int a7 = guiContainerCreative2.xSize;
            int a8 = a6 + 175;
            int a9 = a7 + 18;
            int a10 = a8 + 14;
            int a11 = a9 + 112;
            if (!guiContainerCreative2.isScrolling && a5 && a >= a8 && a2 >= a9 && a < a10 && a2 < a11) {
                a4.field_147057_D = a4.needsScrollBars();
            }
            if (!a5) {
                a4.field_147057_D = false;
            }
            a4.isScrolling = a5;
            if (a4.field_147057_D) {
                GuiContainerCreative guiContainerCreative3 = a4;
                guiContainerCreative3.currentScroll = ((float)(a2 - a9) - 7.5f) / ((float)(a11 - a9) - 15.0f);
                guiContainerCreative3.currentScroll = MathHelper.clamp_float(guiContainerCreative3.currentScroll, 0.0f, 1.0f);
                ((GuiContainerCreative$ContainerCreative)guiContainerCreative3.inventorySlots).scrollTo(a4.currentScroll);
            }
            super.drawScreen(a, a2, a3);
            CreativeTabs[] creativeTabsArray = CreativeTabs.creativeTabArray;
            int n2 = CreativeTabs.creativeTabArray.length;
            int n3 = n = 0;
            while (n3 < n2) {
                CreativeTabs a12 = creativeTabsArray[n];
                if (a4.renderCreativeInventoryHoveringText(a12, a, a2)) {
                    guiContainerCreative = a4;
                    break block7;
                }
                n3 = ++n;
            }
            guiContainerCreative = a4;
        }
        if (guiContainerCreative.field_147064_C != null && selectedTabIndex == CreativeTabs.tabTools.getTabIndex()) {
            GuiContainerCreative guiContainerCreative4 = a4;
            if (guiContainerCreative4.isPointInRegion(a4.field_147064_C.slotIndex, guiContainerCreative4.field_147064_C.yDisplayPosition, 16, 16, a, a2)) {
                a4.drawCreativeTabHoveringText(I18n.format("inventory.binSlot", new Object[0]), a, a2);
            }
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableAlpha();
    }

    public int getSelectedTabIndex() {
        return selectedTabIndex;
    }
}

