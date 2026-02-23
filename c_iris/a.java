package com.xunmeng.pinduoduo.c_iris;

import android.content.Context;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.Gson;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.basiccomponent.iris.IrisConfigManager;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.net_adapter.hera.a.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.h;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements com.xunmeng.basiccomponent.iris.e.b {
    public static com.android.efix.a k;

    private static h l() {
        e c = d.c(new Object[0], null, k, true, 4817);
        if (c.f1422a) {
            return (h) c.b;
        }
        List<String> d = com.xunmeng.pinduoduo.basekit.http.manager.a.c().d();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Of\u0005\u0007%d", "0", Integer.valueOf(l.u(d)));
        HashMap hashMap = new HashMap();
        if (!d.isEmpty()) {
            l.I(hashMap, "*.pddpic.com", d);
            l.I(hashMap, "*.yangkeduo.com", d);
        }
        a.C0744a c0744a = new a.C0744a();
        c0744a.b(hashMap);
        c0744a.a(new b());
        return c0744a.c();
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean a(String str) {
        e c = d.c(new Object[]{str}, this, k, false, 4812);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return c.e().g(str);
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean b(String str) {
        e c = d.c(new Object[]{str}, this, k, false, 4814);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return c.e().f(str);
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean c(String str) {
        e c = d.c(new Object[]{str}, this, k, false, 4815);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return c.e().h(str);
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean d() {
        e c = d.c(new Object[0], this, k, false, 4816);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return f.r(NewBaseApplication.getContext());
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public OkHttpClient e() {
        e c = d.c(new Object[0], this, k, false, 4818);
        if (c.f1422a) {
            return (OkHttpClient) c.b;
        }
        if (com.xunmeng.basiccomponent.iris.d.a.b) {
            return new OkHttpClient.a().aa(new HttpDns()).ac(l()).ag(okhttp3.internal.c.r(Protocol.HTTP_1_1, Protocol.HTTP_2)).ao();
        }
        return new OkHttpClient.a().aa(new HttpDns()).ac(l()).ag(Collections.singletonList(Protocol.HTTP_1_1)).ao();
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean f(String str) {
        e c = d.c(new Object[]{str}, this, k, false, 4820);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return c.e().i(str);
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public IrisConfigManager.IrisConfig g() {
        e c = d.c(new Object[0], this, k, false, 4821);
        if (c.f1422a) {
            return (IrisConfigManager.IrisConfig) c.b;
        }
        String configuration = Configuration.getInstance().getConfiguration("CIris.config", com.pushsdk.a.d);
        Logger.logI("Iris.IrisStrategyForC", "new Iris config:" + configuration, "0");
        if (configuration != null) {
            try {
                return (IrisConfigManager.IrisConfig) new Gson().fromJson(configuration, (Class<Object>) IrisConfigManager.IrisConfig.class);
            } catch (Exception e) {
                Logger.logW("Iris.IrisStrategyForC", "get Iris config error:" + l.s(e), "0");
                return null;
            }
        }
        return null;
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public com.xunmeng.basiccomponent.iris.e.a h() {
        e c = d.c(new Object[0], this, k, false, 4823);
        if (c.f1422a) {
            return (com.xunmeng.basiccomponent.iris.e.a) c.b;
        }
        return new com.xunmeng.basiccomponent.iris.e.a() { // from class: com.xunmeng.pinduoduo.c_iris.a.1
            public static com.android.efix.a b;
            private final HttpDns d = new HttpDns();

            @Override // com.xunmeng.basiccomponent.iris.e.a
            public List<InetAddress> a(String str) throws UnknownHostException {
                e c2 = d.c(new Object[]{str}, this, b, false, 4810);
                if (c2.f1422a) {
                    return (List) c2.b;
                }
                return this.d.b(str);
            }
        };
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public Context i() {
        e c = d.c(new Object[0], this, k, false, 4824);
        if (c.f1422a) {
            return (Context) c.b;
        }
        return NewBaseApplication.getContext();
    }

    @Override // com.xunmeng.basiccomponent.iris.e.b
    public boolean j() {
        e c = d.c(new Object[0], this, k, false, 4826);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.app_status.c.a();
    }
}
