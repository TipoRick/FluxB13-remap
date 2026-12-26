/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  org.lwjgl.util.glu.Project
 */
package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.client.model.ModelBook;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.ContainerEnchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnchantmentNameParts;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IWorldNameable;
import net.minecraft.world.World;
import org.lwjgl.util.glu.Project;

public class GuiEnchantment
extends GuiContainer {
    private ContainerEnchantment container;
    public float field_147071_v;
    public int field_147073_u;
    private Random random;
    private final InventoryPlayer playerInventory;
    public float field_147069_w;
    private static final ResourceLocation ENCHANTMENT_TABLE_GUI_TEXTURE;
    private static final ResourceLocation ENCHANTMENT_TABLE_BOOK_TEXTURE;
    private static final ModelBook MODEL_BOOK;
    public ItemStack field_147077_B;
    public float field_147082_x;
    private final IWorldNameable field_175380_I;
    public float field_147081_y;
    public float field_147080_z;
    public float field_147076_A;

    /*
     * WARNING - void declaration
     */
    @Override
    public void mouseClicked(int n, int n2, int n3) throws IOException {
        int a;
        GuiEnchantment a2;
        GuiEnchantment guiEnchantment = this;
        super.mouseReleased(n, n2, n3);
        GuiEnchantment guiEnchantment2 = a2;
        reference var4_4 = (guiEnchantment.ENCHANTMENT_TABLE_GUI_TEXTURE - guiEnchantment2.field_147069_w) / 2;
        reference var5_5 = (guiEnchantment2.playerInventory - a2.random) / 2;
        int n4 = a = 0;
        while (true) {
            void a5;
            void a6;
            if (n4 >= 3) break;
            void a7 = a6 - (var4_4 + 60);
            void a8 = a5 - (var5_5 + 14 + 19 * a);
            if (a7 >= 0 && a8 >= 0) {
                if (a7 < 108) {
                    if (a8 < 19) {
                        GuiEnchantment guiEnchantment3 = a2;
                        if (guiEnchantment3.container.enchantItem(guiEnchantment3.field_147082_x.thePlayer, a)) {
                            a2.field_147082_x.playerController.sendEnchantPacket((int)a2.container.position, a);
                        }
                    }
                }
            }
            n4 = ++a;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public void drawScreen(int a, int a2, float a3) {
        GuiEnchantment guiEnchantment;
        ArrayList a4;
        int a5;
        GuiEnchantment a6;
        GuiEnchantment guiEnchantment2 = a6;
        super.drawScreen(a, a2, a3);
        boolean a7 = guiEnchantment2.field_147082_x.thePlayer.prevRenderArmPitch.isCreativeMode;
        int a8 = guiEnchantment2.container.getLapisAmount();
        int n = a5 = 0;
        while (true) {
            if (n >= 3) {
                return;
            }
            GuiEnchantment guiEnchantment3 = a6;
            int a9 = guiEnchantment3.container.field_178151_h[a5];
            int a10 = guiEnchantment3.container.enchantLevels[a5];
            int a11 = a5 + 1;
            if (guiEnchantment3.isPointInRegion(60, 14 + 19 * a5, 108, 17, a, a2) && a9 > 0 && a10 >= 0) {
                String a12;
                a4 = Lists.newArrayList();
                if (a10 >= 0) {
                    if (Enchantment.getEnchantmentById(a10 & 0xFF) != null) {
                        String string = Enchantment.getEnchantmentById(a10 & 0xFF).getTranslatedName((a10 & 0xFF00) >> 8);
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a12;
                        a4.add(EnumChatFormatting.DARK_RED.toString() + EnumChatFormatting.YELLOW.toString() + I18n.format("container.enchant.clue", objectArray));
                    }
                }
                if (!a7) {
                    ArrayList arrayList;
                    int n2;
                    int n3;
                    if (a10 >= 0) {
                        a4.add("");
                    }
                    if (a6.field_147082_x.thePlayer.flyToggleTimer < a9) {
                        GuiEnchantment guiEnchantment4 = a6;
                        guiEnchantment = guiEnchantment4;
                        a4.add(EnumChatFormatting.RED.toString() + "Level Requirement: " + guiEnchantment4.container.field_178151_h[a5]);
                        break;
                    }
                    a12 = "";
                    if (a11 == 1) {
                        a12 = I18n.format("container.enchant.lapis.one", new Object[0]);
                        n3 = a8;
                    } else {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a11;
                        a12 = I18n.format("container.enchant.lapis.many", objectArray);
                        n3 = a8;
                    }
                    if (n3 >= a11) {
                        n2 = a11;
                        a4.add(EnumChatFormatting.GOLD.toString() + "" + a12);
                    } else {
                        a4.add(new StringBuilder().insert(0, EnumChatFormatting.RED.toString()).append("").append(a12).toString());
                        n2 = a11;
                    }
                    if (n2 == 1) {
                        a12 = I18n.format("container.enchant.level.one", new Object[0]);
                        arrayList = a4;
                    } else {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = a11;
                        a12 = I18n.format("container.enchant.level.many", objectArray);
                        arrayList = a4;
                    }
                    arrayList.add(new StringBuilder().insert(0, EnumChatFormatting.GOLD.toString()).append("").append(a12).toString());
                }
                guiEnchantment = a6;
                break;
            }
            n = ++a5;
        }
        guiEnchantment.drawHoveringText(a4, a, a2);
    }

    public GuiEnchantment(InventoryPlayer a, World a2, IWorldNameable a3) {
        GuiEnchantment a4;
        GuiEnchantment guiEnchantment = a4;
        super(new ContainerEnchantment(a, a2));
        GuiEnchantment guiEnchantment2 = a4;
        a4.random = new Random();
        guiEnchantment.playerInventory = a;
        guiEnchantment.container = (ContainerEnchantment)a4.inventorySlots;
        a4.field_175380_I = a3;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void updateScreen() {
        a = a.inventorySlots.getSlot(0).getStack();
        if (!ItemStack.areItemsEqual(a, a.field_147077_B)) {
            a.field_147077_B = a;
            do {
                v0 = a;
                v0.field_147082_x += (float)(a.random.nextInt(4) - a.random.nextInt(4));
                if (v0.field_147080_z > a.field_147082_x + 1.0f) ** break block7
                v1 = a;
            } while (!(v1.field_147080_z < v1.field_147082_x - 1.0f));
            v2 = a;
        } else {
            v2 = a;
        }
        ++v2.field_147073_u;
        v3 = a;
        v3.field_147069_w = v3.field_147080_z;
        v3.field_147081_y = v3.field_147071_v;
        a = false;
        v4 = a = 0;
        while (true) {
            if (v4 >= 3) break;
            if (a.container.field_178151_h[a] != 0) {
                a = true;
            }
            v4 = ++a;
        }
        v5 = a;
        if (a) {
            v5.field_147071_v += 0.2f;
            v6 = a;
        } else {
            v5.field_147071_v -= 0.2f;
            v6 = a;
        }
        v6.field_147071_v = MathHelper.clamp_float(a.field_147071_v, 0.0f, 1.0f);
        v7 = a;
        v8 = a;
        a = (v7.field_147082_x - v8.field_147080_z) * 0.4f;
        a = 0.2f;
        a = MathHelper.clamp_float(a, -a, a);
        v7.field_147076_A += (a - a.field_147076_A) * 0.9f;
        v8.field_147080_z += a.field_147076_A;
    }

    @Override
    public void drawGuiContainerForegroundLayer(int a, int a2) {
        GuiEnchantment a3;
        GuiEnchantment guiEnchantment = a3;
        guiEnchantment.guiLeft.drawString(guiEnchantment.field_175380_I.getDisplayName().getFormattedText(), 12, 5, 0x404040);
        GuiEnchantment guiEnchantment2 = a3;
        guiEnchantment2.guiLeft.drawString(guiEnchantment2.playerInventory.getDisplayName().getFormattedText(), 8, (int)(a3.random - 96 + 2), 0x404040);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public void drawGuiContainerBackgroundLayer(float a, int a, int a) {
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        v0 = a;
        v0.field_147082_x.getTextureManager().deleteTexture(GuiEnchantment.ENCHANTMENT_TABLE_GUI_TEXTURE);
        v1 = a;
        a = (v0.ENCHANTMENT_TABLE_GUI_TEXTURE - v1.field_147069_w) / 2;
        a = (v1.playerInventory - a.random) / 2;
        v2 = a;
        v0.method2949((int)a, (int)a, 0, 0, (int)v2.field_147069_w, (int)v2.random);
        GlStateManager.disableRescaleNormal();
        GlStateManager.matrixMode(5889);
        GlStateManager.disableRescaleNormal();
        GlStateManager.enablePolygonOffset();
        var6_6 = new ScaledResolution((Minecraft)a.field_147082_x);
        GlStateManager.viewport((a.getScaledWidth() - 320) / 2 * a.getScaledHeight(), (a.getScaleFactor() - 240) / 2 * a.getScaledHeight(), 320 * a.getScaledHeight(), 240 * a.getScaledHeight());
        GlStateManager.translate(-0.34f, 0.23f, 0.0f);
        Project.gluPerspective((float)90.0f, (float)1.3333334f, (float)9.0f, (float)80.0f);
        a = 1.0f;
        GlStateManager.matrixMode(5888);
        GlStateManager.enablePolygonOffset();
        RenderHelper.enableGUIStandardItemLighting();
        GlStateManager.translate(0.0f, 3.3f, -16.0f);
        v3 = a;
        GlStateManager.scale(v3, v3, v3);
        GlStateManager.scale(5.0f, 5.0f, 5.0f);
        GlStateManager.clearColor(180.0f, 0.0f, 0.0f, 1.0f);
        v0.field_147082_x.getTextureManager().deleteTexture(GuiEnchantment.ENCHANTMENT_TABLE_BOOK_TEXTURE);
        GlStateManager.clearColor(20.0f, 1.0f, 0.0f, 0.0f);
        v4 = a;
        a = v0.field_147081_y + (v4.field_147071_v - v4.field_147081_y) * a;
        GlStateManager.translate((1.0f - a) * 0.2f, (1.0f - a) * 0.1f, (1.0f - a) * 0.25f);
        GlStateManager.clearColor(-(1.0f - a) * 90.0f - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.clearColor(180.0f, 1.0f, 0.0f, 0.0f);
        v5 = a;
        a = v0.field_147069_w + (v5.field_147080_z - v5.field_147069_w) * a + 0.25f;
        v6 = a;
        a = v0.field_147069_w + (v6.field_147080_z - v6.field_147069_w) * a + 0.75f;
        v7 = a;
        a = (v7 - (float)MathHelper.func_154353_e(v7)) * 1.6f - 0.3f;
        v8 = a;
        a = (v8 - (float)MathHelper.func_154353_e(v8)) * 1.6f - 0.3f;
        if (a < 0.0f) {
            a = 0.0f;
        }
        if (a < 0.0f) {
            a = 0.0f;
        }
        if (a > 1.0f) {
            a = 1.0f;
        }
        if (a > 1.0f) {
            a = 1.0f;
        }
        GlStateManager.enableAlpha();
        GuiEnchantment.MODEL_BOOK.render(null, 0.0f, a, a, a, 0.0f, 0.0625f);
        GlStateManager.enableCull();
        RenderHelper.<clinit>();
        GlStateManager.matrixMode(5889);
        GlStateManager.viewport(0, 0, a.field_147082_x.leftClickCounter, a.field_147082_x.tempDisplayHeight);
        GlStateManager.pushMatrix();
        GlStateManager.matrixMode(5888);
        GlStateManager.pushMatrix();
        RenderHelper.<clinit>();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        EnchantmentNameParts.getInstance().reseedRandomGenerator(a.container.xpSeed);
        a = a.container.getLapisAmount();
        v9 = a = 0;
        while (true) {
            block8: {
                block10: {
                    block9: {
                        block7: {
                            if (v9 >= 3) break;
                            a = a + 60;
                            a = a + 20;
                            a = 86;
                            a = EnchantmentNameParts.getInstance().generateNewRandomName();
                            v10 = a;
                            v10.doubleClick = 0.0f;
                            v10.field_147082_x.getTextureManager().deleteTexture(GuiEnchantment.ENCHANTMENT_TABLE_GUI_TEXTURE);
                            a = v10.container.field_178151_h[a];
                            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                            if (a != 0) break block7;
                            a.method2949((int)a, (int)(a + 14 + 19 * a), 0, 185, 108, 19);
                            break block8;
                        }
                        a = new StringBuilder().insert(0, "").append(a).toString();
                        a = a.field_147082_x.fontRendererObj;
                        a = 6839882;
                        if (a >= a + 1 && a.field_147082_x.thePlayer.flyToggleTimer >= a || a.field_147082_x.thePlayer.prevRenderArmPitch.isCreativeMode) break block9;
                        v11 = a;
                        v12 = a;
                        v12.method2949((int)a, (int)(a + 14 + 19 * a), 0, 185, 108, 19);
                        v12.method2949((int)(a + true), (int)(a + 15 + 19 * a), 16 * a, 239, 16, 16);
                        a.drawSplitString(a, (int)a, (int)(a + 16 + 19 * a), a, (a & 0xFEFEFE) >> 1);
                        a = 4226832;
                        break block10;
                    }
                    a = a - (a + 60);
                    a = a - (a + 14 + 19 * a);
                    if (a < 0 || a < 0) ** GOTO lbl-1000
                    if (a >= 108) ** GOTO lbl-1000
                    if (a < 19) {
                        v13 = a;
                        v14 = v13;
                        v13.method2949((int)a, (int)(a + 14 + 19 * a), 0, 204, 108, 19);
                        a = 0xFFFF80;
                    } else lbl-1000:
                    // 3 sources

                    {
                        v15 = a;
                        v14 = v15;
                        v15.method2949((int)a, (int)(a + 14 + 19 * a), 0, 166, 108, 19);
                    }
                    v14.method2949((int)(a + true), (int)(a + 15 + 19 * a), 16 * a, 223, 16, 16);
                    v11 = a;
                    a.drawSplitString(a, (int)a, (int)(a + 16 + 19 * a), a, a);
                    a = 8453920;
                }
                a = v11.field_147082_x.standardGalacticFontRenderer;
                v16 = a;
                v16.drawStringWithShadow(a, (float)(a + 86 - v16.getStringWidth(a)), (float)(a + 16 + 19 * a + 7), a);
            }
            v9 = ++a;
        }
    }

    public static void func_147068_g() {
        ENCHANTMENT_TABLE_GUI_TEXTURE = new ResourceLocation("textures/gui/container/enchanting_table.png");
        ENCHANTMENT_TABLE_BOOK_TEXTURE = new ResourceLocation("textures/entity/enchanting_table_book.png");
        MODEL_BOOK = new ModelBook();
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
}

