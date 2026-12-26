/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.client.renderer;

import java.util.Collection;
import java.util.Iterator;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.I18n;
import net.minecraft.inventory.Container;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;

public abstract class InventoryEffectRenderer
extends GuiContainer {
    private boolean hasActivePotionEffects;

    @Override
    public void initGui() {
        InventoryEffectRenderer a;
        InventoryEffectRenderer inventoryEffectRenderer = a;
        super.initGui();
        inventoryEffectRenderer.updateActivePotionEffects();
    }

    public InventoryEffectRenderer(Container a) {
        super(a);
        InventoryEffectRenderer a2;
    }

    public void updateActivePotionEffects() {
        InventoryEffectRenderer a;
        if (!a.lastClickSlot.thePlayer.getActivePotionEffects().isEmpty()) {
            InventoryEffectRenderer inventoryEffectRenderer = a;
            InventoryEffectRenderer inventoryEffectRenderer2 = a;
            inventoryEffectRenderer.guiTop = 160 + (inventoryEffectRenderer2.ignoreMouseUp - inventoryEffectRenderer2.touchUpY - 200) / 2;
            inventoryEffectRenderer.hasActivePotionEffects = true;
            return;
        }
        a.guiTop = (a.ignoreMouseUp - a.touchUpY) / 2;
        a.hasActivePotionEffects = false;
    }

    @Override
    public void drawScreen(int a, int a2, float a3) {
        InventoryEffectRenderer a4;
        InventoryEffectRenderer inventoryEffectRenderer = a4;
        super.drawScreen(a, a2, a3);
        if (inventoryEffectRenderer.hasActivePotionEffects) {
            a4.drawActivePotionEffects();
        }
    }

    private void drawActivePotionEffects() {
        InventoryEffectRenderer a;
        InventoryEffectRenderer inventoryEffectRenderer = a;
        int a2 = inventoryEffectRenderer.guiTop - 124;
        int a3 = inventoryEffectRenderer.xSize;
        int a4 = 166;
        Collection a5 = inventoryEffectRenderer.lastClickSlot.thePlayer.getActivePotionEffects();
        if (!a5.isEmpty()) {
            Iterator iterator;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableAlpha();
            int a6 = 33;
            if (a5.size() > 5) {
                a6 = 132 / (a5.size() - 1);
            }
            Iterator iterator2 = iterator = a.lastClickSlot.thePlayer.getActivePotionEffects().iterator();
            while (iterator2.hasNext()) {
                InventoryEffectRenderer inventoryEffectRenderer2;
                PotionEffect a7 = (PotionEffect)iterator.next();
                Potion a8 = Potion.potionTypes[a7.getDuration()];
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                InventoryEffectRenderer inventoryEffectRenderer3 = a;
                inventoryEffectRenderer3.lastClickSlot.getTextureManager().deleteTexture(inventoryBackground);
                inventoryEffectRenderer3.method2949(a2, a3, 0, 166, 140, 32);
                if (a8.hasStatusIcon()) {
                    int a9 = a8.getStatusIconIndex();
                    a.method2949(a2 + 6, a3 + 7, 0 + a9 % 8 * 18, 198 + a9 / 8 * 18, 18, 18);
                }
                String a10 = I18n.format(a8.getName(), new Object[0]);
                if (a7.getAmplifier() == 1) {
                    a10 = new StringBuilder().insert(0, a10).append(" ").append(I18n.format("enchantment.level.2", new Object[0])).toString();
                    inventoryEffectRenderer2 = a;
                } else if (a7.getAmplifier() == 2) {
                    a10 = new StringBuilder().insert(0, a10).append(" ").append(I18n.format("enchantment.level.3", new Object[0])).toString();
                    inventoryEffectRenderer2 = a;
                } else {
                    if (a7.getAmplifier() == 3) {
                        a10 = new StringBuilder().insert(0, a10).append(" ").append(I18n.format("enchantment.level.4", new Object[0])).toString();
                    }
                    inventoryEffectRenderer2 = a;
                }
                inventoryEffectRenderer2.guiLeft.drawStringWithShadow(a10, a2 + 10 + 18, a3 + 6, 0xFFFFFF);
                String a11 = Potion.getDurationString(a7);
                a.guiLeft.drawStringWithShadow(a11, a2 + 10 + 18, a3 + 6 + 10, 0x7F7F7F);
                a3 += a6;
                iterator2 = iterator;
            }
        }
    }
}

