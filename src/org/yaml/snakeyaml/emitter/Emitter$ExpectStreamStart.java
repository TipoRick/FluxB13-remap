/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.io.IOException;
import net.minecraft.client.renderer.tileentity.TileEntityBannerRenderer$1;
import org.yaml.snakeyaml.emitter.Emitter;
import org.yaml.snakeyaml.emitter.Emitter$ExpectDocumentRoot;
import org.yaml.snakeyaml.emitter.EmitterState;
import org.yaml.snakeyaml.events.StreamEndEvent;
import org.yaml.snakeyaml.serializer.SerializerException;

public class Emitter$ExpectStreamStart
implements EmitterState {
    public final Emitter this$0;

    public void expect() throws IOException {
        Emitter$ExpectStreamStart a;
        if (Emitter.access$100(a.this$0) instanceof StreamEndEvent) {
            Emitter$ExpectStreamStart emitter$ExpectStreamStart = a;
            emitter$ExpectStreamStart.this$0.flushStream();
            Emitter.access$202(emitter$ExpectStreamStart.this$0, new Emitter$ExpectDocumentRoot(a.this$0, null));
            return;
        }
        throw new SerializerException(new StringBuilder().insert(0, "expected StreamStartEvent, but got ").append(Emitter.access$100(a.this$0)).toString());
    }

    public Emitter$ExpectStreamStart(Emitter a, TileEntityBannerRenderer.1 a2) {
        a3(a);
        Emitter$ExpectStreamStart a3;
    }

    private Emitter$ExpectStreamStart(Emitter emitter) {
        Emitter$ExpectStreamStart a;
        a.this$0 = emitter;
    }
}

