/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectDocumentStart;
import org.yaml.snakeyaml.emitter.EmitterState;

public class Emitter$ExpectDocumentRoot
implements EmitterState {
    public final Emitter this$0;

    public Emitter$ExpectDocumentRoot(Emitter a, TileEntityBannerRenderer$1 a2) {
        a3(a);
        Emitter$ExpectDocumentRoot a3;
    }

    private Emitter$ExpectDocumentRoot(Emitter emitter) {
        Emitter$ExpectDocumentRoot a;
        a.this$0 = emitter;
    }

    public void expect() throws IOException {
        Emitter$ExpectDocumentRoot a;
        new Emitter$ExpectDocumentStart(a.this$0, true).expect();
    }
}

