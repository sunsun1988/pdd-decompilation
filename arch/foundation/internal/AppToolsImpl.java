package com.xunmeng.pinduoduo.arch.foundation.internal;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.arch.foundation.a;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.arch.foundation.concurrent.Valuable;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppToolsImpl extends p {
    private static int D = 419652935;
    private static int E = 677589269;
    private final Application F;
    private final c.b G;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<Bundle> H;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<String> I;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<Integer> J;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<String> K;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<String> L;
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<Long> M;
    private final Valuable<String> N;
    private final Valuable<JSONObject> O;
    private final List<a.InterfaceC0459a> P;
    private final u Q;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer T(PackageInfo packageInfo) throws Exception {
        return Integer.valueOf(packageInfo.versionCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String V(PackageInfo packageInfo) throws Exception {
        if (packageInfo.versionName == null) {
            return "0.0.0";
        }
        return packageInfo.versionName;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String X(SparseArray sparseArray) throws Exception {
        okio.c cVar = (okio.c) sparseArray.get(E);
        if (cVar != null) {
            long v = cVar.v();
            if (v <= cVar.c()) {
                return cVar.F(v);
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JSONObject Y(SparseArray sparseArray) throws Exception {
        okio.c cVar = (okio.c) sparseArray.get(D);
        if (cVar != null) {
            return new JSONObject(cVar.E());
        }
        return new JSONObject();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SparseArray Z(c.a aVar, Exception exc) throws Exception {
        aVar.b("Find SignatureV2 IDs failed", exc);
        return new SparseArray();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String a() {
        String d = this.G.d();
        if (d == null) {
            return com.pushsdk.a.d;
        }
        return d;
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String b() {
        return this.F.getPackageName();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String c() {
        return this.L.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public long d() {
        return com.xunmeng.pinduoduo.aop_defensor.p.c(this.M.get());
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String e() {
        return this.I.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public int f() {
        return com.xunmeng.pinduoduo.aop_defensor.p.b(this.J.get());
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public <T> T g(String str) {
        return (T) this.F.getSystemService(str);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public String h() {
        return this.K.get();
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public boolean l() {
        if (this.Q.a() > 0) {
            return true;
        }
        return false;
    }

    public Bundle m() {
        return this.H.get();
    }

    public AppToolsImpl(final c.a aVar, final Application application, final c.b bVar) {
        this.F = application;
        this.G = bVar;
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.P = copyOnWriteArrayList;
        u uVar = new u(copyOnWriteArrayList);
        this.Q = uVar;
        application.registerActivityLifecycleCallbacks(uVar);
        final Valuable a2 = Valuable.a(new Callable(application) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.a

            /* renamed from: a  reason: collision with root package name */
            private final Application f8289a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                ApplicationInfo af;
                af = AppToolsImpl.af(this.f8289a);
                return af;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8289a = application;
            }
        });
        final Valuable a3 = Valuable.a(new Callable(application) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.b

            /* renamed from: a  reason: collision with root package name */
            private final Application f8301a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                PackageInfo ae;
                ae = AppToolsImpl.ae(this.f8301a);
                return ae;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8301a = application;
            }
        });
        this.H = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(a2) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.h

            /* renamed from: a  reason: collision with root package name */
            private final Valuable f8315a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                Bundle ad;
                ad = AppToolsImpl.ad(this.f8315a);
                return ad;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8315a = a2;
            }
        });
        this.L = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.i

            /* renamed from: a  reason: collision with root package name */
            private final AppToolsImpl f8316a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                return this.f8316a.B();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8316a = this;
            }
        });
        this.M = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(this) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.j

            /* renamed from: a  reason: collision with root package name */
            private final AppToolsImpl f8317a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                return this.f8317a.q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8317a = this;
            }
        });
        Valuable f = Valuable.a(new Callable(application) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.k

            /* renamed from: a  reason: collision with root package name */
            private final Application f8318a;

            @Override // java.util.concurrent.Callable
            public Object call() {
                SparseArray aa;
                aa = AppToolsImpl.aa(this.f8318a);
                return aa;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8318a = application;
            }
        }).f(new com.xunmeng.pinduoduo.arch.foundation.a.b(aVar) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.l

            /* renamed from: a  reason: collision with root package name */
            private final c.a f8319a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                SparseArray Z;
                Z = AppToolsImpl.Z(this.f8319a, (Exception) obj);
                return Z;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8319a = aVar;
            }
        });
        Valuable<JSONObject> h = f.c(m.f8320a).h();
        this.O = h;
        this.N = f.c(n.f8321a).h();
        this.C = h.c(o.f8322a).h();
        this.I = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(bVar, a3) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.c

            /* renamed from: a  reason: collision with root package name */
            private final c.b f8310a;
            private final Valuable b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                String U;
                U = AppToolsImpl.U(this.f8310a, this.b);
                return U;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8310a = bVar;
                this.b = a3;
            }
        });
        this.J = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(bVar, a3) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.d

            /* renamed from: a  reason: collision with root package name */
            private final c.b f8311a;
            private final Valuable b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                Integer S;
                S = AppToolsImpl.S(this.f8311a, this.b);
                return S;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8311a = bVar;
                this.b = a3;
            }
        });
        this.K = com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(application) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.e

            /* renamed from: a  reason: collision with root package name */
            private final Application f8312a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                String R;
                R = AppToolsImpl.R(this.f8312a);
                return R;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8312a = application;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String R(Application application) {
        String a2 = ab.a(application);
        if (TextUtils.isEmpty(a2)) {
            return EBizType.UNKNOWN_BIZCODE;
        }
        return a2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer S(c.b bVar, Valuable valuable) {
        int c = bVar.c();
        if (c >= 0) {
            return Integer.valueOf(c);
        }
        return (Integer) valuable.c(f.f8313a).e(0).get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String U(c.b bVar, Valuable valuable) {
        String b = bVar.b();
        if (b != null) {
            return b;
        }
        return (String) valuable.c(g.f8314a).e("0.0.0").get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ SparseArray aa(Application application) throws Exception {
        return com.xunmeng.pinduoduo.arch.foundation.internal.b.d.a(application.getApplicationInfo().sourceDir);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public /* synthetic */ Long q() {
        String string = m().getString("volantis.internalNo");
        if (!TextUtils.isEmpty(string)) {
            try {
                return Long.valueOf(Long.parseLong(string.substring(0, string.length() - 1)));
            } catch (RuntimeException unused) {
            }
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public /* synthetic */ String B() {
        return m().getString("volantis.subtype", com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Bundle ad(Valuable valuable) {
        Bundle bundle;
        try {
            bundle = ((ApplicationInfo) valuable.get()).metaData;
        } catch (Exception unused) {
            bundle = null;
        }
        if (bundle == null) {
            return Bundle.EMPTY;
        }
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ PackageInfo ae(Application application) throws Exception {
        return com.xunmeng.pinduoduo.aop_defensor.d.a(application.getPackageManager(), application.getPackageName(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ApplicationInfo af(Application application) throws Exception {
        return application.getPackageManager().getApplicationInfo(application.getPackageName(), TDnsSourceType.kDSourceSession);
    }

    @Override // com.xunmeng.pinduoduo.arch.foundation.a
    public Valuable<String> i() {
        return this.N;
    }
}
