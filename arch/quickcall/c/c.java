package com.xunmeng.pinduoduo.arch.quickcall.c;

import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.quickcall.c.a;
import com.xunmeng.pinduoduo.http.e;
import com.xunmeng.pinduoduo.net_aop.NetAopImpl;
import com.xunmeng.pinduoduo.net_base.hera.a.d;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import okhttp3.f;
import okhttp3.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c implements e {
    private static c f;

    public static c d() {
        if (f == null) {
            synchronized (c.class) {
                if (f == null) {
                    f = new c();
                }
            }
        }
        return f;
    }

    public static List<InetAddress> e(String str, List<String> list) throws UnknownHostException {
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            if (d.e(str2)) {
                arrayList.add(NetAopImpl.getByName(str2, "com.xunmeng.pinduoduo.arch.quickcall.iptest.b_0"));
            } else {
                Logger.logE("IpTestDns", "invalid ip hostname:" + str + " ip:" + str2, "0");
            }
        }
        return arrayList;
    }

    private static List<String> g(List<InetAddress> list) {
        LinkedList linkedList = new LinkedList();
        for (InetAddress inetAddress : list) {
            linkedList.add(inetAddress.getHostAddress());
        }
        return linkedList;
    }

    public List<String> c(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            arrayList.addAll(g(b(str)));
        } catch (Exception e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072tf\u0005\u0007%s", "0", e.getMessage());
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.http.e
    public Pair<com.xunmeng.pinduoduo.http.b, List<InetAddress>> a(String str, f fVar) throws UnknownHostException {
        a.j jVar;
        if (AbTest.instance().isFlowControl("ab_enable_probe_dns_6300", true) && fVar != null && (jVar = (a.j) fVar.request().r(a.j.class)) != null && !TextUtils.isEmpty(jVar.b)) {
            ArrayList arrayList = new ArrayList();
            if (d.e(jVar.b)) {
                arrayList.add(NetAopImpl.getByName(jVar.b, "com.xunmeng.pinduoduo.arch.quickcall.iptest.b_0"));
                return new Pair<>(new com.xunmeng.pinduoduo.http.b(7, UUID.randomUUID().toString()), arrayList);
            }
            throw new UnknownHostException("invalid ip:" + jVar.b);
        }
        return new Pair<>(new com.xunmeng.pinduoduo.http.b(2, UUID.randomUUID().toString()), b(str));
    }

    @Override // okhttp3.q
    public List<InetAddress> b(String str) throws UnknownHostException {
        long currentTimeMillis = System.currentTimeMillis();
        List<String> lookupIpForHost = com.xunmeng.pinduoduo.arch.quickcall.b.c.b().lookupIpForHost(str);
        if (lookupIpForHost != null && lookupIpForHost.size() > 0) {
            List<InetAddress> e = e(str, lookupIpForHost);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072sJ\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis), g(e).toString());
            return e;
        }
        List<InetAddress> b = q.i.b(str);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072sL\u0005\u0007%s\u0005\u0007%d\u0005\u0007%s", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis), g(b).toString());
        return b;
    }

    private c() {
    }
}
