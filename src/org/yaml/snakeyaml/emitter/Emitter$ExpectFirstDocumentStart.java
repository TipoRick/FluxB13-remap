/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockSequenceItem;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectFirstDocumentStart
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectFirstDocumentStart a;
        new Emitter$ExpectBlockSequenceItem(a.this$0, true).expect();
    }

    private Emitter$ExpectFirstDocumentStart(Emitter emitter) {
        Emitter$ExpectFirstDocumentStart a;
        a.this$0 = emitter;
    }

    public Emitter$ExpectFirstDocumentStart(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectFirstDocumentStart a3;
    }
}

