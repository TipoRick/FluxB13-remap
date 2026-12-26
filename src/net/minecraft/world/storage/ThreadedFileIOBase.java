/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package net.minecraft.world.storage;

import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import net.minecraft.world.storage.IThreadedFileIO;

public class ThreadedFileIOBase
implements Runnable {
    private List threadedIOQueue;
    private volatile long writeQueuedCounter;
    private static final ThreadedFileIOBase threadedIOInstance;
    private volatile long savedIOCounter;
    private volatile boolean isThreadWaiting;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ThreadedFileIOBase() {
        ThreadedFileIOBase a;
        int a2;
        int n = a2 = 0;
        while (n < a.threadedIOQueue.size()) {
            block8: {
                long l;
                if (!((IThreadedFileIO)a.threadedIOQueue.get(a2)).writeNextIO()) {
                    a.threadedIOQueue.remove(a2);
                    --a2;
                    ++a.savedIOCounter;
                }
                try {
                    l = a.isThreadWaiting ? 0L : 10L;
                }
                catch (InterruptedException a3) {
                    a3.printStackTrace();
                    break block8;
                }
                {
                    Thread.sleep(l);
                }
            }
            n = ++a2;
        }
        if (a.threadedIOQueue.isEmpty()) {
            try {
                Thread.sleep(25L);
                return;
            }
            catch (InterruptedException a4) {
                a4.printStackTrace();
            }
        }
    }

    @Override
    public void run() {
        ThreadedFileIOBase a;
        ThreadedFileIOBase threadedFileIOBase = a;
        while (true) {
            threadedFileIOBase();
            threadedFileIOBase = a;
        }
    }

    public void processQueue() throws InterruptedException {
        ThreadedFileIOBase a;
        ThreadedFileIOBase threadedFileIOBase = a;
        a.isThreadWaiting = true;
        while (threadedFileIOBase.writeQueuedCounter != a.savedIOCounter) {
            Thread.sleep(10L);
            threadedFileIOBase = a;
        }
        a.isThreadWaiting = false;
    }

    private void waitForFinish() {
        ThreadedFileIOBase a;
        a();
        a.threadedIOQueue = Collections.synchronizedList(Lists.newArrayList());
        Thread thread = new Thread(a, "File IO Thread");
        thread.setPriority(1);
        thread.start();
    }

    static {
        ThreadedFileIOBase threadedFileIOBase;
        threadedFileIOBase.waitForFinish();
        threadedIOInstance = threadedFileIOBase;
    }

    public static ThreadedFileIOBase getThreadedIOInstance() {
        return threadedIOInstance;
    }

    public void queueIO(IThreadedFileIO a) {
        ThreadedFileIOBase a2;
        if (!a2.threadedIOQueue.contains(a)) {
            ThreadedFileIOBase threadedFileIOBase = a2;
            ++threadedFileIOBase.writeQueuedCounter;
            threadedFileIOBase.threadedIOQueue.add(a);
        }
    }
}

