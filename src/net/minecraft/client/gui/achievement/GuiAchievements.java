/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.achievement;

import java.io.IOException;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.IProgressMeter;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.network.play.client.C16PacketClientStatus;
import net.minecraft.network.play.client.C16PacketClientStatus$EnumState;
import net.minecraft.stats.Achievement;
import net.minecraft.stats.AchievementList;
import net.minecraft.stats.StatFileWriter;
import net.minecraft.util.ChatComponentTranslation;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;

public class GuiAchievements
extends GuiScreen
implements IProgressMeter {
    public double field_146569_s;
    public int field_146572_y;
    public double field_146568_t;
    public float field_146570_r;
    private static final int field_146571_z;
    private static final int field_146559_A;
    public int field_146560_B;
    public int field_146555_f;
    public GuiScreen parentScreen;
    private boolean loadingAchievements;
    private static final ResourceLocation ACHIEVEMENT_BACKGROUND;
    public double field_146567_u;
    public double field_146566_v;
    private StatFileWriter statFileWriter;
    private static final int field_146557_g;
    public double field_146565_w;
    private static final int field_146563_h;
    public double field_146573_x;
    private int field_146564_i;
    public int field_146554_D;

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void drawScreen(int var1_1, int var2_2, float var3_3) {
        block53: {
            block54: {
                v0 = a;
                a = MathHelper.floor_double(this.field_146567_u + (v0.field_146565_w - a.field_146567_u) * (double)a);
                a = MathHelper.floor_double(v0.field_146568_t + (a.field_146569_s - a.field_146568_t) * (double)a);
                if (a < GuiAchievements.field_146559_A) {
                    a = GuiAchievements.field_146559_A;
                }
                if (a < GuiAchievements.field_146563_h) {
                    a = GuiAchievements.field_146563_h;
                }
                if (a >= GuiAchievements.field_146571_z) {
                    a = GuiAchievements.field_146571_z - 1;
                }
                if (a >= GuiAchievements.field_146557_g) {
                    a = GuiAchievements.field_146557_g - 1;
                }
                v1 = a;
                a = (a.ACHIEVEMENT_BACKGROUND - v1.field_146572_y) / 2;
                a = (v1.parentScreen - a.field_146560_B) / 2;
                a = a + 16;
                a = a + 17;
                a.field_146564_i = (int)0.0f;
                GlStateManager.bindTexture(518);
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate((float)a, (float)a, -200.0f);
                GlStateManager.scale(1.0f / a.field_146570_r, 1.0f / a.field_146570_r, 0.0f);
                GlStateManager.disableNormalize();
                GlStateManager.disableAlpha();
                GlStateManager.enableAlpha();
                GlStateManager.disableColorLogic();
                a = a + 288 >> 4;
                a = a + 288 >> 4;
                a = (a + 288) % 16;
                a = (a + 288) % 16;
                a = 4;
                a = 8;
                a = 10;
                a = 22;
                a = 37;
                a = new Random();
                a = 16.0f / a.field_146570_r;
                a = 16.0f / a.field_146570_r;
                v2 = a = 0;
                while ((float)v2 * a - (float)a < 155.0f) {
                    a = 0.6f - (float)(a + a) / 25.0f * 0.3f;
                    GlStateManager.color(a, a, a, 1.0f);
                    v3 = a = 0;
                    while ((float)v3 * a - (float)a < 224.0f) {
                        block42: {
                            block46: {
                                block40: {
                                    block45: {
                                        block44: {
                                            block43: {
                                                block41: {
                                                    v4 = a;
                                                    v4.setSeed(a.field_146557_g.getSession().getPlayerID().hashCode() + a + a + (a + a) * 16);
                                                    a = v4.nextInt(1 + a + a) + (a + a) / 2;
                                                    a = a.func_175371_a(Blocks.sand);
                                                    if (a > 37) break block40;
                                                    if (a + a == 35) break block40;
                                                    if (a != 22) break block41;
                                                    if (a.nextInt(2) == 0) {
                                                        v5 = a;
                                                        v6 = v5;
                                                        a = v5.func_175371_a(Blocks.iron_bars);
                                                    } else {
                                                        v7 = a;
                                                        v6 = v7;
                                                        a = v7.func_175371_a(Blocks.hay_block);
                                                    }
                                                    break block42;
                                                }
                                                if (a != 10) break block43;
                                                v8 = a;
                                                v6 = v8;
                                                a = v8.func_175371_a(Blocks.nether_brick_stairs);
                                                break block42;
                                            }
                                            if (a != 8) break block44;
                                            v9 = a;
                                            v6 = v9;
                                            a = v9.func_175371_a(Blocks.waterlily);
                                            break block42;
                                        }
                                        if (a <= 4) break block45;
                                        v10 = a;
                                        v6 = v10;
                                        a = v10.func_175371_a(Blocks.torch);
                                        break block42;
                                    }
                                    if (a <= 0) break block46;
                                    v11 = a;
                                    v6 = v11;
                                    a = v11.func_175371_a(Blocks.hardened_clay);
                                    break block42;
                                }
                                a = Blocks.wooden_button;
                                a = a.func_175371_a(a);
                            }
                            v6 = a;
                        }
                        v6.field_146557_g.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
                        v12 = a * 16 - a;
                        a.drawTexturedModalRect(v12, a * 16 - a, a, 16, 16);
                        v3 = ++a;
                    }
                    v2 = ++a;
                }
                GlStateManager.disableLighting();
                GlStateManager.bindTexture(515);
                a.field_146557_g.getTextureManager().deleteTexture(GuiAchievements.ACHIEVEMENT_BACKGROUND);
                v13 = a = 0;
                while (v13 < AchievementList.achievementList.size()) {
                    a = (Achievement)AchievementList.achievementList.get(a);
                    if (a.parentAchievement != null) {
                        v14 = a;
                        a = v14.displayColumn * 24 - a + 11;
                        a = v14.displayRow * 24 - a + 11;
                        a = v14.parentAchievement.displayColumn * 24 - a + 11;
                        a = v14.parentAchievement.displayRow * 24 - a + 11;
                        v15 = a;
                        a = (int)v15.statFileWriter.hasAchievementUnlocked(a);
                        a = v15.statFileWriter.canUnlockAchievement(a);
                        a = v15.statFileWriter.func_150874_c(a);
                        if (a <= 4) {
                            a = -16777216;
                            if (a != 0) {
                                a = -6250336;
                                v16 = a;
                            } else {
                                if (a != 0) {
                                    a = -16711936;
                                }
                                v16 = a;
                            }
                            v16.drawHorizontalLine(a, a, a, a);
                            a.drawVerticalLine(a, a, a, a);
                            if (a > a) {
                                a.method2949(a - 11 - 7, a - 5, 114, 234, 7, 11);
                            } else if (a < a) {
                                a.method2949(a + 11, a - 5, 107, 234, 7, 11);
                            } else if (a > a) {
                                a.method2949(a - 5, a - 11 - 7, 96, 234, 11, 7);
                            } else if (a < a) {
                                a.method2949(a - 5, a + 11, 96, 241, 11, 7);
                            }
                        }
                    }
                    v13 = ++a;
                }
                a = null;
                a = (float)(a - a) * a.field_146570_r;
                a = (float)(a - a) * a.field_146570_r;
                RenderHelper.disableStandardItemLighting();
                GlStateManager.disableAlpha();
                GlStateManager.enableAlpha();
                GlStateManager.disableColorLogic();
                v17 = a = 0;
                while (v17 < AchievementList.achievementList.size()) {
                    block47: {
                        block49: {
                            block52: {
                                block51: {
                                    block50: {
                                        block48: {
                                            a = (Achievement)AchievementList.achievementList.get(a);
                                            a = a.displayColumn * 24 - a;
                                            a = a.displayRow * 24 - a;
                                            if (a < -24) break block47;
                                            if (a < -24 || !((float)a <= 224.0f * a.field_146570_r) || !((float)a <= 155.0f * a.field_146570_r)) break block47;
                                            v18 = a;
                                            a = v18.statFileWriter.func_150874_c(a);
                                            if (!v18.statFileWriter.hasAchievementUnlocked(a)) break block48;
                                            a = 0.75f;
                                            GlStateManager.color(0.75f, 0.75f, 0.75f, 1.0f);
                                            v19 = a;
                                            break block49;
                                        }
                                        if (!a.statFileWriter.canUnlockAchievement(a)) break block50;
                                        a = 1.0f;
                                        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                                        v19 = a;
                                        break block49;
                                    }
                                    if (a >= 3) break block51;
                                    a = 0.3f;
                                    GlStateManager.color(0.3f, 0.3f, 0.3f, 1.0f);
                                    v19 = a;
                                    break block49;
                                }
                                if (a != 3) break block52;
                                a = 0.2f;
                                GlStateManager.color(0.2f, 0.2f, 0.2f, 1.0f);
                                v19 = a;
                                break block49;
                            }
                            if (a != 4) break block47;
                            a = 0.1f;
                            GlStateManager.color(0.1f, 0.1f, 0.1f, 1.0f);
                            v19 = a;
                        }
                        v19.field_146557_g.getTextureManager().deleteTexture(GuiAchievements.ACHIEVEMENT_BACKGROUND);
                        v20 = a;
                        if (a.isAchievement()) {
                            v20.method2949(a - 2, a - 2, 26, 202, 26, 26);
                            v21 = a;
                        } else {
                            v20.method2949(a - 2, a - 2, 0, 202, 26, 26);
                            v21 = a;
                        }
                        if (!v21.statFileWriter.canUnlockAchievement(a)) {
                            a = 0.1f;
                            GlStateManager.color(0.1f, 0.1f, 0.1f, 1.0f);
                            a.field_146573_x.func_175039_a(false);
                        }
                        GlStateManager.enableColorLogic();
                        GlStateManager.disableFog();
                        v22 = a;
                        v22.field_146573_x.renderItemIntoGUI(a.theItemStack, a + 3, a + 3);
                        GlStateManager.blendFunc(770, 771);
                        GlStateManager.disableAlpha();
                        if (!v22.statFileWriter.canUnlockAchievement(a)) {
                            a.field_146573_x.func_175039_a(true);
                        }
                        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                        if (a >= (float)a) {
                            if (a <= (float)(a + 22) && a >= (float)a) {
                                if (a <= (float)(a + 22)) {
                                    a = a;
                                }
                            }
                        }
                    }
                    v17 = ++a;
                }
                GlStateManager.enableColorMaterial();
                GlStateManager.enableFog();
                GlStateManager.pushMatrix();
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                v23 = a;
                v23.field_146557_g.getTextureManager().deleteTexture(GuiAchievements.ACHIEVEMENT_BACKGROUND);
                v24 = a;
                v23.method2949((int)a, (int)a, 0, 0, v24.field_146572_y, v24.field_146560_B);
                a.field_146564_i = (int)0.0f;
                GlStateManager.bindTexture(515);
                GlStateManager.enableColorMaterial();
                GlStateManager.disableNormalize();
                super.drawScreen((int)a, (int)a, (float)a);
                if (a == null) break block53;
                v25 = a;
                a = v25.getStatName().getFormattedText();
                a = v25.getDescription();
                a = a + 12;
                a = a - 4;
                v26 = a;
                a = v26.statFileWriter.func_150874_c(a);
                if (!v26.statFileWriter.canUnlockAchievement(a)) break block54;
                v27 = a;
                a = Math.max(v27.field_146570_r.getStringWidth(a), 120);
                a = v27.field_146570_r.sizeStringToWidth(a, a);
                if (v27.statFileWriter.hasAchievementUnlocked(a)) {
                    a += 12;
                }
                v28 = a;
                v28.drawTexturedModalRect((int)(a - 3), a - 3, (int)(a + a + 3), a + a + 3 + 12, -1073741824, -1073741824);
                v28.field_146570_r.drawSplitString(a, (int)a, a + 12, a, -6250336);
                if (v28.statFileWriter.hasAchievementUnlocked(a)) {
                    a.field_146570_r.drawStringWithShadow(I18n.format("achievement.taken", new Object[0]), (float)a, a + a + 4, -7302913);
                }
                ** GOTO lbl521
            }
            if (a == 3) {
                a = I18n.format("achievement.unknown", new Object[0]);
                a = Math.max(a.field_146570_r.getStringWidth(a), 120);
                v29 = new Object[1];
                v29[0] = a.parentAchievement.getStatName();
                a = new ChatComponentTranslation("achievement.requires", v29).getFormattedText();
                v30 = a;
                v31 = a;
                a = v31.field_146570_r.sizeStringToWidth(a, a);
                v31.drawTexturedModalRect((int)(a - 3), a - 3, (int)(a + a + 3), a + a + 12 + 3, -1073741824, -1073741824);
                v31.field_146570_r.drawSplitString(a, (int)a, a + 12, a, -9416624);
            } else if (a < 3) {
                a = Math.max(a.field_146570_r.getStringWidth(a), 120);
                v32 = new Object[1];
                v32[0] = a.parentAchievement.getStatName();
                a = new ChatComponentTranslation("achievement.requires", v32).getFormattedText();
                v30 = a;
                v33 = a;
                a = v33.field_146570_r.sizeStringToWidth(a, a);
                v33.drawTexturedModalRect((int)(a - 3), a - 3, (int)(a + a + 3), a + a + 12 + 3, -1073741824, -1073741824);
                v33.field_146570_r.drawSplitString(a, (int)a, a + 12, a, -9416624);
            } else {
                a = null;
lbl521:
                // 2 sources

                v30 = a;
            }
            if (v30 != null) {
                a.field_146570_r.drawStringWithShadow(a, (float)a, a, a.statFileWriter.canUnlockAchievement(a) ? (a.isAchievement() ? -128 : -1) : (a.isAchievement() != false ? -8355776 : -8355712));
            }
        }
        GlStateManager.disableLighting();
        GlStateManager.enableColorLogic();
        RenderHelper.<clinit>();
    }

    @Override
    public boolean doesGuiPauseGame() {
        GuiAchievements a;
        if (!a.loadingAchievements) {
            return true;
        }
        return false;
    }

    public GuiAchievements(GuiScreen a, StatFileWriter a2) {
        GuiAchievements a3;
        GuiAchievements guiAchievements = a3;
        GuiAchievements guiAchievements2 = a3;
        GuiAchievements guiAchievements3 = a3;
        a3.field_146572_y = 256;
        guiAchievements3.field_146560_B = 202;
        guiAchievements3.field_146570_r = 1.0f;
        guiAchievements2.loadingAchievements = true;
        guiAchievements2.parentScreen = a;
        guiAchievements.statFileWriter = a2;
        int a4 = 141;
        int a5 = 141;
        guiAchievements.field_146565_w = a3.field_146573_x = (double)(AchievementList.openInventory.displayColumn * 24 - a4 / 2 - 12);
        a3.field_146567_u = a3.field_146573_x;
        a3.field_146569_s = a3.field_146566_v = (double)(AchievementList.openInventory.displayRow * 24 - a5 / 2);
        a3.field_146568_t = a3.field_146566_v;
    }

    @Override
    public void initGui() {
        GuiAchievements a;
        GuiAchievements guiAchievements = this;
        GuiAchievements guiAchievements2 = a;
        reference var1_1 = (guiAchievements.ACHIEVEMENT_BACKGROUND - guiAchievements2.field_146572_y) / 2;
        reference var2_2 = (guiAchievements.parentScreen - a.field_146560_B) / 2;
        guiAchievements2.field_146570_r.drawString(I18n.format("gui.achievements", new Object[0]), (int)(var1_1 + 15), (int)(var2_2 + 5), 0x404040);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiAchievements a3;
        if (a2 == a3.field_146557_g.gameSettings.keyBindStreamCommercials.getKeyCode()) {
            a3.field_146557_g.displayGuiScreen(null);
            a3.field_146557_g.startTimerHackThread();
            return;
        }
        super.keyTyped(a, a2);
    }

    @Override
    public void doneLoading() {
        GuiAchievements a;
        GuiAchievements guiAchievements = a;
        guiAchievements.field_146557_g.getNetHandler().addToSendQueue(new C16PacketClientStatus(C16PacketClientStatus$EnumState.REQUEST_STATS));
        guiAchievements.field_146571_z.clear();
        guiAchievements.field_146571_z.add(new GuiOptionButton(1, (int)(a.ACHIEVEMENT_BACKGROUND / 2 + 24), (int)(a.parentScreen / 2 + 74), 80, 20, I18n.format("gui.done", new Object[0])));
    }

    public void drawAchievementScreen(int a, int a2, float a3) {
        GuiAchievements guiAchievements;
        GuiAchievements a5;
        block18: {
            block16: {
                reference var7_9;
                reference a7;
                block17: {
                    if (a5.loadingAchievements) {
                        GuiAchievements guiAchievements2 = a5;
                        guiAchievements2();
                        guiAchievements2.drawCenteredString((FontRenderer)guiAchievements2.field_146570_r, I18n.format("multiplayer.downloadingStats", new Object[0]), (int)(a5.ACHIEVEMENT_BACKGROUND / 2), (int)(a5.parentScreen / 2), 0xFFFFFF);
                        GuiAchievements guiAchievements3 = a5;
                        guiAchievements3.drawCenteredString((FontRenderer)guiAchievements3.field_146570_r, (String)field_146554_D[(int)(Minecraft.getSystemTime() / 150L % (long)((int)field_146554_D).length)], (int)(a5.ACHIEVEMENT_BACKGROUND / 2), (int)(a5.parentScreen / 2 + a5.field_146570_r.FONT_HEIGHT * 2), 0xFFFFFF);
                        return;
                    }
                    if (!Mouse.isButtonDown((int)0)) break block16;
                    GuiAchievements guiAchievements4 = a5;
                    GuiAchievements guiAchievements5 = a5;
                    reference a4 = (guiAchievements4.ACHIEVEMENT_BACKGROUND - guiAchievements5.field_146572_y) / 2;
                    reference var5_5 = (guiAchievements4.parentScreen - a5.field_146560_B) / 2;
                    a7 = a4 + 8;
                    var7_9 = var5_5 + 17;
                    if (guiAchievements5.field_146564_i == 0) break block17;
                    if (a5.field_146564_i != 1) break block18;
                }
                if (a >= a7) {
                    if (a < a7 + 224 && a2 >= var7_9) {
                        if (a2 < var7_9 + 155) {
                            GuiAchievements guiAchievements6;
                            if (a5.field_146564_i == 0) {
                                guiAchievements6 = a5;
                                a5.field_146564_i = 1;
                            } else {
                                GuiAchievements guiAchievements7 = a5;
                                guiAchievements7.field_146565_w -= (double)((float)(a - a5.field_146555_f) * a5.field_146570_r);
                                guiAchievements7.field_146569_s -= (double)((float)(a2 - a5.field_146554_D) * a5.field_146570_r);
                                guiAchievements7.field_146573_x = guiAchievements7.field_146567_u = guiAchievements7.field_146565_w;
                                a5.field_146566_v = a5.field_146568_t = a5.field_146569_s;
                                guiAchievements6 = a5;
                            }
                            guiAchievements6.field_146555_f = a;
                            a5.field_146554_D = a2;
                        }
                    }
                }
                break block18;
            }
            a5.field_146564_i = 0;
        }
        int a4 = Mouse.getDWheel();
        float f = a5.field_146570_r;
        if (a4 < 0) {
            GuiAchievements guiAchievements8 = a5;
            guiAchievements = guiAchievements8;
            guiAchievements8.field_146570_r += 0.25f;
        } else {
            if (a4 > 0) {
                a5.field_146570_r -= 0.25f;
            }
            guiAchievements = a5;
        }
        guiAchievements.field_146570_r = MathHelper.clamp_float(a5.field_146570_r, 1.0f, 2.0f);
        if (a5.field_146570_r != f) {
            float a10 = f - a5.field_146570_r;
            float f2 = f * (float)a5.field_146572_y;
            float a12 = f * (float)a5.field_146560_B;
            GuiAchievements guiAchievements9 = a5;
            GuiAchievements guiAchievements10 = a5;
            float a13 = guiAchievements9.field_146570_r * (float)guiAchievements10.field_146572_y;
            float a14 = guiAchievements9.field_146570_r * (float)a5.field_146560_B;
            guiAchievements10.field_146565_w -= (double)((a13 - f2) * 0.5f);
            guiAchievements9.field_146569_s -= (double)((a14 - a12) * 0.5f);
            guiAchievements9.field_146573_x = guiAchievements9.field_146567_u = guiAchievements9.field_146565_w;
            a5.field_146566_v = a5.field_146568_t = a5.field_146569_s;
        }
        if (a5.field_146573_x < (double)field_146559_A) {
            a5.field_146573_x = field_146559_A;
        }
        if (a5.field_146566_v < (double)field_146563_h) {
            a5.field_146566_v = field_146563_h;
        }
        if (a5.field_146573_x >= (double)field_146571_z) {
            a5.field_146573_x = field_146571_z - 1;
        }
        if (a5.field_146566_v >= (double)field_146557_g) {
            a5.field_146566_v = field_146557_g - 1;
        }
        GuiAchievements guiAchievements11 = a5;
        guiAchievements11();
        guiAchievements11.drawScreen(a, a2, a3);
        GlStateManager.disableAlpha();
        GlStateManager.enableColorMaterial();
        a5.initGui();
        GlStateManager.enableColorLogic();
        GlStateManager.disableLighting();
    }

    private TextureAtlasSprite func_175371_a(Block a) {
        return Minecraft.getMinecraft().getBlockRendererDispatcher().getBlockModelShapes().getTexture(a.getDefaultState());
    }

    public static void updateScreen() {
        field_146559_A = AchievementList.minDisplayRow * 24 - 112;
        field_146563_h = AchievementList.maxDisplayColumn * 24 - 112;
        field_146571_z = AchievementList.minDisplayColumn * 24 - 77;
        field_146557_g = AchievementList.maxDisplayRow * 24 - 77;
        ACHIEVEMENT_BACKGROUND = new ResourceLocation("textures/gui/achievement/achievement_background.png");
    }

    public void drawTitle() {
        GuiAchievements a;
        if (!a.loadingAchievements) {
            GuiAchievements guiAchievements = a;
            guiAchievements.field_146567_u = guiAchievements.field_146565_w;
            guiAchievements.field_146568_t = guiAchievements.field_146569_s;
            double a2 = guiAchievements.field_146573_x - a.field_146565_w;
            double a3 = guiAchievements.field_146566_v - a.field_146569_s;
            double d = a2;
            double d2 = a3;
            if (d * d + d2 * d2 < 4.0) {
                GuiAchievements guiAchievements2 = a;
                guiAchievements2.field_146565_w += a2;
                guiAchievements2.field_146569_s += a3;
                return;
            }
            GuiAchievements guiAchievements3 = a;
            guiAchievements3.field_146565_w += a2 * 0.85;
            guiAchievements3.field_146569_s += a3 * 0.85;
        }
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

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiAchievements a2;
        if (!a2.loadingAchievements) {
            if (a.width == 1) {
                GuiAchievements guiAchievements = a2;
                guiAchievements.field_146557_g.displayGuiScreen(guiAchievements.parentScreen);
            }
        }
    }
}

