package com.xunmeng.pinduoduo.threadpool.v2;

import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.threadpool.ao;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public abstract class f extends g implements an {
    @Override // com.xunmeng.pinduoduo.threadpool.an
    public boolean isNoLog() {
        return ao.b(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.threadpool.v2.g
    public void f(ThreadBiz threadBiz, String str, ThreadType threadType) {
        super.f(threadBiz, str, threadType);
    }
}
