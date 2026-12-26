/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.entity;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLeashKnot;
import net.minecraft.entity.EntityList$EntityEggInfo;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityMinecartCommandBlock;
import net.minecraft.entity.ai.EntityMinecartMobSpawner;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.entity.item.EntityArmorStand;
import net.minecraft.entity.item.EntityBoat;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityEnderEye;
import net.minecraft.entity.item.EntityEnderPearl;
import net.minecraft.entity.item.EntityExpBottle;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.item.EntityFireworkRocket;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.item.EntityMinecart$EnumMinecartType;
import net.minecraft.entity.item.EntityMinecartChest;
import net.minecraft.entity.item.EntityMinecartEmpty;
import net.minecraft.entity.item.EntityMinecartFurnace;
import net.minecraft.entity.item.EntityMinecartHopper;
import net.minecraft.entity.item.EntityMinecartTNT;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityTNTPrimed;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.monster.EntityBlaze;
import net.minecraft.entity.monster.EntityCaveSpider;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.monster.EntityEndermite;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityGiantZombie;
import net.minecraft.entity.monster.EntityGuardian;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.monster.EntityMagmaCube;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.monster.EntitySilverfish;
import net.minecraft.entity.monster.EntitySkeleton;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.monster.EntitySnowman;
import net.minecraft.entity.monster.EntitySpider;
import net.minecraft.entity.monster.EntityWitch;
import net.minecraft.entity.monster.EntityZombie;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.entity.passive.EntityCow;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.entity.passive.EntityMooshroom;
import net.minecraft.entity.passive.EntityOcelot;
import net.minecraft.entity.passive.EntityPig;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntitySheep;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.projectile.EntityEgg;
import net.minecraft.entity.projectile.EntityLargeFireball;
import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.entity.projectile.EntitySmallFireball;
import net.minecraft.entity.projectile.EntitySnowball;
import net.minecraft.entity.projectile.EntityWitherSkull;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EntityList {
    private static final Map stringToClassMapping;
    private static final Map classToStringMapping;
    private static final Map idToClassMapping;
    public static final Map classToIDMapping;
    private static final Map stringToIDMapping;
    private static final Logger logger;
    private static final Map entityEggs;

    public void func_151514_a() {
        EntityList a;
        a();
    }

    public static List getEntityNameList() {
        Set a = stringToClassMapping.keySet();
        ArrayList a2 = Lists.newArrayList();
        for (String a3 : a) {
            if ((((Class)stringToClassMapping.get(a3)).getModifiers() & 0x400) == 1024) continue;
            a2.add(a3);
        }
        ArrayList arrayList = a2;
        arrayList.add("LightningBolt");
        return arrayList;
    }

    public static int getEntityID(Entity a) {
        Integer a2 = (Integer)idToClassMapping.get(a.getClass());
        if (a2 == null) {
            return 0;
        }
        return a2;
    }

    static {
        logger = LogManager.getLogger();
        stringToClassMapping = Maps.newHashMap();
        stringToIDMapping = Maps.newHashMap();
        entityEggs = Maps.newHashMap();
        idToClassMapping = Maps.newHashMap();
        classToStringMapping = Maps.newHashMap();
        classToIDMapping = Maps.newLinkedHashMap();
        EntityList.addMapping(EntityItem.class, "Item", 1);
        EntityList.addMapping(EntityXPOrb.class, "XPOrb", 2);
        EntityList.addMapping(EntityEgg.class, "ThrownEgg", 7);
        EntityList.addMapping(EntityLeashKnot.class, "LeashKnot", 8);
        EntityList.addMapping(EntityPainting.class, "Painting", 9);
        EntityList.addMapping(EntityArrow.class, "Arrow", 10);
        EntityList.addMapping(EntitySnowball.class, "Snowball", 11);
        EntityList.addMapping(EntityLargeFireball.class, "Fireball", 12);
        EntityList.addMapping(EntitySmallFireball.class, "SmallFireball", 13);
        EntityList.addMapping(EntityEnderPearl.class, "ThrownEnderpearl", 14);
        EntityList.addMapping(EntityEnderEye.class, "EyeOfEnderSignal", 15);
        EntityList.addMapping(EntityPotion.class, "ThrownPotion", 16);
        EntityList.addMapping(EntityExpBottle.class, "ThrownExpBottle", 17);
        EntityList.addMapping(EntityItemFrame.class, "ItemFrame", 18);
        EntityList.addMapping(EntityWitherSkull.class, "WitherSkull", 19);
        EntityList.addMapping(EntityTNTPrimed.class, "PrimedTnt", 20);
        EntityList.addMapping(EntityFallingBlock.class, "FallingSand", 21);
        EntityList.addMapping(EntityFireworkRocket.class, "FireworksRocketEntity", 22);
        EntityList.addMapping(EntityArmorStand.class, "ArmorStand", 30);
        EntityList.addMapping(EntityBoat.class, "Boat", 41);
        EntityList.addMapping(EntityMinecartEmpty.class, EntityMinecart$EnumMinecartType.COMMAND_BLOCK.getName(), 42);
        EntityList.addMapping(EntityMinecartChest.class, EntityMinecart$EnumMinecartType.SPAWNER.getName(), 43);
        EntityList.addMapping(EntityMinecartFurnace.class, EntityMinecart$EnumMinecartType.FURNACE.getName(), 44);
        EntityList.addMapping(EntityMinecartTNT.class, EntityMinecart$EnumMinecartType.HOPPER.getName(), 45);
        EntityList.addMapping(EntityMinecartHopper.class, EntityMinecart$EnumMinecartType.RIDEABLE.getName(), 46);
        EntityList.addMapping(EntityMinecartMobSpawner.class, EntityMinecart$EnumMinecartType.TNT.getName(), 47);
        EntityList.addMapping(EntityMinecartCommandBlock.class, EntityMinecart$EnumMinecartType.CHEST.getName(), 40);
        EntityList.addMapping(EntityLiving.class, "Mob", 48);
        EntityList.addMapping(EntityMob.class, "Monster", 49);
        EntityList.addMapping(EntityCreeper.class, "Creeper", 50, 894731, 0);
        EntityList.addMapping(EntitySkeleton.class, "Skeleton", 51, 0xC1C1C1, 0x494949);
        EntityList.addMapping(EntitySpider.class, "Spider", 52, 3419431, 11013646);
        EntityList.addMapping(EntityGiantZombie.class, "Giant", 53);
        EntityList.addMapping(EntityZombie.class, "Zombie", 54, 44975, 7969893);
        EntityList.addMapping(EntitySlime.class, "Slime", 55, 5349438, 8306542);
        EntityList.addMapping(EntityGhast.class, "Ghast", 56, 0xF9F9F9, 0xBCBCBC);
        EntityList.addMapping(EntityPigZombie.class, "PigZombie", 57, 15373203, 5009705);
        EntityList.addMapping(EntityEnderman.class, "Enderman", 58, 0x161616, 0);
        EntityList.addMapping(EntityCaveSpider.class, "CaveSpider", 59, 803406, 11013646);
        EntityList.addMapping(EntitySilverfish.class, "Silverfish", 60, 0x6E6E6E, 0x303030);
        EntityList.addMapping(EntityBlaze.class, "Blaze", 61, 16167425, 16775294);
        EntityList.addMapping(EntityMagmaCube.class, "LavaSlime", 62, 0x340000, 0xFCFC00);
        EntityList.addMapping(EntityDragon.class, "EnderDragon", 63);
        EntityList.addMapping(EntityWither.class, "WitherBoss", 64);
        EntityList.addMapping(EntityBat.class, "Bat", 65, 4996656, 986895);
        EntityList.addMapping(EntityWitch.class, "Witch", 66, 0x340000, 5349438);
        EntityList.addMapping(EntityEndermite.class, "Endermite", 67, 0x161616, 0x6E6E6E);
        EntityList.addMapping(EntityGuardian.class, "Guardian", 68, 5931634, 15826224);
        EntityList.addMapping(EntityPig.class, "Pig", 90, 15771042, 14377823);
        EntityList.addMapping(EntitySheep.class, "Sheep", 91, 0xE7E7E7, 0xFFB5B5);
        EntityList.addMapping(EntityCow.class, "Cow", 92, 4470310, 0xA1A1A1);
        EntityList.addMapping(EntityChicken.class, "Chicken", 93, 0xA1A1A1, 0xFF0000);
        EntityList.addMapping(EntitySquid.class, "Squid", 94, 2243405, 7375001);
        EntityList.addMapping(EntityWolf.class, "Wolf", 95, 0xD7D3D3, 13545366);
        EntityList.addMapping(EntityMooshroom.class, "MushroomCow", 96, 10489616, 0xB7B7B7);
        EntityList.addMapping(EntitySnowman.class, "SnowMan", 97);
        EntityList.addMapping(EntityOcelot.class, "Ozelot", 98, 15720061, 5653556);
        EntityList.addMapping(EntityIronGolem.class, "VillagerGolem", 99);
        EntityList.addMapping(EntityHorse.class, "EntityHorse", 100, 12623485, 0xEEE500);
        EntityList.addMapping(EntityRabbit.class, "Rabbit", 101, 10051392, 7555121);
        EntityList.addMapping(EntityVillager.class, "Villager", 120, 5651507, 12422002);
        EntityList.addMapping(EntityEnderCrystal.class, "EnderCrystal", 200);
    }

    public static Entity createEntityFromNBT(NBTTagCompound a, World a2) {
        Entity a3 = null;
        if ("Minecart".equals(a.getString("id"))) {
            NBTTagCompound nBTTagCompound = a;
            nBTTagCompound.setString("id", EntityMinecart$EnumMinecartType.byNetworkID(a.getInteger("Type")).getName());
            nBTTagCompound.removeTag("Type");
        }
        try {
            Class a4 = (Class)stringToClassMapping.get(a.getString("id"));
            if (a4 != null) {
                Class[] classArray = new Class[1];
                classArray[0] = World.class;
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                a3 = (Entity)a4.getConstructor(classArray).newInstance(objectArray);
            }
        }
        catch (Exception a5) {
            a5.printStackTrace();
        }
        if (a3 != null) {
            Entity entity = a3;
            entity.writeEntityToNBT(a);
            return entity;
        }
        logger.warn(new StringBuilder().insert(0, "Skipping Entity with id ").append(a.getString("id")).toString());
        return a3;
    }

    public static boolean isStringValidEntityName(String a) {
        if ("Player".equals(a) || EntityList.getEntityNameList().contains(a)) {
            return true;
        }
        return false;
    }

    public static Class getClassFromID(int a) {
        return (Class)entityEggs.get(a);
    }

    private static void addMapping(Class a, String a2, int a3, int a4, int a5) {
        EntityList.addMapping(a, a2, a3);
        classToIDMapping.put(a3, new EntityList$EntityEggInfo(a3, a4, a5));
    }

    public static int getIDFromString(String a) {
        Integer a2 = (Integer)classToStringMapping.get(a);
        if (a2 == null) {
            return 90;
        }
        return a2;
    }

    public static void method2369() {
    }

    public static Entity createEntityByName(String a, World a2) {
        Entity a3 = null;
        try {
            Class a4 = (Class)stringToClassMapping.get(a);
            if (a4 != null) {
                Class[] classArray = new Class[1];
                classArray[0] = World.class;
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                a3 = (Entity)a4.getConstructor(classArray).newInstance(objectArray);
            }
        }
        catch (Exception a5) {
            a5.printStackTrace();
        }
        return a3;
    }

    public static boolean isStringEntityName(Entity a, String a2) {
        String string;
        String a3 = EntityList.getEntityString(a);
        if (a3 == null && a instanceof EntityPlayer) {
            a3 = "Player";
            string = a2;
        } else {
            if (a3 == null && a instanceof EntityLightningBolt) {
                a3 = "LightningBolt";
            }
            string = a2;
        }
        return string.equals(a3);
    }

    private static void addMapping(Class a, String a2, int a3) {
        if (stringToClassMapping.containsKey(a2)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "ID is already registered: ").append(a2).toString());
        }
        if (entityEggs.containsKey(a3)) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "ID is already registered: ").append(a3).toString());
        }
        if (a3 == 0) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Cannot register to reserved id: ").append(a3).toString());
        }
        if (a == null) {
            throw new IllegalArgumentException(new StringBuilder().insert(0, "Cannot register null clazz for id: ").append(a3).toString());
        }
        stringToClassMapping.put(a2, a);
        stringToIDMapping.put(a, a2);
        entityEggs.put(a3, a);
        idToClassMapping.put(a, a3);
        classToStringMapping.put(a2, a3);
    }

    public static String getEntityString(Entity a) {
        return (String)stringToIDMapping.get(a.getClass());
    }

    public static Entity createEntityByID(int a, World a2) {
        Entity a3 = null;
        try {
            Class a4 = EntityList.getClassFromID(a);
            if (a4 != null) {
                Class[] classArray = new Class[1];
                classArray[0] = World.class;
                Object[] objectArray = new Object[1];
                objectArray[0] = a2;
                a3 = (Entity)a4.getConstructor(classArray).newInstance(objectArray);
            }
        }
        catch (Exception a5) {
            a5.printStackTrace();
        }
        if (a3 == null) {
            logger.warn(new StringBuilder().insert(0, "Skipping Entity with id ").append(a).toString());
        }
        return a3;
    }

    public static String getStringFromID(int a) {
        return (String)stringToIDMapping.get(EntityList.getClassFromID(a));
    }
}

