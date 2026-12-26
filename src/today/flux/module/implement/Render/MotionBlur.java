/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Map;
import net.minecraft.client.resources.SimpleReloadableResourceManager;
import net.minecraft.util.ResourceLocation;
import today.flux.event.Event365;
import today.flux.misc.Class2882;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class MotionBlur
extends Module {
    public static final float floatValue = 0.75f;
    private Map map;

    @EventTarget
    public void onEvent365(Event365 a) {
        MotionBlur a2;
        if (a2.mc.thePlayer == null || a2.mc.theWorld == null) {
            return;
        }
        if (a2.mc.entityRenderer.getTheShaderGroup() == null) {
            a2.mc.entityRenderer.loadShader(new ResourceLocation("motionblur", "motionblur"));
        }
    }

    public void method1547() {
        MotionBlur a;
        MotionBlur motionBlur = a;
        super.onEnable();
        if (motionBlur.mc.entityRenderer.getTheShaderGroup() != null) {
            a.mc.entityRenderer.getTheShaderGroup().resetProjectionMatrix();
        }
        a.mc.entityRenderer.loadShader(new ResourceLocation("motionblur", "motionblur"));
    }

    public MotionBlur() {
        super("MotionBlur", Category.category5, false, new SubModule[0]);
        MotionBlur a;
        if (a.map == null) {
            a.map = ((SimpleReloadableResourceManager)a.mc.mcResourceManager).getDomainResourceManagers();
        }
        if (!a.map.containsKey("motionblur")) {
            a.map.put("motionblur", new Class2882());
        }
    }

    public void method1548() {
        MotionBlur a;
        super.onDisable();
    }
}

