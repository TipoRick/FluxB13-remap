/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.gui.hud.notification.NotificationManager;
import today.flux.module.Command;
import today.flux.utility.Wrapper;

public class SoundFixCmd
extends Command {
    public void method1781(String[] a) throws Error {
        Wrapper.mc.getSoundHandler().getSndManager().updateAllSounds();
        NotificationManager.method2308("Reloaded sound system.");
    }

    public SoundFixCmd() {
        super("fix", "Reload sound system to fix sound issues", "");
        SoundFixCmd a;
    }
}

