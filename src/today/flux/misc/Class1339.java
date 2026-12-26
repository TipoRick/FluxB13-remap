/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemAxe;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import today.flux.utility.Wrapper;

public class Class1339 {
    private static Minecraft mc = Minecraft.getMinecraft();

    public static void method786(int a) {
        Minecraft.getMinecraft().playerController.windowClick(Minecraft.getMinecraft().thePlayer.openContainer.dragMode, a, 0, 1, Minecraft.getMinecraft().thePlayer);
    }

    public static int method787() {
        int a;
        int n = a = 0;
        while (true) {
            if (n >= 9) break;
            if (Class1339.mc.thePlayer.inventory.mainInventory[a] == null) {
                return a;
            }
            n = ++a;
        }
        return -1;
    }

    public static ItemStack method788() {
        if (Wrapper.mc.thePlayer.getItemInUse() == null) {
            return new ItemStack(Blocks.obsidian);
        }
        return Wrapper.mc.thePlayer.getItemInUse();
    }

    public static int method789(int a) {
        if (Class1339.mc.thePlayer.inventory.mainInventory[a] == null) {
            return a;
        }
        return Class1339.method798();
    }

    public static boolean method790() {
        if (Wrapper.mc.thePlayer.getHeldItem() != null && Wrapper.mc.thePlayer.getHeldItem().getItem() instanceof ItemSword) {
            return true;
        }
        return false;
    }

    public static List method791() {
        int a;
        ArrayList<ItemStack> a2 = new ArrayList<ItemStack>();
        int n = a = 9;
        while (true) {
            if (n >= 35) break;
            a2.add(Class1339.mc.thePlayer.inventory.mainInventory[a++]);
            n = a;
        }
        return a2;
    }

    public static List method792() {
        int a;
        ArrayList<ItemStack> a2 = new ArrayList<ItemStack>();
        int n = a = 0;
        while (true) {
            if (n >= 35) break;
            a2.add(Class1339.mc.thePlayer.inventory.mainInventory[a++]);
            n = a;
        }
        return a2;
    }

    public static void method793(int a, int a2) {
        Minecraft.getMinecraft().playerController.windowClick(Minecraft.getMinecraft().thePlayer.openContainer.dragMode, a, a2, 2, Minecraft.getMinecraft().thePlayer);
    }

    public static void method794() {
        Wrapper.mc.playerController.sendUseItem(Wrapper.mc.thePlayer, Wrapper.mc.theWorld, Wrapper.mc.thePlayer.inventory.getItemStack());
    }

    public static List method795() {
        int a;
        ArrayList<ItemStack> a2 = new ArrayList<ItemStack>();
        int n = a = 0;
        while (true) {
            if (n >= 9) break;
            a2.add(Class1339.mc.thePlayer.inventory.mainInventory[a++]);
            n = a;
        }
        return a2;
    }

    public static boolean method796() {
        if (!Arrays.asList(Wrapper.mc.thePlayer.inventory.mainInventory).contains(null)) {
            return true;
        }
        return false;
    }

    public static ItemStack method797(int a) {
        if (Wrapper.mc.thePlayer.inventory.mainInventory[a] == null) {
            return new ItemStack(Blocks.obsidian);
        }
        return Wrapper.mc.thePlayer.inventory.mainInventory[a];
    }

    public static int method798() {
        int a;
        int n = a = 0;
        while (true) {
            if (n >= 8) break;
            if (Class1339.mc.thePlayer.inventory.mainInventory[a] == null) {
                return a;
            }
            n = ++a;
        }
        return Class1339.mc.thePlayer.inventory.currentItem + (Class1339.mc.thePlayer.inventory.getItemStack() == null ? 0 : (Class1339.mc.thePlayer.inventory.currentItem < 8 ? 1 : -1));
    }

    public static int method799(int a) {
        return 8 - a;
    }

    public static boolean method800() {
        if (Wrapper.mc.thePlayer.inventory.getItemStack() != null) {
            return false;
        }
        if (Wrapper.mc.thePlayer.inventory.getItemStack().getItem() instanceof ItemAxe || Wrapper.mc.thePlayer.inventory.getItemStack().getItem() instanceof ItemSword) {
            return true;
        }
        return false;
    }

    public Class1339() {
        Class1339 a;
    }

    public static float method801(ItemStack a) {
        if (a == null || !(a.getItem() instanceof ItemArmor)) {
            return -1.0f;
        }
        ItemArmor a2 = (ItemArmor)a.getItem();
        float a3 = 0.0f;
        a3 = 0.0f + (float)a2.damageReduceAmount;
        if (EnchantmentHelper.getEnchantments(a).size() <= 0) {
            a3 = (float)((double)a3 - 0.1);
        }
        int a4 = EnchantmentHelper.getEnchantmentLevel(Enchantment.lure.effectId, a);
        a3 = (float)((double)a3 + (double)a4 * 0.2);
        return a3;
    }
}

