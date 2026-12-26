/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.resources.ResourcePackListEntry;
import net.minecraft.client.resources.ResourcePackRepository$Entry;

public class ResourcePackListEntryFound
extends ResourcePackListEntry {
    private final ResourcePackRepository$Entry field_148319_c;

    @Override
    public void func_148313_c() {
        ResourcePackListEntryFound a;
        ResourcePackListEntryFound resourcePackListEntryFound = a;
        resourcePackListEntryFound.field_148319_c.bindTexturePackIcon(((Minecraft)((Object)resourcePackListEntryFound.field_148319_c)).getTextureManager());
    }

    @Override
    public String func_148311_a() {
        ResourcePackListEntryFound a;
        return a.field_148319_c.toString();
    }

    public ResourcePackRepository$Entry func_148318_i() {
        ResourcePackListEntryFound a;
        return a.field_148319_c;
    }

    @Override
    public String func_148312_b() {
        ResourcePackListEntryFound a;
        return a.field_148319_c.getTexturePackDescription();
    }

    @Override
    public int func_183019_a() {
        ResourcePackListEntryFound a;
        return a.field_148319_c.hashCode();
    }

    /*
     * WARNING - void declaration
     */
    public ResourcePackListEntryFound(GuiScreenResourcePacks guiScreenResourcePacks, ResourcePackRepository$Entry resourcePackRepository$Entry) {
        super((GuiScreenResourcePacks)a);
        void a;
        ResourcePackListEntryFound a2;
        a2.field_148319_c = resourcePackRepository$Entry;
    }
}

