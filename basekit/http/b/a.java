package com.xunmeng.pinduoduo.basekit.http.b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.android.efix.e;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.net.InetAddress;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static com.xunmeng.pinduoduo.mmkv.a A = null;
    private static volatile a B = null;

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8740a = null;
    private static int q = 2;
    private static int r = 3;
    public boolean c;
    public boolean d;
    public boolean e;
    private AtomicBoolean y = new AtomicBoolean(false);
    private AtomicBoolean z = new AtomicBoolean(false);
    private static final AtomicInteger s = new AtomicInteger(0);
    private static final AtomicInteger t = new AtomicInteger(0);
    private static int u = 5;
    private static int v = 10;
    private static long w = 2000;
    private static int x = -1;
    public static long b = 259200000;
    public static boolean f = false;

    private void C(int i, int i2, List<String> list, long j, long j2) {
        String str;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), list, new Long(j), new Long(j2)}, this, f8740a, false, 21286).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "ipstackType", String.valueOf(i2));
        HashMap<String, String> hashMap2 = new HashMap<>();
        if (list != null) {
            str = list.toString();
        } else {
            str = "null";
        }
        l.K(hashMap2, "ips", str);
        l.K(hashMap2, "checkLocalIpStackCost", String.valueOf(j));
        l.K(hashMap2, "costFromTitanGetIps", String.valueOf(j2));
        E(i, hashMap, hashMap2);
    }

    private void D(int i, boolean z) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Byte(z ? (byte) 1 : (byte) 0)}, this, f8740a, false, 21287).f1422a) {
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "downgrade", String.valueOf(z));
        E(i, hashMap, null);
    }

    private void E(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2) {
        if (!com.android.efix.d.c(new Object[]{new Integer(i), hashMap, hashMap2}, this, f8740a, false, 21288).f1422a && hashMap != null) {
            com.xunmeng.pinduoduo.basekit.http.dns.c.b().f(i, hashMap, hashMap2, new HashMap<>());
        }
    }

    public static a k() {
        e c = com.android.efix.d.c(new Object[0], null, f8740a, true, 21291);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (B == null) {
            synchronized (a.class) {
                if (B == null) {
                    B = new a();
                }
            }
        }
        return B;
    }

    public void g(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21271).f1422a) {
            return;
        }
        Logger.logI("IPV6Switch", "Ipv6Config:" + str, "0");
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                u = jSONObject.optInt("failCount");
                int optInt = jSONObject.optInt("costTooLongTimeCountLimit");
                v = optInt;
                if (optInt <= 0) {
                    v = 10;
                }
                long optLong = jSONObject.optLong("costTimeLimit");
                w = optLong;
                if (optLong <= 500) {
                    w = 500L;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072KY\u0005\u0007%d\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(u), Integer.valueOf(v), Long.valueOf(w));
            } catch (Exception e) {
                Logger.logE("IPV6Switch", "errorMsg:" + l.s(e), "0");
            }
        }
    }

    public boolean h(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21275);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.R("api-ipv6.yangkeduo.com", str) || l.R("api-ipv6.pinduoduo.com", str);
    }

    public boolean i(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21282);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return str != null && (str.startsWith("http://api-ipv6.yangkeduo.com") || str.startsWith("https://api-ipv6.yangkeduo.com") || str.startsWith("http://api-ipv6.pinduoduo.com") || str.startsWith("https://api-ipv6.pinduoduo.com"));
    }

    public String l(String str) {
        e c = com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21292);
        if (c.f1422a) {
            return (String) c.b;
        }
        boolean p = p();
        if ((f || p) && !TextUtils.isEmpty(str)) {
            if (str.contains("/api/lamer/uuid/report")) {
                return str;
            }
            if (!str.contains("http://api.yangkeduo.com") && !str.contains("https://api.yangkeduo.com")) {
                if (str.contains("http://api.pinduoduo.com") || str.contains("https://api.pinduoduo.com")) {
                    Logger.logD("IPV6Switch", "originalUrl:" + str, "0");
                    return str.replaceFirst("api.pinduoduo.com", "api-ipv6.pinduoduo.com");
                }
                return str;
            }
            Logger.logD("IPV6Switch", "originalUrl:" + str, "0");
            return str.replaceFirst("api.yangkeduo.com", "api-ipv6.yangkeduo.com");
        }
        return str;
    }

    public void m(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21293).f1422a && h(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072M8", "0");
            s.set(0);
        }
    }

    public void n(String str, int i) {
        if (!com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f8740a, false, 21294).f1422a && h(str)) {
            Logger.logI("IPV6Switch", "cacheNetWorkType:" + x + "\t currentNetWorkType:" + i, "0");
            if (i != -1 && x == i) {
                if (s.incrementAndGet() > u) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072MD", "0");
                    if (this.z.compareAndSet(false, true)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ME", "0");
                        D(10192, true);
                    }
                    f = false;
                    this.c = true;
                    if (A != null) {
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            String A2 = f.A(NewBaseApplication.c(), "com.xunmeng.pinduoduo.basekit.http.ipstrategy.IPV6Switch");
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("lastDowngradedTimeStamp", currentTimeMillis);
                            jSONObject.put("lastNetworkssid", A2);
                            String jSONObject2 = jSONObject.toString();
                            A.edit().putString("SP_KEY_FOR_DOWNGRADE_IPV6_INFO", jSONObject2).apply();
                            Logger.logI("IPV6Switch", "downgradeInfo:" + jSONObject2, "0");
                            return;
                        } catch (Exception e) {
                            Logger.logI("IPV6Switch", l.s(e), "0");
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072MI", "0");
            x = i;
            s.set(1);
        }
    }

    public boolean p() {
        e c = com.android.efix.d.c(new Object[0], this, f8740a, false, 21301);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return i.T() == q;
    }

    public List<InetAddress> j(String str) {
        String str2;
        String str3;
        List<String> U;
        List<InetAddress> h;
        List<InetAddress> list;
        e c = com.android.efix.d.c(new Object[]{str}, this, f8740a, false, 21285);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (h(str)) {
            long currentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            int T = i.T();
            long currentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Lx\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(T), Long.valueOf(currentThreadTimeMillis2));
            int i = q;
            if (T == i || T == r) {
                try {
                    U = i.U(str, i, 2000L);
                } catch (Throwable th) {
                    th = th;
                    str2 = "IPV6Switch";
                    str3 = "0";
                }
                if (U != null) {
                    long currentThreadTimeMillis3 = SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis;
                    str2 = "IPV6Switch";
                    str3 = "0";
                    try {
                        C(10193, T, U, currentThreadTimeMillis2, currentThreadTimeMillis3);
                        Logger.logI(str2, "ipv6:ips:" + U.toString() + "cost:" + currentThreadTimeMillis3, str3);
                        h = HttpDns.h(str, U);
                    } catch (Throwable th2) {
                        th = th2;
                        Logger.logE(str2, "ipv6:e.msg:" + l.r(th), str3);
                        list = null;
                        Logger.logI(str2, "ipv6:cost:" + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis), str3);
                        return list;
                    }
                    if (h != null && h.size() > 0) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072LB\u0005\u0007%s\u0005\u0007%d", str3, h.toString(), Long.valueOf(SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis));
                        if (this.y.compareAndSet(false, true)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072M3", str3);
                            D(10192, false);
                        }
                        return h;
                    }
                    list = h;
                    Logger.logI(str2, "ipv6:cost:" + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis), str3);
                    return list;
                }
            }
            str2 = "IPV6Switch";
            str3 = "0";
            list = null;
            Logger.logI(str2, "ipv6:cost:" + (SystemClock.currentThreadTimeMillis() - currentThreadTimeMillis), str3);
            return list;
        }
        return null;
    }

    public void o(boolean z) {
        boolean z2;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f8740a, false, 21295).f1422a) {
            return;
        }
        try {
            this.e = z;
            boolean z3 = this.d;
            if ((z3 && !this.c) || (z && !this.c)) {
                z2 = true;
            } else {
                z2 = false;
            }
            f = z2;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z3), Boolean.valueOf(this.c), Boolean.valueOf(this.e), Boolean.valueOf(f));
            HashMap<String, String> hashMap = new HashMap<>();
            hashMap.put("pushIpv6Switch", String.valueOf(this.e));
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put("initIpv6Enable", String.valueOf(this.d));
            hashMap2.put("forceCloseIpv6", String.valueOf(this.c));
            hashMap2.put("enableIpV6", String.valueOf(f));
            E(10428, hashMap, hashMap2);
        } catch (Throwable th) {
            Logger.logI("IPV6Switch", "e:%s", "0", l.r(th));
        }
    }

    private a() {
        boolean z;
        boolean z2;
        this.c = false;
        this.d = false;
        this.e = false;
        long currentTimeMillis = System.currentTimeMillis();
        com.xunmeng.pinduoduo.mmkv.a m = MMKVCompat.m(MMKVModuleSource.Network, "MMKV_NAME_FOR_IPV6", true);
        A = m;
        if (m != null) {
            String string = m.getString("SP_KEY_FOR_DOWNGRADE_IPV6_INFO", com.pushsdk.a.d);
            this.e = com.xunmeng.pinduoduo.basekit.http.dns.c.b.b().c();
            Logger.logI("IPV6Switch", "lastClosedIpv6Info:" + string, "0");
            if (!TextUtils.isEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    long j = jSONObject.getLong("lastDowngradedTimeStamp");
                    String string2 = jSONObject.getString("lastNetworkssid");
                    String A2 = f.A(NewBaseApplication.c(), "com.xunmeng.pinduoduo.basekit.http.ipstrategy.IPV6Switch");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072Kk\u0005\u0007%s\u0005\u0007%s", "0", A2, string2);
                    if (j > 0) {
                        long currentTimeMillis2 = System.currentTimeMillis() - j;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072KQ\u0005\u0007%d", "0", Long.valueOf(currentTimeMillis2));
                        if (TextUtils.equals(A2, string2) && currentTimeMillis2 <= b) {
                            this.c = true;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072KR\u0005\u0007%d", "0", Long.valueOf(currentTimeMillis2));
                        }
                    }
                } catch (Exception e) {
                    Logger.logE("IPV6Switch", "e:%s", "0", l.s(e));
                }
            }
        }
        Object[] objArr = new Object[2];
        if (A != null) {
            z = true;
        } else {
            z = false;
        }
        objArr[0] = Boolean.valueOf(z);
        objArr[1] = Long.valueOf(System.currentTimeMillis() - currentTimeMillis);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072KT\u0005\u0007%s\u0005\u0007%d", "0", objArr);
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_key_for_enable_ipv6_6540", false);
        this.d = isFlowControl;
        if ((isFlowControl && !this.c) || (this.e && !this.c)) {
            z2 = true;
        } else {
            z2 = false;
        }
        f = z2;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072KU\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(isFlowControl), Boolean.valueOf(this.c), Boolean.valueOf(this.e), Boolean.valueOf(f));
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.basekit.http.b.a.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                boolean z3;
                a.this.d = AbTest.instance().isFlowControl("ab_key_for_enable_ipv6_6540", false);
                if ((a.this.d && !a.this.c) || (a.this.e && !a.this.c)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                a.f = z3;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072KP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(a.this.d), Boolean.valueOf(a.this.c), Boolean.valueOf(a.this.e), Boolean.valueOf(a.f));
            }
        });
        g(Configuration.getInstance().getConfiguration("Network.config_key_for_ipv6_strategy", null));
        Configuration.getInstance().registerListener("Network.config_key_for_ipv6_strategy", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.basekit.http.b.a.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (l.R("Network.config_key_for_ipv6_strategy", str)) {
                    a.this.g(str3);
                }
            }
        });
    }
}
