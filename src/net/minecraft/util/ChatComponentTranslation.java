/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterators
 *  com.google.common.collect.Lists
 */
package net.minecraft.util;

import com.google.common.collect.Iterators;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.util.ChatComponentStyle;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.ChatComponentTranslationFormatException;
import net.minecraft.util.ChatStyle;
import net.minecraft.util.IChatComponent;

public class ChatComponentTranslation
extends ChatComponentStyle {
    private final Object syncLock;
    private final String key;
    private final Object[] formatArgs;
    public List children;
    public static final Pattern stringVariablePattern;
    private long lastTranslationUpdateTimeInMilliseconds;

    @Override
    public boolean equals(Object a) {
        ChatComponentTranslation a2;
        if (a2 == a) {
            return true;
        }
        if (!(a instanceof ChatComponentTranslation)) {
            return false;
        }
        ChatComponentTranslation a3 = (ChatComponentTranslation)a;
        if (Arrays.equals(a2.formatArgs, a3.formatArgs) && a2.key.equals(a3.key) && super.equals(a)) {
            return true;
        }
        return false;
    }

    @Override
    public IChatComponent setChatStyle(ChatStyle a) {
        int n;
        ChatComponentTranslation a2;
        super.setChatStyle(a);
        Object object = a2.formatArgs;
        int n2 = ((Object[])object).length;
        int n3 = n = 0;
        while (n3 < n2) {
            Object a3 = object[n];
            if (a3 instanceof IChatComponent) {
                ((IChatComponent)a3).getChatStyle().setParentStyle(a2.getChatStyle());
            }
            n3 = ++n;
        }
        if (a2.lastTranslationUpdateTimeInMilliseconds > -1L) {
            Object object2 = object = a2.children.iterator();
            while (object2.hasNext()) {
                IChatComponent a4 = (IChatComponent)object.next();
                object2 = object;
                a4.getChatStyle().setParentStyle(a);
            }
        }
        return a2;
    }

    @Override
    public String getUnformattedTextForChat() {
        ChatComponentTranslation a;
        return new StringBuilder().insert(0, "TranslatableComponent{key='").append(a.key).append('\'').append(", args=").append(Arrays.toString(a.formatArgs)).append(", siblings=").append((Object)a.lastTranslationUpdateTimeInMilliseconds).append(", style=").append(a.getChatStyle()).append('}').toString();
    }

    @Override
    public String toString() {
        ChatComponentTranslation a;
        return a.key;
    }

    public Object[] getFormatArgs() {
        ChatComponentTranslation a;
        return a.formatArgs;
    }

    public String getKey() {
        Iterator iterator;
        ChatComponentTranslation a;
        ChatComponentTranslation chatComponentTranslation = a;
        chatComponentTranslation.<clinit>();
        StringBuilder a2 = new StringBuilder();
        Iterator iterator2 = iterator = chatComponentTranslation.children.iterator();
        while (iterator2.hasNext()) {
            IChatComponent a3 = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a2.append(a3.getUnformattedText());
        }
        return a2.toString();
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public ChatComponentTranslation createCopy() {
        int a;
        ChatComponentTranslation a2;
        Object[] a3 = new Object[a2.formatArgs.length];
        int n = a = 0;
        while (n < a2.formatArgs.length) {
            if (a2.formatArgs[a] instanceof IChatComponent) {
                int n2 = a;
                a3[n2] = ((IChatComponent)a2.formatArgs[n2]).createCopy();
            } else {
                int n3 = a;
                a3[n3] = a2.formatArgs[n3];
            }
            n = ++a;
        }
        ChatComponentTranslation a22 = new ChatComponentTranslation(a2.key, a3);
        a22.setChatStyle(a2.getChatStyle().getParent());
        Iterator iterator = a2.getSiblings().iterator();
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            void a4;
            IChatComponent iChatComponent = (IChatComponent)iterator.next();
            iterator2 = iterator;
            a22.appendSibling(a4.createCopy());
        }
        return a22;
    }

    private IChatComponent getFormatArgumentAsComponent(int a) {
        ChatComponentTranslation a2;
        if (a >= a2.formatArgs.length) {
            throw new ChatComponentTranslationFormatException(a2, a);
        }
        Object a3 = a2.formatArgs[a];
        if (a3 instanceof IChatComponent) {
            IChatComponent a4 = (IChatComponent)a3;
            return a4;
        }
        ChatComponentText a5 = new ChatComponentText(a3 == null ? "null" : a3.toString());
        a5.getChatStyle().setParentStyle(a2.getChatStyle());
        return a5;
    }

    @Override
    public int hashCode() {
        ChatComponentTranslation a;
        int a2 = super.hashCode();
        a2 = 31 * a2 + a.key.hashCode();
        a2 = 31 * a2 + Arrays.hashCode(a.formatArgs);
        return a2;
    }

    @Override
    public Iterator iterator() {
        ChatComponentTranslation a;
        ChatComponentTranslation chatComponentTranslation = a;
        chatComponentTranslation.<clinit>();
        return Iterators.concat((Iterator)ChatComponentTranslation.createDeepCopyIterator(chatComponentTranslation.children), (Iterator)ChatComponentTranslation.createDeepCopyIterator((Iterable)a.lastTranslationUpdateTimeInMilliseconds));
    }

    public static void ensureInitialized() {
        stringVariablePattern = Pattern.compile("%(?:(\\d+)\\$)?([A-Za-z%]|$)");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void initializeFromFormat(String a) {
        ChatComponentTranslation a2;
        boolean a3 = false;
        Matcher a4 = stringVariablePattern.matcher(a);
        int a5 = 0;
        int a6 = 0;
        try {
            Matcher matcher = a4;
            while (matcher.find(a6)) {
                String a7;
                int n;
                Object a8;
                Matcher matcher2 = a4;
                int a9 = matcher2.start();
                int a10 = matcher2.end();
                if (a9 > a6) {
                    a8 = new ChatComponentText(String.format(a.substring(a6, a9), new Object[0]));
                    ((ChatComponentStyle)a8).getChatStyle().setParentStyle(a2.getChatStyle());
                    a2.children.add(a8);
                }
                a8 = a4.group(2);
                String a11 = a.substring(a9, a10);
                if ("%".equals(a8) && "%%".equals(a11)) {
                    ChatComponentText chatComponentText = new ChatComponentText("%");
                    n = a10;
                    ((ChatComponentStyle)((Object)a7)).getChatStyle().setParentStyle(a2.getChatStyle());
                    a2.children.add(a7);
                } else {
                    int a12;
                    if (!"s".equals(a8)) {
                        throw new ChatComponentTranslationFormatException(a2, "Unsupported format: '" + a11 + "'");
                    }
                    a7 = a4.group(1);
                    int n2 = a7 != null ? Integer.parseInt(a7) - 1 : (a12 = a5++);
                    if (a12 < a2.formatArgs.length) {
                        a2.children.add(a2.getFormatArgumentAsComponent(a12));
                    }
                    n = a10;
                }
                a6 = n;
                matcher = a4;
            }
            if (a6 >= a.length()) return;
            ChatComponentText a13 = new ChatComponentText(String.format(a.substring(a6), new Object[0]));
            ChatComponentTranslation chatComponentTranslation = a2;
            a13.getChatStyle().setParentStyle(chatComponentTranslation.getChatStyle());
            chatComponentTranslation.children.add(a13);
            return;
        }
        catch (IllegalFormatException a14) {
            throw new ChatComponentTranslationFormatException(a2, (Throwable)a14);
        }
    }

    /*
     * Exception decompiling
     */
    static {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Invisible function parameters on a non-constructor (or reads of uninitialised local variables).
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.assignSSAIdentifiers(Op02WithProcessedDataAndRefs.java:1631)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.discoverStorageLiveness(Op02WithProcessedDataAndRefs.java:1871)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:461)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public ChatComponentTranslation(String a, Object ... a2) {
        int n;
        ChatComponentTranslation a3;
        ChatComponentTranslation chatComponentTranslation = a3;
        ChatComponentTranslation chatComponentTranslation2 = a3;
        chatComponentTranslation2.syncLock = new Object();
        chatComponentTranslation.lastTranslationUpdateTimeInMilliseconds = -1L;
        chatComponentTranslation.children = Lists.newArrayList();
        chatComponentTranslation.key = a;
        a3.formatArgs = a2;
        Object[] objectArray = a2;
        int n2 = objectArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            Object a4 = objectArray[n];
            if (a4 instanceof IChatComponent) {
                ((IChatComponent)a4).getChatStyle().setParentStyle(a3.getChatStyle());
            }
            n3 = ++n;
        }
    }
}

