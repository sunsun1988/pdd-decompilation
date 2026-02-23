package com.xunmeng.pinduoduo.effect.e_component.c.b;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d implements com.xunmeng.effect_core_api.a.a {
    @Override // com.xunmeng.effect_core_api.a.a
    public void a(Runnable runnable, String str) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Effect).post("UIThreadExecutor", runnable);
    }
}
