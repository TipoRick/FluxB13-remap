/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.events.StreamEndEvent;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockNode;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.FlowEntryToken;

public class ParserImpl$ParseIndentlessSequenceEntry
implements Production {
    public final ParserImpl this$0;

    private ParserImpl$ParseIndentlessSequenceEntry(ParserImpl parserImpl) {
        ParserImpl$ParseIndentlessSequenceEntry a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseIndentlessSequenceEntry(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseIndentlessSequenceEntry a3;
    }

    public Event produce() {
        ParserImpl$ParseIndentlessSequenceEntry a;
        FlowEntryToken a2 = (FlowEntryToken)a.this$0.scanner.getToken();
        StreamEndEvent streamEndEvent = new StreamEndEvent(a2.getStartMark(), a2.getEndMark());
        ParserImpl.access$102(a.this$0, new ParserImpl$ParseBlockNode(a.this$0, null));
        return streamEndEvent;
    }
}

