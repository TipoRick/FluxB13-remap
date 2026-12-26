/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.item.EntityItem;
import today.flux.event.PreUpdateEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class NoRender
extends Module {
    public static BooleanValue scoreboard;
    public static BooleanValue chatbox;
    public static BooleanValue tablist;
    public static BooleanValue droppedItem;

    static {
        droppedItem = new BooleanValue("NoRender", "Dropped Item", false);
        scoreboard = new BooleanValue("NoRender", "Scoreboard", true);
        tablist = new BooleanValue("NoRender", "Tablist", true);
        chatbox = new BooleanValue("NoRender", "Chatbox", true);
    }

    public NoRender() {
        super("NoRender", Category.category5, false, new SubModule[0]);
        NoRender a;
    }

    @EventTarget
    public void onEvent2047(PreUpdateEvent a) {
        if (droppedItem.getValue().booleanValue()) {
            NoRender a2;
            for (Object a3 : a2.mc.theWorld.playerEntities) {
                if (!(a3 instanceof EntityItem)) continue;
                EntityItem a4 = (EntityItem)a3;
                a2.mc.theWorld.onEntityRemoved(a4);
            }
        }
    }
}

