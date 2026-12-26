/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.World;

import com.darkmagician6.eventapi.EventTarget;
import java.util.Arrays;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import today.flux.event.OldUIRenderEvent;
import today.flux.gui.clickgui.classic.RenderUtil;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;
import today.flux.module.implement.World.scaffold.AAC;
import today.flux.module.implement.World.scaffold.Hypixel;
import today.flux.module.implement.World.scaffold.Legit;
import today.flux.module.implement.World.scaffold.New;
import today.flux.module.implement.World.scaffold.Normal;
import today.flux.module.value.BooleanValue;
import today.flux.utility.Fonts;

public class Scaffold
extends Module {
    public static BooleanValue tower;
    public static List list;
    public static BooleanValue safewalk;

    public Scaffold() {
        Scaffold a;
        SubModule[] subModuleArray = new SubModule[5];
        subModuleArray[0] = new Normal();
        subModuleArray[1] = new New();
        subModuleArray[2] = new Legit();
        subModuleArray[3] = new Hypixel();
        subModuleArray[4] = new AAC();
        super("Scaffold", Category.category6, true, subModuleArray);
        Block[] blockArray = new Block[5];
        blockArray[0] = Blocks.obsidian;
        blockArray[1] = Blocks.lava;
        blockArray[2] = Blocks.flowing_lava;
        blockArray[3] = Blocks.water;
        blockArray[4] = Blocks.flowing_water;
        list = Arrays.asList(blockArray);
    }

    @EventTarget
    private void onEvent1010(OldUIRenderEvent a) {
        Scaffold a2;
        int a3 = a2.method700();
        String a4 = String.valueOf(a3);
        int a5 = RenderUtil.method638() / 2 - 5;
        int a6 = RenderUtil.method648() / 2 - 5 - (int)Fonts.fontRenderer3.method2695(a4);
        Fonts.fontRenderer3.method2694(a4, a6, a5, a3 <= 0 ? 0xFF5555 : 0xFFFF55);
    }

    public static boolean method699(ItemStack a) {
        if (a == null) {
            return false;
        }
        if (a.itemDamage <= 0) {
            return false;
        }
        if (!(a.getItem() instanceof ItemBlock)) {
            return false;
        }
        ItemBlock a2 = (ItemBlock)a.getItem();
        if (a2.getBlock() == Blocks.rail) {
            return true;
        }
        if (a2.getBlock() == Blocks.sandstone) {
            return false;
        }
        if (a2.getBlock() == Blocks.redstone_lamp) {
            return false;
        }
        if (a2.getBlock() == Blocks.red_sandstone) {
            return false;
        }
        if (a2.getBlock() == Blocks.air) {
            return false;
        }
        if (a2.getBlock() == Blocks.oak_fence) {
            return false;
        }
        if (a2.getBlock() == Blocks.snow) {
            return false;
        }
        if (!a2.getBlock().canProvidePower()) {
            return false;
        }
        return true;
    }

    static {
        safewalk = new BooleanValue("Scaffold", "SafeWalk", true);
        tower = new BooleanValue("Scaffold", "Tower", true);
    }

    private int method700() {
        int a;
        int a2 = 0;
        int n = a = 9;
        while (true) {
            Scaffold a3;
            if (n >= 45) break;
            ItemStack a4 = a3.mc.thePlayer.openContainer.getSlot(a).getStack();
            if (Scaffold.method699(a4)) {
                a2 += a4.itemDamage;
            }
            n = ++a;
        }
        return a2;
    }
}

