/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenWorking;
import net.minecraft.client.resources.ResourcePackRepository;

public class ResourcePackRepository$2
implements Runnable {
    public final GuiScreenWorking field_177323_b;
    public final Minecraft field_177324_a;
    public final ResourcePackRepository field_148523_a;

    @Override
    public void run() {
        ResourcePackRepository$2 a;
        ResourcePackRepository$2 resourcePackRepository$2 = a;
        resourcePackRepository$2.field_177324_a.displayGuiScreen(resourcePackRepository$2.field_177323_b);
    }

    /*
     * WARNING - void declaration
     */
    public ResourcePackRepository$2(ResourcePackRepository resourcePackRepository, Minecraft minecraft, GuiScreenWorking guiScreenWorking) {
        ResourcePackRepository$2 a;
        void a2;
        a.field_148523_a = a2;
        a.field_177324_a = minecraft;
        a.field_177323_b = guiScreenWorking;
    }
}

