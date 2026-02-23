package com.xunmeng.pinduoduo.av;

import com.xunmeng.pinduoduo.threadpool.PddExecutor;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private final ThreadBiz c;
    private final PddExecutor d;

    public <Params, Result> void a(a<Params, Result> aVar, Params... paramsArr) {
        b(true, aVar, paramsArr);
    }

    public <Params, Result> void b(boolean z, a<Params, Result> aVar, Params... paramsArr) {
        aVar.A(z, this.c, this.d, paramsArr);
    }

    public b(ThreadBiz threadBiz) {
        this(threadBiz, ThreadPool.getInstance().obtainIoExecutor());
    }

    public b(ThreadBiz threadBiz, PddExecutor pddExecutor) {
        this.c = threadBiz;
        this.d = pddExecutor;
    }
}
