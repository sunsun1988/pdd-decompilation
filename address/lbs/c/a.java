package com.xunmeng.pinduoduo.address.lbs.c;

import android.location.Location;
import android.util.Base64;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.location.c_1;
import com.xunmeng.pinduoduo.address.lbs.location.l_1;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static volatile a i;

    /* renamed from: a  reason: collision with root package name */
    public long f6105a;
    private com.xunmeng.pinduoduo.address.lbs.location.j j = new com.xunmeng.pinduoduo.address.lbs.location.j();
    private final Object k = new Object();
    private Location l = null;
    private com.xunmeng.pinduoduo.address.lbs.location.g m = null;

    public static a b() {
        if (i == null) {
            synchronized (a.class) {
                if (i == null) {
                    i = new a();
                }
            }
        }
        return i;
    }

    private c_1 n(List<l_1> list, l_1 l_1Var) {
        String str;
        String str2;
        int i2;
        String str3;
        boolean z;
        if (list != null && l.u(list) != 0) {
            if (this.m == null) {
                this.m = new com.xunmeng.pinduoduo.address.lbs.location.g(this.j.b);
            }
            int p = p(l.u(list));
            if (l_1Var == null) {
                str = null;
            } else {
                str = l_1Var.b;
            }
            if (l_1Var == null) {
                str2 = null;
            } else {
                str2 = l_1Var.f6161a;
            }
            char c = 0;
            if (l_1Var == null) {
                i2 = 0;
            } else {
                i2 = l_1Var.c;
            }
            char c2 = 1;
            Integer valueOf = Integer.valueOf(i2);
            int i3 = 2;
            Logger.logI("Pdd.LocationCacheStrategy", "isSimilarForWifi [%s,%s,%s] scanWifiList.size:%s, needMatch:%s, cache.size:%s", "0", str, str2, valueOf, Integer.valueOf(l.u(list)), Integer.valueOf(p), Integer.valueOf(this.m.b()));
            c_1[] f = this.m.f();
            int length = f.length;
            int i4 = 0;
            c_1 c_1Var = null;
            while (i4 < length) {
                c_1 c_1Var2 = f[i4];
                if (c_1Var2 != null && c_1Var2.f6151a != null && c_1Var2.b != null && !c_1Var2.b.isEmpty() && (c_1Var == null || c_1Var.f6151a == null || c_1Var2.f6151a.getAccuracy() < c_1Var.f6151a.getAccuracy())) {
                    if (l_1Var != null && c_1Var2.c != null && q(l_1Var, c_1Var2.c)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Object[] objArr = new Object[i3];
                    objArr[c] = Boolean.valueOf(z);
                    objArr[c2] = Integer.valueOf(l.u(c_1Var2.b));
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q0\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                    Iterator V = l.V(list);
                    int i5 = 0;
                    boolean z2 = false;
                    while (V.hasNext()) {
                        l_1 l_1Var2 = (l_1) V.next();
                        Iterator it = V;
                        Iterator V2 = l.V(c_1Var2.b);
                        while (true) {
                            if (!V2.hasNext()) {
                                break;
                            }
                            Iterator it2 = V2;
                            if (!q(l_1Var2, (l_1) V2.next())) {
                                V2 = it2;
                            } else {
                                if (z) {
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qn\u0005\u0007%s", "0", Float.valueOf(c_1Var2.f6151a.getAccuracy()));
                                    c_1Var = c_1Var2;
                                } else {
                                    i5++;
                                    if (i5 >= p) {
                                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qo\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i5), Float.valueOf(c_1Var2.f6151a.getAccuracy()));
                                        c_1Var = c_1Var2;
                                    }
                                }
                                z2 = true;
                            }
                        }
                        if (z2) {
                            break;
                        }
                        V = it;
                    }
                }
                i4++;
                c2 = 1;
                c = 0;
                i3 = 2;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("isSimilarInConnected.found best location:");
            if (c_1Var != null) {
                str3 = c_1Var.f6151a.toString();
            } else {
                str3 = null;
            }
            sb.append(str3);
            Logger.logI("Pdd.LocationCacheStrategy", sb.toString(), "0");
            if (c_1Var != null && AbTest.instance().isFlowControl("ab_show_match_detail_6440", true)) {
                o(list, l_1Var, c_1Var);
            }
            return c_1Var;
        }
        return null;
    }

    private void o(List<l_1> list, l_1 l_1Var, c_1 c_1Var) {
        String str;
        Location location = c_1Var.f6151a;
        if (location != null && c_1Var.b != null) {
            String str2 = null;
            if (l_1Var == null) {
                str = null;
            } else {
                str = l_1Var.b;
            }
            if (l_1Var != null) {
                str2 = l_1Var.f6161a;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("scanWifiList:");
            Iterator V = l.V(list);
            while (V.hasNext()) {
                l_1 l_1Var2 = (l_1) V.next();
                sb.append(l_1Var2.f6161a);
                sb.append(",");
                sb.append(l_1Var2.b);
                sb.append("|");
            }
            sb.append(" connWIfi:");
            sb.append(str);
            sb.append(",");
            sb.append(str2);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qy\u0005\u0007%s", "0", Base64.encodeToString(sb.toString().getBytes(), 0));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("location:");
            sb2.append(location.getLongitude());
            sb2.append("-");
            sb2.append(location.getLongitude());
            sb2.append("-");
            sb2.append(location.getAccuracy());
            sb2.append("-");
            sb2.append(location.getProvider());
            sb2.append("; wifiList:");
            Iterator V2 = l.V(c_1Var.b);
            while (V2.hasNext()) {
                l_1 l_1Var3 = (l_1) V2.next();
                sb2.append(l_1Var3.f6161a);
                sb2.append(",");
                sb2.append(l_1Var3.b);
                sb2.append("|");
            }
            if (c_1Var.c == null) {
                sb2.append(" connWIfi:null");
            } else {
                sb2.append(" connWIfi:");
                sb2.append(c_1Var.c.f6161a);
                sb2.append(",");
                sb2.append(c_1Var.c.b);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071QS\u0005\u0007%s", "0", Base64.encodeToString(sb2.toString().getBytes(), 0));
        }
    }

    private boolean q(l_1 l_1Var, l_1 l_1Var2) {
        if (l_1Var.b != null && l.R(l_1Var.b, l_1Var2.b)) {
            return true;
        }
        return false;
    }

    public Location c(boolean z, double d, com.xunmeng.pinduoduo.address.lbs.location.e eVar) {
        Location location;
        c_1 n;
        Logger.logI("Pdd.LocationCacheStrategy", "useCacheLocation.bizAccuracy:" + d, "0");
        List<l_1> f = eVar.f();
        if (!f.isEmpty() && (n = n(f, eVar.e())) != null) {
            location = n.f6151a;
        } else {
            location = null;
        }
        if (location == null || ((z && location.getAccuracy() > d) || l.R("net_baidu_service", location.getProvider()))) {
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Po", "0");
        return location;
    }

    public void d(c_1 c_1Var) {
        if (this.m == null) {
            this.m = new com.xunmeng.pinduoduo.address.lbs.location.g(this.j.b);
        }
        if (this.m.b() >= this.j.b) {
            this.m.c(this.j.b);
        }
        c_1 n = n(c_1Var.b, c_1Var.c);
        if (n != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pp", "0");
            this.m.e(n, c_1Var);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071PP", "0");
            this.m.d(c_1Var);
        }
        this.l = c_1Var.f6151a;
    }

    public Location f() {
        Location location;
        synchronized (this.k) {
            location = this.l;
        }
        return location;
    }

    public void h() {
        if (this.m == null) {
            this.m = new com.xunmeng.pinduoduo.address.lbs.location.g(this.j.b);
        }
        this.m.g();
        this.m = null;
    }

    private a() {
    }

    private int p(int i2) {
        if (i2 < 2) {
            return Integer.MAX_VALUE;
        }
        Iterator V = l.V(this.j.i);
        while (V.hasNext()) {
            Pair pair = (Pair) V.next();
            if (i2 <= p.b((Integer) pair.first)) {
                return (int) (i2 * p.d((Float) pair.second));
            }
        }
        return Integer.MAX_VALUE;
    }

    public void e(Location location) {
        this.l = location;
    }

    public long g() {
        return this.f6105a;
    }
}
