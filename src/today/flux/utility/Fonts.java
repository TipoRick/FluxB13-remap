/*
 * Decompiled with CFR 0.152.
 */
package today.flux.utility;

import today.flux.utility.FontRenderer;

public class Fonts {
    public static FontRenderer fontRenderer;
    public static FontRenderer fontRenderer2;
    public static FontRenderer fontRenderer3;
    public static FontRenderer fontRenderer4;
    public static FontRenderer fontRenderer5;

    static {
        fontRenderer2 = new FontRenderer("Arial", 0, 24, 7);
        fontRenderer3 = new FontRenderer("ArialBold", 0, 16, 7);
        fontRenderer = new FontRenderer("Roboto", 0, 16, 7);
        fontRenderer5 = new FontRenderer("Roboto", 0, 14, 7);
        fontRenderer4 = new FontRenderer("Arial", 0, 16);
    }

    public Fonts() {
        Fonts a;
    }
}

