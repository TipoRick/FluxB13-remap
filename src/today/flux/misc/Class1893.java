/*
 * Decompiled with CFR 0.152.
 */
package today.flux.misc;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import net.minecraft.client.renderer.RenderGlobal;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import today.flux.misc.Class647;
import today.flux.utility.SystemInfo;

public class Class1893 {
    private static RenderGlobal renderGlobal;
    public static final String text;
    private static Map map;
    private static boolean flag;
    public static final String text2;
    private static final String[] array;
    public static final String text3;
    private static Random random;
    public static final String text4;
    private static boolean flag2;

    private static Class647 method2446(ResourceLocation a) {
        String a2 = a.getResourceDomain();
        Class647 a3 = (Class647)map.get(a2);
        if (a3 == null) {
            a3 = Class1893.method2457(a);
            map.put(a2, a3);
        }
        return a3;
    }

    private static String method2447(String a) {
        int a2;
        int n = a2 = 0;
        while (n < array.length) {
            String a3 = array[a2];
            if (a.endsWith(a3)) {
                String string = a;
                return string.substring(0, string.length() - a3.length());
            }
            n = ++a2;
        }
        return null;
    }

    public static ResourceLocation method2448(ResourceLocation a) {
        String a2 = a.getResourceDomain();
        if (!a2.startsWith("textures/entity/")) {
            return null;
        }
        String a3 = new StringBuilder().insert(0, "mcpatcher/mob/").append(a2.substring("textures/entity/".length())).toString();
        return new ResourceLocation(a.toString(), a3);
    }

    private static Class647 method2449(ResourceLocation a, ResourceLocation a2) {
        Class647 a3;
        block6: {
            InputStream a4;
            String a5;
            block5: {
                ResourceLocation resourceLocation = a;
                a5 = resourceLocation.getResourceDomain();
                SystemInfo.method2513(new StringBuilder().insert(0, "RandomMobs: ").append(a2.getResourceDomain()).append(", variants: ").append(a5).toString());
                a4 = SystemInfo.method2550(resourceLocation);
                if (a4 != null) break block5;
                SystemInfo.method2481(new StringBuilder().insert(0, "RandomMobs properties not found: ").append(a5).toString());
                return null;
            }
            Properties a6 = new Properties();
            a6.load(a4);
            a3 = new Class647(a6, a5, a2);
            if (a3.method2234(a5)) break block6;
            return null;
        }
        try {
            return a3;
        }
        catch (FileNotFoundException a7) {
            SystemInfo.method2481(new StringBuilder().insert(0, "RandomMobs file not found: ").append(a2.getResourceDomain()).toString());
            return null;
        }
        catch (IOException a8) {
            a8.printStackTrace();
            return null;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void method2450() {
        renderGlobal = SystemInfo.method2477();
        if (renderGlobal != null) {
            void a;
            flag2 = true;
            ArrayList<String> a2 = new ArrayList<String>();
            a2.add("bat");
            a2.add("blaze");
            a2.add("cat/black");
            a2.add("cat/ocelot");
            a2.add("cat/red");
            a2.add("cat/siamese");
            a2.add("chicken");
            a2.add("cow/cow");
            a2.add("cow/mooshroom");
            a2.add("creeper/creeper");
            a2.add("enderman/enderman");
            a2.add("enderman/enderman_eyes");
            a2.add("ghast/ghast");
            a2.add("ghast/ghast_shooting");
            a2.add("iron_golem");
            a2.add("pig/pig");
            a2.add("sheep/sheep");
            a2.add("sheep/sheep_fur");
            a2.add("silverfish");
            a2.add("skeleton/skeleton");
            a2.add("skeleton/wither_skeleton");
            a2.add("slime/slime");
            a2.add("slime/magmacube");
            a2.add("snowman");
            a2.add("spider/cave_spider");
            a2.add("spider/spider");
            a2.add("spider_eyes");
            a2.add("squid");
            a2.add("villager/villager");
            a2.add("villager/butcher");
            a2.add("villager/farmer");
            a2.add("villager/librarian");
            a2.add("villager/priest");
            a2.add("villager/smith");
            a2.add("wither/wither");
            a2.add("wither/wither_armor");
            a2.add("wither/wither_invulnerable");
            a2.add("wolf/wolf");
            a2.add("wolf/wolf_angry");
            a2.add("wolf/wolf_collar");
            a2.add("wolf/wolf_tame");
            a2.add("zombie_pigman");
            a2.add("zombie/zombie");
            a2.add("zombie/zombie_villager");
            boolean bl = false;
            void v0 = a;
            while (v0 < a2.size()) {
                String a3 = (String)a2.get((int)a);
                String a4 = new StringBuilder().insert(0, "textures/entity/").append(a3).append(".png").toString();
                ResourceLocation a5 = new ResourceLocation(a4);
                if (!SystemInfo.method2521(a5)) {
                    SystemInfo.method2481(new StringBuilder().insert(0, "Not found: ").append(a5).toString());
                }
                Class1893.method2446(a5);
                v0 = ++a;
            }
        }
    }

    static {
        text3 = ".png";
        text2 = ".properties";
        text = "textures/entity/";
        text4 = "mcpatcher/mob/";
        map = new HashMap();
        renderGlobal = null;
        flag2 = false;
        random = new Random();
        flag = false;
        String[] stringArray = new String[10];
        stringArray[0] = "_armor";
        stringArray[1] = "_eyes";
        stringArray[2] = "_exploding";
        stringArray[3] = "_shooting";
        stringArray[4] = "_fur";
        stringArray[5] = "_eyes";
        stringArray[6] = "_invulnerable";
        stringArray[7] = "_angry";
        stringArray[8] = "_tame";
        stringArray[9] = "_collar";
        array = stringArray;
    }

    public static void method2451() {
        map.clear();
        if (SystemInfo.method2503()) {
            Class1893.method2450();
        }
    }

    public static ResourceLocation method2452(ResourceLocation a, int a2) {
        if (a == null) {
            return null;
        }
        String a3 = a.getResourceDomain();
        int a4 = a3.lastIndexOf(46);
        if (a4 < 0) {
            return null;
        }
        String string = a3;
        String a5 = string.substring(0, a4);
        String a6 = string.substring(a4);
        String a7 = new StringBuilder().insert(0, a5).append(a2).append(a6).toString();
        return new ResourceLocation(a.toString(), a7);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static ResourceLocation method2453(ResourceLocation a) {
        if (flag) {
            return a;
        }
        try {
            flag = true;
            if (!flag2) {
                Class1893.method2450();
            }
            if (renderGlobal != null) {
                ResourceLocation a2;
                Entity a3 = Class1893.renderGlobal.entity;
                if (!(a3 instanceof EntityLiving)) {
                    ResourceLocation a4;
                    ResourceLocation resourceLocation = a4 = a;
                    return resourceLocation;
                }
                EntityLiving a5 = (EntityLiving)a3;
                String a6 = a.getResourceDomain();
                if (!a6.startsWith("textures/entity/")) {
                    ResourceLocation a7;
                    ResourceLocation resourceLocation = a7 = a;
                    return resourceLocation;
                }
                Class647 a8 = Class1893.method2446(a);
                if (a8 == null) {
                    ResourceLocation a9;
                    ResourceLocation resourceLocation = a9 = a;
                    return resourceLocation;
                }
                ResourceLocation resourceLocation = a2 = a8.method2236(a, a5);
                return resourceLocation;
            }
            ResourceLocation a10 = a;
            return a10;
        }
        finally {
            flag = false;
        }
    }

    private static ResourceLocation[] method2454(ResourceLocation a) {
        int a2;
        ArrayList<ResourceLocation> a3 = new ArrayList<ResourceLocation>();
        a3.add(a);
        ResourceLocation a4 = Class1893.method2448(a);
        if (a4 == null) {
            return null;
        }
        int n = a2 = 1;
        while (true) {
            if (n >= a3.size() + 10) break;
            int a5 = a2 + 1;
            ResourceLocation a6 = Class1893.method2452(a4, a5);
            if (SystemInfo.method2521(a6)) {
                a3.add(a6);
            }
            n = ++a2;
        }
        if (a3.size() <= 1) {
            return null;
        }
        ArrayList<ResourceLocation> arrayList = a3;
        ResourceLocation[] a22 = arrayList.toArray(new ResourceLocation[arrayList.size()]);
        SystemInfo.method2513(new StringBuilder().insert(0, "RandomMobs: ").append(a.getResourceDomain()).append(", variants: ").append(a22.length).toString());
        return a22;
    }

    public Class1893() {
        Class1893 a;
    }

    private static ResourceLocation method2455(ResourceLocation a) {
        String a2;
        ResourceLocation a3;
        String a4;
        ResourceLocation a5 = Class1893.method2448(a);
        if (a5 == null) {
            return null;
        }
        ResourceLocation resourceLocation = a5;
        String a6 = resourceLocation.toString();
        String a7 = a4 = resourceLocation.getResourceDomain();
        if (a4.endsWith(".png")) {
            String string = a4;
            a7 = string.substring(0, string.length() - ".png".length());
        }
        if (SystemInfo.method2521(a3 = new ResourceLocation(a6, a2 = new StringBuilder().insert(0, a7).append(".properties").toString()))) {
            return a3;
        }
        String a8 = Class1893.method2447(a7);
        if (a8 == null) {
            return null;
        }
        ResourceLocation a9 = new ResourceLocation(a6, a8 + ".properties");
        if (SystemInfo.method2521(a9)) {
            return a9;
        }
        return null;
    }

    public static void method2456(World a, World a2) {
        if (a2 != null) {
            int a3;
            List a4 = a2.getLoadedEntityList();
            int n = a3 = 0;
            while (n < a4.size()) {
                Class1893.method2458((Entity)a4.get(a3++));
                n = a3;
            }
        }
    }

    private static Class647 method2457(ResourceLocation a) {
        ResourceLocation[] a2;
        ResourceLocation resourceLocation = a;
        String a3 = resourceLocation.getResourceDomain();
        ResourceLocation a4 = Class1893.method2455(resourceLocation);
        if (a4 != null && (a2 = Class1893.method2449(a4, a)) != null) {
            return a2;
        }
        a2 = Class1893.method2454(a);
        return new Class647(a3, a2);
    }

    /*
     * WARNING - void declaration
     */
    public static void method2458(Entity a) {
        if (a instanceof EntityLiving) {
            Entity a2;
            EntityLiving a3 = (EntityLiving)a;
            WorldServer a4 = SystemInfo.method2471();
            if (a4 != null && (a2 = a4.getEntityByID(a.getPortalCooldown())) instanceof EntityLiving) {
                void a5;
                int n = (int)(((EntityLiving)a2).getUniqueID().getLeastSignificantBits() & Integer.MAX_VALUE);
                a3.experienceValue = a5;
                a3.blockPos = a3.getPosition();
                a3.biomeGenBase = a4.getBiomeGenForCoords(a3.blockPos);
            }
        }
    }
}

