package com.xunmeng.pinduoduo.timeline.moment_detail;

import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;

/* loaded from: classes6.dex */
public final /* synthetic */ class z implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    static final com.xunmeng.pinduoduo.arch.foundation.a.a b = new z();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        HandlerBuilder.getMainHandler(ThreadBiz.PXQ).removeCallbacks((Runnable) obj);
    }

    private z() {
    }
}
