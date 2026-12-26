/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui.spectator.categories;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.spectator.ISpectatorMenuObject;
import net.minecraft.client.gui.spectator.SpectatorMenu;
import net.minecraft.client.gui.spectator.categories.TeleportToPlayer;
import net.minecraft.client.gui.spectator.categories.TeleportToTeam;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;

public class TeleportToTeam$TeamSelectionObject
implements ISpectatorMenuObject {
    private final ResourceLocation field_178677_c;
    private final List field_178675_d;
    private final ScorePlayerTeam field_178676_b;
    public final TeleportToTeam field_178678_a;

    /*
     * WARNING - void declaration
     */
    @Override
    public void func_178663_a(float a, int a2) {
        TeleportToTeam$TeamSelectionObject a3;
        int a4 = -1;
        String a5 = FontRenderer.trimStringNewline(a3.field_178676_b.getColorPrefix());
        if (a5.length() >= 2) {
            a4 = Minecraft.getMinecraft().standardGalacticFontRenderer.getColorCode(a5.charAt(1));
        }
        if (a4 >= 0) {
            void a6;
            float a7 = (float)(a4 >> 16 & 0xFF) / 255.0f;
            float a8 = (float)(a4 >> 8 & 0xFF) / 255.0f;
            float f = (float)(a4 & 0xFF) / 255.0f;
            Gui.drawRect(1, 1, 15, 15, MathHelper.func_180183_b(a7 * a, a8 * a, (float)(a6 * a)) | a2 << 24);
        }
        Minecraft.getMinecraft().getTextureManager().deleteTexture(a3.field_178677_c);
        float f = a;
        GlStateManager.color(f, f, f, (float)a2 / 255.0f);
        Gui.drawScaledCustomSizeModalRect(2, 2, 8.0f, 8.0f, 8, 8, 12, 12, 64.0f, 64.0f);
        Gui.drawScaledCustomSizeModalRect(2, 2, 40.0f, 8.0f, 8, 8, 12, 12, 64.0f, 64.0f);
    }

    @Override
    public boolean func_178662_A_() {
        TeleportToTeam$TeamSelectionObject a;
        if (!a.field_178675_d.isEmpty()) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void func_178661_a(SpectatorMenu spectatorMenu) {
        TeleportToTeam$TeamSelectionObject a;
        void a2;
        a2.func_178647_a(new TeleportToPlayer(a.field_178675_d));
    }

    public TeleportToTeam$TeamSelectionObject(TeleportToTeam a, ScorePlayerTeam a2) {
        TeleportToTeam$TeamSelectionObject a3;
        a3.field_178678_a = a;
        a3.field_178676_b = a2;
        a3.field_178675_d = Lists.newArrayList();
        for (String a4 : a3.field_178676_b.getMembershipCollection()) {
            NetworkPlayerInfo a5 = Minecraft.getMinecraft().getNetHandler().getPlayerInfo(a4);
            if (a5 == null) continue;
            a3.field_178675_d.add(a5);
        }
        if (!a3.field_178675_d.isEmpty()) {
            String a6 = ((NetworkPlayerInfo)a3.field_178675_d.get(new Random().nextInt(a3.field_178675_d.size()))).getGameProfile().getName();
            a3.field_178677_c = AbstractClientPlayer.getLocationSkin(a6);
            AbstractClientPlayer.getDownloadImageSkin(a3.field_178677_c, a6);
            return;
        }
        a3.field_178677_c = DefaultPlayerSkin.getDefaultSkinLegacy();
    }

    @Override
    public IChatComponent getSpectatorName() {
        TeleportToTeam$TeamSelectionObject a;
        return new ChatComponentText(a.field_178676_b.getColorSuffix());
    }
}

