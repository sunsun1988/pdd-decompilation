package com.xunmeng.pinduoduo.social.common.apm;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    private static Boolean X;
    private long Y;
    private long Z;

    /* renamed from: a  reason: collision with root package name */
    public String f21775a;
    private long aa;
    private long ab;
    private long ac;
    private long ad;
    private int ae;
    public String b;
    public String c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;
    public long m;
    public long n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public long v;
    public long w;
    public long x;
    public long y;
    public boolean z = false;
    private boolean af = false;

    private void ag(long j) {
        if (this.d <= 0 || j <= 0) {
            this.af = true;
        }
    }

    private boolean ah() {
        if (X == null) {
            X = Boolean.valueOf(ci.aC());
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(X);
    }

    public void C() {
        if (this.e <= 0) {
            this.f21775a = "memory_style";
            this.e = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void D() {
        if (this.f <= 0) {
            ag(this.e);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.f = elapsedRealtime;
            this.g = elapsedRealtime - this.e;
        }
    }

    public void E() {
        if (this.h <= 0) {
            this.h = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void F() {
        if (this.i <= 0) {
            ag(this.h);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.i = elapsedRealtime;
            this.Y = elapsedRealtime - this.h;
        }
    }

    public void G() {
        if (this.j <= 0) {
            this.f21775a = "normal_style";
            this.j = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void H(String str) {
        if (this.k <= 0) {
            ag(this.j);
            this.b = str;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.k = elapsedRealtime;
            this.l = elapsedRealtime - this.j;
        }
    }

    public void I(long j) {
        if (this.m <= 0) {
            this.m = (SystemClock.elapsedRealtime() - this.d) - j;
        }
    }

    public void J(long j) {
        if (this.n <= 0) {
            ag(this.m);
            long elapsedRealtime = (SystemClock.elapsedRealtime() - this.d) - j;
            this.n = elapsedRealtime;
            this.o = elapsedRealtime - this.m;
        }
    }

    public void K() {
        if (this.p <= 0) {
            this.p = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void L() {
        if (this.q <= 0) {
            ag(this.p);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.q = elapsedRealtime;
            this.Z = elapsedRealtime - this.p;
        }
    }

    public void M() {
        if (this.r <= 0) {
            this.f21775a = "normal_style";
            this.r = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void N(String str) {
        if (this.s <= 0) {
            ag(this.r);
            this.c = str;
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.s = elapsedRealtime;
            this.t = elapsedRealtime - this.r;
        }
    }

    public void O(long j) {
        if (this.u <= 0) {
            this.u = (SystemClock.elapsedRealtime() - this.d) - j;
        }
    }

    public void P(long j) {
        if (this.v <= 0) {
            ag(this.u);
            long elapsedRealtime = (SystemClock.elapsedRealtime() - this.d) - j;
            this.v = elapsedRealtime;
            this.w = elapsedRealtime - this.u;
        }
    }

    public void Q() {
        if (this.x <= 0) {
            this.x = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void R() {
        if (this.y <= 0) {
            ag(this.x);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.y = elapsedRealtime;
            this.aa = elapsedRealtime - this.x;
        }
    }

    public void S() {
        if (this.ab <= 0) {
            this.ab = SystemClock.elapsedRealtime() - this.d;
        }
    }

    public void T() {
        if (this.ac <= 0) {
            ag(this.ab);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.d;
            this.ac = elapsedRealtime;
            this.ad = elapsedRealtime - this.ab;
        }
    }

    public void U(final boolean z) {
        if (this.z) {
            return;
        }
        this.z = true;
        if (this.af) {
            V("TimelinePageRenderRecord");
            return;
        }
        Runnable runnable = new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.social.common.apm.e

            /* renamed from: a  reason: collision with root package name */
            private final d f21776a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f21776a.W(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21776a = this;
                this.b = z;
            }
        };
        if (ah()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "TimelinePageRenderRecord#track", runnable);
        } else {
            runnable.run();
        }
    }

    public void V(String str) {
        com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.COMMON.getBizType(), "render_track_error").m("page_name", "timeline").n(Consts.ERROR_MSG, str).o();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void W(boolean z) {
        a.C0904a h = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.TIMELINE.getBizType(), "render_perf").m("page_name", "timeline").m("render_style", this.f21775a).i("ab_opt_tl_render", com.xunmeng.pinduoduo.social.common.n.a.d().i()).h("ab_opt_tl_track", "1").i("ab_opt_gson", com.xunmeng.pinduoduo.social.common.n.a.d().n()).i("ab_async_preload_xml", com.xunmeng.pinduoduo.social.common.n.a.d().j()).i("ab_opt_notify", com.xunmeng.pinduoduo.social.common.n.a.d().l()).i("ab_idle_preload", com.xunmeng.pinduoduo.social.common.n.a.d().m()).i("page_interval", z).h("timeline_type", String.valueOf(this.ae));
        h.l("pre_process_start_time", this.ab);
        h.l("pre_process_end_time", this.ac);
        h.l("pre_process_cost_time", this.ad);
        if (TextUtils.equals(this.f21775a, "memory_style")) {
            h.l("memory_cache_render_start_time", this.e);
            h.l("memory_cache_render_end_time", this.f);
            h.l("memory_cache_render_time", this.g);
            h.l("memory_cache_notify_start_time", this.h);
            h.l("memory_cache_notify_end_time", this.i);
            h.l("memory_cache_notify_cost_time", this.Y);
        } else if (TextUtils.equals(this.f21775a, "normal_style")) {
            h.m("disk_cache_status", this.b);
            h.m("api_request_status", this.c);
            h.l("disk_cache_start_time", this.j);
            h.l("disk_cache_end_time", this.k);
            h.l("disk_cache_cost_time", this.l);
            if (TextUtils.equals(this.b, "success")) {
                h.l("disk_cache_render_start_time", this.m);
                h.l("disk_cache_render_end_time", this.n);
                h.l("disk_cache_render_time", this.o);
                h.l("disk_cache_notify_start_time", this.p);
                h.l("disk_cache_notify_end_time", this.q);
                h.l("disk_cache_notify_cost_time", this.Z);
            }
            h.l("api_request_start_time", this.r);
            h.l("api_request_end_time", this.s);
            h.l("api_request_cost_time", this.t);
            if (TextUtils.equals(this.c, "success")) {
                h.l("api_request_render_start_time", this.u);
                h.l("api_request_render_end_time", this.v);
                h.l("api_request_render_time", this.w);
                h.l("api_request_notify_start_time", this.x);
                h.l("api_request_notify_end_time", this.y);
                h.l("api_request_notify_cost_time", this.aa);
            }
        }
        if (NewAppConfig.debuggable()) {
            h.q("TimelinePageRenderRecord");
        } else {
            h.o();
        }
    }

    public String toString() {
        return "TimelinePageRenderRecord{renderStyle='" + this.f21775a + "', diskCacheStatus='" + this.b + "', apiRequestStatus='" + this.c + "', routerTime=" + this.d + ", memoryCacheRenderStartTime=" + this.e + ", memoryCacheRenderEndTime=" + this.f + ", memoryCacheRenderTime=" + this.g + ", diskCacheStartTime=" + this.j + ", diskCacheEndTime=" + this.k + ", diskCacheCostTime=" + this.l + ", diskCacheRenderStartTime=" + this.m + ", diskCacheRenderEndTime=" + this.n + ", diskCacheRenderTime=" + this.o + ", apiRequestStartTime=" + this.r + ", apiRequestEndTime=" + this.s + ", apiRequestCostTime=" + this.t + ", apiRequestRenderStartTime=" + this.u + ", apiRequestRenderEndTime=" + this.v + ", apiRequestRenderTime=" + this.w + '}';
    }

    public void A(int i) {
        this.ae = i;
    }

    public void B(long j) {
        this.d = j;
    }
}
