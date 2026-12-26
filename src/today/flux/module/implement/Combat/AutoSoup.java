/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Combat;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.item.Item;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C09PacketHeldItemChange;
import today.flux.event.UpdateEvent;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.FloatValue;

public class AutoSoup
extends Module {
    private Class1528 class1528;
    public static FloatValue health = new FloatValue("AutoSoup", "Health", 6.0f, 1.0f, 20.0f, 1.0f);
    public static FloatValue delay = new FloatValue("AutoSoup", "Delay", 200.0f, 100.0f, 2000.0f, 10.0f);

    public void method3030(int a, int a2) {
        AutoSoup a3;
        a3.mc.playerController.windowClick(a3.mc.thePlayer.openContainer.dragMode, a, a2, 2, a3.mc.thePlayer);
    }

    public AutoSoup() {
        super("AutoSoup", Category.category4, false, new SubModule[0]);
        AutoSoup a;
    }

    @EventTarget
    private void onEvent1669(UpdateEvent a) {
        block0: {
            AutoSoup autoSoup;
            block2: {
                int a2;
                int a3;
                AutoSoup a4;
                block1: {
                    AutoSoup autoSoup2 = a4;
                    a3 = autoSoup2.method3033();
                    if (!(autoSoup2.mc.thePlayer.getSoundPitch() < health.getFloatValue().floatValue()) || !a4.class1528.method1328(delay.getFloatValue().floatValue())) break block0;
                    if (a3 == -1) break block0;
                    a2 = a4.mc.thePlayer.inventory.currentItem;
                    if (a3 >= 9) break block1;
                    AutoSoup autoSoup3 = a4;
                    autoSoup = autoSoup3;
                    autoSoup3.mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a3));
                    autoSoup3.mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(a4.mc.thePlayer.inventory.getItemStack()));
                    autoSoup3.mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a2));
                    autoSoup3.mc.thePlayer.inventory.currentItem = a2;
                    break block2;
                }
                a4.method3030(a3, a4.mc.thePlayer.inventory.currentItem + (a4.mc.thePlayer.inventory.currentItem < 8 ? 1 : -1));
                a4.mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a4.mc.thePlayer.inventory.currentItem + (a4.mc.thePlayer.inventory.currentItem < 8 ? 1 : -1)));
                AutoSoup autoSoup4 = a4;
                autoSoup = autoSoup4;
                autoSoup4.mc.thePlayer.sendQueue.addToSendQueue(new C08PacketPlayerBlockPlacement(a4.mc.thePlayer.inventory.getItemStack()));
                autoSoup4.mc.thePlayer.sendQueue.addToSendQueue(new C09PacketHeldItemChange(a2));
            }
            autoSoup.class1528.method1330();
        }
    }

    public void method3032() {
        AutoSoup a;
        a.class1528 = new Class1528();
        super.onEnable();
    }

    private int method3033() {
        int a;
        int n = a = 0;
        while (true) {
            AutoSoup a2;
            if (n >= 36) break;
            if (a2.mc.thePlayer.inventory.mainInventory[a] != null) {
                if (Item.getIdFromItem(a2.mc.thePlayer.inventory.mainInventory[a].getItem()) == 282) {
                    return a;
                }
            }
            n = ++a;
        }
        return -1;
    }
}

