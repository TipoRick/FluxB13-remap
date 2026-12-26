/*
 * Decompiled with CFR 0.152.
 */
package org.yaml.snakeyaml.emitter;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import today.flux.Flux;
import today.flux.misc.Class1576;
import today.flux.misc.Class1658;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.module.value.ModeValue;
import today.flux.module.value.Value;

public class Emitter$ExpectBlockMappingValue {
    private static List list = new ArrayList();

    public static void method1410(Class1576 a) {
        if (a.getList().size() > 0) {
            Flux.fluxClient.getClass2798().getList().stream().filter(Module::isEnabled).forEach(Module::disable);
            a.getList().forEach(Emitter$ExpectBlockMappingValue::method1424);
        }
        if (a.getList3().size() > 0) {
            a.getList3().forEach(Emitter$ExpectBlockMappingValue::method1415);
        }
        if (a.getMap().size() > 0) {
            Flux.fluxClient.getClass2798().getList().forEach(Emitter$ExpectBlockMappingValue::method1413);
            a.getMap().forEach(Emitter$ExpectBlockMappingValue::method1422);
        }
        if (a.getList2().size() > 0) {
            for (String string : a.getList2()) {
                String a2 = string.split(":")[0];
                String a3 = string.split(":")[1];
                String a4 = string.split(":")[2];
                Value a5 = Class1658.method1593(a2, a3);
                if (a5 == null) continue;
                if (a5 instanceof FloatValue) {
                    ((FloatValue)a5).setValue(Float.parseFloat(a4));
                }
                if (a5 instanceof BooleanValue) {
                    a5.setValue(Boolean.parseBoolean(a4));
                }
                if (!(a5 instanceof ModeValue)) continue;
                ((ModeValue)a5).setValue(a4);
            }
        }
    }

    public Emitter$ExpectBlockMappingValue() {
        Emitter$ExpectBlockMappingValue a;
    }

    public static boolean method1411(String a) {
        if (list.stream().filter(arg_0 -> Emitter$ExpectBlockMappingValue.method1417(a, arg_0)).count() <= 0L) {
            return false;
        }
        Emitter$ExpectBlockMappingValue.method1410(list.stream().filter(arg_0 -> Emitter$ExpectBlockMappingValue.method1423(a, arg_0)).findFirst().get());
        return true;
    }

    private static String method1412(Value a) {
        return new StringBuilder().insert(0, a.getModuleName()).append(":").append(a.getLabel()).append(":").append(a.getValue()).toString();
    }

    private static void method1413(Module a) {
        a.setKey(0);
    }

    private static boolean method1414(String a, Class1576 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    private static void method1415(String a) {
        if (Flux.fluxClient.getClass2798().method3176(a) != null) {
            Flux.fluxClient.getClass2798().method3176(a).disable();
        }
    }

    public static List method1416() {
        return list;
    }

    private static boolean method1417(String a, Class1576 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    private static boolean method1418(String a, Class1576 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    public static boolean method1419(String a) {
        if (Emitter$ExpectBlockMappingValue.method1421(a) == null) {
            return false;
        }
        list.remove(Emitter$ExpectBlockMappingValue.method1421(a));
        Flux.fluxClient.getAltStorage().method2767(a);
        return true;
    }

    public static void method1420(String a, boolean a2, boolean a3, boolean a4) {
        Class1576 a5 = new Class1576(a.replace("#", ""));
        if (a2) {
            a5.getList().addAll(Flux.fluxClient.getClass2798().getList().stream().filter(Module::isEnabled).map(Module::getName).collect(Collectors.toList()));
        }
        if (a3) {
            a5.getMap().putAll(Flux.fluxClient.getClass2798().getList().stream().collect(Collectors.toMap(Module::getName, Module::getKey)));
        }
        if (a4) {
            a5.getList2().addAll(Class1658.list.stream().map(Emitter$ExpectBlockMappingValue::method1412).collect(Collectors.toList()));
        }
        list.add(a5);
    }

    public static Class1576 method1421(String a) {
        if (list.stream().noneMatch(arg_0 -> Emitter$ExpectBlockMappingValue.method1414(a, arg_0))) {
            return null;
        }
        return list.stream().filter(arg_0 -> Emitter$ExpectBlockMappingValue.method1418(a, arg_0)).findFirst().get();
    }

    private static void method1422(String a, Integer a2) {
        if (Flux.fluxClient.getClass2798().method3176(a) != null) {
            Flux.fluxClient.getClass2798().method3176(a).setKey(a2);
        }
    }

    private static boolean method1423(String a, Class1576 a2) {
        return a2.getText().equalsIgnoreCase(a);
    }

    private static void method1424(String a) {
        if (Flux.fluxClient.getClass2798().method3176(a) != null) {
            Flux.fluxClient.getClass2798().method3176(a).enable();
        }
    }
}

