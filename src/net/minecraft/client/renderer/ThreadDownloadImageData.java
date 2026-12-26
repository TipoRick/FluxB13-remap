/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.apache.logging.log4j.LogManager
 *  org.apache.logging.log4j.Logger
 */
package net.minecraft.client.renderer;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import javax.imageio.ImageIO;
import net.minecraft.client.renderer.IImageBuffer;
import net.minecraft.client.renderer.texture.SimpleTexture;
import net.minecraft.client.renderer.texture.TextureUtil;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public class ThreadDownloadImageData
extends SimpleTexture {
    private Thread imageThread;
    private static final Logger logger;
    private BufferedImage bufferedImage;
    private static final AtomicInteger threadDownloadCounter;
    private final IImageBuffer imageBuffer;
    private boolean textureUploaded;
    private final File cacheFile;
    private final String imageUrl;
    public Boolean boolean;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void loadTexture(IResourceManager a) throws IOException {
        ThreadDownloadImageData a2;
        if (a2.bufferedImage == null && a2.boolean != null) {
            super.loadTexture(a);
        }
        if (a2.imageThread == null) {
            if (a2.cacheFile != null && a2.cacheFile.isFile()) {
                Object[] objectArray = new Object[1];
                objectArray[0] = a2.cacheFile;
                logger.debug("Loading http texture from local cache ({})", objectArray);
                try {
                    ThreadDownloadImageData threadDownloadImageData;
                    ThreadDownloadImageData threadDownloadImageData2 = a2;
                    threadDownloadImageData2.bufferedImage = ImageIO.read(threadDownloadImageData2.cacheFile);
                    if (threadDownloadImageData2.imageBuffer != null) {
                        ThreadDownloadImageData threadDownloadImageData3 = a2;
                        threadDownloadImageData3.setBufferedImage(a2.imageBuffer.parseUserSkin(threadDownloadImageData3.bufferedImage));
                    }
                    threadDownloadImageData.boolean = (threadDownloadImageData = a2).bufferedImage != null;
                    return;
                }
                catch (IOException a3) {
                    logger.error(new StringBuilder().insert(0, "Couldn't load skin ").append(a2.cacheFile).toString(), (Throwable)a3);
                    a2.<clinit>();
                    return;
                }
            }
            a2.<clinit>();
        }
    }

    private void checkTextureUploaded() {
        ThreadDownloadImageData a;
        if (!a.textureUploaded && a.bufferedImage != null) {
            if (a.boolean != null) {
                a();
            }
            TextureUtil.uploadTextureImage(super.getGlTextureId(), a.bufferedImage);
            a.textureUploaded = true;
        }
    }

    public static File access$100(ThreadDownloadImageData a) {
        return a.cacheFile;
    }

    public static BufferedImage getBufferedImage(ThreadDownloadImageData a) {
        return a.bufferedImage;
    }

    /*
     * WARNING - void declaration
     */
    public ThreadDownloadImageData(File file, String string, ResourceLocation resourceLocation, IImageBuffer iImageBuffer) {
        void a;
        void a2;
        void a3;
        ThreadDownloadImageData a4;
        ThreadDownloadImageData threadDownloadImageData = a4;
        ThreadDownloadImageData threadDownloadImageData2 = a4;
        super((ResourceLocation)a3);
        threadDownloadImageData2.boolean = null;
        threadDownloadImageData2.cacheFile = a2;
        threadDownloadImageData.imageUrl = a;
        threadDownloadImageData.imageBuffer = iImageBuffer;
    }

    public static void loadTextureFromServer() {
        logger = LogManager.getLogger();
        threadDownloadCounter = new AtomicInteger(0);
    }

    public static Logger access$200() {
        return logger;
    }

    public static String access$000(ThreadDownloadImageData a) {
        return a.imageUrl;
    }

    @Override
    public int getGlTextureId() {
        ThreadDownloadImageData a;
        ThreadDownloadImageData threadDownloadImageData = a;
        threadDownloadImageData.checkTextureUploaded();
        return super.getGlTextureId();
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

    public static IImageBuffer access$300(ThreadDownloadImageData a) {
        return a.imageBuffer;
    }

    public void setBufferedImage(BufferedImage a) {
        ThreadDownloadImageData a2;
        a2.bufferedImage = a;
        if (a2.imageBuffer != null) {
            a2.imageBuffer.skinAvailable();
        }
        a2.boolean = a2.bufferedImage != null;
    }
}

