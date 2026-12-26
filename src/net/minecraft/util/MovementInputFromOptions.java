/*
 * Decompiled with CFR 0.152.
 */
package net.minecraft.util;

import net.minecraft.client.settings.GameSettings;
import net.minecraft.util.MovementInput;

public class MovementInputFromOptions
extends MovementInput {
    private final GameSettings gameSettings;

    @Override
    public void updatePlayerMoveState() {
        MovementInputFromOptions a;
        a.gameSettings = (GameSettings)0.0f;
        a.moveStrafe = 0.0f;
        if (a.gameSettings.keyBindSneak.isKeyDown()) {
            a.moveStrafe += 1.0f;
        }
        if (a.gameSettings.keyBindJump.isKeyDown()) {
            a.moveStrafe -= 1.0f;
        }
        if (a.gameSettings.keyBindDrop.isKeyDown()) {
            a.gameSettings += 1.0f;
        }
        if (a.gameSettings.keyBindUseItem.isKeyDown()) {
            a.gameSettings -= 1.0f;
        }
        MovementInputFromOptions movementInputFromOptions = a;
        movementInputFromOptions.jump = movementInputFromOptions.gameSettings.keyBindLeft.isKeyDown();
        movementInputFromOptions.sneak = movementInputFromOptions.gameSettings.keyBindChat.isKeyDown();
        if (movementInputFromOptions.sneak) {
            MovementInputFromOptions movementInputFromOptions2 = a;
            movementInputFromOptions2.gameSettings = (GameSettings)((float)((double)movementInputFromOptions2.gameSettings * 0.3));
            movementInputFromOptions2.moveStrafe = (float)((double)movementInputFromOptions2.moveStrafe * 0.3);
        }
    }

    public MovementInputFromOptions(GameSettings gameSettings) {
        MovementInputFromOptions a;
        a.gameSettings = gameSettings;
    }
}

