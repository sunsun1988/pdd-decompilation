package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static void a(String str, Runnable runnable) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.FAS).post(str, runnable);
    }

    public static void b(String str, Runnable runnable, long j) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.FAS).postDelayed(str, runnable, j);
    }

    public static void c(Runnable runnable) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.FAS).removeCallbacks(runnable);
    }
}
