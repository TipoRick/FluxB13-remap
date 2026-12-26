/*
 * Decompiled with CFR 0.152.
 */
package today.flux.module.implement.Command;

import today.flux.Flux;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.misc.Class483;
import today.flux.module.Command;

public class AddAltCmd
extends Command {
    public void method2182(String[] a) throws Error {
        if (Flux.array != null) {
            AddAltCmd a2;
            AltManagerScreen.list.add(0, new Class483(Flux.array[0], Flux.array[1], a2.mc.getSession().getUsername()));
        }
    }

    public AddAltCmd() {
        super("addalt", "Add alt currently logged in to Alt Manager", "");
        AddAltCmd a;
    }
}

