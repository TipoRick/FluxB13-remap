/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import today.flux.module.Command;
import today.flux.utility.ChatUtils;

public class EnchantCmd
extends Command {
    public EnchantCmd() {
        super("enchant", "Add a enchantment to item in hand", "<list/EnchantName> [level]");
        EnchantCmd a;
    }

    private void method2313() {
        int n;
        String a = "";
        Enchantment[] enchantmentArray = Enchantment.enchantmentsBookList;
        int n2 = Enchantment.enchantmentsBookList.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Enchantment a2 = enchantmentArray[n];
            a = new StringBuilder().insert(0, a).append("\u00a76").append(a2.getName()).append("\u00a7f, ").toString();
            n3 = ++n;
        }
        ChatUtils.method1044(a);
    }

    private boolean method2314(String a) {
        boolean bl;
        try {
            Integer.parseInt(a);
            bl = true;
        }
        catch (NumberFormatException a2) {
            return false;
        }
        return bl;
    }

    public void method2315(String[] a) throws Error {
        EnchantCmd a2;
        block6: {
            block8: {
                block7: {
                    if (a.length == 1) {
                        if (a[0].equalsIgnoreCase("list")) {
                            a2.method2313();
                            return;
                        }
                    }
                    if (a.length != 2) break block6;
                    if (Enchantment.getEnchantmentByLocation(a[0]) == null) {
                        a2.method2313();
                        return;
                    }
                    if (!a2.method2314(a[1])) break block7;
                    if (Integer.parseInt(a[1]) <= Short.MAX_VALUE) break block8;
                }
                a2.method2859();
                return;
            }
            String a3 = a[0];
            int a4 = Integer.parseInt(a[1]);
            EnchantCmd enchantCmd = a2;
            ItemStack a5 = enchantCmd.mc.thePlayer.getHeldItem();
            a5.addEnchantment(Enchantment.getEnchantmentByLocation(a3), a4);
            enchantCmd.mc.thePlayer.sendQueue.addToSendQueue(new C10PacketCreativeInventoryAction(36 + a2.mc.thePlayer.inventory.currentItem, a5));
            return;
        }
        a2.method2859();
    }
}

