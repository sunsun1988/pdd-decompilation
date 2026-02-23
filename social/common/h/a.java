package com.xunmeng.pinduoduo.social.common.h;

import android.os.Looper;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void c(Runnable runnable) {
        a(runnable, "HandlerUtil#Default");
    }

    public static void a(Runnable runnable, String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, str, runnable);
        }
    }

    public static void b(Runnable runnable, String str) {
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, str, runnable);
    }

    public static boolean d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }
}
