package com.xunmeng.pinduoduo.wallet.common.util;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q {
    public static void a(String str, Runnable runnable) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Wallet).post(str, runnable);
    }

    public static void b(String str, Runnable runnable, long j) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Wallet).postDelayed(str, runnable, j);
    }

    public static void c(Runnable runnable) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Wallet).removeCallbacks(runnable);
    }
}
