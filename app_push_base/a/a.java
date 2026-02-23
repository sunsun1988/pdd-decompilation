package com.xunmeng.pinduoduo.app_push_base.a;

import android.os.Handler;
import android.os.HandlerThread;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_push_base.utils.ThreadCheckUtils;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final HashMap<String, HandlerThread> e;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_push_base.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0416a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f7709a = new a();
    }

    public HandlerThread b(String str) {
        return c(str, true);
    }

    public synchronized HandlerThread c(String str, boolean z) {
        HandlerThread handlerThread;
        handlerThread = (HandlerThread) l.L(this.e, str);
        if (handlerThread == null) {
            handlerThread = ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.CsPush, z);
            l.K(this.e, str, handlerThread);
        }
        if (z && !handlerThread.isAlive()) {
            handlerThread.start();
        }
        return handlerThread;
    }

    private a() {
        this.e = new HashMap<>();
    }

    public Handler d(String str) {
        return ThreadCheckUtils.getNewHandler(b(str).getLooper());
    }

    public static a a() {
        return C0416a.f7709a;
    }
}
