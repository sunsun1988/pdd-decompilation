package com.xunmeng.pinduoduo.z.a.a;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import cc.suitalk.ipcinvoker.i.a;
import cc.suitalk.ipcinvoker.x;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.z.a.b.a;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements cc.suitalk.ipcinvoker.i.a {
    private final String F;
    private final int G;
    private final int H;
    private final int I;
    private final PddHandler J;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N */
    public /* synthetic */ void x(Parcelable parcelable, final x xVar, final int i) {
        try {
            Parcel obtain = Parcel.obtain();
            obtain.writeParcelable(parcelable, 0);
            final int dataSize = obtain.dataSize();
            obtain.recycle();
            if (dataSize >= this.I) {
                cc.suitalk.ipcinvoker.tools.d.d("IPC.IPCInvokerMonitoringImpl", "dataSize:%d is large than %dByte, task:%s", Integer.valueOf(dataSize), Integer.valueOf(this.I), xVar.f);
                com.xunmeng.pinduoduo.z.a.b.a.b(10952L, new a.InterfaceC0951a(this, xVar, i, dataSize) { // from class: com.xunmeng.pinduoduo.z.a.a.m
                    private final g b;
                    private final x c;
                    private final int d;
                    private final int e;

                    @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
                    public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                        this.b.s(this.c, this.d, this.e, aVar);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = xVar;
                        this.d = i;
                        this.e = dataSize;
                    }
                });
            }
        } catch (Throwable th) {
            L(th, "ab_ipcinvoker_data_size_exception_sampling_6110", false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public /* synthetic */ void C(Bundle bundle, Parcelable parcelable, x xVar) {
        int i;
        try {
            Parcel obtain = Parcel.obtain();
            obtain.writeBundle(bundle);
            int dataSize = obtain.dataSize();
            obtain.recycle();
            Parcel obtain2 = Parcel.obtain();
            obtain2.writeParcelable(parcelable, 0);
            int dataSize2 = obtain2.dataSize();
            obtain2.recycle();
            int i2 = this.I;
            if (dataSize <= i2 && dataSize2 <= i2) {
                return;
            }
            com.xunmeng.pinduoduo.z.a.b.a a2 = com.xunmeng.pinduoduo.z.a.b.a.a(10952L);
            if (dataSize >= this.I) {
                a2.f("dataSize", dataSize);
                i = 4;
            } else {
                i = 0;
            }
            if (dataSize2 >= this.I) {
                a2.f("resultSize", dataSize2);
                i |= 8;
            }
            cc.suitalk.ipcinvoker.tools.d.d("IPC.IPCInvokerMonitoringImpl", "calculateDataSize, dataSize:%d or resultData:%d is large than %dByte, task:%s", Integer.valueOf(dataSize), Integer.valueOf(dataSize2), Integer.valueOf(this.I), xVar.f);
            com.xunmeng.pinduoduo.z.a.b.a q = q(a2, "dataTooLarge", xVar, false);
            q.d("subType", i + com.pushsdk.a.d).j();
        } catch (Throwable th) {
            L(th, "ab_ipcinvoker_data_size_exception_sampling_6110", false);
        }
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void d(x xVar, Bundle bundle) {
        M(xVar, bundle, 1);
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void e(x xVar, Parcelable parcelable) {
        M(xVar, parcelable, 2);
    }

    private static Map<String, String> K(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null && com.xunmeng.pinduoduo.aop_defensor.l.M(map) > 0) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() instanceof String) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
        }
        return hashMap;
    }

    private void M(final x xVar, final Parcelable parcelable, final int i) {
        if (parcelable != null && com.xunmeng.pinduoduo.z.a.b.a.c(this.H)) {
            this.J.post("IPCInvoker#calculateDataSize", new Runnable(this, parcelable, xVar, i) { // from class: com.xunmeng.pinduoduo.z.a.a.l

                /* renamed from: a  reason: collision with root package name */
                private final g f26279a;
                private final Parcelable b;
                private final x c;
                private final int d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f26279a.x(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26279a = this;
                    this.b = parcelable;
                    this.c = xVar;
                    this.d = i;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public /* synthetic */ void s(x xVar, int i, int i2, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        com.xunmeng.pinduoduo.z.a.b.a q = q(aVar, "dataTooLarge", xVar, true);
        q.d("subType", i + com.pushsdk.a.d).f("dataSize", i2).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P */
    public /* synthetic */ void A(String str, String str2, String str3, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        p(aVar, "onEventError", str, str2).d("event", str3).d("msg", "unregister error").j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q */
    public /* synthetic */ void u(String str, String str2, String str3, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        p(aVar, "onEventError", str, str2).d("event", str3).d("msg", "register error").j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R */
    public /* synthetic */ void D(a.C0060a c0060a, String str, String str2, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        if (c0060a != null) {
            aVar.i(K(c0060a.i()));
        }
        aVar.d("moduleId", "onErrorOccur").d("tag", str).d("msg", str2).d("process", cc.suitalk.ipcinvoker.e.g()).d("isForeground", com.xunmeng.pinduoduo.z.a.a.a(cc.suitalk.ipcinvoker.tools.a.b())).d("exp", this.F).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: S */
    public /* synthetic */ void E(a.C0060a c0060a, String str, String str2, Exception exc, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        if (c0060a != null) {
            x c = c0060a.c();
            if (c != null) {
                aVar.e("taskClass", c.f);
                aVar.d("invokeProcess", c.b);
                aVar.d("execProcess", c.c);
            } else {
                aVar.d("process", c0060a.g("process", null));
            }
            aVar.h(c0060a.i());
        }
        aVar.d("moduleId", "onExceptionOccur").d("tag", str).d("msg", str2).d("isForeground", com.xunmeng.pinduoduo.z.a.a.a(cc.suitalk.ipcinvoker.tools.a.b())).d("exp", this.F).e("exception", com.xunmeng.pinduoduo.aop_defensor.l.s(exc)).e("exceptionClass", exc.getClass().getName()).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void r(x xVar, boolean z, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        q(aVar, "onInvokeEnd", xVar, z).f("originCount", 1L).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public /* synthetic */ void t(x xVar, boolean z, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        q(aVar, "onInvokeBegin", xVar, z).f("originCount", 1L).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public /* synthetic */ void z(String str, long j, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        aVar.d("moduleId", "onInitEnd").d("process", str).d("isForeground", com.xunmeng.pinduoduo.z.a.a.a(cc.suitalk.ipcinvoker.tools.a.b())).d("exp", this.F).f("costTime", j).j();
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void a(final String str, final long j) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10679L, new a.InterfaceC0951a(this, str, j) { // from class: com.xunmeng.pinduoduo.z.a.a.h
            private final g b;
            private final String c;
            private final long d;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.z(this.c, this.d, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = j;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public boolean b(String str, final x xVar, final boolean z) {
        if (!com.xunmeng.pinduoduo.z.a.b.a.c(this.G)) {
            return false;
        }
        com.xunmeng.pinduoduo.z.a.b.a.b(10679L, new a.InterfaceC0951a(this, xVar, z) { // from class: com.xunmeng.pinduoduo.z.a.a.i
            private final g b;
            private final x c;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.t(this.c, this.d, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = xVar;
                this.d = z;
            }
        });
        return true;
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void c(String str, final x xVar, final boolean z) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10679L, new a.InterfaceC0951a(this, xVar, z) { // from class: com.xunmeng.pinduoduo.z.a.a.n
            private final g b;
            private final x c;
            private final boolean d;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.r(this.c, this.d, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = xVar;
                this.d = z;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void f(final x xVar, final Bundle bundle, final Parcelable parcelable) {
        if (!com.xunmeng.pinduoduo.z.a.b.a.c(this.H)) {
            return;
        }
        this.J.post("IPCInvoker#calculateDataSize", new Runnable(this, bundle, parcelable, xVar) { // from class: com.xunmeng.pinduoduo.z.a.a.o

            /* renamed from: a  reason: collision with root package name */
            private final g f26280a;
            private final Bundle b;
            private final Parcelable c;
            private final x d;

            @Override // java.lang.Runnable
            public void run() {
                this.f26280a.C(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26280a = this;
                this.b = bundle;
                this.c = parcelable;
                this.d = xVar;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void g(final String str, final boolean z, final long j) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10557L, new a.InterfaceC0951a(this, str, z, j) { // from class: com.xunmeng.pinduoduo.z.a.a.p
            private final g b;
            private final String c;
            private final boolean d;
            private final long e;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.B(this.c, this.d, this.e, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = z;
                this.e = j;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public boolean h(final String str, final a.C0060a c0060a) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10557L, new a.InterfaceC0951a(this, str, c0060a) { // from class: com.xunmeng.pinduoduo.z.a.a.q
            private final g b;
            private final String c;
            private final a.C0060a d;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.v(this.c, this.d, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = c0060a;
            }
        });
        return true;
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void i(final String str, final a.C0060a c0060a) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10557L, new a.InterfaceC0951a(this, c0060a, str) { // from class: com.xunmeng.pinduoduo.z.a.a.r
            private final g b;
            private final a.C0060a c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.w(this.c, this.d, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c0060a;
                this.d = str;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void j(final String str, final boolean z, final long j, final a.C0060a c0060a) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10557L, new a.InterfaceC0951a(this, str, c0060a, z, j) { // from class: com.xunmeng.pinduoduo.z.a.a.s
            private final g b;
            private final String c;
            private final a.C0060a d;
            private final boolean e;
            private final long f;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.y(this.c, this.d, this.e, this.f, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
                this.d = c0060a;
                this.e = z;
                this.f = j;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void k(final String str, final String str2, final Exception exc, final a.C0060a c0060a) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10557L, new a.InterfaceC0951a(this, c0060a, str, str2, exc) { // from class: com.xunmeng.pinduoduo.z.a.a.t
            private final g b;
            private final a.C0060a c;
            private final String d;
            private final String e;
            private final Exception f;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.E(this.c, this.d, this.e, this.f, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c0060a;
                this.d = str;
                this.e = str2;
                this.f = exc;
            }
        });
        L(exc, "ab_ipcinvoker_monitoring_exception_sampling_5690", false);
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void l(final String str, final String str2, final a.C0060a c0060a) {
        com.xunmeng.pinduoduo.z.a.b.a.b(10952L, new a.InterfaceC0951a(this, c0060a, str, str2) { // from class: com.xunmeng.pinduoduo.z.a.a.u
            private final g b;
            private final a.C0060a c;
            private final String d;
            private final String e;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.D(this.c, this.d, this.e, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c0060a;
                this.d = str;
                this.e = str2;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void m(String str, String str2, Exception exc, a.C0060a c0060a) {
        L(exc, "ab_ipcinvoker_report_exception_sampling_5910", true);
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void n(final String str, final String str2, final String str3, boolean z) {
        if (z) {
            return;
        }
        com.xunmeng.pinduoduo.z.a.b.a.b(70188L, new a.InterfaceC0951a(this, str2, str, str3) { // from class: com.xunmeng.pinduoduo.z.a.a.j
            private final g b;
            private final String c;
            private final String d;
            private final String e;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.u(this.c, this.d, this.e, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str2;
                this.d = str;
                this.e = str3;
            }
        });
    }

    @Override // cc.suitalk.ipcinvoker.i.a
    public void o(final String str, final String str2, final String str3, boolean z) {
        if (z) {
            return;
        }
        com.xunmeng.pinduoduo.z.a.b.a.b(70188L, new a.InterfaceC0951a(this, str2, str, str3) { // from class: com.xunmeng.pinduoduo.z.a.a.k
            private final g b;
            private final String c;
            private final String d;
            private final String e;

            @Override // com.xunmeng.pinduoduo.z.a.b.a.InterfaceC0951a
            public void a(com.xunmeng.pinduoduo.z.a.b.a aVar) {
                this.b.A(this.c, this.d, this.e, aVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str2;
                this.d = str;
                this.e = str3;
            }
        });
    }

    com.xunmeng.pinduoduo.z.a.b.a p(com.xunmeng.pinduoduo.z.a.b.a aVar, String str, String str2, String str3) {
        return aVar.d("moduleId", str).d("execProcess", str2).d("invokeProcess", str3).d("isForeground", com.xunmeng.pinduoduo.z.a.a.a(cc.suitalk.ipcinvoker.tools.a.b())).d("exp", this.F);
    }

    com.xunmeng.pinduoduo.z.a.b.a q(com.xunmeng.pinduoduo.z.a.b.a aVar, String str, x xVar, boolean z) {
        return aVar.d("moduleId", str).d("execProcess", xVar.c).d("invokeProcess", xVar.b).d("isForeground", com.xunmeng.pinduoduo.z.a.a.a(cc.suitalk.ipcinvoker.tools.a.b())).d("taskClass", xVar.f).d("isAsyncTask", com.xunmeng.pinduoduo.z.a.a.a(z)).d("exp", this.F).h(xVar.g.i());
    }

    public g(String str) {
        this.F = str;
        Configuration configuration = Configuration.getInstance();
        this.G = com.xunmeng.pinduoduo.basekit.commonutil.b.e(configuration.getConfiguration("ipcinvoker.invoke_report_sampling", null), CommandConfig.VIDEO_DUMP);
        this.H = com.xunmeng.pinduoduo.basekit.commonutil.b.e(configuration.getConfiguration("ipcinvoker.task_data_size_report_sampling_v1", null), 10);
        this.I = com.xunmeng.pinduoduo.basekit.commonutil.b.e(configuration.getConfiguration("ipcinvoker.task_data_size_threshold", null), 102400);
        this.J = HandlerBuilder.shareHandler(ThreadBiz.BS);
    }

    private static void L(Throwable th, String str, boolean z) {
        if (AbTest.instance().isFlowControl(str, z)) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().x(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T */
    public /* synthetic */ void y(String str, a.C0060a c0060a, boolean z, long j, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        p(aVar, "afterBindService", str, cc.suitalk.ipcinvoker.e.g()).d("taskClass", c0060a.f("taskClass", null)).d("success", com.xunmeng.pinduoduo.z.a.a.a(z)).f("costTime", j).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U */
    public /* synthetic */ void w(a.C0060a c0060a, String str, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        long h = currentTimeMillis - c0060a.h("c_t", currentTimeMillis);
        com.xunmeng.pinduoduo.z.a.b.a d = p(aVar, "onBindService", str, c0060a.f("c_p", null)).d("taskClass", c0060a.f("c_tc", null));
        if (h > 60000) {
            z = true;
        } else {
            z = false;
        }
        d.d("isRestartService", com.xunmeng.pinduoduo.z.a.a.a(z)).d("startProcessComponent", cc.suitalk.ipcinvoker.tools.a.c()).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void v(String str, a.C0060a c0060a, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        p(aVar, "beforeBindService", str, cc.suitalk.ipcinvoker.e.g()).d("taskClass", c0060a.f("taskClass", null)).j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void B(String str, boolean z, long j, com.xunmeng.pinduoduo.z.a.b.a aVar) {
        p(aVar, "onServiceConnectStatusChanged", str, cc.suitalk.ipcinvoker.e.g()).d("connected", com.xunmeng.pinduoduo.z.a.a.a(z)).f("aliveTime", j).j();
    }
}
