package com.xunmeng.pinduoduo.l;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.safemode.SafeModeFixFailedRuntimeException;
import com.xunmeng.pinduoduo.safemode.ab;
import com.xunmeng.pinduoduo.safemode.ad;
import com.xunmeng.pinduoduo.safemode.o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public b f16727a;
    public int b;
    private List<com.xunmeng.pinduoduo.l.d.a> t;
    private List<com.xunmeng.pinduoduo.l.a.b> u;
    private List<com.xunmeng.pinduoduo.l.b.d> v;
    private boolean w;
    private Pair<Integer, Boolean> x;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.l.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0695a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f16729a = new a();
    }

    public synchronized void g(Context context) {
        d.b(context, new f() { // from class: com.xunmeng.pinduoduo.l.a.1
            @Override // com.xunmeng.pinduoduo.l.f
            public void b(Thread thread, Throwable th) {
                a.this.i(thread, th);
            }

            @Override // com.xunmeng.pinduoduo.l.f
            protected boolean c(Thread thread, Throwable th) {
                int k;
                if (a.this.f16727a != null && !a.this.f16727a.e() && a.this.h(thread, th)) {
                    return true;
                }
                if (ad.d()) {
                    c.c(new SafeModeFixFailedRuntimeException(th));
                }
                if (!o.e.g() || (com.aimi.android.common.build.b.i() && ad.d())) {
                    if (ad.d()) {
                        k = ad.c();
                    } else {
                        k = o.e.k();
                    }
                    ab.o(k);
                }
                a.this.i(thread, th);
                return false;
            }

            @Override // com.xunmeng.pinduoduo.l.f
            protected void d(Thread thread, Throwable th) {
                if (a.this.f16727a != null && !a.this.f16727a.e() && a.this.h(thread, th)) {
                    return;
                }
                a.s(a.this);
                if (a.this.f16727a != null && a.this.f16727a.a() && a.this.f16727a.c() && !a.this.f16727a.e()) {
                    a aVar = a.this;
                    if (aVar.j(aVar.b, thread, th)) {
                        c.c(th);
                        return;
                    }
                }
                a.this.i(thread, th);
            }

            @Override // com.xunmeng.pinduoduo.l.f
            protected void e() {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gy", "0");
            }
        });
    }

    static /* synthetic */ int s(a aVar) {
        int i = aVar.b;
        aVar.b = i + 1;
        return i;
    }

    private void y() {
        ArrayList arrayList = new ArrayList();
        this.u = arrayList;
        arrayList.add(new com.xunmeng.pinduoduo.l.a.a());
        this.u.add(new com.xunmeng.pinduoduo.l.a.c());
        this.v = new ArrayList();
        b bVar = this.f16727a;
        if (bVar == null) {
            return;
        }
        List<com.xunmeng.pinduoduo.l.b.d> o = bVar.o();
        if (o != null && !o.isEmpty()) {
            this.v.addAll(o);
        }
        this.v.add(new com.xunmeng.pinduoduo.l.b.a());
        if (Build.VERSION.SDK_INT >= 24) {
            this.v.add(new com.xunmeng.pinduoduo.l.b.b());
        }
        if (this.f16727a.j()) {
            this.v.add(new com.xunmeng.pinduoduo.l.b.c());
        }
        if (this.f16727a.k() && TextUtils.equals("com.xunmeng.pinduoduo", this.f16727a.f())) {
            this.v.add(new com.xunmeng.pinduoduo.l.b.e());
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072GA", "0");
        }
    }

    public void f(Context context) {
        b bVar = this.f16727a;
        if (bVar != null) {
            if (this.w) {
                return;
            }
            this.w = true;
            if (bVar.a()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Gz", "0");
                y();
                this.t = new ArrayList();
                g(context);
                return;
            }
            return;
        }
        throw new RuntimeException("mConfig cannot be null");
    }

    public boolean h(Thread thread, Throwable th) {
        Iterator V = l.V(this.v);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.l.b.d dVar = (com.xunmeng.pinduoduo.l.b.d) V.next();
            if (dVar.a(thread, th)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072GB\u0005\u0007%s\u0005\u0007%s", "0", th.toString(), dVar.getClass().getSimpleName());
                return true;
            }
        }
        return false;
    }

    public void i(Thread thread, Throwable th) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072GC", "0");
        d.c(thread, th);
    }

    public boolean j(int i, Thread thread, Throwable th) {
        this.t.add(new com.xunmeng.pinduoduo.l.d.a(th, System.currentTimeMillis()));
        Iterator V = l.V(this.u);
        while (V.hasNext()) {
            if (!((com.xunmeng.pinduoduo.l.a.b) V.next()).a(this.t, i, thread, th)) {
                return false;
            }
        }
        return true;
    }

    public String k() {
        b bVar = this.f16727a;
        if (bVar == null) {
            return null;
        }
        return bVar.g();
    }

    public boolean l(String str) {
        b bVar = this.f16727a;
        if (bVar == null) {
            return false;
        }
        return bVar.i(str);
    }

    public boolean m() {
        b bVar = this.f16727a;
        if (bVar == null) {
            return false;
        }
        return bVar.h();
    }

    public boolean n(String str) {
        b bVar = this.f16727a;
        if (bVar == null) {
            return false;
        }
        return bVar.l(str);
    }

    public boolean o(String str) {
        b bVar = this.f16727a;
        if (bVar == null) {
            return false;
        }
        return bVar.m(str);
    }

    public void p(List<com.xunmeng.pinduoduo.l.d.b> list) {
        b bVar = this.f16727a;
        if (bVar != null && bVar.j()) {
            e.a().b(list);
        }
    }

    public void q(com.xunmeng.pinduoduo.l.d.c cVar) {
        b bVar = this.f16727a;
        if (bVar != null && bVar.k()) {
            h.a().b(cVar);
        }
    }

    private a() {
        this.b = 0;
        this.w = false;
    }

    public boolean r(Throwable th) {
        int q = l.q(th);
        Pair<Integer, Boolean> pair = this.x;
        if (pair != null && q == p.b((Integer) pair.first)) {
            return p.g((Boolean) this.x.second);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        if (stackTrace == null) {
            this.x = new Pair<>(Integer.valueOf(q), false);
            return false;
        }
        for (int length = stackTrace.length - 1; length > -1; length--) {
            if (stackTrace.length - length > 20) {
                this.x = new Pair<>(Integer.valueOf(q), false);
                return false;
            }
            StackTraceElement stackTraceElement = stackTrace[length];
            if (l.R("android.view.Choreographer", stackTraceElement.getClassName()) && l.R("Choreographer.java", stackTraceElement.getFileName()) && l.R("doFrame", stackTraceElement.getMethodName())) {
                this.x = new Pair<>(Integer.valueOf(q), true);
                return true;
            }
        }
        this.x = new Pair<>(Integer.valueOf(q), false);
        return false;
    }

    public static a c() {
        return C0695a.f16729a;
    }

    public b d() {
        return this.f16727a;
    }

    public a e(b bVar) {
        this.f16727a = bVar;
        return this;
    }
}
