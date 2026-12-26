/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.renderer;

import org.lwjgl.opengl.GL11;

public class GlStateManager$BooleanState {
    private final int capability;
    private boolean currentState;

    public GlStateManager$BooleanState(int n) {
        GlStateManager$BooleanState a;
        GlStateManager$BooleanState glStateManager$BooleanState = a;
        glStateManager$BooleanState.currentState = false;
        glStateManager$BooleanState.capability = n;
    }

    public void setDisabled() {
        GlStateManager$BooleanState a;
        a.setState(false);
    }

    public void setEnabled() {
        GlStateManager$BooleanState a;
        a.setState(true);
    }

    public void setState(boolean a) {
        GlStateManager$BooleanState a2;
        if (a != a2.currentState) {
            a2.currentState = a;
            if (a2.currentState) {
                GL11.glEnable((int)a2.capability);
                return;
            }
            GL11.glDisable((int)a2.capability);
        }
    }
}

