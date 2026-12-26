/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockSequenceEntry;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;

public class ParserImpl$ParseFlowSequenceEntryMappingEnd
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseFlowSequenceEntryMappingEnd(ParserImpl parserImpl) {
        ParserImpl$ParseFlowSequenceEntryMappingEnd a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseFlowSequenceEntryMappingEnd(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseFlowSequenceEntryMappingEnd a3;
    }

    public Event produce() {
        ParserImpl$ParseFlowSequenceEntryMappingEnd a;
        ParserImpl$ParseFlowSequenceEntryMappingEnd parserImpl$ParseFlowSequenceEntryMappingEnd = a;
        Token a2 = parserImpl$ParseFlowSequenceEntryMappingEnd.this$0.scanner.getToken();
        ParserImpl.access$600(parserImpl$ParseFlowSequenceEntryMappingEnd.this$0).push(a2.getStartMark());
        return new ParserImpl$ParseBlockSequenceEntry(a.this$0, null).produce();
    }
}

