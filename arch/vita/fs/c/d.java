package com.xunmeng.pinduoduo.arch.vita.fs.c;

import android.os.SystemClock;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d implements a {
    private final File i;
    private volatile int j = 0;
    private volatile int k = 0;
    private FileLock l;
    private FileLock m;

    private void n() {
        FileChannel fileChannel = null;
        try {
            fileChannel = new FileInputStream(this.i).getChannel();
            this.l = fileChannel.lock(0L, Long.MAX_VALUE, true);
        } catch (Throwable th) {
            Logger.e("Vita.ReentrantFileLock", "doLockRead", th);
            com.aimi.android.common.util.g.d(fileChannel);
        }
    }

    private boolean o() {
        FileChannel fileChannel = null;
        try {
            fileChannel = new FileInputStream(this.i).getChannel();
            FileLock tryLock = fileChannel.tryLock(0L, Long.MAX_VALUE, true);
            if (tryLock != null && tryLock.isValid()) {
                this.l = tryLock;
                return true;
            }
            return false;
        } catch (Exception e) {
            Logger.e("Vita.ReentrantFileLock", "doTryLockRead", e);
            com.aimi.android.common.util.g.d(fileChannel);
            return false;
        }
    }

    private void q() {
        FileChannel fileChannel = null;
        try {
            fileChannel = new FileOutputStream(this.i).getChannel();
            this.m = fileChannel.lock();
        } catch (Exception e) {
            Logger.e("Vita.ReentrantFileLock", "doLockWrite", e);
            com.aimi.android.common.util.g.d(fileChannel);
        }
    }

    private boolean r() {
        FileChannel fileChannel = null;
        try {
            fileChannel = new FileOutputStream(this.i).getChannel();
            FileLock tryLock = fileChannel.tryLock();
            if (tryLock != null && tryLock.isValid()) {
                this.m = tryLock;
                return true;
            }
            return false;
        } catch (Exception e) {
            Logger.e("Vita.ReentrantFileLock", "doTryLockWrite", e);
            com.aimi.android.common.util.g.d(fileChannel);
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public synchronized void a() {
        if (this.j == 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072wc\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            n();
            this.j++;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072wd\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            return;
        }
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072wF\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        this.j++;
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072wd\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public synchronized void c() {
        if (this.j == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072AF\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Bm\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else if (this.j == 1 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Bn\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            p();
            this.j--;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Bm\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072BZ\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            this.j--;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Bm\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public synchronized void d() {
        if (this.j == 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072zr\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            q();
            this.k++;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072zs\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else if (this.j > 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072zt\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            p();
            q();
            this.k++;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072zs\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072A6\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            this.k++;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072zs\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public synchronized void f() {
        if (this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072D4\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072DB\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else if (this.k > 1) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Eb\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            this.k--;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072DB\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else if (this.j > 0 && this.k == 1) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Fg\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            s();
            n();
            this.k--;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072DB\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        } else {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072Go\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            s();
            this.k--;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072DB\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        }
    }

    public synchronized boolean g() {
        if (this.j == 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072wI\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            if (o()) {
                this.j++;
                Logger.logV(com.pushsdk.a.d, "\u0005\u00072xd\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
                return true;
            }
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072xd\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            return false;
        }
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072xh\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        this.j++;
        Logger.logV(com.pushsdk.a.d, "\u0005\u00072xd\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
        return true;
    }

    public synchronized boolean h() {
        if (this.j == 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072xU\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            if (r()) {
                this.k++;
                Logger.logV(com.pushsdk.a.d, "\u0005\u00072ys\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
                return true;
            }
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072ys\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            return false;
        } else if (this.j > 0 && this.k == 0) {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072yw\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            return false;
        } else {
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072yU\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            this.k++;
            Logger.logV(com.pushsdk.a.d, "\u0005\u00072ys\u0005\u0007%d\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(this.j), t(), Integer.valueOf(this.k), u());
            return true;
        }
    }

    private void p() {
        try {
            FileLock fileLock = this.l;
            if (fileLock != null && fileLock.isValid()) {
                this.l.release();
                com.aimi.android.common.util.g.d(this.l.channel());
            }
        } catch (Exception e) {
            Logger.e("Vita.ReentrantFileLock", "doUnlockRead", e);
            com.aimi.android.common.util.g.d(this.l.channel());
        }
    }

    private void s() {
        try {
            FileLock fileLock = this.m;
            if (fileLock != null && fileLock.isValid()) {
                this.m.release();
                com.aimi.android.common.util.g.d(this.m.channel());
            }
        } catch (Exception e) {
            com.aimi.android.common.util.g.d(this.m.channel());
            Logger.e("Vita.ReentrantFileLock", "doUnlockWrite", e);
        }
    }

    private String t() {
        boolean z;
        FileLock fileLock = this.l;
        if (fileLock != null && fileLock.isValid()) {
            z = true;
        } else {
            z = false;
        }
        return String.valueOf(z);
    }

    private String u() {
        boolean z;
        FileLock fileLock = this.m;
        if (fileLock != null && fileLock.isValid()) {
            z = true;
        } else {
            z = false;
        }
        return String.valueOf(z);
    }

    public d(File file) {
        this.i = file;
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            try {
                StorageApi.a(file, "com.xunmeng.pinduoduo.arch.vita.fs.c.d_0");
            } catch (IOException e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public boolean b(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        while (SystemClock.uptimeMillis() - uptimeMillis < j) {
            if (g()) {
                return true;
            }
            try {
                Thread.sleep(200L);
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.fs.c.a
    public boolean e(long j) {
        long uptimeMillis = SystemClock.uptimeMillis();
        while (SystemClock.uptimeMillis() - uptimeMillis < j) {
            if (h()) {
                return true;
            }
            try {
                Thread.sleep(200L);
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
