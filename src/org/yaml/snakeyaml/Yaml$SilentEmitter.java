/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.texture.IIconCreator;
import org.yaml.snakeyaml.Yaml$1;
import org.yaml.snakeyaml.events.Event;

public class Yaml$SilentEmitter
implements IIconCreator {
    private List events;

    public List getEvents() {
        Yaml$SilentEmitter a;
        return a.events;
    }

    public Yaml$SilentEmitter(Yaml$1 a) {
        a2();
        Yaml$SilentEmitter a2;
    }

    private Yaml$SilentEmitter() {
        Yaml$SilentEmitter a;
        Yaml$SilentEmitter yaml$SilentEmitter = a;
        yaml$SilentEmitter.events = new ArrayList(100);
    }

    public void emit(Event a) throws IOException {
        Yaml$SilentEmitter a2;
        a2.events.add(a);
    }
}

