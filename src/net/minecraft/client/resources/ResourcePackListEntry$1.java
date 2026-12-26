/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.util.List;
import net.minecraft.client.gui.GuiYesNoCallback;
import net.minecraft.client.resources.ResourcePackListEntry;

public class ResourcePackListEntry$1
implements GuiYesNoCallback {
    public final ResourcePackListEntry field_183004_a;

    /*
     * WARNING - void declaration
     */
    @Override
    public void confirmClicked(boolean bl, int n) {
        void a;
        ResourcePackListEntry$1 a2;
        ResourcePackListEntry$1 resourcePackListEntry$1 = a2;
        List a3 = this.field_183004_a.resourcePacksGUI.getListContaining(resourcePackListEntry$1.field_183004_a);
        resourcePackListEntry$1.field_183004_a.mc.displayGuiScreen(a2.field_183004_a.resourcePacksGUI);
        if (a != false) {
            a3.remove(a2.field_183004_a);
            a2.field_183004_a.resourcePacksGUI.getSelectedResourcePacks().add(0, a2.field_183004_a);
        }
    }

    public ResourcePackListEntry$1(ResourcePackListEntry a) {
        ResourcePackListEntry$1 a2;
        a2.field_183004_a = a;
    }
}

