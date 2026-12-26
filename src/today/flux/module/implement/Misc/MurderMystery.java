/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemSword;
import net.minecraft.util.EnumChatFormatting;
import today.flux.event.Event365;
import today.flux.event.RespawnEvent;
import today.flux.misc.Class1671;
import today.flux.misc.Class2798;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.ChatUtils;

public class MurderMystery
extends Module {
    private List list;
    private static EntityPlayer entityPlayer;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventTarget
    public void onEvent365(Event365 a) {
        MurderMystery a2;
        if (a2.mc.theWorld == null || a2.list == null) {
            return;
        }
        try {
            Iterator iterator = Class1671.method1628().iterator();
            block3: while (true) {
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    EntityPlayer a3 = (EntityPlayer)iterator.next();
                    if (a2.list.contains(a3.getName())) {
                        iterator2 = iterator;
                        continue;
                    }
                    if (a3.getItemInUse() == null || !(a3.getItemInUse().getItem() instanceof ItemSword)) continue block3;
                    ChatUtils.method1044((Object)((Object)EnumChatFormatting.DARK_GREEN) + a3.getName() + (Object)((Object)EnumChatFormatting.BOLD) + " is the murderer!!!");
                    a2.list.add(a3.getName());
                    entityPlayer = a3;
                    continue block3;
                }
                return;
            }
        }
        catch (Exception a4) {
            a4.printStackTrace();
        }
    }

    public void method3085() {
        MurderMystery a;
        super.onEnable();
        if (!Class2798.eSP.isEnabled()) {
            ChatUtils.method1044((Object)((Object)EnumChatFormatting.DARK_GRAY) + "You need to enable ESP to use the module.");
        }
    }

    public static boolean method3086(EntityPlayer a) {
        if (a == null || entityPlayer == null) {
            return false;
        }
        if (a.startMinecartRidingCoordinate != false || a.isInvisible()) {
            return false;
        }
        if (!a.equals(entityPlayer)) {
            return false;
        }
        return true;
    }

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        MurderMystery a2;
        if (a2.list != null) {
            a2.list.clear();
        }
    }

    public MurderMystery() {
        super("MurderMystery", Category.category2, false, new SubModule[0]);
        MurderMystery a;
        MurderMystery murderMystery = a;
        murderMystery.list = new ArrayList();
    }
}

