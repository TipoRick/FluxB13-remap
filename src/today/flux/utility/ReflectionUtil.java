/*
 * Decompiled with CFR 0.152.
 */
package today.flux.utility;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.vertex.VertexFormatElement$EnumUsage;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.item.Item;
import net.minecraft.item.ItemRecord;
import net.minecraft.potion.PotionEffect;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.ChunkCoordIntPair;
import net.minecraft.world.World;
import net.minecraft.world.WorldProvider;
import today.flux.misc.Class2177;
import today.flux.misc.Class3104;
import today.flux.misc.Class491;
import today.flux.misc.Class708;
import today.flux.utility.SystemInfo;

public class ReflectionUtil {
    public static Class3104 class3104;
    public static Class2177 class2177;
    public static Class708 class708;
    public static Class3104 class31042;
    public static Class2177 class21772;
    public static Class491 class491;
    public static Class708 class7082;
    public static Class708 class7083;
    public static Class491 class4912;
    public static Class708 class7084;
    public static Class708 class7085;
    public static Class708 class7086;
    public static Class491 class4913;
    public static Class708 class7087;
    public static Class708 class7088;
    public static Class708 class7089;
    public static Class2177 class21773;
    public static Class2177 class21774;
    public static Class708 class70810;
    public static Class708 class70811;
    public static Class708 class70812;
    public static Class3104 class31043;
    public static Class708 class70813;
    public static Class708 class70814;
    public static Class708 class70815;
    public static Class3104 class31044;
    public static Class708 class70816;
    public static Class708 class70817;
    public static Class3104 class31045;
    public static Class3104 class31046;
    public static Class708 class70818;
    public static Class708 class70819;
    public static Class708 class70820;
    public static Class491 class4914;
    public static Class3104 class31047;
    public static Class708 class70821;
    public static Class2177 class21775;
    public static Class3104 class31048;
    public static Class3104 class31049;
    public static Class708 class70822;
    public static Class708 class70823;
    public static Class708 class70824;
    public static Class708 class70825;
    public static Class708 class70826;
    public static Class491 class4915;
    public static Class3104 class310410;
    public static Class708 class70827;
    public static Class708 class70828;
    public static Class708 class70829;
    public static Class708 class70830;
    public static Class3104 class310411;
    public static Class708 class70831;
    public static Class3104 class310412;
    public static Class708 class70832;
    public static Class708 class70833;
    public static Class2177 class21776;
    public static Class3104 class310413;
    public static Class3104 class310414;
    public static Class708 class70834;
    public static Class708 class70835;
    public static Class3104 class310415;
    public static Class708 class70836;
    public static Class708 class70837;
    public static Class708 class70838;
    public static Class3104 class310416;
    public static Class3104 class310417;
    public static Class708 class70839;
    public static Class708 class70840;
    public static Class708 class70841;
    public static Class708 class70842;
    public static Class708 class70843;
    public static Class708 class70844;
    public static Class708 class70845;
    public static Class491 class4916;
    public static Class3104 class310418;
    public static Class708 class70846;
    public static Class708 class70847;
    public static Class708 class70848;
    public static Class3104 class310419;
    public static Class3104 class310420;
    public static Class491 class4917;
    public static Class708 class70849;
    public static Class3104 class310421;
    public static Class708 class70850;
    public static Class3104 class310422;
    public static Class708 class70851;
    public static Class708 class70852;
    public static Class708 class70853;
    public static Class708 class70854;
    public static Class491 class4918;
    public static Class708 class70855;
    public static Class3104 class310423;
    public static Class3104 class310424;
    public static Class2177 class21777;
    public static Class3104 class310425;
    public static Class3104 class310426;
    public static Class491 class4919;
    public static Class708 class70856;
    public static Class3104 class310427;
    public static Class708 class70857;
    public static Class491 class49110;
    public static Class708 class70858;
    public static Class3104 class310428;
    public static Class708 class70859;
    public static Class708 class70860;
    public static Class491 class49111;
    public static Class708 class70861;
    public static Class708 class70862;
    public static Class491 class49112;
    public static Class708 class70863;
    public static Class708 class70864;
    public static Class708 class70865;
    public static Class3104 class310429;
    public static Class3104 class310430;
    public static Class3104 class310431;
    public static Class708 class70866;
    public static Class3104 class310432;

    private static void method2646(boolean a, String a2, Class708 a3, Object[] a4) {
        Class708 class708 = a3;
        String a5 = class708.method309().getDeclaringClass().getName();
        String a6 = class708.method309().getName();
        String a7 = "";
        if (a) {
            a7 = " static";
        }
        SystemInfo.method2513(new StringBuilder().insert(0, a2).append(a7).append(" ").append(a5).append(".").append(a6).append("(").append(SystemInfo.method2546(a4)).append(")").toString());
    }

    public static int method2647(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            int n;
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                n = 0;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return 0;
            }
            return n;
        }
        return (Integer)a3.invoke(null, a2);
    }

    public static void method2648(Object a, Class491 a2, Object a3) {
        Field a4;
        block3: {
            try {
                a4 = a2.method2146();
                if (a4 != null) break block3;
                return;
            }
            catch (Throwable a5) {
                a5.printStackTrace();
                return;
            }
        }
        a4.set(a, a3);
    }

    public ReflectionUtil() {
        ReflectionUtil a;
    }

    private static void method2649(boolean a, String a2, Class708 a3, Object[] a4, Object a5) {
        Class708 class708 = a3;
        String a6 = class708.method309().getDeclaringClass().getName();
        String a7 = class708.method309().getName();
        String a8 = "";
        if (a) {
            a8 = " static";
        }
        SystemInfo.method2513(new StringBuilder().insert(0, a2).append(a8).append(" ").append(a6).append(".").append(a7).append("(").append(SystemInfo.method2546(a4)).append(") => ").append(a5).toString());
    }

    public static void method2650(Class491 a, Object a2) {
        ReflectionUtil.method2648(null, a, a2);
    }

    private static void method2651(Throwable a, Class2177 a2, Object[] a3) {
        if (a instanceof InvocationTargetException) {
            a.printStackTrace();
            return;
        }
        if (a instanceof IllegalArgumentException) {
            SystemInfo.method2481("*** IllegalArgumentException ***");
            SystemInfo.method2481(new StringBuilder().insert(0, "Constructor: ").append(a2.method1905()).toString());
            SystemInfo.method2481(new StringBuilder().insert(0, "Parameter classes: ").append(SystemInfo.method2546(ReflectionUtil.method2672(a3))).toString());
            SystemInfo.method2481(new StringBuilder().insert(0, "Parameters: ").append(SystemInfo.method2546(a3)).toString());
        }
        SystemInfo.method2481("*** Exception outside of constructor ***");
        SystemInfo.method2481(new StringBuilder().insert(0, "Constructor deactivated: ").append(a2.method1905()).toString());
        a2.method1904();
        a.printStackTrace();
    }

    public static Object method2652(Object a, Class491 a2) {
        Field a3;
        block3: {
            try {
                a3 = a2.method2146();
                if (a3 != null) break block3;
                return null;
            }
            catch (Throwable a4) {
                a4.printStackTrace();
                return null;
            }
        }
        Object a5 = a3.get(a);
        return a5;
    }

    public static int method2653(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block3: {
            int n;
            try {
                a4 = a2.method309();
                if (a4 != null) break block3;
                n = 0;
            }
            catch (Throwable a5) {
                ReflectionUtil.method2654(a5, a, a2, a3);
                return 0;
            }
            return n;
        }
        return (Integer)a4.invoke(a, a3);
    }

    private static void method2654(Throwable a, Object a2, Class708 a3, Object[] a4) {
        if (a instanceof InvocationTargetException) {
            a.printStackTrace();
            return;
        }
        if (a instanceof IllegalArgumentException) {
            SystemInfo.method2481("*** IllegalArgumentException ***");
            SystemInfo.method2481(new StringBuilder().insert(0, "Method: ").append(a3.method309()).toString());
            SystemInfo.method2481(new StringBuilder().insert(0, "Object: ").append(a2).toString());
            SystemInfo.method2481(new StringBuilder().insert(0, "Parameter classes: ").append(SystemInfo.method2546(ReflectionUtil.method2672(a4))).toString());
            SystemInfo.method2481(new StringBuilder().insert(0, "Parameters: ").append(SystemInfo.method2546(a4)).toString());
        }
        SystemInfo.method2481("*** Exception outside of method ***");
        SystemInfo.method2481(new StringBuilder().insert(0, "Method deactivated: ").append(a3.method309()).toString());
        a3.method307();
        a.printStackTrace();
    }

    public static Object method2655(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                return null;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return null;
            }
        }
        Object a5 = a3.invoke(null, a2);
        return a5;
    }

    private static void method2656(boolean a, String a2, Class491 a3, Object a4) {
        Class491 class491 = a3;
        String a5 = class491.method2146().getDeclaringClass().getName();
        String a6 = class491.method2146().getName();
        String a7 = "";
        if (a) {
            a7 = " static";
        }
        SystemInfo.method2513(new StringBuilder().insert(0, a2).append(a7).append(" ").append(a5).append(".").append(a6).append(" => ").append(a4).toString());
    }

    public static Object method2657(Class2177 a, Object ... a2) {
        Constructor a3 = a.method1905();
        if (a3 == null) {
            return null;
        }
        try {
            Object a4 = a3.newInstance(a2);
            return a4;
        }
        catch (Throwable a5) {
            ReflectionUtil.method2651(a5, a, a2);
            return null;
        }
    }

    public static boolean method2658(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            boolean bl;
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                bl = false;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return false;
            }
            return bl;
        }
        return (Boolean)a3.invoke(null, a2);
    }

    public static Field[] method2659(Class a, Class a2) {
        ArrayList<Field> a3 = new ArrayList<Field>();
        try {
            int a4;
            Field[] a5 = a.getDeclaredFields();
            int n = a4 = 0;
            while (n < a5.length) {
                Field a6 = a5[a4];
                if (a6.getType() == a2) {
                    Field field = a6;
                    field.setAccessible(true);
                    a3.add(field);
                }
                n = ++a4;
            }
        }
        catch (Exception a7) {
            return null;
        }
        ArrayList<Field> arrayList = a3;
        Field[] a8 = arrayList.toArray(new Field[arrayList.size()]);
        return a8;
    }

    public static void method2660(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                return;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return;
            }
        }
        a3.invoke(null, a2);
    }

    public static String method2661(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                return null;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return null;
            }
        }
        String a5 = (String)a3.invoke(null, a2);
        return a5;
    }

    public static Object method2662(Class491 a) {
        return ReflectionUtil.method2652(null, a);
    }

    public static float method2663(Object a, Class491 a2, float a3) {
        Object a4 = ReflectionUtil.method2652(a, a2);
        if (!(a4 instanceof Float)) {
            return a3;
        }
        return ((Float)a4).floatValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Field method2664(Class a, Class a2) {
        try {
            int a3;
            Field[] a4 = a.getDeclaredFields();
            int n = a3 = 0;
            while (n < a4.length) {
                Field a5 = a4[a3];
                if (a5.getType() == a2) {
                    a5.setAccessible(true);
                    return a5;
                }
                n = ++a3;
            }
            return null;
        }
        catch (Exception a6) {
            return null;
        }
    }

    public static void method2665(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block5: {
            block4: {
                try {
                    if (a != null) break block4;
                    return;
                }
                catch (Throwable a5) {
                    ReflectionUtil.method2654(a5, a, a2, a3);
                    return;
                }
            }
            a4 = a2.method309();
            if (a4 != null) break block5;
            return;
        }
        a4.invoke(a, a3);
    }

    public static String method2666(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block3: {
            try {
                a4 = a2.method309();
                if (a4 != null) break block3;
                return null;
            }
            catch (Throwable a5) {
                ReflectionUtil.method2654(a5, a, a2, a3);
                return null;
            }
        }
        String a6 = (String)a4.invoke(a, a3);
        return a6;
    }

    public static float method2667(Class708 a, Object ... a2) {
        Method a3;
        block3: {
            try {
                a3 = a.method309();
                if (a3 != null) break block3;
                return 0.0f;
            }
            catch (Throwable a4) {
                ReflectionUtil.method2654(a4, null, a, a2);
                return 0.0f;
            }
        }
        return ((Float)a3.invoke(null, a2)).floatValue();
    }

    static {
        class310428 = new Class3104("ModLoader");
        class70820 = new Class708(class310428, "renderWorldBlock");
        class70822 = new Class708(class310428, "renderInvBlock");
        class70847 = new Class708(class310428, "renderBlockIsItemFull3D");
        class70825 = new Class708(class310428, "registerServer");
        class70812 = new Class708(class310428, "getCustomAnimationLogic");
        class310421 = new Class3104("net.minecraft.src.FMLRenderAccessLibrary");
        class70817 = new Class708(class310421, "renderWorldBlock");
        class70836 = new Class708(class310421, "renderInventoryBlock");
        class70819 = new Class708(class310421, "renderItemAsFull3DBlock");
        class31043 = new Class3104("LightCache");
        class4914 = new Class491(class31043, "cache");
        class70810 = new Class708(class31043, "clear");
        class310413 = new Class3104("BlockCoord");
        class70823 = new Class708(class310413, "resetPool");
        class310418 = new Class3104("net.minecraftforge.common.MinecraftForge");
        class491 = new Class491(class310418, "EVENT_BUS");
        class310419 = new Class3104("net.minecraftforge.common.ForgeHooks");
        class7087 = new Class708(class310419, "onLivingSetAttackTarget");
        class70865 = new Class708(class310419, "onLivingUpdate");
        class70841 = new Class708(class310419, "onLivingAttack");
        class7082 = new Class708(class310419, "onLivingHurt");
        class70852 = new Class708(class310419, "onLivingDeath");
        class7084 = new Class708(class310419, "onLivingDrops");
        class70857 = new Class708(class310419, "onLivingFall");
        class70845 = new Class708(class310419, "onLivingJump");
        class31048 = new Class3104("net.minecraftforge.client.MinecraftForgeClient");
        class70839 = new Class708(class31048, "getRenderPass");
        class70832 = new Class708(class31048, "getItemRenderer");
        class31044 = new Class3104("net.minecraftforge.client.ForgeHooksClient");
        class70816 = new Class708(class31044, "onDrawBlockHighlight");
        class70858 = new Class708(class31044, "orientBedCamera");
        class70849 = new Class708(class31044, "dispatchRenderLast");
        class70833 = new Class708(class31044, "setRenderPass");
        class70815 = new Class708(class31044, "onTextureStitchedPre");
        class70844 = new Class708(class31044, "onTextureStitchedPost");
        class70826 = new Class708(class31044, "renderFirstPersonHand");
        class708 = new Class708(class31044, "getOffsetFOV");
        class7089 = new Class708(class31044, "drawScreen");
        class70838 = new Class708(class31044, "onFogRender");
        class70861 = new Class708(class31044, "setRenderLayer");
        class310425 = new Class3104("net.minecraftforge.fml.common.FMLCommonHandler");
        class7088 = new Class708(class310425, "instance");
        class70862 = new Class708(class310425, "handleServerStarting");
        class70848 = new Class708(class310425, "handleServerAboutToStart");
        class70851 = new Class708(class310425, "enhanceCrashReport");
        class70824 = new Class708(class310425, "getBrandings");
        class31045 = new Class3104("net.minecraftforge.fml.client.FMLClientHandler");
        class7085 = new Class708(class31045, "instance");
        class70837 = new Class708(class31045, "isLoading");
        class310427 = new Class3104("net.minecraftforge.client.IItemRenderer$ItemRenderType");
        class49112 = new Class491(class310427, "EQUIPPED");
        class310431 = new Class3104(WorldProvider.class);
        class70843 = new Class708(class310431, "getSkyRenderer");
        class70866 = new Class708(class310431, "getCloudRenderer");
        class70842 = new Class708(class310431, "getWeatherRenderer");
        class310426 = new Class3104(World.class);
        Class[] classArray = new Class[2];
        classArray[0] = EnumCreatureType.class;
        classArray[1] = Boolean.TYPE;
        class70863 = new Class708(class310426, "countEntities", classArray);
        class70840 = new Class708(class310426, "getPerWorldStorage");
        class31047 = new Class3104("net.minecraftforge.client.IRenderHandler");
        class70853 = new Class708(class31047, "render");
        class310415 = new Class3104("net.minecraftforge.common.DimensionManager");
        class70846 = new Class708(class310415, "getStaticDimensionIDs");
        class310422 = new Class3104("net.minecraftforge.event.world.WorldEvent$Load");
        Class[] classArray2 = new Class[1];
        classArray2[0] = World.class;
        class21775 = new Class2177(class310422, classArray2);
        class310420 = new Class3104("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Pre");
        Class[] classArray3 = new Class[4];
        classArray3[0] = GuiScreen.class;
        classArray3[1] = Integer.TYPE;
        classArray3[2] = Integer.TYPE;
        classArray3[3] = Float.TYPE;
        class21774 = new Class2177(class310420, classArray3);
        class310432 = new Class3104("net.minecraftforge.client.event.GuiScreenEvent$DrawScreenEvent$Post");
        Class[] classArray4 = new Class[4];
        classArray4[0] = GuiScreen.class;
        classArray4[1] = Integer.TYPE;
        classArray4[2] = Integer.TYPE;
        classArray4[3] = Float.TYPE;
        class2177 = new Class2177(class310432, classArray4);
        class310411 = new Class3104("net.minecraftforge.client.event.EntityViewRenderEvent$FogColors");
        Class[] classArray5 = new Class[7];
        classArray5[0] = EntityRenderer.class;
        classArray5[1] = Entity.class;
        classArray5[2] = Block.class;
        classArray5[3] = Double.TYPE;
        classArray5[4] = Float.TYPE;
        classArray5[5] = Float.TYPE;
        classArray5[6] = Float.TYPE;
        class21776 = new Class2177(class310411, classArray5);
        class4919 = new Class491(class310411, "red");
        class4915 = new Class491(class310411, "green");
        class4916 = new Class491(class310411, "blue");
        class310414 = new Class3104("net.minecraftforge.client.event.EntityViewRenderEvent$FogDensity");
        Class[] classArray6 = new Class[5];
        classArray6[0] = EntityRenderer.class;
        classArray6[1] = Entity.class;
        classArray6[2] = Block.class;
        classArray6[3] = Double.TYPE;
        classArray6[4] = Float.TYPE;
        class21772 = new Class2177(class310414, classArray6);
        class4912 = new Class491(class310414, "density");
        class3104 = new Class3104("net.minecraftforge.client.event.EntityViewRenderEvent$RenderFogEvent");
        Class[] classArray7 = new Class[6];
        classArray7[0] = EntityRenderer.class;
        classArray7[1] = Entity.class;
        classArray7[2] = Block.class;
        classArray7[3] = Double.TYPE;
        classArray7[4] = Integer.TYPE;
        classArray7[5] = Float.TYPE;
        class21777 = new Class2177(class3104, classArray7);
        class310430 = new Class3104("net.minecraftforge.fml.common.eventhandler.EventBus");
        class70864 = new Class708(class310430, "post");
        class310410 = new Class3104("net.minecraftforge.fml.common.eventhandler.Event$Result");
        class4917 = new Class491(class310410, "DENY");
        class4913 = new Class491(class310410, "ALLOW");
        class49110 = new Class491(class310410, "DEFAULT");
        class310424 = new Class3104("net.minecraftforge.event.ForgeEventFactory");
        class70854 = new Class708(class310424, "canEntitySpawn");
        class70811 = new Class708(class310424, "canEntityDespawn");
        class310417 = new Class3104("net.minecraftforge.event.world.ChunkWatchEvent$UnWatch");
        Class[] classArray8 = new Class[2];
        classArray8[0] = ChunkCoordIntPair.class;
        classArray8[1] = EntityPlayerMP.class;
        class21773 = new Class2177(class310417, classArray8);
        class310429 = new Class3104(Block.class);
        class70860 = new Class708(class310429, "getBedDirection");
        class70831 = new Class708(class310429, "isBedFoot");
        Class[] classArray9 = new Class[1];
        classArray9[0] = IBlockState.class;
        class70814 = new Class708(class310429, "hasTileEntity", classArray9);
        class70859 = new Class708(class310429, "canCreatureSpawn");
        class70829 = new Class708(class310429, "addHitEffects");
        class70821 = new Class708(class310429, "addDestroyEffects");
        class70813 = new Class708(class310429, "isAir");
        class7086 = new Class708(class310429, "canRenderInLayer");
        class31046 = new Class3104(Entity.class);
        class49111 = new Class491(class31046, "captureDrops");
        class4918 = new Class491(class31046, "capturedDrops");
        class70856 = new Class708(class31046, "shouldRenderInPass");
        class70830 = new Class708(class31046, "canRiderInteract");
        class31049 = new Class3104(TileEntity.class);
        class70828 = new Class708(class31049, "shouldRenderInPass");
        class70850 = new Class708(class31049, "getRenderBoundingBox");
        class70835 = new Class708(class31049, "canRenderBreaking");
        class31042 = new Class3104(Item.class);
        class70834 = new Class708(class31042, "onEntitySwing");
        class310423 = new Class3104(PotionEffect.class);
        class70827 = new Class708(class310423, "isCurativeItem");
        class310412 = new Class3104(ItemRecord.class);
        Class[] classArray10 = new Class[1];
        classArray10[0] = String.class;
        class70818 = new Class708(class310412, "getRecordResource", classArray10);
        class310416 = new Class3104(VertexFormatElement$EnumUsage.class);
        class70855 = new Class708(class310416, "preDraw");
        class7083 = new Class708(class310416, "postDraw");
    }

    public static boolean method2668(Class[] a, Class[] a2) {
        int a3;
        if (a.length != a2.length) {
            return false;
        }
        int n = a3 = 0;
        while (n < a2.length) {
            Class a4 = a[a3];
            Class a5 = a2[a3];
            if (a4 != a5) {
                return false;
            }
            n = ++a3;
        }
        return true;
    }

    public static float method2669(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block3: {
            try {
                a4 = a2.method309();
                if (a4 != null) break block3;
                return 0.0f;
            }
            catch (Throwable a5) {
                ReflectionUtil.method2654(a5, a, a2, a3);
                return 0.0f;
            }
        }
        return ((Float)a4.invoke(a, a3)).floatValue();
    }

    public static boolean method2670(Object a) {
        if (a == null) {
            return false;
        }
        Object a2 = ReflectionUtil.method2662(class491);
        if (a2 == null) {
            return false;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = a;
        Object a3 = ReflectionUtil.method2673(a2, class70864, objectArray);
        if (!(a3 instanceof Boolean)) {
            return false;
        }
        return (Boolean)a3;
    }

    public static boolean method2671(Class2177 a, Object ... a2) {
        Object a3 = ReflectionUtil.method2657(a, a2);
        if (a3 == null) {
            return false;
        }
        return ReflectionUtil.method2670(a3);
    }

    private static Object[] method2672(Object[] a) {
        int a2;
        if (a == null) {
            return new Class[0];
        }
        Object[] a3 = new Class[a.length];
        int n = a2 = 0;
        while (n < a3.length) {
            Object a4 = a[a2];
            if (a4 != null) {
                a3[a2] = a4.getClass();
            }
            n = ++a2;
        }
        return a3;
    }

    public static Object method2673(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block3: {
            try {
                a4 = a2.method309();
                if (a4 != null) break block3;
                return null;
            }
            catch (Throwable a5) {
                ReflectionUtil.method2654(a5, a, a2, a3);
                return null;
            }
        }
        Object a6 = a4.invoke(a, a3);
        return a6;
    }

    public static boolean method2674(Object a, Class708 a2, Object ... a3) {
        Method a4;
        block3: {
            boolean bl;
            try {
                a4 = a2.method309();
                if (a4 != null) break block3;
                bl = false;
            }
            catch (Throwable a5) {
                ReflectionUtil.method2654(a5, a, a2, a3);
                return false;
            }
            return bl;
        }
        return (Boolean)a4.invoke(a, a3);
    }
}

