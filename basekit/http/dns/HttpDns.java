package com.xunmeng.pinduoduo.basekit.http.dns;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.http.dns.IpControlLogic;
import com.xunmeng.pinduoduo.basekit.http.dns.model.IPListPackage;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class HttpDns implements com.xunmeng.pinduoduo.http.e {
    private static ConcurrentHashMap<String, ArrayList<String>> j;
    private static ConcurrentHashMap<String, ArrayList<String>> k = new ConcurrentHashMap<String, ArrayList<String>>() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns.1
        {
            put("api.pinduoduo.com", new ArrayList<String>() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns.1.1
                {
                    add("121.5.85.56");
                    add("121.5.86.7");
                    add("121.5.87.235");
                    add("121.5.88.223");
                    add("81.69.104.49");
                    add("81.69.104.65");
                    add("81.69.208.27");
                    add("81.69.212.21");
                }
            });
            put("meta.pinduoduo.com", new ArrayList<String>() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns.1.2
                {
                    add("121.5.85.56");
                    add("121.5.86.7");
                    add("121.5.87.235");
                    add("121.5.88.223");
                    add("81.69.104.49");
                    add("81.69.104.65");
                    add("81.69.208.27");
                    add("81.69.212.21");
                }
            });
            put("m.pinduoduo.net", new ArrayList<String>() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns.1.3
                {
                    add("121.5.85.56");
                    add("121.5.86.7");
                    add("121.5.87.235");
                    add("121.5.88.223");
                    add("81.69.104.49");
                    add("81.69.104.65");
                    add("81.69.208.27");
                    add("81.69.212.21");
                }
            });
        }
    };
    private static i l = null;
    private ConcurrentHashMap<String, CopyOnWriteArrayList<String>> m = new ConcurrentHashMap<>();

    public static void c(i iVar) {
        String obj;
        Object[] objArr = new Object[1];
        if (iVar == null) {
            obj = "null";
        } else {
            obj = iVar.toString();
        }
        objArr[0] = obj;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072O3\u0005\u0007%s", "0", objArr);
        l = iVar;
    }

    public static List<InetAddress> h(String str, List<String> list) throws UnknownHostException {
        return g(str, list, false);
    }

    @Override // okhttp3.q
    public List<InetAddress> b(String str) throws UnknownHostException {
        return (List) a(str, null).second;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass2 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8750a;

        static {
            int[] iArr = new int[HostIPMapType.values().length];
            f8750a = iArr;
            try {
                iArr[HostIPMapType.TYPE_FROM_CONFIG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8750a[HostIPMapType.TYPE_FROM_HARD_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public enum HostIPMapType {
        TYPE_NONE(0),
        TYPE_FROM_HARD_CODE(6),
        TYPE_FROM_CONFIG(7),
        TYPE_FROM_DNS(3),
        TYPE_FROM_LONGLINK(8),
        TYPE_FROM_HTTPDNS(2),
        TYPE_FROM_GSLB(1),
        TYPE_FROM_LOCAL_DEBUG(5);
        
        private int value;

        HostIPMapType(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }
    }

    public static IPListPackage e(String str, boolean z, boolean z2, long j2, int i, boolean z3) {
        int i2;
        DomainInfo m;
        DomainInfo m2;
        long currentTimeMillis = System.currentTimeMillis();
        IPListPackage iPListPackage = new IPListPackage();
        if (z3) {
            i2 = c.b().c();
        } else {
            i2 = 0;
        }
        if ((i == 0 || i == 2) && i2 != 2 && (m = a.d().m(str, z, false, 0, z2, j2, false)) != null) {
            iPListPackage.setIpv4(new Pair<>(m.ip, Boolean.valueOf(m.expired)));
        }
        if ((i == 1 || i == 2) && i2 != 1 && (m2 = a.d().m(str, z, false, 1, z2, j2, false)) != null) {
            iPListPackage.setIpv6(new Pair<>(m2.ip, Boolean.valueOf(m2.expired)));
        }
        Logger.logI("Pdd.HttpDns", "host:%s, allowExpire:%s, cost:%d, ipType:%d, ipStack:%d, ipList:%s", "0", str, Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() - currentTimeMillis), Integer.valueOf(i), Integer.valueOf(i2), iPListPackage.toString());
        if (iPListPackage.getIpv6() == null && iPListPackage.getIpv4() == null) {
            return null;
        }
        return iPListPackage;
    }

    public static void f(HostIPMapType hostIPMapType, ConcurrentHashMap<String, ArrayList<String>> concurrentHashMap) {
        if (concurrentHashMap == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Po\u0005\u0007%s", "0", hostIPMapType.toString());
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, ArrayList<String>> entry : concurrentHashMap.entrySet()) {
            sb.append("host:");
            sb.append(entry.getKey());
            sb.append(", ips:");
            sb.append(t(entry.getValue()));
            sb.append(";");
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pp\u0005\u0007%s\u0005\u0007%s", "0", hostIPMapType.toString(), sb.toString());
        int i = AnonymousClass2.f8750a[hostIPMapType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                j = concurrentHashMap;
                return;
            }
            return;
        }
        k = concurrentHashMap;
    }

    @Deprecated
    public static List<InetAddress> g(String str, List<String> list, boolean z) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() > 0) {
            if (z) {
                Collections.shuffle(list);
            }
            for (String str2 : list) {
                if (com.xunmeng.pinduoduo.net_base.hera.a.d.e(str2)) {
                    arrayList.add(InetAddress.getByName(str2));
                } else {
                    Logger.logE("Pdd.HttpDns", "invalid ip hostname:" + str + " ip:" + str2, "0");
                }
            }
        }
        return arrayList;
    }

    private List<String> n(okhttp3.f fVar, String str) {
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar;
        if (fVar != null && fVar.request() != null && (cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) fVar.request().r(com.xunmeng.pinduoduo.net_base.hera.model.c.class)) != null) {
            return cVar.j(str);
        }
        return null;
    }

    private void p(HostIPMapType hostIPMapType, String str, List<String> list) {
        if (l == null) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072O7", "0");
        } else if (TextUtils.isEmpty(str)) {
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072OA", "0");
        } else if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            CopyOnWriteArrayList<String> copyOnWriteArrayList = this.m.get(str);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                this.m.put(str, copyOnWriteArrayList);
            }
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2) && !copyOnWriteArrayList.contains(str2)) {
                    arrayList.add(str2);
                    copyOnWriteArrayList.add(str2);
                }
            }
            if (!arrayList.isEmpty()) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00072OB\u0005\u0007%s\u0005\u0007%s", "0", str, arrayList.toString());
                i iVar = l;
                if (iVar != null) {
                    iVar.c(hostIPMapType, str, arrayList);
                }
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072OC\u0005\u0007%s", "0", str);
        }
    }

    private static String q(List<String> list, String str) {
        if (list == null) {
            return "null";
        }
        if (list.isEmpty()) {
            return com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            str = "|";
        }
        StringBuilder sb = new StringBuilder();
        for (String str2 : list) {
            sb.append(str2);
            sb.append(str);
        }
        return sb.toString();
    }

    private static List<String> r(List<InetAddress> list) {
        LinkedList linkedList = new LinkedList();
        for (InetAddress inetAddress : list) {
            linkedList.add(inetAddress.getHostAddress());
        }
        return linkedList;
    }

    private static String s(List<InetAddress> list) {
        if (list == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (InetAddress inetAddress : list) {
            sb.append(inetAddress.getHostAddress());
            sb.append(",");
        }
        return sb.toString();
    }

    private static String t(List<String> list) {
        if (list == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (String str : list) {
            sb.append(str);
            sb.append(",");
        }
        return sb.toString();
    }

    private static List<InetAddress> u(boolean z, int i, boolean z2, String str, List<String> list) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (list != null && list.size() > 0) {
            for (String str2 : list) {
                if (!TextUtils.isEmpty(str2)) {
                    if (com.xunmeng.pinduoduo.net_base.hera.a.d.c(str2)) {
                        arrayList2.add(InetAddress.getByName(str2));
                    } else if (com.xunmeng.pinduoduo.net_base.hera.a.d.d(str2)) {
                        arrayList3.add(InetAddress.getByName(str2));
                    } else {
                        Logger.logE("Pdd.HttpDns", "invalid ip hostname:" + str + " ip:" + str2, "0");
                    }
                } else {
                    Logger.logE("Pdd.HttpDns", "invalid ip hostname:" + str + " ip is null", "0");
                }
            }
            if (z2) {
                if (arrayList2.size() > 0) {
                    Collections.shuffle(arrayList2);
                }
                if (arrayList3.size() > 0) {
                    Collections.shuffle(arrayList3);
                }
            }
            int max = Math.max(arrayList2.size(), arrayList3.size());
            int i2 = 0;
            if (z) {
                while (i2 < max) {
                    if (i2 < arrayList3.size()) {
                        arrayList.add((InetAddress) arrayList3.get(i2));
                    }
                    if (i2 < arrayList2.size()) {
                        arrayList.add((InetAddress) arrayList2.get(i2));
                    }
                    i2++;
                }
            } else if (i == IpControlLogic.MergeMode.IPV4IPV6IPV4IPV6.getValue()) {
                while (i2 < max) {
                    if (i2 < arrayList2.size()) {
                        arrayList.add((InetAddress) arrayList2.get(i2));
                    }
                    if (i2 < arrayList3.size()) {
                        arrayList.add((InetAddress) arrayList3.get(i2));
                    }
                    i2++;
                }
            } else if (i == IpControlLogic.MergeMode.IPV4IPV4IPV4IPV6.getValue()) {
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                }
                if (!arrayList3.isEmpty()) {
                    arrayList.addAll(arrayList3);
                }
            } else {
                if (!arrayList2.isEmpty()) {
                    arrayList.addAll(arrayList2);
                }
                if (arrayList.isEmpty() && !arrayList3.isEmpty()) {
                    arrayList.addAll(arrayList3);
                }
            }
        }
        return arrayList;
    }

    private static String v(okhttp3.f fVar) {
        if (fVar != null) {
            try {
                return (fVar.request() == null || fVar.request().j() == null) ? com.pushsdk.a.d : fVar.request().j().m();
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072PU\u0005\u0007%s", "0", th.getMessage());
                return null;
            }
        }
        return com.pushsdk.a.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x058e  */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r3v26, types: [com.xunmeng.core.ab.api.IAbTest] */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v82 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // com.xunmeng.pinduoduo.http.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair<com.xunmeng.pinduoduo.http.b, java.util.List<java.net.InetAddress>> a(java.lang.String r35, okhttp3.f r36) throws java.net.UnknownHostException {
        /*
            Method dump skipped, instructions count: 1566
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basekit.http.dns.HttpDns.a(java.lang.String, okhttp3.f):android.util.Pair");
    }

    public static List<String> d(String str, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        List<String> j2 = a.d().j(str, z, false, 0);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072OI\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() - currentTimeMillis), q(j2, "|"));
        return j2;
    }

    private static void o(String str, String str2, int i, long j2) {
        if (AbTest.instance().isFlowControl("ab_monitor_dns_performance_4730", true)) {
            HashMap hashMap = new HashMap();
            if (str == null) {
                str = "null";
            }
            hashMap.put("host", str);
            if (str2 == null) {
                str2 = "null";
            }
            hashMap.put("ips", str2);
            hashMap.put("ipType", com.pushsdk.a.d + i);
            HashMap hashMap2 = new HashMap();
            hashMap2.put("resolveCost", Long.valueOf(j2));
            ITracker.PMMReport().customReport(new c.a().q(10095L).n(hashMap).o(hashMap2).v());
            Logger.logD(com.pushsdk.a.d, "\u0005\u00072O2\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s", "0", 10095, hashMap, hashMap2);
        }
    }
}
