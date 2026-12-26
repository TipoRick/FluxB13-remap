/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.primitives.Floats
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.primitives.Floats;
import java.io.IOException;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateWorld;
import net.minecraft.client.gui.GuiCustomizeWorldScreen$1;
import net.minecraft.client.gui.GuiListButton;
import net.minecraft.client.gui.GuiPageButtonList;
import net.minecraft.client.gui.GuiPageButtonList$EditBoxEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiButtonEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiLabelEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiListEntry;
import net.minecraft.client.gui.GuiPageButtonList$GuiResponder;
import net.minecraft.client.gui.GuiPageButtonList$GuiSlideEntry;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenCustomizePresets;
import net.minecraft.client.gui.GuiSlider;
import net.minecraft.client.gui.GuiSlider$FormatHelper;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;

public class GuiCustomizeWorldScreen
extends GuiScreen
implements GuiSlider$FormatHelper,
GuiPageButtonList$GuiResponder {
    private ChunkProviderSettings$Factory field_175334_E;
    private GuiPageButtonList field_175349_r;
    private GuiButton field_175348_s;
    private boolean field_175338_A;
    private GuiButton field_175347_t;
    private int field_175339_B;
    private GuiCreateWorld field_175343_i;
    private GuiButton field_175346_u;
    public String field_175341_a;
    public String field_175333_f;
    private GuiButton field_175345_v;
    private GuiButton field_175344_w;
    private GuiButton field_175352_x;
    private GuiButton field_175351_y;
    public String field_175335_g;
    private ChunkProviderSettings$Factory field_175336_F;
    private GuiButton field_175350_z;
    private Predicate field_175332_D;
    private Random random;
    public String[] field_175342_h;
    private boolean field_175340_C;

    @Override
    public void mouseClicked(int a, int a2, int a3) {
        GuiCustomizeWorldScreen a4;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a4;
        super.mouseReleased(a, a2, a3);
        if (guiCustomizeWorldScreen.field_175338_A) {
            a4.field_175338_A = false;
            return;
        }
        if (a4.field_175339_B == 0) {
            a4.field_175349_r.method299(a, a2, a3);
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    private void initGui() {
        int a;
        void a2;
        GuiCustomizeWorldScreen a3;
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray = new GuiPageButtonList$GuiListEntry[18];
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a3;
        guiPageButtonList$GuiListEntryArray[0] = new GuiPageButtonList$GuiSlideEntry(160, I18n.format("createWorld.customize.custom.seaLevel", new Object[0]), true, guiCustomizeWorldScreen, 1.0f, 255.0f, guiCustomizeWorldScreen.field_175334_E.redstoneMaxHeight);
        guiPageButtonList$GuiListEntryArray[1] = new GuiPageButtonList$GuiButtonEntry(148, I18n.format("createWorld.customize.custom.useCaves", new Object[0]), true, a3.field_175334_E.useVillages);
        guiPageButtonList$GuiListEntryArray[2] = new GuiPageButtonList$GuiButtonEntry(150, I18n.format("createWorld.customize.custom.useStrongholds", new Object[0]), true, a3.field_175334_E.useMonuments);
        guiPageButtonList$GuiListEntryArray[3] = new GuiPageButtonList$GuiButtonEntry(151, I18n.format("createWorld.customize.custom.useVillages", new Object[0]), true, a3.field_175334_E.useLavaOceans);
        guiPageButtonList$GuiListEntryArray[4] = new GuiPageButtonList$GuiButtonEntry(152, I18n.format("createWorld.customize.custom.useMineShafts", new Object[0]), true, a3.field_175334_E.useCaves);
        guiPageButtonList$GuiListEntryArray[5] = new GuiPageButtonList$GuiButtonEntry(153, I18n.format("createWorld.customize.custom.useTemples", new Object[0]), true, a3.field_175334_E.useLavaLakes);
        guiPageButtonList$GuiListEntryArray[6] = new GuiPageButtonList$GuiButtonEntry(210, I18n.format("createWorld.customize.custom.useMonuments", new Object[0]), true, a3.field_175334_E.useDungeons);
        guiPageButtonList$GuiListEntryArray[7] = new GuiPageButtonList$GuiButtonEntry(154, I18n.format("createWorld.customize.custom.useRavines", new Object[0]), true, a3.field_175334_E.useTemples);
        guiPageButtonList$GuiListEntryArray[8] = new GuiPageButtonList$GuiButtonEntry(149, I18n.format("createWorld.customize.custom.useDungeons", new Object[0]), true, a3.field_175334_E.useMineShafts);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a3;
        guiPageButtonList$GuiListEntryArray[9] = new GuiPageButtonList$GuiSlideEntry(157, I18n.format("createWorld.customize.custom.dungeonChance", new Object[0]), true, guiCustomizeWorldScreen2, 1.0f, 100.0f, guiCustomizeWorldScreen2.field_175334_E.graniteCount);
        guiPageButtonList$GuiListEntryArray[10] = new GuiPageButtonList$GuiButtonEntry(155, I18n.format("createWorld.customize.custom.useWaterLakes", new Object[0]), true, a3.field_175334_E.useStrongholds);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen3 = a3;
        guiPageButtonList$GuiListEntryArray[11] = new GuiPageButtonList$GuiSlideEntry(158, I18n.format("createWorld.customize.custom.waterLakeChance", new Object[0]), true, guiCustomizeWorldScreen3, 1.0f, 100.0f, guiCustomizeWorldScreen3.field_175334_E.coalCount);
        guiPageButtonList$GuiListEntryArray[12] = new GuiPageButtonList$GuiButtonEntry(156, I18n.format("createWorld.customize.custom.useLavaLakes", new Object[0]), true, a3.field_175334_E.useWaterLakes);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen4 = a3;
        guiPageButtonList$GuiListEntryArray[13] = new GuiPageButtonList$GuiSlideEntry(159, I18n.format("createWorld.customize.custom.lavaLakeChance", new Object[0]), true, guiCustomizeWorldScreen4, 10.0f, 100.0f, guiCustomizeWorldScreen4.field_175334_E.waterLakeChance);
        guiPageButtonList$GuiListEntryArray[14] = new GuiPageButtonList$GuiButtonEntry(161, I18n.format("createWorld.customize.custom.useLavaOceans", new Object[0]), true, a3.field_175334_E.useRavines);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen5 = a3;
        guiPageButtonList$GuiListEntryArray[15] = new GuiPageButtonList$GuiSlideEntry(162, I18n.format("createWorld.customize.custom.fixedBiome", new Object[0]), true, guiCustomizeWorldScreen5, -1.0f, 37.0f, guiCustomizeWorldScreen5.field_175334_E.andesiteSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen6 = a3;
        guiPageButtonList$GuiListEntryArray[16] = new GuiPageButtonList$GuiSlideEntry(163, I18n.format("createWorld.customize.custom.biomeSize", new Object[0]), true, guiCustomizeWorldScreen6, 1.0f, 8.0f, guiCustomizeWorldScreen6.field_175334_E.dirtSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen7 = a3;
        guiPageButtonList$GuiListEntryArray[17] = new GuiPageButtonList$GuiSlideEntry(164, I18n.format("createWorld.customize.custom.riverSize", new Object[0]), true, guiCustomizeWorldScreen7, 1.0f, 5.0f, guiCustomizeWorldScreen7.field_175334_E.diamondMaxHeight);
        GuiPageButtonList$GuiListEntry[] a4 = guiPageButtonList$GuiListEntryArray;
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray2 = new GuiPageButtonList$GuiListEntry[66];
        guiPageButtonList$GuiListEntryArray2[0] = new GuiPageButtonList$GuiLabelEntry(416, I18n.format("tile.dirt.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[1] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen8 = a3;
        guiPageButtonList$GuiListEntryArray2[2] = new GuiPageButtonList$GuiSlideEntry(165, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen8, 1.0f, 50.0f, guiCustomizeWorldScreen8.field_175334_E.ironCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen9 = a3;
        guiPageButtonList$GuiListEntryArray2[3] = new GuiPageButtonList$GuiSlideEntry(166, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen9, 0.0f, 40.0f, guiCustomizeWorldScreen9.field_175334_E.goldCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen10 = a3;
        guiPageButtonList$GuiListEntryArray2[4] = new GuiPageButtonList$GuiSlideEntry(167, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen10, 0.0f, 255.0f, guiCustomizeWorldScreen10.field_175334_E.dioriteMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen11 = a3;
        guiPageButtonList$GuiListEntryArray2[5] = new GuiPageButtonList$GuiSlideEntry(168, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen11, 0.0f, 255.0f, guiCustomizeWorldScreen11.field_175334_E.fixedBiome);
        guiPageButtonList$GuiListEntryArray2[6] = new GuiPageButtonList$GuiLabelEntry(417, I18n.format("tile.gravel.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[7] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen12 = a3;
        guiPageButtonList$GuiListEntryArray2[8] = new GuiPageButtonList$GuiSlideEntry(169, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen12, 1.0f, 50.0f, guiCustomizeWorldScreen12.field_175334_E.gravelCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen13 = a3;
        guiPageButtonList$GuiListEntryArray2[9] = new GuiPageButtonList$GuiSlideEntry(170, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen13, 0.0f, 40.0f, guiCustomizeWorldScreen13.field_175334_E.dioriteCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen14 = a3;
        guiPageButtonList$GuiListEntryArray2[10] = new GuiPageButtonList$GuiSlideEntry(171, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen14, 0.0f, 255.0f, guiCustomizeWorldScreen14.field_175334_E.lapisCenterHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen15 = a3;
        guiPageButtonList$GuiListEntryArray2[11] = new GuiPageButtonList$GuiSlideEntry(172, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen15, 0.0f, 255.0f, guiCustomizeWorldScreen15.field_175334_E.gravelSize);
        guiPageButtonList$GuiListEntryArray2[12] = new GuiPageButtonList$GuiLabelEntry(418, I18n.format("tile.stone.granite.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[13] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen16 = a3;
        guiPageButtonList$GuiListEntryArray2[14] = new GuiPageButtonList$GuiSlideEntry(173, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen16, 1.0f, 50.0f, guiCustomizeWorldScreen16.field_175334_E.lavaLakeChance);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen17 = a3;
        guiPageButtonList$GuiListEntryArray2[15] = new GuiPageButtonList$GuiSlideEntry(174, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen17, 0.0f, 40.0f, guiCustomizeWorldScreen17.field_175334_E.lapisSpread);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen18 = a3;
        guiPageButtonList$GuiListEntryArray2[16] = new GuiPageButtonList$GuiSlideEntry(175, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen18, 0.0f, 255.0f, guiCustomizeWorldScreen18.field_175334_E.andesiteMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen19 = a3;
        guiPageButtonList$GuiListEntryArray2[17] = new GuiPageButtonList$GuiSlideEntry(176, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen19, 0.0f, 255.0f, guiCustomizeWorldScreen19.field_175334_E.redstoneCount);
        guiPageButtonList$GuiListEntryArray2[18] = new GuiPageButtonList$GuiLabelEntry(419, I18n.format("tile.stone.diorite.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[19] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen20 = a3;
        guiPageButtonList$GuiListEntryArray2[20] = new GuiPageButtonList$GuiSlideEntry(177, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen20, 1.0f, 50.0f, guiCustomizeWorldScreen20.field_175334_E.ironMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen21 = a3;
        guiPageButtonList$GuiListEntryArray2[21] = new GuiPageButtonList$GuiSlideEntry(178, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen21, 0.0f, 40.0f, guiCustomizeWorldScreen21.field_175334_E.biomeSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen22 = a3;
        guiPageButtonList$GuiListEntryArray2[22] = new GuiPageButtonList$GuiSlideEntry(179, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen22, 0.0f, 255.0f, guiCustomizeWorldScreen22.field_175334_E.goldMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen23 = a3;
        guiPageButtonList$GuiListEntryArray2[23] = new GuiPageButtonList$GuiSlideEntry(180, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen23, 0.0f, 255.0f, guiCustomizeWorldScreen23.field_175334_E.gravelMinHeight);
        guiPageButtonList$GuiListEntryArray2[24] = new GuiPageButtonList$GuiLabelEntry(420, I18n.format("tile.stone.andesite.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[25] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen24 = a3;
        guiPageButtonList$GuiListEntryArray2[26] = new GuiPageButtonList$GuiSlideEntry(181, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen24, 1.0f, 50.0f, guiCustomizeWorldScreen24.field_175334_E.lapisSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen25 = a3;
        guiPageButtonList$GuiListEntryArray2[27] = new GuiPageButtonList$GuiSlideEntry(182, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen25, 0.0f, 40.0f, guiCustomizeWorldScreen25.field_175334_E.goldMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen26 = a3;
        guiPageButtonList$GuiListEntryArray2[28] = new GuiPageButtonList$GuiSlideEntry(183, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen26, 0.0f, 255.0f, guiCustomizeWorldScreen26.field_175334_E.redstoneMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen27 = a3;
        guiPageButtonList$GuiListEntryArray2[29] = new GuiPageButtonList$GuiSlideEntry(184, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen27, 0.0f, 255.0f, guiCustomizeWorldScreen27.field_175334_E.coalSize);
        guiPageButtonList$GuiListEntryArray2[30] = new GuiPageButtonList$GuiLabelEntry(421, I18n.format("tile.oreCoal.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[31] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen28 = a3;
        guiPageButtonList$GuiListEntryArray2[32] = new GuiPageButtonList$GuiSlideEntry(185, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen28, 1.0f, 50.0f, guiCustomizeWorldScreen28.field_175334_E.diamondMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen29 = a3;
        guiPageButtonList$GuiListEntryArray2[33] = new GuiPageButtonList$GuiSlideEntry(186, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen29, 0.0f, 40.0f, guiCustomizeWorldScreen29.field_175334_E.goldSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen30 = a3;
        guiPageButtonList$GuiListEntryArray2[34] = new GuiPageButtonList$GuiSlideEntry(187, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen30, 0.0f, 255.0f, guiCustomizeWorldScreen30.field_175334_E.andesiteCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen31 = a3;
        guiPageButtonList$GuiListEntryArray2[35] = new GuiPageButtonList$GuiSlideEntry(189, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen31, 0.0f, 255.0f, guiCustomizeWorldScreen31.field_175334_E.diamondCount);
        guiPageButtonList$GuiListEntryArray2[36] = new GuiPageButtonList$GuiLabelEntry(422, I18n.format("tile.oreIron.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[37] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen32 = a3;
        guiPageButtonList$GuiListEntryArray2[38] = new GuiPageButtonList$GuiSlideEntry(190, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen32, 1.0f, 50.0f, guiCustomizeWorldScreen32.field_175334_E.riverSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen33 = a3;
        guiPageButtonList$GuiListEntryArray2[39] = new GuiPageButtonList$GuiSlideEntry(191, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen33, 0.0f, 40.0f, guiCustomizeWorldScreen33.field_175334_E.gravelMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen34 = a3;
        guiPageButtonList$GuiListEntryArray2[40] = new GuiPageButtonList$GuiSlideEntry(192, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen34, 0.0f, 255.0f, guiCustomizeWorldScreen34.field_175334_E.graniteSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen35 = a3;
        guiPageButtonList$GuiListEntryArray2[41] = new GuiPageButtonList$GuiSlideEntry(193, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen35, 0.0f, 255.0f, guiCustomizeWorldScreen35.field_175334_E.dirtCount);
        guiPageButtonList$GuiListEntryArray2[42] = new GuiPageButtonList$GuiLabelEntry(423, I18n.format("tile.oreGold.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[43] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen36 = a3;
        guiPageButtonList$GuiListEntryArray2[44] = new GuiPageButtonList$GuiSlideEntry(194, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen36, 1.0f, 50.0f, guiCustomizeWorldScreen36.field_175334_E.lapisCount);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen37 = a3;
        guiPageButtonList$GuiListEntryArray2[45] = new GuiPageButtonList$GuiSlideEntry(195, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen37, 0.0f, 40.0f, guiCustomizeWorldScreen37.field_175334_E.graniteMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen38 = a3;
        guiPageButtonList$GuiListEntryArray2[46] = new GuiPageButtonList$GuiSlideEntry(196, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen38, 0.0f, 255.0f, guiCustomizeWorldScreen38.field_175334_E.andesiteMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen39 = a3;
        guiPageButtonList$GuiListEntryArray2[47] = new GuiPageButtonList$GuiSlideEntry(197, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen39, 0.0f, 255.0f, guiCustomizeWorldScreen39.field_175334_E.seaLevel);
        guiPageButtonList$GuiListEntryArray2[48] = new GuiPageButtonList$GuiLabelEntry(424, I18n.format("tile.oreRedstone.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[49] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen40 = a3;
        guiPageButtonList$GuiListEntryArray2[50] = new GuiPageButtonList$GuiSlideEntry(198, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen40, 1.0f, 50.0f, guiCustomizeWorldScreen40.field_175334_E.dirtMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen41 = a3;
        guiPageButtonList$GuiListEntryArray2[51] = new GuiPageButtonList$GuiSlideEntry(199, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen41, 0.0f, 40.0f, guiCustomizeWorldScreen41.field_175334_E.dungeonChance);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen42 = a3;
        guiPageButtonList$GuiListEntryArray2[52] = new GuiPageButtonList$GuiSlideEntry(200, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen42, 0.0f, 255.0f, guiCustomizeWorldScreen42.field_175334_E.redstoneSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen43 = a3;
        guiPageButtonList$GuiListEntryArray2[53] = new GuiPageButtonList$GuiSlideEntry(201, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen43, 0.0f, 255.0f, guiCustomizeWorldScreen43.field_175334_E.ironMaxHeight);
        guiPageButtonList$GuiListEntryArray2[54] = new GuiPageButtonList$GuiLabelEntry(425, I18n.format("tile.oreDiamond.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[55] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen44 = a3;
        guiPageButtonList$GuiListEntryArray2[56] = new GuiPageButtonList$GuiSlideEntry(202, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen44, 1.0f, 50.0f, guiCustomizeWorldScreen44.field_175334_E.coalMaxHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen45 = a3;
        guiPageButtonList$GuiListEntryArray2[57] = new GuiPageButtonList$GuiSlideEntry(203, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen45, 0.0f, 40.0f, guiCustomizeWorldScreen45.field_175334_E.coalMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen46 = a3;
        guiPageButtonList$GuiListEntryArray2[58] = new GuiPageButtonList$GuiSlideEntry(204, I18n.format("createWorld.customize.custom.minHeight", new Object[0]), false, guiCustomizeWorldScreen46, 0.0f, 255.0f, guiCustomizeWorldScreen46.field_175334_E.dirtMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen47 = a3;
        guiPageButtonList$GuiListEntryArray2[59] = new GuiPageButtonList$GuiSlideEntry(205, I18n.format("createWorld.customize.custom.maxHeight", new Object[0]), false, guiCustomizeWorldScreen47, 0.0f, 255.0f, guiCustomizeWorldScreen47.field_175334_E.dioriteMinHeight);
        guiPageButtonList$GuiListEntryArray2[60] = new GuiPageButtonList$GuiLabelEntry(426, I18n.format("tile.oreLapis.name", new Object[0]), false);
        guiPageButtonList$GuiListEntryArray2[61] = null;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen48 = a3;
        guiPageButtonList$GuiListEntryArray2[62] = new GuiPageButtonList$GuiSlideEntry(206, I18n.format("createWorld.customize.custom.size", new Object[0]), false, guiCustomizeWorldScreen48, 1.0f, 50.0f, guiCustomizeWorldScreen48.field_175334_E.diamondSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen49 = a3;
        guiPageButtonList$GuiListEntryArray2[63] = new GuiPageButtonList$GuiSlideEntry(207, I18n.format("createWorld.customize.custom.count", new Object[0]), false, guiCustomizeWorldScreen49, 0.0f, 40.0f, guiCustomizeWorldScreen49.field_175334_E.ironSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen50 = a3;
        guiPageButtonList$GuiListEntryArray2[64] = new GuiPageButtonList$GuiSlideEntry(208, I18n.format("createWorld.customize.custom.center", new Object[0]), false, guiCustomizeWorldScreen50, 0.0f, 255.0f, guiCustomizeWorldScreen50.field_175334_E.graniteMinHeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen51 = a3;
        guiPageButtonList$GuiListEntryArray2[65] = new GuiPageButtonList$GuiSlideEntry(209, I18n.format("createWorld.customize.custom.spread", new Object[0]), false, guiCustomizeWorldScreen51, 0.0f, 255.0f, guiCustomizeWorldScreen51.field_175334_E.dioriteSize);
        GuiPageButtonList$GuiListEntry[] a5 = guiPageButtonList$GuiListEntryArray2;
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray3 = new GuiPageButtonList$GuiListEntry[16];
        GuiCustomizeWorldScreen guiCustomizeWorldScreen52 = a3;
        guiPageButtonList$GuiListEntryArray3[0] = new GuiPageButtonList$GuiSlideEntry(100, I18n.format("createWorld.customize.custom.mainNoiseScaleX", new Object[0]), false, guiCustomizeWorldScreen52, 1.0f, 5000.0f, guiCustomizeWorldScreen52.field_175334_E.biomeDepthWeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen53 = a3;
        guiPageButtonList$GuiListEntryArray3[1] = new GuiPageButtonList$GuiSlideEntry(101, I18n.format("createWorld.customize.custom.mainNoiseScaleY", new Object[0]), false, guiCustomizeWorldScreen53, 1.0f, 5000.0f, guiCustomizeWorldScreen53.field_175334_E.stretchY);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen54 = a3;
        guiPageButtonList$GuiListEntryArray3[2] = new GuiPageButtonList$GuiSlideEntry(102, I18n.format("createWorld.customize.custom.mainNoiseScaleZ", new Object[0]), false, guiCustomizeWorldScreen54, 1.0f, 5000.0f, guiCustomizeWorldScreen54.field_175334_E.heightScale);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen55 = a3;
        guiPageButtonList$GuiListEntryArray3[3] = new GuiPageButtonList$GuiSlideEntry(103, I18n.format("createWorld.customize.custom.depthNoiseScaleX", new Object[0]), false, guiCustomizeWorldScreen55, 1.0f, 2000.0f, guiCustomizeWorldScreen55.field_175334_E.coordinateScale);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen56 = a3;
        guiPageButtonList$GuiListEntryArray3[4] = new GuiPageButtonList$GuiSlideEntry(104, I18n.format("createWorld.customize.custom.depthNoiseScaleZ", new Object[0]), false, guiCustomizeWorldScreen56, 1.0f, 2000.0f, guiCustomizeWorldScreen56.field_175334_E.baseSize);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen57 = a3;
        guiPageButtonList$GuiListEntryArray3[5] = new GuiPageButtonList$GuiSlideEntry(105, I18n.format("createWorld.customize.custom.depthNoiseScaleExponent", new Object[0]), false, guiCustomizeWorldScreen57, 0.01f, 20.0f, guiCustomizeWorldScreen57.field_175334_E.depthNoiseScaleX);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen58 = a3;
        guiPageButtonList$GuiListEntryArray3[6] = new GuiPageButtonList$GuiSlideEntry(106, I18n.format("createWorld.customize.custom.baseSize", new Object[0]), false, guiCustomizeWorldScreen58, 1.0f, 25.0f, guiCustomizeWorldScreen58.field_175334_E.mainNoiseScaleX);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen59 = a3;
        guiPageButtonList$GuiListEntryArray3[7] = new GuiPageButtonList$GuiSlideEntry(107, I18n.format("createWorld.customize.custom.coordinateScale", new Object[0]), false, guiCustomizeWorldScreen59, 1.0f, 6000.0f, guiCustomizeWorldScreen59.field_175334_E.biomeDepthOffset);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen60 = a3;
        guiPageButtonList$GuiListEntryArray3[8] = new GuiPageButtonList$GuiSlideEntry(108, I18n.format("createWorld.customize.custom.heightScale", new Object[0]), false, guiCustomizeWorldScreen60, 1.0f, 6000.0f, guiCustomizeWorldScreen60.field_175334_E.mainNoiseScaleZ);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen61 = a3;
        guiPageButtonList$GuiListEntryArray3[9] = new GuiPageButtonList$GuiSlideEntry(109, I18n.format("createWorld.customize.custom.stretchY", new Object[0]), false, guiCustomizeWorldScreen61, 0.01f, 50.0f, guiCustomizeWorldScreen61.field_175334_E.biomeScaleWeight);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen62 = a3;
        guiPageButtonList$GuiListEntryArray3[10] = new GuiPageButtonList$GuiSlideEntry(110, I18n.format("createWorld.customize.custom.upperLimitScale", new Object[0]), false, guiCustomizeWorldScreen62, 1.0f, 5000.0f, guiCustomizeWorldScreen62.field_175334_E.upperLimitScale);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen63 = a3;
        guiPageButtonList$GuiListEntryArray3[11] = new GuiPageButtonList$GuiSlideEntry(111, I18n.format("createWorld.customize.custom.lowerLimitScale", new Object[0]), false, guiCustomizeWorldScreen63, 1.0f, 5000.0f, guiCustomizeWorldScreen63.field_175334_E.lowerLimitScale);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen64 = a3;
        guiPageButtonList$GuiListEntryArray3[12] = new GuiPageButtonList$GuiSlideEntry(112, I18n.format("createWorld.customize.custom.biomeDepthWeight", new Object[0]), false, guiCustomizeWorldScreen64, 1.0f, 20.0f, guiCustomizeWorldScreen64.field_175334_E.biomeScaleOffset);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen65 = a3;
        guiPageButtonList$GuiListEntryArray3[13] = new GuiPageButtonList$GuiSlideEntry(113, I18n.format("createWorld.customize.custom.biomeDepthOffset", new Object[0]), false, guiCustomizeWorldScreen65, 0.0f, 20.0f, guiCustomizeWorldScreen65.field_175334_E.depthNoiseScaleExponent);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen66 = a3;
        guiPageButtonList$GuiListEntryArray3[14] = new GuiPageButtonList$GuiSlideEntry(114, I18n.format("createWorld.customize.custom.biomeScaleWeight", new Object[0]), false, guiCustomizeWorldScreen66, 1.0f, 20.0f, guiCustomizeWorldScreen66.field_175334_E.depthNoiseScaleZ);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen67 = a3;
        guiPageButtonList$GuiListEntryArray3[15] = new GuiPageButtonList$GuiSlideEntry(115, I18n.format("createWorld.customize.custom.biomeScaleOffset", new Object[0]), false, guiCustomizeWorldScreen67, 0.0f, 20.0f, guiCustomizeWorldScreen67.field_175334_E.mainNoiseScaleY);
        GuiPageButtonList$GuiListEntry[] a6 = guiPageButtonList$GuiListEntryArray3;
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray4 = new GuiPageButtonList$GuiListEntry[32];
        guiPageButtonList$GuiListEntryArray4[0] = new GuiPageButtonList$GuiLabelEntry(400, I18n.format("createWorld.customize.custom.mainNoiseScaleX", new Object[0]) + ":", false);
        Object[] objectArray = new Object[1];
        objectArray[0] = Float.valueOf(a3.field_175334_E.biomeDepthWeight);
        guiPageButtonList$GuiListEntryArray4[1] = new GuiPageButtonList$EditBoxEntry(132, String.format("%5.3f", objectArray), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[2] = new GuiPageButtonList$GuiLabelEntry(401, I18n.format("createWorld.customize.custom.mainNoiseScaleY", new Object[0]) + ":", false);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = Float.valueOf(a3.field_175334_E.stretchY);
        guiPageButtonList$GuiListEntryArray4[3] = new GuiPageButtonList$EditBoxEntry(133, String.format("%5.3f", objectArray2), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[4] = new GuiPageButtonList$GuiLabelEntry(402, I18n.format("createWorld.customize.custom.mainNoiseScaleZ", new Object[0]) + ":", false);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = Float.valueOf(a3.field_175334_E.heightScale);
        guiPageButtonList$GuiListEntryArray4[5] = new GuiPageButtonList$EditBoxEntry(134, String.format("%5.3f", objectArray3), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[6] = new GuiPageButtonList$GuiLabelEntry(403, I18n.format("createWorld.customize.custom.depthNoiseScaleX", new Object[0]) + ":", false);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = Float.valueOf(a3.field_175334_E.coordinateScale);
        guiPageButtonList$GuiListEntryArray4[7] = new GuiPageButtonList$EditBoxEntry(135, String.format("%5.3f", objectArray4), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[8] = new GuiPageButtonList$GuiLabelEntry(404, I18n.format("createWorld.customize.custom.depthNoiseScaleZ", new Object[0]) + ":", false);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = Float.valueOf(a3.field_175334_E.baseSize);
        guiPageButtonList$GuiListEntryArray4[9] = new GuiPageButtonList$EditBoxEntry(136, String.format("%5.3f", objectArray5), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[10] = new GuiPageButtonList$GuiLabelEntry(405, I18n.format("createWorld.customize.custom.depthNoiseScaleExponent", new Object[0]) + ":", false);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = Float.valueOf(a3.field_175334_E.depthNoiseScaleX);
        guiPageButtonList$GuiListEntryArray4[11] = new GuiPageButtonList$EditBoxEntry(137, String.format("%2.3f", objectArray6), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[12] = new GuiPageButtonList$GuiLabelEntry(406, I18n.format("createWorld.customize.custom.baseSize", new Object[0]) + ":", false);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = Float.valueOf(a3.field_175334_E.mainNoiseScaleX);
        guiPageButtonList$GuiListEntryArray4[13] = new GuiPageButtonList$EditBoxEntry(138, String.format("%2.3f", objectArray7), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[14] = new GuiPageButtonList$GuiLabelEntry(407, I18n.format("createWorld.customize.custom.coordinateScale", new Object[0]) + ":", false);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = Float.valueOf(a3.field_175334_E.biomeDepthOffset);
        guiPageButtonList$GuiListEntryArray4[15] = new GuiPageButtonList$EditBoxEntry(139, String.format("%5.3f", objectArray8), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[16] = new GuiPageButtonList$GuiLabelEntry(408, I18n.format("createWorld.customize.custom.heightScale", new Object[0]) + ":", false);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = Float.valueOf(a3.field_175334_E.mainNoiseScaleZ);
        guiPageButtonList$GuiListEntryArray4[17] = new GuiPageButtonList$EditBoxEntry(140, String.format("%5.3f", objectArray9), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[18] = new GuiPageButtonList$GuiLabelEntry(409, I18n.format("createWorld.customize.custom.stretchY", new Object[0]) + ":", false);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = Float.valueOf(a3.field_175334_E.biomeScaleWeight);
        guiPageButtonList$GuiListEntryArray4[19] = new GuiPageButtonList$EditBoxEntry(141, String.format("%2.3f", objectArray10), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[20] = new GuiPageButtonList$GuiLabelEntry(410, I18n.format("createWorld.customize.custom.upperLimitScale", new Object[0]) + ":", false);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = Float.valueOf(a3.field_175334_E.upperLimitScale);
        guiPageButtonList$GuiListEntryArray4[21] = new GuiPageButtonList$EditBoxEntry(142, String.format("%5.3f", objectArray11), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[22] = new GuiPageButtonList$GuiLabelEntry(411, I18n.format("createWorld.customize.custom.lowerLimitScale", new Object[0]) + ":", false);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = Float.valueOf(a3.field_175334_E.lowerLimitScale);
        guiPageButtonList$GuiListEntryArray4[23] = new GuiPageButtonList$EditBoxEntry(143, String.format("%5.3f", objectArray12), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[24] = new GuiPageButtonList$GuiLabelEntry(412, I18n.format("createWorld.customize.custom.biomeDepthWeight", new Object[0]) + ":", false);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = Float.valueOf(a3.field_175334_E.biomeScaleOffset);
        guiPageButtonList$GuiListEntryArray4[25] = new GuiPageButtonList$EditBoxEntry(144, String.format("%2.3f", objectArray13), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[26] = new GuiPageButtonList$GuiLabelEntry(413, I18n.format("createWorld.customize.custom.biomeDepthOffset", new Object[0]) + ":", false);
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = Float.valueOf(a3.field_175334_E.depthNoiseScaleExponent);
        guiPageButtonList$GuiListEntryArray4[27] = new GuiPageButtonList$EditBoxEntry(145, String.format("%2.3f", objectArray14), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[28] = new GuiPageButtonList$GuiLabelEntry(414, I18n.format("createWorld.customize.custom.biomeScaleWeight", new Object[0]) + ":", false);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = Float.valueOf(a3.field_175334_E.depthNoiseScaleZ);
        guiPageButtonList$GuiListEntryArray4[29] = new GuiPageButtonList$EditBoxEntry(146, String.format("%2.3f", objectArray15), false, a3.field_175332_D);
        guiPageButtonList$GuiListEntryArray4[30] = new GuiPageButtonList$GuiLabelEntry(415, I18n.format("createWorld.customize.custom.biomeScaleOffset", new Object[0]) + ":", false);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = Float.valueOf(a3.field_175334_E.mainNoiseScaleY);
        guiPageButtonList$GuiListEntryArray4[31] = new GuiPageButtonList$EditBoxEntry(147, String.format("%2.3f", objectArray16), false, a3.field_175332_D);
        GuiPageButtonList$GuiListEntry[] guiPageButtonList$GuiListEntryArray5 = guiPageButtonList$GuiListEntryArray4;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen68 = a3;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen69 = a3;
        GuiPageButtonList$GuiListEntry[][] guiPageButtonList$GuiListEntryArray6 = new GuiPageButtonList$GuiListEntry[4][];
        guiPageButtonList$GuiListEntryArray6[0] = a4;
        guiPageButtonList$GuiListEntryArray6[1] = a5;
        guiPageButtonList$GuiListEntryArray6[2] = a6;
        guiPageButtonList$GuiListEntryArray6[3] = a2;
        a3.field_175349_r = new GuiPageButtonList((Minecraft)((Object)a3.field_175350_z), (int)guiCustomizeWorldScreen69.field_175352_x, (int)guiCustomizeWorldScreen69.field_175345_v, 32, (int)(a3.field_175345_v - 32), 25, a3, guiPageButtonList$GuiListEntryArray6);
        int n = a = 0;
        while (true) {
            if (n >= 4) break;
            int n2 = a;
            int n3 = a++;
            a3.field_175342_h[n3] = I18n.format("createWorld.customize.custom.page" + n3, new Object[0]);
            n = a;
        }
        a3.handleMouseInput();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void func_175319_a(int a, String a2) {
        float f;
        GuiCustomizeWorldScreen a3;
        float a4 = 0.0f;
        try {
            a4 = Float.parseFloat(a2);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        float a5 = 0.0f;
        switch (a) {
            case 132: {
                f = a5 = (a3.field_175334_E.biomeDepthWeight = MathHelper.clamp_float(a4, 1.0f, 5000.0f));
                break;
            }
            case 133: {
                f = a5 = (a3.field_175334_E.stretchY = MathHelper.clamp_float(a4, 1.0f, 5000.0f));
                break;
            }
            case 134: {
                f = a5 = (a3.field_175334_E.heightScale = MathHelper.clamp_float(a4, 1.0f, 5000.0f));
                break;
            }
            case 135: {
                f = a5 = (a3.field_175334_E.coordinateScale = MathHelper.clamp_float(a4, 1.0f, 2000.0f));
                break;
            }
            case 136: {
                f = a5 = (a3.field_175334_E.baseSize = MathHelper.clamp_float(a4, 1.0f, 2000.0f));
                break;
            }
            case 137: {
                f = a5 = (a3.field_175334_E.depthNoiseScaleX = MathHelper.clamp_float(a4, 0.01f, 20.0f));
                break;
            }
            case 138: {
                f = a5 = (a3.field_175334_E.mainNoiseScaleX = MathHelper.clamp_float(a4, 1.0f, 25.0f));
                break;
            }
            case 139: {
                f = a5 = (a3.field_175334_E.biomeDepthOffset = MathHelper.clamp_float(a4, 1.0f, 6000.0f));
                break;
            }
            case 140: {
                f = a5 = (a3.field_175334_E.mainNoiseScaleZ = MathHelper.clamp_float(a4, 1.0f, 6000.0f));
                break;
            }
            case 141: {
                f = a5 = (a3.field_175334_E.biomeScaleWeight = MathHelper.clamp_float(a4, 0.01f, 50.0f));
                break;
            }
            case 142: {
                f = a5 = (a3.field_175334_E.upperLimitScale = MathHelper.clamp_float(a4, 1.0f, 5000.0f));
                break;
            }
            case 143: {
                f = a5 = (a3.field_175334_E.lowerLimitScale = MathHelper.clamp_float(a4, 1.0f, 5000.0f));
                break;
            }
            case 144: {
                f = a5 = (a3.field_175334_E.biomeScaleOffset = MathHelper.clamp_float(a4, 1.0f, 20.0f));
                break;
            }
            case 145: {
                f = a5 = (a3.field_175334_E.depthNoiseScaleExponent = MathHelper.clamp_float(a4, 0.0f, 20.0f));
                break;
            }
            case 146: {
                f = a5 = (a3.field_175334_E.depthNoiseScaleZ = MathHelper.clamp_float(a4, 1.0f, 20.0f));
                break;
            }
            case 147: {
                a5 = a3.field_175334_E.mainNoiseScaleY = MathHelper.clamp_float(a4, 0.0f, 20.0f);
            }
            default: {
                f = a5;
            }
        }
        if (f != a4 && a4 != 0.0f) {
            ((GuiTextField)a3.field_175349_r.func_178061_c(a)).writeText(a3.func_175330_b(a, a5));
        }
        ((GuiSlider)a3.field_175349_r.func_178061_c(a - 132 + 100)).func_175218_a(a5, false);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a3;
        if (!guiCustomizeWorldScreen.field_175334_E.equals(guiCustomizeWorldScreen.field_175336_F)) {
            a3.func_175329_a(true);
        }
    }

    public String func_175323_a() {
        GuiCustomizeWorldScreen a;
        return a.field_175334_E.toString().replace("\n", "");
    }

    @Override
    private void handleMouseInput() {
        GuiCustomizeWorldScreen a;
        a.field_175346_u.enabled = a.field_175349_r.getSize() != 0;
        a.field_175352_x.enabled = a.field_175349_r.getSize() != a.field_175349_r.getScrollBarX() - 1;
        Object[] objectArray = new Object[2];
        objectArray[0] = a.field_175349_r.getSize() + 1;
        objectArray[1] = a.field_175349_r.getScrollBarX();
        a.field_175333_f = I18n.format("book.pageIndicator", objectArray);
        a.field_175341_a = a.field_175342_h[a.field_175349_r.getSize()];
        a.field_175345_v.enabled = a.field_175349_r.getSize() != a.field_175349_r.getScrollBarX() - 1;
    }

    private void func_181031_a(boolean a) {
        GuiCustomizeWorldScreen a2;
        a2.field_175351_y.visible = a;
        a2.field_175347_t.visible = a;
        a2.field_175345_v.enabled = !a;
        a2.field_175350_z.enabled = !a;
        a2.field_175346_u.enabled = !a;
        a2.field_175352_x.enabled = !a;
        a2.field_175344_w.enabled = a2.field_175340_C && !a;
        a2.field_175348_s.enabled = !a;
        a2.field_175349_r.func_181155_a(!a);
    }

    public void func_175325_f() throws IOException {
        GuiCustomizeWorldScreen a;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a;
        super.handleKeyboardInput();
        guiCustomizeWorldScreen.field_175349_r.bindAmountScrolled();
    }

    private void func_175329_a(boolean a) {
        GuiCustomizeWorldScreen a2;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a2;
        guiCustomizeWorldScreen.field_175340_C = a;
        guiCustomizeWorldScreen.field_175344_w.enabled = a;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiCustomizeWorldScreen a3;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a3;
        super.keyTyped(a, a2);
        if (guiCustomizeWorldScreen.field_175339_B == 0) {
            switch (a2) {
                case 200: {
                    a3.func_175327_a(1.0f);
                    return;
                }
                case 208: {
                    a3.func_175327_a(-1.0f);
                    return;
                }
            }
            a3.field_175349_r.func_178062_a(a, a2);
        }
    }

    public void func_175326_g() {
        GuiCustomizeWorldScreen a;
        int a2 = 0;
        int a3 = 0;
        if (a.field_175349_r != null) {
            GuiCustomizeWorldScreen guiCustomizeWorldScreen = a;
            a2 = guiCustomizeWorldScreen.field_175349_r.getSize();
            a3 = guiCustomizeWorldScreen.field_175349_r.getContentHeight();
        }
        a.field_175335_g = I18n.format("options.customizeTitle", new Object[0]);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a;
        guiCustomizeWorldScreen.field_175343_i.clear();
        a.field_175346_u = new GuiButton(302, 20, 5, 80, 20, I18n.format("createWorld.customize.custom.prev", new Object[0]));
        guiCustomizeWorldScreen.field_175343_i.add(a.field_175346_u);
        a.field_175352_x = new GuiButton(303, (int)(a.field_175352_x - 100), 5, 80, 20, I18n.format("createWorld.customize.custom.next", new Object[0]));
        a.field_175343_i.add(a.field_175352_x);
        a.field_175344_w = new GuiButton(304, (int)(a.field_175352_x / 2 - 187), (int)(a.field_175345_v - 27), 90, 20, I18n.format("createWorld.customize.custom.defaults", new Object[0]));
        a.field_175343_i.add(a.field_175344_w);
        a.field_175345_v = new GuiButton(301, (int)(a.field_175352_x / 2 - 92), (int)(a.field_175345_v - 27), 90, 20, I18n.format("createWorld.customize.custom.randomize", new Object[0]));
        a.field_175343_i.add(a.field_175345_v);
        a.field_175348_s = new GuiButton(305, (int)(a.field_175352_x / 2 + 3), (int)(a.field_175345_v - 27), 90, 20, I18n.format("createWorld.customize.custom.presets", new Object[0]));
        a.field_175343_i.add(a.field_175348_s);
        a.field_175350_z = new GuiButton(300, (int)(a.field_175352_x / 2 + 98), (int)(a.field_175345_v - 27), 90, 20, I18n.format("gui.done", new Object[0]));
        a.field_175343_i.add(a.field_175350_z);
        a.field_175344_w.enabled = a.field_175340_C;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a;
        guiCustomizeWorldScreen2.field_175351_y = new GuiButton(306, (int)(a.field_175352_x / 2 - 55), 160, 50, 20, I18n.format("gui.yes", new Object[0]));
        a.field_175351_y.visible = false;
        a.field_175343_i.add(a.field_175351_y);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen3 = a;
        guiCustomizeWorldScreen3.field_175347_t = new GuiButton(307, (int)(a.field_175352_x / 2 + 5), 160, 50, 20, I18n.format("gui.no", new Object[0]));
        a.field_175347_t.visible = false;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen4 = a;
        a.field_175343_i.add(guiCustomizeWorldScreen4.field_175347_t);
        if (guiCustomizeWorldScreen4.field_175339_B != 0) {
            GuiCustomizeWorldScreen guiCustomizeWorldScreen5 = a;
            guiCustomizeWorldScreen5.field_175351_y.visible = true;
            guiCustomizeWorldScreen5.field_175347_t.visible = true;
        }
        a.initGui();
        if (a2 != 0) {
            GuiCustomizeWorldScreen guiCustomizeWorldScreen6 = a;
            guiCustomizeWorldScreen6.field_175349_r.func_181156_c(a2);
            guiCustomizeWorldScreen6.field_175349_r.setSlotXBoundsFromLeft(a3);
            guiCustomizeWorldScreen6.handleMouseInput();
        }
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiCustomizeWorldScreen a4;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a4;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a4;
        guiCustomizeWorldScreen2();
        guiCustomizeWorldScreen2.field_175349_r.drawScreen((int)a3, (int)a2, (float)a);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen3 = a4;
        guiCustomizeWorldScreen2.drawCenteredString((FontRenderer)guiCustomizeWorldScreen2.field_175339_B, guiCustomizeWorldScreen3.field_175335_g, (int)(guiCustomizeWorldScreen3.field_175352_x / 2), 2, 0xFFFFFF);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen4 = a4;
        guiCustomizeWorldScreen2.drawCenteredString((FontRenderer)guiCustomizeWorldScreen2.field_175339_B, guiCustomizeWorldScreen4.field_175333_f, (int)(guiCustomizeWorldScreen4.field_175352_x / 2), 12, 0xFFFFFF);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen5 = a4;
        guiCustomizeWorldScreen.drawCenteredString((FontRenderer)guiCustomizeWorldScreen2.field_175339_B, guiCustomizeWorldScreen5.field_175341_a, (int)(guiCustomizeWorldScreen5.field_175352_x / 2), 22, 0xFFFFFF);
        super.drawScreen(n, (int)a2, (float)a);
        if (guiCustomizeWorldScreen.field_175339_B != 0) {
            GuiCustomizeWorldScreen guiCustomizeWorldScreen6 = a4;
            GuiCustomizeWorldScreen.drawRect(0, 0, (int)guiCustomizeWorldScreen6.field_175352_x, (int)guiCustomizeWorldScreen6.field_175345_v, Integer.MIN_VALUE);
            GuiCustomizeWorldScreen guiCustomizeWorldScreen7 = a4;
            GuiCustomizeWorldScreen guiCustomizeWorldScreen8 = a4;
            GuiCustomizeWorldScreen guiCustomizeWorldScreen9 = a4;
            GuiCustomizeWorldScreen guiCustomizeWorldScreen10 = a4;
            guiCustomizeWorldScreen9.drawHorizontalLine((int)(guiCustomizeWorldScreen9.field_175352_x / 2 - 91), (int)(guiCustomizeWorldScreen10.field_175352_x / 2 + 90), 99, -2039584);
            guiCustomizeWorldScreen9.drawHorizontalLine((int)(guiCustomizeWorldScreen10.field_175352_x / 2 - 91), (int)(a4.field_175352_x / 2 + 90), 185, -6250336);
            guiCustomizeWorldScreen9.drawVerticalLine((int)(guiCustomizeWorldScreen9.field_175352_x / 2 - 91), 99, 185, -2039584);
            guiCustomizeWorldScreen8.drawVerticalLine((int)(guiCustomizeWorldScreen9.field_175352_x / 2 + 90), 99, 185, -6250336);
            float a5 = 85.0f;
            float a6 = 180.0f;
            GlStateManager.disableAlpha();
            GlStateManager.disableCull();
            Tessellator a7 = Tessellator.getInstance();
            WorldRenderer a8 = a7.getWorldRenderer();
            ((Minecraft)((Object)guiCustomizeWorldScreen7.field_175350_z)).getTextureManager().deleteTexture((ResourceLocation)field_175342_h);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            float f2 = 32.0f;
            WorldRenderer worldRenderer = a8;
            GuiCustomizeWorldScreen guiCustomizeWorldScreen11 = a4;
            WorldRenderer worldRenderer2 = a8;
            worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer2.pos((double)(a4.field_175352_x / 2 - 90), 185.0, 0.0).tex(0.0, 2.65625).color(64, 64, 64, 64).noColor();
            a8.pos((double)(guiCustomizeWorldScreen11.field_175352_x / 2 + 90), 185.0, 0.0).tex(5.625, 2.65625).color(64, 64, 64, 64).noColor();
            worldRenderer.pos((double)(guiCustomizeWorldScreen11.field_175352_x / 2 + 90), 100.0, 0.0).tex(5.625, 0.0).color(64, 64, 64, 64).noColor();
            worldRenderer.pos((double)(a4.field_175352_x / 2 - 90), 100.0, 0.0).tex(0.0, 0.0).color(64, 64, 64, 64).noColor();
            a7.<clinit>();
            guiCustomizeWorldScreen7.drawCenteredString((FontRenderer)guiCustomizeWorldScreen8.field_175339_B, I18n.format("createWorld.customize.custom.confirmTitle", new Object[0]), (int)(a4.field_175352_x / 2), 105, 0xFFFFFF);
            GuiCustomizeWorldScreen guiCustomizeWorldScreen12 = a4;
            guiCustomizeWorldScreen12.drawCenteredString((FontRenderer)guiCustomizeWorldScreen12.field_175339_B, I18n.format("createWorld.customize.custom.confirm1", new Object[0]), (int)(a4.field_175352_x / 2), 125, 0xFFFFFF);
            GuiCustomizeWorldScreen guiCustomizeWorldScreen13 = a4;
            guiCustomizeWorldScreen13.drawCenteredString((FontRenderer)guiCustomizeWorldScreen13.field_175339_B, I18n.format("createWorld.customize.custom.confirm2", new Object[0]), (int)(a4.field_175352_x / 2), 135, 0xFFFFFF);
            GuiCustomizeWorldScreen guiCustomizeWorldScreen14 = a4;
            a4.field_175351_y.drawButton((Minecraft)((Object)guiCustomizeWorldScreen14.field_175350_z), (int)a3, (int)a2);
            guiCustomizeWorldScreen14.field_175347_t.drawButton((Minecraft)((Object)a4.field_175350_z), (int)a3, (int)a2);
        }
    }

    @Override
    public String getText(int a, String a2, float a3) {
        GuiCustomizeWorldScreen a4;
        return new StringBuilder().insert(0, a2).append(": ").append(a4.func_175330_b(a, a3)).toString();
    }

    private String func_175330_b(int a, float a2) {
        block9: {
            switch (a) {
                case 100: 
                case 101: 
                case 102: 
                case 103: 
                case 104: 
                case 107: 
                case 108: 
                case 110: 
                case 111: 
                case 132: 
                case 133: 
                case 134: 
                case 135: 
                case 136: 
                case 139: 
                case 140: 
                case 142: 
                case 143: {
                    while (false) {
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = Float.valueOf(a2);
                    return String.format("%5.3f", objectArray);
                }
                case 105: 
                case 106: 
                case 109: 
                case 112: 
                case 113: 
                case 114: 
                case 115: 
                case 137: 
                case 138: 
                case 141: 
                case 144: 
                case 145: 
                case 146: 
                case 147: {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = Float.valueOf(a2);
                    return String.format("%2.3f", objectArray);
                }
                default: {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = (int)a2;
                    return String.format("%d", objectArray);
                }
                case 162: {
                    if (!(a2 < 0.0f)) break block9;
                }
            }
            return I18n.format("gui.all", new Object[0]);
        }
        if ((int)a2 >= BiomeGenBase.mesaPlateau.fillerBlockMetadata) {
            BiomeGenBase a3 = BiomeGenBase.getBiomeGenArray()[(int)a2 + 2];
            if (a3 != null) {
                return a3.biomeName;
            }
            return "?";
        }
        BiomeGenBase a4 = BiomeGenBase.getBiomeGenArray()[(int)a2];
        if (a4 != null) {
            return a4.biomeName;
        }
        return "?";
    }

    /*
     * WARNING - void declaration
     */
    private void func_175322_b(int n) {
        GuiCustomizeWorldScreen a;
        void a2;
        a.field_175339_B = a2;
        a.func_181031_a(true);
    }

    public void func_175324_a(String a) {
        ChunkProviderSettings$Factory chunkProviderSettings$Factory;
        if (a != null && a.length() != 0) {
            a.field_175334_E = ChunkProviderSettings$Factory.jsonToFactory(a);
            return;
        }
        chunkProviderSettings$Factory.func_177863_a();
        a.field_175334_E = chunkProviderSettings$Factory;
    }

    /*
     * WARNING - void declaration
     */
    public GuiCustomizeWorldScreen(GuiScreen guiScreen, String string) {
        void a;
        void a2;
        ChunkProviderSettings$Factory chunkProviderSettings$Factory;
        GuiCustomizeWorldScreen a3;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a3;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a3;
        guiCustomizeWorldScreen2.field_175335_g = "Customize World Settings";
        guiCustomizeWorldScreen2.field_175333_f = "Page 1 of 3";
        guiCustomizeWorldScreen.field_175341_a = "Basic Settings";
        guiCustomizeWorldScreen.field_175342_h = new String[4];
        GuiCustomizeWorldScreen guiCustomizeWorldScreen3 = a3;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen4 = a3;
        a3.field_175340_C = false;
        guiCustomizeWorldScreen4.field_175339_B = 0;
        guiCustomizeWorldScreen4.field_175338_A = false;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen5 = a3;
        guiCustomizeWorldScreen4.field_175332_D = new GuiCustomizeWorldScreen$1(a3);
        GuiCustomizeWorldScreen guiCustomizeWorldScreen6 = a3;
        chunkProviderSettings$Factory.func_177863_a();
        guiCustomizeWorldScreen3.field_175336_F = chunkProviderSettings$Factory;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen7 = a3;
        guiCustomizeWorldScreen3.random = new Random();
        guiCustomizeWorldScreen3.field_175343_i = (GuiCreateWorld)a2;
        a3.func_175324_a((String)a);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        block19: {
            if (!a.enabled) break block19;
            switch (a.width) {
                case 300: {
                    v0 = a;
                    while (false) {
                    }
                    v0.field_175343_i.field_146328_H = v0.field_175334_E.toString();
                    v0.field_175350_z.displayGuiScreen(a.field_175343_i);
                    return;
                }
                case 301: {
                    v1 = a = 0;
                    while (v1 < a.field_175349_r.func_178057_f()) {
                        a = a.field_175349_r.getListEntry(a);
                        a = a.func_178022_a();
                        if (!(a instanceof GuiButton)) ** GOTO lbl26
                        a /* !! */  = (GuiButton)a;
                        if (a /* !! */  instanceof GuiSlider) {
                            a = ((GuiSlider)a /* !! */ ).func_175217_d() * (0.75f + a.random.nextFloat() * 0.5f) + (a.random.nextFloat() * 0.1f - 0.05f);
                            ((GuiSlider)a /* !! */ ).func_175219_a(MathHelper.clamp_float(a, 0.0f, 1.0f));
                            v2 = a;
                        } else {
                            if (a /* !! */  instanceof GuiListButton) {
                                ((GuiListButton)a /* !! */ ).func_175212_b(a.random.nextBoolean());
                            }
lbl26:
                            // 4 sources

                            v2 = a;
                        }
                        a /* !! */  = v2.func_178021_b();
                        if (a /* !! */  instanceof GuiButton) {
                            v3 /* !! */  = a /* !! */  = a /* !! */ ;
                            if (a /* !! */  instanceof GuiSlider) {
                                a = ((GuiSlider)v3 /* !! */ ).func_175217_d() * (0.75f + a.random.nextFloat() * 0.5f) + (a.random.nextFloat() * 0.1f - 0.05f);
                                ((GuiSlider)a /* !! */ ).func_175219_a(MathHelper.clamp_float(a, 0.0f, 1.0f));
                            } else if (v3 /* !! */  instanceof GuiListButton) {
                                ((GuiListButton)a /* !! */ ).func_175212_b(a.random.nextBoolean());
                            }
                        }
                        v1 = ++a;
                    }
                    return;
                }
                case 302: {
                    v4 = a;
                    v4.field_175349_r.func_178055_t();
                    v4.handleMouseInput();
                    return;
                }
                case 303: {
                    v5 = a;
                    v5.field_175349_r.func_178064_i();
                    v5.handleMouseInput();
                    return;
                }
                case 304: {
                    if (!a.field_175340_C) break;
                    a.func_175322_b(304);
                    return;
                }
                case 305: {
                    a.field_175350_z.displayGuiScreen(new GuiScreenCustomizePresets(a));
                    return;
                }
                case 306: {
                    a.func_175328_i();
                    return;
                }
                case 307: {
                    a.field_175339_B = 0;
                    a.func_175328_i();
                }
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void onTick(int a, float a2) {
        GuiCustomizeWorldScreen a3;
        int n;
        block73: {
            switch (a) {
                case 100: {
                    a3.field_175334_E.biomeDepthWeight = a2;
                    n = a;
                    break block73;
                }
                case 101: {
                    a3.field_175334_E.stretchY = a2;
                    n = a;
                    break block73;
                }
                case 102: {
                    a3.field_175334_E.heightScale = a2;
                    n = a;
                    break block73;
                }
                case 103: {
                    a3.field_175334_E.coordinateScale = a2;
                    n = a;
                    break block73;
                }
                case 104: {
                    a3.field_175334_E.baseSize = a2;
                    n = a;
                    break block73;
                }
                case 105: {
                    a3.field_175334_E.depthNoiseScaleX = a2;
                    n = a;
                    break block73;
                }
                case 106: {
                    a3.field_175334_E.mainNoiseScaleX = a2;
                    n = a;
                    break block73;
                }
                case 107: {
                    a3.field_175334_E.biomeDepthOffset = a2;
                    n = a;
                    break block73;
                }
                case 108: {
                    a3.field_175334_E.mainNoiseScaleZ = a2;
                    n = a;
                    break block73;
                }
                case 109: {
                    a3.field_175334_E.biomeScaleWeight = a2;
                    n = a;
                    break block73;
                }
                case 110: {
                    a3.field_175334_E.upperLimitScale = a2;
                    n = a;
                    break block73;
                }
                case 111: {
                    a3.field_175334_E.lowerLimitScale = a2;
                    n = a;
                    break block73;
                }
                case 112: {
                    a3.field_175334_E.biomeScaleOffset = a2;
                    n = a;
                    break block73;
                }
                case 113: {
                    a3.field_175334_E.depthNoiseScaleExponent = a2;
                    n = a;
                    break block73;
                }
                case 114: {
                    a3.field_175334_E.depthNoiseScaleZ = a2;
                    n = a;
                    break block73;
                }
                case 115: {
                    a3.field_175334_E.mainNoiseScaleY = a2;
                }
                default: {
                    break;
                }
                case 157: {
                    a3.field_175334_E.graniteCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 158: {
                    a3.field_175334_E.coalCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 159: {
                    a3.field_175334_E.waterLakeChance = (int)a2;
                    n = a;
                    break block73;
                }
                case 160: {
                    a3.field_175334_E.redstoneMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 162: {
                    a3.field_175334_E.andesiteSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 163: {
                    a3.field_175334_E.dirtSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 164: {
                    a3.field_175334_E.diamondMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 165: {
                    a3.field_175334_E.ironCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 166: {
                    a3.field_175334_E.goldCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 167: {
                    a3.field_175334_E.dioriteMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 168: {
                    a3.field_175334_E.fixedBiome = (int)a2;
                    n = a;
                    break block73;
                }
                case 169: {
                    a3.field_175334_E.gravelCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 170: {
                    a3.field_175334_E.dioriteCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 171: {
                    a3.field_175334_E.lapisCenterHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 172: {
                    a3.field_175334_E.gravelSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 173: {
                    a3.field_175334_E.lavaLakeChance = (int)a2;
                    n = a;
                    break block73;
                }
                case 174: {
                    a3.field_175334_E.lapisSpread = (int)a2;
                    n = a;
                    break block73;
                }
                case 175: {
                    a3.field_175334_E.andesiteMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 176: {
                    a3.field_175334_E.redstoneCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 177: {
                    a3.field_175334_E.ironMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 178: {
                    a3.field_175334_E.biomeSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 179: {
                    a3.field_175334_E.goldMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 180: {
                    a3.field_175334_E.gravelMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 181: {
                    a3.field_175334_E.lapisSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 182: {
                    a3.field_175334_E.goldMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 183: {
                    a3.field_175334_E.redstoneMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 184: {
                    a3.field_175334_E.coalSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 185: {
                    a3.field_175334_E.diamondMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 186: {
                    a3.field_175334_E.goldSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 187: {
                    a3.field_175334_E.andesiteCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 189: {
                    a3.field_175334_E.diamondCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 190: {
                    a3.field_175334_E.riverSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 191: {
                    a3.field_175334_E.gravelMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 192: {
                    a3.field_175334_E.graniteSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 193: {
                    a3.field_175334_E.dirtCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 194: {
                    a3.field_175334_E.lapisCount = (int)a2;
                    n = a;
                    break block73;
                }
                case 195: {
                    a3.field_175334_E.graniteMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 196: {
                    a3.field_175334_E.andesiteMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 197: {
                    a3.field_175334_E.seaLevel = (int)a2;
                    n = a;
                    break block73;
                }
                case 198: {
                    a3.field_175334_E.dirtMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 199: {
                    a3.field_175334_E.dungeonChance = (int)a2;
                    n = a;
                    break block73;
                }
                case 200: {
                    a3.field_175334_E.redstoneSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 201: {
                    a3.field_175334_E.ironMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 202: {
                    a3.field_175334_E.coalMaxHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 203: {
                    a3.field_175334_E.coalMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 204: {
                    a3.field_175334_E.dirtMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 205: {
                    a3.field_175334_E.dioriteMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 206: {
                    a3.field_175334_E.diamondSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 207: {
                    a3.field_175334_E.ironSize = (int)a2;
                    n = a;
                    break block73;
                }
                case 208: {
                    a3.field_175334_E.graniteMinHeight = (int)a2;
                    n = a;
                    break block73;
                }
                case 209: {
                    a3.field_175334_E.dioriteSize = (int)a2;
                }
            }
            n = a;
        }
        if (n >= 100) {
            if (a < 116) {
                Gui a4 = a3.field_175349_r.func_178061_c(a - 100 + 132);
                if (a4 != null) {
                    ((GuiTextField)a4).writeText(a3.func_175330_b(a, a2));
                }
            }
        }
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a3;
        if (!guiCustomizeWorldScreen.field_175334_E.equals(guiCustomizeWorldScreen.field_175336_F)) {
            a3.func_175329_a(true);
        }
    }

    private void func_175327_a(float a) {
        block3: {
            Gui gui;
            float a2;
            GuiCustomizeWorldScreen a3;
            block6: {
                Gui a4;
                block5: {
                    block4: {
                        a4 = a3.field_175349_r.func_178056_g();
                        if (!(a4 instanceof GuiTextField)) break block3;
                        a2 = a;
                        if (!GuiScreen.doesGuiPauseGame()) break block4;
                        a2 = a * 0.1f;
                        if (!GuiScreen.isAltKeyDown()) break block5;
                        a2 *= 0.1f;
                        gui = a4;
                        break block6;
                    }
                    if (GuiScreen.isAltKeyDown()) {
                        a2 = a * 10.0f;
                        if (GuiScreen.isShiftKeyDown()) {
                            a2 *= 10.0f;
                        }
                    }
                }
                gui = a4;
            }
            GuiTextField a5 = (GuiTextField)gui;
            Float a6 = Floats.tryParse((String)a5.getText());
            if (a6 != null) {
                a6 = Float.valueOf(a6.floatValue() + a2);
                int a7 = a5.getMaxStringLength();
                GuiTextField guiTextField = a5;
                String a8 = a3.func_175330_b(guiTextField.getMaxStringLength(), a6.floatValue());
                guiTextField.writeText(a8);
                a3.func_175319_a(a7, a8);
            }
        }
    }

    @Override
    public void func_175321_a(int a, boolean a2) {
        GuiCustomizeWorldScreen guiCustomizeWorldScreen;
        GuiCustomizeWorldScreen a3;
        switch (a) {
            case 148: {
                while (false) {
                }
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useVillages = a2;
                break;
            }
            case 149: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useMineShafts = a2;
                break;
            }
            case 150: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useMonuments = a2;
                break;
            }
            case 151: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useLavaOceans = a2;
                break;
            }
            case 152: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useCaves = a2;
                break;
            }
            case 153: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useLavaLakes = a2;
                break;
            }
            case 154: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useTemples = a2;
                break;
            }
            case 155: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useStrongholds = a2;
                break;
            }
            case 156: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useWaterLakes = a2;
                break;
            }
            case 161: {
                guiCustomizeWorldScreen = a3;
                a3.field_175334_E.useRavines = a2;
                break;
            }
            case 210: {
                a3.field_175334_E.useDungeons = a2;
            }
            default: {
                guiCustomizeWorldScreen = a3;
            }
        }
        if (!guiCustomizeWorldScreen.field_175334_E.equals(a3.field_175336_F)) {
            a3.func_175329_a(true);
        }
    }

    @Override
    public void mouseReleased(int a, int a2, int a3) throws IOException {
        GuiCustomizeWorldScreen a4;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a4;
        super.mouseClicked(a, a2, a3);
        if (guiCustomizeWorldScreen.field_175339_B == 0 && !a4.field_175338_A) {
            a4.field_175349_r.mouseClicked(a, a2, a3);
        }
    }

    private void func_175331_h() {
        GuiCustomizeWorldScreen a;
        GuiCustomizeWorldScreen guiCustomizeWorldScreen = a;
        guiCustomizeWorldScreen.field_175334_E();
        guiCustomizeWorldScreen.initGui();
        guiCustomizeWorldScreen.func_175329_a(false);
    }

    private void func_175328_i() throws IOException {
        GuiCustomizeWorldScreen a;
        switch (a.field_175339_B) {
            case 300: {
                GuiCustomizeWorldScreen guiCustomizeWorldScreen = a;
                while (false) {
                }
                guiCustomizeWorldScreen.actionPerformed((GuiListButton)guiCustomizeWorldScreen.field_175349_r.func_178061_c(300));
                GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a;
                break;
            }
            case 304: {
                a.func_175331_h();
            }
            default: {
                GuiCustomizeWorldScreen guiCustomizeWorldScreen2 = a;
            }
        }
        guiCustomizeWorldScreen2.field_175339_B = 0;
        a.field_175338_A = true;
        a.func_181031_a(false);
    }
}

