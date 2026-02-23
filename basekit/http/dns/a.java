package com.xunmeng.pinduoduo.basekit.http.dns;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.dns.model.HttpDnsPack;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.OkHttpClient;
import okhttp3.w;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8755a;
    private static a x;
    private boolean w = true;
    private final List<String> D = new CopyOnWriteArrayList();
    public final ConcurrentHashMap<String, C0489a> b = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<String, C0489a> c = new ConcurrentHashMap<>();
    private final DNSConfig y = new DNSConfig();
    private final com.xunmeng.pinduoduo.basekit.http.dns.b.b z = new com.xunmeng.pinduoduo.basekit.http.dns.b.a();
    private final com.xunmeng.pinduoduo.basekit.http.dns.a.a B = new com.xunmeng.pinduoduo.basekit.http.dns.a.a();
    private final OkHttpClient A = w.a().e();
    private final PddHandler C = ThreadPool.getInstance().newMainHandler(ThreadBiz.Network);

    private DomainInfo E(String str, int i, boolean z, long j, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8755a, false, 21302);
        if (c.f1422a) {
            return (DomainInfo) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.net_base.hera.a.d.c(str)) {
                DomainInfo domainInfo = new DomainInfo();
                domainInfo.url = str;
                return domainInfo;
            }
            Pair<HttpDnsPack, Boolean> c2 = this.B.c(str, i, z, j, z2);
            if (c2 != null && !((HttpDnsPack) c2.first).getIPs().isEmpty()) {
                if (!((Boolean) c2.second).booleanValue()) {
                    q(str, i);
                }
                List<String> ip = ((HttpDnsPack) c2.first).getIp(i, z2);
                DomainInfo domainInfo2 = new DomainInfo();
                domainInfo2.host = str;
                domainInfo2.url = v(str, str, ip.get(0));
                domainInfo2.ip = ip;
                domainInfo2.expired = false;
                if (domainInfo2.extraMap != null) {
                    domainInfo2.extraMap.put("ext_cip", ((HttpDnsPack) c2.first).clientIp);
                }
                return domainInfo2;
            }
            q(str, i);
            return null;
        } catch (Exception e) {
            HashMap hashMap = new HashMap();
            hashMap.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
            hashMap.put("ip_type", String.valueOf(i));
            hashMap.put(Consts.ERROR_MSG, e.getMessage());
            ITracker.error().c(NewBaseApplication.getContext()).e(30045).d(49100).g(hashMap).f("getDomainServerIp error").l();
            return null;
        }
    }

    private static void F(DomainInfo domainInfo) {
        if (!com.android.efix.d.c(new Object[]{domainInfo}, null, f8755a, true, 21305).f1422a && domainInfo != null && domainInfo.ip != null && domainInfo.ip.size() > 1) {
            Collections.shuffle(domainInfo.ip);
        }
    }

    private void G(final String str, final int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8755a, false, 21308).f1422a) {
            return;
        }
        this.C.postDelayed("DNSCache#delayCheckUpdate", new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.a.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.s(str, i);
            }
        }, this.y.getInfo().refresh_interval * this.c.size());
    }

    private void H(List<String> list, final int i) {
        if (com.android.efix.d.c(new Object[]{list, new Integer(i)}, this, f8755a, false, 21310).f1422a) {
            return;
        }
        final String l = com.xunmeng.pinduoduo.basekit.http.dns.b.a.l(list);
        if (!TextUtils.isEmpty(l)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072JU\u0005\u0007%s\u0005\u0007%d", "0", l, Integer.valueOf(i));
            C0489a J = J(l, i);
            if (J == null) {
                C0489a c0489a = new C0489a(new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.a.3
                    @Override // java.lang.Runnable
                    public void run() {
                        ThreadPool.setCurrentThreadName(ThreadBiz.Network, "Network#Pdd.dns-batchUpdateDns");
                        a.this.u(l, i, 0L);
                        ConcurrentHashMap<String, C0489a> concurrentHashMap = a.this.c;
                        concurrentHashMap.remove(l + i);
                    }
                });
                ConcurrentHashMap<String, C0489a> concurrentHashMap = this.c;
                concurrentHashMap.put(l + i, c0489a);
                c0489a.c();
            } else if (System.currentTimeMillis() - J.d() > 30000) {
                J.c();
            }
        }
    }

    private C0489a I(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8755a, false, 21311);
        if (c.f1422a) {
            return (C0489a) c.b;
        }
        ConcurrentHashMap<String, C0489a> concurrentHashMap = this.b;
        C0489a c0489a = concurrentHashMap.get(str + i);
        if (c0489a == null && i != 2) {
            ConcurrentHashMap<String, C0489a> concurrentHashMap2 = this.b;
            return concurrentHashMap2.get(str + 2);
        }
        return c0489a;
    }

    private C0489a J(String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8755a, false, 21312);
        if (c.f1422a) {
            return (C0489a) c.b;
        }
        ConcurrentHashMap<String, C0489a> concurrentHashMap = this.c;
        C0489a c0489a = concurrentHashMap.get(str + i);
        if (c0489a == null && i != 2) {
            ConcurrentHashMap<String, C0489a> concurrentHashMap2 = this.c;
            return concurrentHashMap2.get(str + 2);
        }
        return c0489a;
    }

    public static a d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8755a, true, 21261);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (x == null) {
            synchronized (a.class) {
                if (x == null) {
                    x = new a();
                }
            }
        }
        return x;
    }

    public void g(DnsConfigInfo dnsConfigInfo) {
        if (com.android.efix.d.c(new Object[]{dnsConfigInfo}, this, f8755a, false, 21265).f1422a) {
            return;
        }
        this.y.update(dnsConfigInfo);
    }

    public DnsConfigInfo h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f8755a, false, 21269);
        if (c.f1422a) {
            return (DnsConfigInfo) c.b;
        }
        return this.y.getInfo();
    }

    public List<String> j(String str, boolean z, boolean z2, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i)}, this, f8755a, false, 21272);
        if (c.f1422a) {
            return (List) c.b;
        }
        return k(str, z, z2, i, false, 0L, false);
    }

    public List<String> k(String str, boolean z, boolean z2, int i, boolean z3, long j, boolean z4) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0), new Long(j), new Byte(z4 ? (byte) 1 : (byte) 0)}, this, f8755a, false, 21279);
        if (c.f1422a) {
            return (List) c.b;
        }
        try {
            DomainInfo m = m(str, z, z2, i, z3, j, z4);
            if (m == null || m.ip == null || m.ip.isEmpty()) {
                return null;
            }
            return new ArrayList(m.ip);
        } catch (Exception e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Jm\u0005\u0007%s", "0", Log.getStackTraceString(e));
            return null;
        }
    }

    public DomainInfo l(String str, boolean z, boolean z2, int i, boolean z3, long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Integer(i), new Byte(z3 ? (byte) 1 : (byte) 0), new Long(j)}, this, f8755a, false, 21289);
        if (c.f1422a) {
            return (DomainInfo) c.b;
        }
        return m(str, z, z2, i, z3, j, false);
    }

    public DomainInfo n(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8755a, false, 21296);
        if (c.f1422a) {
            return (DomainInfo) c.b;
        }
        return E(str, 0, false, 0L, false);
    }

    public DomainInfo o(String str, int i, boolean z, long j, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), new Long(j), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8755a, false, 21300);
        if (c.f1422a) {
            return (DomainInfo) c.b;
        }
        return E(str, i, z, j, z2);
    }

    public boolean p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f8755a, false, 21303);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        DnsConfigInfo info = this.y.getInfo();
        if (info == null) {
            return false;
        }
        return info.persistentHostList.contains(str);
    }

    public void q(String str, int i) {
        DnsConfigInfo info;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8755a, false, 21304).f1422a && (info = this.y.getInfo()) != null && info.isValidHost(str)) {
            s(str, i);
            if (!this.D.contains(str) && !info.preloadHostList.contains(str)) {
                this.D.add(str);
            }
        }
    }

    public void r(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f8755a, false, 21307).f1422a || !this.w) {
            return;
        }
        DnsConfigInfo info = this.y.getInfo();
        if (z) {
            if (AbTest.instance().isFlowControl("ab_clean_cache_when_update_dns_5190", true)) {
                this.B.f();
            }
            List<String> list = this.D;
            if (list != null) {
                for (String str : list) {
                    G(str, 0);
                }
            }
        }
        if (info.preloadHostList != null) {
            if (AbTest.isTrue("ab_enable_batch_preLoadHostList_5470", true)) {
                ArrayList<List<String>> arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList(8);
                for (int i = 0; i < info.preloadHostList.size(); i++) {
                    String str2 = info.preloadHostList.get(i);
                    if (!TextUtils.isEmpty(str2)) {
                        arrayList2.add(str2);
                    }
                    if (arrayList2.size() == 8 || i == info.preloadHostList.size() - 1) {
                        arrayList.add(new ArrayList(arrayList2));
                        arrayList2.clear();
                    }
                }
                for (List<String> list2 : arrayList) {
                    if (list2 != null) {
                        if (list2.size() == 1) {
                            s(list2.get(0), 0);
                        } else {
                            H(list2, 0);
                        }
                    }
                }
                return;
            }
            for (String str3 : info.preloadHostList) {
                s(str3, 0);
            }
        }
    }

    public void s(final String str, final int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8755a, false, 21309).f1422a) {
            return;
        }
        C0489a I = I(str, i);
        if (I == null) {
            C0489a c0489a = new C0489a(new Runnable() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.a.2
                @Override // java.lang.Runnable
                public void run() {
                    ThreadBiz threadBiz = ThreadBiz.Network;
                    ThreadPool.setCurrentThreadName(threadBiz, "Network#Pdd.dns" + str);
                    a.this.t(str, i, 0L);
                    ConcurrentHashMap<String, C0489a> concurrentHashMap = a.this.b;
                    concurrentHashMap.remove(str + i);
                }
            });
            ConcurrentHashMap<String, C0489a> concurrentHashMap = this.b;
            concurrentHashMap.put(str + i, c0489a);
            c0489a.c();
            return;
        }
        Logger.logI("DNSCache", "found same task:" + str + " type:" + i, "0");
        if (System.currentTimeMillis() - I.d() > 30000) {
            I.c();
        }
    }

    public final void t(String str, int i, long j) {
        HttpDnsPack j2;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i), new Long(j)}, this, f8755a, false, 21313).f1422a && (j2 = this.z.j(str, i, j)) != null) {
            this.B.e(j2, i);
        }
    }

    public final void u(String str, int i, long j) {
        List<HttpDnsPack> k;
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i), new Long(j)}, this, f8755a, false, 21314).f1422a && (k = this.z.k(str, i, j)) != null && k.size() > 0) {
            for (HttpDnsPack httpDnsPack : k) {
                this.B.e(httpDnsPack, i);
            }
        }
    }

    public String v(String str, String str2, String str3) {
        boolean z = false;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2, str3}, this, f8755a, false, 21315);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            z = true;
        }
        if (!z) {
            return str;
        }
        return str.replace(str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basekit.http.dns.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0489a {

        /* renamed from: a  reason: collision with root package name */
        public Runnable f8759a;
        public long b = System.currentTimeMillis();

        public C0489a(Runnable runnable) {
            this.f8759a = runnable;
        }

        public void c() {
            b.a().b(this.f8759a);
        }

        public long d() {
            return this.b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.basekit.http.dns.DomainInfo m(java.lang.String r17, boolean r18, boolean r19, int r20, boolean r21, long r22, boolean r24) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.http.dns.a.m(java.lang.String, boolean, boolean, int, boolean, long, boolean):com.xunmeng.pinduoduo.basekit.http.dns.DomainInfo");
    }

    private a() {
    }

    public boolean f() {
        return this.w;
    }

    public OkHttpClient i() {
        return this.A;
    }

    public void e(boolean z) {
        this.w = z;
    }
}
