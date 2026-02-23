package com.xunmeng.pinduoduo.app;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.PddExecutor;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class o {
    private static void b(int i, PddExecutor pddExecutor) {
        for (int i2 = 0; i2 < i; i2++) {
            pddExecutor.execute(ThreadBiz.Startup, "ThreadPoolPreload#preloadInMainProcess", new Runnable() { // from class: com.xunmeng.pinduoduo.app.o.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        Logger.logI("ThreadPoolPreload", "error: " + e.toString(), "0");
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        com.xunmeng.pinduoduo.e.e.c("main_looper_5410", false);
        com.xunmeng.pinduoduo.e.c.a().putInt(com.pushsdk.a.d, 0);
        if (Build.VERSION.SDK_INT >= 21) {
            ThreadPool threadPool = ThreadPool.getInstance();
            b(4, threadPool.getComputeExecutor());
            b(4, threadPool.getIoExecutor());
            b(0, threadPool.getScheduledExecutor());
        }
    }
}
