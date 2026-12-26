/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.Agent
 *  com.mojang.authlib.UserType
 *  com.mojang.authlib.exceptions.AuthenticationException
 *  com.mojang.authlib.exceptions.AuthenticationUnavailableException
 *  com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService
 *  com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication
 */
package today.flux.misc;

import com.mojang.authlib.Agent;
import com.mojang.authlib.UserType;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.exceptions.AuthenticationUnavailableException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import net.minecraft.util.Session;
import today.flux.Flux;
import today.flux.misc.Class1636;
import today.flux.utility.Wrapper;

public class Class1156 {
    public static String method443(String a, String a2) {
        YggdrasilUserAuthentication a3;
        System.out.println(new StringBuilder().insert(0, "Logging in with [").append(a).append(":********]").toString());
        YggdrasilUserAuthentication yggdrasilUserAuthentication = a3 = (YggdrasilUserAuthentication)new YggdrasilAuthenticationService(Proxy.NO_PROXY, "").createUserAuthentication(Agent.MINECRAFT);
        yggdrasilUserAuthentication.setUsername(a);
        yggdrasilUserAuthentication.setPassword(a2);
        try {
            a3.logIn();
            Wrapper.mc.setSession(new Session(a3.getSelectedProfile().getName(), a3.getSelectedProfile().getId().toString(), a3.getAuthenticatedToken(), UserType.MOJANG.getName()));
            Class1636.method1554();
            String[] stringArray = new String[2];
            stringArray[0] = a;
            stringArray[1] = a2;
            Flux.array = stringArray;
            return null;
        }
        catch (AuthenticationUnavailableException a4) {
            return "Cannot contact authentication server!";
        }
        catch (AuthenticationException a5) {
            if (a5.getMessage().contains("Invalid username or password.") || a5.getMessage().toLowerCase().contains("account migrated")) {
                return "Wrong password!";
            }
            return "Cannot contact authentication server!";
        }
        catch (NullPointerException a6) {
            return "Wrong password!";
        }
    }

    public static String method444(String a) {
        return a.replaceAll("\\p{C}", "");
    }

    public static void method445(String a, String a2, String a3, String a4) {
        System.out.println(new StringBuilder().insert(0, "Logging in with :").append(a).toString());
        try {
            Wrapper.mc.setSession(new Session(a2, a3, a, UserType.MOJANG.getName()));
            return;
        }
        catch (Exception a5) {
            a5.printStackTrace();
            return;
        }
    }

    public static String method446(String a) {
        int n;
        StackTraceElement stackTraceElement = new LinkageError().getStackTrace()[1];
        String string = new StringBuffer(stackTraceElement.getMethodName()).insert(0, stackTraceElement.getClassName()).toString();
        int n2 = a.length();
        int n3 = n2 - 1;
        char[] cArray = new char[n2];
        int n4 = (2 ^ 5) << 4 ^ (2 << 2 ^ 1);
        int cfr_ignored_0 = 2 << 3 ^ 3;
        int n5 = (2 ^ 5) << 3 ^ 2;
        int n6 = n = string.length() - 1;
        int n7 = n3;
        String string2 = string;
        while (n7 >= 0) {
            int n8 = n3--;
            cArray[n8] = (char)(n5 ^ (a.charAt(n8) ^ string2.charAt(n)));
            if (n3 < 0) break;
            int n9 = n3--;
            char c = cArray[n9] = (char)(n4 ^ (a.charAt(n9) ^ string2.charAt(n)));
            if (--n < 0) {
                n = n6;
            }
            n7 = n3;
        }
        return new String(cArray);
    }

    public static void method447(String a) {
        Wrapper.mc.setSession(new Session(a, "", "", UserType.MOJANG.getName()));
    }

    public static Session method448(String a, String a2) {
        YggdrasilUserAuthentication a3;
        System.out.println(new StringBuilder().insert(0, "Logging in with [").append(a).append(":********]").toString());
        YggdrasilUserAuthentication yggdrasilUserAuthentication = a3 = (YggdrasilUserAuthentication)new YggdrasilAuthenticationService(Proxy.NO_PROXY, "").createUserAuthentication(Agent.MINECRAFT);
        yggdrasilUserAuthentication.setUsername(a);
        yggdrasilUserAuthentication.setPassword(a2);
        try {
            a3.logIn();
            return new Session(a3.getSelectedProfile().getName(), a3.getSelectedProfile().getId().toString(), a3.getAuthenticatedToken(), UserType.MOJANG.getName());
        }
        catch (AuthenticationUnavailableException authenticationUnavailableException) {
        }
        catch (AuthenticationException authenticationException) {
        }
        catch (NullPointerException nullPointerException) {
            // empty catch block
        }
        return null;
    }

    public Class1156() {
        Class1156 a;
    }
}

