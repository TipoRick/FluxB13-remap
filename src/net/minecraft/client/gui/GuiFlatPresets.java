/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.BlockTallGrass$EnumType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCreateFlatWorld;
import net.minecraft.client.gui.GuiFlatPresets$LayerItem;
import net.minecraft.client.gui.GuiFlatPresets$ListSlot;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.world.biome.BiomeGenBase;
import net.minecraft.world.gen.FlatGeneratorInfo;
import net.minecraft.world.gen.FlatLayerInfo;
import org.lwjgl.input.Keyboard;

public class GuiFlatPresets
extends GuiScreen {
    private GuiTextField field_146433_u;
    private final GuiCreateFlatWorld parentScreen;
    private GuiButton field_146434_t;
    private GuiFlatPresets$ListSlot field_146435_s;
    private static final List FLAT_WORLD_PRESETS;
    private String presetsTitle;
    private String presetsShare;
    private String field_146436_r;

    private static void func_146425_a(String a, Item a2, BiomeGenBase a3, FlatLayerInfo ... a4) {
        GuiFlatPresets.func_175354_a(a, a2, 0, a3, null, a4);
    }

    @Override
    public void initGui() {
        GuiFlatPresets a;
        GuiFlatPresets guiFlatPresets = a;
        guiFlatPresets.field_146433_u.setCursorPositionEnd();
        super.handleInput();
    }

    @Override
    public void handleMouseInput() {
        GuiFlatPresets a;
        boolean a2;
        a.field_146434_t.enabled = a2 = a.func_146430_p();
    }

    private static void func_146421_a(String a, Item a2, BiomeGenBase a3, List a4, FlatLayerInfo ... a5) {
        GuiFlatPresets.func_175354_a(a, a2, 0, a3, a4, a5);
    }

    public static GuiTextField access$600(GuiFlatPresets a) {
        return a.field_146433_u;
    }

    public static void onGuiClosed() {
        FLAT_WORLD_PRESETS = Lists.newArrayList();
        String[] stringArray = new String[1];
        stringArray[0] = "village";
        FlatLayerInfo[] flatLayerInfoArray = new FlatLayerInfo[3];
        flatLayerInfoArray[0] = new FlatLayerInfo(1, Blocks.grass);
        flatLayerInfoArray[1] = new FlatLayerInfo(2, Blocks.hardened_clay);
        flatLayerInfoArray[2] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146421_a("Classic Flat", Item.getItemFromBlock(Blocks.grass), BiomeGenBase.mushroomIsland, Arrays.asList(stringArray), flatLayerInfoArray);
        String[] stringArray2 = new String[5];
        stringArray2[0] = "biome_1";
        stringArray2[1] = "dungeon";
        stringArray2[2] = "decoration";
        stringArray2[3] = "stronghold";
        stringArray2[4] = "mineshaft";
        FlatLayerInfo[] flatLayerInfoArray2 = new FlatLayerInfo[4];
        flatLayerInfoArray2[0] = new FlatLayerInfo(1, Blocks.grass);
        flatLayerInfoArray2[1] = new FlatLayerInfo(5, Blocks.hardened_clay);
        flatLayerInfoArray2[2] = new FlatLayerInfo(230, Blocks.torch);
        flatLayerInfoArray2[3] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146421_a("Tunnelers' Dream", Item.getItemFromBlock(Blocks.torch), BiomeGenBase.desertHills, Arrays.asList(stringArray2), flatLayerInfoArray2);
        String[] stringArray3 = new String[2];
        stringArray3[0] = "biome_1";
        stringArray3[1] = "oceanmonument";
        FlatLayerInfo[] flatLayerInfoArray3 = new FlatLayerInfo[5];
        flatLayerInfoArray3[0] = new FlatLayerInfo(90, Blocks.lava);
        flatLayerInfoArray3[1] = new FlatLayerInfo(5, Blocks.sand);
        flatLayerInfoArray3[2] = new FlatLayerInfo(5, Blocks.hardened_clay);
        flatLayerInfoArray3[3] = new FlatLayerInfo(5, Blocks.torch);
        flatLayerInfoArray3[4] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146421_a("Water World", Items.coal, BiomeGenBase.coldTaigaHills, Arrays.asList(stringArray3), flatLayerInfoArray3);
        String[] stringArray4 = new String[8];
        stringArray4[0] = "village";
        stringArray4[1] = "biome_1";
        stringArray4[2] = "decoration";
        stringArray4[3] = "stronghold";
        stringArray4[4] = "mineshaft";
        stringArray4[5] = "dungeon";
        stringArray4[6] = "lake";
        stringArray4[7] = "lava_lake";
        FlatLayerInfo[] flatLayerInfoArray4 = new FlatLayerInfo[4];
        flatLayerInfoArray4[0] = new FlatLayerInfo(1, Blocks.grass);
        flatLayerInfoArray4[1] = new FlatLayerInfo(3, Blocks.hardened_clay);
        flatLayerInfoArray4[2] = new FlatLayerInfo(59, Blocks.torch);
        flatLayerInfoArray4[3] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_175354_a("Overworld", Item.getItemFromBlock(Blocks.tallgrass), BlockTallGrass$EnumType.DEAD_BUSH.getMeta(), BiomeGenBase.mushroomIsland, Arrays.asList(stringArray4), flatLayerInfoArray4);
        String[] stringArray5 = new String[2];
        stringArray5[0] = "village";
        stringArray5[1] = "biome_1";
        FlatLayerInfo[] flatLayerInfoArray5 = new FlatLayerInfo[5];
        flatLayerInfoArray5[0] = new FlatLayerInfo(1, Blocks.nether_brick_fence);
        flatLayerInfoArray5[1] = new FlatLayerInfo(1, Blocks.grass);
        flatLayerInfoArray5[2] = new FlatLayerInfo(3, Blocks.hardened_clay);
        flatLayerInfoArray5[3] = new FlatLayerInfo(59, Blocks.torch);
        flatLayerInfoArray5[4] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146421_a("Snowy Kingdom", Item.getItemFromBlock(Blocks.nether_brick_fence), BiomeGenBase.river, Arrays.asList(stringArray5), flatLayerInfoArray5);
        String[] stringArray6 = new String[2];
        stringArray6[0] = "village";
        stringArray6[1] = "biome_1";
        FlatLayerInfo[] flatLayerInfoArray6 = new FlatLayerInfo[3];
        flatLayerInfoArray6[0] = new FlatLayerInfo(1, Blocks.grass);
        flatLayerInfoArray6[1] = new FlatLayerInfo(3, Blocks.hardened_clay);
        flatLayerInfoArray6[2] = new FlatLayerInfo(2, Blocks.barrier);
        GuiFlatPresets.func_146421_a("Bottomless Pit", Items.apple, BiomeGenBase.mushroomIsland, Arrays.asList(stringArray6), flatLayerInfoArray6);
        String[] stringArray7 = new String[6];
        stringArray7[0] = "village";
        stringArray7[1] = "biome_1";
        stringArray7[2] = "decoration";
        stringArray7[3] = "stronghold";
        stringArray7[4] = "mineshaft";
        stringArray7[5] = "dungeon";
        FlatLayerInfo[] flatLayerInfoArray7 = new FlatLayerInfo[4];
        flatLayerInfoArray7[0] = new FlatLayerInfo(8, Blocks.sand);
        flatLayerInfoArray7[1] = new FlatLayerInfo(52, Blocks.gold_block);
        flatLayerInfoArray7[2] = new FlatLayerInfo(3, Blocks.torch);
        flatLayerInfoArray7[3] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146421_a("Desert", Item.getItemFromBlock(Blocks.sand), BiomeGenBase.deepOcean, Arrays.asList(stringArray7), flatLayerInfoArray7);
        FlatLayerInfo[] flatLayerInfoArray8 = new FlatLayerInfo[3];
        flatLayerInfoArray8[0] = new FlatLayerInfo(52, Blocks.gold_block);
        flatLayerInfoArray8[1] = new FlatLayerInfo(3, Blocks.torch);
        flatLayerInfoArray8[2] = new FlatLayerInfo(1, Blocks.wooden_button);
        GuiFlatPresets.func_146425_a("Redstone Ready", Items.sign, BiomeGenBase.deepOcean, flatLayerInfoArray8);
    }

    private boolean func_146430_p() {
        block3: {
            block2: {
                GuiFlatPresets a;
                if (a.field_146435_s.field_148175_k > -1 && a.field_146435_s.field_148175_k < FLAT_WORLD_PRESETS.size()) break block2;
                if (a.field_146433_u.getText().length() <= 1) break block3;
            }
            return true;
        }
        return false;
    }

    public static GuiFlatPresets$ListSlot access$500(GuiFlatPresets a) {
        return a.field_146435_s;
    }

    /*
     * WARNING - void declaration
     */
    private static void func_175354_a(String a, Item a2, int a3, BiomeGenBase a4, List a5, FlatLayerInfo ... a6) {
        int a7;
        FlatGeneratorInfo a8 = new FlatGeneratorInfo();
        int n = a7 = a6.length - 1;
        while (n >= 0) {
            a8.getFlatLayers().add(a6[a7--]);
            n = a7;
        }
        FlatGeneratorInfo flatGeneratorInfo = a8;
        flatGeneratorInfo.setBiome(a4.fillerBlockMetadata);
        flatGeneratorInfo.func_82645_d();
        if (a5 != null) {
            Iterator iterator;
            Iterator iterator2 = iterator = a5.iterator();
            while (iterator2.hasNext()) {
                void a9;
                String string = (String)iterator.next();
                iterator2 = iterator;
                a8.getWorldFeatures().put(a9, Maps.newHashMap());
            }
        }
        FLAT_WORLD_PRESETS.add(new GuiFlatPresets$LayerItem(a2, a3, a, a8.toString()));
    }

    public static List access$400() {
        return FLAT_WORLD_PRESETS;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiFlatPresets a4;
        GuiFlatPresets guiFlatPresets = a4;
        GuiFlatPresets guiFlatPresets2 = a4;
        guiFlatPresets2();
        guiFlatPresets2.field_146435_s.drawScreen((int)a3, (int)a2, (float)a);
        GuiFlatPresets guiFlatPresets3 = a4;
        guiFlatPresets2.drawCenteredString(guiFlatPresets2.fontRendererObj, guiFlatPresets3.presetsTitle, guiFlatPresets3.eventButton / 2, 8, 0xFFFFFF);
        guiFlatPresets2.drawString(guiFlatPresets2.fontRendererObj, a4.field_146436_r, 50, 30, 0xA0A0A0);
        guiFlatPresets.drawString(guiFlatPresets2.fontRendererObj, a4.presetsShare, 50, 70, 0xA0A0A0);
        guiFlatPresets.field_146433_u.drawTextBox();
        super.drawScreen(n, (int)a2, (float)a);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        GuiFlatPresets a4;
        GuiFlatPresets guiFlatPresets = a4;
        guiFlatPresets.field_146433_u.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiFlatPresets a3;
        if (!a3.field_146433_u.textboxKeyTyped(a, a2)) {
            super.keyTyped(a, a2);
        }
    }

    @Override
    public void updateScreen() {
        GuiFlatPresets a;
        a.buttonList.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        a.presetsTitle = I18n.format("createWorld.customize.presets.title", new Object[0]);
        a.field_146436_r = I18n.format("createWorld.customize.presets.share", new Object[0]);
        a.presetsShare = I18n.format("createWorld.customize.presets.list", new Object[0]);
        GuiFlatPresets guiFlatPresets = a;
        GuiFlatPresets guiFlatPresets2 = a;
        guiFlatPresets2.field_146433_u = new GuiTextField(2, a.fontRendererObj, 50, 40, a.eventButton - 100, 20);
        guiFlatPresets.field_146435_s = new GuiFlatPresets$ListSlot(a);
        a.field_146433_u.moveCursorBy(1230);
        guiFlatPresets.field_146433_u.writeText(a.parentScreen.func_146384_e());
        a.field_146434_t = new GuiButton(0, a.eventButton / 2 - 155, a.width - 28, 150, 20, I18n.format("createWorld.customize.presets.select", new Object[0]));
        guiFlatPresets.buttonList.add(a.field_146434_t);
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 + 5, a.width - 28, 150, 20, I18n.format("gui.cancel", new Object[0])));
        a.handleMouseInput();
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        GuiFlatPresets a2;
        if (a.width == 0 && a2.func_146430_p()) {
            GuiFlatPresets guiFlatPresets = a2;
            a2.parentScreen.func_146383_a(guiFlatPresets.field_146433_u.getText());
            ((Minecraft)((Object)guiFlatPresets.field_146434_t)).displayGuiScreen(a2.parentScreen);
            return;
        }
        if (a.width == 1) {
            GuiFlatPresets guiFlatPresets = a2;
            ((Minecraft)((Object)guiFlatPresets.field_146434_t)).displayGuiScreen(guiFlatPresets.parentScreen);
        }
    }

    public void func_146426_g() throws IOException {
        GuiFlatPresets a;
        GuiFlatPresets guiFlatPresets = a;
        super.handleKeyboardInput();
        guiFlatPresets.field_146435_s.bindAmountScrolled();
    }

    public GuiFlatPresets(GuiCreateFlatWorld guiCreateFlatWorld) {
        GuiFlatPresets a;
        a.parentScreen = guiCreateFlatWorld;
    }

    static {
        Keyboard.enableRepeatEvents((boolean)false);
    }
}

