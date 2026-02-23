package com.xunmeng.pinduoduo.common.upload.a;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.PddExecutor;
import com.xunmeng.pinduoduo.threadpool.SmartExecutor;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private int g = 0;
    private final Object h = new Object();
    private SmartExecutor i;
    private PddExecutor j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final b f13814a = new b();
    }

    public boolean e() {
        synchronized (this.h) {
            int i = this.g;
            if (i < 2) {
                this.g = i + 1;
                return true;
            }
            return false;
        }
    }

    public void f() {
        synchronized (this.h) {
            this.g--;
        }
    }

    public void b() {
        this.j = ThreadPool.getInstance().obtainSubExecutor(SubThreadBiz.GalerieUpload);
        this.i = ThreadPool.getInstance().getSmartExecutor(SubThreadBiz.GalerieUpload);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073cS", "0");
    }

    public void c(String str, Runnable runnable) {
        if (com.xunmeng.pinduoduo.common.upload.a.a.o().H()) {
            this.j.execute(ThreadBiz.Network, "GalerieThreadManager#executeUploadTask", runnable);
        } else {
            this.i.execute(str, runnable);
        }
    }

    public void d(Runnable runnable) {
        ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.GaleriePartTask, "GalerieThreadManager#executeParallelPartTask", runnable);
    }

    public static b a() {
        return a.f13814a;
    }
}
