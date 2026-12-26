/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 */
package net.minecraft.client.gui;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.input.Mouse;
import today.flux.utility.Resources;

public abstract class GuiSlot {
    public float scrollMultiplier;
    public int width;
    public int height;
    public float amountScrolled;
    public int top;
    public int bottom;
    public final Minecraft mc;
    public int right;
    public int left;
    public int slotHeight;
    public boolean field_148163_i;
    public boolean field_178041_q;
    public boolean showSelectionBox;
    public int scrollUpButtonID;
    public int scrollDownButtonID;
    public boolean hasListHeader;
    public long lastClicked;
    public int mouseX;
    private int mouseY;
    public boolean enabled;
    public int initialClickY;
    public int selectedElement;
    public int headerPadding;
    private boolean flag;
    public final int intValue;
    private int intValue2;

    /*
     * WARNING - void declaration
     */
    public void setDimensions(int n, int n2, int n3, int n4) {
        void a;
        void a2;
        void a3;
        void a4;
        GuiSlot a5;
        GuiSlot guiSlot = a5;
        GuiSlot guiSlot2 = a5;
        GuiSlot guiSlot3 = a5;
        guiSlot3.left = a4;
        guiSlot3.selectedElement = a3;
        guiSlot2.slotHeight = a2;
        guiSlot2.width = a;
        guiSlot.mouseX = 0;
        guiSlot.headerPadding = n;
    }

    /*
     * WARNING - void declaration
     */
    public void func_148132_a(int n, int n2) {
        void a;
        GuiSlot a2;
        GuiSlot guiSlot = a2;
        guiSlot.mouseY = a;
        guiSlot.intValue2 = n2;
    }

    public void scrollBy(int n) {
        GuiSlot a;
        this.mouseX = n;
        a.headerPadding = this.mouseX + a.left;
    }

    public abstract void drawBackground();

    /*
     * WARNING - void declaration
     */
    public GuiSlot(Minecraft minecraft, int n, int n2, int n3, int n4, int n5) {
        void a;
        void a2;
        void a3;
        void a4;
        void a5;
        void a6;
        GuiSlot a7;
        GuiSlot guiSlot = a7;
        GuiSlot guiSlot2 = a7;
        GuiSlot guiSlot3 = a7;
        GuiSlot guiSlot4 = a7;
        GuiSlot guiSlot5 = a7;
        GuiSlot guiSlot6 = a7;
        GuiSlot guiSlot7 = a7;
        GuiSlot guiSlot8 = a7;
        a7.showSelectionBox = true;
        guiSlot8.bottom = -2;
        guiSlot8.height = -1;
        guiSlot7.field_178041_q = true;
        guiSlot7.enabled = true;
        guiSlot6.flag = true;
        guiSlot6.field_148163_i = false;
        guiSlot5.right = 0;
        guiSlot5.initialClickY = 0;
        guiSlot4.mc = a6;
        guiSlot4.left = a5;
        guiSlot3.selectedElement = a4;
        guiSlot3.slotHeight = a3;
        guiSlot2.width = a2;
        guiSlot2.intValue = a;
        guiSlot.mouseX = 0;
        guiSlot.headerPadding = n;
    }

    public static String method2299(String a) {
        int n = a.length();
        int n2 = n - 1;
        char[] cArray = new char[n];
        int n3 = 3 ^ 5;
        int cfr_ignored_0 = (2 ^ 5) << 4 ^ 5 << 1;
        int n4 = n2;
        int n5 = 2 << 3 ^ 5;
        while (n4 >= 0) {
            int n6 = n2--;
            cArray[n6] = (char)(a.charAt(n6) ^ n5);
            if (n2 < 0) break;
            int n7 = n2--;
            cArray[n7] = (char)(a.charAt(n7) ^ n3);
            n4 = n2;
        }
        return new String(cArray);
    }

    public void func_178040_a(int a, int a2, int a3) {
    }

    public void func_148142_b(int a, int a2) {
    }

    public abstract int getSize();

    public abstract boolean isSelected(int var1);

    public void drawSelectionBox(int a, int a2, int a3, int a4) {
        GuiSlot a5;
        if (a5.field_148163_i) {
            GuiSlot guiSlot = a5;
            guiSlot.mc.getTextureManager().deleteTexture(Resources.resourceLocation5);
            int a6 = guiSlot.mouseX;
            float a7 = 0.0f;
            float a8 = a;
            float a9 = guiSlot.left;
            float a10 = guiSlot.selectedElement;
            Gui.drawModalRectWithCustomSizedTexture(a6, a, a7, a8, a5.left, a2, a9, a10);
            return;
        }
        Tessellator a11 = Tessellator.getInstance();
        WorldRenderer a12 = a11.getWorldRenderer();
        a5.mc.getTextureManager().deleteTexture(Gui.statIcons);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        float a8 = 32.0f;
        WorldRenderer worldRenderer = a12;
        WorldRenderer worldRenderer2 = a12;
        GuiSlot guiSlot = a5;
        a12.begin(7, DefaultVertexFormats.POSITION_NORMAL);
        worldRenderer2.pos(guiSlot.mouseX, a2, 0.0).tex(0.0, (float)a2 / 32.0f).color(64, 64, 64, a4).noColor();
        GuiSlot guiSlot2 = a5;
        worldRenderer2.pos(guiSlot.mouseX + guiSlot2.left, a2, 0.0).tex((float)a5.left / 32.0f, (float)a2 / 32.0f).color(64, 64, 64, a4).noColor();
        worldRenderer.pos(guiSlot2.mouseX + a5.left, a, 0.0).tex((float)a5.left / 32.0f, (float)a / 32.0f).color(64, 64, 64, a3).noColor();
        worldRenderer.pos(a5.mouseX, a, 0.0).tex(0.0, (float)a / 32.0f).color(64, 64, 64, a3).noColor();
        a11.<clinit>();
    }

    public int getContentHeight() {
        GuiSlot a;
        return (int)a.amountScrolled;
    }

    public boolean getEnabled() {
        GuiSlot a;
        return a.flag;
    }

    public abstract void drawSlot(int var1, int var2, int var3, int var4, int var5, int var6);

    /*
     * Unable to fully structure code
     */
    public void bindAmountScrolled() {
        block19: {
            block22: {
                block20: {
                    block21: {
                        v0 = a;
                        if (!v0.isMouseYWithinSlotBounds(v0.scrollDownButtonID)) break block19;
                        if (Mouse.getEventButton() == 0 && Mouse.getEventButtonState()) {
                            v1 = a;
                            if (v1.scrollDownButtonID >= v1.slotHeight) {
                                v2 = a;
                                if (v2.scrollDownButtonID <= v2.width) {
                                    v3 = a;
                                    v4 = a;
                                    a = (v3.left - v4.getSlotHeight()) / 2;
                                    a = (v3.left + a.getSlotHeight()) / 2;
                                    a = v4.scrollDownButtonID - a.slotHeight - a.scrollUpButtonID + (int)a.amountScrolled - 4;
                                    a = a / a.intValue;
                                    if (a < a.getSize() && a.top >= a && a.top <= a && a >= 0 && a >= 0) {
                                        v5 = a;
                                        a.elementClicked(a, false, v5.top, v5.scrollDownButtonID);
                                        a.height = a;
                                    } else if (a.top >= a && a.top <= a && a < 0) {
                                        v6 = a;
                                        v6.func_148142_b(a.top - a, a.scrollDownButtonID - v6.slotHeight + (int)a.amountScrolled - 4);
                                    }
                                }
                            }
                        }
                        if (!Mouse.isButtonDown((int)0) || !a.getEnabled()) break block20;
                        if (a.bottom != -1) break block21;
                        a = 1;
                        v7 = a;
                        if (v7.scrollDownButtonID < v7.slotHeight) ** GOTO lbl-1000
                        v8 = a;
                        if (v8.scrollDownButtonID <= v8.width) {
                            v9 = a;
                            v10 = a;
                            a = (v9.left - v10.getSlotHeight()) / 2;
                            a = (v9.left + a.getSlotHeight()) / 2;
                            a = v10.scrollDownButtonID - a.slotHeight - a.scrollUpButtonID + (int)a.amountScrolled - 4;
                            a = a / a.intValue;
                            if (a < a.getSize() && a.top >= a && a.top <= a && a >= 0 && a >= 0) {
                                a = a == a.height && Minecraft.getSystemTime() - a.lastClicked < 250L ? 1 : 0;
                                v11 = a;
                                v12 = a;
                                a.elementClicked(a, (boolean)a, v12.top, v12.scrollDownButtonID);
                                a.height = a;
                                a.lastClicked = Minecraft.getSystemTime();
                            } else {
                                if (a.top >= a && a.top <= a && a < 0) {
                                    v13 = a;
                                    v13.func_148142_b(a.top - a, a.scrollDownButtonID - v13.slotHeight + (int)a.amountScrolled - 4);
                                    a = 0;
                                }
                                v11 = a;
                            }
                            a = v11.getAmountScrolled();
                            a = a + 6;
                            if (a.top >= a && a.top <= a) {
                                a.scrollMultiplier = -1.0f;
                                a = a.getListWidth();
                                if (a < 1) {
                                    a = 1;
                                }
                                v14 = a;
                                v15 = a;
                                a = (int)((float)((v14.width - v14.slotHeight) * (v15.width - v15.slotHeight)) / (float)a.getScrollBarX());
                                v16 = a;
                                a = MathHelper.clamp_int(a, 32, v16.width - v16.slotHeight - 8);
                                v17 = a;
                                v14.scrollMultiplier /= (float)(v17.width - v17.slotHeight - a) / (float)a;
                                v18 = a;
                            } else {
                                a.scrollMultiplier = 1.0f;
                                v18 = a;
                            }
                            a.bottom = v18 != 0 ? a.scrollDownButtonID : -2;
                        } else lbl-1000:
                        // 2 sources

                        {
                            a.bottom = -2;
                        }
                        break block22;
                    }
                    if (a.bottom >= 0) {
                        v19 = a;
                        a.amountScrolled -= (float)(v19.scrollDownButtonID - a.bottom) * a.scrollMultiplier;
                        a.bottom = v19.scrollDownButtonID;
                    }
                    break block22;
                }
                a.bottom = -1;
            }
            a = Mouse.getEventDWheel();
            if (a != 0) {
                if (a > 0) {
                    a = -1;
                    v20 = a;
                } else {
                    if (a < 0) {
                        a = 1;
                    }
                    v20 = a;
                }
                v20.amountScrolled += (float)(a * a.intValue / 2);
            }
        }
    }

    /*
     * WARNING - void declaration
     */
    public void drawScreen(int a, int a2, float a3) {
        GuiSlot a4;
        if (a4.field_178041_q) {
            if (a4.field_148163_i) {
                void a5;
                GuiSlot guiSlot = a4;
                a4.top = a;
                guiSlot.scrollDownButtonID = a2;
                a4.drawBackground();
                int a6 = guiSlot.getAmountScrolled();
                int a7 = a6 + 6;
                guiSlot.handleMouseInput();
                Tessellator a8 = Tessellator.getInstance();
                WorldRenderer a9 = a8.getWorldRenderer();
                GlStateManager.enableFog();
                GlStateManager.enableTexture2D();
                GlStateManager.enableRescaleNormal();
                int a10 = 5;
                int a11 = guiSlot.mouseX + (a4.left / 2 - (305 + a10) / 2) + a4.right;
                int n = guiSlot.mouseX + a4.left / 2 + (305 + a10) / 2 + a4.initialClickY;
                WorldRenderer worldRenderer = a9;
                void v2 = a5;
                WorldRenderer worldRenderer2 = a9;
                worldRenderer2.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer2.pos(a11, a4.width, 0.0).tex(0.0, 1.0).color(0, 0, 0, 120).noColor();
                a9.pos((double)v2, a4.width, 0.0).tex(1.0, 1.0).color(0, 0, 0, 120).noColor();
                worldRenderer.pos((double)v2, a4.slotHeight, 0.0).tex(1.0, 0.0).color(0, 0, 0, 120).noColor();
                worldRenderer.pos(a11, a4.slotHeight, 0.0).tex(0.0, 0.0).color(0, 0, 0, 120).noColor();
                a8.<clinit>();
                GlStateManager.disableNormalize();
                GlStateManager.disableTexture2D();
                GlStateManager.<clinit>();
                int a12 = guiSlot.mouseX + a4.left / 2 - a4.getSlotHeight() / 2 + 2;
                int a13 = guiSlot.slotHeight + 4 - (int)a4.amountScrolled;
                if (guiSlot.hasListHeader) {
                    a4.drawListHeader(a12, a13, a8);
                }
                GuiSlot guiSlot2 = a4;
                GuiSlot guiSlot3 = a4;
                guiSlot3.overlayBackground(a12, a13, a, a2);
                GlStateManager.enableColorMaterial();
                int a14 = 1;
                guiSlot2.drawSelectionBox(0, a4.slotHeight, 255, 255);
                guiSlot2.drawSelectionBox(guiSlot3.width, a4.selectedElement, 255, 255);
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
                GlStateManager.enableTexture2D();
                GlStateManager.colorLogicOp(7425);
                GlStateManager.enableRescaleNormal();
                WorldRenderer worldRenderer3 = a9;
                GuiSlot guiSlot4 = a4;
                WorldRenderer worldRenderer4 = a9;
                WorldRenderer worldRenderer5 = a9;
                GuiSlot guiSlot5 = a4;
                WorldRenderer worldRenderer6 = a9;
                worldRenderer6.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer6.pos(a4.mouseX, a4.slotHeight + a14, 0.0).tex(0.0, 1.0).color(255, 255, 255, 255).noColor();
                a9.pos(guiSlot5.headerPadding, a4.slotHeight + a14, 0.0).tex(1.0, 1.0).color(255, 255, 255, 255).noColor();
                worldRenderer5.pos(guiSlot5.headerPadding, a4.slotHeight, 0.0).tex(1.0, 0.0).color(255, 255, 255, 255).noColor();
                worldRenderer5.pos(a4.mouseX, a4.slotHeight, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
                a8.<clinit>();
                worldRenderer4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer4.pos(a4.mouseX, a4.width, 0.0).tex(0.0, 1.0).color(255, 255, 255, 255).noColor();
                a9.pos(guiSlot4.headerPadding, a4.width, 0.0).tex(1.0, 1.0).color(255, 255, 255, 255).noColor();
                worldRenderer3.pos(guiSlot4.headerPadding, a4.width - a14, 0.0).tex(1.0, 0.0).color(255, 255, 255, 255).noColor();
                worldRenderer3.pos(a4.mouseX, a4.width - a14, 0.0).tex(0.0, 0.0).color(255, 255, 255, 255).noColor();
                a8.<clinit>();
                int a15 = a4.getListWidth();
                if (a15 > 0) {
                    GuiSlot guiSlot6 = a4;
                    GuiSlot guiSlot7 = a4;
                    int a16 = (guiSlot6.width - guiSlot6.slotHeight) * (a4.width - guiSlot7.slotHeight) / a4.getScrollBarX();
                    GuiSlot guiSlot8 = a4;
                    a16 = MathHelper.clamp_int(a16, 32, guiSlot8.width - guiSlot8.slotHeight - 8);
                    GuiSlot guiSlot9 = a4;
                    int a17 = (int)guiSlot7.amountScrolled * (guiSlot9.width - guiSlot9.slotHeight - a16) / a15 + a4.slotHeight;
                    if (a17 < a4.slotHeight) {
                        a17 = a4.slotHeight;
                    }
                    WorldRenderer worldRenderer7 = a9;
                    WorldRenderer worldRenderer8 = a9;
                    WorldRenderer worldRenderer9 = a9;
                    int n2 = a7;
                    WorldRenderer worldRenderer10 = a9;
                    WorldRenderer worldRenderer11 = a9;
                    int n3 = a7;
                    WorldRenderer worldRenderer12 = a9;
                    worldRenderer12.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                    worldRenderer12.pos(a6, (double)a4.width - 1.0, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                    a9.pos(n3, (double)a4.width - 1.0, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                    worldRenderer11.pos(n3, (double)a4.slotHeight + 1.0, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                    worldRenderer11.pos(a6, (double)a4.slotHeight + 1.0, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                    a8.<clinit>();
                    worldRenderer10.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                    worldRenderer10.pos(a6, a17 + a16 - 1, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                    a9.pos(n2, a17 + a16 - 1, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                    worldRenderer9.pos(n2, (double)a17 + 1.0, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                    worldRenderer9.pos(a6, (double)a17 + 1.0, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                    a8.<clinit>();
                    worldRenderer8.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                    worldRenderer8.pos(a6, a17 + a16 - 1 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).noColor();
                    worldRenderer7.pos(a7 - 1, a17 + a16 - 1 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).noColor();
                    worldRenderer7.pos(a7 - 1, (double)a17 + 1.0, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).noColor();
                    a9.pos(a6, (double)a17 + 1.0, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).noColor();
                    a8.<clinit>();
                }
                a4.registerScrollButtons(a, a2);
                GlStateManager.disableNormalize();
                GlStateManager.colorLogicOp(7424);
                GlStateManager.disableTexture2D();
                GlStateManager.<clinit>();
                return;
            }
            GuiSlot guiSlot = a4;
            a4.top = a;
            guiSlot.scrollDownButtonID = a2;
            a4.drawBackground();
            int a18 = guiSlot.getAmountScrolled();
            int a19 = a18 + 6;
            guiSlot.handleMouseInput();
            GlStateManager.disableAlpha();
            GlStateManager.disableCull();
            Tessellator a20 = Tessellator.getInstance();
            WorldRenderer a21 = a20.getWorldRenderer();
            guiSlot.mc.getTextureManager().deleteTexture(Gui.statIcons);
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            float a10 = 32.0f;
            WorldRenderer worldRenderer = a21;
            WorldRenderer worldRenderer13 = a21;
            a21.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            GuiSlot guiSlot10 = a4;
            GuiSlot guiSlot11 = a4;
            worldRenderer13.pos(a4.mouseX, a4.width, 0.0).tex((float)guiSlot10.mouseX / a10, (float)(guiSlot11.width + (int)guiSlot11.amountScrolled) / a10).color(32, 32, 32, 255).noColor();
            GuiSlot guiSlot12 = a4;
            GuiSlot guiSlot13 = a4;
            worldRenderer13.pos(guiSlot10.headerPadding, a4.width, 0.0).tex((float)guiSlot12.headerPadding / a10, (float)(guiSlot13.width + (int)guiSlot13.amountScrolled) / a10).color(32, 32, 32, 255).noColor();
            GuiSlot guiSlot14 = a4;
            worldRenderer.pos(guiSlot12.headerPadding, a4.slotHeight, 0.0).tex((float)a4.headerPadding / a10, (float)(guiSlot14.slotHeight + (int)guiSlot14.amountScrolled) / a10).color(32, 32, 32, 255).noColor();
            GuiSlot guiSlot15 = a4;
            worldRenderer.pos(a4.mouseX, a4.slotHeight, 0.0).tex((float)a4.mouseX / a10, (float)(guiSlot15.slotHeight + (int)guiSlot15.amountScrolled) / a10).color(32, 32, 32, 255).noColor();
            a20.<clinit>();
            int a22 = guiSlot.mouseX + a4.left / 2 - a4.getSlotHeight() / 2 + 2;
            int a23 = guiSlot.slotHeight + 4 - (int)a4.amountScrolled;
            if (guiSlot.hasListHeader) {
                a4.drawListHeader(a22, a23, a20);
            }
            GuiSlot guiSlot16 = a4;
            GuiSlot guiSlot17 = a4;
            guiSlot17.overlayBackground(a22, a23, a, a2);
            GlStateManager.enableColorMaterial();
            int a24 = 4;
            guiSlot16.drawSelectionBox(0, a4.slotHeight, 255, 255);
            guiSlot16.drawSelectionBox(guiSlot17.width, a4.selectedElement, 255, 255);
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
            GlStateManager.enableTexture2D();
            GlStateManager.colorLogicOp(7425);
            GlStateManager.enableRescaleNormal();
            WorldRenderer worldRenderer14 = a21;
            GuiSlot guiSlot18 = a4;
            WorldRenderer worldRenderer15 = a21;
            WorldRenderer worldRenderer16 = a21;
            GuiSlot guiSlot19 = a4;
            WorldRenderer worldRenderer17 = a21;
            worldRenderer17.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer17.pos(a4.mouseX, a4.slotHeight + a24, 0.0).tex(0.0, 1.0).color(0, 0, 0, 0).noColor();
            a21.pos(guiSlot19.headerPadding, a4.slotHeight + a24, 0.0).tex(1.0, 1.0).color(0, 0, 0, 0).noColor();
            worldRenderer16.pos(guiSlot19.headerPadding, a4.slotHeight, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
            worldRenderer16.pos(a4.mouseX, a4.slotHeight, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
            a20.<clinit>();
            worldRenderer15.begin(7, DefaultVertexFormats.POSITION_NORMAL);
            worldRenderer15.pos(a4.mouseX, a4.width, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
            a21.pos(guiSlot18.headerPadding, a4.width, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
            worldRenderer14.pos(guiSlot18.headerPadding, a4.width - a24, 0.0).tex(1.0, 0.0).color(0, 0, 0, 0).noColor();
            worldRenderer14.pos(a4.mouseX, a4.width - a24, 0.0).tex(0.0, 0.0).color(0, 0, 0, 0).noColor();
            a20.<clinit>();
            int a25 = a4.getListWidth();
            if (a25 > 0) {
                GuiSlot guiSlot20 = a4;
                GuiSlot guiSlot21 = a4;
                int a26 = (guiSlot20.width - guiSlot20.slotHeight) * (a4.width - guiSlot21.slotHeight) / a4.getScrollBarX();
                GuiSlot guiSlot22 = a4;
                a26 = MathHelper.clamp_int(a26, 32, guiSlot22.width - guiSlot22.slotHeight - 8);
                GuiSlot guiSlot23 = a4;
                int a27 = (int)guiSlot21.amountScrolled * (guiSlot23.width - guiSlot23.slotHeight - a26) / a25 + a4.slotHeight;
                if (a27 < a4.slotHeight) {
                    a27 = a4.slotHeight;
                }
                WorldRenderer worldRenderer18 = a21;
                WorldRenderer worldRenderer19 = a21;
                WorldRenderer worldRenderer20 = a21;
                int n = a19;
                WorldRenderer worldRenderer21 = a21;
                WorldRenderer worldRenderer22 = a21;
                int n4 = a19;
                WorldRenderer worldRenderer23 = a21;
                worldRenderer23.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer23.pos(a18, a4.width, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                a21.pos(n4, a4.width, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer22.pos(n4, a4.slotHeight, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                worldRenderer22.pos(a18, a4.slotHeight, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                a20.<clinit>();
                worldRenderer21.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer21.pos(a18, a27 + a26, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                a21.pos(n, a27 + a26, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                worldRenderer20.pos(n, a27, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                worldRenderer20.pos(a18, a27, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                a20.<clinit>();
                worldRenderer19.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer19.pos(a18, a27 + a26 - 1, 0.0).tex(0.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer18.pos(a19 - 1, a27 + a26 - 1, 0.0).tex(1.0, 1.0).color(192, 192, 192, 255).noColor();
                worldRenderer18.pos(a19 - 1, a27, 0.0).tex(1.0, 0.0).color(192, 192, 192, 255).noColor();
                a21.pos(a18, a27, 0.0).tex(0.0, 0.0).color(192, 192, 192, 255).noColor();
                a20.<clinit>();
            }
            a4.registerScrollButtons(a, a2);
            GlStateManager.disableNormalize();
            GlStateManager.colorLogicOp(7424);
            GlStateManager.disableTexture2D();
            GlStateManager.<clinit>();
        }
    }

    public void handleMouseInput() {
        GuiSlot a;
        a.amountScrolled = MathHelper.clamp_float(this.amountScrolled, 0.0f, a.getListWidth());
    }

    public int func_148135_f() {
        GuiSlot a;
        return a.intValue;
    }

    public void registerScrollButtons(int a, int a2) {
    }

    public void setShowSelectionBox(boolean a) {
        a.flag = a;
    }

    public int getAmountScrolled() {
        GuiSlot a;
        return a.left / 2 + 124;
    }

    /*
     * WARNING - void declaration
     */
    public void setHasListHeader(boolean bl, int n) {
        void a;
        void a2;
        GuiSlot a3;
        GuiSlot guiSlot = a3;
        guiSlot.hasListHeader = a2;
        guiSlot.scrollUpButtonID = a;
        if (!bl) {
            a3.scrollUpButtonID = 0;
        }
    }

    public int getListWidth() {
        GuiSlot a;
        GuiSlot guiSlot = a;
        return Math.max(0, a.getScrollBarX() - (guiSlot.width - guiSlot.slotHeight - 4));
    }

    public void drawListHeader(int a, int a2, Tessellator a3) {
    }

    public void setEnabled(boolean a) {
        a.enabled = a;
    }

    /*
     * WARNING - void declaration
     */
    public void setSlotXBoundsFromLeft(int n) {
        void a;
        GuiSlot a2;
        GuiSlot guiSlot = a2;
        guiSlot.amountScrolled += (float)a;
        guiSlot.handleMouseInput();
        guiSlot.bottom = -2;
    }

    public void actionPerformed(GuiButton a) {
        if (a.enabled) {
            GuiSlot a2;
            if (a.width == a2.mouseY) {
                GuiSlot guiSlot = a2;
                guiSlot.amountScrolled -= (float)(a2.intValue * 2 / 3);
                guiSlot.bottom = -2;
                guiSlot.handleMouseInput();
                return;
            }
            if (a.width == a2.intValue2) {
                GuiSlot guiSlot = a2;
                guiSlot.amountScrolled += (float)(a2.intValue * 2 / 3);
                guiSlot.bottom = -2;
                guiSlot.handleMouseInput();
            }
        }
    }

    public abstract void elementClicked(int var1, boolean var2, int var3, int var4);

    public void overlayBackground(int a, int a2, int a3, int a4) {
        int a5;
        GuiSlot a6;
        int a7 = a6.getSize();
        Tessellator a8 = Tessellator.getInstance();
        WorldRenderer a9 = a8.getWorldRenderer();
        int n = a5 = 0;
        while (n < a7) {
            int a10 = a2 + a5 * a6.intValue + a6.scrollUpButtonID;
            int a11 = a6.intValue - 4;
            if (a10 > a6.width || a10 + a11 < a6.slotHeight) {
                a6.func_178040_a(a5, a, a10);
            }
            if (a6.enabled && a6.isSelected(a5)) {
                GuiSlot guiSlot = a6;
                int a12 = guiSlot.mouseX + (guiSlot.left / 2 - a6.getSlotHeight() / 2);
                int a13 = guiSlot.mouseX + a6.left / 2 + a6.getSlotHeight() / 2;
                GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
                GlStateManager.enableRescaleNormal();
                WorldRenderer worldRenderer = a9;
                int n2 = a13;
                WorldRenderer worldRenderer2 = a9;
                WorldRenderer worldRenderer3 = a9;
                WorldRenderer worldRenderer4 = a9;
                worldRenderer4.begin(7, DefaultVertexFormats.POSITION_NORMAL);
                worldRenderer4.pos(a12, a10 + a11 + 2, 0.0).tex(0.0, 1.0).color(128, 128, 128, 255).noColor();
                worldRenderer3.pos(a13, a10 + a11 + 2, 0.0).tex(1.0, 1.0).color(128, 128, 128, 255).noColor();
                worldRenderer3.pos(a13, a10 - 2, 0.0).tex(1.0, 0.0).color(128, 128, 128, 255).noColor();
                worldRenderer2.pos(a12, a10 - 2, 0.0).tex(0.0, 0.0).color(128, 128, 128, 255).noColor();
                worldRenderer2.pos(a12 + 1, a10 + a11 + 1, 0.0).tex(0.0, 1.0).color(0, 0, 0, 255).noColor();
                a9.pos(n2 - 1, a10 + a11 + 1, 0.0).tex(1.0, 1.0).color(0, 0, 0, 255).noColor();
                worldRenderer.pos(n2 - 1, a10 - 1, 0.0).tex(1.0, 0.0).color(0, 0, 0, 255).noColor();
                worldRenderer.pos(a12 + 1, a10 - 1, 0.0).tex(0.0, 0.0).color(0, 0, 0, 255).noColor();
                a8.<clinit>();
                GlStateManager.disableNormalize();
            }
            a6.drawSlot(a5++, a, a10, a11, a3, a4);
            n = a5;
        }
    }

    public boolean isMouseYWithinSlotBounds(int a) {
        GuiSlot a2;
        if (a >= a2.slotHeight && a <= a2.width) {
            GuiSlot guiSlot = a2;
            if (guiSlot.top >= guiSlot.mouseX) {
                GuiSlot guiSlot2 = a2;
                if (guiSlot2.top <= guiSlot2.headerPadding) {
                    return true;
                }
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public int getSlotIndexFromScreenCoords(int n, int n2) {
        void a;
        void a2;
        GuiSlot a3;
        GuiSlot guiSlot = this;
        GuiSlot guiSlot2 = a3;
        int a4 = guiSlot.mouseX + guiSlot.left / 2 - guiSlot2.getSlotHeight() / 2;
        int a5 = guiSlot2.mouseX + a3.left / 2 + a3.getSlotHeight() / 2;
        void a6 = a2 - a3.slotHeight - a3.scrollUpButtonID + (int)a3.amountScrolled - 4;
        void a7 = a6 / a3.intValue;
        if (a < a3.getAmountScrolled() && a >= a4 && a <= a5 && a7 >= 0 && a6 >= 0 && a7 < a3.getSize()) {
            return (int)a7;
        }
        return -1;
    }

    public int getScrollBarX() {
        GuiSlot a;
        return a.getSize() * a.intValue + a.scrollUpButtonID;
    }

    public int getSlotHeight() {
        return 220;
    }
}

