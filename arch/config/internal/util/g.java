package com.xunmeng.pinduoduo.arch.config.internal.util;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {
    private final String e;
    private FileChannel f = null;
    private FileLock g = null;

    private static void h(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public void b() {
        try {
            FileChannel channel = new FileOutputStream(new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT), this.e), true).getChannel();
            this.f = channel;
            FileLock tryLock = channel.tryLock();
            this.g = tryLock;
            if (tryLock == null || !tryLock.isValid()) {
                Logger.logE("PinRC.FileLockHelper", "createProcessLockNotWait file has locked: " + this.e, "0");
            }
        } catch (Exception e) {
            Logger.e("PinRC.FileLockHelper", "createProcessLockNotWait exception: ", e);
            h(this.f);
        }
    }

    public boolean c() {
        try {
            try {
                FileLock fileLock = this.g;
                if (fileLock != null) {
                    fileLock.release();
                }
                h(this.f);
                return true;
            } catch (Exception e) {
                Logger.e("PinRC.FileLockHelper", "release lock failed", e);
                h(this.f);
                return false;
            }
        } catch (Throwable th) {
            h(this.f);
            throw th;
        }
    }

    public boolean d() {
        FileLock fileLock = this.g;
        if (fileLock != null && fileLock.isValid()) {
            return true;
        }
        return false;
    }

    public g(String str) {
        this.e = str;
    }

    public void a() {
        try {
            FileChannel channel = new FileOutputStream(new File(com.xunmeng.pinduoduo.sensitive_api.storage.l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT), this.e), true).getChannel();
            this.f = channel;
            this.g = channel.lock();
        } catch (Exception e) {
            Logger.e("PinRC.FileLockHelper", "createProcessLock exception: ", e);
            com.xunmeng.pinduoduo.arch.config.i.c(ErrorCode.CreateProcessLockFail.code, com.xunmeng.pinduoduo.aop_defensor.l.s(e));
            h(this.f);
        }
    }
}
