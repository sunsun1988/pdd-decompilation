package com.xunmeng.pinduoduo.threadpool;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public abstract class ap extends as implements an {
    @Override // com.xunmeng.pinduoduo.threadpool.an
    public String getSubName() {
        return ao.a(this);
    }

    @Override // com.xunmeng.pinduoduo.threadpool.an
    public boolean isNoLog() {
        return ao.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ap(ThreadBiz threadBiz, TaskPriority taskPriority, String str, q qVar, ThreadType threadType) {
        super(threadBiz, taskPriority, str, qVar, threadType);
    }
}
