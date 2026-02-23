package com.xunmeng.pinduoduo.apm.common.thread;

import android.os.HandlerThread;
import android.os.Looper;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PapmThreadPool {
    private static volatile PapmThreadPool l;
    private PddHandler m;

    /* renamed from: a  reason: collision with root package name */
    public Map<Runnable, Runnable> f6553a = new ConcurrentHashMap();
    private final PddHandler n = ThreadPool.getInstance().getMainHandler(ThreadBiz.Papm);

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum PapmThreadBiz {
        Caton,
        Leak
    }

    public synchronized PddHandler h() {
        if (this.m == null) {
            this.m = ThreadPool.getInstance().newHandler(ThreadBiz.Papm, ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.PapmWorker).getLooper(), true);
        }
        return this.m;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool$3  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6556a;

        static {
            int[] iArr = new int[PapmThreadBiz.values().length];
            f6556a = iArr;
            try {
                iArr[PapmThreadBiz.Caton.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6556a[PapmThreadBiz.Leak.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static PapmThreadPool b() {
        if (l != null) {
            return l;
        }
        synchronized (PapmThreadPool.class) {
            if (l == null) {
                l = new PapmThreadPool();
            }
        }
        return l;
    }

    public void c(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        ThreadPool.getInstance().runNonBlockTask(SubThreadBiz.PapmWorker, "PapmThreadPool#apm_task_execute", runnable);
    }

    public void e(final Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool.1
            @Override // java.lang.Runnable
            public void run() {
                PapmThreadPool.this.f6553a.remove(runnable);
                PapmThreadPool.this.c(runnable);
            }
        };
        l.I(this.f6553a, runnable, runnable2);
        h().post("PapmThreadPool#workThread", runnable2);
    }

    public void f(final Runnable runnable, long j) {
        if (runnable == null) {
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.xunmeng.pinduoduo.apm.common.thread.PapmThreadPool.2
            @Override // java.lang.Runnable
            public void run() {
                PapmThreadPool.this.f6553a.remove(runnable);
                PapmThreadPool.this.c(runnable);
            }
        };
        l.I(this.f6553a, runnable, runnable2);
        h().postDelayed("PapmThreadPool#workThread", runnable2, j);
    }

    public void g(Runnable runnable) {
        Runnable remove;
        if (runnable != null && (remove = this.f6553a.remove(runnable)) != null) {
            h().removeCallbacks(remove);
        }
    }

    public HandlerThread k(PapmThreadBiz papmThreadBiz) {
        int b = l.b(AnonymousClass3.f6556a, papmThreadBiz.ordinal());
        if (b != 1) {
            if (b != 2) {
                return ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.PapmWorker);
            }
            return ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.PapmLeak);
        }
        return ThreadPool.getInstance().obtainSubBizHandlerThread(SubThreadBiz.PapmCaton);
    }

    private PapmThreadPool() {
    }

    public PddHandler i(Looper looper) {
        return ThreadPool.getInstance().newHandler(ThreadBiz.Papm, looper, true);
    }

    public PddHandler j(Looper looper, PddHandler.b bVar) {
        return ThreadPool.getInstance().newHandler(ThreadBiz.Papm, looper, bVar, true);
    }

    public PddHandler d() {
        return this.n;
    }
}
