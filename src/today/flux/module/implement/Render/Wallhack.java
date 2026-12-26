/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.player.EntityPlayer;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.Yaml$YamlIterable;
import today.flux.event.EventRendererLivingEntity;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;

public class Wallhack
extends Module {
    public static BooleanValue item;
    public static BooleanValue player;

    private boolean method1307(Entity a) {
        if (player.getValue().booleanValue() && a instanceof EntityPlayer || item.getValue().booleanValue() && a instanceof EntityItem) {
            return true;
        }
        return false;
    }

    static {
        player = new BooleanValue("Wallhack", "Player", true);
        item = new BooleanValue("Wallhack", "Item", false);
    }

    public Wallhack() {
        super("Wallhack", Category.category5, false, new SubModule[0]);
        Wallhack a;
    }

    @EventTarget
    public void method1308(Yaml$YamlIterable a) {
        Wallhack a2;
        if (!a2.method1307(a.getEntity())) {
            return;
        }
        GL11.glDisable((int)32823);
        GL11.glPolygonOffset((float)1.0f, (float)1100000.0f);
    }

    @EventTarget
    public void onEvent767(EventRendererLivingEntity a) {
        Wallhack a2;
        if (!a2.method1307(a.getEntity())) {
            return;
        }
        GL11.glEnable((int)32823);
        GL11.glPolygonOffset((float)1.0f, (float)-1100000.0f);
    }
}

