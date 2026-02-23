package com.xunmeng.pinduoduo.threadpool;

import android.os.Looper;
import android.view.Choreographer;
import com.xunmeng.pinduoduo.threadpool.ad;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class af implements ad {
    private final Choreographer b = Choreographer.getInstance();
    private final ThreadType c;
    private ag d;

    @Override // com.xunmeng.pinduoduo.threadpool.ad
    public ad.b a(ThreadBiz threadBiz, String str, String str2, Choreographer.FrameCallback frameCallback) {
        ag agVar = this.d;
        if (agVar == null) {
            this.d = new ag(threadBiz, str, str2, frameCallback, this.c);
        } else {
            agVar.c(threadBiz, str, str2, frameCallback, this.c);
        }
        this.b.postFrameCallback(this.d);
        return this.d;
    }

    af() {
        ThreadType threadType = ThreadType.BizHandlerThread;
        Looper myLooper = Looper.myLooper();
        if (Looper.getMainLooper() == myLooper) {
            threadType = ThreadType.MainThread;
        } else if (myLooper != null) {
            String name = myLooper.getThread().getName();
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(name, ThreadBiz.Reserved.getShortName() + "#HT")) {
                threadType = ThreadType.WorkerHandlerThread;
            }
        }
        this.c = threadType;
    }
}
