/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.lwjgl.input.Mouse
 *  org.lwjgl.opengl.Display
 */
package today.flux.gui;

import java.awt.Color;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import java.util.function.IntFunction;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.input.Mouse;
import org.lwjgl.opengl.Display;
import today.flux.Flux;
import today.flux.gui.clickgui.classic.component.Box;
import today.flux.gui.clickgui.classic.component.Checkbox;
import today.flux.gui.clickgui.classic.component.ComboBox;
import today.flux.gui.clickgui.classic.component.Component;
import today.flux.gui.clickgui.classic.component.Label;
import today.flux.gui.clickgui.classic.component.PresetList;
import today.flux.gui.clickgui.classic.component.Spacer;
import today.flux.misc.Class1582;
import today.flux.misc.Class1658;
import today.flux.misc.Class1763;
import today.flux.misc.Class2807;
import today.flux.misc.Class3076;
import today.flux.module.Category;
import today.flux.module.Module;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.FloatValue;
import today.flux.module.value.ModeValue;
import today.flux.module.value.Value;
import today.flux.utility.GLUtils;

public class Class359
extends GuiScreen {
    public static int intValue;
    public static int intValue2;
    public static int intValue3;
    private int intValue4;
    public List list;
    public static int intValue5;
    public static int intValue6;
    public static int intValue7;
    private int intValue8;
    public static int intValue9;
    public static int intValue10;
    public static int intValue11;
    public static int intValue12;

    public void method173() {
        Class359 a;
        a.intValue4 = (int)Class1582.method1487(Mouse.getX(), 0.0f, Display.getWidth(), 0.0f, GLUtils.method3122());
        a.intValue8 = (int)Class1582.method1487(Display.getHeight() - Mouse.getY(), 0.0f, Display.getHeight(), 0.0f, GLUtils.method3100());
        a.list.forEach(a::method178);
        a.list.forEach(a::method189);
    }

    private void method174(Class3076 a) {
        Class359 a2;
        Class359 class359 = a2;
        a.method3274(class359.intValue4, class359.intValue8, Mouse.isButtonDown((int)0));
    }

    /*
     * WARNING - void declaration
     */
    public void method175() {
        Iterator iterator;
        Class359 a;
        int a2 = ((Class3076[])a.list.stream().sorted(Comparator.comparing((Function<Class3076, Integer>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, getIntValue2(), (Ltoday/flux/misc/Class3076;)Ljava/lang/Integer;)()).reversed()).toArray((IntFunction<Class3076[]>)LambdaMetafactory.metafactory(null, null, null, (I)Ljava/lang/Object;, method185(int ), (I)[Ltoday/flux/misc/Class3076;)()))[0].intValue2;
        int a3 = 10;
        int a4 = 10;
        Iterator iterator2 = iterator = a.list.iterator();
        while (iterator2.hasNext()) {
            void a5;
            Class3076 class3076 = (Class3076)iterator.next();
            iterator2 = iterator;
            void v1 = a5;
            v1.intValue = a4;
            v1.intValue4 = a3;
            a4 += a5.intValue6 + 5;
        }
        a.list.forEach(Class3076::method3271);
    }

    public void method176() {
        Class359 a;
        if (a.intValue7.entityRenderer.getTheShaderGroup() != null) {
            Class359 class359 = a;
            class359.intValue7.entityRenderer.getTheShaderGroup().resetProjectionMatrix();
            class359.intValue7.entityRenderer.setTheShaderGroup(null);
        }
        a.list.forEach(Class359::method182);
    }

    private static boolean isFlag6(Class3076 a) {
        return a.flag6;
    }

    static {
        intValue11 = 70;
        intValue7 = 70;
        intValue2 = 12;
        intValue6 = 13;
        intValue9 = 1;
        intValue10 = 100;
        intValue12 = 330;
        intValue5 = new Color(24, 24, 24, 220).getRGB();
        intValue3 = new Color(171, 71, 188).getRGB();
        intValue = new Color(175, 174, 175, 220).getRGB();
    }

    @Override
    public void handleMouseInput() {
        Class359 a;
        super.handleMouseInput();
        Class359 class359 = a;
        a.list = new ArrayList();
        a.intValue12 = 1;
        a.method183();
    }

    private void method178(Class3076 a) {
        Class359 a2;
        Class359 class359 = a2;
        a.method3286(class359.intValue4, class359.intValue8);
    }

    public void method179() throws IOException {
        Class359 class359;
        Class359 a;
        if (Mouse.getEventDWheel() != 0) {
            a.list.forEach(a::method174);
            class359 = a;
        } else {
            a.list.forEach(Class3076::method3276);
            class359 = a;
        }
        super.handleKeyboardInput();
    }

    private void method180(Class3076 a) {
        Class359 a2;
        Class359 class359 = a2;
        a.method3280(class359.intValue4, class359.intValue8);
    }

    public void method181() {
        Class359 a;
        a.list.stream().filter(Class359::isFlag6).forEach(a::method180);
    }

    private static void method182(Class3076 a) {
        a.class1566.method1399();
    }

    /*
     * WARNING - void declaration
     */
    private void method183() {
        Object a;
        int n;
        Class359 a2;
        a2.list.clear();
        Category[] categoryArray = Category.method2459();
        int n2 = categoryArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            a = categoryArray[n];
            Class3076 a3 = new Class3076(((Enum)a).name(), 0, 0);
            a3.list.add(new Spacer(a3, 0, 0, 3));
            Box a4 = null;
            Iterator iterator = Flux.fluxClient.getClass2798().getList().iterator();
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                Iterator a5;
                ComboBox comboBox;
                void a6;
                Module a7 = (Module)iterator.next();
                if (a7.getCategory() != a) {
                    iterator2 = iterator;
                    continue;
                }
                a3.list.add(new Class2807(a3, 0, 0, a7.getName(), "", a7));
                if (Class1658.method1597(a7.getName()) == null && a7.getModeSetting() == null) {
                    iterator2 = iterator;
                    continue;
                }
                Box box = new Box(a3, 0, 0, new StringBuilder().insert(0, a7.getName()).append("_box").toString());
                a4.text = a7.getName() + "_setting";
                a3.list.add(a6);
                a3.method3271();
                if (a7.getModeSetting() != null) {
                    comboBox = new ComboBox(a7, a3, 0, 0);
                    ((ComboBox)((Object)a5)).text = a7.getName() + "_setting";
                    a6.method28((Component)((Object)a5));
                }
                a5 = Class1658.method1597(a7.getName()).iterator();
                while (comboBox.hasNext()) {
                    Checkbox a8;
                    Value a9;
                    Value a10;
                    Value value = a10 = (Value)comboBox.next();
                    if (a10 instanceof FloatValue) {
                        a9 = (FloatValue)value;
                        Class1763 class1763 = new Class1763((FloatValue)a9, a3, 0, 0, a9.getLabel());
                        ((Class1763)((Object)a8)).text = a7.getName() + "_setting";
                        a6.method28(a8);
                        continue;
                    }
                    if (!(value instanceof BooleanValue)) continue;
                    a9 = (BooleanValue)a10;
                    (a8 = new Checkbox((BooleanValue)a9, a3, 0, 0)).text = a7.getName() + "_setting";
                    a8 = new Checkbox((BooleanValue)a9, a3, 0, 0);
                    a6.method28(a8);
                }
                a6.method27();
                iterator2 = iterator;
            }
            if (a4 != null) {
                Box box = a4;
                box.setFlag2(true);
                box.method27();
            }
            a3.flag6 = true;
            a3.method3271();
            a2.list.add(a3);
            n3 = ++n;
        }
        Class3076 a11 = new Class3076("Preset", 5, 5);
        a11.list.add(new PresetList(a11, 0, 0));
        a11.flag6 = true;
        a11.method3271();
        a2.list.add(a11);
        Class3076 a12 = new Class3076("Common", 5, 5);
        Iterator iterator = Class1658.method1597("Global").iterator();
        while (iterator.hasNext()) {
            a = (Value)iterator.next();
            if (a instanceof FloatValue) {
                a12.list.add(new Class1763((FloatValue)a, a12, -5, 0, ((Value)a).getLabel()));
            }
            if (a instanceof BooleanValue) {
                a12.list.add(new Checkbox((BooleanValue)a, a12, -5, 0, -3));
            }
            if (!(a instanceof ModeValue)) continue;
            Class3076 class3076 = a12;
            class3076.list.add(new Label(a12, 0, 0, ((Value)a).getLabel()));
            class3076.list.add(new ComboBox((ModeValue)a, a12, -5, 0, -3));
        }
        a12.flag6 = true;
        a12.method3271();
        a2.list.add(a12);
        a2.method175();
    }

    public void method184() throws IOException {
        if (!Mouse.isCreated()) {
            return;
        }
        while (Mouse.next()) {
            Class359 a;
            a.method179();
        }
    }

    private static Class3076[] method185(int a) {
        return new Class3076[a];
    }

    public boolean method186(String a) {
        Class359 a2;
        Iterator iterator = a2.list.iterator();
        while (iterator.hasNext()) {
            for (Component a3 : ((Class3076)iterator.next()).list) {
                if (!a3.text.equals(a) || !(a3 instanceof Box) || !((Box)a3).isFlag()) continue;
                return true;
            }
        }
        return false;
    }

    public void method187(String a, boolean a2) {
        Class359 a3;
        Iterator iterator;
        Iterator iterator2 = iterator = a3.list.iterator();
        while (iterator2.hasNext()) {
            Class3076 a4 = (Class3076)iterator.next();
            for (Component a5 : a4.list) {
                if (!a5.text.equals(a) || !(a5 instanceof Box)) continue;
                ((Box)a5).setFlag(a2);
            }
            a4.method3271();
            iterator2 = iterator;
        }
    }

    public void method188() {
        Class359 a;
        if (OpenGlHelper.shadersSupported && a.intValue7.getRenderViewEntity() instanceof EntityPlayer) {
            if (a.intValue7.entityRenderer.getTheShaderGroup() != null) {
                a.intValue7.entityRenderer.getTheShaderGroup().resetProjectionMatrix();
            }
            if (!Flux.disableBlur.getValue().booleanValue()) {
                a.intValue7.entityRenderer.loadShader(new ResourceLocation("shaders/post/blur.json"));
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private void method189(Class3076 a) {
        v0 = a;
        v1 = v0.intValue8;
        if (Mouse.isButtonDown((int)0)) ** GOTO lbl-1000
        if (Mouse.isButtonDown((int)1)) lbl-1000:
        // 2 sources

        {
            v2 = true;
        } else {
            v2 = false;
        }
        a.method3284(v0.intValue4, v1, v2);
    }

    public void method190(int a, int a2, float a3) {
        Class359 a4;
        Class359 class359 = a4;
        super.drawScreen(a, a2, a3);
        class359.method173();
        class359.method181();
    }
}

