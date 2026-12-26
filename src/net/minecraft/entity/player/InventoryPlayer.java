/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.entity.player;

import net.minecraft.block.Block;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer$1;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ReportedException;

public class InventoryPlayer
implements IInventory {
    public ItemStack[] mainInventory = new ItemStack[36];
    public boolean inventoryChanged;
    public EntityPlayer player;
    public ItemStack[] armorInventory = new ItemStack[4];
    private ItemStack itemStack;
    public int currentItem;

    private int getInventorySlotContainItem(Item a) {
        InventoryPlayer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.mainInventory.length) {
            if (a2.mainInventory[a3] != null && a2.mainInventory[a3].getItem() == a) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    private int storeItemStack(ItemStack a) {
        InventoryPlayer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.mainInventory.length) {
            if (a2.mainInventory[a3] != null && a2.mainInventory[a3].getItem() == a.getItem() && a2.mainInventory[a3].isItemEnchanted() && a2.mainInventory[a3].itemDamage < a2.mainInventory[a3].getMaxDamage() && a2.mainInventory[a3].itemDamage < a2.getFirstEmptyStack() && (!a2.mainInventory[a3].isStackable() || a2.mainInventory[a3].getMetadata() == a.getMetadata()) && ItemStack.areItemStacksEqual(a2.mainInventory[a3], a)) {
                return a3;
            }
            n = ++a3;
        }
        return -1;
    }

    public void changeCurrentItem(int a) {
        InventoryPlayer a2;
        if (a > 0) {
            a = 1;
        }
        if (a < 0) {
            a = -1;
        }
        InventoryPlayer inventoryPlayer = a2;
        InventoryPlayer inventoryPlayer2 = inventoryPlayer;
        inventoryPlayer.currentItem -= a;
        while (inventoryPlayer2.currentItem < 0) {
            InventoryPlayer inventoryPlayer3 = a2;
            inventoryPlayer2 = inventoryPlayer3;
            inventoryPlayer3.currentItem += 9;
        }
        InventoryPlayer inventoryPlayer4 = a2;
        while (true) {
            if (inventoryPlayer4.currentItem < 9) break;
            InventoryPlayer inventoryPlayer5 = a2;
            inventoryPlayer4 = inventoryPlayer5;
            inventoryPlayer5.currentItem -= 9;
        }
    }

    @Override
    public boolean hasCustomName() {
        return false;
    }

    public ItemStack getCurrentItem() {
        InventoryPlayer a;
        return a.itemStack;
    }

    public boolean canHeldItemHarvest(Block a) {
        InventoryPlayer a2;
        if (a.getMaterial().isToolNotRequired()) {
            return true;
        }
        InventoryPlayer inventoryPlayer = a2;
        ItemStack a3 = inventoryPlayer.removeStackFromSlot(inventoryPlayer.currentItem);
        if (a3 != null) {
            return a3.canPlaceOn(a);
        }
        return false;
    }

    private int getInventorySlotContainItemAndDamage(Item a, int a2) {
        InventoryPlayer a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.mainInventory.length) {
            if (a3.mainInventory[a4] != null && a3.mainInventory[a4].getItem() == a && a3.mainInventory[a4].getMetadata() == a2) {
                return a4;
            }
            n = ++a4;
        }
        return -1;
    }

    public ItemStack getItemStack() {
        InventoryPlayer a;
        if (a.currentItem < 9 && a.currentItem >= 0) {
            InventoryPlayer inventoryPlayer = a;
            return inventoryPlayer.mainInventory[inventoryPlayer.currentItem];
        }
        return null;
    }

    public int getHotbarSize() {
        InventoryPlayer a;
        return a.mainInventory.length + 4;
    }

    @Override
    public IChatComponent getDisplayName() {
        InventoryPlayer a;
        if (a.hasCustomName()) {
            return new ChatComponentText(a.getName());
        }
        return new ChatComponentTranslation(a.getName(), new Object[0]);
    }

    public NBTTagList writeToNBT(NBTTagList a) {
        NBTTagCompound a2;
        InventoryPlayer a3;
        int a4;
        int n = a4 = 0;
        while (n < a3.mainInventory.length) {
            if (a3.mainInventory[a4] != null) {
                a2 = new NBTTagCompound();
                a2.setByte("Slot", (byte)a4);
                a3.mainInventory[a4].writeToNBT(a2);
                a.appendTag(a2);
            }
            n = ++a4;
        }
        int n2 = a4 = 0;
        while (n2 < a3.armorInventory.length) {
            if (a3.armorInventory[a4] != null) {
                a2 = new NBTTagCompound();
                a2.setByte("Slot", (byte)(a4 + 100));
                a3.armorInventory[a4].writeToNBT(a2);
                a.appendTag(a2);
            }
            n2 = ++a4;
        }
        return a;
    }

    public void setItemStack(ItemStack a) {
        a.itemStack = a;
    }

    @Override
    public boolean isUseableByPlayer(EntityPlayer a) {
        InventoryPlayer a2;
        if (a2.player.startMinecartRidingCoordinate != false) {
            return false;
        }
        if (a.getDistanceSqToEntity(a2.player) <= 64.0) {
            return true;
        }
        return false;
    }

    @Override
    public ItemStack removeStackFromSlot(int a) {
        InventoryPlayer a2;
        ItemStack[] a3 = a2.mainInventory;
        if (a >= a3.length) {
            a -= a3.length;
            a3 = a2.armorInventory;
        }
        return a3[a];
    }

    public int clearMatchingItems(Item a, int a2, int a3, NBTTagCompound a4) {
        int a5;
        ItemStack a6;
        InventoryPlayer a7;
        int a8;
        int a9 = 0;
        int n = a8 = 0;
        while (n < a7.mainInventory.length) {
            block22: {
                block23: {
                    a6 = a7.mainInventory[a8];
                    if (a6 == null || a != null && a6.getItem() != a) break block22;
                    if (a2 > -1 && a6.getMetadata() != a2) break block22;
                    if (a4 == null) break block23;
                    if (!NBTUtil.func_181123_a(a4, a6.getTagCompound(), true)) break block22;
                }
                a5 = a3 <= 0 ? a6.itemDamage : Math.min(a3 - a9, a6.itemDamage);
                a9 += a5;
                if (a3 != 0) {
                    InventoryPlayer inventoryPlayer = a7;
                    inventoryPlayer.mainInventory[a8].itemDamage -= a5;
                    if (inventoryPlayer.mainInventory[a8].itemDamage == 0) {
                        a7.mainInventory[a8] = null;
                    }
                    if (a3 > 0 && a9 >= a3) {
                        return a9;
                    }
                }
            }
            n = ++a8;
        }
        int n2 = a8 = 0;
        while (n2 < a7.armorInventory.length) {
            block24: {
                block25: {
                    a6 = a7.armorInventory[a8];
                    if (a6 == null || a != null && a6.getItem() != a) break block24;
                    if (a2 > -1 && a6.getMetadata() != a2) break block24;
                    if (a4 == null) break block25;
                    if (!NBTUtil.func_181123_a(a4, a6.getTagCompound(), false)) break block24;
                }
                a5 = a3 <= 0 ? a6.itemDamage : Math.min(a3 - a9, a6.itemDamage);
                a9 += a5;
                if (a3 != 0) {
                    InventoryPlayer inventoryPlayer = a7;
                    inventoryPlayer.armorInventory[a8].itemDamage -= a5;
                    if (inventoryPlayer.armorInventory[a8].itemDamage == 0) {
                        a7.armorInventory[a8] = null;
                    }
                    if (a3 > 0 && a9 >= a3) {
                        return a9;
                    }
                }
            }
            n2 = ++a8;
        }
        if (a7.itemStack != null) {
            if (a != null && a7.itemStack.getItem() != a) {
                return a9;
            }
            if (a2 > -1 && a7.itemStack.getMetadata() != a2) {
                return a9;
            }
            if (a4 != null) {
                if (!NBTUtil.func_181123_a(a4, a7.itemStack.getTagCompound(), false)) {
                    return a9;
                }
            }
            a8 = a3 <= 0 ? a7.itemStack.itemDamage : Math.min(a3 - a9, a7.itemStack.itemDamage);
            a9 += a8;
            if (a3 != 0) {
                InventoryPlayer inventoryPlayer = a7;
                inventoryPlayer.itemStack.itemDamage -= a8;
                if (inventoryPlayer.itemStack.itemDamage == 0) {
                    a7.itemStack = null;
                }
                if (a3 > 0 && a9 >= a3) {
                    return a9;
                }
            }
        }
        return a9;
    }

    @Override
    public boolean isItemValidForSlot(int a, ItemStack a2) {
        return true;
    }

    /*
     * WARNING - void declaration
     */
    public InventoryPlayer(EntityPlayer entityPlayer) {
        void a;
        InventoryPlayer a2;
        a2.player = a;
    }

    /*
     * WARNING - void declaration
     */
    public boolean addItemStackToInventory(ItemStack a) {
        block13: {
            int a2;
            block12: {
                boolean bl;
                InventoryPlayer a3;
                block8: {
                    block10: {
                        block9: {
                            if (a == null || a.itemDamage == 0 || a.getItem() == null) break block13;
                            if (!a.canEditBlocks()) break block8;
                            a2 = a3.getInventoryStackLimit();
                            if (a2 < 0) break block9;
                            a3.mainInventory[a2] = ItemStack.copyItemStack(a);
                            a3.mainInventory[a2].stackSize = 5;
                            a.itemDamage = 0;
                            boolean bl2 = true;
                            return bl2;
                        }
                        if (!a3.player.capabilities.isCreativeMode) break block10;
                        a.itemDamage = 0;
                        boolean bl3 = true;
                        return bl3;
                    }
                    boolean bl4 = false;
                    return bl4;
                }
                try {
                    ItemStack itemStack;
                    block14: {
                        block11: {
                            do {
                                a2 = a.itemDamage;
                                a.itemDamage = a3.storePartialItemStack(a);
                                if (a.itemDamage <= 0) break block11;
                            } while (a.itemDamage < a2);
                            itemStack = a;
                            break block14;
                        }
                        itemStack = a;
                    }
                    if (itemStack.itemDamage != a2 || !a3.player.capabilities.isCreativeMode) break block12;
                    a.itemDamage = 0;
                    bl = true;
                }
                catch (Throwable a4) {
                    void a5;
                    CrashReport a6 = CrashReport.makeCrashReport(a4, "Adding item to inventory");
                    CrashReportCategory crashReportCategory = a6.makeCategory("Item being added");
                    void v5 = a5;
                    a5.addCrashSection("Item ID", Item.getIdFromItem(a.getItem()));
                    v5.addCrashSection("Item data", a.getMetadata());
                    v5.addCrashSectionCallable("Item name", new InventoryPlayer$1(a3, a));
                    throw new ReportedException(a6);
                }
                return bl;
            }
            if (a.itemDamage < a2) {
                return true;
            }
            boolean bl = false;
            return bl;
        }
        return false;
    }

    @Override
    public String getName() {
        return "container.inventory";
    }

    @Override
    public ItemStack getStackInSlot(int a) {
        InventoryPlayer a2;
        ItemStack[] a3 = a2.mainInventory;
        if (a >= a2.mainInventory.length) {
            a3 = a2.armorInventory;
            a -= a2.mainInventory.length;
        }
        if (a3[a] != null) {
            ItemStack a4 = a3[a];
            a3[a] = null;
            return a4;
        }
        return null;
    }

    private int storePartialItemStack(ItemStack a) {
        InventoryPlayer a2;
        ItemStack itemStack = a;
        Item a3 = itemStack.getItem();
        int a4 = itemStack.itemDamage;
        int a5 = a2.storeItemStack(a);
        if (a5 < 0) {
            a5 = a2.getInventoryStackLimit();
        }
        if (a5 < 0) {
            return a4;
        }
        if (a2.mainInventory[a5] == null) {
            a2.mainInventory[a5] = new ItemStack(a3, 0, a.getMetadata());
            if (a.isItemEnchantable()) {
                a2.mainInventory[a5].readFromNBT((NBTTagCompound)a.getTagCompound().copy());
            }
        }
        int a6 = a4;
        if (a4 > a2.mainInventory[a5].getMaxDamage() - a2.mainInventory[a5].itemDamage) {
            a6 = a2.mainInventory[a5].getMaxDamage() - a2.mainInventory[a5].itemDamage;
        }
        if (a6 > a2.getFirstEmptyStack() - a2.mainInventory[a5].itemDamage) {
            a6 = a2.getFirstEmptyStack() - a2.mainInventory[a5].itemDamage;
        }
        if (a6 == 0) {
            return a4;
        }
        a2.mainInventory[a5].itemDamage += a6;
        a2.mainInventory[a5].stackSize = 5;
        return a4 -= a6;
    }

    @Override
    public void openInventory(EntityPlayer a) {
    }

    public boolean hasItemStack(ItemStack a) {
        InventoryPlayer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.armorInventory.length) {
            if (a2.armorInventory[a3] != null && a2.armorInventory[a3].isItemStackEqual(a)) {
                return true;
            }
            n = ++a3;
        }
        int n2 = a3 = 0;
        while (n2 < a2.mainInventory.length) {
            if (a2.mainInventory[a3] != null && a2.mainInventory[a3].isItemStackEqual(a)) {
                return true;
            }
            n2 = ++a3;
        }
        return false;
    }

    public int getFirstEmptyStack() {
        return 64;
    }

    @Override
    public int getSizeInventory() {
        return 0;
    }

    public float getStrVsBlock(Block a) {
        InventoryPlayer a2;
        float a3 = 1.0f;
        InventoryPlayer inventoryPlayer = a2;
        if (inventoryPlayer.mainInventory[inventoryPlayer.currentItem] != null) {
            InventoryPlayer inventoryPlayer2 = a2;
            a3 *= inventoryPlayer2.mainInventory[inventoryPlayer2.currentItem].getStrVsBlock(a);
        }
        return a3;
    }

    @Override
    public int getInventoryStackLimit() {
        InventoryPlayer a;
        int a2;
        int n = a2 = 0;
        while (n < a.mainInventory.length) {
            if (a.mainInventory[a2] == null) {
                return a2;
            }
            n = ++a2;
        }
        return -1;
    }

    @Override
    public ItemStack decrStackSize(int a, int a2) {
        InventoryPlayer a3;
        ItemStack[] a4 = a3.mainInventory;
        if (a >= a3.mainInventory.length) {
            a4 = a3.armorInventory;
            a -= a3.mainInventory.length;
        }
        if (a4[a] != null) {
            if (a4[a].itemDamage <= a2) {
                ItemStack a5 = a4[a];
                a4[a] = null;
                return a5;
            }
            ItemStack a6 = a4[a].splitStack(a2);
            if (a4[a].itemDamage == 0) {
                a4[a] = null;
            }
            return a6;
        }
        return null;
    }

    public boolean consumeInventoryItem(Item a) {
        InventoryPlayer a2;
        int a3 = a2.getInventorySlotContainItem(a);
        if (a3 < 0) {
            return false;
        }
        if (--a2.mainInventory[a3].itemDamage <= 0) {
            a2.mainInventory[a3] = null;
        }
        return true;
    }

    public void decrementAnimations() {
        a.inventoryChanged = true;
    }

    public ItemStack armorItemInSlot(int a) {
        InventoryPlayer a2;
        return a2.armorInventory[a];
    }

    public void dropAllItems() {
        InventoryPlayer a;
        int a2;
        int n = a2 = 0;
        while (n < a.mainInventory.length) {
            if (a.mainInventory[a2] != null) {
                InventoryPlayer inventoryPlayer = a;
                int n2 = a2;
                a.mainInventory[a2].updateAnimation(a.player.worldObj, inventoryPlayer.player, n2, inventoryPlayer.currentItem == n2);
            }
            n = ++a2;
        }
    }

    public void copyInventory(InventoryPlayer a) {
        InventoryPlayer a2;
        int a3;
        int n = a3 = 0;
        while (n < a2.mainInventory.length) {
            int n2 = a3++;
            a2.mainInventory[n2] = ItemStack.copyItemStack(a.mainInventory[n2]);
            n = a3;
        }
        int n3 = a3 = 0;
        while (n3 < a2.armorInventory.length) {
            int n4 = a3++;
            a2.armorInventory[n4] = ItemStack.copyItemStack(a.armorInventory[n4]);
            n3 = a3;
        }
        a2.currentItem = a.currentItem;
    }

    @Override
    public void markDirty() {
        InventoryPlayer a;
        int a2;
        int n = a2 = 0;
        while (n < a.mainInventory.length) {
            a.mainInventory[a2++] = null;
            n = a2;
        }
        int n2 = a2 = 0;
        while (n2 < a.armorInventory.length) {
            a.armorInventory[a2++] = null;
            n2 = a2;
        }
    }

    @Override
    public void closeInventory(EntityPlayer a) {
    }

    public static int getTotalArmorValue() {
        return 9;
    }

    @Override
    public void setInventorySlotContents(int a, ItemStack a2) {
        InventoryPlayer a3;
        ItemStack[] a4 = a3.mainInventory;
        if (a >= a4.length) {
            a -= a4.length;
            a4 = a3.armorInventory;
        }
        a4[a] = a2;
    }

    @Override
    public int getField(int a) {
        return 0;
    }

    public boolean hasItem(Item a) {
        InventoryPlayer a2;
        if (a2.getInventorySlotContainItem(a) >= 0) {
            return true;
        }
        return false;
    }

    public void setCurrentItem(Item a, int a2, boolean a3, boolean a4) {
        int a5;
        InventoryPlayer a6;
        ItemStack a7 = a6.getItemStack();
        int n = a5 = a3 ? a6.getInventorySlotContainItemAndDamage(a, a2) : a6.getInventorySlotContainItem(a);
        if (a5 >= 0) {
            if (a5 < 9) {
                a6.currentItem = a5;
                return;
            }
        }
        if (a4 && a != null) {
            int a8 = a6.getInventoryStackLimit();
            if (a8 >= 0) {
                if (a8 < 9) {
                    a6.currentItem = a8;
                }
            }
            if (a7 == null || !a7.isItemDamaged() || a6.getInventorySlotContainItemAndDamage(a7.getItem(), a7.getMaxItemUseDuration()) != a6.currentItem) {
                InventoryPlayer inventoryPlayer;
                int a9;
                int a10 = a6.getInventorySlotContainItemAndDamage(a, a2);
                if (a10 >= 0) {
                    InventoryPlayer inventoryPlayer2 = a6;
                    a9 = inventoryPlayer2.mainInventory[a10].itemDamage;
                    InventoryPlayer inventoryPlayer3 = a6;
                    inventoryPlayer = inventoryPlayer3;
                    inventoryPlayer2.mainInventory[a10] = inventoryPlayer3.mainInventory[a6.currentItem];
                } else {
                    a9 = 1;
                    inventoryPlayer = a6;
                }
                inventoryPlayer.mainInventory[a6.currentItem] = new ItemStack(a, a9, a2);
            }
        }
    }

    @Override
    public int getFieldCount() {
        InventoryPlayer a;
        int a2;
        int a3 = 0;
        int n = a2 = 0;
        while (n < a.armorInventory.length) {
            if (a.armorInventory[a2] != null && a.armorInventory[a2].getItem() instanceof ItemArmor) {
                int a4 = ((ItemArmor)a.armorInventory[a2].getItem()).damageReduceAmount;
                a3 += a4;
            }
            n = ++a2;
        }
        return a3;
    }

    public void readFromNBT(NBTTagList a) {
        int a2;
        a5.mainInventory = new ItemStack[36];
        a5.armorInventory = new ItemStack[4];
        int n = a2 = 0;
        while (n < a.getTagType()) {
            NBTTagCompound nBTTagCompound = a.getCompoundTagAt(a2);
            int a3 = nBTTagCompound.getByte("Slot") & 0xFF;
            ItemStack a4 = ItemStack.loadItemStackFromNBT(nBTTagCompound);
            if (a4 != null) {
                InventoryPlayer a5;
                if (a3 >= 0 && a3 < a5.mainInventory.length) {
                    a5.mainInventory[a3] = a4;
                }
                if (a3 >= 100) {
                    if (a3 < a5.armorInventory.length + 100) {
                        a5.armorInventory[a3 - 100] = a4;
                    }
                }
            }
            n = ++a2;
        }
    }

    @Override
    public void setField(int a, int a2) {
    }

    @Override
    public void clear() {
        InventoryPlayer a;
        int a2;
        int n = a2 = 0;
        while (n < a.mainInventory.length) {
            if (a.mainInventory[a2] != null) {
                InventoryPlayer inventoryPlayer = a;
                inventoryPlayer.player.dropItem(inventoryPlayer.mainInventory[a2], true, false);
                a.mainInventory[a2] = null;
            }
            n = ++a2;
        }
        int n2 = a2 = 0;
        while (n2 < a.armorInventory.length) {
            if (a.armorInventory[a2] != null) {
                InventoryPlayer inventoryPlayer = a;
                inventoryPlayer.player.dropItem(inventoryPlayer.armorInventory[a2], true, false);
                a.armorInventory[a2] = null;
            }
            n2 = ++a2;
        }
    }

    public void damageArmor(float a) {
        InventoryPlayer a2;
        int a3;
        float f;
        a /= 4.0f;
        if (f < 1.0f) {
            a = 1.0f;
        }
        int n = a3 = 0;
        while (n < a2.armorInventory.length) {
            if (a2.armorInventory[a3] != null && a2.armorInventory[a3].getItem() instanceof ItemArmor) {
                InventoryPlayer inventoryPlayer = a2;
                a2.armorInventory[a3].damageItem((int)a, inventoryPlayer.player);
                if (inventoryPlayer.armorInventory[a3].itemDamage == 0) {
                    a2.armorInventory[a3] = null;
                }
            }
            n = ++a3;
        }
    }
}

