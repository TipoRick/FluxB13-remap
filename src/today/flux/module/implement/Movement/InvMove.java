/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Keyboard
 */
package today.flux.module.implement.Movement;

import com.darkmagician6.eventapi.EventTarget;
import net.minecraft.client.gui.GuiChat;
import org.lwjgl.input.Keyboard;
import today.flux.event.OldUIRenderEvent;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.SubModule;

public class InvMove
extends Module {
    @EventTarget
    public void onEvent1010(OldUIRenderEvent a) {
        InvMove a2;
        if (a2.mc.currentScreen != null && !(a2.mc.currentScreen instanceof GuiChat)) {
            InvMove invMove = a2;
            InvMove invMove2 = a2;
            invMove.mc.gameSettings.keyBindSneak.setPressed(Keyboard.isKeyDown((int)invMove2.mc.gameSettings.keyBindSneak.getKeyCode()));
            invMove.mc.gameSettings.keyBindJump.setPressed(Keyboard.isKeyDown((int)a2.mc.gameSettings.keyBindJump.getKeyCode()));
            invMove2.mc.gameSettings.keyBindDrop.setPressed(Keyboard.isKeyDown((int)a2.mc.gameSettings.keyBindDrop.getKeyCode()));
            invMove.mc.gameSettings.keyBindUseItem.setPressed(Keyboard.isKeyDown((int)a2.mc.gameSettings.keyBindUseItem.getKeyCode()));
            invMove.mc.gameSettings.keyBindLeft.setPressed(Keyboard.isKeyDown((int)a2.mc.gameSettings.keyBindLeft.getKeyCode()));
        }
    }

    public InvMove() {
        super("InvMove", Category.category3, false, new SubModule[0]);
        InvMove a;
    }
}

