/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.resources;

import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiListExtended$IGuiListEntry;
import net.minecraft.client.gui.GuiScreenResourcePacks;
import net.minecraft.client.gui.GuiYesNo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.ResourcePackListEntry$1;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.ResourceLocation;

public abstract class ResourcePackListEntry
implements GuiListExtended$IGuiListEntry {
    public final GuiScreenResourcePacks resourcePacksGUI;
    private static final IChatComponent field_183020_d;
    private static final ResourceLocation RESOURCE_PACKS_TEXTURE;
    private static final IChatComponent field_183021_e;
    private static final IChatComponent field_183022_f;
    public final Minecraft mc;

    public abstract String func_148311_a();

    public boolean func_148310_d() {
        ResourcePackListEntry a;
        return a.resourcePacksGUI.hasResourcePackEntry(a);
    }

    public abstract void func_148313_c();

    public boolean func_148309_e() {
        ResourcePackListEntry a;
        if (!a.resourcePacksGUI.hasResourcePackEntry(a)) {
            return true;
        }
        return false;
    }

    public boolean func_148308_f() {
        ResourcePackListEntry a;
        List a2 = a.resourcePacksGUI.getListContaining(a);
        int a3 = a2.indexOf(a);
        if (a3 >= 0) {
            if (a3 < a2.size() - 1) {
                if (((ResourcePackListEntry)a2.get(a3 + 1)).func_148314_g()) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract String func_148312_b();

    public boolean func_148314_g() {
        return true;
    }

    static {
        RESOURCE_PACKS_TEXTURE = new ResourceLocation("textures/gui/resource_packs.png");
        field_183022_f = new ChatComponentTranslation("resourcePack.incompatible", new Object[0]);
        field_183021_e = new ChatComponentTranslation("resourcePack.incompatible.old", new Object[0]);
        field_183020_d = new ChatComponentTranslation("resourcePack.incompatible.new", new Object[0]);
    }

    @Override
    public void mouseReleased(int a, int a2, int a3, int a4, int a5, int a6) {
    }

    @Override
    public void setSelected(int a, int a2, int a3) {
    }

    public abstract int func_183019_a();

    /*
     * Unable to fully structure code
     */
    @Override
    public void drawEntry(int a, int a, int a, int a, int a, int a, int a, boolean a) {
        block15: {
            block14: {
                a = a.func_183019_a();
                if (a != 1) {
                    GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                    Gui.drawRect(a - 1, a - 1, a + a - 9, a + a + 1, -8978432);
                }
                v0 = a;
                v1 = a;
                v1.func_148313_c();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                Gui.drawModalRectWithCustomSizedTexture(a, a, 0.0f, 0.0f, 32, 32, 32.0f, 32.0f);
                a = v0.func_148312_b();
                a = v1.func_148311_a();
                if (!v0.mc.gameSettings.flag21 && !a || !a.func_148314_g()) ** GOTO lbl113
                a.mc.getTextureManager().deleteTexture(ResourcePackListEntry.RESOURCE_PACKS_TEXTURE);
                v2 = a;
                Gui.drawRect(v2, a, v2 + 32, a + 32, -1601138544);
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                a = a - a;
                a = a - a;
                if (a < 1) {
                    a = ResourcePackListEntry.field_183022_f.getUnformattedTextForChat();
                    a = ResourcePackListEntry.field_183021_e.getUnformattedTextForChat();
                    v3 = a;
                } else {
                    if (a > 1) {
                        a = ResourcePackListEntry.field_183022_f.getUnformattedTextForChat();
                        a = ResourcePackListEntry.field_183020_d.getUnformattedTextForChat();
                    }
                    v3 = a;
                }
                if (!v3.func_148309_e()) break block14;
                if (a < 32) {
                    Gui.drawModalRectWithCustomSizedTexture(a, a, 0.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                    v4 = a;
                } else {
                    Gui.drawModalRectWithCustomSizedTexture(a, a, 0.0f, 0.0f, 32, 32, 256.0f, 256.0f);
                    v4 = a;
                }
                break block15;
            }
            if (!a.func_148310_d()) ** GOTO lbl75
            if (a < 16) {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 32.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                v5 = a;
            } else {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 32.0f, 0.0f, 32, 32, 256.0f, 256.0f);
lbl75:
                // 2 sources

                v5 = a;
            }
            if (!v5.func_148307_h()) ** GOTO lbl94
            if (a >= 32) ** GOTO lbl-1000
            if (a <= 16) ** GOTO lbl-1000
            if (a < 16) {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 96.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                v6 = a;
            } else lbl-1000:
            // 3 sources

            {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 96.0f, 0.0f, 32, 32, 256.0f, 256.0f);
lbl94:
                // 2 sources

                v6 = a;
            }
            if (!v6.func_148308_f()) ** GOTO lbl113
            if (a >= 32) ** GOTO lbl-1000
            if (a <= 16) ** GOTO lbl-1000
            if (a > 16) {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 64.0f, 32.0f, 32, 32, 256.0f, 256.0f);
                v4 = a;
            } else lbl-1000:
            // 3 sources

            {
                Gui.drawModalRectWithCustomSizedTexture(a, a, 64.0f, 0.0f, 32, 32, 256.0f, 256.0f);
lbl113:
                // 3 sources

                v4 = a;
            }
        }
        a = v4.mc.standardGalacticFontRenderer.getStringWidth(a);
        if (a > 157) {
            a = new StringBuilder().insert(0, a.mc.standardGalacticFontRenderer.wrapFormattedStringToWidth(a, 157 - a.mc.standardGalacticFontRenderer.getStringWidth("..."))).append("...").toString();
        }
        a.mc.standardGalacticFontRenderer.drawStringWithShadow(a, a + 32 + 2, a + 1, 0xFFFFFF);
        a = a.mc.standardGalacticFontRenderer.listFormattedStringToWidth(a, 157);
        var14_15 = false;
        v7 = a;
        while (true) {
            if (v7 >= 2 || a >= a.size()) break;
            a.mc.standardGalacticFontRenderer.drawStringWithShadow((String)a.get((int)(++a)), a + 32 + 2, a + 12 + 10 * a, 0x808080);
            v7 = a;
        }
    }

    @Override
    public boolean mousePressed(int a, int a2, int a3, int a4, int a5, int a6) {
        ResourcePackListEntry a7;
        if (a7.func_148314_g()) {
            if (a5 <= 32) {
                if (a7.func_148309_e()) {
                    ResourcePackListEntry resourcePackListEntry = a7;
                    resourcePackListEntry.resourcePacksGUI.markChanged();
                    int a8 = resourcePackListEntry.func_183019_a();
                    if (a8 != 1) {
                        String a9 = I18n.format("resourcePack.incompatible.confirm.title", new Object[0]);
                        String a10 = I18n.format(new StringBuilder().insert(0, "resourcePack.incompatible.confirm.").append(a8 > 1 ? "new" : "old").toString(), new Object[0]);
                        a7.mc.displayGuiScreen(new GuiYesNo(new ResourcePackListEntry$1(a7), a9, a10, 0));
                    } else {
                        a7.resourcePacksGUI.getListContaining(a7).remove(a7);
                        a7.resourcePacksGUI.getSelectedResourcePacks().add(0, a7);
                    }
                    return true;
                }
                if (a5 < 16 && a7.func_148310_d()) {
                    a7.resourcePacksGUI.getListContaining(a7).remove(a7);
                    ResourcePackListEntry resourcePackListEntry = a7;
                    a7.resourcePacksGUI.getAvailableResourcePacks().add(0, resourcePackListEntry);
                    resourcePackListEntry.resourcePacksGUI.markChanged();
                    return true;
                }
                if (a5 > 16) {
                    if (a6 < 16 && a7.func_148307_h()) {
                        List a8;
                        List list = a8 = a7.resourcePacksGUI.getListContaining(a7);
                        int a11 = list.indexOf(a7);
                        list.remove(a7);
                        ResourcePackListEntry resourcePackListEntry = a7;
                        a8.add(a11 - 1, resourcePackListEntry);
                        resourcePackListEntry.resourcePacksGUI.markChanged();
                        return true;
                    }
                }
                if (a5 > 16) {
                    if (a6 > 16 && a7.func_148308_f()) {
                        List a12;
                        List list = a12 = a7.resourcePacksGUI.getListContaining(a7);
                        int a13 = list.indexOf(a7);
                        list.remove(a7);
                        ResourcePackListEntry resourcePackListEntry = a7;
                        a12.add(a13 + 1, resourcePackListEntry);
                        resourcePackListEntry.resourcePacksGUI.markChanged();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public ResourcePackListEntry(GuiScreenResourcePacks guiScreenResourcePacks) {
        ResourcePackListEntry a;
        a.resourcePacksGUI = guiScreenResourcePacks;
        a.mc = Minecraft.getMinecraft();
    }

    public boolean func_148307_h() {
        ResourcePackListEntry a;
        List a2 = a.resourcePacksGUI.getListContaining(a);
        int a3 = a2.indexOf(a);
        if (a3 > 0) {
            if (((ResourcePackListEntry)a2.get(a3 - 1)).func_148314_g()) {
                return true;
            }
        }
        return false;
    }
}

