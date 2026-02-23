package com.xunmeng.pinduoduo.oaid.proxy;

import com.xunmeng.pinduoduo.oaid.b;
import com.xunmeng.pinduoduo.oaid.interfaces.IThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ThreadPool {
    private static volatile IThreadPool impl;

    public static IThreadPool instance() {
        if (impl == null) {
            impl = (IThreadPool) b.a(IThreadPool.class);
        }
        return impl;
    }

    private ThreadPool() {
    }
}
