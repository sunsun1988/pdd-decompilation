package com.xunmeng.pinduoduo.event_impl.i;

import android.util.Log;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.event.i.e;
import com.xunmeng.pinduoduo.event_impl.i.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.pinduoduo.event.i.e {
    private final boolean i;
    private volatile long j;
    private final com.xunmeng.pinduoduo.event_impl.d.b g = new com.xunmeng.pinduoduo.event_impl.d.b();
    private final f h = new f();
    private boolean k = true;
    private boolean l = false;
    private List<Pair<com.xunmeng.pinduoduo.event.i.a, e.a>> m = new ArrayList();
    public g b = new g();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event_impl.i.a$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements QuickCall.b<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f14669a;
        final /* synthetic */ com.xunmeng.pinduoduo.event.i.a b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ e.a e;

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(com.xunmeng.pinduoduo.arch.quickcall.f fVar, String str, com.xunmeng.pinduoduo.event.i.a aVar, boolean z, boolean z2, e.a aVar2) {
            if (fVar != null) {
                if (fVar.c()) {
                    a.this.b.c(str, false);
                    a.this.e();
                } else {
                    a.this.b.c(str, true);
                    a.this.c(aVar, fVar, z, z2);
                }
                aVar2.a(new com.xunmeng.pinduoduo.event.i.f(fVar.a().p(), fVar.a().r()));
                return;
            }
            a.this.b.c(str, true);
            RuntimeException runtimeException = new RuntimeException("response is null");
            a.this.d(aVar, runtimeException, z, z2);
            aVar2.a(new com.xunmeng.pinduoduo.event.i.f(runtimeException));
        }

        AnonymousClass1(String str, com.xunmeng.pinduoduo.event.i.a aVar, boolean z, boolean z2, e.a aVar2) {
            this.f14669a = str;
            this.b = aVar;
            this.c = z;
            this.d = z2;
            this.e = aVar2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void g(String str, com.xunmeng.pinduoduo.event.i.a aVar, IOException iOException, boolean z, boolean z2, e.a aVar2) {
            a.this.b.c(str, true);
            a.this.d(aVar, iOException, z, z2);
            aVar2.a(new com.xunmeng.pinduoduo.event.i.f(iOException));
        }

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onFailure(final IOException iOException) {
            PddHandler pddHandler = com.xunmeng.pinduoduo.event.e.a.f14645a;
            final String str = this.f14669a;
            final com.xunmeng.pinduoduo.event.i.a aVar = this.b;
            final boolean z = this.c;
            final boolean z2 = this.d;
            final e.a aVar2 = this.e;
            pddHandler.post("Event.response", new Runnable(this, str, aVar, iOException, z, z2, aVar2) { // from class: com.xunmeng.pinduoduo.event_impl.i.d

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f14671a;
                private final String b;
                private final com.xunmeng.pinduoduo.event.i.a c;
                private final IOException d;
                private final boolean e;
                private final boolean f;
                private final e.a g;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14671a.g(this.b, this.c, this.d, this.e, this.f, this.g);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14671a = this;
                    this.b = str;
                    this.c = aVar;
                    this.d = iOException;
                    this.e = z;
                    this.f = z2;
                    this.g = aVar2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
        public void onResponse(final com.xunmeng.pinduoduo.arch.quickcall.f<String> fVar) {
            PddHandler pddHandler = com.xunmeng.pinduoduo.event.e.a.f14645a;
            final String str = this.f14669a;
            final com.xunmeng.pinduoduo.event.i.a aVar = this.b;
            final boolean z = this.c;
            final boolean z2 = this.d;
            final e.a aVar2 = this.e;
            pddHandler.post("Event.response", new Runnable(this, fVar, str, aVar, z, z2, aVar2) { // from class: com.xunmeng.pinduoduo.event_impl.i.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f14670a;
                private final com.xunmeng.pinduoduo.arch.quickcall.f b;
                private final String c;
                private final com.xunmeng.pinduoduo.event.i.a d;
                private final boolean e;
                private final boolean f;
                private final e.a g;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14670a.h(this.b, this.c, this.d, this.e, this.f, this.g);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14670a = this;
                    this.b = fVar;
                    this.c = str;
                    this.d = aVar;
                    this.e = z;
                    this.f = z2;
                    this.g = aVar2;
                }
            });
        }
    }

    private e.a n(com.xunmeng.pinduoduo.event.i.a aVar, final e.a aVar2) {
        if (aVar == null && aVar2 != null) {
            aVar2.a(new com.xunmeng.pinduoduo.event.i.f(new RuntimeException("callback is null")));
            return null;
        } else if (aVar2 == null) {
            return null;
        } else {
            if (this.k && this.l) {
                this.m.add(Pair.create(aVar, aVar2));
                return null;
            }
            this.l = true;
            return new e.a(this, aVar2) { // from class: com.xunmeng.pinduoduo.event_impl.i.b
                private final a b;
                private final e.a c;

                @Override // com.xunmeng.pinduoduo.event.i.e.a
                public void a(com.xunmeng.pinduoduo.event.i.f fVar) {
                    this.b.f(this.c, fVar);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = aVar2;
                }
            };
        }
    }

    private void o(com.xunmeng.pinduoduo.event.i.f fVar) {
        this.l = false;
        if (this.k && fVar != null) {
            if (!fVar.d() && fVar.f14654a == 0 && l.u(this.m) > 0) {
                Pair pair = (Pair) l.y(this.m, 0);
                this.m.remove(0);
                a((com.xunmeng.pinduoduo.event.i.a) pair.first, (e.a) pair.second);
                return;
            }
            this.k = false;
            Iterator V = l.V(this.m);
            while (V.hasNext()) {
                Pair pair2 = (Pair) V.next();
                a((com.xunmeng.pinduoduo.event.i.a) pair2.first, (e.a) pair2.second);
            }
            this.m.clear();
        }
    }

    private boolean p(com.xunmeng.pinduoduo.event.i.a aVar) {
        if (!this.i) {
            return false;
        }
        int i = aVar.d;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
                return true;
            } else if (!this.h.c() || !this.g.a()) {
                return false;
            } else {
                return true;
            }
        } else if (!this.h.c() || !this.g.b(aVar.f14652a) || !this.g.a()) {
            return false;
        } else {
            return true;
        }
    }

    private boolean q(com.xunmeng.pinduoduo.event.i.a aVar, String str) {
        if (!this.i || aVar.d != 0 || !this.h.c() || !this.g.c(str) || !this.g.a()) {
            return false;
        }
        return true;
    }

    public void c(com.xunmeng.pinduoduo.event.i.a aVar, com.xunmeng.pinduoduo.arch.quickcall.f fVar, boolean z, boolean z2) {
        if (!this.h.h()) {
            if (z2) {
                this.h.g(false);
                this.h.j(2);
            } else if (z) {
                this.h.b(false);
                this.h.j(1);
            }
        }
        if (fVar != null && fVar.b() >= 300) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, aVar.f14652a);
            l.I(hashMap, "gzip", z + com.pushsdk.a.d);
            l.I(hashMap, "secure", z2 + com.pushsdk.a.d);
            l.I(hashMap, Consts.STATUS_CODE, fVar.b() + com.pushsdk.a.d);
            ITracker.error().c(NewBaseApplication.b).e(30115).d(110).g(hashMap).l();
        }
    }

    public void e() {
        if (this.h.h()) {
            int i = this.h.i();
            if (i != 1) {
                if (i == 2 && this.h.d() && !this.h.f()) {
                    this.h.g(true);
                    this.h.j(0);
                    return;
                }
                return;
            }
            this.h.b(true);
            this.h.j(0);
        }
    }

    public a() {
        if (com.xunmeng.pinduoduo.bridge.a.e()) {
            this.i = p.g(com.xunmeng.pinduoduo.bridge.a.y("stat.encrypt", false));
        } else {
            this.i = true;
        }
    }

    @Override // com.xunmeng.pinduoduo.event.i.e
    public void a(com.xunmeng.pinduoduo.event.i.a aVar, e.a aVar2) {
        boolean z;
        QuickCall.a a2;
        e.a n = n(aVar, aVar2);
        if (n == null) {
            return;
        }
        if (aVar.d == 2 && (!this.h.d() || !this.g.a())) {
            n.a(new com.xunmeng.pinduoduo.event.i.f(CommandConfig.VIDEO_DUMP, "not support secure report, obsoleted"));
            return;
        }
        String str = aVar.f14652a;
        Map<String, String> e = aVar.e();
        if (e == null) {
            e = new HashMap<>();
        }
        String b = this.b.b(str, e);
        String str2 = aVar.b;
        boolean z2 = true;
        if (this.h.a() && aVar.c) {
            z = true;
        } else {
            z = false;
        }
        boolean p = p(aVar);
        if (q(aVar, b)) {
            if (b != null) {
                b = b.replace("https://", "http://");
            }
        } else {
            z2 = p;
        }
        if (z2) {
            try {
                a2 = e.a(b, str2, this.h, e);
            } catch (GeneralSecurityException e2) {
                this.h.e(false);
                this.h.j(2);
                d(aVar, e2, z, z2);
                n.a(new com.xunmeng.pinduoduo.event.i.f(e2));
                this.b.c(str, false);
                return;
            } catch (Exception e3) {
                this.h.e(false);
                this.h.j(2);
                d(aVar, new RuntimeException(e3), z, z2);
                n.a(new com.xunmeng.pinduoduo.event.i.f(new RuntimeException(e3)));
                this.b.c(str, false);
                return;
            }
        } else if (z) {
            a2 = e.b(b, str2, this.h, e);
        } else {
            a2 = e.c(b, str2, this.h, e);
        }
        a2.E(false).L().w(new AnonymousClass1(str, aVar, z, z2, n));
    }

    public void d(com.xunmeng.pinduoduo.event.i.a aVar, Exception exc, boolean z, boolean z2) {
        if (!AbTest.instance().isFlowControl("ab_stat_request_exception_5430", false)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.j > 0 && currentTimeMillis - this.j < 60000) {
            return;
        }
        this.j = currentTimeMillis;
        HashMap hashMap = new HashMap();
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, aVar.f14652a);
        l.I(hashMap, "gzip", z + com.pushsdk.a.d);
        l.I(hashMap, "secure", z2 + com.pushsdk.a.d);
        l.I(hashMap, Consts.ERROR_MSG, Log.getStackTraceString(exc));
        ITracker.error().c(NewBaseApplication.b).e(30115).d(113).g(hashMap).l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(e.a aVar, com.xunmeng.pinduoduo.event.i.f fVar) {
        o(fVar);
        aVar.a(fVar);
    }
}
