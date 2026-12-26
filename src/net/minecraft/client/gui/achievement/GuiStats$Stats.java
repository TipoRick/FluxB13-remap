/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui.achievement;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.client.gui.GuiSlot;
import net.minecraft.client.gui.achievement.GuiStats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.resources.I18n;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatCrafting;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.yaml.snakeyaml.events.ImplicitTuple;

public abstract class GuiStats$Stats
extends GuiSlot {
    public List statsHolder;
    public final GuiStats field_148214_q;
    public Comparator statSorter;
    public int field_148218_l;
    public int field_148217_o;
    public int field_148215_p;

    public abstract String func_148210_b(int var1);

    public void func_148209_a(StatBase a, int a2, int a3, boolean a4) {
        GuiStats$Stats a5;
        if (a != null) {
            StatBase statBase = a;
            String a6 = statBase.format(GuiStats.access$100(a5.field_148214_q).readStat(statBase));
            GuiStats$Stats guiStats$Stats = a5;
            String string = a6;
            guiStats$Stats.field_148214_q.drawString(GuiStats.access$900(guiStats$Stats.field_148214_q), string, a2 - GuiStats.access$300(a5.field_148214_q).getStringWidth(string), a3 + 5, a4 ? 0xFFFFFF : 0x909090);
            return;
        }
        String a7 = ImplicitTuple.method711("\b");
        GuiStats$Stats guiStats$Stats = a5;
        String string = a7;
        guiStats$Stats.field_148214_q.drawString(GuiStats.access$700(guiStats$Stats.field_148214_q), string, a2 - GuiStats.access$1600(a5.field_148214_q).getStringWidth(string), a3 + 5, a4 ? 0xFFFFFF : 0x909090);
    }

    public void func_148213_a(StatCrafting a, int a2, int a3) {
        if (a != null) {
            ItemStack itemStack;
            Item a4 = a.func_150959_a();
            itemStack.setItem(a4);
            String a5 = itemStack.toString();
            String a6 = new StringBuilder().insert(0, "").append(I18n.format(new StringBuilder().insert(0, a5).append(".name").toString(), new Object[0])).toString().trim();
            if (a6.length() > 0) {
                GuiStats$Stats a7;
                int a8 = a2 + 12;
                int a9 = a3 - 12;
                GuiStats$Stats guiStats$Stats = a7;
                int a10 = GuiStats.access$000(guiStats$Stats.field_148214_q).getStringWidth(a6);
                guiStats$Stats.field_148214_q.drawTexturedModalRect(a8 - 3, a9 - 3, a8 + a10 + 3, a9 + 8 + 3, -1073741824, -1073741824);
                GuiStats.access$1400(guiStats$Stats.field_148214_q).drawStringWithShadow(a6, a8, a9, -1);
            }
        }
    }

    @Override
    public void drawListHeader(int a, int a2, Tessellator a3) {
        GuiStats$Stats guiStats$Stats;
        GuiStats$Stats guiStats$Stats2;
        GuiStats$Stats guiStats$Stats3;
        GuiStats$Stats a4;
        if (!Mouse.isButtonDown((int)0)) {
            a4.field_148215_p = -1;
        }
        if (a4.field_148215_p == 0) {
            GuiStats$Stats guiStats$Stats4 = a4;
            guiStats$Stats3 = guiStats$Stats4;
            GuiStats.access$400(guiStats$Stats4.field_148214_q, a + 115 - 18, a2 + 1, 0, 0);
        } else {
            GuiStats$Stats guiStats$Stats5 = a4;
            guiStats$Stats3 = guiStats$Stats5;
            GuiStats.access$400(guiStats$Stats5.field_148214_q, a + 115 - 18, a2 + 1, 0, 18);
        }
        if (guiStats$Stats3.field_148215_p == 1) {
            GuiStats$Stats guiStats$Stats6 = a4;
            guiStats$Stats2 = guiStats$Stats6;
            GuiStats.access$400(guiStats$Stats6.field_148214_q, a + 165 - 18, a2 + 1, 0, 0);
        } else {
            GuiStats$Stats guiStats$Stats7 = a4;
            guiStats$Stats2 = guiStats$Stats7;
            GuiStats.access$400(guiStats$Stats7.field_148214_q, a + 165 - 18, a2 + 1, 0, 18);
        }
        if (guiStats$Stats2.field_148215_p == 2) {
            GuiStats$Stats guiStats$Stats8 = a4;
            guiStats$Stats = guiStats$Stats8;
            GuiStats.access$400(guiStats$Stats8.field_148214_q, a + 215 - 18, a2 + 1, 0, 0);
        } else {
            GuiStats$Stats guiStats$Stats9 = a4;
            guiStats$Stats = guiStats$Stats9;
            GuiStats.access$400(guiStats$Stats9.field_148214_q, a + 215 - 18, a2 + 1, 0, 18);
        }
        if (guiStats$Stats.field_148217_o != -1) {
            GuiStats$Stats guiStats$Stats10;
            int a5 = 79;
            int a6 = 18;
            if (a4.field_148217_o == 1) {
                a5 = 129;
                guiStats$Stats10 = a4;
            } else {
                if (a4.field_148217_o == 2) {
                    a5 = 179;
                }
                guiStats$Stats10 = a4;
            }
            if (guiStats$Stats10.field_148218_l == 1) {
                a6 = 36;
            }
            GuiStats.access$400(a4.field_148214_q, a + a5, a2 + 1, a6, 0);
        }
    }

    @Override
    public void drawBackground() {
        GuiStats$Stats a;
        a.field_148214_q();
    }

    @Override
    public boolean isSelected(int a) {
        return false;
    }

    public void func_148212_h(int a) {
        GuiStats$Stats guiStats$Stats;
        GuiStats$Stats a2;
        if (a != a2.field_148217_o) {
            guiStats$Stats = a2;
            a2.field_148217_o = a;
            a2.field_148218_l = -1;
        } else if (a2.field_148218_l == -1) {
            guiStats$Stats = a2;
            a2.field_148218_l = 1;
        } else {
            guiStats$Stats = a2;
            GuiStats$Stats guiStats$Stats2 = a2;
            guiStats$Stats2.field_148217_o = -1;
            guiStats$Stats2.field_148218_l = 0;
        }
        Collections.sort(guiStats$Stats.statsHolder, a2.statSorter);
    }

    public final StatCrafting func_148211_c(int a) {
        GuiStats$Stats a2;
        return (StatCrafting)a2.statsHolder.get(a);
    }

    /*
     * WARNING - void declaration
     */
    public GuiStats$Stats(GuiStats guiStats, Minecraft minecraft) {
        void a;
        void a2;
        GuiStats$Stats a3;
        GuiStats$Stats guiStats$Stats = a3;
        GuiStats$Stats guiStats$Stats2 = a3;
        a3.field_148214_q = a2;
        super((Minecraft)a, a2.eventButton, a2.width, 32, a2.width - 64, 20);
        guiStats$Stats2.field_148215_p = -1;
        guiStats$Stats2.field_148217_o = -1;
        guiStats$Stats.setEnabled(false);
        guiStats$Stats.setHasListHeader(true, 20);
    }

    @Override
    public void elementClicked(int a, boolean a2, int a3, int a4) {
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void func_148132_a(int var1_1, int var2_2) {
        block6: {
            block5: {
                a.field_148215_p = -1;
                if (var1_1 < 79) break block5;
                if (a >= 115) break block5;
                v0 = a;
                a.field_148215_p = 0;
                break block6;
            }
            if (a < 129) ** GOTO lbl-1000
            if (a < 165) {
                v0 = a;
                a.field_148215_p = 1;
            } else lbl-1000:
            // 2 sources

            {
                if (a >= 179) {
                    if (a < 215) {
                        a.field_148215_p = 2;
                    }
                }
                v0 = a;
            }
        }
        if (v0.field_148215_p >= 0) {
            v1 = a;
            v1.func_148212_h(v1.field_148215_p);
            v1.mc.getSoundHandler().stopSound(PositionedSoundRecord.create(new ResourceLocation(ImplicitTuple.method711("aPo\u000bdPrQiK(Ut@uV")), 1.0f));
        }
    }

    @Override
    public void func_148142_b(int a, int a2) {
        block7: {
            String a3;
            GuiStats$Stats a4;
            block12: {
                block15: {
                    block14: {
                        int a5;
                        block13: {
                            block11: {
                                block8: {
                                    int a6;
                                    block10: {
                                        block9: {
                                            if (a2 < a4.slotHeight || a2 > a4.width) break block7;
                                            GuiStats$Stats guiStats$Stats = a4;
                                            a6 = guiStats$Stats.getSlotIndexFromScreenCoords(a, a2);
                                            a5 = guiStats$Stats.left / 2 - 92 - 16;
                                            if (a6 < 0) break block8;
                                            if (a < a5 + 40) break block9;
                                            if (a <= a5 + 40 + 20) break block10;
                                        }
                                        return;
                                    }
                                    GuiStats$Stats guiStats$Stats = a4;
                                    StatCrafting a7 = guiStats$Stats.func_148211_c(a6);
                                    guiStats$Stats.func_148213_a(a7, a, a2);
                                    return;
                                }
                                a3 = "";
                                if (a < a5 + 115 - 18) break block11;
                                if (a > a5 + 115) break block11;
                                a3 = a4.func_148210_b(0);
                                break block12;
                            }
                            if (a < a5 + 165 - 18) break block13;
                            if (a > a5 + 165) break block13;
                            a3 = a4.func_148210_b(1);
                            break block12;
                        }
                        if (a < a5 + 215 - 18) break block14;
                        if (a <= a5 + 215) break block15;
                    }
                    return;
                }
                a3 = a4.func_148210_b(2);
            }
            a3 = new StringBuilder().insert(0, "").append(I18n.format(a3, new Object[0])).toString().trim();
            if (a3.length() > 0) {
                int a8 = a + 12;
                int a9 = a2 - 12;
                GuiStats$Stats guiStats$Stats = a4;
                int a10 = GuiStats.access$800(guiStats$Stats.field_148214_q).getStringWidth(a3);
                guiStats$Stats.field_148214_q.drawTexturedModalRect(a8 - 3, a9 - 3, a8 + a10 + 3, a9 + 8 + 3, -1073741824, -1073741824);
                GuiStats.access$2200(guiStats$Stats.field_148214_q).drawStringWithShadow(a3, a8, a9, -1);
            }
        }
    }

    @Override
    public final int getSize() {
        GuiStats$Stats a;
        return a.statsHolder.size();
    }
}

