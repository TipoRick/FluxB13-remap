/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.Flux;
import today.flux.module.Command;

public class ResetGuiCmd
extends Command {
    public void method254(String[] a) throws Error {
        Flux.fluxClient.getClass359().method175();
    }

    public ResetGuiCmd() {
        super("resetgui", "Reset position of all window", "");
        ResetGuiCmd a;
    }
}

