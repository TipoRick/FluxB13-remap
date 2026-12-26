/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.tokens;

import org.yaml.snakeyaml.error.Mark;
import org.yaml.snakeyaml.tokens.TagTuple;
import org.yaml.snakeyaml.tokens.Token;
import org.yaml.snakeyaml.tokens.Token$ID;

public final class TagToken
extends Token {
    private final TagTuple value;

    public Token$ID getTokenId() {
        return Token$ID.Error;
    }

    public String getArguments() {
        TagToken a;
        return new StringBuilder().insert(0, "value=[").append(a.value.getHandle()).append(", ").append(a.value.getSuffix()).append("]").toString();
    }

    public TagTuple getValue() {
        TagToken a;
        return a.value;
    }

    /*
     * WARNING - void declaration
     */
    public TagToken(TagTuple tagTuple, Mark mark, Mark mark2) {
        super((Mark)a2, (Mark)a);
        void a;
        void a2;
        TagToken a3;
        a3.value = tagTuple;
    }
}

