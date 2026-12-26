/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.item;

import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.inventory.Slot;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemWritableBook;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.play.server.S2FPacketSetSlot;
import net.minecraft.stats.StatList;
import net.minecraft.util.ChatComponentProcessor;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.IChatComponent$Serializer;
import net.minecraft.util.StatCollector;
import net.minecraft.util.StringUtils;
import net.minecraft.world.World;
import org.yaml.snakeyaml.events.ImplicitTuple;

public class ItemEditableBook
extends Item {
    @Override
    public String getItemStackDisplayName(ItemStack a) {
        ItemEditableBook a2;
        String a3;
        if (a.isItemEnchantable() && !StringUtils.isNullOrEmpty(a3 = a.getTagCompound().getString(ImplicitTuple.method711("QoQj@")))) {
            return a3;
        }
        return super.getPotionEffect(a);
    }

    @Override
    public ItemStack onItemRightClick(ItemStack a, World a2, EntityPlayer a3) {
        ItemEditableBook a4;
        if (!a2.scheduledUpdatesAreImmediate) {
            a4.resolveContents(a, a3);
        }
        EntityPlayer entityPlayer = a3;
        entityPlayer.displayGUIBook(a);
        entityPlayer.triggerAchievement(StatList.objectUseStats[Item.getIdFromItem(a4)]);
        return a;
    }

    public ItemEditableBook() {
        ItemEditableBook a;
        ItemEditableBook itemEditableBook = a;
        itemEditableBook.setMaxStackSize(1);
    }

    public static int getGeneration(ItemStack a) {
        return a.getTagCompound().getInteger("generation");
    }

    private void resolveContents(ItemStack a, EntityPlayer a2) {
        NBTTagCompound a3;
        if (a != null && a.getTagCompound() != null && !(a3 = a.getTagCompound()).getBoolean(ImplicitTuple.method711("t@uJjScA"))) {
            NBTTagCompound nBTTagCompound = a3;
            nBTTagCompound.setBoolean("resolved", true);
            if (ItemEditableBook.validBookTagContents(nBTTagCompound)) {
                int a4;
                NBTTagList a5 = a3.getTagList(ImplicitTuple.method711("UgBcV"), 8);
                int n = a4 = 0;
                while (n < a5.getTagType()) {
                    NBTTagList nBTTagList;
                    IChatComponent a6;
                    String a7 = a5.getStringTagAt(a4);
                    try {
                        a6 = IChatComponent$Serializer.jsonToComponent(a7);
                        EntityPlayer entityPlayer = a2;
                        a6 = ChatComponentProcessor.processComponent(entityPlayer, a6, entityPlayer);
                        nBTTagList = a5;
                    }
                    catch (Exception a8) {
                        a6 = new ChatComponentText(a7);
                        nBTTagList = a5;
                    }
                    int n2 = a4;
                    int n3 = a4++;
                    nBTTagList.set(n2, new NBTTagString(IChatComponent$Serializer.componentToJson(a6)));
                    n = a4;
                }
                a3.setTag("pages", a5);
                if (a2 instanceof EntityPlayerMP && a2.getItemInUse() == a) {
                    EntityPlayer entityPlayer = a2;
                    EntityPlayer entityPlayer2 = a2;
                    Slot a9 = entityPlayer.inventoryContainer.getSlotFromInventory(entityPlayer.inventory, entityPlayer2.inventory.currentItem);
                    ((EntityPlayerMP)entityPlayer2).playerNetServerHandler.sendPacket(new S2FPacketSetSlot(0, a9.slotNumber, a));
                }
            }
        }
    }

    public static boolean validBookTagContents(NBTTagCompound a) {
        if (!ItemWritableBook.isNBTValid(a)) {
            return false;
        }
        if (!a.hasKey(ImplicitTuple.method711("QoQj@"), 8)) {
            return false;
        }
        String a2 = a.getString("title");
        if (a2 != null) {
            if (a2.length() <= 32) {
                return a.hasKey(ImplicitTuple.method711("gPrMiW"), 8);
            }
        }
        return false;
    }

    @Override
    public void addInformation(ItemStack a, EntityPlayer a2, List a3, boolean a4) {
        if (a.isItemEnchantable()) {
            NBTTagCompound a5 = a.getTagCompound();
            String a6 = a5.getString("author");
            if (!StringUtils.isNullOrEmpty(a6)) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a6;
                a3.add((Object)((Object)EnumChatFormatting.GOLD) + StatCollector.translateToLocalFormatted(ImplicitTuple.method711("GiJm\u000bd\\GPrMiW"), objectArray));
            }
            a3.add((Object)((Object)EnumChatFormatting.GOLD) + StatCollector.translateToLocal(new StringBuilder().insert(0, "book.generation.").append(a5.getInteger(ImplicitTuple.method711("a@h@tDrLiK"))).toString()));
        }
    }

    @Override
    public boolean hasEffect(ItemStack a) {
        return true;
    }
}

