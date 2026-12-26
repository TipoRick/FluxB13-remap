/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.gui.inventory.GuiInventory;
import net.minecraft.client.multiplayer.PlayerControllerMP;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import today.flux.event.Event365;
import today.flux.misc.Class1339;
import today.flux.misc.Class1528;
import today.flux.misc.Class1797;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class AutoArmor
extends Module {
    private Class1528 class1528;
    private Class1528 class15282;
    public static BooleanValue onlyInv;
    public static FloatValue delay;

    private void method1819(int a, int a2, boolean a3) {
        AutoArmor autoArmor;
        int n;
        AutoArmor a4;
        PlayerControllerMP playerControllerMP = a4.mc.playerController;
        int n2 = a4.mc.thePlayer.openContainer.dragMode;
        if (a3) {
            n = 1;
            autoArmor = a4;
        } else {
            n = 0;
            autoArmor = a4;
        }
        playerControllerMP.windowClick(n2, a, a2, n, autoArmor.mc.thePlayer);
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        int n;
        AutoArmor a2;
        if (onlyInv.getValue().booleanValue()) {
            if (a2.mc.currentScreen == null || !(a2.mc.currentScreen instanceof GuiInventory)) {
                return;
            }
        } else {
            if (a2.mc.currentScreen != null) {
                a2.class15282.method1330();
            }
            if (!a2.class15282.method1328(300.0)) {
                return;
            }
        }
        if (!a2.class1528.method1328(delay.getFloatValue().floatValue())) {
            return;
        }
        if (a2.mc.thePlayer.prevRenderArmPitch.isCreativeMode || a2.mc.currentScreen != null && !onlyInv.getValue().booleanValue() || Class2798.invCleaner.isEnabled()) {
            a2.class1528.method1330();
            return;
        }
        Class1797[] class1797Array = Class1797.method2417();
        int n2 = class1797Array.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Class1797 a3 = class1797Array[n];
            AutoArmor autoArmor = a2;
            int a4 = autoArmor.method1821(a3, Class1339.method801(autoArmor.mc.thePlayer.inventory.armorItemInSlot(a3.ordinal())));
            if (a4 != -1) {
                if (a2.mc.thePlayer.inventory.armorItemInSlot(a3.ordinal()) != null) {
                    AutoArmor autoArmor2 = a2;
                    autoArmor2.method1823(a3.ordinal());
                    autoArmor2.class1528.method1330();
                    return;
                }
                AutoArmor autoArmor3 = a2;
                autoArmor3.method1822(a4);
                autoArmor3.class1528.method1330();
                return;
            }
            n3 = ++n;
        }
    }

    public AutoArmor() {
        super("AutoArmor", Category.category4, false, new SubModule[0]);
        AutoArmor a;
        AutoArmor autoArmor = a;
        autoArmor.class1528 = new Class1528();
        AutoArmor autoArmor2 = a;
        autoArmor.class15282 = new Class1528();
    }

    static {
        delay = new FloatValue("AutoArmor", "Delay", 150.0f, 100.0f, 500.0f, 50.0f, "ms");
        onlyInv = new BooleanValue("AutoArmor", "Only Inv.", false);
    }

    private int method1821(Class1797 a, float a2) {
        AutoArmor a3;
        int a4;
        float a5 = 0.0f;
        int a6 = -1;
        int n = a4 = 0;
        while (n < a3.mc.thePlayer.inventory.mainInventory.length) {
            ItemStack a7 = a3.mc.thePlayer.inventory.mainInventory[a4];
            if (!(Class1339.method801(a7) < 0.0f) && !(Class1339.method801(a7) <= a2) && !(Class1339.method801(a7) < a5) && a3.method1824(a, a7)) {
                a5 = Class1339.method801(a7);
                a6 = a4;
            }
            n = ++a4;
        }
        return a6;
    }

    private void method1822(int a) {
        AutoArmor a2;
        if (a >= 0) {
            if (a <= 8) {
                a2.method1819(a + 36, 0, true);
                return;
            }
        }
        a2.method1819(a, 0, true);
    }

    private void method1823(int a) {
        AutoArmor a2;
        int a3 = Class1339.method799(a);
        if (!Class1339.method796()) {
            a2.method1819(a3, 0, true);
            return;
        }
        a2.mc.playerController.windowClick(a2.mc.thePlayer.openContainer.dragMode, a3, 1, 4, a2.mc.thePlayer);
    }

    private boolean method1824(Class1797 a, ItemStack a2) {
        if (!(a2.getItem() instanceof ItemArmor)) {
            return false;
        }
        ItemArmor a3 = (ItemArmor)a2.getItem();
        if (a == Class1797.class17974 && a3.renderIndex == 0) {
            return true;
        }
        if (a == Class1797.class17973) {
            if (a3.renderIndex == 1) {
                return true;
            }
        }
        if (a == Class1797.class17972) {
            if (a3.renderIndex == 2) {
                return true;
            }
        }
        if (a == Class1797.class1797) {
            if (a3.renderIndex == 3) {
                return true;
            }
        }
        return false;
    }
}

