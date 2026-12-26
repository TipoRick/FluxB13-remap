/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Render;

import com.darkmagician6.eventapi.EventTarget;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockOre;
import net.minecraft.block.BlockRedstoneOre;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vector3d;
import today.flux.event.Event365;
import today.flux.event.EventRenderBlock;
import today.flux.event.RespawnEvent;
import today.flux.event.WorldRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.misc.Class1528;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.ModeValue;
import today.flux.utility.ChatUtils;

public class XRay
extends Module {
    public static ModeValue mode;
    public static boolean flag;
    public static BooleanValue emeraldOre;
    private Class1528 class1528;
    private List list;
    public static BooleanValue redstoneOre;
    public static BooleanValue diamondOre;
    public static BooleanValue lapisOre;
    public static BooleanValue goldOre;
    public static BooleanValue coalOre;
    public static BooleanValue ironOre;

    @EventTarget
    public void onEvent2092(RespawnEvent a) {
        XRay a2;
        ChatUtils.method1048("ARIENAI");
        a2.list.clear();
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        flag = mode.getValue().equals("ESP");
    }

    @EventTarget
    public void onEvent3652(Event365 event365) {
        XRay a;
        XRay xRay = this;
        XRay xRay2 = a;
        xRay2.setDisplayName(xRay2.getName() + " \u00a7f" + mode.getValue());
    }

    private void method1519(Vector3d a) {
        XRay a2;
        Vector3d vector3d = a;
        double a3 = vector3d.z - ((Minecraft)((Object)a2.class1528)).getRenderManager().getRenderPosY();
        double a4 = vector3d.y - ((Minecraft)((Object)a2.class1528)).getRenderManager().getRenderPosX();
        double a5 = vector3d.x - ((Minecraft)((Object)a2.class1528)).getRenderManager().getViewerPosX();
        XRay xRay = a2;
        RenderUtil.method662(a3, a4, a5, new Color(0, 0, 0, 0).getRGB(), xRay.method1526(((Minecraft)((Object)xRay.class1528)).theWorld.getBlockState(new BlockPos(a.z, a.y, a.x)).getBlock()).getRGB(), 1.0f);
    }

    private static List method1520(List a) {
        return new ArrayList(a);
    }

    public void method1521() {
        XRay a;
        XRay xRay = a;
        super.onEnable();
        if (((Minecraft)((Object)xRay.class1528)).theWorld == null) {
            return;
        }
        XRay xRay2 = a;
        xRay2.list.clear();
        ((Minecraft)((Object)xRay2.class1528)).renderGlobal.updateDestroyBlockIcons();
    }

    public void method1522() {
        XRay a;
        XRay xRay = a;
        super.onDisable();
        if (((Minecraft)((Object)xRay.class1528)).theWorld == null) {
            return;
        }
        XRay xRay2 = a;
        xRay2.list.clear();
        ((Minecraft)((Object)xRay2.class1528)).renderGlobal.updateDestroyBlockIcons();
    }

    @EventTarget(\ue680=0)
    public void onEvent2897(WorldRenderEvent a) {
        XRay a2;
        Iterator iterator;
        if (!flag) {
            return;
        }
        Iterator iterator2 = iterator = XRay.method1520(a2.list).iterator();
        while (iterator2.hasNext()) {
            Vector3d a3 = (Vector3d)iterator.next();
            XRay xRay = a2;
            Block a4 = ((Minecraft)((Object)xRay.class1528)).theWorld.getBlockState(new BlockPos(a3.z, a3.y, a3.x)).getBlock();
            if (((Minecraft)((Object)xRay.class1528)).thePlayer.getDistance(a3.z, a3.y, a3.x) >= 128.0 || a4 == Blocks.obsidian) {
                a2.list.remove(a3);
                iterator2 = iterator;
                continue;
            }
            if (!XRay.method1525(a4)) {
                iterator2 = iterator;
                continue;
            }
            a2.method1519(a3);
            iterator2 = iterator;
        }
    }

    static {
        String[] stringArray = new String[1];
        stringArray[0] = "ESP";
        mode = new ModeValue("XRay", "Mode", "Old", stringArray);
        coalOre = new BooleanValue("XRay", "Coal Ore", false);
        redstoneOre = new BooleanValue("XRay", "RedStone Ore", false);
        ironOre = new BooleanValue("XRay", "Iron Ore", true);
        goldOre = new BooleanValue("XRay", "Gold Ore", true);
        diamondOre = new BooleanValue("XRay", "Diamond Ore", true);
        emeraldOre = new BooleanValue("XRay", "Emerald Ore", true);
        lapisOre = new BooleanValue("XRay", "Lapis Ore", false);
    }

    @EventTarget
    public void onEvent3039(EventRenderBlock a) {
        XRay a2;
        if (!flag) {
            return;
        }
        if (!a2.class1528.method1328(3.0)) {
            return;
        }
        if (a2.list.size() >= 1000) {
            a2.list.clear();
        }
        EventRenderBlock eventRenderBlock = a;
        BlockPos a3 = eventRenderBlock.getBlockPos();
        Vector3d a4 = new Vector3d(a3.getY(), a3.getX(), a3.getZ());
        if (XRay.method1525(eventRenderBlock.getBlock()) && !a2.method1527(a4) && ((Minecraft)((Object)a2.class1528)).thePlayer.getDistance(a4.z, a4.y, a4.x) <= 128.0) {
            a2.list.add(a4);
            a2.class1528.method1330();
        }
    }

    public static boolean method1525(Block a) {
        if (!(a instanceof BlockOre) && !(a instanceof BlockRedstoneOre)) {
            return false;
        }
        if (coalOre.getValue().booleanValue() && a == Blocks.waterlily) {
            return true;
        }
        if (redstoneOre.getValue().booleanValue() && (a == Blocks.hay_block || a == Blocks.netherrack)) {
            return true;
        }
        if (ironOre.getValue().booleanValue() && a == Blocks.nether_brick_stairs) {
            return true;
        }
        if (goldOre.getValue().booleanValue() && a == Blocks.slime_block) {
            return true;
        }
        if (diamondOre.getValue().booleanValue() && a == Blocks.iron_bars) {
            return true;
        }
        if (emeraldOre.getValue().booleanValue() && a == Blocks.bedrock) {
            return true;
        }
        if (lapisOre.getValue().booleanValue() && a == Blocks.cobblestone) {
            return true;
        }
        return false;
    }

    private Color method1526(Block a) {
        if (a == Blocks.waterlily) {
            return new Color(65, 65, 65);
        }
        if (a == Blocks.hay_block || a == Blocks.netherrack) {
            return new Color(255, 65, 67);
        }
        if (a == Blocks.nether_brick_stairs) {
            return new Color(255, 185, 115);
        }
        if (a == Blocks.slime_block) {
            return new Color(255, 254, 0);
        }
        if (a == Blocks.iron_bars) {
            return new Color(0, 232, 255);
        }
        if (a == Blocks.bedrock) {
            return new Color(1, 255, 0);
        }
        if (a == Blocks.cobblestone) {
            return new Color(4, 0, 255);
        }
        return new Color(1.0f, 1.0f, 1.0f);
    }

    public XRay() {
        super("XRay", Category.category5, mode);
        XRay a;
        XRay xRay = a;
        this.list = new ArrayList();
        XRay xRay2 = a;
        xRay.class1528 = new Class1528();
    }

    private boolean method1527(Vector3d a) {
        Vector3d a2;
        XRay a3;
        Iterator a4 = a3.list.iterator();
        do {
            if (!a4.hasNext()) {
                return false;
            }
            a2 = (Vector3d)a4.next();
        } while (a2.z != a.z || a2.y != a.y || a2.x != a.x);
        return true;
    }
}

