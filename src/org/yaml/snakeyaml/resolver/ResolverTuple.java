/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.resolver;

import java.util.regex.Pattern;
import org.yaml.snakeyaml.nodes.Tag;

public final class ResolverTuple {
    private final Tag tag;
    private final Pattern regexp;

    public String toString() {
        ResolverTuple a;
        return new StringBuilder().insert(0, "Tuple tag=").append(a.tag).append(" regexp=").append(a.regexp).toString();
    }

    public Pattern getRegexp() {
        ResolverTuple a;
        return a.regexp;
    }

    /*
     * WARNING - void declaration
     */
    public ResolverTuple(Tag tag, Pattern pattern) {
        void a;
        ResolverTuple a2;
        ResolverTuple resolverTuple = a2;
        resolverTuple.tag = a;
        resolverTuple.regexp = pattern;
    }

    public Tag getTag() {
        ResolverTuple a;
        return a.tag;
    }
}

