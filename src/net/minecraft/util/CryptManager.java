/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.util;

import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CryptManager {
    private static final Logger LOGGER;

    /*
     * WARNING - void declaration
     */
    private static byte[] digestOperation(String a, byte[] ... a2) {
        try {
            int n;
            MessageDigest a3 = MessageDigest.getInstance(a);
            byte[][] byArray = a2;
            int n2 = a2.length;
            int n3 = n = 0;
            while (n3 < n2) {
                void a4;
                byte[] byArray2 = byArray[n];
                a3.update((byte[])a4);
                n3 = ++n;
            }
        }
        catch (NoSuchAlgorithmException a5) {
            a5.printStackTrace();
            return null;
        }
        return a3.digest();
    }

    public static KeyPair generateKeyPair() {
        try {
            KeyPairGenerator a = KeyPairGenerator.getInstance("RSA");
            a.initialize(1024);
            return a.generateKeyPair();
        }
        catch (NoSuchAlgorithmException a) {
            a.printStackTrace();
            LOGGER.error("Key pair generation failed!");
            return null;
        }
    }

    public static SecretKey decryptSharedKey(PrivateKey a, byte[] a2) {
        return new SecretKeySpec(CryptManager.encryptData(a, a2), "AES");
    }

    public static SecretKey createNewSharedKey() {
        try {
            KeyGenerator a = KeyGenerator.getInstance("AES");
            a.init(128);
            return a.generateKey();
        }
        catch (NoSuchAlgorithmException a) {
            throw new Error(a);
        }
    }

    public static Cipher createNetCipherInstance(int a, Key a2) {
        try {
            Cipher a3 = Cipher.getInstance("AES/CFB8/NoPadding");
            Key key = a2;
            Key key2 = a2;
            a3.init(a, key2, new IvParameterSpec(key2.getEncoded()));
            return a3;
        }
        catch (GeneralSecurityException a4) {
            throw new RuntimeException(a4);
        }
    }

    public static byte[] getServerIdHash(String a, PublicKey a2, SecretKey a3) {
        try {
            byte[][] byArrayArray = new byte[3][];
            byArrayArray[0] = a.getBytes("ISO_8859_1");
            byArrayArray[1] = a3.getEncoded();
            byArrayArray[2] = a2.getEncoded();
            return CryptManager.digestOperation("SHA-1", byArrayArray);
        }
        catch (UnsupportedEncodingException a4) {
            a4.printStackTrace();
            return null;
        }
    }

    public static byte[] encryptData(Key a, byte[] a2) {
        return CryptManager.cipherOperation(2, a, a2);
    }

    private static byte[] cipherOperation(int a, Key a2, byte[] a3) {
        try {
            return CryptManager.createTheCipherInstance(a, a2.getAlgorithm(), a2).doFinal(a3);
        }
        catch (IllegalBlockSizeException a4) {
            a4.printStackTrace();
        }
        catch (BadPaddingException a5) {
            a5.printStackTrace();
        }
        LOGGER.error("Cipher data failed!");
        return null;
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

    private static Cipher createTheCipherInstance(int a, String a2, Key a3) {
        try {
            Cipher a4 = Cipher.getInstance(a2);
            a4.init(a, a3);
            return a4;
        }
        catch (InvalidKeyException a5) {
            a5.printStackTrace();
        }
        catch (NoSuchAlgorithmException a6) {
            a6.printStackTrace();
        }
        catch (NoSuchPaddingException a7) {
            a7.printStackTrace();
        }
        LOGGER.error("Cipher creation failed!");
        return null;
    }

    public static byte[] decryptData(Key a, byte[] a2) {
        return CryptManager.cipherOperation(1, a, a2);
    }

    public static PublicKey decodePublicKey(byte[] a) {
        try {
            X509EncodedKeySpec a2 = new X509EncodedKeySpec(a);
            return KeyFactory.getInstance("RSA").generatePublic(a2);
        }
        catch (NoSuchAlgorithmException a2) {
        }
        catch (InvalidKeySpecException a2) {
            // empty catch block
        }
        LOGGER.error("Public key reconstitute failed!");
        return null;
    }

    static {
        LOGGER = LogManager.getLogger();
    }
}

