/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.commons.lang3.EnumUtils
 *  org.lwjgl.input.Keyboard
 */
package today.flux.gui.altMgr;

import com.darkmagician6.eventapi.EventTarget;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import net.minecraft.client.resources.data.LanguageMetadataSection;
import org.apache.commons.lang3.EnumUtils;
import org.lwjgl.input.Keyboard;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.Flux;
import today.flux.event.Event365;
import today.flux.gui.Class1235;
import today.flux.gui.altMgr.AltManagerScreen;
import today.flux.misc.Class1214;
import today.flux.misc.Class1528;
import today.flux.misc.Class1576;
import today.flux.misc.Class1658;
import today.flux.misc.Class3076;
import today.flux.misc.Class483;
import today.flux.misc.Class840;
import today.flux.misc.Class969;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.module.value.ModeValue;
import today.flux.module.value.Value;
import today.flux.utility.ChatUtils;
import today.flux.utility.Wrapper;

public class AltStorage {
    private Class1528 class1528;
    private static final String text = "Flux";
    private boolean flag;

    /*
     * WARNING - void declaration
     */
    public void method2759() {
        BufferedWriter a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/alt.txt");
            a = new BufferedWriter(a2);
            Iterator iterator2 = iterator = AltManagerScreen.list.iterator();
            while (iterator2.hasNext()) {
                void a3;
                Class483 class483 = (Class483)iterator.next();
                iterator2 = iterator;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(String.valueOf(a3.getText3() + ":" + a3.method2133() + ":" + a3.getText() + ":" + a3.isFlag3()));
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    public void method2760(String a) {
        BufferedWriter a2;
        try {
            FileWriter a3 = new FileWriter(new StringBuilder().insert(0, "Flux/preset-").append(a.toLowerCase()).append(".txt").toString());
            a2 = new BufferedWriter(a3);
            for (Module a4 : Flux.fluxClient.getClass2798().getList()) {
                if (!a4.isEnabled()) continue;
                BufferedWriter bufferedWriter = a2;
                bufferedWriter.write(a4.getName());
                bufferedWriter.newLine();
            }
        }
        catch (Exception a3) {
            return;
        }
        a2.close();
    }

    private static boolean method2761(String a, Class3076 a2) {
        return a2.text.equals(a);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2762() {
        try {
            Iterator iterator = Emitter$ExpectBlockMappingValue.method1416().iterator();
            block4: while (true) {
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    String a;
                    Class1576 a2 = (Class1576)iterator.next();
                    if (a2.getText().startsWith("#")) {
                        iterator2 = iterator;
                        continue;
                    }
                    FileWriter a3 = new FileWriter(new StringBuilder().insert(0, "Flux/prs-").append(a2.getText()).append(".txt").toString());
                    BufferedWriter a4 = new BufferedWriter(a3);
                    Iterator<Object> iterator3 = a2.getList().iterator();
                    Iterator<Object> iterator4 = iterator3;
                    while (iterator4.hasNext()) {
                        String string = (String)iterator3.next();
                        iterator4 = iterator3;
                        BufferedWriter bufferedWriter = a4;
                        bufferedWriter.write("m#" + a);
                        bufferedWriter.newLine();
                    }
                    iterator3 = a2.getMap().keySet().iterator();
                    Iterator<Object> iterator5 = iterator3;
                    while (iterator5.hasNext()) {
                        void a5;
                        a = (String)iterator3.next();
                        Integer n = (Integer)a2.getMap().get(a);
                        iterator5 = iterator3;
                        BufferedWriter bufferedWriter = a4;
                        bufferedWriter.write("b#" + a + ":" + a5);
                        bufferedWriter.newLine();
                    }
                    iterator3 = a2.getList2().iterator();
                    Iterator<Object> iterator6 = iterator3;
                    while (iterator6.hasNext()) {
                        a = (String)iterator3.next();
                        iterator6 = iterator3;
                        BufferedWriter bufferedWriter = a4;
                        bufferedWriter.write("s#" + a);
                        bufferedWriter.newLine();
                    }
                    a4.close();
                    continue block4;
                }
                return;
            }
        }
        catch (Exception a) {
            a.printStackTrace();
        }
    }

    public AltStorage() {
        AltStorage altStorage;
        AltStorage a;
        AltStorage altStorage2 = a;
        altStorage2.class1528 = new Class1528();
        try {
            AltStorage altStorage3 = a;
            AltStorage altStorage4 = a;
            AltStorage altStorage5 = a;
            AltStorage altStorage6 = a;
            AltStorage altStorage7 = a;
            AltStorage altStorage8 = a;
            AltStorage altStorage9 = a;
            AltStorage altStorage10 = a;
            altStorage10.method2766("Flux");
            altStorage10.method2764("/enabled.txt");
            altStorage9.method2764("/friends.txt");
            altStorage9.method2764("/conf_default.txt");
            altStorage8.method2764("/conf_global.txt");
            altStorage8.method2764("/gui.txt");
            altStorage7.method2764("/hidden.txt");
            altStorage7.method2764("/alt.txt");
            altStorage6.method2764("/generator.txt");
            altStorage5.method2764("/bind.txt");
            altStorage6.method2783();
            altStorage5.method2775();
            altStorage5.method2780();
            altStorage5.method2782();
            altStorage4.method2776();
            altStorage3.method2770(null);
            altStorage4.method2785();
            altStorage3.method2787();
            altStorage3.method2772();
            altStorage3.method2778();
            altStorage = a;
        }
        catch (IOException a2) {
            System.out.println("Error loading from file Flux");
            altStorage = a;
        }
        SafeRepresenter$RepresentEnum.method240(altStorage);
    }

    /*
     * WARNING - void declaration
     */
    public void method2763() {
        BufferedWriter a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/bind.txt");
            a = new BufferedWriter(a2);
            Iterator iterator2 = iterator = Flux.fluxClient.getClass2798().getList().iterator();
            while (iterator2.hasNext()) {
                void a3;
                Module module = (Module)iterator.next();
                iterator2 = iterator;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(String.valueOf(a3.getName()) + ":" + Keyboard.getKeyName((int)a3.getKey()));
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    private void method2764(String a) throws IOException {
        File a2 = new File(new StringBuilder().insert(0, "Flux").append(a).toString());
        System.out.println(a2.getAbsolutePath());
        if (!a2.exists()) {
            a2.createNewFile();
        }
    }

    private void method2765() {
        if (Wrapper.mc.theWorld != null) {
            AltStorage a;
            a.method2781(Flux.useGlobalSettings.getValue() != false ? null : Class1214.method518());
            AltStorage altStorage = a;
            altStorage.method2762();
            altStorage.method2790();
            altStorage.method2774();
            altStorage.method2788();
            altStorage.method2786();
            altStorage.method2763();
        }
    }

    private void method2766(String a) throws IOException {
        File a2 = new File(a);
        if (!a2.exists()) {
            a2.mkdirs();
        }
    }

    public void method2767(String a) {
        try {
            File a2 = new File(new StringBuilder().insert(0, "Flux/prs-").append(a).append(".txt").toString());
            if (a2.exists()) {
                a2.delete();
                return;
            }
        }
        catch (Exception a3) {
            a3.printStackTrace();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void method2768() {
        void a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/generator.txt");
            BufferedWriter bufferedWriter = new BufferedWriter(a2);
            void v0 = a;
            v0.write("mode#" + (Object)((Object)Class1235.class840));
            v0.newLine();
            Iterator iterator2 = iterator = Class1235.map.keySet().iterator();
            while (iterator2.hasNext()) {
                void a3;
                Class840 class840 = (Class840)((Object)iterator.next());
                a.write(String.valueOf(a3 + "#" + ((String[])Class1235.map.get(a3))[0] + ":" + ((String[])Class1235.map.get(a3))[1]));
                iterator2 = iterator;
                a.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    @EventTarget
    public void method2769(LanguageMetadataSection a) {
        AltStorage a2;
        a2.method2770(Flux.useGlobalSettings.getValue() != false ? null : Class1214.method518());
        a2.method2781(Flux.useGlobalSettings.getValue() != false ? null : Class1214.method518());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method2770(String a) {
        BufferedReader a2;
        try {
            String a3;
            String a4;
            if (a != null) {
                a = a.replace(".", "-");
            }
            if (!new File(a4 = new StringBuilder().insert(0, "Flux/conf_").append(a == null ? "default" : a).append(".txt").toString()).exists()) {
                if (new File(a4).createNewFile()) {
                    ChatUtils.method1048(new StringBuilder().insert(0, "Generated config file [").append(a4).append("]").toString());
                } else {
                    ChatUtils.method1048(new StringBuilder().insert(0, "Failed to generate config file! [").append(a4).append("]").toString());
                }
                a4 = "Flux/conf_default.txt";
            }
            ChatUtils.method1048(new StringBuilder().insert(0, "Loaded config [").append(a4).append("]").toString());
            FileReader a5 = new FileReader(a4);
            a2 = new BufferedReader(a5);
            block5: while ((a3 = a2.readLine()) != null) {
                String a6;
                String string = a3;
                void v0 = a6;
                a6 = v0.substring(0, v0.indexOf(":"));
                Iterator iterator = Class1658.list.iterator();
                block6: while (true) {
                    Iterator iterator2 = iterator;
                    while (iterator2.hasNext()) {
                        Value a7 = (Value)iterator.next();
                        String a8 = new StringBuilder().insert(0, String.valueOf(a7.getModuleName())).append("-").append(a7.getLabel()).toString();
                        if (a7.getModuleName().equals("Misc")) {
                            iterator2 = iterator;
                            continue;
                        }
                        if (!a6.equalsIgnoreCase(a8)) continue block6;
                        if (a7 instanceof BooleanValue) {
                            String string2 = a3;
                            a7.setValue(Boolean.parseBoolean(string2.substring(string2.lastIndexOf(":") + 1)));
                        }
                        if (a7 instanceof FloatValue) {
                            String string3 = a3;
                            ((FloatValue)a7).setValue(Float.parseFloat(string3.substring(string3.lastIndexOf(":") + 1)));
                        }
                        if (!(a7 instanceof ModeValue)) {
                            iterator2 = iterator;
                            continue;
                        }
                        String string4 = a3;
                        if (!Arrays.asList(((ModeValue)a7).getOptions()).contains(string4.substring(string4.lastIndexOf(":") + 1))) continue block6;
                        String string5 = a3;
                        ((ModeValue)a7).setValue(string5.substring(string5.lastIndexOf(":") + 1));
                        continue block6;
                    }
                    continue block5;
                    break;
                }
            }
        }
        catch (Exception a9) {
            a9.printStackTrace();
            return;
        }
        a2.close();
    }

    @EventTarget
    public void onEvent365(Event365 a) {
        AltStorage altStorage;
        AltStorage a2;
        if (!a2.flag && Flux.useGlobalSettings.getValue().booleanValue()) {
            AltStorage altStorage2 = a2;
            altStorage = altStorage2;
            AltStorage altStorage3 = a2;
            altStorage3.method2770(null);
            altStorage2.method2781(null);
            altStorage3.method2790();
        } else {
            if (a2.flag && !Flux.useGlobalSettings.getValue().booleanValue()) {
                AltStorage altStorage4 = a2;
                altStorage4.method2770(Class1214.method518());
                altStorage4.method2781(Class1214.method518());
                altStorage4.method2790();
            }
            altStorage = a2;
        }
        altStorage.flag = Flux.useGlobalSettings.getValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2772() {
        try {
            FileReader a = new FileReader("Flux/hidden.txt");
            BufferedReader a2 = new BufferedReader(a);
            block4: while (true) {
                String a3;
                BufferedReader bufferedReader = a2;
                while ((a3 = bufferedReader.readLine()) != null) {
                    Module a4 = Flux.fluxClient.getClass2798().method3176(a3);
                    if (a4 == null) {
                        bufferedReader = a2;
                        continue;
                    }
                    if (Class969.method2290().contains(a4.getClass())) continue block4;
                    Class969.method2290().add(a4.getClass());
                    continue block4;
                }
                break;
            }
            a2.close();
            return;
        }
        catch (Exception a3) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public boolean method2773(String a) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    /*
     * WARNING - void declaration
     */
    public void method2774() {
        BufferedWriter a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/hidden.txt");
            a = new BufferedWriter(a2);
            Iterator iterator2 = iterator = Class969.method2290().iterator();
            while (iterator2.hasNext()) {
                void a3;
                Class a4 = (Class)iterator.next();
                Module module = Flux.fluxClient.getClass2798().method3179(a4);
                iterator2 = iterator;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(a3.getName());
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    public void method2775() {
        BufferedReader a;
        try {
            String a2 = null;
            FileReader a3 = new FileReader("Flux/friends.txt");
            BufferedReader bufferedReader = a = new BufferedReader(a3);
            while ((a2 = bufferedReader.readLine()) != null) {
                Flux.fluxClient.getClass1452().method1090(a2);
                bufferedReader = a;
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method2776() {
        try {
            String a = "Flux/conf_global.txt";
            ChatUtils.method1048(new StringBuilder().insert(0, "Loaded global config [").append(a).append("]").toString());
            FileReader a2 = new FileReader(a);
            BufferedReader a3 = new BufferedReader(a2);
            block5: while (true) {
                String a4;
                String a5;
                if ((a5 = a3.readLine()) == null) {
                    a3.close();
                    return;
                }
                String string = a5;
                void v0 = a4;
                a4 = v0.substring(0, v0.indexOf(":"));
                Iterator iterator = Class1658.list.iterator();
                block6: while (true) {
                    Value a6;
                    Iterator iterator2 = iterator;
                    while (true) {
                        if (!iterator2.hasNext()) continue block5;
                        a6 = (Value)iterator.next();
                        String a7 = new StringBuilder().insert(0, String.valueOf(a6.getModuleName())).append("-").append(a6.getLabel()).toString();
                        if (!a6.getModuleName().equals("Global")) {
                            iterator2 = iterator;
                            continue;
                        }
                        if (!a4.equalsIgnoreCase(a7)) continue block6;
                        if (a6 instanceof BooleanValue) {
                            String string2 = a5;
                            a6.setValue(Boolean.parseBoolean(string2.substring(string2.lastIndexOf(":") + 1)));
                        }
                        if (a6 instanceof FloatValue) {
                            String string3 = a5;
                            ((FloatValue)a6).setValue(Float.parseFloat(string3.substring(string3.lastIndexOf(":") + 1)));
                        }
                        if (a6 instanceof ModeValue) break;
                        iterator2 = iterator;
                    }
                    String string4 = a5;
                    if (!Arrays.asList(((ModeValue)a6).getOptions()).contains(string4.substring(string4.lastIndexOf(":") + 1))) continue;
                    String string5 = a5;
                    ((ModeValue)a6).setValue(string5.substring(string5.lastIndexOf(":") + 1));
                }
                break;
            }
        }
        catch (Exception a) {
            a.printStackTrace();
            return;
        }
    }

    private static boolean method2777(String a, Class3076 a2) {
        return a2.text.equals(a);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2778() {
        try {
            FileReader a = new FileReader("Flux/gui.txt");
            BufferedReader a2 = new BufferedReader(a);
            block4: while (true) {
                String a3;
                BufferedReader bufferedReader = a2;
                while ((a3 = bufferedReader.readLine()) != null) {
                    void a4;
                    if (!a3.contains("#")) continue block4;
                    if (!a3.contains(":")) {
                        bufferedReader = a2;
                        continue;
                    }
                    String string = a3;
                    String a5 = string.split("#")[0];
                    int a6 = Integer.parseInt(string.split("#")[1].split(":")[0]);
                    int a7 = Integer.parseInt(string.split("#")[1].split(":")[1]);
                    if (!Flux.fluxClient.getClass359().list.stream().anyMatch(arg_0 -> AltStorage.method2761(a5, arg_0))) continue block4;
                    Class3076 class3076 = Flux.fluxClient.getClass359().list.stream().filter(arg_0 -> AltStorage.method2777(a5, arg_0)).findFirst().get();
                    a4.intValue = a6;
                    a4.intValue4 = a7;
                    a4.method3271();
                    continue block4;
                }
                break;
            }
            a2.close();
            return;
        }
        catch (Exception a3) {
            return;
        }
    }

    private static boolean method2779(File a, String a2) {
        if (a2.startsWith("prs-") && a2.endsWith(".txt")) {
            return true;
        }
        return false;
    }

    public void method2780() {
        BufferedReader a;
        try {
            String a2 = null;
            FileReader a3 = new FileReader("Flux/bind.txt");
            a = new BufferedReader(a3);
            while ((a2 = a.readLine()) != null) {
                for (Module a4 : Flux.fluxClient.getClass2798().getList()) {
                    String string = a2;
                    if (!a4.getName().equalsIgnoreCase(string.substring(0, string.indexOf(":")))) continue;
                    String string2 = a2;
                    a4.setKey(Keyboard.getKeyIndex((String)string2.substring(string2.lastIndexOf(":") + 1).toUpperCase()));
                }
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2781(String a) {
        try {
            Iterator iterator;
            String a2;
            if (a != null) {
                a = a.replace(".", "-");
            }
            if (!new File(a2 = new StringBuilder().insert(0, "Flux/conf_").append(a == null ? "default" : a).append(".txt").toString()).exists()) {
                AltStorage a3;
                a3.method2764(a2);
            }
            FileWriter a4 = new FileWriter(a2);
            BufferedWriter a5 = new BufferedWriter(a4);
            Iterator iterator2 = iterator = Class1658.list.iterator();
            while (iterator2.hasNext()) {
                Value a6 = (Value)iterator.next();
                if (a6.getModuleName().equals("Global")) {
                    iterator2 = iterator;
                    continue;
                }
                BufferedWriter bufferedWriter = a5;
                bufferedWriter.write(new StringBuilder().insert(0, String.valueOf(a6.getModuleName())).append("-").append(a6.getLabel()).append(":").append(a6.getValue()).toString());
                bufferedWriter.newLine();
                iterator2 = iterator;
            }
            a5.close();
            return;
        }
        catch (Exception a7) {
            a7.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2782() {
        try {
            FileReader a = new FileReader("Flux/alt.txt");
            BufferedReader a2 = new BufferedReader(a);
            block4: while (true) {
                String a3;
                BufferedReader bufferedReader = a2;
                while ((a3 = bufferedReader.readLine()) != null) {
                    if (!a3.contains("@")) continue block4;
                    if (a3.split(":")[0].length() < 4) {
                        bufferedReader = a2;
                        continue;
                    }
                    String a4 = a3.split(":")[2];
                    if (a4.equals("null")) {
                        a4 = null;
                    }
                    AltManagerScreen.list.add(new Class483(a3.split(":")[0], a3.split(":")[1], a4, a3.split(":")[3].equals("true")));
                    bufferedReader = a2;
                }
                break;
            }
            AltManagerScreen.method278();
            a2.close();
            System.out.println("Loaded Alts.");
            return;
        }
        catch (Exception a) {
            a.printStackTrace();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public void method2783() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    @EventTarget
    public void onEvent3652(Event365 a) {
        AltStorage a2;
        if (!a2.class1528.method1328(15000.0)) {
            return;
        }
        a2.class1528.method1330();
        new Thread(a2::method2765).start();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2785() {
        block10: {
            try {
                a = null;
                a = new FileReader("Flux/generator.txt");
                a = new BufferedReader(a);
lbl5:
                // 3 sources

                while (true) {
                    v0 = a;
lbl7:
                    // 5 sources

                    while ((a = v0.readLine()) != null) {
                        try {
                            if (a.startsWith("mode#")) {
                                Class1235.class840 = Class840.method2263(a.split("#")[1]);
                                v0 = a;
                            }
                            ** GOTO lbl-1000
                        }
                        catch (Exception a) {
                            v0 = a;
                            a.printStackTrace();
                        }
                    }
                    break block10;
                    break;
                }
            }
            catch (Exception a) {
                a.printStackTrace();
                return;
            }
lbl-1000:
            // 1 sources

            {
                if (!a.contains("#")) ** GOTO lbl5
                if (a.split(":")[0].length() >= 2) ** break;
                ** continue;
            }
            {
                block11: {
                    if (EnumUtils.isValidEnum(Class840.class, (String)a.split("#")[0])) break block11;
                    v0 = a;
                    ** GOTO lbl7
                }
                v1 = a;
                a = Class840.method2263(v1.split("#")[0]);
                a = v1.split("#")[1].split(":")[0];
                a = v1.split("#")[1].split(":")[1];
                v2 = new String[2];
                v2[0] = a;
                v2[1] = a;
                Class1235.map.put(a, v2);
                v0 = a;
                ** GOTO lbl7
            }
        }
        AltManagerScreen.method278();
        a.close();
        System.out.println("Loaded generator(s) Information.");
    }

    /*
     * WARNING - void declaration
     */
    public void method2786() {
        BufferedWriter a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/gui.txt");
            a = new BufferedWriter(a2);
            Iterator iterator2 = iterator = Flux.fluxClient.getClass359().list.iterator();
            while (iterator2.hasNext()) {
                void a3;
                Class3076 class3076 = (Class3076)iterator.next();
                iterator2 = iterator;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(a3.text + "#" + a3.intValue + ":" + a3.intValue4);
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void method2787() {
        try {
            File a = new File("Flux");
            if (a.listFiles() == null) {
                return;
            }
            FilenameFilter a2 = AltStorage::method2779;
            File[] fileArray = a.listFiles(a2);
            int n = fileArray.length;
            for (int i = 0; i < n; ++i) {
                File a3 = fileArray[i];
                FileReader a4 = new FileReader(a3);
                BufferedReader a5 = new BufferedReader(a4);
                Class1576 a6 = new Class1576(a3.getName().replace("prs-", "").replace(".txt", ""));
                System.out.println(new StringBuilder().insert(0, "Loading Preset : ").append(a6.getText()).toString());
                block5: while (true) {
                    String a7;
                    BufferedReader bufferedReader = a5;
                    while ((a7 = bufferedReader.readLine()) != null) {
                        if (!a7.contains("#")) {
                            bufferedReader = a5;
                            continue;
                        }
                        String string = a7;
                        String a8 = string.split("#")[0];
                        String string2 = a7;
                        a7 = string.replace(a8 + "#", "");
                        if (a8.equals("m")) {
                            a6.getList().add(a7);
                            System.out.println(new StringBuilder().insert(0, "Activated Module: ").append(a7).toString());
                        }
                        if (a8.equals("l")) {
                            a6.getList3().add(a7);
                            System.out.println(new StringBuilder().insert(0, "Banned Module: ").append(a7).toString());
                        }
                        if (a8.equals("b")) {
                            a6.getMap().put(a7.split(":")[0], Integer.parseInt(a7.split(":")[1]));
                            System.out.println(new StringBuilder().insert(0, "Bind: ").append(a7).toString());
                        }
                        if (!a8.equals("s")) continue block5;
                        a6.getList2().add(a7);
                        System.out.println(new StringBuilder().insert(0, "Setting: ").append(a7).toString());
                        continue block5;
                    }
                    break;
                }
                a5.close();
                Emitter$ExpectBlockMappingValue.method1416().add(a6);
            }
            return;
        }
        catch (Exception a) {
            a.printStackTrace();
        }
    }

    /*
     * WARNING - void declaration
     */
    public void method2788() {
        BufferedWriter a;
        try {
            Iterator iterator;
            FileWriter a2 = new FileWriter("Flux/friends.txt");
            a = new BufferedWriter(a2);
            Iterator iterator2 = iterator = Flux.fluxClient.getClass1452().getList().iterator();
            while (iterator2.hasNext()) {
                void a3;
                String string = (String)iterator.next();
                iterator2 = iterator;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(String.valueOf(a3));
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    public void method2789() {
        BufferedWriter a;
        try {
            FileWriter a2 = new FileWriter("Flux/enabled.txt");
            a = new BufferedWriter(a2);
            for (Module a3 : Flux.fluxClient.getClass2798().getList()) {
                if (!a3.isEnabled()) continue;
                BufferedWriter bufferedWriter = a;
                bufferedWriter.write(a3.getName());
                bufferedWriter.newLine();
            }
        }
        catch (Exception a2) {
            return;
        }
        a.close();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void method2790() {
        try {
            Iterator iterator;
            String a = "Flux/conf_global.txt";
            if (!new File("Flux/conf_global.txt").exists()) {
                AltStorage a2;
                a2.method2764("Flux/conf_global.txt");
            }
            FileWriter a3 = new FileWriter("Flux/conf_global.txt");
            BufferedWriter a4 = new BufferedWriter(a3);
            Iterator iterator2 = iterator = Class1658.list.iterator();
            while (iterator2.hasNext()) {
                Value a5 = (Value)iterator.next();
                if (!a5.getModuleName().equals("Global")) {
                    iterator2 = iterator;
                    continue;
                }
                BufferedWriter bufferedWriter = a4;
                bufferedWriter.write(new StringBuilder().insert(0, String.valueOf(a5.getModuleName())).append("-").append(a5.getLabel()).append(":").append(a5.getValue()).toString());
                bufferedWriter.newLine();
                iterator2 = iterator;
            }
            a4.close();
            return;
        }
        catch (Exception a) {
            a.printStackTrace();
            return;
        }
    }
}

