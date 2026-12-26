/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemSword;
import today.flux.event.Event365;
import today.flux.misc.Class1339;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class BetterSword
extends Module {
    private Class1528 class1528;
    public static BooleanValue autoSet = new BooleanValue("BetterSword", "Auto Set", false);

    private void method360(int a, int a2) {
        BetterSword a3;
        if (a <= 8) {
            a = 36 + a;
        }
        a3.mc.playerController.windowClick(a3.mc.thePlayer.openContainer.dragMode, a, a2, 2, a3.mc.thePlayer);
    }

    public BetterSword() {
        super("BetterSword", Category.category4, false, new SubModule[0]);
        BetterSword a;
        BetterSword betterSword = a;
        betterSword.class1528 = new Class1528();
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        BetterSword betterSword;
        BetterSword a2;
        if (a2.mc.currentScreen instanceof GuiContainer) {
            return;
        }
        if (!a2.class1528.method1328(200.0)) {
            return;
        }
        if (autoSet.getValue().booleanValue()) {
            BetterSword betterSword2 = a2;
            int a3 = betterSword2.method363(betterSword2.method362(Class1339.method797(0)));
            if (a3 == -1) {
                return;
            }
            BetterSword betterSword3 = a2;
            betterSword = betterSword3;
            betterSword3.method360(a3, 0);
        } else {
            if (!(Class1339.method788().getItem() instanceof ItemSword)) {
                return;
            }
            BetterSword betterSword4 = a2;
            int a4 = betterSword4.method363(betterSword4.method362(Class1339.method788()));
            if (a4 == -1) {
                return;
            }
            betterSword = a2;
            BetterSword betterSword5 = a2;
            betterSword5.method360(a4, betterSword5.mc.thePlayer.inventory.currentItem);
        }
        betterSword.class1528.method1330();
    }

    private double method362(ItemStack a) {
        if (!(a.getItem() instanceof ItemSword)) {
            return 0.0;
        }
        ItemSword a2 = (ItemSword)a.getItem();
        double a3 = 1.0;
        a3 = 1.0 + (double)a2.getDamageVsEntity();
        a3 += 1.25 * (double)EnchantmentHelper.getEnchantmentLevel(Enchantment.blastProtection.effectId, a);
        return a3 += 0.5 * (double)EnchantmentHelper.getEnchantmentLevel(Enchantment.efficiency.effectId, a);
    }

    private int method363(double a) {
        int a2;
        int n = a2 = 0;
        while (true) {
            ItemStack a3;
            BetterSword a4;
            if (n >= 36) break;
            if (a4.mc.thePlayer.inventory.currentItem != a2 && (a3 = a4.mc.thePlayer.inventory.mainInventory[a2]) != null && a3.getItem() instanceof ItemSword && !(a >= a4.method362(a3))) {
                return a2;
            }
            n = ++a2;
        }
        return -1;
    }
}

