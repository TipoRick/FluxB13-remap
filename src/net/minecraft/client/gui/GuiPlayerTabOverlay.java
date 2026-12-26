/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Ordering
 *  com.mojang.authlib.GameProfile
 */
package net.minecraft.client.gui;

import com.google.common.collect.Ordering;
import com.mojang.authlib.GameProfile;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame;
import net.minecraft.client.gui.GuiPlayerTabOverlay$PlayerComparator;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EnumPlayerModelParts;
import net.minecraft.scoreboard.IScoreObjectiveCriteria$EnumRenderType;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.WorldSettings$GameType;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.DrawTextEvent;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.NoRender;

public class GuiPlayerTabOverlay
extends Gui {
    private IChatComponent footer;
    private final GuiIngame guiIngame;
    private boolean isBeingRendered;
    private IChatComponent header;
    private final Minecraft mc;
    private long lastTimeOpened;
    private static final Ordering field_175252_a;

    public void setFooter(IChatComponent a) {
        a.footer = a;
    }

    public void drawPing(int a, int a2, int a3, NetworkPlayerInfo a4) {
        GuiPlayerTabOverlay guiPlayerTabOverlay;
        GuiPlayerTabOverlay a5;
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        a5.mc.getTextureManager().deleteTexture((ResourceLocation)((Object)header));
        int a6 = 0;
        int a7 = 0;
        if (a4.func_178860_m() < 0) {
            a7 = 5;
            guiPlayerTabOverlay = a5;
        } else if (a4.func_178860_m() < 150) {
            a7 = 0;
            guiPlayerTabOverlay = a5;
        } else if (a4.func_178860_m() < 300) {
            a7 = 1;
            guiPlayerTabOverlay = a5;
        } else if (a4.func_178860_m() < 600) {
            a7 = 2;
            guiPlayerTabOverlay = a5;
        } else if (a4.func_178860_m() < 1000) {
            a7 = 3;
            guiPlayerTabOverlay = a5;
        } else {
            a7 = 4;
            guiPlayerTabOverlay = a5;
        }
        guiPlayerTabOverlay.lastTimeOpened += 100.0f;
        GuiPlayerTabOverlay guiPlayerTabOverlay2 = a5;
        guiPlayerTabOverlay2.method2949(a2 + a - 11, a3, 0 + a6 * 10, 176 + a7 * 8, 10, 8);
        guiPlayerTabOverlay2.lastTimeOpened -= 100.0f;
    }

    public static void func_181030_a() {
        field_175252_a = Ordering.from((Comparator)new GuiPlayerTabOverlay$PlayerComparator(null));
    }

    /*
     * WARNING - void declaration
     */
    public GuiPlayerTabOverlay(Minecraft minecraft, GuiIngame guiIngame) {
        void a;
        GuiPlayerTabOverlay a2;
        GuiPlayerTabOverlay guiPlayerTabOverlay = a2;
        guiPlayerTabOverlay.mc = a;
        guiPlayerTabOverlay.guiIngame = guiIngame;
    }

    public String getPlayerName(NetworkPlayerInfo a) {
        if (a.getDisplayName() != null) {
            return a.getDisplayName().getUnformattedTextForChat();
        }
        return ScorePlayerTeam.formatPlayerName(a.getPlayerTeam(), a.getGameProfile().getName());
    }

    public void updatePlayerList(boolean a) {
        GuiPlayerTabOverlay a2;
        if (a && !a2.isBeingRendered) {
            a2.lastTimeOpened = Minecraft.getSystemTime();
        }
        a2.isBeingRendered = a;
    }

    public void setHeader(IChatComponent a) {
        a.header = a;
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private void drawScoreboardValues(ScoreObjective scoreObjective, int n, String string, int n2, int n3, NetworkPlayerInfo networkPlayerInfo) {
        void a;
        int n4;
        int a2;
        float a3;
        void a4;
        boolean a5;
        int a6;
        int a7;
        void a8;
        GuiPlayerTabOverlay a9;
        int a10;
        block16: {
            String a11;
            void a12;
            void a13;
            void a14;
            void v0 = a14;
            a10 = scoreObjective.getScoreboard().getValueFromObjective((String)a13, (ScoreObjective)v0).getScorePoints();
            if (v0.getRenderType() == IScoreObjectiveCriteria$EnumRenderType.INTEGER) {
                float f;
                GuiPlayerTabOverlay guiPlayerTabOverlay = a9;
                guiPlayerTabOverlay.mc.getTextureManager().deleteTexture((ResourceLocation)((Object)header));
                if (guiPlayerTabOverlay.lastTimeOpened == a8.func_178858_o()) {
                    if (a10 < a8.func_178835_l()) {
                        void v2 = a8;
                        v2.func_178846_a(Minecraft.getSystemTime());
                        v2.func_178844_b(a9.guiIngame.getUpdateCounter() + 20);
                    } else if (a10 > a8.func_178835_l()) {
                        void v3 = a8;
                        v3.func_178846_a(Minecraft.getSystemTime());
                        v3.func_178844_b(a9.guiIngame.getUpdateCounter() + 10);
                    }
                }
                if (Minecraft.getSystemTime() - a8.func_178855_p() > 1000L || a9.lastTimeOpened != a8.func_178858_o()) {
                    void v4 = a8;
                    v4.func_178836_b(a10);
                    v4.setResponseTime(a10);
                    a8.func_178846_a(Minecraft.getSystemTime());
                }
                void v5 = a8;
                int n5 = a10;
                a8.func_178843_c(a9.lastTimeOpened);
                v5.func_178836_b(n5);
                a7 = MathHelper.ceiling_float_int((float)Math.max(n5, a8.getResponseTime()) / 2.0f);
                a6 = Math.max(MathHelper.ceiling_float_int(a10 / 2), Math.max(MathHelper.ceiling_float_int(a8.getResponseTime() / 2), 10));
                a5 = v5.func_178847_n() > (long)a9.guiIngame.getUpdateCounter() && (a8.func_178847_n() - (long)a9.guiIngame.getUpdateCounter()) / 3L % 2L == 1L;
                if (a7 <= 0) return;
                a3 = Math.min((float)(a12 - a4 - 4) / (float)a6, 9.0f);
                if (f > 3.0f) {
                    n4 = a2 = a7;
                    break block16;
                } else {
                    float a15 = MathHelper.clamp_float((float)a10 / 20.0f, 0.0f, 1.0f);
                    int a16 = (int)((1.0f - a15) * 255.0f) << 16 | (int)(a15 * 255.0f) << 8;
                    String a17 = new StringBuilder().insert(0, "").append((float)a10 / 2.0f).toString();
                    if (a12 - a9.mc.standardGalacticFontRenderer.getStringWidth(new StringBuilder().insert(0, a17).append("hp").toString()) >= a4) {
                        a17 = new StringBuilder().insert(0, a17).append("hp").toString();
                    }
                    String string2 = a17;
                    a9.mc.standardGalacticFontRenderer.drawStringWithShadow(string2, (float)((a12 + a4) / 2 - a9.mc.standardGalacticFontRenderer.getStringWidth(string2) / 2), (float)a, a16);
                    return;
                }
            }
            String string3 = a11 = (Object)((Object)EnumChatFormatting.DARK_GRAY) + "" + a10;
            a9.mc.standardGalacticFontRenderer.drawStringWithShadow(string3, (float)(a12 - a9.mc.standardGalacticFontRenderer.getStringWidth(string3)), (float)a, 0xFFFFFF);
            return;
        }
        while (n4 < a6) {
            float f = (float)a4 + (float)a2 * a3;
            a9.drawTexturedModalRect(f, (float)a, a5 ? 25 : 16, 0, 9, 9);
            n4 = ++a2;
        }
        int n6 = a2 = 0;
        while (n6 < a7) {
            a9.drawTexturedModalRect((float)a4 + (float)a2 * a3, (float)a, a5 ? 25 : 16, 0, 9, 9);
            if (a5) {
                if (a2 * 2 + 1 < a8.getResponseTime()) {
                    a9.drawTexturedModalRect((float)a4 + (float)a2 * a3, (float)a, 70, 0, 9, 9);
                }
                if (a2 * 2 + 1 == a8.getResponseTime()) {
                    a9.drawTexturedModalRect((float)a4 + (float)a2 * a3, (float)a, 79, 0, 9, 9);
                }
            }
            if (a2 * 2 + 1 < a10) {
                a9.drawTexturedModalRect((float)a4 + (float)a2 * a3, (float)a, a2 >= 10 ? 160 : 52, 0, 9, 9);
            }
            if (a2 * 2 + 1 == a10) {
                a9.drawTexturedModalRect((float)a4 + (float)a2 * a3, (float)a, a2 >= 10 ? 169 : 61, 0, 9, 9);
            }
            n6 = ++a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderPlayerlist(int a, Scoreboard a2, ScoreObjective a3) {
        int a4;
        int a5;
        String a6;
        Iterator iterator;
        int n;
        int n2;
        int a7;
        int n3;
        int a8;
        int a9;
        GuiPlayerTabOverlay a10;
        if (Class2798.noRender.isEnabled() && NoRender.tablist.getValue().booleanValue()) {
            return;
        }
        NetHandlerPlayClient a11 = a10.mc.thePlayer.sendQueue;
        List a12 = field_175252_a.sortedCopy((Iterable)a11.getPlayerInfoMap());
        int a13 = 0;
        int a14 = 0;
        for (NetworkPlayerInfo networkPlayerInfo : a12) {
            void a15;
            a9 = a10.mc.standardGalacticFontRenderer.getStringWidth(a10.getPlayerName((NetworkPlayerInfo)a15));
            a13 = Math.max(a13, a9);
            if (a3 == null || a3.getRenderType() == IScoreObjectiveCriteria$EnumRenderType.INTEGER) continue;
            a9 = a10.mc.standardGalacticFontRenderer.getStringWidth(new StringBuilder().insert(0, " ").append(a2.getValueFromObjective(a15.getGameProfile().getName(), a3).getScorePoints()).toString());
            a14 = Math.max(a14, a9);
        }
        a12 = a12.subList(0, Math.min(a12.size(), 80));
        int a16 = a8 = a12.size();
        a9 = 1;
        int n4 = a16;
        while (true) {
            if (n4 <= 20) break;
            n4 = (a8 + ++a9 - 1) / a9;
        }
        boolean a17 = a10.mc.isCallingFromMinecraftThread() || a10.mc.getNetHandler().getNetworkManager().isChannelOpen();
        if (a3 != null) {
            if (a3.getRenderType() == IScoreObjectiveCriteria$EnumRenderType.INTEGER) {
                int n5 = 90;
                n3 = a9;
            } else {
                a7 = a14;
                n3 = a9;
            }
        } else {
            a7 = 0;
            n3 = a9;
        }
        if (a17) {
            n2 = 9;
            n = a13;
        } else {
            n2 = 0;
            n = a13;
        }
        int a18 = Math.min(n3 * (n2 + n + a7 + 13), a - 50) / a9;
        int a19 = a / 2 - (a18 * a9 + (a9 - 1) * 5) / 2;
        int a20 = 10;
        int a21 = a18 * a9 + (a9 - 1) * 5;
        List a22 = null;
        List a23 = null;
        if (a10.header != null) {
            a22 = a10.mc.standardGalacticFontRenderer.listFormattedStringToWidth(a10.header.getUnformattedTextForChat(), a - 50);
            Iterator iterator2 = iterator = a22.iterator();
            while (iterator2.hasNext()) {
                a6 = (String)iterator.next();
                a21 = Math.max(a21, a10.mc.standardGalacticFontRenderer.getStringWidth(a6));
                iterator2 = iterator;
            }
        }
        if (a10.footer != null) {
            a23 = a10.mc.standardGalacticFontRenderer.listFormattedStringToWidth(a10.footer.getUnformattedTextForChat(), a - 50);
            iterator = a23.iterator();
            Iterator iterator3 = iterator;
            while (iterator3.hasNext()) {
                a6 = (String)iterator.next();
                a21 = Math.max(a21, a10.mc.standardGalacticFontRenderer.getStringWidth(a6));
                iterator3 = iterator;
            }
        }
        if (a22 != null) {
            GuiPlayerTabOverlay.drawRect(a / 2 - a21 / 2 - 1, a20 - 1, a / 2 + a21 / 2 + 1, a20 + a22.size() * a10.mc.standardGalacticFontRenderer.FONT_HEIGHT, Integer.MIN_VALUE);
            iterator = a22.iterator();
            Iterator iterator4 = iterator;
            while (iterator4.hasNext()) {
                a6 = (String)iterator.next();
                iterator4 = iterator;
                GuiPlayerTabOverlay guiPlayerTabOverlay = a10;
                a5 = guiPlayerTabOverlay.mc.standardGalacticFontRenderer.getStringWidth(a6);
                guiPlayerTabOverlay.mc.standardGalacticFontRenderer.drawStringWithShadow(a6, a / 2 - a5 / 2, a20, -1);
                a20 += a10.mc.standardGalacticFontRenderer.FONT_HEIGHT;
            }
            ++a20;
        }
        GuiPlayerTabOverlay.drawRect(a / 2 - a21 / 2 - 1, a20 - 1, a / 2 + a21 / 2 + 1, a20 + a16 * 9, Integer.MIN_VALUE);
        int n6 = a4 = 0;
        while (n6 < a8) {
            int a24 = a4 / a16;
            a5 = a4 % a16;
            int a25 = a19 + a24 * a18 + a24 * 5;
            int a26 = a20 + a5 * 9;
            int n7 = a25;
            GuiPlayerTabOverlay.drawRect(n7, a26, n7 + a18, a26 + 8, 0x20FFFFFF);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.disableTexture2D();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            if (a4 < a12.size()) {
                ScoreObjective scoreObjective;
                int a27;
                void a28;
                NetworkPlayerInfo a29 = (NetworkPlayerInfo)a12.get(a4);
                String a30 = a10.getPlayerName(a29);
                DrawTextEvent a31 = new DrawTextEvent(a30);
                SafeRepresenter$RepresentEnum.method238(a31);
                a30 = a31.text;
                GameProfile gameProfile = a29.getGameProfile();
                if (a17) {
                    EntityPlayer a32 = a10.mc.theWorld.getPlayerEntityByUUID(a28.getId());
                    boolean bl = a32 != null && a32.isWearing(EnumPlayerModelParts.CAPE) && (a28.getName().equals("Dinnerbone") || a28.getName().equals("Grumm"));
                    a10.mc.getTextureManager().deleteTexture(a29.getLocationCape());
                    int a33 = 8 + (a27 != 0 ? 8 : 0);
                    int a34 = 8 * (a27 != 0 ? -1 : 1);
                    Gui.drawScaledCustomSizeModalRect(a25, a26, 8.0f, a33, 8, a34, 8, 8, 64.0f, 64.0f);
                    if (a32 != null && a32.isWearing(EnumPlayerModelParts.RIGHT_SLEEVE)) {
                        int a35 = 8 + (a27 != 0 ? 8 : 0);
                        int a36 = 8 * (a27 != 0 ? -1 : 1);
                        Gui.drawScaledCustomSizeModalRect(a25, a26, 40.0f, a35, 8, a36, 8, 8, 64.0f, 64.0f);
                    }
                    a25 += 9;
                }
                if (a29.getGameType() == WorldSettings$GameType.SPECTATOR) {
                    a30 = (Object)((Object)EnumChatFormatting.YELLOW) + a30;
                    scoreObjective = a3;
                    a10.mc.standardGalacticFontRenderer.drawStringWithShadow(a30, a25, a26, -1862270977);
                } else {
                    a10.mc.standardGalacticFontRenderer.drawStringWithShadow(a30, a25, a26, -1);
                    scoreObjective = a3;
                }
                if (scoreObjective != null && a29.getGameType() != WorldSettings$GameType.SPECTATOR) {
                    int a37 = a25 + a13 + 1;
                    a27 = a37 + a7;
                    if (a27 - a37 > 5) {
                        a10.drawScoreboardValues(a3, a26, a28.getName(), a37, a27, a29);
                    }
                }
                a10.drawPing(a18, a25 - (a17 ? 9 : 0), a26, a29);
            }
            n6 = ++a4;
        }
        if (a23 != null) {
            Iterator iterator5;
            a20 = a20 + a16 * 9 + 1;
            GuiPlayerTabOverlay.drawRect(a / 2 - a21 / 2 - 1, a20 - 1, a / 2 + a21 / 2 + 1, a20 + a23.size() * a10.mc.standardGalacticFontRenderer.FONT_HEIGHT, Integer.MIN_VALUE);
            Iterator iterator6 = iterator5 = a23.iterator();
            while (iterator6.hasNext()) {
                String a24 = (String)iterator5.next();
                iterator6 = iterator5;
                GuiPlayerTabOverlay guiPlayerTabOverlay = a10;
                a5 = guiPlayerTabOverlay.mc.standardGalacticFontRenderer.getStringWidth(a24);
                guiPlayerTabOverlay.mc.standardGalacticFontRenderer.drawStringWithShadow(a24, a / 2 - a5 / 2, a20, -1);
                a20 += a10.mc.standardGalacticFontRenderer.FONT_HEIGHT;
            }
        }
    }
}

