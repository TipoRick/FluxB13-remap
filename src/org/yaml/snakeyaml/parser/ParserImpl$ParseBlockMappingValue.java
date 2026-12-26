/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.Production;

public class ParserImpl$ParseBlockMappingValue
implements Production {
    public final ParserImpl this$0;

    public Event produce() {
        ParserImpl$ParseBlockMappingValue a;
        return ParserImpl.access$1300(a.this$0, true, false);
    }

    private ParserImpl$ParseBlockMappingValue(ParserImpl parserImpl) {
        ParserImpl$ParseBlockMappingValue a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseBlockMappingValue(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockMappingValue a3;
    }
}

