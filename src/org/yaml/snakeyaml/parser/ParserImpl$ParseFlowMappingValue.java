/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseFlowMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;

public class ParserImpl$ParseFlowMappingValue
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseFlowMappingValue(ParserImpl parserImpl) {
        ParserImpl$ParseFlowMappingValue a;
        a.this$0 = parserImpl;
    }

    public Event produce() {
        ParserImpl$ParseFlowMappingValue a;
        ParserImpl$ParseFlowMappingValue parserImpl$ParseFlowMappingValue = a;
        Token a2 = parserImpl$ParseFlowMappingValue.this$0.scanner.getToken();
        ParserImpl.access$600(parserImpl$ParseFlowMappingValue.this$0).push(a2.getStartMark());
        return new ParserImpl$ParseFlowMappingKey(a.this$0, true).produce();
    }

    public ParserImpl$ParseFlowMappingValue(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseFlowMappingValue a3;
    }
}

