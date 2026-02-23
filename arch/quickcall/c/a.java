package com.xunmeng.pinduoduo.arch.quickcall.c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.ah;
import okhttp3.v;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static String U = "/network.mp4";
    private static a V = null;
    private static String W = "bytes=0-49999";
    private static boolean X = true;
    private static boolean Y = false;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8357a = null;
    public static int b = 3;
    public static int c = 3;
    public static boolean d = false;
    public static boolean h = true;
    public HashMap<String, l> g = new HashMap<>();
    public OkHttpClient e = new OkHttpClient.a().aa(com.xunmeng.pinduoduo.arch.quickcall.c.c.d()).am(new com.xunmeng.pinduoduo.arch.quickcall.c.b()).ao();
    public PddHandler f = com.xunmeng.pinduoduo.net_interface.hera.c.a();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.quickcall.c.a$22  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass22 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8372a;
        final /* synthetic */ c b;
        final /* synthetic */ int c;
        final /* synthetic */ b d;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8372a, false, 21059).f1422a) {
                return;
            }
            final HashMap hashMap = new HashMap();
            c cVar = this.b;
            if (cVar != null && cVar.f8402a != null && this.b.f8402a.size() > 0) {
                List<String> p = a.this.p(this.b.f8402a, a.c);
                for (String str : p) {
                    if (!TextUtils.isEmpty(str)) {
                        hashMap.put(str, null);
                    }
                }
                for (final String str2 : p) {
                    if (!TextUtils.isEmpty(str2)) {
                        long elapsedRealtime = SystemClock.elapsedRealtime();
                        final List<String> c = com.xunmeng.pinduoduo.arch.quickcall.c.c.d().c(str2);
                        final long elapsedRealtime2 = SystemClock.elapsedRealtime() - elapsedRealtime;
                        a aVar = a.this;
                        int i = this.c;
                        if (i <= 0) {
                            i = a.b;
                        }
                        a.this.q(new f(aVar.p(c, i), this.b.b, str2), new e() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.22.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f8373a;

                            @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.e
                            public void g(final g gVar) {
                                if (com.android.efix.d.c(new Object[]{gVar}, this, f8373a, false, 21057).f1422a) {
                                    return;
                                }
                                a.this.f.post("IpTestManager#getHostSpeed3", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.22.1.1

                                    /* renamed from: a  reason: collision with root package name */
                                    public static com.android.efix.a f8374a;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (com.android.efix.d.c(new Object[0], this, f8374a, false, 21062).f1422a) {
                                            return;
                                        }
                                        a.this.o(gVar, elapsedRealtime2);
                                        C0468a c0468a = new C0468a();
                                        c0468a.f8401a = str2;
                                        c0468a.b = c;
                                        g gVar2 = gVar;
                                        if (gVar2 != null && gVar2.f8405a != null && c0468a.c != null) {
                                            c0468a.c.clear();
                                            c0468a.c.putAll(gVar.f8405a);
                                        }
                                        hashMap.put(str2, c0468a);
                                        d r = a.r(hashMap);
                                        if (r != null) {
                                            AnonymousClass22.this.d.a(r);
                                        }
                                    }
                                });
                            }

                            @Override // com.xunmeng.pinduoduo.arch.quickcall.c.a.e
                            public void h(final Exception exc) {
                                if (com.android.efix.d.c(new Object[]{exc}, this, f8373a, false, 21061).f1422a) {
                                    return;
                                }
                                a.this.f.post("IpTestManager#getHostSpeed4", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.22.1.2

                                    /* renamed from: a  reason: collision with root package name */
                                    public static com.android.efix.a f8375a;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        if (com.android.efix.d.c(new Object[0], this, f8375a, false, 21058).f1422a) {
                                            return;
                                        }
                                        C0468a c0468a = new C0468a();
                                        c0468a.b = c;
                                        c0468a.d = exc;
                                        hashMap.put(str2, c0468a);
                                        d r = a.r(hashMap);
                                        if (r != null) {
                                            AnonymousClass22.this.d.a(r);
                                        }
                                    }
                                });
                            }
                        });
                    }
                }
                return;
            }
            a.this.f.post("IpTestManager#getHostSpeed5", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.22.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8376a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8376a, false, 21060).f1422a) {
                        return;
                    }
                    AnonymousClass22.this.d.b(new Exception("host list is invalid"));
                }
            });
        }

        AnonymousClass22(c cVar, int i, b bVar) {
            this.b = cVar;
            this.c = i;
            this.d = bVar;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.quickcall.c.a$26  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass26 implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8380a;
        final /* synthetic */ HashMap b;
        final /* synthetic */ e c;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f8380a, false, 21066).f1422a) {
                return;
            }
            for (final String str : this.b.keySet()) {
                final m mVar = (m) this.b.get(str);
                if (mVar.f8410a != 0) {
                    a.this.e.aQ((af) mVar.f8410a).enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.26.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f8381a;

                        @Override // okhttp3.g
                        public void f(okhttp3.f fVar, final IOException iOException) {
                            if (com.android.efix.d.c(new Object[]{fVar, iOException}, this, f8381a, false, 21072).f1422a) {
                                return;
                            }
                            a.this.f.post("IpTestManager#getIpSpeed4", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.26.1.1

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f8382a;

                                /* JADX WARN: Type inference failed for: r0v3, types: [V, com.xunmeng.pinduoduo.arch.quickcall.c.a$h] */
                                @Override // java.lang.Runnable
                                public void run() {
                                    if (com.android.efix.d.c(new Object[0], this, f8382a, false, 21069).f1422a) {
                                        return;
                                    }
                                    ?? hVar = new h();
                                    hVar.m = iOException;
                                    hVar.n = true;
                                    mVar.b = hVar;
                                    a.this.T(str, 3);
                                    g s = a.s(AnonymousClass26.this.b);
                                    if (s != null) {
                                        AnonymousClass26.this.c.g(s);
                                    }
                                }
                            });
                        }

                        @Override // okhttp3.g
                        public void g(okhttp3.f fVar, ah ahVar) throws IOException {
                            byte[] bArr;
                            final v vVar;
                            if (com.android.efix.d.c(new Object[]{fVar, ahVar}, this, f8381a, false, 21074).f1422a) {
                                return;
                            }
                            final int i = -1;
                            final byte[] bArr2 = null;
                            v vVar2 = null;
                            if (ahVar != null) {
                                try {
                                    try {
                                        if (ahVar.x() != null) {
                                            bArr = ahVar.x().j();
                                        } else {
                                            bArr = null;
                                        }
                                    } catch (Throwable th) {
                                        ahVar.close();
                                        throw th;
                                    }
                                } catch (Exception unused) {
                                    bArr = null;
                                }
                                try {
                                    i = ahVar.p();
                                    vVar2 = ahVar.v();
                                } catch (Exception unused2) {
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072s2", "0");
                                    ahVar.close();
                                    vVar = vVar2;
                                    bArr2 = bArr;
                                    a.this.f.post("IpTestManager#getIpSpeed5", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.26.1.2

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f8383a;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r1v3, types: [V, com.xunmeng.pinduoduo.arch.quickcall.c.a$h] */
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            byte[] bArr3;
                                            if (com.android.efix.d.c(new Object[0], this, f8383a, false, 21070).f1422a) {
                                                return;
                                            }
                                            ?? hVar = new h();
                                            hVar.f8406a = i;
                                            hVar.c = vVar;
                                            l lVar = a.this.g.get(str);
                                            if (lVar != null) {
                                                lVar.H = i;
                                                if (lVar.E > 0 && (bArr3 = bArr2) != null) {
                                                    double length = bArr3.length;
                                                    double d = ((float) lVar.E) * 1.024f;
                                                    Double.isNaN(length);
                                                    Double.isNaN(d);
                                                    hVar.b = length / d;
                                                    Logger.logI("IpTestManager", "realdIp:" + lVar.w + ", ipSpeed:" + hVar.b + "kB/s", "0");
                                                }
                                                a.this.t(hVar, lVar);
                                            } else {
                                                Logger.logE(com.pushsdk.a.d, "\u0005\u00072so\u0005\u0007%s", "0", str);
                                            }
                                            a.this.T(str, 4);
                                            mVar.b = hVar;
                                            g s = a.s(AnonymousClass26.this.b);
                                            if (s != null) {
                                                AnonymousClass26.this.c.g(s);
                                            }
                                        }
                                    });
                                }
                                ahVar.close();
                                vVar = vVar2;
                                bArr2 = bArr;
                            } else {
                                vVar = null;
                            }
                            a.this.f.post("IpTestManager#getIpSpeed5", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.26.1.2

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f8383a;

                                /* JADX WARN: Multi-variable type inference failed */
                                /* JADX WARN: Type inference failed for: r1v3, types: [V, com.xunmeng.pinduoduo.arch.quickcall.c.a$h] */
                                @Override // java.lang.Runnable
                                public void run() {
                                    byte[] bArr3;
                                    if (com.android.efix.d.c(new Object[0], this, f8383a, false, 21070).f1422a) {
                                        return;
                                    }
                                    ?? hVar = new h();
                                    hVar.f8406a = i;
                                    hVar.c = vVar;
                                    l lVar = a.this.g.get(str);
                                    if (lVar != null) {
                                        lVar.H = i;
                                        if (lVar.E > 0 && (bArr3 = bArr2) != null) {
                                            double length = bArr3.length;
                                            double d = ((float) lVar.E) * 1.024f;
                                            Double.isNaN(length);
                                            Double.isNaN(d);
                                            hVar.b = length / d;
                                            Logger.logI("IpTestManager", "realdIp:" + lVar.w + ", ipSpeed:" + hVar.b + "kB/s", "0");
                                        }
                                        a.this.t(hVar, lVar);
                                    } else {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072so\u0005\u0007%s", "0", str);
                                    }
                                    a.this.T(str, 4);
                                    mVar.b = hVar;
                                    g s = a.s(AnonymousClass26.this.b);
                                    if (s != null) {
                                        AnonymousClass26.this.c.g(s);
                                    }
                                }
                            });
                        }
                    });
                }
            }
        }

        AnonymousClass26(HashMap hashMap, e eVar) {
            this.b = hashMap;
            this.c = eVar;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.quickcall.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0468a {

        /* renamed from: a  reason: collision with root package name */
        public String f8401a;
        public List<String> b = new ArrayList();
        public Map<String, h> c = new HashMap();
        public Exception d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        void a(d dVar);

        void b(Exception exc);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public List<String> f8403a = new ArrayList();
        public HashMap<String, C0468a> b = new HashMap<>();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface e {
        void g(g gVar);

        void h(Exception exc);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class g {

        /* renamed from: a  reason: collision with root package name */
        public Map<String, h> f8405a = new HashMap();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class h {

        /* renamed from: a  reason: collision with root package name */
        public int f8406a;
        public double b;
        public v c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public String l;
        public Exception m;
        public boolean n;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface i {
        void a(okhttp3.f fVar, k kVar);

        void b(okhttp3.f fVar, k kVar, Exception exc);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class k {

        /* renamed from: a  reason: collision with root package name */
        public int f8408a;
        public String b;
        public v c;
        public long d;
        public long e;
        public long f;
        public long g;
        public long h;
        public long i;
        public long j;
        public long k;
        public String l;
        public long m;
        public long n;
        public long o;
        public long p;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class l {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f8409a;
        long A;
        long B;
        long C;
        long D;
        long E;
        long F;
        boolean G;
        String I;
        long c;
        long d;
        long e;
        long f;
        long g;
        long h;
        long i;
        long j;
        long k;
        long l;
        long m;
        long n;
        long o;
        long p;
        long q;
        long r;
        long s;
        long t;
        long u;
        long v;
        String w;
        long x;
        long y;
        long z;
        String b = com.pushsdk.a.d;
        int H = -1;

        public String toString() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8409a, false, 21101);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "RequestTsModel{tag='" + this.b + "', callStartTs=" + this.c + ", dnsStartTs=" + this.d + ", dnsEndTs=" + this.e + ", connectStartTs=" + this.f + ", secureConnectStartTs=" + this.g + ", secureConnectEndTs=" + this.h + ", connectEndTs=" + this.i + ", connectFailedTs=" + this.j + ", connectionAcquiredTs=" + this.k + ", connectionReleasedTs=" + this.l + ", requestHeadersStartTs=" + this.m + ", requestHeadersEndTs=" + this.n + ", requestBodyStartTs=" + this.o + ", requestBodyEndTs=" + this.p + ", responseHeadersStartTs=" + this.q + ", responseHeadersEndTs=" + this.r + ", responseBodyStartTs=" + this.s + ", responseBodyEndTs=" + this.t + ", callEndTs=" + this.u + ", callEndFailed=" + this.v + ", realIp='" + this.w + "', dnsCost=" + this.x + ", connectCost=" + this.y + ", secureCost=" + this.z + ", requestHeadersCost=" + this.A + ", requestBodyCost=" + this.B + ", responseHeaderCost=" + this.C + ", responseBodyCost=" + this.D + ", allCost=" + this.E + ", requestFail=" + this.G + ", httpCode=" + this.H + ", errorMsg='" + this.I + "'}";
        }
    }

    public static boolean l() {
        boolean z;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f8357a, true, 21093);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        boolean z2 = d;
        if (z2 && X && Y) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ug\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(X), Boolean.valueOf(Y));
        return z;
    }

    public static a m() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f8357a, true, 21100);
        if (c2.f1422a) {
            return (a) c2.b;
        }
        if (V == null) {
            synchronized (a.class) {
                if (V == null) {
                    V = new a();
                }
            }
        }
        return V;
    }

    public static d r(HashMap<String, C0468a> hashMap) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{hashMap}, null, f8357a, true, 21112);
        if (c2.f1422a) {
            return (d) c2.b;
        }
        d dVar = new d();
        for (String str : hashMap.keySet()) {
            C0468a c0468a = hashMap.get(str);
            if (c0468a == null) {
                return null;
            }
            if (dVar.b != null) {
                dVar.b.put(str, c0468a);
            }
        }
        return dVar;
    }

    public static g s(HashMap<String, m<af, h>> hashMap) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{hashMap}, null, f8357a, true, 21114);
        if (c2.f1422a) {
            return (g) c2.b;
        }
        g gVar = new g();
        for (String str : hashMap.keySet()) {
            m<af, h> mVar = hashMap.get(str);
            if (mVar.b == null) {
                return null;
            }
            if (gVar.f8405a != null) {
                gVar.f8405a.put(str, mVar.b);
            }
        }
        return gVar;
    }

    public void A(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21159).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordsecureConnectStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.33

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8393a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8393a, false, 21092).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.g = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sf\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void B(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21171).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordSecureConnectEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.34

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8394a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8394a, false, 21095).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.h = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072se\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void C(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21172).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordConnectEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8369a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8369a, false, 21037).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.i = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rB\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void D(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21173).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordConnectFailed", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8389a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8389a, false, 21038).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.j = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rA\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void E(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21174).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordConnectionAcquired", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8396a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8396a, false, 21031).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.k = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rx\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void F(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21176).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordConectionReleased", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.6

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8397a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8397a, false, 21033).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.l = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rU\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void G(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21178).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManger#recordRequestHeadersStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.7

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8398a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8398a, false, 21036).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.m = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rT\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void H(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21181).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordRequestHeadersEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.8

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8399a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8399a, false, 21032).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.n = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rS\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void I(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21182).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordRequestBodyStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.9

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8400a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8400a, false, 21034).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.o = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rR\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void J(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21185).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordRequestBodyEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.10

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8359a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8359a, false, 21039).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.p = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rQ\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void K(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21186).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordResponseHeadersStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.11

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8360a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8360a, false, 21041).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.q = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rP\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void L(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21187).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordResponseHeadersEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.13

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8362a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8362a, false, 21044).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.r = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072rL\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void M(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21188).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordResponseBodyStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.14

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8363a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8363a, false, 21045).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.s = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sc\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void N(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21189).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordResponseBodyEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.15

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8364a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8364a, false, 21046).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.t = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sb\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void O(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21190).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordCallEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.17

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8366a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8366a, false, 21050).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.u = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072s9\u0005\u0007%s", "0", str);
                        }
                        a.this.S(lVar);
                    }
                }
            });
        }
    }

    public void P(final String str, final Exception exc) {
        if (!com.android.efix.d.c(new Object[]{str, exc}, this, f8357a, false, 21192).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordCallFailed", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.18

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8367a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    String str2;
                    if (!com.android.efix.d.c(new Object[0], this, f8367a, false, 21048).f1422a && (lVar = a.this.g.get(str)) != null) {
                        long j2 = elapsedRealtime;
                        lVar.v = j2;
                        lVar.u = j2;
                        lVar.G = true;
                        Exception exc2 = exc;
                        if (exc2 != null) {
                            str2 = exc2.getMessage();
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        lVar.I = str2;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072s8\u0005\u0007%s", "0", str);
                        }
                        a.this.S(lVar);
                    }
                }
            });
        }
    }

    public void Q(final String str, final String str2) {
        if (!com.android.efix.d.c(new Object[]{str, str2}, this, f8357a, false, 21193).f1422a && !TextUtils.isEmpty(str)) {
            this.f.post("IpTestManager#recordVip", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.19

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8368a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8368a, false, 21049).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.w = str2;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072s7\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                        }
                    }
                }
            });
        }
    }

    public void R(final String str, final long j2) {
        if (!com.android.efix.d.c(new Object[]{str, new Long(j2)}, this, f8357a, false, 21194).f1422a && !TextUtils.isEmpty(str)) {
            this.f.post("IpTestManger#recordServerCost", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.20

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8370a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8370a, false, 21052).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.F = j2;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072s6\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(j2));
                        }
                    }
                }
            });
        }
    }

    public void S(l lVar) {
        if (!com.android.efix.d.c(new Object[]{lVar}, this, f8357a, false, 21195).f1422a && lVar != null) {
            if (lVar.d > 0 && lVar.e > 0) {
                lVar.x = lVar.e - lVar.d;
            }
            if (lVar.f > 0 && lVar.i > 0) {
                lVar.y = lVar.i - lVar.f;
            }
            if (lVar.h > 0 && lVar.g > 0) {
                lVar.z = lVar.h - lVar.g;
            }
            lVar.y -= lVar.z;
            if (lVar.n > 0 && lVar.m > 0) {
                lVar.A = lVar.n - lVar.m;
            }
            if (lVar.p > 0 && lVar.o > 0) {
                lVar.B = lVar.p - lVar.o;
            }
            if (lVar.r > 0 && lVar.q > 0) {
                lVar.C = lVar.r - lVar.q;
            }
            if (lVar.t > 0 && lVar.s > 0) {
                lVar.D = lVar.t - lVar.s;
            }
            if (lVar.u > 0 && lVar.c > 0) {
                lVar.E = lVar.u - lVar.c;
            }
            if (h) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072yu\u0005\u0007%s\u0005\u0007%s", "0", lVar.b, lVar.toString());
            }
        }
    }

    public void T(final String str, final int i2) {
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i2)}, this, f8357a, false, 21196).f1422a && !TextUtils.isEmpty(str)) {
            this.f.post("IpTestManager#removeModel", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.21

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8371a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8371a, false, 21054).f1422a) {
                        return;
                    }
                    l remove = a.this.g.remove(str);
                    if (remove != null && AbTest.instance().isFlowControl("ab_enable_report_ipSpeed_result_to_cmtv_5190", false)) {
                        HashMap hashMap = new HashMap();
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        hashMap.put("ip", remove.w);
                        hashMap3.put("tag", remove.b);
                        hashMap3.put("httpCode", String.valueOf(remove.H));
                        hashMap3.put("errorMsg", String.valueOf(remove.I));
                        hashMap3.put("requestFail", String.valueOf(remove.G));
                        hashMap2.put("dnsCost", Long.valueOf(remove.x));
                        hashMap2.put("connectCost", Long.valueOf(remove.y));
                        hashMap2.put("secureCost", Long.valueOf(remove.z));
                        hashMap2.put("requestHeadersCost", Long.valueOf(remove.A));
                        hashMap2.put("requestBodyCost", Long.valueOf(remove.B));
                        hashMap2.put("responseHeaderCost", Long.valueOf(remove.C));
                        hashMap2.put("responseBodyCost", Long.valueOf(remove.D));
                        hashMap2.put("allCost", Long.valueOf(remove.E));
                        ITracker.cmtKV().E(10371L, hashMap, hashMap3, hashMap2);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072s5\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap3, hashMap2);
                    }
                    if (a.h) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sl\u0005\u0007%s\u0005\u0007%d", "0", str, Integer.valueOf(i2));
                    }
                }
            });
        }
    }

    public void i(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f8357a, false, 21067).f1422a) {
            return;
        }
        X = z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sd\u0005\u0007%s", "0", Boolean.valueOf(z));
    }

    public void j(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f8357a, false, 21071).f1422a) {
            return;
        }
        Y = z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sK\u0005\u0007%s", "0", Boolean.valueOf(z));
    }

    public void n(c cVar, final b bVar, int i2) {
        if (com.android.efix.d.c(new Object[]{cVar, bVar, new Integer(i2)}, this, f8357a, false, 21103).f1422a) {
            return;
        }
        if (bVar == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072uR", "0");
        } else if (!l()) {
            this.f.post("IpTestManager#getHostSpeed1", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.16

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8365a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8365a, false, 21047).f1422a) {
                        return;
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072sa", "0");
                    bVar.b(new Exception("current not allow ipSpeed"));
                }
            });
        } else {
            this.f.post("IpTestManager#getHostSpeed2", new AnonymousClass22(cVar, i2, bVar));
        }
    }

    public void o(g gVar, long j2) {
        h hVar;
        if (!com.android.efix.d.c(new Object[]{gVar, new Long(j2)}, this, f8357a, false, 21106).f1422a && gVar != null && gVar.f8405a != null) {
            for (String str : gVar.f8405a.keySet()) {
                if (!TextUtils.isEmpty(str) && (hVar = gVar.f8405a.get(str)) != null) {
                    hVar.d = j2;
                }
            }
        }
    }

    public List<String> p(List<String> list, int i2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list, new Integer(i2)}, this, f8357a, false, 21108);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > i2) {
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(list.get(i3));
            }
            return arrayList;
        }
        return list;
    }

    public void q(f fVar, final e eVar) {
        String str;
        String sb;
        String str2;
        if (com.android.efix.d.c(new Object[]{fVar, eVar}, this, f8357a, false, 21109).f1422a) {
            return;
        }
        if (eVar == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072vv", "0");
        } else if (!l()) {
            this.f.post("IpTestManager#getIpSpeed1", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.24

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8378a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8378a, false, 21064).f1422a) {
                        return;
                    }
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00072s3", "0");
                    eVar.h(new Exception("current not allow ipSpeed"));
                }
            });
        } else if (fVar != null && fVar.f8404a != null && fVar.f8404a.size() > 0 && eVar != null && !TextUtils.isEmpty(fVar.c)) {
            HashMap hashMap = new HashMap();
            for (String str3 : fVar.f8404a) {
                if (com.xunmeng.pinduoduo.net_base.hera.a.d.e(str3)) {
                    if (com.xunmeng.pinduoduo.net_base.hera.a.d.c(str3)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("http://");
                        sb2.append(str3);
                        if (!TextUtils.isEmpty(fVar.b)) {
                            str2 = fVar.b;
                        } else {
                            str2 = U;
                        }
                        sb2.append(str2);
                        sb = sb2.toString();
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("http://[");
                        sb3.append(str3);
                        sb3.append("]");
                        if (!TextUtils.isEmpty(fVar.b)) {
                            str = fVar.b;
                        } else {
                            str = U;
                        }
                        sb3.append(str);
                        sb = sb3.toString();
                    }
                    String str4 = StringUtil.get32UUID();
                    af y = new af.a().l(sb).t("GET", null).n("Host", fVar.c).n("Range", W).u(str4).y();
                    if (h) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072w9\u0005\u0007%s", "0", y.toString());
                    }
                    hashMap.put(str4, new m(y, null));
                } else {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072wa\u0005\u0007%s", "0", str3);
                }
            }
            if (hashMap.isEmpty()) {
                this.f.post("IpTestManager#getIpSpeed2", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.25

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f8379a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f8379a, false, 21065).f1422a) {
                            return;
                        }
                        eVar.h(new Exception("ip is invalid!"));
                    }
                });
            } else {
                this.f.post("IpTestManager#getIpSpeed3", new AnonymousClass26(hashMap, eVar));
            }
        } else {
            this.f.post("IpTestManager#getIpSpeed6", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.27

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8384a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8384a, false, 21068).f1422a) {
                        return;
                    }
                    eVar.h(new Exception("argus  has problem!"));
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072sn", "0");
                }
            });
        }
    }

    public void v(j jVar, final i iVar) {
        if (com.android.efix.d.c(new Object[]{jVar, iVar}, this, f8357a, false, 21115).f1422a) {
            return;
        }
        try {
            if (iVar == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072vv", "0");
                return;
            }
            final String str = "probe" + StringUtil.get32UUID();
            if (jVar != null && jVar.f8407a != null && jVar.f8407a.j() != null) {
                if (iVar == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072xf", "0");
                    return;
                } else {
                    this.e.aQ(jVar.f8407a.t().l(jVar.f8407a.j().toString()).n("Connection", "close").v(j.class, jVar).u(str).y()).enqueue(new okhttp3.g() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.28

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f8385a;

                        @Override // okhttp3.g
                        public void f(final okhttp3.f fVar, final IOException iOException) {
                            if (com.android.efix.d.c(new Object[]{fVar, iOException}, this, f8385a, false, 21073).f1422a) {
                                return;
                            }
                            a.this.f.post("IpTestManager#getProbeTestResult", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.28.1

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f8386a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (com.android.efix.d.c(new Object[0], this, f8386a, false, 21075).f1422a) {
                                        return;
                                    }
                                    IOException iOException2 = iOException;
                                    if (iOException2 != null) {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072sm\u0005\u0007%s", "0", iOException2.getMessage());
                                    }
                                    k kVar = new k();
                                    l lVar = a.this.g.get(str);
                                    if (lVar != null) {
                                        a.this.u(kVar, lVar);
                                    } else {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072sk\u0005\u0007%s", "0", str);
                                    }
                                    i iVar2 = iVar;
                                    okhttp3.f fVar2 = fVar;
                                    IOException iOException3 = iOException;
                                    if (iOException3 == null) {
                                        iOException3 = new IOException("originException is null!");
                                    }
                                    iVar2.b(fVar2, kVar, iOException3);
                                    a.this.T(str, 1);
                                }
                            });
                        }

                        @Override // okhttp3.g
                        public void g(final okhttp3.f fVar, ah ahVar) throws IOException {
                            String str2;
                            final v vVar;
                            final int i2;
                            if (com.android.efix.d.c(new Object[]{fVar, ahVar}, this, f8385a, false, 21086).f1422a) {
                                return;
                            }
                            int i3 = -1;
                            v vVar2 = null;
                            final String str3 = com.pushsdk.a.d;
                            if (ahVar != null) {
                                try {
                                    try {
                                        if (ahVar.x() != null) {
                                            str2 = ahVar.x().l();
                                        } else {
                                            str2 = com.pushsdk.a.d;
                                        }
                                    } catch (Throwable th) {
                                        ahVar.close();
                                        throw th;
                                    }
                                } catch (Exception unused) {
                                    str2 = com.pushsdk.a.d;
                                }
                                try {
                                    i3 = ahVar.p();
                                    vVar2 = ahVar.v();
                                } catch (Exception unused2) {
                                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072s2", "0");
                                    ahVar.close();
                                    vVar = vVar2;
                                    str3 = str2;
                                    i2 = i3;
                                    a.this.f.post("IpTestManager#getProbeTestResult1", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.28.2

                                        /* renamed from: a  reason: collision with root package name */
                                        public static com.android.efix.a f8387a;

                                        @Override // java.lang.Runnable
                                        public void run() {
                                            if (com.android.efix.d.c(new Object[0], this, f8387a, false, 21077).f1422a) {
                                                return;
                                            }
                                            k kVar = new k();
                                            kVar.b = str3;
                                            kVar.f8408a = i2;
                                            kVar.c = vVar;
                                            l lVar = a.this.g.get(str);
                                            if (lVar != null) {
                                                a.this.u(kVar, lVar);
                                            } else {
                                                Logger.logE(com.pushsdk.a.d, "\u0005\u00072sk\u0005\u0007%s", "0", str);
                                            }
                                            iVar.a(fVar, kVar);
                                            a.this.T(str, 2);
                                        }
                                    });
                                }
                                ahVar.close();
                                vVar = vVar2;
                                str3 = str2;
                                i2 = i3;
                            } else {
                                vVar = null;
                                i2 = -1;
                            }
                            a.this.f.post("IpTestManager#getProbeTestResult1", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.28.2

                                /* renamed from: a  reason: collision with root package name */
                                public static com.android.efix.a f8387a;

                                @Override // java.lang.Runnable
                                public void run() {
                                    if (com.android.efix.d.c(new Object[0], this, f8387a, false, 21077).f1422a) {
                                        return;
                                    }
                                    k kVar = new k();
                                    kVar.b = str3;
                                    kVar.f8408a = i2;
                                    kVar.c = vVar;
                                    l lVar = a.this.g.get(str);
                                    if (lVar != null) {
                                        a.this.u(kVar, lVar);
                                    } else {
                                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072sk\u0005\u0007%s", "0", str);
                                    }
                                    iVar.a(fVar, kVar);
                                    a.this.T(str, 2);
                                }
                            });
                        }
                    });
                    return;
                }
            }
            this.f.post("IpTestManager#getProbeTestResult2", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.12

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8361a;

                @Override // java.lang.Runnable
                public void run() {
                    i iVar2;
                    if (!com.android.efix.d.c(new Object[0], this, f8361a, false, 21043).f1422a && (iVar2 = iVar) != null) {
                        iVar2.b(null, null, new Exception("ProbeRequest is null!"));
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072rO", "0");
                    }
                }
            });
        } catch (Exception e2) {
            this.f.post("IpTestManager#getProbeTestResult3", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.23

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8377a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8377a, false, 21063).f1422a) {
                        return;
                    }
                    i iVar2 = iVar;
                    if (iVar2 != null) {
                        iVar2.b(null, null, e2);
                    }
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072s4\u0005\u0007%s", "0", e2.getMessage());
                }
            });
        }
    }

    public void w(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21135).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordCallStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.29

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8388a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f8388a, false, 21082).f1422a) {
                        return;
                    }
                    l lVar = a.this.g.get(str);
                    if (lVar == null) {
                        lVar = new l();
                        lVar.b = str;
                        a.this.g.put(str, lVar);
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sj\u0005\u0007%s", "0", str);
                        }
                    }
                    lVar.c = elapsedRealtime;
                    if (a.h) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sB\u0005\u0007%s", "0", str);
                    }
                }
            });
        }
    }

    public void x(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21149).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordDnsStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.30

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8390a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8390a, false, 21084).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.d = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072si\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void y(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21151).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordDnsEnd", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.31

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8391a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8391a, false, 21087).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.e = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sh\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    public void z(final String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8357a, false, 21157).f1422a && !TextUtils.isEmpty(str)) {
            final long elapsedRealtime = SystemClock.elapsedRealtime();
            this.f.post("IpTestManager#recordConnectStart", new Runnable() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.32

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f8392a;

                @Override // java.lang.Runnable
                public void run() {
                    l lVar;
                    if (!com.android.efix.d.c(new Object[0], this, f8392a, false, 21090).f1422a && (lVar = a.this.g.get(str)) != null) {
                        lVar.f = elapsedRealtime;
                        if (a.h) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sg\u0005\u0007%s", "0", str);
                        }
                    }
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public List<String> f8402a;
        public String b;
        public int c;

        public c(List<String> list, String str, int i) {
            this.f8402a = list;
            this.b = str;
            this.c = i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class f {

        /* renamed from: a  reason: collision with root package name */
        public List<String> f8404a;
        public String b;
        public String c;

        public f(List<String> list, String str, String str2) {
            this.f8404a = list;
            this.b = str;
            this.c = str2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public af f8407a;
        public String b;

        public j(af afVar, String str) {
            this.f8407a = afVar;
            this.b = str;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class m<K, V> {

        /* renamed from: a  reason: collision with root package name */
        public K f8410a;
        public V b;

        public m(K k, V v) {
            this.f8410a = k;
            this.b = v;
        }
    }

    public void k(String str, boolean z) {
        if (!com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8357a, false, 21089).f1422a && !TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                c = jSONObject.optInt("hostMaxNum", 3);
                b = jSONObject.optInt("ipMaxNum", 3);
                W = jSONObject.optString("range", "bytes=0-49999");
                U = jSONObject.optString("defaultPath", "/network.mp4");
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072tg\u0005\u0007%d\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(c), Integer.valueOf(b), W, Boolean.valueOf(z));
            } catch (Exception e2) {
                c = 3;
                b = 3;
                W = "bytes=0-49999";
                U = "/network.mp4";
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072tK\u0005\u0007%s", "0", e2.getMessage());
            }
        }
    }

    public void t(h hVar, l lVar) {
        hVar.k = lVar.E;
        hVar.d = lVar.x;
        hVar.e = lVar.y;
        hVar.f = lVar.z;
        hVar.g = lVar.A;
        hVar.h = lVar.B;
        hVar.i = lVar.C;
        hVar.j = lVar.D;
        hVar.l = lVar.w;
    }

    public void u(k kVar, l lVar) {
        kVar.k = lVar.E;
        kVar.d = lVar.x;
        kVar.e = lVar.y;
        kVar.f = lVar.z;
        kVar.g = lVar.A;
        kVar.h = lVar.B;
        kVar.i = lVar.C;
        kVar.j = lVar.D;
        kVar.l = lVar.w;
        kVar.n = lVar.C;
        kVar.m = lVar.F;
        if (lVar.t > 0 && lVar.r > 0) {
            kVar.p = lVar.t - lVar.r;
        }
    }

    private a() {
        boolean isTrue = AbTest.isTrue("ab_enable_ipspeed_5190", true);
        d = isTrue;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072rJ\u0005\u0007%s", "0", Boolean.valueOf(isTrue));
        AbTest.registerKeyChangeListener("ab_enable_ipspeed_5190", false, new com.xunmeng.core.ab.api.d() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8358a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f8358a, false, 21029).f1422a) {
                    return;
                }
                a.d = AbTest.isTrue("ab_enable_ipspeed_5190", true);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072rC\u0005\u0007%s", "0", Boolean.valueOf(a.d));
            }
        });
        k(Configuration.getInstance().getConfiguration("Network.config_for_ip_test_speed", com.pushsdk.a.d), true);
        Configuration.getInstance().registerListener("Network.config_for_ip_test_speed", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.arch.quickcall.c.a.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8395a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, f8395a, false, 21035).f1422a && TextUtils.equals("Network.config_for_ip_test_speed", str)) {
                    a.this.k(str3, false);
                }
            }
        });
    }
}
