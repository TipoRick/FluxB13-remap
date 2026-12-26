/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import com.darkmagician6.eventapi.EventTarget;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.util.EnumChatFormatting;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.event.ChatSendEvent;
import today.flux.module.Command;
import today.flux.module.implement.Command.AddAltCmd;
import today.flux.module.implement.Command.BindCmd;
import today.flux.module.implement.Command.DelCommand;
import today.flux.module.implement.Command.EnchantCmd;
import today.flux.module.implement.Command.HClipCmd;
import today.flux.module.implement.Command.HelpCmd;
import today.flux.module.implement.Command.Hide;
import today.flux.module.implement.Command.NamePCmd;
import today.flux.module.implement.Command.PDCmd;
import today.flux.module.implement.Command.PresetCmd;
import today.flux.module.implement.Command.ResetGuiCmd;
import today.flux.module.implement.Command.Say;
import today.flux.module.implement.Command.SoundFixCmd;
import today.flux.module.implement.Command.ToggleCmd;
import today.flux.module.implement.Command.VClipCmd;
import today.flux.module.value.Value;
import today.flux.utility.ChatUtils;

public class Class882 {
    public static final String text = ".";
    private final List list;

    private void method328(List a) {
        Iterator iterator;
        ChatUtils.method1044((Object)((Object)EnumChatFormatting.DARK_GREEN) + "Current Settings: ");
        Iterator iterator2 = iterator = a.iterator();
        while (iterator2.hasNext()) {
            Value a2 = (Value)iterator.next();
            String a3 = a2.getLabel().replace(" ", "-");
            ChatUtils.method1044(new StringBuilder().insert(0, a3).append((Object)EnumChatFormatting.GOLD).append(" : ").append((Object)EnumChatFormatting.BLUE).append(a2.getValue()).toString());
            iterator2 = iterator;
        }
    }

    private static boolean method329(String a, Value a2) {
        return a2.getLabel().equalsIgnoreCase(a);
    }

    private static boolean method330(String a) {
        if (a != null && !a.equals("") && !a.equals(" ")) {
            return true;
        }
        return false;
    }

    private static boolean method331(String a, Value a2) {
        return a2.getLabel().equalsIgnoreCase(a);
    }

    public Command method332(String a) {
        try {
            Class882 a2;
            return (Command)a2.list.stream().filter(arg_0 -> Class882.method336(a, arg_0)).collect(Collectors.toList()).get(0);
        }
        catch (Exception a3) {
            return null;
        }
    }

    /*
     * Exception decompiling
     */
    @EventTarget
    public void onEvent1275(ChatSendEvent a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[CATCHBLOCK], 1[TRYBLOCK]], but top level block is 3[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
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

    public Class882() {
        Class882 a;
        Class882 class882 = a;
        class882.list = new ArrayList();
        a.list.add(new BindCmd());
        a.list.add(new DelCommand());
        a.list.add(new HelpCmd());
        a.list.add(new PDCmd());
        a.list.add(new AddAltCmd());
        a.list.add(new ToggleCmd());
        a.list.add(new VClipCmd());
        a.list.add(new EnchantCmd());
        a.list.add(new HClipCmd());
        a.list.add(new SoundFixCmd());
        a.list.add(new NamePCmd());
        a.list.add(new Say());
        a.list.add(new ResetGuiCmd());
        a.list.add(new Hide());
        a.list.add(new PresetCmd());
        class882.list.sort(Comparator.comparing(Command::getText));
        SafeRepresenter$RepresentEnum.method240(a);
    }

    private static boolean method334(String a, String a2) {
        return a2.equalsIgnoreCase(a);
    }

    private static String[] method335(int a) {
        return new String[a];
    }

    private static boolean method336(String a, Command a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    public List getList() {
        Class882 a;
        return a.list;
    }
}

