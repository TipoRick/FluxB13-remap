/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.parser;

import net.minecraft.client.renderer.block.model.ModelBlock$1;
import org.yaml.snakeyaml.events.Event;
import org.yaml.snakeyaml.parser.ParserImpl;
import org.yaml.snakeyaml.parser.ParserImpl$ParseBlockMappingKey;
import org.yaml.snakeyaml.parser.Production;
import org.yaml.snakeyaml.tokens.Token;

public class ParserImpl$ParseStreamStart
implements Production {
    public final ParserImpl this$0;

    public Event produce() {
        ParserImpl$ParseStreamStart a;
        ParserImpl$ParseStreamStart parserImpl$ParseStreamStart = a;
        Token a2 = parserImpl$ParseStreamStart.this$0.scanner.getToken();
        ParserImpl.access$600(parserImpl$ParseStreamStart.this$0).push(a2.getStartMark());
        return new ParserImpl$ParseBlockMappingKey(a.this$0, null).produce();
    }

    private ParserImpl$ParseStreamStart(ParserImpl parserImpl) {
        ParserImpl$ParseStreamStart a;
        a.this$0 = parserImpl;
    }

    public ParserImpl$ParseStreamStart(ParserImpl a, ModelBlock$1 a2) {
        a3(a);
        ParserImpl$ParseStreamStart a3;
    }
}

