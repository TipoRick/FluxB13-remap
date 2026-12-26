/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Misc;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumChatFormatting;
import today.flux.Flux;
import today.flux.event.MiddleClickEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.utility.ChatUtils;

public class MClickFriend
extends Module {
    public MClickFriend() {
        super("MClickFriend", Category.category2, false, new SubModule[0]);
        MClickFriend a;
    }

    @EventTarget
    public void onEvent883(MiddleClickEvent a) {
        MClickFriend a2;
        if (a2.mc.objectMouseOver.entityHit instanceof EntityPlayer) {
            EntityPlayer a3 = (EntityPlayer)a2.mc.objectMouseOver.entityHit;
            if (Flux.fluxClient.getClass1452().method1087(a3.getName())) {
                Flux.fluxClient.getClass1452().method1088(a3.getName());
                ChatUtils.method1044(new StringBuilder().insert(0, "Removed ").append((Object)EnumChatFormatting.DARK_GREEN).append(a3.getName()).append((Object)EnumChatFormatting.BOLD).append(" from friends").toString());
                return;
            }
            Flux.fluxClient.getClass1452().method1090(a3.getName());
            ChatUtils.method1044(new StringBuilder().insert(0, "Added ").append((Object)EnumChatFormatting.DARK_GREEN).append(a3.getName()).append((Object)EnumChatFormatting.BOLD).append(" to friends").toString());
        }
    }
}

