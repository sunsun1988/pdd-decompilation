package com.xunmeng.pinduoduo.effect.foundation;

import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah implements com.xunmeng.effect_core_api.foundation.z {
    private static volatile PddHandler c;

    @Override // com.xunmeng.effect_core_api.foundation.z
    public PddHandler b() {
        if (c == null) {
            synchronized (this) {
                if (c == null) {
                    c = ThreadPool.getInstance().newMainHandler(ThreadBiz.Effect);
                }
            }
        }
        return c;
    }

    @Override // com.xunmeng.effect_core_api.foundation.z
    public PddHandler a() {
        return ThreadPool.getInstance().newMainHandler(ThreadBiz.Effect);
    }
}
