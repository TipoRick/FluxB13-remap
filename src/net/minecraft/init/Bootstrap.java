/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.init;

import java.io.PrintStream;
import net.minecraft.block.Block;
import net.minecraft.block.BlockDispenser;
import net.minecraft.block.BlockFire;
import net.minecraft.init.Blocks;
import net.minecraft.init.Bootstrap$1;
import net.minecraft.init.Bootstrap$10;
import net.minecraft.init.Bootstrap$11;
import net.minecraft.init.Bootstrap$12;
import net.minecraft.init.Bootstrap$13;
import net.minecraft.init.Bootstrap$14;
import net.minecraft.init.Bootstrap$15;
import net.minecraft.init.Bootstrap$16;
import net.minecraft.init.Bootstrap$2;
import net.minecraft.init.Bootstrap$3;
import net.minecraft.init.Bootstrap$4;
import net.minecraft.init.Bootstrap$5;
import net.minecraft.init.Bootstrap$6;
import net.minecraft.init.Bootstrap$7;
import net.minecraft.init.Bootstrap$8;
import net.minecraft.init.Bootstrap$9;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.util.LoggingPrintStream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Bootstrap {
    private static final PrintStream SYSOUT;
    private static boolean alreadyRegistered;
    private static final Logger LOGGER;

    public static void registerDispenserBehaviors() {
        if (!alreadyRegistered) {
            alreadyRegistered = true;
            if (LOGGER.isDebugEnabled()) {
                Bootstrap.<clinit>();
            }
            Block.<clinit>();
            BlockFire.<clinit>();
            Item.<init>();
            StatList.initMiningStats();
            Bootstrap.register();
        }
    }

    public static void register() {
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.repeater, new Bootstrap$1());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.experience_bottle, new Bootstrap$9());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.stone_hoe, new Bootstrap$10());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.rabbit_stew, new Bootstrap$11());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.potionitem, new Bootstrap$12());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.saddle, new Bootstrap$13());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.record_stal, new Bootstrap$14());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.iron_door, new Bootstrap$15());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.wooden_shovel, new Bootstrap$16());
        Bootstrap$2 a = new Bootstrap$2();
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.diamond_pickaxe, a);
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.coal, a);
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.record_mall, new Bootstrap$3());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.fireworks, new Bootstrap$4());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.flint_and_steel, new Bootstrap$5());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Item.getItemFromBlock(Blocks.air), new Bootstrap$6());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Items.record_strad, new Bootstrap$7());
        BlockDispenser.dispenseBehaviorRegistry.putObject(Item.getItemFromBlock(Blocks.sandstone), new Bootstrap$8());
    }

    public static void redirectOutputToLog() {
        SYSOUT = System.out;
        alreadyRegistered = false;
        LOGGER = LogManager.getLogger();
    }

    static {
        System.setErr(new LoggingPrintStream("STDERR", System.err));
        System.setOut(new LoggingPrintStream("STDOUT", SYSOUT));
    }

    public static boolean isRegistered() {
        return alreadyRegistered;
    }

    public Bootstrap() {
        Bootstrap a;
    }

    public static void printToSYSOUT(String a) {
        SYSOUT.println(a);
    }
}

