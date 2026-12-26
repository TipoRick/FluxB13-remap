/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Predicate
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 */
package net.minecraft.client.gui;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.block.material.Material;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiIngame$1;
import net.minecraft.client.gui.GuiNewChat;
import net.minecraft.client.gui.GuiOverlayDebug;
import net.minecraft.client.gui.GuiPlayerTabOverlay;
import net.minecraft.client.gui.GuiSpectator;
import net.minecraft.client.gui.GuiStreamIndicator;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.resources.I18n;
import net.minecraft.enchantment.EnchantmentHelper$1;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Blocks;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.scoreboard.Score;
import net.minecraft.scoreboard.ScoreObjective;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.FoodStats;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.StringUtils;
import net.minecraft.world.border.WorldBorder;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.DrawTextEvent;
import today.flux.event.OldUIRenderEvent;
import today.flux.misc.Class2798;
import today.flux.module.implement.Render.NoRender;
import today.flux.utility.SystemInfo;

public class GuiIngame
extends Gui {
    private final Random rand;
    private final GuiOverlayDebug overlayDebug;
    private ItemStack highlightingItemStack;
    private long lastSystemTime;
    private int updateCounter;
    private int recordPlayingUpFor;
    public float prevVignetteBrightness;
    private final GuiNewChat persistantChatGUI;
    private final GuiSpectator spectatorGui;
    private final RenderItem itemRenderer;
    private final Minecraft mc;
    private int remainingHighlightTicks;
    private String recordPlaying;
    private int field_175195_w;
    private int field_175199_z;
    private final GuiPlayerTabOverlay overlayPlayerList;
    public static final ResourceLocation vignetteTexPath;
    private static final ResourceLocation widgetsTexPath;
    private boolean recordIsPlaying;
    private String field_175201_x;
    private final GuiStreamIndicator streamIndicator;
    private int field_175192_A;
    private int field_175193_B;
    private int playerHealth;
    private static final ResourceLocation pumpkinBlurTexPath;
    private long healthUpdateCounter;
    private int lastPlayerHealth;
    private String field_175200_y;

    public boolean showCrosshair() {
        GuiIngame a;
        if (a.mc.gameSettings.keyBindInventory.pressed) {
            return false;
        }
        if (a.mc.gameSettings.flag10 && !a.mc.thePlayer.isAllowEdit() && !a.mc.gameSettings.flag7) {
            return false;
        }
        if (a.mc.playerController.isNotCreative()) {
            if (a.mc.pointedEntity != null) {
                return true;
            }
            if (a.mc.objectMouseOver != null && a.mc.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY) {
                GuiIngame guiIngame = a;
                BlockPos a2 = guiIngame.mc.objectMouseOver.getBlockPos();
                if (guiIngame.mc.theWorld.getTileEntity(a2) instanceof IInventory) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public void setRecordPlayingMessage(String a) {
        GuiIngame a2;
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        a2.setRecordPlaying(I18n.format("record.nowPlaying", objectArray), true);
    }

    public int getUpdateCounter() {
        GuiIngame a;
        return a.field_175195_w;
    }

    public static void func_175177_a() {
        vignetteTexPath = new ResourceLocation("textures/misc/vignette.png");
        pumpkinBlurTexPath = new ResourceLocation("textures/gui/widgets.png");
        widgetsTexPath = new ResourceLocation("textures/misc/pumpkinblur.png");
    }

    /*
     * WARNING - void declaration
     */
    public void setRecordPlaying(String string, boolean bl) {
        void a;
        GuiIngame a2;
        GuiIngame guiIngame = a2;
        a2.field_175200_y = a;
        guiIngame.field_175199_z = 60;
        guiIngame.recordIsPlaying = bl;
    }

    /*
     * WARNING - void declaration
     */
    private void renderVignette(float a, ScaledResolution a2) {
        if (SystemInfo.method2529()) {
            void a3;
            GuiIngame guiIngame;
            GuiIngame guiIngame2;
            void a4;
            GuiIngame a5;
            a = 1.0f - a;
            a = MathHelper.clamp_float(a, 0.0f, 1.0f);
            WorldBorder worldBorder = a5.mc.theWorld.getWorldBorder();
            float a6 = (float)worldBorder.getClosestDistance(a5.mc.thePlayer);
            void v0 = a4;
            double a7 = Math.min(worldBorder.getDiameter() * (double)v0.getWarningDistance() * 1000.0, Math.abs(a4.maxX() - a4.getCenterX()));
            double a8 = Math.max((double)v0.getSize(), a7);
            if ((double)a6 < a8) {
                a6 = 1.0f - (float)((double)a6 / a8);
                guiIngame2 = a5;
            } else {
                a6 = 0.0f;
                guiIngame2 = a5;
            }
            guiIngame2.prevVignetteBrightness = (float)((double)a5.prevVignetteBrightness + (double)(a - a5.prevVignetteBrightness) * 0.01);
            GlStateManager.enableColorMaterial();
            GlStateManager.depthMask(false);
            GlStateManager.tryBlendFuncSeparate(0, 769, 1, 0);
            if (a6 > 0.0f) {
                float f = a6;
                GlStateManager.color(0.0f, f, f, 1.0f);
                guiIngame = a5;
            } else {
                GuiIngame guiIngame3 = a5;
                guiIngame = guiIngame3;
                GlStateManager.color(guiIngame3.prevVignetteBrightness, guiIngame3.prevVignetteBrightness, a5.prevVignetteBrightness, 1.0f);
            }
            guiIngame.mc.getTextureManager().deleteTexture(vignetteTexPath);
            Tessellator tessellator = Tessellator.getInstance();
            WorldRenderer worldRenderer = tessellator.getWorldRenderer();
            void v6 = a3;
            ScaledResolution scaledResolution = a2;
            void v8 = a3;
            v8.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
            v8.pos(0.0, a2.getScaleFactor(), -90.0).tex(0.0, 1.0).noColor();
            a3.pos(scaledResolution.getScaledWidth(), a2.getScaleFactor(), -90.0).tex(1.0, 1.0).noColor();
            v6.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).noColor();
            v6.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).noColor();
            tessellator.<clinit>();
            GlStateManager.depthMask(true);
            GlStateManager.disableLighting();
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        }
    }

    public void renderSelectedItem(ScaledResolution a) {
        GuiIngame a2;
        GuiIngame guiIngame = a2;
        guiIngame.mc.mcProfiler.endStartSection("selectedItemName");
        if (guiIngame.recordPlayingUpFor > 0 && a2.highlightingItemStack != null) {
            GuiIngame guiIngame2 = a2;
            String a3 = guiIngame2.highlightingItemStack.getDisplayName();
            if (guiIngame2.highlightingItemStack.hasEffect()) {
                a3 = (Object)((Object)EnumChatFormatting.YELLOW) + a3;
            }
            ScaledResolution scaledResolution = a;
            int a4 = (scaledResolution.getScaledWidth() - a2.getFontRenderer().getStringWidth(a3)) / 2;
            int a5 = scaledResolution.getScaleFactor() - 59;
            if (!a2.mc.playerController.isInCreativeMode()) {
                a5 += 14;
            }
            int a6 = (int)((float)a2.recordPlayingUpFor * 256.0f / 10.0f);
            if (a6 > 255) {
                a6 = 255;
            }
            if (a6 > 0) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                a2.getFontRenderer().drawStringWithShadow(a3, a4, a5, 0xFFFFFF + (a6 << 24));
                GlStateManager.<clinit>();
                GlStateManager.pushMatrix();
            }
        }
        a2.mc.mcProfiler.<clinit>();
    }

    public void renderBossHealth() {
        GuiIngame a;
        a.overlayPlayerList.<clinit>();
    }

    public FontRenderer getFontRenderer() {
        GuiIngame a;
        return a.mc.standardGalacticFontRenderer;
    }

    /*
     * WARNING - void declaration
     */
    private void renderDemo(ScaledResolution a) {
        GuiIngame a2;
        if (a2.mc.getRenderViewEntity() instanceof EntityPlayer) {
            int a3;
            int a4;
            int a5;
            int a6;
            int a7;
            int a8;
            int a9;
            EntityPlayer a10 = (EntityPlayer)a2.mc.getRenderViewEntity();
            int a11 = MathHelper.ceiling_float_int(a10.getSoundPitch());
            boolean a12 = a2.lastSystemTime > (long)a2.field_175195_w && (a2.lastSystemTime - (long)a2.field_175195_w) / 3L % 2L == 1L;
            if (a11 < a2.updateCounter && a10.openContainer > 0) {
                a2.healthUpdateCounter = Minecraft.getSystemTime();
                a2.lastSystemTime = a2.field_175195_w + 20;
            } else if (a11 > a2.updateCounter && a10.openContainer > 0) {
                a2.healthUpdateCounter = Minecraft.getSystemTime();
                a2.lastSystemTime = a2.field_175195_w + 10;
            }
            if (Minecraft.getSystemTime() - a2.healthUpdateCounter > 1000L) {
                GuiIngame guiIngame = a2;
                guiIngame.updateCounter = a11;
                guiIngame.remainingHighlightTicks = a11;
                guiIngame.healthUpdateCounter = Minecraft.getSystemTime();
            }
            GuiIngame guiIngame = a2;
            guiIngame.updateCounter = a11;
            int a13 = guiIngame.remainingHighlightTicks;
            guiIngame.rand.setSeed(a2.field_175195_w * 312871);
            boolean a14 = false;
            EntityPlayer entityPlayer = a10;
            FoodStats foodStats = entityPlayer.getFoodStats();
            int a15 = foodStats.getPrevFoodLevel();
            int a16 = foodStats.getFoodLevel();
            ScaledResolution scaledResolution = a;
            int a17 = scaledResolution.getScaledWidth() / 2 - 91;
            int a18 = scaledResolution.getScaledWidth() / 2 + 91;
            int a19 = scaledResolution.getScaleFactor() - 39;
            float a20 = (float)entityPlayer.getEntityAttribute(SharedMonsterAttributes.followRange).getAttributeValue();
            float a21 = entityPlayer.getEyeHeight();
            int a22 = MathHelper.ceiling_float_int((a20 + a21) / 2.0f / 10.0f);
            int a23 = Math.max(10 - (a22 - 2), 3);
            int a24 = a19 - (a22 - 1) * a23 - 10;
            float a25 = a21;
            int a26 = entityPlayer.getPortalCooldown();
            int a27 = -1;
            if (entityPlayer.isPotionActive(Potion.regeneration)) {
                a27 = a2.field_175195_w % MathHelper.ceiling_float_int(a20 + 5.0f);
            }
            a2.mc.mcProfiler.endStartSection("armor");
            int n = a9 = 0;
            while (true) {
                if (n >= 10) break;
                if (a26 > 0) {
                    a8 = a17 + a9 * 8;
                    if (a9 * 2 + 1 < a26) {
                        a2.method2949(a8, a24, 34, 9, 9, 9);
                    }
                    if (a9 * 2 + 1 == a26) {
                        a2.method2949(a8, a24, 25, 9, 9, 9);
                    }
                    if (a9 * 2 + 1 > a26) {
                        a2.method2949(a8, a24, 16, 9, 9, 9);
                    }
                }
                n = ++a9;
            }
            a2.mc.mcProfiler.startSection("health");
            int n2 = a9 = MathHelper.ceiling_float_int((a20 + a21) / 2.0f) - 1;
            while (n2 >= 0) {
                a8 = 16;
                if (a10.isPotionActive(Potion.field_180146_G)) {
                    a8 += 36;
                } else if (a10.isPotionActive(Potion.field_180149_C)) {
                    a8 += 72;
                }
                a7 = 0;
                if (a12) {
                    a7 = 1;
                }
                a6 = MathHelper.ceiling_float_int((float)(a9 + 1) / 10.0f) - 1;
                a5 = a17 + a9 % 10 * 8;
                a4 = a19 - a6 * a23;
                if (a11 <= 4) {
                    a4 += a2.rand.nextInt(2);
                }
                if (a9 == a27) {
                    a4 -= 2;
                }
                a3 = 0;
                if (a10.worldObj.getWorldInfo().areCommandsAllowed()) {
                    a3 = 5;
                }
                a2.method2949(a5, a4, 16 + a7 * 9, 9 * a3, 9, 9);
                if (a12) {
                    if (a9 * 2 + 1 < a13) {
                        a2.method2949(a5, a4, a8 + 54, 9 * a3, 9, 9);
                    }
                    if (a9 * 2 + 1 == a13) {
                        a2.method2949(a5, a4, a8 + 63, 9 * a3, 9, 9);
                    }
                }
                if (a25 <= 0.0f) {
                    if (a9 * 2 + 1 < a11) {
                        a2.method2949(a5, a4, a8 + 36, 9 * a3, 9, 9);
                    }
                    if (a9 * 2 + 1 == a11) {
                        a2.method2949(a5, a4, a8 + 45, 9 * a3, 9, 9);
                    }
                } else {
                    float f;
                    if (a25 == a21 && a21 % 2.0f == 1.0f) {
                        f = a25;
                        a2.method2949(a5, a4, a8 + 153, 9 * a3, 9, 9);
                    } else {
                        a2.method2949(a5, a4, a8 + 144, 9 * a3, 9, 9);
                        f = a25;
                    }
                    a25 = f - 2.0f;
                }
                n2 = --a9;
            }
            Entity a28 = a10.arrowHitTimer;
            if (a28 == null) {
                a2.mc.mcProfiler.startSection("food");
                int n3 = a8 = 0;
                while (true) {
                    if (n3 < 10) {
                        a7 = a19;
                        a6 = 16;
                        a5 = 0;
                        if (a10.isPotionActive(Potion.confusion)) {
                            a6 += 36;
                            a5 = 13;
                        }
                        if (a10.getFoodStats().getSaturationLevel() <= 0.0f) {
                            if (a2.field_175195_w % (a15 * 3 + 1) == 0) {
                                a7 = a19 + (a2.rand.nextInt(3) - 1);
                            }
                        }
                        if (a14) {
                            a5 = 1;
                        }
                        a4 = a18 - a8 * 8 - 9;
                        a2.method2949(a4, a7, 16 + a5 * 9, 27, 9, 9);
                        if (a14) {
                            if (a8 * 2 + 1 < a16) {
                                a2.method2949(a4, a7, a6 + 54, 27, 9, 9);
                            }
                            if (a8 * 2 + 1 == a16) {
                                a2.method2949(a4, a7, a6 + 63, 27, 9, 9);
                            }
                        }
                        if (a8 * 2 + 1 < a15) {
                            a2.method2949(a4, a7, a6 + 36, 27, 9, 9);
                        }
                        if (a8 * 2 + 1 == a15) {
                            a2.method2949(a4, a7, a6 + 45, 27, 9, 9);
                        }
                        n3 = ++a8;
                        continue;
                    }
                    break;
                }
            } else if (a28 instanceof EntityLivingBase) {
                a2.mc.mcProfiler.startSection("mountHealth");
                EntityLivingBase a29 = (EntityLivingBase)a28;
                a7 = (int)Math.ceil(a29.getSoundPitch());
                float a30 = a29.getAIMoveSpeed();
                a5 = (int)(a30 + 0.5f) / 2;
                if (a5 > 30) {
                    a5 = 30;
                }
                a4 = a19;
                a3 = 0;
                int n4 = a5;
                while (n4 > 0) {
                    int a31;
                    int a32 = Math.min(a5, 10);
                    a5 -= a32;
                    int n5 = a31 = 0;
                    while (n5 < a32) {
                        void a33;
                        int a34 = 52;
                        int a35 = 0;
                        if (a14) {
                            a35 = 1;
                        }
                        int n6 = a18 - a31 * 8 - 9;
                        a2.method2949((int)a33, a4, a34 + a35 * 9, 9, 9, 9);
                        if (a31 * 2 + 1 + a3 < a7) {
                            a2.method2949((int)a33, a4, a34 + 36, 9, 9, 9);
                        }
                        if (a31 * 2 + 1 + a3 == a7) {
                            a2.method2949((int)a33, a4, a34 + 45, 9, 9, 9);
                        }
                        n5 = ++a31;
                    }
                    a4 -= 10;
                    n4 = a5;
                    a3 += 20;
                }
            }
            a2.mc.mcProfiler.startSection("air");
            if (a10.isInsideOfMaterial(Material.coral)) {
                int a36 = a2.mc.thePlayer.getEntityId();
                a7 = MathHelper.ceiling_double_int((double)(a36 - 2) * 10.0 / 300.0);
                int a37 = MathHelper.ceiling_double_int((double)a36 * 10.0 / 300.0) - a7;
                int n7 = a5 = 0;
                while (n7 < a7 + a37) {
                    if (a5 < a7) {
                        a2.method2949(a18 - a5 * 8 - 9, a24, 16, 18, 9, 9);
                    } else {
                        a2.method2949(a18 - a5 * 8 - 9, a24, 25, 18, 9, 9);
                    }
                    n7 = ++a5;
                }
            }
            a2.mc.mcProfiler.<clinit>();
        }
    }

    public void updateTick() {
        block3: {
            ItemStack a;
            block5: {
                GuiIngame guiIngame;
                GuiIngame a2;
                block7: {
                    block6: {
                        block4: {
                            if (a2.field_175199_z > 0) {
                                --a2.field_175199_z;
                            }
                            if (a2.lastPlayerHealth > 0) {
                                GuiIngame guiIngame2 = a2;
                                --guiIngame2.lastPlayerHealth;
                                if (guiIngame2.lastPlayerHealth <= 0) {
                                    GuiIngame guiIngame3 = a2;
                                    guiIngame3.field_175201_x = "";
                                    guiIngame3.recordPlaying = "";
                                }
                            }
                            GuiIngame guiIngame4 = a2;
                            ++guiIngame4.field_175195_w;
                            guiIngame4.streamIndicator.func_152439_a();
                            if (guiIngame4.mc.thePlayer == null) break block3;
                            a = a2.mc.thePlayer.inventory.getItemStack();
                            if (a != null) break block4;
                            guiIngame = a2;
                            a2.recordPlayingUpFor = 0;
                            break block5;
                        }
                        if (a2.highlightingItemStack == null || a.getItem() != a2.highlightingItemStack.getItem() || !ItemStack.areItemStacksEqual(a, a2.highlightingItemStack) || !a.isItemStackDamageable() && a.getMetadata() != a2.highlightingItemStack.getMetadata()) break block6;
                        if (a2.recordPlayingUpFor <= 0) break block7;
                        GuiIngame guiIngame5 = a2;
                        guiIngame = guiIngame5;
                        --guiIngame5.recordPlayingUpFor;
                        break block5;
                    }
                    a2.recordPlayingUpFor = 40;
                }
                guiIngame = a2;
            }
            guiIngame.highlightingItemStack = a;
        }
    }

    public GuiNewChat getChatGUI() {
        GuiIngame a;
        return a.persistantChatGUI;
    }

    public GuiPlayerTabOverlay getTabList() {
        GuiIngame a;
        return a.overlayPlayerList;
    }

    public void func_181029_i() {
        GuiIngame a;
        GuiIngame guiIngame = a;
        a.field_175192_A = 10;
        guiIngame.playerHealth = 70;
        guiIngame.field_175193_B = 20;
    }

    /*
     * WARNING - void declaration
     */
    public void renderStreamIndicator(ScaledResolution scaledResolution) {
        void a;
        GuiIngame guiIngame;
        GuiIngame a2;
        GuiIngame guiIngame2 = a2;
        guiIngame2.mc.mcProfiler.endStartSection("demo");
        String a3 = "";
        if (guiIngame2.mc.theWorld.getTotalWorldTime() >= 120500L) {
            a3 = I18n.format("demo.demoExpired", new Object[0]);
            guiIngame = a2;
        } else {
            Object[] objectArray = new Object[1];
            objectArray[0] = StringUtils.ticksToElapsedTime((int)(120500L - a2.mc.theWorld.getTotalWorldTime()));
            a3 = I18n.format("demo.remainingTime", objectArray);
            guiIngame = a2;
        }
        int a4 = guiIngame.getFontRenderer().getStringWidth(a3);
        a2.getFontRenderer().drawStringWithShadow(a3, a.getScaledWidth() - a4 - 10, 5.0f, 0xFFFFFF);
        a2.mc.mcProfiler.<clinit>();
    }

    /*
     * WARNING - void declaration
     */
    public void renderHorseJumpBar(ScaledResolution scaledResolution, int n) {
        void a;
        GuiIngame a2;
        GuiIngame guiIngame = a2;
        a2.mc.mcProfiler.endStartSection("jumpBar");
        guiIngame.mc.getTextureManager().deleteTexture(Gui.optionsBackground);
        float a3 = guiIngame.mc.thePlayer.getHorseJumpPower();
        int a4 = 182;
        int a5 = (int)(a3 * (float)(a4 + 1));
        int a6 = scaledResolution.getScaleFactor() - 32 + 3;
        guiIngame.method2949((int)a, a6, 0, 84, a4, 5);
        if (a5 > 0) {
            a2.method2949((int)a, a6, 0, 89, a5, 5);
        }
        a2.mc.mcProfiler.<clinit>();
    }

    public void renderExpBar(ScaledResolution a, int a2) {
        int a3;
        int a4;
        GuiIngame a5;
        GuiIngame guiIngame = a5;
        guiIngame.mc.mcProfiler.endStartSection("expBar");
        guiIngame.mc.getTextureManager().deleteTexture(Gui.optionsBackground);
        if (guiIngame.mc.thePlayer.getXPSeed() > 0) {
            int n = 182;
            GuiIngame guiIngame2 = a5;
            int a6 = (int)(guiIngame2.mc.thePlayer.renderOffsetZ * (float)(a4 + true));
            a3 = a.getScaleFactor() - 32 + 3;
            guiIngame2.method2949(a2, a3, 0, 64, a4, 5);
            if (a6 > 0) {
                a5.method2949(a2, a3, 0, 69, a6, 5);
            }
        }
        GuiIngame guiIngame3 = a5;
        guiIngame3.mc.mcProfiler.<clinit>();
        if (guiIngame3.mc.thePlayer.flyToggleTimer > 0) {
            a5.mc.mcProfiler.endStartSection("expLevel");
            a4 = 8453920;
            String a7 = new StringBuilder().insert(0, "").append(a5.mc.thePlayer.flyToggleTimer).toString();
            ScaledResolution scaledResolution = a;
            GuiIngame guiIngame4 = a5;
            a3 = (scaledResolution.getScaledWidth() - guiIngame4.getFontRenderer().getStringWidth(a7)) / 2;
            int a8 = scaledResolution.getScaleFactor() - 31 - 4;
            boolean a9 = false;
            guiIngame4.getFontRenderer().drawString(a7, a3 + 1, a8, 0);
            a5.getFontRenderer().drawString(a7, a3 - 1, a8, 0);
            a5.getFontRenderer().drawString(a7, a3, a8 + 1, 0);
            a5.getFontRenderer().drawString(a7, a3, a8 - 1, 0);
            a5.getFontRenderer().drawString(a7, a3, a8, a4);
            a5.mc.mcProfiler.<clinit>();
        }
    }

    /*
     * Unable to fully structure code
     */
    public void renderGameOverlay(float a) {
        v0 = a = new ScaledResolution(a.mc);
        a = v0.getScaledWidth();
        a = v0.getScaleFactor();
        a.mc.entityRenderer.disableLightmap();
        GlStateManager.enableFog();
        SafeRepresenter$RepresentEnum.method238(new OldUIRenderEvent(a));
        if (SystemInfo.method2529()) {
            v1 = a;
            v2 = v1;
            v1.renderVignette(v1.mc.thePlayer.getBrightness(a), a);
        } else {
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            v2 = a;
        }
        a = v2.mc.thePlayer.inventory.armorItemInSlot(3);
        if (a.mc.gameSettings.intValue23 == 0 && a != null && a.getItem() == Item.getItemFromBlock(Blocks.sandstone)) {
            a.renderPumpkinOverlay(a);
        }
        if (!a.mc.thePlayer.isPotionActive(Potion.field_180148_B)) {
            a = a.mc.thePlayer.prevTimeInPortal + (a.mc.thePlayer.lastReportedPitch - a.mc.thePlayer.prevTimeInPortal) * a;
            if (v3 > 0.0f) {
                a.renderPortal(a, a);
            }
        }
        if (a.mc.playerController.isNotCreative()) {
            a.spectatorGui.renderTooltip(a, a);
        } else {
            a.renderTooltip(a, a);
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        v4 = a;
        v4.mc.getTextureManager().deleteTexture(GuiIngame.optionsBackground);
        GlStateManager.enableFog();
        if (v4.showCrosshair()) {
            GlStateManager.tryBlendFuncSeparate(775, 769, 1, 0);
            GlStateManager.disableTexture2D();
            a.method2949(a / 2 - 7, a / 2 - 7, 0, 0, 16, 16);
        }
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        v5 = a;
        v5.mc.mcProfiler.endStartSection("bossHealth");
        v5.<clinit>();
        v5.mc.mcProfiler.<clinit>();
        if (v5.mc.playerController.isInCreativeMode()) {
            a.renderDemo(a);
        }
        GlStateManager.<clinit>();
        if (a.mc.thePlayer.getMaxInPortalTime() > 0) {
            v6 = a;
            v6.mc.mcProfiler.endStartSection("sleep");
            GlStateManager.enableColorMaterial();
            GlStateManager.enableTexture2D();
            a = v6.mc.thePlayer.getMaxInPortalTime();
            a = (float)a / 100.0f;
            if (v7 > 1.0f) {
                a = 1.0f - (float)(a - 100) / 10.0f;
            }
            a = (int)(220.0f * a) << 24 | 0x101020;
            GuiIngame.drawRect(0, 0, a, a, a);
            GlStateManager.disableTexture2D();
            GlStateManager.disableLighting();
            a.mc.mcProfiler.<clinit>();
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        a = a / 2 - 91;
        v8 = a;
        if (a.mc.thePlayer.isRidingHorse()) {
            v8.renderHorseJumpBar(a, a);
            v9 = a;
        } else {
            if (v8.mc.playerController.isSpectatorMode()) {
                a.renderExpBar(a, a);
            }
            v9 = a;
        }
        if (v9.mc.gameSettings.flag35 && !a.mc.playerController.isNotCreative()) {
            v10 = a;
            v11 = v10;
            v10.renderSelectedItem(a);
        } else {
            if (a.mc.thePlayer.isSpectator()) {
                a.spectatorGui.func_175263_a(a);
            }
            v11 = a;
        }
        if (v11.mc.isJvm64bit()) {
            a.renderStreamIndicator(a);
        }
        if (a.mc.gameSettings.flag10) {
            a.overlayDebug.renderDebugInfo(a);
        }
        if (a.field_175199_z > 0) {
            v12 = a;
            v12.mc.mcProfiler.endStartSection("overlayMessage");
            a = (float)v12.field_175199_z - a;
            a = (int)(a * 255.0f / 20.0f);
            if (a > 255) {
                a = 255;
            }
            if (a > 8) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate(a / 2, a - 68, 0.0f);
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                a = 0xFFFFFF;
                if (a.recordIsPlaying) {
                    a = MathHelper.hsvToRGB(a / 50.0f, 0.7f, 0.6f) & 0xFFFFFF;
                }
                a.getFontRenderer().drawString(a.field_175200_y, -a.getFontRenderer().getStringWidth(a.field_175200_y) / 2, -4, a + (a << 24 & -16777216));
                GlStateManager.<clinit>();
                GlStateManager.pushMatrix();
            }
            a.mc.mcProfiler.<clinit>();
        }
        if (a.lastPlayerHealth > 0) {
            v13 = a;
            v13.mc.mcProfiler.endStartSection("titleAndSubtitle");
            a = (float)v13.lastPlayerHealth - a;
            a = 255;
            v14 = a;
            if (v13.lastPlayerHealth > v14.field_175193_B + v14.playerHealth) {
                v15 = a;
                a = (float)(v15.field_175192_A + v15.playerHealth + a.field_175193_B) - a;
                a = (int)(a * 255.0f / (float)a.field_175192_A);
            }
            v16 = a;
            if (v16.lastPlayerHealth <= v16.field_175193_B) {
                a = (int)(a * 255.0f / (float)a.field_175193_B);
            }
            a = MathHelper.clamp_int(a, 0, 255);
            if (a > 8) {
                GlStateManager.disableRescaleNormal();
                GlStateManager.translate(a / 2, a / 2, 0.0f);
                GlStateManager.enableFog();
                GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
                GlStateManager.disableRescaleNormal();
                GlStateManager.scale(4.0f, 4.0f, 4.0f);
                a = a << 24 & -16777216;
                a = new DrawTextEvent(a.field_175201_x);
                SafeRepresenter$RepresentEnum.method238((EnchantmentHelper$1)a);
                a.field_175201_x = a.text;
                a.getFontRenderer().drawString(a.field_175201_x, -a.getFontRenderer().getStringWidth(a.field_175201_x) / 2, -10.0f, 0xFFFFFF | a, true);
                GlStateManager.pushMatrix();
                GlStateManager.disableRescaleNormal();
                GlStateManager.scale(2.0f, 2.0f, 2.0f);
                a = new DrawTextEvent(a.recordPlaying);
                SafeRepresenter$RepresentEnum.method238(a);
                a.recordPlaying = a.text;
                a.getFontRenderer().drawString(a.recordPlaying, -a.getFontRenderer().getStringWidth(a.recordPlaying) / 2, 5.0f, 0xFFFFFF | a, true);
                GlStateManager.pushMatrix();
                GlStateManager.<clinit>();
                GlStateManager.pushMatrix();
            }
            a.mc.mcProfiler.<clinit>();
        }
        a = a.mc.theWorld.getScoreboard();
        a = null;
        a = a.createTeam(a.mc.thePlayer.getName());
        if (a != null && (a = a.getChatFormat().getColorIndex()) >= 0) {
            a = a.getObjectiveInDisplaySlot(3 + a);
        }
        v17 = a != null ? a : (a = a.getObjectiveInDisplaySlot(1));
        if (a != null) {
            a.renderScoreboard((ScoreObjective)a, a);
        }
        GlStateManager.enableFog();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.enableTexture2D();
        GlStateManager.disableRescaleNormal();
        GlStateManager.translate(0.0f, a - 48, 0.0f);
        v18 = a;
        v19 = a;
        v19.mc.mcProfiler.endStartSection("chat");
        v19.persistantChatGUI.drawChat(a.field_175195_w);
        v18.mc.mcProfiler.<clinit>();
        GlStateManager.pushMatrix();
        a = a.getObjectiveInDisplaySlot(0);
        if (!v18.mc.gameSettings.keyBindFullscreen.isKeyDown()) ** GOTO lbl280
        if (!a.mc.isCallingFromMinecraftThread()) ** GOTO lbl-1000
        if (a.mc.thePlayer.sendQueue.getPlayerInfoMap().size() <= 1 && a == null) {
lbl280:
            // 2 sources

            a.overlayPlayerList.updatePlayerList(false);
        } else lbl-1000:
        // 2 sources

        {
            v20 = a;
            v20.overlayPlayerList.updatePlayerList(true);
            v20.overlayPlayerList.renderPlayerlist(a, a, (ScoreObjective)a);
        }
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.disableAlpha();
        GlStateManager.disableTexture2D();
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

    public void renderPlayerStats(ScaledResolution a) {
        GuiIngame a2;
        a2.streamIndicator.render(a.getScaledWidth() - 10, 10);
    }

    public void setRecordPlaying(IChatComponent a, boolean a2) {
        GuiIngame a3;
        a3.setRecordPlaying(a.getFormattedText(), a2);
    }

    private void renderHotbarItem(int a, int a2, int a3, float a4, EntityPlayer a5) {
        ItemStack a6 = a5.inventory.mainInventory[a];
        if (a6 != null) {
            GuiIngame a7;
            float f;
            float a8 = (float)a6.stackSize - a4;
            if (f > 0.0f) {
                GlStateManager.disableRescaleNormal();
                float a9 = 1.0f + a8 / 5.0f;
                GlStateManager.translate(a2 + 8, a3 + 12, 0.0f);
                GlStateManager.scale(1.0f / a9, (a9 + 1.0f) / 2.0f, 1.0f);
                GlStateManager.translate(-(a2 + 8), -(a3 + 12), 0.0f);
            }
            a7.itemRenderer.renderItemIntoGUI(a6, a2, a3);
            if (a8 > 0.0f) {
                GlStateManager.pushMatrix();
            }
            GuiIngame guiIngame = a7;
            guiIngame.itemRenderer.renderItemOverlays(guiIngame.mc.standardGalacticFontRenderer, a6, a2, a3);
        }
    }

    /*
     * WARNING - void declaration
     */
    private void renderPortal(float a, ScaledResolution a2) {
        void a3;
        GuiIngame a4;
        if (a < 1.0f) {
            float f = a;
            a = f * f;
            a *= a;
            a = a * 0.8f + 0.2f;
        }
        GlStateManager.enableTexture2D();
        GlStateManager.enableColorMaterial();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, a);
        GuiIngame guiIngame = a4;
        guiIngame.mc.getTextureManager().deleteTexture(TextureMap.locationBlocksTexture);
        TextureAtlasSprite textureAtlasSprite = guiIngame.mc.getBlockRendererDispatcher().getBlockModelShapes().getTexture(Blocks.portal.getDefaultState());
        float a5 = textureAtlasSprite.getMinU();
        float a6 = textureAtlasSprite.getMinV();
        float a7 = textureAtlasSprite.getMaxV();
        float a8 = textureAtlasSprite.getMaxU();
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = tessellator.getWorldRenderer();
        void v4 = a3;
        ScaledResolution scaledResolution = a2;
        void v6 = a3;
        v6.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        v6.pos(0.0, a2.getScaleFactor(), -90.0).tex(a5, a8).noColor();
        a3.pos(scaledResolution.getScaledWidth(), a2.getScaleFactor(), -90.0).tex(a7, a8).noColor();
        v4.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(a7, a6).noColor();
        v4.pos(0.0, 0.0, -90.0).tex(a5, a6).noColor();
        tessellator.<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.disableLighting();
        GlStateManager.disableTexture2D();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    private void renderPumpkinOverlay(ScaledResolution a) {
        WorldRenderer a2;
        GuiIngame a3;
        GlStateManager.enableColorMaterial();
        GlStateManager.depthMask(false);
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.enableTexture2D();
        a3.mc.getTextureManager().deleteTexture(widgetsTexPath);
        Tessellator tessellator = Tessellator.getInstance();
        WorldRenderer worldRenderer = a2 = tessellator.getWorldRenderer();
        ScaledResolution scaledResolution = a;
        WorldRenderer worldRenderer2 = a2;
        worldRenderer2.begin(7, DefaultVertexFormats.POSITION_TEX_COLOR_NORMAL);
        worldRenderer2.pos(0.0, a.getScaleFactor(), -90.0).tex(0.0, 1.0).noColor();
        a2.pos(scaledResolution.getScaledWidth(), a.getScaleFactor(), -90.0).tex(1.0, 1.0).noColor();
        worldRenderer.pos(scaledResolution.getScaledWidth(), 0.0, -90.0).tex(1.0, 0.0).noColor();
        worldRenderer.pos(0.0, 0.0, -90.0).tex(0.0, 0.0).noColor();
        tessellator.<clinit>();
        GlStateManager.depthMask(true);
        GlStateManager.disableLighting();
        GlStateManager.disableTexture2D();
        GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
    }

    /*
     * WARNING - void declaration
     */
    private void renderScoreboard(ScoreObjective a, ScaledResolution a2) {
        Iterator iterator;
        ArrayList a3;
        GuiIngame guiIngame;
        GuiIngame a4;
        void a5;
        if (Class2798.noRender.isEnabled() && NoRender.scoreboard.getValue().booleanValue()) {
            return;
        }
        Scoreboard a6 = a.getScoreboard();
        Collection collection = a6.getSortedScores(a);
        ArrayList a7 = Lists.newArrayList((Iterable)Iterables.filter((Iterable)a5, (Predicate)new GuiIngame$1(a4)));
        if (a7.size() > 15) {
            ArrayList arrayList = Lists.newArrayList((Iterable)Iterables.skip((Iterable)a7, (int)(a5.size() - 15)));
            guiIngame = a4;
        } else {
            a3 = a7;
            guiIngame = a4;
        }
        int a8 = guiIngame.getFontRenderer().getStringWidth(a.getName());
        Iterator iterator2 = iterator = a3.iterator();
        while (iterator2.hasNext()) {
            Object a9 = iterator.next();
            Score a10 = (Score)a9;
            ScorePlayerTeam a11 = a6.createTeam(a10.getPlayerName());
            String a12 = new StringBuilder().insert(0, ScorePlayerTeam.formatPlayerName(a11, a10.getPlayerName())).append(": ").append((Object)EnumChatFormatting.RED).append(a10.getScorePoints()).toString();
            a8 = Math.max(a8, a4.getFontRenderer().getStringWidth(a12));
            iterator2 = iterator;
        }
        int a13 = a3.size() * a4.getFontRenderer().FONT_HEIGHT;
        int a14 = a2.getScaleFactor() / 2 + a13 / 3;
        int a15 = 3;
        int a16 = a2.getScaledWidth() - a8 - a15;
        int a17 = 0;
        for (Score a18 : a3) {
            String a19 = ScorePlayerTeam.formatPlayerName(a6.createTeam(a18.getPlayerName()), a18.getPlayerName());
            String a20 = (Object)((Object)EnumChatFormatting.RED) + "" + a18.getScorePoints();
            int a21 = a14 - ++a17 * a4.getFontRenderer().FONT_HEIGHT;
            int a22 = a2.getScaledWidth() - a15 + 2;
            int n = a21;
            GuiIngame.drawRect(a16 - 2, n, a22, n + a4.getFontRenderer().FONT_HEIGHT, 0x50000000);
            DrawTextEvent a23 = new DrawTextEvent(a19);
            SafeRepresenter$RepresentEnum.method238(a23);
            a19 = a23.text;
            a4.getFontRenderer().drawString(a19, a16, a21, 0x20FFFFFF);
            DrawTextEvent a24 = new DrawTextEvent(a20);
            SafeRepresenter$RepresentEnum.method238(a24);
            String string = a20 = a24.text;
            a4.getFontRenderer().drawString(string, a22 - a4.getFontRenderer().getStringWidth(string), a21, 0x20FFFFFF);
            if (a17 != a3.size()) continue;
            String a25 = a.getName();
            GuiIngame.drawRect(a16 - 2, a21 - a4.getFontRenderer().FONT_HEIGHT - 1, a22, a21 - 1, 0x60000000);
            GuiIngame.drawRect(a16 - 2, a21 - 1, a22, a21, 0x50000000);
            DrawTextEvent a26 = new DrawTextEvent(a25);
            SafeRepresenter$RepresentEnum.method238(a26);
            a25 = a26.text;
            String string2 = a25;
            a4.getFontRenderer().drawString(string2, a16 + a8 / 2 - a4.getFontRenderer().getStringWidth(string2) / 2, a21 - a4.getFontRenderer().FONT_HEIGHT, 0x20FFFFFF);
        }
    }

    public void renderTooltip(ScaledResolution a, float a2) {
        GuiIngame a3;
        if (a3.mc.getRenderViewEntity() instanceof EntityPlayer) {
            int a4;
            GlStateManager.color(1.0f, 1.0f, 1.0f, 1.0f);
            GuiIngame guiIngame = a3;
            guiIngame.mc.getTextureManager().deleteTexture(pumpkinBlurTexPath);
            EntityPlayer a5 = (EntityPlayer)guiIngame.mc.getRenderViewEntity();
            int a6 = a.getScaledWidth() / 2;
            GuiIngame guiIngame2 = a3;
            int a7 = a3.lastPlayerHealth;
            guiIngame2.lastPlayerHealth = (int)-90.0f;
            guiIngame2.method2949(a6 - 91, a.getScaleFactor() - 22, 0, 0, 182, 22);
            guiIngame2.method2949(a6 - 91 - 1 + a5.inventory.currentItem * 20, a.getScaleFactor() - 22 - 1, 0, 22, 24, 22);
            guiIngame2.lastPlayerHealth = a7;
            GlStateManager.enableAlpha();
            GlStateManager.enableFog();
            GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
            RenderHelper.disableStandardItemLighting();
            int n = a4 = 0;
            while (true) {
                if (n >= 9) break;
                ScaledResolution scaledResolution = a;
                int a8 = scaledResolution.getScaledWidth() / 2 - 90 + a4 * 20 + 2;
                int a9 = scaledResolution.getScaleFactor() - 16 - 3;
                a3.renderHotbarItem(a4++, a8, a9, a2, a5);
                n = a4;
            }
            RenderHelper.<clinit>();
            GlStateManager.enableCull();
            GlStateManager.<clinit>();
        }
    }

    public GuiIngame(Minecraft a) {
        GuiIngame a2;
        GuiIngame guiIngame = a2;
        GuiIngame guiIngame2 = a2;
        GuiIngame guiIngame3 = a2;
        GuiIngame guiIngame4 = a2;
        GuiIngame guiIngame5 = a2;
        GuiIngame guiIngame6 = a2;
        guiIngame6.rand = new Random();
        guiIngame5.field_175200_y = "";
        guiIngame5.prevVignetteBrightness = 1.0f;
        guiIngame4.field_175201_x = "";
        guiIngame4.recordPlaying = "";
        guiIngame3.updateCounter = 0;
        guiIngame3.remainingHighlightTicks = 0;
        guiIngame2.healthUpdateCounter = 0L;
        guiIngame2.lastSystemTime = 0L;
        guiIngame.mc = a;
        guiIngame.itemRenderer = a.getRenderItem();
        GuiIngame guiIngame7 = a2;
        a2.overlayDebug = new GuiOverlayDebug(a);
        GuiIngame guiIngame8 = a2;
        guiIngame7.spectatorGui = new GuiSpectator(a);
        GuiIngame guiIngame9 = a2;
        a2.persistantChatGUI = new GuiNewChat(a);
        GuiIngame guiIngame10 = a2;
        a2.streamIndicator = new GuiStreamIndicator(a);
        GuiIngame guiIngame11 = a2;
        a2.overlayPlayerList = new GuiPlayerTabOverlay(a, a2);
        a2.func_181029_i();
    }

    public void displayTitle(String a, String a2, int a3, int a4, int a5) {
        GuiIngame a6;
        if (a == null && a2 == null && a3 < 0 && a4 < 0 && a5 < 0) {
            GuiIngame guiIngame = a6;
            a6.field_175201_x = "";
            guiIngame.recordPlaying = "";
            guiIngame.lastPlayerHealth = 0;
            return;
        }
        if (a != null) {
            a6.field_175201_x = a;
            a6.lastPlayerHealth = a6.field_175192_A + a6.playerHealth + a6.field_175193_B;
            return;
        }
        if (a2 != null) {
            a6.recordPlaying = a2;
            return;
        }
        if (a3 >= 0) {
            a6.field_175192_A = a3;
        }
        if (a4 >= 0) {
            a6.playerHealth = a4;
        }
        if (a5 >= 0) {
            a6.field_175193_B = a5;
        }
        if (a6.lastPlayerHealth > 0) {
            GuiIngame guiIngame = a6;
            a6.lastPlayerHealth = guiIngame.field_175192_A + guiIngame.playerHealth + a6.field_175193_B;
        }
    }

    public GuiSpectator getSpectatorGui() {
        GuiIngame a;
        return a.spectatorGui;
    }
}

