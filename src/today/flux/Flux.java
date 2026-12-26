/*
 * Decompiled with CFR 0.152.
 */
package today.flux;

import java.awt.Color;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.util.EnumChatFormatting;
import org.yaml.snakeyaml.emitter.Emitter$ExpectBlockMappingValue;
import org.yaml.snakeyaml.representer.SafeRepresenter$RepresentEnum;
import today.flux.gui.Class359;
import today.flux.gui.altMgr.AltStorage;
import today.flux.gui.hud.notification.NotificationManager;
import today.flux.misc.Class1452;
import today.flux.misc.Class1658;
import today.flux.misc.Class2798;
import today.flux.misc.Class882;
import today.flux.module.value.BooleanValue;
import today.flux.module.value.ModeValue;
import today.flux.utility.PresetApi;

public class Flux {
    public static boolean flag;
    private Class1658 class1658;
    public static final String text;
    public static Color color;
    private Class2798 class2798;
    public static BooleanValue realbobbing;
    public static ModeValue swordAnimation;
    public static String[] array;
    private Emitter$ExpectBlockMappingValue emitter$ExpectBlockMappingValue;
    public static BooleanValue useGlobalSettings;
    public static BooleanValue cape;
    public static final Flux fluxClient;
    public ServerData serverData;
    public static BooleanValue toggleSound;
    private Class359 class359;
    public static final String text2;
    public static final boolean flag2 = false;
    private AltStorage altStorage;
    public static final String text3;
    private Class1452 class1452;
    private PresetApi presetApi;
    public static BooleanValue disableBlur;
    public static int intValue;
    public static ModeValue hudTheme;
    public static final int intValue2 = 13;
    private Class882 class882;

    public Class2798 getClass2798() {
        Flux a;
        return a.class2798;
    }

    public Emitter$ExpectBlockMappingValue getEmitter$ExpectBlockMappingValue() {
        Flux a;
        return a.emitter$ExpectBlockMappingValue;
    }

    static {
        text2 = "Flux";
        text = "Flux is made by Ayataka [mc-flux.com]";
        color = new Color(0, 0, 0, 0);
        fluxClient = new Flux();
        text3 = (Object)((Object)EnumChatFormatting.RED) + "BETA VERSION!";
        String[] stringArray = new String[3];
        stringArray[0] = "Default";
        stringArray[1] = "Color";
        stringArray[2] = "Monker";
        hudTheme = new ModeValue("Global", "HUD Theme", "Default", stringArray);
        String[] stringArray2 = new String[9];
        stringArray2[0] = "1.7";
        stringArray2[1] = "Slide";
        stringArray2[2] = "SlideFull";
        stringArray2[3] = "Push";
        stringArray2[4] = "Push1";
        stringArray2[5] = "Fixed";
        stringArray2[6] = "Reverse";
        stringArray2[7] = "Reverse1";
        stringArray2[8] = "Vanilla";
        swordAnimation = new ModeValue("Global", "Sword Animation", "1.7", stringArray2);
        toggleSound = new BooleanValue("Global", "Toggle Sound", true);
        useGlobalSettings = new BooleanValue("Global", "Use Global Settings", false);
        cape = new BooleanValue("Global", "Cape", true);
        realbobbing = new BooleanValue("Global", "RealBobbing", false);
        disableBlur = new BooleanValue("Global", "Disable Blur", false);
    }

    public PresetApi getPresetApi() {
        Flux a;
        return a.presetApi;
    }

    public Class1452 getClass1452() {
        Flux a;
        return a.class1452;
    }

    public Flux() {
        Flux a;
    }

    public void method2101() {
        Class359 class359;
        Flux a;
        Flux flux = a;
        flux.class1452 = new Class1452();
        Flux flux2 = a;
        a.class882 = new Class882();
        Flux flux3 = a;
        flux2.class2798 = new Class2798();
        Flux flux4 = a;
        a.class1658 = new Class1658();
        Flux flux5 = a;
        class359.handleMouseInput();
        a.class359 = class359;
        Flux flux6 = a;
        a.altStorage = new AltStorage();
        Flux flux7 = a;
        a.emitter$ExpectBlockMappingValue = new Emitter$ExpectBlockMappingValue();
        Flux flux8 = a;
        a.presetApi = new PresetApi();
        Class2798.hud.enable();
        Class2798.blink.disable();
        Class2798.speed.disable();
        Class2798.fly.disable();
        Class2798.killAura.disable();
        Class2798.class1314.disable();
        Class2798.regen.disable();
        Class2798.stressor.disable();
        Class2798.phase.disable();
        SafeRepresenter$RepresentEnum.method240(Class2798.antiBots);
        SafeRepresenter$RepresentEnum.method240(new NotificationManager());
        a.presetApi.method3207();
    }

    public AltStorage getAltStorage() {
        Flux a;
        return a.altStorage;
    }

    public Class882 getClass882() {
        Flux a;
        return a.class882;
    }

    public Class1658 getClass1658() {
        Flux a;
        return a.class1658;
    }

    public Class359 getClass359() {
        Flux a;
        return a.class359;
    }
}

