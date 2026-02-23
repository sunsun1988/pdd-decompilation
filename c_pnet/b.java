package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.xunmeng.basiccomponent.pnet.f;
import com.xunmeng.basiccomponent.pnet.jni.struct.DnsResolver;
import com.xunmeng.basiccomponent.pnet.jni.struct.IDnsResolver;
import com.xunmeng.basiccomponent.pnet.jni.struct.StConnectConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StConnectRaceConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StH3DowngradeConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StHttp2Config;
import com.xunmeng.basiccomponent.pnet.jni.struct.StHttpBaseConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StPreConnectConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;
import com.xunmeng.basiccomponent.pnet.jni.struct.TLogLevel;
import com.xunmeng.basiccomponent.pnet.jni.struct.TProtocolVersion;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8897a = null;
    public static volatile boolean b = false;
    public static volatile boolean c = false;
    private static volatile b t = null;
    private static volatile boolean u = false;
    private static int v = 1;
    private static final Object w = new Object();
    private static final Object x = new Object();
    private static boolean y;
    private HashMap<String, com.xunmeng.basiccomponent.pnet.f> s = new HashMap<>();

    private void A() {
        if (com.android.efix.d.c(new Object[0], this, f8897a, false, 4846).f1422a) {
            return;
        }
        u = TextUtils.equals("true", AbTest.optional().c("ab_exp_enable_conn_coalescing_64800", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072OO\u0005\u0007%s", "0", Boolean.valueOf(u));
        b = AbTest.instance().isFlowControl("ab_pnet_enable_alt_svc_64900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pa\u0005\u0007%s", "0", Boolean.valueOf(b));
        AbTest.instance().staticRegisterABChangeListener("ab_pnet_enable_alt_svc_64900", false, new com.xunmeng.core.ab.api.a() { // from class: com.xunmeng.pinduoduo.c_pnet.b.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f8898a;

            @Override // com.xunmeng.core.ab.api.a
            public void c() {
                if (com.android.efix.d.c(new Object[0], this, f8898a, false, 4811).f1422a) {
                    return;
                }
                b.b = AbTest.instance().isFlowControl("ab_pnet_enable_alt_svc_64900", false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ot\u0005\u0007%s", "0", Boolean.valueOf(b.b));
                b.this.j(b.b, b.c);
            }
        });
        c = TextUtils.equals("true", AbTest.getStringValue("exp_pnet_alt_svc_cache_66600", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pb\u0005\u0007%s", "0", Boolean.valueOf(c));
        AbTest.registerKeyChangeListener("exp_pnet_alt_svc_cache_66600", false, new com.xunmeng.core.ab.api.d(this) { // from class: com.xunmeng.pinduoduo.c_pnet.c

            /* renamed from: a  reason: collision with root package name */
            private final b f8899a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                this.f8899a.r();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8899a = this;
            }
        });
    }

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, f8897a, false, 4848).f1422a) {
            return;
        }
        D(AbTest.getStringValue("exp_conn_healthy_check_v2_67500", com.pushsdk.a.d), true);
        AbTest.registerKeyChangeListener("exp_conn_healthy_check_v2_67500", false, new com.xunmeng.core.ab.api.d(this) { // from class: com.xunmeng.pinduoduo.c_pnet.d

            /* renamed from: a  reason: collision with root package name */
            private final b f8900a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                this.f8900a.q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8900a = this;
            }
        });
    }

    private void D(String str, boolean z) {
        if (com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, this, f8897a, false, 4849).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PO\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z));
        try {
            PnetConnHealthyCheckConfig pnetConnHealthyCheckConfig = (PnetConnHealthyCheckConfig) new Gson().fromJson(str, (Class<Object>) PnetConnHealthyCheckConfig.class);
            if (pnetConnHealthyCheckConfig == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072PP", "0");
            } else {
                com.xunmeng.basiccomponent.pnet.c.g(pnetConnHealthyCheckConfig.enable, pnetConnHealthyCheckConfig.sslPendingBufferMaxLength);
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072PQ\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
    }

    public static b d() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], null, f8897a, true, 4828);
        if (c2.f1422a) {
            return (b) c2.b;
        }
        if (t == null) {
            synchronized (b.class) {
                if (t == null) {
                    t = new b();
                }
            }
        }
        return t;
    }

    public static PnetClientBizType p(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, null, f8897a, true, 4850);
        if (c2.f1422a) {
            return (PnetClientBizType) c2.b;
        }
        if (str == null) {
            return null;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(PnetClientBizType.API.value(), str)) {
            return PnetClientBizType.API;
        }
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(PnetClientBizType.PIC.value(), str)) {
            return null;
        }
        return PnetClientBizType.PIC;
    }

    private List<TProtocolVersion> z(String str, boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8897a, false, 4833);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(TProtocolVersion.kProtocolHttp1_1);
        if (z) {
            arrayList.add(TProtocolVersion.kProtocolHttp2_0);
        }
        if (z2 && PnetProtocolManager.e().g(str)) {
            arrayList.add(TProtocolVersion.kProtocolHttp3);
        }
        return arrayList;
    }

    public com.xunmeng.basiccomponent.pnet.f e(PnetClientBizType pnetClientBizType) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{pnetClientBizType}, this, f8897a, false, 4830);
        if (c2.f1422a) {
            return (com.xunmeng.basiccomponent.pnet.f) c2.b;
        }
        if (!com.xunmeng.basiccomponent.pnet.b.b.f2469a) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ou", "0");
            return null;
        }
        synchronized (x) {
            if (!y) {
                A();
                B();
                y = true;
            }
        }
        synchronized (w) {
            if (this.s.containsKey(pnetClientBizType.value())) {
                return (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, pnetClientBizType.value());
            }
            boolean c3 = PnetProtocolManager.e().c();
            boolean d = PnetProtocolManager.e().d();
            HashSet hashSet = new HashSet();
            hashSet.add(TProtocolVersion.kProtocolHttp1_1);
            if (c3) {
                hashSet.add(TProtocolVersion.kProtocolHttp2_0);
            }
            if (d && PnetProtocolManager.e().g(pnetClientBizType.value())) {
                hashSet.add(TProtocolVersion.kProtocolHttp3);
            }
            String value = pnetClientBizType.value();
            f.a aVar = new f.a();
            aVar.x(value);
            aVar.v(TLogLevel.INFO);
            aVar.y(hashSet);
            aVar.B(PnetHttpBaseConfigManager.b().c(value));
            aVar.C(PnetHttp2ConfigManager.b().c(value));
            aVar.F(PnetQuicConfigManager.a().b(value));
            aVar.G(PnetProtocolManager.e().h(value));
            aVar.I(PnetConnectRaceConfigManager.a().b(value));
            aVar.J(PnetPreConnectConfigManager.b().c(value));
            aVar.K(k.b().c(value));
            aVar.L(PnetConnectConfigManager.b().c(value));
            aVar.H(v);
            aVar.z(PnetCertificateManager.d().a(value));
            aVar.M(PnetDisableRetryConfigManager.c().d(value));
            aVar.A(u);
            aVar.D(b);
            aVar.E(c);
            IDnsResolver c4 = f.b().c(pnetClientBizType);
            if (c4 != null && c4 != f.b().f8902a) {
                aVar.w(new DnsResolver(c4));
            }
            com.xunmeng.basiccomponent.pnet.f N = aVar.N();
            if (N != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(this.s, value, N);
            }
            return N;
        }
    }

    public void f(boolean z, boolean z2) {
        HashMap hashMap;
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8897a, false, 4836).f1422a) {
            return;
        }
        synchronized (w) {
            hashMap = new HashMap(this.s);
        }
        for (String str : hashMap.keySet()) {
            if (!TextUtils.isEmpty(str) && (fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str)) != null) {
                fVar.q(z(str, z, z2));
            }
        }
    }

    public void g(HashMap<String, StHttpBaseConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4837).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StHttpBaseConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StHttpBaseConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.s(value);
                }
            }
        }
    }

    public void h(HashMap<String, StHttp2Config> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4838).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StHttp2Config> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StHttp2Config value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.t(value);
                }
            }
        }
    }

    public void i(HashMap<String, StQuicConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4839).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StQuicConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StQuicConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.u(value);
                }
            }
        }
    }

    public void j(boolean z, boolean z2) {
        HashMap hashMap;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f8897a, false, 4840).f1422a) {
            return;
        }
        synchronized (w) {
            hashMap = new HashMap(this.s);
        }
        for (com.xunmeng.basiccomponent.pnet.f fVar : hashMap.values()) {
            if (fVar != null) {
                fVar.v(z, z2);
            }
        }
    }

    public void k(HashMap<String, StH3DowngradeConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4841).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StH3DowngradeConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StH3DowngradeConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.w(value);
                }
            }
        }
    }

    public void l(HashMap<String, StConnectRaceConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4842).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StConnectRaceConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StConnectRaceConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.x(value);
                }
            }
        }
    }

    public void m(HashMap<String, StPreConnectConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4843).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StPreConnectConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StPreConnectConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.y(value);
                }
            }
        }
    }

    public void n(HashMap<String, StConnectConfig> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4844).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, StConnectConfig> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            StConnectConfig value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.z(value);
                }
            }
        }
    }

    public void o(HashMap<String, List<Integer>> hashMap) {
        com.xunmeng.basiccomponent.pnet.f fVar;
        if (com.android.efix.d.c(new Object[]{hashMap}, this, f8897a, false, 4845).f1422a || hashMap == null) {
            return;
        }
        for (Map.Entry<String, List<Integer>> entry : hashMap.entrySet()) {
            String key = entry.getKey();
            List<Integer> value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                synchronized (w) {
                    fVar = (com.xunmeng.basiccomponent.pnet.f) com.xunmeng.pinduoduo.aop_defensor.l.L(this.s, key);
                }
                if (fVar != null) {
                    fVar.A(value);
                }
            }
        }
    }

    private void B() {
        if (com.android.efix.d.c(new Object[0], this, f8897a, false, 4847).f1422a) {
            return;
        }
        String configuration = Configuration.getInstance().getConfiguration("pnet.config_safe_retry_max_cnt_65400", com.pushsdk.a.d);
        if (configuration != null && !configuration.isEmpty()) {
            try {
                int parseInt = Integer.parseInt(configuration);
                v = parseInt;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pv\u0005\u0007%d", "0", Integer.valueOf(parseInt));
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072PN\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
            }
        }
        C();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q() {
        D(AbTest.getStringValue("exp_conn_healthy_check_v2_67500", com.pushsdk.a.d), false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r() {
        c = TextUtils.equals("true", AbTest.getStringValue("exp_pnet_alt_svc_cache_66600", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Q5\u0005\u0007%s", "0", Boolean.valueOf(c));
        j(b, c);
    }

    private b() {
    }
}
