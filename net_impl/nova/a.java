package com.xunmeng.pinduoduo.net_impl.nova;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.StHostResolveResult;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_status.c;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.basekit.http.dns.e;
import com.xunmeng.pinduoduo.basekit.http.dns.f;
import com.xunmeng.pinduoduo.basekit.http.dns.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements f {

    /* renamed from: a  reason: collision with root package name */
    private static long f18300a = System.currentTimeMillis();
    private static CopyOnWriteArrayList<String> b = new CopyOnWriteArrayList<String>() { // from class: com.xunmeng.pinduoduo.net_impl.nova.DnsDelegateImpl$1
        /* JADX INFO: Access modifiers changed from: package-private */
        {
            add("meta.pinduoduo.com");
        }
    };

    private boolean q(String str) {
        boolean z;
        long currentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074aO", "0");
        } else if (System.currentTimeMillis() - f18300a <= 6000 && AbTest.instance().isFlowControl("ab_prefer_configip_to_dnsip_4740", true) && b.contains(str)) {
            z = true;
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074b7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
            return z;
        }
        z = false;
        Logger.logD(com.pushsdk.a.d, "\u0005\u00074b7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", str, Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
        return z;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public int c() {
        return i.T();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public e d(String str, String str2, String str3, String str4, List<String> list, boolean z) {
        String str5;
        String str6;
        String str7;
        ArrayList arrayList;
        int i;
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_enable_GetHostByNameFromNova_isSync_56700", false);
        int i2 = 1000;
        if (isFlowControl) {
            i2 = b.e(Configuration.getInstance().getConfiguration("titan.gslbTimeout_config", "1000"), 1000);
        }
        boolean isFlowControl2 = AbTest.instance().isFlowControl("ab_enable_force_init_nova_57400", false);
        if (str2 != null) {
            str5 = str2;
        } else {
            str5 = com.pushsdk.a.d;
        }
        if (str3 != null) {
            str6 = str3;
        } else {
            str6 = com.pushsdk.a.d;
        }
        if (str4 != null) {
            str7 = str4;
        } else {
            str7 = com.pushsdk.a.d;
        }
        if (list != null) {
            arrayList = list;
        } else {
            arrayList = new ArrayList();
        }
        if (isFlowControl) {
            i = i2;
        } else {
            i = 0;
        }
        StHostResolveResult j = com.xunmeng.basiccomponent.b.b.j(isFlowControl2, str, str5, str6, str7, arrayList, 3, z, i, true);
        if (j != null) {
            e eVar = new e();
            if (z) {
                eVar.f8770a = new ArrayList();
                if (j.ipv6 != null) {
                    eVar.f8770a.addAll(j.ipv6);
                }
                if (j.ipv4 != null) {
                    eVar.f8770a.addAll(j.ipv4);
                }
            } else {
                eVar.f8770a = j.ipv4;
            }
            eVar.b = HttpDns.HostIPMapType.TYPE_FROM_GSLB.getValue();
            eVar.c = j.extMap;
            return eVar;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean e(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && l.R("/api/lamer/uuid/report", str2)) {
            return false;
        }
        return com.aimi.android.common.http.f.f().u(str);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public void f(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        ITracker.cmtKV().E(i, hashMap, hashMap2, hashMap3);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public void g(String str, boolean z) {
        com.xunmeng.pinduoduo.net_logger.a.a.b().c(str, z);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean h() {
        return c.a();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public long i() {
        return com.aimi.android.common.build.b.h();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean j() {
        return com.xunmeng.basiccomponent.connectivity.a.f.h(NewBaseApplication.getContext());
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public String k() {
        return com.xunmeng.pinduoduo.basekit.a.b.b().e();
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public String l() {
        return g.a(this);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean m() {
        return com.xunmeng.basiccomponent.connectivity.a.f.r(NewBaseApplication.c());
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public List<InetAddress> n(String str) {
        return com.xunmeng.pinduoduo.basekit.http.b.a.k().j(str);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public List<InetAddress> o(String str, List<InetAddress> list) {
        return com.xunmeng.pinduoduo.basekit.http.b.b.c().d(str, list);
    }

    @Override // com.xunmeng.pinduoduo.basekit.http.dns.f
    public boolean p(String str) {
        return q(str);
    }
}
