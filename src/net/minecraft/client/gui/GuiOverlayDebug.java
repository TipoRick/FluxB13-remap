/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  com.google.common.collect.Lists
 *  com.google.common.collect.UnmodifiableIterator
 *  org.lwjgl.opengl.Display
 *  org.lwjgl.opengl.GL11
 */
package net.minecraft.client.gui;

import com.google.common.base.Strings;
import com.google.common.collect.Lists;
import com.google.common.collect.UnmodifiableIterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.ClientBrandRetriever;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.FrameTimer;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition$MovingObjectType;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.EnumSkyBlock;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.WorldChunkManager;
import net.minecraft.world.chunk.Chunk;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.yaml.snakeyaml.constructor.SafeConstructor$1;
import today.flux.utility.ReflectionUtil;

public class GuiOverlayDebug
extends Gui {
    private final FontRenderer fontRenderer;
    private final Minecraft mc;

    private int func_181553_a(int a, int a2, float a3) {
        int a4 = a >> 24 & 0xFF;
        int a5 = a >> 16 & 0xFF;
        int a6 = a >> 8 & 0xFF;
        int a7 = a & 0xFF;
        int a8 = a2 >> 24 & 0xFF;
        int a9 = a2 >> 16 & 0xFF;
        int a10 = a2 >> 8 & 0xFF;
        int a11 = a2 & 0xFF;
        int a12 = MathHelper.clamp_int((int)((float)a4 + (float)(a8 - a4) * a3), 0, 255);
        int a13 = MathHelper.clamp_int((int)((float)a5 + (float)(a9 - a5) * a3), 0, 255);
        int a14 = MathHelper.clamp_int((int)((float)a6 + (float)(a10 - a6) * a3), 0, 255);
        int a15 = MathHelper.clamp_int((int)((float)a7 + (float)(a11 - a7) * a3), 0, 255);
        return a12 << 24 | a13 << 16 | a14 << 8 | a15;
    }

    public void renderDebugInfo(ScaledResolution scaledResolution) {
        GuiOverlayDebug a;
        GuiOverlayDebug guiOverlayDebug = a;
        a.mc.mcProfiler.endStartSection("debug");
        GlStateManager.disableRescaleNormal();
        guiOverlayDebug.renderDebugInfoLeft();
        guiOverlayDebug.renderDebugInfoRight(scaledResolution);
        GlStateManager.pushMatrix();
        guiOverlayDebug.mc.mcProfiler.<clinit>();
    }

    private static long bytesToMb(long a) {
        return a / 1024L / 1024L;
    }

    public void renderDebugInfoRight(ScaledResolution a) {
        int a2;
        GuiOverlayDebug a3;
        List a4 = a3.call();
        int n = a2 = 0;
        while (n < a4.size()) {
            String a5 = (String)a4.get(a2);
            if (!Strings.isNullOrEmpty((String)a5)) {
                GuiOverlayDebug guiOverlayDebug = a3;
                int a6 = guiOverlayDebug.fontRenderer.FONT_HEIGHT;
                int a7 = guiOverlayDebug.fontRenderer.getStringWidth(a5);
                int a8 = a.getScaledWidth() - 2 - a7;
                int a9 = 2 + a6 * a2;
                GuiOverlayDebug.drawRect(a8 - 1, a9 - 1, a8 + a7 + 1, a9 + a6 - 1, -1873784752);
                guiOverlayDebug.fontRenderer.drawString(a5, a8, a9, 0xE0E0E0);
            }
            n = ++a2;
        }
    }

    /*
     * WARNING - void declaration
     */
    public void renderDebugInfoLeft() {
        int a;
        GuiOverlayDebug a2;
        List a3 = a2.getDebugInfoRight();
        int n = a = 0;
        while (n < a3.size()) {
            String a4 = (String)a3.get(a);
            if (!Strings.isNullOrEmpty((String)a4)) {
                void a5;
                GuiOverlayDebug guiOverlayDebug = a2;
                int a6 = guiOverlayDebug.fontRenderer.FONT_HEIGHT;
                int a7 = guiOverlayDebug.fontRenderer.getStringWidth(a4);
                boolean a8 = true;
                int n2 = 2 + a6 * a;
                GuiOverlayDebug.drawRect(1, (int)(a5 - 1), 2 + a7 + 1, (int)(a5 + a6 - true), -1873784752);
                guiOverlayDebug.fontRenderer.drawString(a4, 2, (int)a5, 0xE0E0E0);
            }
            n = ++a;
        }
    }

    private boolean isReducedDebug() {
        GuiOverlayDebug a;
        if (a.mc.thePlayer.isAllowEdit() || a.mc.gameSettings.flag7) {
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    public List call() {
        Object a;
        GuiOverlayDebug a2;
        long a3 = Runtime.getRuntime().maxMemory();
        long a4 = Runtime.getRuntime().totalMemory();
        long a5 = Runtime.getRuntime().freeMemory();
        long a6 = a4 - a5;
        Object[] objectArray = new String[9];
        Object[] objectArray2 = new Object[2];
        objectArray2[0] = System.getProperty("java.version");
        objectArray2[1] = a2.mc.isFancyGraphicsEnabled() ? 64 : 32;
        objectArray[0] = String.format("Java: %s %dbit", objectArray2);
        Object[] objectArray3 = new Object[3];
        objectArray3[0] = a6 * 100L / a3;
        objectArray3[1] = GuiOverlayDebug.bytesToMb(a6);
        objectArray3[2] = GuiOverlayDebug.bytesToMb(a3);
        objectArray[1] = String.format("Mem: % 2d%% %03d/%03dMB", objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[0] = a4 * 100L / a3;
        objectArray4[1] = GuiOverlayDebug.bytesToMb(a4);
        objectArray[2] = String.format("Allocated: % 2d%% %03dMB", objectArray4);
        objectArray[3] = "";
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = OpenGlHelper.getCpu();
        objectArray[4] = String.format("CPU: %s", objectArray5);
        objectArray[5] = "";
        Object[] objectArray6 = new Object[3];
        objectArray6[0] = Display.getWidth();
        objectArray6[1] = Display.getHeight();
        objectArray6[2] = GL11.glGetString((int)7936);
        objectArray[6] = String.format("Display: %dx%d (%s)", objectArray6);
        objectArray[7] = GL11.glGetString((int)7937);
        objectArray[8] = GL11.glGetString((int)7938);
        ArrayList a7 = Lists.newArrayList((Object[])objectArray);
        if (ReflectionUtil.class70824.method311()) {
            a = ReflectionUtil.method2655(ReflectionUtil.class7088, new Object[0]);
            ArrayList arrayList = a7;
            arrayList.add("");
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = false;
            arrayList.addAll((Collection)ReflectionUtil.method2673(a, ReflectionUtil.class70824, objectArray7));
        }
        if (a2.isReducedDebug()) {
            return a7;
        }
        if (a2.mc.objectMouseOver != null && a2.mc.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY && a2.mc.objectMouseOver.getBlockPos() != null) {
            void a8;
            GuiOverlayDebug guiOverlayDebug = a2;
            a = guiOverlayDebug.mc.objectMouseOver.getBlockPos();
            IBlockState a9 = guiOverlayDebug.mc.theWorld.getBlockState((BlockPos)a);
            if (guiOverlayDebug.mc.theWorld.getWorldType() != WorldType.LARGE_BIOMES) {
                a9 = a9.getBlock().getActualState(a9, a2.mc.theWorld, (BlockPos)a);
            }
            a7.add("");
            a7.add(String.valueOf(Block.blockRegistry.getNameForObject(a9.getBlock())));
            UnmodifiableIterator unmodifiableIterator = a9.getProperties().entrySet().iterator();
            void v9 = a8;
            while (v9.hasNext()) {
                ArrayList arrayList;
                Map.Entry a10 = (Map.Entry)a8.next();
                String a11 = ((Comparable)a10.getValue()).toString();
                if (a10.getValue() == Boolean.TRUE) {
                    a11 = (Object)((Object)EnumChatFormatting.BLUE) + a11;
                    arrayList = a7;
                } else {
                    if (a10.getValue() == Boolean.FALSE) {
                        a11 = (Object)((Object)EnumChatFormatting.RED) + a11;
                    }
                    arrayList = a7;
                }
                arrayList.add(((IProperty)a10.getKey()).getName() + ": " + a11);
                v9 = a8;
            }
        }
        return a7;
    }

    /*
     * WARNING - void declaration
     */
    public GuiOverlayDebug(Minecraft minecraft) {
        void a;
        GuiOverlayDebug a2;
        GuiOverlayDebug guiOverlayDebug = a2;
        guiOverlayDebug.mc = a;
        guiOverlayDebug.fontRenderer = minecraft.standardGalacticFontRenderer;
    }

    private int func_181552_c(int a, int a2, int a3, int a4) {
        GuiOverlayDebug a5;
        if (a < a3) {
            return a5.func_181553_a(-16711936, -256, (float)a / (float)a3);
        }
        return a5.func_181553_a(-256, -65536, (float)(a - a3) / (float)(a4 - a3));
    }

    /*
     * Enabled aggressive block sorting
     */
    public List getDebugInfoRight() {
        BlockPos a;
        GuiOverlayDebug a2;
        BlockPos a3 = new BlockPos(a2.mc.getRenderViewEntity().lastTickPosX, a2.mc.getRenderViewEntity().getEntityBoundingBox().minZ, a2.mc.getRenderViewEntity().posZ);
        if (a2.isReducedDebug()) {
            Object[] objectArray = new String[8];
            objectArray[0] = new StringBuilder().insert(0, "Minecraft 1.8.8 (").append(a2.mc.func_181538_aA()).append("/vanilla)").toString();
            objectArray[1] = a2.mc.debugProfilerName;
            objectArray[2] = a2.mc.renderGlobal.getDebugInfoEntities();
            objectArray[3] = a2.mc.renderGlobal.getDebugInfoRenders();
            objectArray[4] = new StringBuilder().insert(0, "P: ").append(a2.mc.effectRenderer.getStatistics()).append(". T: ").append(a2.mc.theWorld.getProviderName()).toString();
            objectArray[5] = a2.mc.theWorld.getDebugLoadedEntities();
            objectArray[6] = "";
            Object[] objectArray2 = new Object[3];
            objectArray2[0] = a3.getY() & 0xF;
            objectArray2[1] = a3.getX() & 0xF;
            objectArray2[2] = a3.getZ() & 0xF;
            objectArray[7] = String.format("Chunk-relative: %d %d %d", objectArray2);
            return Lists.newArrayList((Object[])objectArray);
        }
        Entity a4 = a2.mc.getRenderViewEntity();
        EnumFacing a5 = a4.getHorizontalFacing();
        String a6 = "Invalid";
        switch (SafeConstructor$1.$SwitchMap$org$yaml$snakeyaml$nodes$NodeId[a5.ordinal()]) {
            case 1: {
                a6 = "Towards negative Z";
                break;
            }
            case 2: {
                a6 = "Towards positive Z";
                break;
            }
            case 3: {
                a6 = "Towards negative X";
                break;
            }
            case 4: {
                a6 = "Towards positive X";
                break;
            }
        }
        Object[] objectArray = new String[11];
        objectArray[0] = new StringBuilder().insert(0, "Minecraft 1.8.8 (").append(a2.mc.func_181538_aA()).append("/").append(ClientBrandRetriever.getClientModName()).append(")").toString();
        objectArray[1] = a2.mc.debugProfilerName;
        objectArray[2] = a2.mc.renderGlobal.getDebugInfoEntities();
        objectArray[3] = a2.mc.renderGlobal.getDebugInfoRenders();
        objectArray[4] = new StringBuilder().insert(0, "P: ").append(a2.mc.effectRenderer.getStatistics()).append(". T: ").append(a2.mc.theWorld.getProviderName()).toString();
        objectArray[5] = a2.mc.theWorld.getDebugLoadedEntities();
        objectArray[6] = "";
        Object[] objectArray3 = new Object[3];
        objectArray3[0] = a2.mc.getRenderViewEntity().lastTickPosX;
        objectArray3[1] = a2.mc.getRenderViewEntity().getEntityBoundingBox().minZ;
        objectArray3[2] = a2.mc.getRenderViewEntity().posZ;
        objectArray[7] = String.format("XYZ: %.3f / %.5f / %.3f", objectArray3);
        Object[] objectArray4 = new Object[3];
        objectArray4[0] = a3.getY();
        objectArray4[1] = a3.getX();
        objectArray4[2] = a3.getZ();
        objectArray[8] = String.format("Block: %d %d %d", objectArray4);
        Object[] objectArray5 = new Object[6];
        objectArray5[0] = a3.getY() & 0xF;
        objectArray5[1] = a3.getX() & 0xF;
        objectArray5[2] = a3.getZ() & 0xF;
        objectArray5[3] = a3.getY() >> 4;
        objectArray5[4] = a3.getX() >> 4;
        objectArray5[5] = a3.getZ() >> 4;
        objectArray[9] = String.format("Chunk: %d %d %d in %d %d %d", objectArray5);
        Object[] objectArray6 = new Object[4];
        objectArray6[0] = a5;
        objectArray6[1] = a6;
        objectArray6[2] = Float.valueOf(MathHelper.sin(a4.prevDistanceWalkedModified));
        objectArray6[3] = Float.valueOf(MathHelper.sin(a4.stepHeight));
        objectArray[10] = String.format("Facing: %s (%s) (%.1f / %.1f)", objectArray6);
        ArrayList a7 = Lists.newArrayList((Object[])objectArray);
        if (a2.mc.theWorld != null && a2.mc.theWorld.isWater(a3)) {
            EntityPlayerMP a8;
            Chunk chunk = a2.mc.theWorld.getChunkFromBlockCoords(a3);
            boolean bl = a7.add("Biome: " + ((Chunk)((Object)a)).getBiome((BlockPos)a3, (WorldChunkManager)a2.mc.theWorld.getWorldChunkManager()).biomeName);
            GuiOverlayDebug guiOverlayDebug = a2;
            a7.add("Light: " + ((Chunk)((Object)a)).getLightSubtracted(a3, 0) + " (" + ((Chunk)((Object)a)).getLightFor(EnumSkyBlock.SKY, a3) + " sky, " + ((Chunk)((Object)a)).getLightFor(EnumSkyBlock.BLOCK, a3) + " block)");
            DifficultyInstance a9 = guiOverlayDebug.mc.theWorld.getDifficultyForLocation(a3);
            if (guiOverlayDebug.mc.isCallingFromMinecraftThread() && a2.mc.getIntegratedServer() != null && (a8 = a2.mc.getIntegratedServer().ap().getPlayerByUUID(a2.mc.thePlayer.getUniqueID())) != null) {
                a9 = a8.worldObj.getDifficultyForLocation(new BlockPos(a8));
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[0] = Float.valueOf(a9.getClampedAdditionalDifficulty());
            objectArray7[1] = a2.mc.theWorld.getWorldTime() / 24000L;
            a7.add(String.format("Local Difficulty: %.2f (Day %d)", objectArray7));
        }
        if (a2.mc.entityRenderer != null && a2.mc.entityRenderer.isDrawBlockOutline()) {
            a7.add("Shader: " + a2.mc.entityRenderer.getTheShaderGroup().getShaderGroupName());
        }
        if (a2.mc.objectMouseOver != null && a2.mc.objectMouseOver.typeOfHit == MovingObjectPosition$MovingObjectType.ENTITY && a2.mc.objectMouseOver.getBlockPos() != null) {
            a = a2.mc.objectMouseOver.getBlockPos();
            Object[] objectArray8 = new Object[3];
            objectArray8[0] = a.getY();
            objectArray8[1] = a.getX();
            objectArray8[2] = a.getZ();
            a7.add(String.format("Looking at: %d %d %d", objectArray8));
        }
        return a7;
    }

    private void renderLagometer() {
        GuiOverlayDebug a;
        GlStateManager.enableColorMaterial();
        FrameTimer a2 = a.mc.func_181539_aj();
        int a3 = a2.func_181750_b();
        int a4 = a2.func_181749_a();
        long[] a5 = a2.func_181746_c();
        ScaledResolution a6 = new ScaledResolution(a.mc);
        int a7 = a3;
        int a8 = 0;
        GuiOverlayDebug.drawRect(0, a6.getScaleFactor() - 60, 240, a6.getScaleFactor(), -1873784752);
        int n = a7;
        while (n != a4) {
            FrameTimer frameTimer = a2;
            int a9 = frameTimer.func_181748_a(a5[a7], 30);
            int a10 = a.func_181552_c(MathHelper.clamp_int(a9, 0, 60), 0, 30, 60);
            a.drawVerticalLine(a8++, a6.getScaleFactor(), a6.getScaleFactor() - a9, a10);
            n = frameTimer.func_181751_b(a7 + 1);
        }
        GuiOverlayDebug.drawRect(1, a6.getScaleFactor() - 30 + 1, 14, a6.getScaleFactor() - 30 + 10, -1873784752);
        int n2 = a.fontRenderer.drawString("60", 2, a6.getScaleFactor() - 30 + 2, 0xE0E0E0);
        GuiOverlayDebug guiOverlayDebug = a;
        guiOverlayDebug.drawHorizontalLine(0, 239, a6.getScaleFactor() - 30, -1);
        GuiOverlayDebug.drawRect(1, a6.getScaleFactor() - 60 + 1, 14, a6.getScaleFactor() - 60 + 10, -1873784752);
        GuiOverlayDebug guiOverlayDebug2 = a;
        guiOverlayDebug.fontRenderer.drawString("30", 2, a6.getScaleFactor() - 60 + 2, 0xE0E0E0);
        GuiOverlayDebug guiOverlayDebug3 = a;
        a.drawHorizontalLine(0, 239, a6.getScaleFactor() - 60, -1);
        guiOverlayDebug3.drawHorizontalLine(0, 239, a6.getScaleFactor() - 1, -1);
        guiOverlayDebug3.drawVerticalLine(0, a6.getScaleFactor() - 60, a6.getScaleFactor(), -1);
        guiOverlayDebug2.drawVerticalLine(239, a6.getScaleFactor() - 60, a6.getScaleFactor(), -1);
        if (guiOverlayDebug2.mc.gameSettings.intValue5 <= 120) {
            a.drawHorizontalLine(0, 239, a6.getScaleFactor() - 60 + a.mc.gameSettings.intValue5 / 2, -16711681);
        }
        GlStateManager.disableLighting();
    }
}

