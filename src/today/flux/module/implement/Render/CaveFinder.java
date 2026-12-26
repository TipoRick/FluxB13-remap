/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package today.flux.module.implement.Render;

import org.lwjgl.opengl.GL11;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class CaveFinder
extends Module {
    public CaveFinder() {
        super("CaveFinder", Category.category5, false, new SubModule[0]);
        CaveFinder a;
    }

    public void method1310() {
        GL11.glDepthRange((double)0.0, (double)1.0);
    }

    public void method1311() {
        GL11.glDepthRange((double)1.0, (double)0.0);
    }
}

