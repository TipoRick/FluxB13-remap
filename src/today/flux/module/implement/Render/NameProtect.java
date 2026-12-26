/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import today.flux.event.DrawTextEvent;
import today.flux.misc.Class1671;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Wrapper;

public class NameProtect
extends Module {
    public static BooleanValue skin;
    public static Map map;
    public static BooleanValue others;
    public static String text;

    public NameProtect() {
        super("NameProtect", Category.category5, false, new SubModule[0]);
        NameProtect a;
    }

    @EventTarget
    public void onEvent2229(DrawTextEvent a) {
        Object a2;
        NameProtect a3;
        if (a3.mc.thePlayer == null || a3.mc.theWorld == null) {
            return;
        }
        if (a.text == null) {
            return;
        }
        String a4 = a.text;
        a4 = a4.replace(a3.mc.thePlayer.getName(), text).replace(a3.mc.thePlayer.getName().toLowerCase(), text).replace(a3.mc.thePlayer.getName().toUpperCase(), text);
        Iterator<Object> iterator = map.keySet().iterator();
        Iterator<Object> iterator2 = iterator;
        while (iterator2.hasNext()) {
            a2 = (String)iterator.next();
            String string = a2;
            a4 = a4.replace(string, (CharSequence)map.get(string));
            iterator2 = iterator;
        }
        if (others.getValue().booleanValue()) {
            iterator = Wrapper.mc.getNetHandler().getPlayerInfoMap().iterator();
            block1: while (true) {
                Iterator<Object> iterator3 = iterator;
                while (iterator3.hasNext()) {
                    a2 = (NetworkPlayerInfo)iterator.next();
                    if (a2 == null) continue block1;
                    if (((NetworkPlayerInfo)a2).getGameProfile() == null) {
                        iterator3 = iterator;
                        continue;
                    }
                    a4 = a4.replace(((NetworkPlayerInfo)a2).getGameProfile().getName(), (Object)((Object)EnumChatFormatting.BOLD) + "" + (Object)((Object)EnumChatFormatting.STRIKETHROUGH) + ((NetworkPlayerInfo)a2).getGameProfile().getName() + (Object)((Object)EnumChatFormatting.BOLD));
                    iterator3 = iterator;
                }
                break;
            }
            iterator = Class1671.method1628().iterator();
            Iterator<Object> iterator4 = iterator;
            while (iterator4.hasNext()) {
                a2 = (EntityPlayer)iterator.next();
                a4 = a4.replace(((EntityPlayer)a2).getName(), (Object)((Object)EnumChatFormatting.DARK_RED) + "" + (Object)((Object)EnumChatFormatting.STRIKETHROUGH) + ((EntityPlayer)a2).getName() + (Object)((Object)EnumChatFormatting.DARK_RED));
                iterator4 = iterator;
            }
        }
        a.text = a4;
    }

    static {
        text = "FluxUser";
        map = new HashMap();
        skin = new BooleanValue("NameProtect", "Skin", false);
        others = new BooleanValue("NameProtect", "Others", false);
    }
}

