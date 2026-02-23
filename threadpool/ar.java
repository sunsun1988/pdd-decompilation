package com.xunmeng.pinduoduo.threadpool;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes.dex */
public class ar extends aq {
    ar() {
        super(ThreadBiz.Reserved, null, 1, "Single-", ThreadType.SingleThread);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ar(ThreadBiz threadBiz) {
        super(threadBiz, null, 1, "Single-", ThreadType.BizSingleThread);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ar(SubThreadBiz subThreadBiz) {
        super(subThreadBiz.getParent(), subThreadBiz, 1, "Single-", ThreadType.BizSingleThread);
    }
}
