/*
 * Decompiled with CFR 0.152.
 */
package today.flux.event;

import com.darkmagician6.eventapi.events.callables.EventCancellable;
import net.minecraft.block.Block;
import net.minecraft.enchantment.EnchantmentHelper$1;
import net.minecraft.util.BlockPos;

public class EventRenderBlock
extends EventCancellable
implements EnchantmentHelper$1 {
    private BlockPos blockPos;
    private Block block;

    public BlockPos getBlockPos() {
        EventRenderBlock a;
        return a.blockPos;
    }

    /*
     * WARNING - void declaration
     */
    public EventRenderBlock(Block block, BlockPos blockPos) {
        void a;
        EventRenderBlock a2;
        EventRenderBlock eventRenderBlock = a2;
        EventRenderBlock eventRenderBlock2 = a2;
        eventRenderBlock2.block = null;
        eventRenderBlock2.blockPos = null;
        eventRenderBlock.block = a;
        eventRenderBlock.blockPos = blockPos;
    }

    public Block getBlock() {
        EventRenderBlock a;
        return a.block;
    }
}

