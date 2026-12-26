/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingKey;
import org.yaml.snakeyaml.parser.Production;

public class ParserImpl$ParseBlockMappingFirstKey
implements Production {
    public final ParserImpl this$0;

    public ParserImpl$ParseBlockMappingFirstKey(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseBlockMappingFirstKey a3;
    }

    private ParserImpl$ParseBlockMappingFirstKey(ParserImpl parserImpl) {
        ParserImpl$ParseBlockMappingFirstKey a;
        a.this$0 = parserImpl;
    }

    public Event produce() {
        ParserImpl$ParseBlockMappingFirstKey a;
        ParserImpl$ParseBlockMappingFirstKey parserImpl$ParseBlockMappingFirstKey = a;
        ParserImpl.access$102(parserImpl$ParseBlockMappingFirstKey.this$0, new ParserImpl$ParseFlowMappingKey(a.this$0, false));
        return ParserImpl.access$1200(parserImpl$ParseBlockMappingFirstKey.this$0, a.this$0.scanner.peekToken().getStartMark());
    }
}

