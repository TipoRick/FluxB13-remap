/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.input.Keyboard
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiCustomizeWorldScreen;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiScreenCustomizePresets$Info;
import net.minecraft.client.gui.GuiScreenCustomizePresets$ListPreset;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.gen.ChunkProviderSettings$Factory;
import org.lwjgl.input.Keyboard;

public class GuiScreenCustomizePresets
extends GuiScreen {
    private GuiScreenCustomizePresets$ListPreset field_175311_g;
    private GuiButton field_175316_h;
    private String field_175315_a;
    public String field_175313_s;
    private String field_175312_t;
    private GuiCustomizeWorldScreen field_175314_r;
    private static final List field_175310_f;
    private GuiTextField field_175317_i;

    /*
     * WARNING - void declaration
     */
    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        void a;
        void a2;
        void a3;
        GuiScreenCustomizePresets a4;
        GuiScreenCustomizePresets guiScreenCustomizePresets = a4;
        guiScreenCustomizePresets.field_175317_i.mouseClicked((int)a3, (int)a2, (int)a);
        super.mouseClicked(n, (int)a2, (int)a);
    }

    @Override
    public void initGui() {
        GuiScreenCustomizePresets a;
        a.buttonList.clear();
        Keyboard.enableRepeatEvents((boolean)true);
        a.field_175313_s = I18n.format("createWorld.customize.custom.presets.title", new Object[0]);
        a.field_175315_a = I18n.format("createWorld.customize.presets.share", new Object[0]);
        a.field_175312_t = I18n.format("createWorld.customize.presets.list", new Object[0]);
        GuiScreenCustomizePresets guiScreenCustomizePresets = a;
        GuiScreenCustomizePresets guiScreenCustomizePresets2 = a;
        guiScreenCustomizePresets2.field_175317_i = new GuiTextField(2, a.fontRendererObj, 50, 40, a.eventButton - 100, 20);
        guiScreenCustomizePresets.field_175311_g = new GuiScreenCustomizePresets$ListPreset(a);
        a.field_175317_i.moveCursorBy(2000);
        guiScreenCustomizePresets.field_175317_i.writeText(a.field_175314_r.func_175323_a());
        a.field_175316_h = new GuiButton(0, a.eventButton / 2 - 102, a.width - 27, 100, 20, I18n.format("createWorld.customize.presets.select", new Object[0]));
        guiScreenCustomizePresets.buttonList.add(a.field_175316_h);
        a.buttonList.add(new GuiButton(1, a.eventButton / 2 + 3, a.width - 27, 100, 20, I18n.format("gui.cancel", new Object[0])));
        a.updateScreen();
    }

    @Override
    public void handleMouseInput() {
        GuiScreenCustomizePresets a;
        GuiScreenCustomizePresets guiScreenCustomizePresets = a;
        guiScreenCustomizePresets.field_175317_i.setCursorPositionEnd();
        super.handleInput();
    }

    public static void onGuiClosed() {
        field_175310_f = Lists.newArrayList();
        ChunkProviderSettings$Factory a = ChunkProviderSettings$Factory.jsonToFactory("{ \"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":8.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":0.5, \"biomeScaleWeight\":2.0, \"biomeScaleOffset\":0.375, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":255 }");
        ResourceLocation a2 = new ResourceLocation("textures/gui/presets/water.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.waterWorld", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":3000.0, \"heightScale\":6000.0, \"upperLimitScale\":250.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }");
        a2 = new ResourceLocation("textures/gui/presets/isles.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.isleLand", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":5000.0, \"mainNoiseScaleY\":1000.0, \"mainNoiseScaleZ\":5000.0, \"baseSize\":8.5, \"stretchY\":5.0, \"biomeDepthWeight\":2.0, \"biomeDepthOffset\":1.0, \"biomeScaleWeight\":4.0, \"biomeScaleOffset\":1.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }");
        a2 = new ResourceLocation("textures/gui/presets/delight.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.caveDelight", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":738.41864, \"heightScale\":157.69133, \"upperLimitScale\":801.4267, \"lowerLimitScale\":1254.1643, \"depthNoiseScaleX\":374.93652, \"depthNoiseScaleZ\":288.65228, \"depthNoiseScaleExponent\":1.2092624, \"mainNoiseScaleX\":1355.9908, \"mainNoiseScaleY\":745.5343, \"mainNoiseScaleZ\":1183.464, \"baseSize\":1.8758626, \"stretchY\":1.7137525, \"biomeDepthWeight\":1.7553768, \"biomeDepthOffset\":3.4701107, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":2.535211, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":63 }");
        a2 = new ResourceLocation("textures/gui/presets/madness.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.mountains", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":1000.0, \"mainNoiseScaleY\":3000.0, \"mainNoiseScaleZ\":1000.0, \"baseSize\":8.5, \"stretchY\":10.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":20 }");
        a2 = new ResourceLocation("textures/gui/presets/drought.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.drought", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":2.0, \"lowerLimitScale\":64.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":false, \"seaLevel\":6 }");
        a2 = new ResourceLocation("textures/gui/presets/chaos.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.caveChaos", new Object[0]), a2, a));
        a = ChunkProviderSettings$Factory.jsonToFactory("{\"coordinateScale\":684.412, \"heightScale\":684.412, \"upperLimitScale\":512.0, \"lowerLimitScale\":512.0, \"depthNoiseScaleX\":200.0, \"depthNoiseScaleZ\":200.0, \"depthNoiseScaleExponent\":0.5, \"mainNoiseScaleX\":80.0, \"mainNoiseScaleY\":160.0, \"mainNoiseScaleZ\":80.0, \"baseSize\":8.5, \"stretchY\":12.0, \"biomeDepthWeight\":1.0, \"biomeDepthOffset\":0.0, \"biomeScaleWeight\":1.0, \"biomeScaleOffset\":0.0, \"useCaves\":true, \"useDungeons\":true, \"dungeonChance\":8, \"useStrongholds\":true, \"useVillages\":true, \"useMineShafts\":true, \"useTemples\":true, \"useRavines\":true, \"useWaterLakes\":true, \"waterLakeChance\":4, \"useLavaLakes\":true, \"lavaLakeChance\":80, \"useLavaOceans\":true, \"seaLevel\":40 }");
        a2 = new ResourceLocation("textures/gui/presets/luck.png");
        field_175310_f.add(new GuiScreenCustomizePresets$Info(I18n.format("createWorld.customize.custom.preset.goodLuck", new Object[0]), a2, a));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public void drawScreen(int n, int n2, float f) {
        void a;
        void a2;
        void a3;
        GuiScreenCustomizePresets a4;
        GuiScreenCustomizePresets guiScreenCustomizePresets = a4;
        GuiScreenCustomizePresets guiScreenCustomizePresets2 = a4;
        guiScreenCustomizePresets2();
        guiScreenCustomizePresets2.field_175311_g.drawScreen((int)a3, (int)a2, (float)a);
        GuiScreenCustomizePresets guiScreenCustomizePresets3 = a4;
        guiScreenCustomizePresets2.drawCenteredString(guiScreenCustomizePresets2.fontRendererObj, guiScreenCustomizePresets3.field_175313_s, guiScreenCustomizePresets3.eventButton / 2, 8, 0xFFFFFF);
        guiScreenCustomizePresets2.drawString(guiScreenCustomizePresets2.fontRendererObj, a4.field_175315_a, 50, 30, 0xA0A0A0);
        guiScreenCustomizePresets.drawString(guiScreenCustomizePresets2.fontRendererObj, a4.field_175312_t, 50, 70, 0xA0A0A0);
        guiScreenCustomizePresets.field_175317_i.drawTextBox();
        super.drawScreen(n, (int)a2, (float)a);
    }

    @Override
    public void keyTyped(char a, int a2) throws IOException {
        GuiScreenCustomizePresets a3;
        if (!a3.field_175317_i.textboxKeyTyped(a, a2)) {
            super.keyTyped(a, a2);
        }
    }

    private boolean func_175305_g() {
        block3: {
            block2: {
                GuiScreenCustomizePresets a;
                if (a.field_175311_g.field_178053_u > -1 && a.field_175311_g.field_178053_u < field_175310_f.size()) break block2;
                if (a.field_175317_i.getText().length() <= 1) break block3;
            }
            return true;
        }
        return false;
    }

    public static GuiScreenCustomizePresets$ListPreset access$100(GuiScreenCustomizePresets a) {
        return a.field_175311_g;
    }

    @Override
    public void actionPerformed(GuiButton a) throws IOException {
        switch (a.width) {
            case 0: {
                GuiScreenCustomizePresets a2;
                GuiScreenCustomizePresets guiScreenCustomizePresets = a2;
                while (false) {
                }
                guiScreenCustomizePresets.field_175314_r.func_175324_a(guiScreenCustomizePresets.field_175317_i.getText());
                ((Minecraft)((Object)guiScreenCustomizePresets.field_175315_a)).displayGuiScreen(a2.field_175314_r);
                return;
            }
            case 1: {
                GuiScreenCustomizePresets a2;
                GuiScreenCustomizePresets guiScreenCustomizePresets = a2;
                ((Minecraft)((Object)guiScreenCustomizePresets.field_175315_a)).displayGuiScreen(guiScreenCustomizePresets.field_175314_r);
            }
        }
    }

    @Override
    public void updateScreen() {
        GuiScreenCustomizePresets a;
        a.field_175316_h.enabled = a.func_175305_g();
    }

    public void func_175304_a() throws IOException {
        GuiScreenCustomizePresets a;
        GuiScreenCustomizePresets guiScreenCustomizePresets = a;
        super.handleKeyboardInput();
        guiScreenCustomizePresets.field_175311_g.bindAmountScrolled();
    }

    public static GuiTextField access$200(GuiScreenCustomizePresets a) {
        return a.field_175317_i;
    }

    public static List access$000() {
        return field_175310_f;
    }

    public GuiScreenCustomizePresets(GuiCustomizeWorldScreen guiCustomizeWorldScreen) {
        GuiScreenCustomizePresets a;
        GuiScreenCustomizePresets guiScreenCustomizePresets = a;
        guiScreenCustomizePresets.field_175313_s = "Customize World Presets";
        guiScreenCustomizePresets.field_175314_r = guiCustomizeWorldScreen;
    }

    static {
        Keyboard.enableRepeatEvents((boolean)false);
    }
}

