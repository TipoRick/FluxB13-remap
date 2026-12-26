/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;

public class Hud
extends Module {
    public static BooleanValue tabgui;
    public static FloatValue saturation;
    public static BooleanValue potionEffects;
    public static BooleanValue armor;
    public static BooleanValue watermark;
    public static BooleanValue arraylist;
    public static BooleanValue notification;
    public static FloatValue hue;
    public static FloatValue brightness;

    static {
        hue = new FloatValue("Hud", "Hue", 0.2f, 0.0f, 1.0f, 0.01f);
        saturation = new FloatValue("Hud", "Saturation", 0.2f, 0.0f, 1.0f, 0.01f);
        brightness = new FloatValue("Hud", "Brightness", 0.2f, 0.0f, 1.0f, 0.01f);
        tabgui = new BooleanValue("Hud", "TabGUI", true);
        notification = new BooleanValue("Hud", "Notification", true);
        arraylist = new BooleanValue("Hud", "Arraylist", true);
        watermark = new BooleanValue("Hud", "Watermark", true);
        armor = new BooleanValue("Hud", "Armor", true);
        potionEffects = new BooleanValue("Hud", "Potion Effects", true);
    }

    public Hud() {
        super("Hud", Category.category5, false, new SubModule[0]);
        Hud a;
    }
}

