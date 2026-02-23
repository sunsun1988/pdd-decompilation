package com.xunmeng.pinduoduo.threadpool;

import java.util.concurrent.Callable;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public abstract class i<V> extends as implements Callable<V> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public i(ThreadBiz threadBiz, TaskPriority taskPriority, String str, q qVar, ThreadType threadType) {
        super(threadBiz, taskPriority, str, qVar, threadType);
    }
}
