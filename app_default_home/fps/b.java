package com.xunmeng.pinduoduo.app_default_home.fps;

import android.os.Build;
import android.view.Choreographer;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.fps.f;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private f h;
    private Choreographer i;
    private int j;
    private int k;
    private int l;
    private long m;
    private long n;
    private final Map<String, String> o = new HashMap();
    private final Map<String, Long> p = new HashMap();
    private final Map<String, Float> q = new HashMap();
    private final f.a r = new f.a(this) { // from class: com.xunmeng.pinduoduo.app_default_home.fps.c
        private final b b;

        @Override // com.xunmeng.pinduoduo.app_default_home.fps.f.a
        public void a() {
            this.b.f();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static b f7221a = new b();
    }

    private void s(int i, long j) {
        float f = i / (((float) j) / 1000.0f);
        l.I(this.q, "average_fps", Float.valueOf(f));
        PLog.logI("PddHome.FPS.CANARY", "fps average:" + f, "0");
    }

    private void t() {
        ITracker.PMMReport().customReport(new c.a().q(70010L).n(this.o).o(this.p).p(this.q).v());
        PLog.logI("PddHome.FPS.CANARY", "fps result: details: " + this.o.toString() + ", longDataMap: " + this.p.toString() + ", floatDataMap: " + this.q.toString(), "0");
    }

    public void b(String str) {
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.i == null) {
                this.i = Choreographer.getInstance();
            }
            if (this.h == null) {
                f fVar = new f();
                this.h = fVar;
                fVar.a(this.r);
            }
            this.o.clear();
            this.p.clear();
            this.q.clear();
            this.k = 0;
            l.I(this.o, BaseFragment.EXTRA_KEY_SCENE, str);
            this.i.postFrameCallback(this.h);
        }
    }

    public void c() {
        if (Build.VERSION.SDK_INT >= 16) {
            Choreographer choreographer = this.i;
            if (choreographer != null) {
                choreographer.removeFrameCallback(this.h);
            }
            this.i = null;
            final long currentTimeMillis = System.currentTimeMillis() - this.m;
            ThreadPool.getInstance().computeTask(ThreadBiz.Home, "FpsCanary#calculateFps", new Runnable(this, currentTimeMillis) { // from class: com.xunmeng.pinduoduo.app_default_home.fps.d

                /* renamed from: a  reason: collision with root package name */
                private final b f7222a;
                private final long b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7222a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7222a = this;
                    this.b = currentTimeMillis;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(long j) {
        s(this.k, j);
        t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        if (this.k == 0) {
            this.l = 0;
            long currentTimeMillis = System.currentTimeMillis();
            this.m = currentTimeMillis;
            this.n = currentTimeMillis;
            l.I(this.p, "start_time", Long.valueOf(currentTimeMillis));
            HandlerBuilder.getMainHandler(ThreadBiz.Home).postAtFrontOfQueue("FpsCanary#doFrame", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_default_home.fps.e

                /* renamed from: a  reason: collision with root package name */
                private final b f7223a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7223a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7223a = this;
                }
            });
        }
        if (System.currentTimeMillis() - this.n > 1000) {
            float currentTimeMillis2 = ((float) (System.currentTimeMillis() - this.n)) / 1000.0f;
            float f = this.j / currentTimeMillis2;
            l.I(this.q, "time" + this.l, Float.valueOf(currentTimeMillis2));
            l.I(this.q, "fps" + this.l, Float.valueOf(f));
            PLog.logI("PddHome.FPS.CANARY", "frameCnt = " + this.j + " , time = " + currentTimeMillis2 + ", fps = " + f, "0");
            this.n = System.currentTimeMillis();
            this.l = this.l + 1;
            this.j = 0;
        }
        this.j++;
        this.k++;
    }

    b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        long currentTimeMillis = System.currentTimeMillis() - this.m;
        com.xunmeng.pinduoduo.app_default_home.d.a.a().c("first_frame_time", currentTimeMillis);
        l.I(this.p, "first_frame_time", Long.valueOf(currentTimeMillis));
    }

    public static b a() {
        return a.f7221a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Choreographer d() {
        return this.i;
    }
}
