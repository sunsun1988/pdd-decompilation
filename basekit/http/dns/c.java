package com.xunmeng.pinduoduo.basekit.http.dns;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8766a;
    private static volatile c q;
    private static final AtomicBoolean r = new AtomicBoolean(false);
    private f s;
    private Class<? extends f> t;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements f {
        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public void g(String str, boolean z) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072Jy", "0");
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public String l() {
            return g.a(this);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public List n(String str) {
            return g.b(this, str);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public List o(String str, List list) {
            return g.c(this, str, list);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public boolean p(String str) {
            return g.d(this, str);
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public e d(String str, String str2, String str3, String str4, List<String> list, boolean z) {
            return null;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public void f(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public boolean e(String str, String str2) {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public int c() {
            return 0;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public boolean h() {
            return true;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public long i() {
            return -1L;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public boolean j() {
            return true;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public String k() {
            return com.pushsdk.a.d;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
        public boolean m() {
            return true;
        }
    }

    public static c b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8766a, true, 21240);
        if (c.f1422a) {
            return (c) c.b;
        }
        if (q == null) {
            synchronized (c.class) {
                if (q == null) {
                    q = new c();
                }
            }
        }
        return q;
    }

    private f u() {
        String message;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21247);
        if (c.f1422a) {
            return (f) c.b;
        }
        Class<? extends f> cls = this.t;
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (Throwable th) {
                message = th.getMessage();
                Logger.logE("DnsDelegateProvider", "e:%s", "0", th.getMessage());
            }
        } else {
            message = "implCls is null";
        }
        if (r.compareAndSet(false, true)) {
            HashMap hashMap = new HashMap();
            hashMap.put(BaseFragment.EXTRA_KEY_SCENE, "IDnsDelegate");
            hashMap.put("errorMsg", message);
            ITracker.error().e(30045).d(60001).g(hashMap).l();
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072JH", "0");
        return null;
    }

    private f v() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21248);
        if (c.f1422a) {
            return (f) c.b;
        }
        f fVar = this.s;
        if (fVar == null) {
            fVar = u();
            this.s = fVar;
        }
        if (fVar == null) {
            return new a();
        }
        return fVar;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public int c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21249);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return v().c();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public e d(String str, String str2, String str3, String str4, List<String> list, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3, str4, list, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8766a, false, 21250);
        if (c.f1422a) {
            return (e) c.b;
        }
        return v().d(str, str2, str3, str4, list, z);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean e(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f8766a, false, 21252);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return v().e(str, str2);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public void f(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), hashMap, hashMap2, hashMap3}, this, f8766a, false, 21253).f1422a) {
            return;
        }
        v().f(i, hashMap, hashMap2, hashMap3);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public void g(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8766a, false, 21255).f1422a) {
            return;
        }
        v().g(str, z);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21256);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return v().h();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public long i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21258);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return v().i();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21260);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return v().j();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public String k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21264);
        if (c.f1422a) {
            return (String) c.b;
        }
        return v().k();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public String l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21266);
        if (c.f1422a) {
            return (String) c.b;
        }
        return v().l();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8766a, false, 21273);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return v().m();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public List<InetAddress> n(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8766a, false, 21274);
        if (c.f1422a) {
            return (List) c.b;
        }
        return v().n(str);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public List<InetAddress> o(String str, List<InetAddress> list) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, list}, this, f8766a, false, 21277);
        if (c.f1422a) {
            return (List) c.b;
        }
        return v().o(str, list);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8766a, false, 21281);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return v().p(str);
    }

    static {
        w();
    }

    private void x() {
        this.t = com.xunmeng.pinduoduo.net_impl.nova.a.class;
    }

    private c() {
        x();
    }

    private static void w() {
    }
}
