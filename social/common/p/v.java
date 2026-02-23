package com.xunmeng.pinduoduo.social.common.p;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.extension.cmt.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22077a;
    private static final u w = ad.f22058a;
    protected final CountDownLatch b;
    private volatile int t;
    private volatile Object u;
    private List<t> v;

    public v(u uVar) {
        this(false, uVar);
    }

    private static void A(final v vVar, u uVar) {
        if (com.android.efix.d.c(new Object[]{vVar, uVar}, null, f22077a, true, 23319).f1422a) {
            return;
        }
        try {
            uVar.call(new com.xunmeng.pinduoduo.arch.foundation.a.c(vVar) { // from class: com.xunmeng.pinduoduo.social.common.p.z

                /* renamed from: a  reason: collision with root package name */
                private final v f22081a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return v.m(this.f22081a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22081a = vVar;
                }
            }, new com.xunmeng.pinduoduo.arch.foundation.a.c(vVar) { // from class: com.xunmeng.pinduoduo.social.common.p.aa

                /* renamed from: a  reason: collision with root package name */
                private final v f22055a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return v.l(this.f22055a, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22055a = vVar;
                }
            });
        } catch (Exception e) {
            y(vVar, e);
            PLog.logI("Pxq.Promise", "doResolve exception is " + e, "0");
        }
    }

    private static void B(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f22077a, true, 23320).f1422a) {
            return;
        }
        String str = "0";
        if (ci.G()) {
            a.C0904a a2 = com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.COMMENT.getBizType(), "promise_not_valid");
            if (!z) {
                str = "1";
            }
            a2.h("self_status", str).q("Pxq.Promise");
            return;
        }
        PLog.logI("Pxq.Promise", "track error self is null is " + z, "0");
    }

    public static v h(final Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, null, f22077a, true, 23311);
        if (c.f1422a) {
            return (v) c.b;
        }
        if (obj instanceof v) {
            return (v) obj;
        }
        return new v(new u(obj) { // from class: com.xunmeng.pinduoduo.social.common.p.w

            /* renamed from: a  reason: collision with root package name */
            private final Object f22078a;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                cVar.apply(this.f22078a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22078a = obj;
            }
        });
    }

    public static v i(final Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, null, f22077a, true, 23312);
        if (c.f1422a) {
            return (v) c.b;
        }
        return new v(new u(obj) { // from class: com.xunmeng.pinduoduo.social.common.p.x

            /* renamed from: a  reason: collision with root package name */
            private final Object f22079a;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                cVar2.apply(this.f22079a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22079a = obj;
            }
        });
    }

    public static v j(final List<v> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f22077a, true, 23314);
        if (c.f1422a) {
            return (v) c.b;
        }
        return new v(new u(list) { // from class: com.xunmeng.pinduoduo.social.common.p.y

            /* renamed from: a  reason: collision with root package name */
            private final List f22080a;

            @Override // com.xunmeng.pinduoduo.social.common.p.u
            public void call(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
                v.n(this.f22080a, cVar, cVar2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22080a = list;
            }
        });
    }

    public static void k(v vVar, Object obj) {
        int i = 1;
        if (com.android.efix.d.c(new Object[]{vVar, obj}, null, f22077a, true, 23317).f1422a) {
            return;
        }
        try {
            if (obj != vVar) {
                if (obj instanceof v) {
                    i = 3;
                }
                vVar.t = i;
                vVar.u = obj;
                x(vVar);
                return;
            }
            throw new IllegalArgumentException("A promise cannot be resolved with itself.");
        } catch (Exception e) {
            PLog.logI("Pxq.Promise", "resolve exception is " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            y(vVar, e);
        }
    }

    private static void x(v vVar) {
        if (com.android.efix.d.c(new Object[]{vVar}, null, f22077a, true, 23315).f1422a) {
            return;
        }
        if (vVar == null) {
            B(true);
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(vVar.v);
        while (V.hasNext()) {
            t tVar = (t) V.next();
            if (tVar == null) {
                B(false);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Zu", "0");
            } else {
                z(vVar, tVar);
            }
        }
        vVar.v.clear();
    }

    private static void y(v vVar, Object obj) {
        if (com.android.efix.d.c(new Object[]{vVar, obj}, null, f22077a, true, 23316).f1422a) {
            return;
        }
        if (vVar == null) {
            B(true);
            return;
        }
        vVar.t = 2;
        vVar.u = obj;
        x(vVar);
    }

    private static void z(v vVar, t tVar) {
        com.xunmeng.pinduoduo.arch.foundation.a.b bVar;
        if (com.android.efix.d.c(new Object[]{vVar, tVar}, null, f22077a, true, 23318).f1422a) {
            return;
        }
        if (vVar == null) {
            B(true);
            return;
        }
        while (vVar.t == 3) {
            PLog.logI("Pxq.Promise", "wait promise self is " + vVar, "0");
            vVar = (v) vVar.u;
        }
        if (vVar.c()) {
            vVar.v.add(tVar);
            PLog.logI("Pxq.Promise", "pending handle self is " + vVar + ", deferred is " + tVar, "0");
            CountDownLatch countDownLatch = vVar.b;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } else if (tVar == null) {
            B(false);
        } else {
            if (vVar.d()) {
                bVar = tVar.b;
            } else {
                bVar = tVar.c;
            }
            if (bVar != null) {
                try {
                    k(tVar.f22076a, bVar.apply(vVar.u));
                } catch (Exception e) {
                    y(tVar.f22076a, e);
                    PLog.logI("Pxq.Promise", "handle exception is " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                }
            } else if (vVar.d()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074ZW", "0");
                k(tVar.f22076a, vVar.u);
            } else {
                PLog.logI("Pxq.Promise", "handle callback is null do reject state is " + vVar.t, "0");
                y(tVar.f22076a, vVar.u);
            }
        }
    }

    public v e(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar, com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar, cVar2}, this, f22077a, false, 23308);
        if (c.f1422a) {
            return (v) c.b;
        }
        v vVar = new v(w);
        z(this, new t(vVar, cVar, cVar2));
        return vVar;
    }

    public v f(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f22077a, false, 23309);
        if (c.f1422a) {
            return (v) c.b;
        }
        return e(cVar, null);
    }

    public v g(com.xunmeng.pinduoduo.arch.foundation.a.c<?, ?> cVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cVar}, this, f22077a, false, 23310);
        if (c.f1422a) {
            return (v) c.b;
        }
        return e(null, cVar);
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f22077a, false, 23321);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Promise{@");
        sb.append(Integer.toHexString(com.xunmeng.pinduoduo.aop_defensor.l.q(this)));
        sb.append(",state=");
        sb.append(this.t);
        sb.append(", value=");
        sb.append(this.u);
        sb.append(", deferreds.size=");
        sb.append(com.xunmeng.pinduoduo.aop_defensor.l.u(this.v));
        sb.append(", isMultiThreadPromiseLike=");
        sb.append(this.b != null);
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object m(v vVar, Object obj) {
        PLog.logI("Pxq.Promise", "real doResolve self is " + vVar, "0");
        CountDownLatch countDownLatch = vVar.b;
        if (countDownLatch != null) {
            try {
                if (!countDownLatch.await(1200L, TimeUnit.MILLISECONDS)) {
                    com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.COMMENT.getBizType(), "promise_not_valid").h("reached_zero", "0").q("Pxq.Promise");
                }
            } catch (Exception e) {
                PLog.e("Pxq.Promise", "await error", e);
                com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e);
            }
        }
        k(vVar, obj);
        return null;
    }

    public boolean c() {
        if (this.t == 0) {
            return true;
        }
        return false;
    }

    public boolean d() {
        if (this.t == 1) {
            return true;
        }
        return false;
    }

    public v(boolean z, u uVar) {
        this.t = 0;
        this.u = null;
        this.v = new ArrayList();
        if (z && ci.bj()) {
            this.b = new CountDownLatch(1);
        } else {
            this.b = null;
        }
        A(this, uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object l(v vVar, Object obj) {
        y(vVar, obj);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n(List list, final com.xunmeng.pinduoduo.arch.foundation.a.c cVar, final com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        final AtomicInteger atomicInteger = new AtomicInteger(u);
        final AtomicReference atomicReference = new AtomicReference();
        final Object[] objArr = new Object[u];
        for (int i = 0; i < u; i++) {
            final int i2 = i;
            ((v) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i)).f(new com.xunmeng.pinduoduo.arch.foundation.a.c(atomicReference, objArr, i2, atomicInteger, cVar) { // from class: com.xunmeng.pinduoduo.social.common.p.ab

                /* renamed from: a  reason: collision with root package name */
                private final AtomicReference f22056a;
                private final Object[] b;
                private final int c;
                private final AtomicInteger d;
                private final com.xunmeng.pinduoduo.arch.foundation.a.c e;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return v.p(this.f22056a, this.b, this.c, this.d, this.e, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22056a = atomicReference;
                    this.b = objArr;
                    this.c = i2;
                    this.d = atomicInteger;
                    this.e = cVar;
                }
            }).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(atomicReference, cVar2) { // from class: com.xunmeng.pinduoduo.social.common.p.ac

                /* renamed from: a  reason: collision with root package name */
                private final AtomicReference f22057a;
                private final com.xunmeng.pinduoduo.arch.foundation.a.c b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return v.o(this.f22057a, this.b, obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22057a = atomicReference;
                    this.b = cVar2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object o(AtomicReference atomicReference, com.xunmeng.pinduoduo.arch.foundation.a.c cVar, Object obj) {
        if (atomicReference.get() == null) {
            atomicReference.set(obj);
            cVar.apply(atomicReference.get());
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object p(AtomicReference atomicReference, Object[] objArr, int i, AtomicInteger atomicInteger, com.xunmeng.pinduoduo.arch.foundation.a.c cVar, Object obj) {
        if (atomicReference.get() != null) {
            return obj;
        }
        objArr[i] = obj;
        if (atomicInteger.decrementAndGet() == 0) {
            cVar.apply(Arrays.asList(objArr));
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, com.xunmeng.pinduoduo.arch.foundation.a.c cVar2) {
    }
}
