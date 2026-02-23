package com.xunmeng.pinduoduo.c_pnet;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.struct.StH3DowngradeConfig;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.c_pnet.PnetProtocolManager;
import com.xunmeng.pinduoduo.mmkv.MMKVCompat;
import com.xunmeng.pinduoduo.mmkv.constants.MMKVModuleSource;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PnetProtocolManager {
    private static volatile PnetProtocolManager k;
    private static final Object m = new Object();

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f8893a;
    public volatile boolean b;
    private volatile boolean l;
    private HashSet<String> n;
    private com.xunmeng.pinduoduo.mmkv.a p;
    private PnetH3DowngradeConfigMap o = new PnetH3DowngradeConfigMap();
    private volatile boolean q = false;
    private HashSet<String> r = new HashSet<>();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.c_pnet.PnetProtocolManager$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass2 implements com.xunmeng.core.ab.api.a {
        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            PnetProtocolManager.this.i();
        }

        @Override // com.xunmeng.core.ab.api.a
        public void c() {
            boolean isFlowControl = AbTest.instance().isFlowControl("ab_pnet_enable_use_http3_64900", false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pw\u0005\u0007%s", "0", Boolean.valueOf(isFlowControl));
            PnetProtocolManager.this.b = isFlowControl;
            b.d().f(PnetProtocolManager.this.f8893a, PnetProtocolManager.this.d());
            if (PnetProtocolManager.this.b) {
                com.xunmeng.basiccomponent.pnet.h.a().execute(ThreadBiz.Network, "PnetProtocolManager#reportH3DowngradeInit", new Runnable(this) { // from class: com.xunmeng.pinduoduo.c_pnet.i

                    /* renamed from: a  reason: collision with root package name */
                    private final PnetProtocolManager.AnonymousClass2 f8912a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f8912a.b();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8912a = this;
                    }
                });
            }
        }
    }

    public void f(String str, String str2, boolean z) {
        Logger.logW(com.pushsdk.a.d, "\u0005\u00072QL\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), str2);
        if (z) {
            this.l = true;
            s(null, z);
            if (str2 == null) {
                str2 = "empty";
            }
            x("global", str2);
            return;
        }
        PnetClientBizType p = b.p(str);
        if (p == null) {
            return;
        }
        s(p, false);
        String value = p.value();
        if (str2 == null) {
            str2 = "empty";
        }
        x(value, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PnetH3DowngradeConfigMap {
        HashMap<String, StH3DowngradeConfig> configMap;
        long globalDowngradeDuration;

        private PnetH3DowngradeConfigMap() {
            this.globalDowngradeDuration = 86400000L;
            this.configMap = null;
        }
    }

    private PnetProtocolManager() {
        HashMap<String, StH3DowngradeConfig> hashMap;
        StH3DowngradeConfig stH3DowngradeConfig;
        PnetH3DowngradeConfigMap pnetH3DowngradeConfigMap;
        this.f8893a = false;
        this.b = false;
        this.l = false;
        this.n = new HashSet<>();
        StH3DowngradeConfig stH3DowngradeConfig2 = null;
        this.p = null;
        this.f8893a = AbTest.instance().isFlowControl("ab_pnet_enable_use_http2_62000", false);
        this.b = AbTest.instance().isFlowControl("ab_pnet_enable_use_http3_64900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PD\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.f8893a), Boolean.valueOf(this.b));
        AbTest.instance().staticRegisterABChangeListener("ab_pnet_enable_use_http2_62000", false, new com.xunmeng.core.ab.api.a() { // from class: com.xunmeng.pinduoduo.c_pnet.PnetProtocolManager.1
            @Override // com.xunmeng.core.ab.api.a
            public void c() {
                boolean isFlowControl = AbTest.instance().isFlowControl("ab_pnet_enable_use_http2_62000", false);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072Px\u0005\u0007%s", "0", Boolean.valueOf(isFlowControl));
                PnetProtocolManager.this.f8893a = isFlowControl;
                b.d().f(PnetProtocolManager.this.f8893a, PnetProtocolManager.this.d());
            }
        });
        AbTest.instance().staticRegisterABChangeListener("ab_pnet_enable_use_http3_64900", false, new AnonymousClass2());
        w(Configuration.getInstance().getConfiguration("pnet.h3_downgrade_config_68900", com.pushsdk.a.d), true);
        Configuration.getInstance().registerListener("pnet.h3_downgrade_config_68900", new com.xunmeng.core.config.d(this) { // from class: com.xunmeng.pinduoduo.c_pnet.h

            /* renamed from: a  reason: collision with root package name */
            private final PnetProtocolManager f8911a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                this.f8911a.j(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8911a = this;
            }
        });
        try {
            com.xunmeng.pinduoduo.mmkv.a f = new MMKVCompat.a(MMKVModuleSource.Network, "MMKV_MODULE_FOR_PNET_HTTP3").e().a(MMKVCompat.ProcessMode.multiProcess).f();
            this.p = f;
            if (f != null) {
                String string = f.getString("network_id", com.pushsdk.a.d);
                String v = v();
                long j = -1;
                long j2 = this.p.getLong("downgrade_timestamp_global", -1L);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072PF\u0005\u0007%s\u0005\u0007%s\u0005\u0007%d", "0", v, string, Long.valueOf(j2));
                if (j2 > 0) {
                    long currentTimeMillis = System.currentTimeMillis() - j2;
                    if (TextUtils.equals(v, string) && (pnetH3DowngradeConfigMap = this.o) != null && currentTimeMillis <= pnetH3DowngradeConfigMap.globalDowngradeDuration) {
                        this.l = true;
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qd", "0");
                    }
                }
                PnetH3DowngradeConfigMap pnetH3DowngradeConfigMap2 = this.o;
                if (pnetH3DowngradeConfigMap2 != null) {
                    hashMap = pnetH3DowngradeConfigMap2.configMap;
                } else {
                    hashMap = null;
                }
                StH3DowngradeConfig stH3DowngradeConfig3 = new StH3DowngradeConfig();
                HashSet<String> u = u();
                this.n = u;
                Iterator<String> it = u.iterator();
                while (it.hasNext()) {
                    String next = it.next();
                    if (!TextUtils.isEmpty(next)) {
                        if (hashMap != null && hashMap.containsKey(next)) {
                            stH3DowngradeConfig = hashMap.get(next);
                        } else {
                            stH3DowngradeConfig = stH3DowngradeConfig2;
                        }
                        stH3DowngradeConfig = stH3DowngradeConfig == null ? stH3DowngradeConfig3 : stH3DowngradeConfig;
                        String t = t(next);
                        long j3 = this.p.getLong(t, j);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qe\u0005\u0007%s\u0005\u0007%d", "0", t, Long.valueOf(j3));
                        if (j3 > 0 && System.currentTimeMillis() - j3 <= stH3DowngradeConfig.downgradeDuration) {
                            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Qg\u0005\u0007%s", "0", next);
                            this.n.remove(next);
                        }
                        stH3DowngradeConfig2 = null;
                        j = -1;
                    }
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qh", "0");
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072QK\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
        if (this.b) {
            i();
        }
    }

    public static PnetProtocolManager e() {
        if (k == null) {
            synchronized (PnetProtocolManager.class) {
                if (k == null) {
                    k = new PnetProtocolManager();
                }
            }
        }
        return k;
    }

    private void s(PnetClientBizType pnetClientBizType, boolean z) {
        try {
            if (this.p == null) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (z) {
                String v = v();
                this.p.putString("network_id", v);
                this.p.putLong("downgrade_timestamp_global", currentTimeMillis).commit();
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072QN\u0005\u0007%s\u0005\u0007%d", "0", v, Long.valueOf(currentTimeMillis));
            } else if (pnetClientBizType != null) {
                this.p.putLong(t(pnetClientBizType.value()), currentTimeMillis).commit();
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072QO\u0005\u0007%s\u0005\u0007%d", "0", pnetClientBizType.value(), Long.valueOf(currentTimeMillis));
            }
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Rh\u0005\u0007%s", "0", com.xunmeng.pinduoduo.aop_defensor.l.r(th));
        }
    }

    private String t(String str) {
        return "downgrade_timestamp_" + str;
    }

    private HashSet<String> u() {
        PnetClientBizType[] values;
        HashSet<String> hashSet = new HashSet<>();
        for (PnetClientBizType pnetClientBizType : PnetClientBizType.values()) {
            if (!TextUtils.isEmpty(pnetClientBizType.value())) {
                hashSet.add(pnetClientBizType.value());
            }
        }
        return hashSet;
    }

    private void x(String str, String str2) {
        if (!com.xunmeng.pinduoduo.aop_defensor.l.R("init", str2)) {
            if (this.r.contains(str)) {
                return;
            }
            this.r.add(str);
        }
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "bizName", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap2, "downgradeScene", str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072RO\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        ITracker.PMMReport().customReport(new c.a().l(hashMap).n(hashMap2).q(90966L).v());
    }

    public boolean d() {
        if (this.b && !this.l) {
            return true;
        }
        return false;
    }

    public boolean g(String str) {
        boolean contains;
        if (str == null) {
            return false;
        }
        synchronized (m) {
            contains = this.n.contains(str);
        }
        return contains;
    }

    public void i() {
        if (this.q) {
            return;
        }
        this.q = true;
        if (!this.l) {
            x("global", "init");
        }
        synchronized (m) {
            Iterator<String> it = this.n.iterator();
            while (it.hasNext()) {
                x(it.next(), "init");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(String str, String str2, String str3) {
        if (TextUtils.equals("pnet.h3_downgrade_config_68900", str)) {
            w(str3, false);
        }
    }

    private String v() {
        String c = com.aimi.android.common.util.j.c(NewBaseApplication.c());
        if (c == null) {
            return com.pushsdk.a.d;
        }
        return c;
    }

    private void w(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Rj\u0005\u0007%s\u0005\u0007%s", "0", str, Boolean.valueOf(z));
        PnetH3DowngradeConfigMap pnetH3DowngradeConfigMap = (PnetH3DowngradeConfigMap) JSONFormatUtils.fromJson(str, PnetH3DowngradeConfigMap.class);
        if (pnetH3DowngradeConfigMap != null && pnetH3DowngradeConfigMap.configMap != null) {
            this.o = pnetH3DowngradeConfigMap;
            if (!z) {
                b.d().k(pnetH3DowngradeConfigMap.configMap);
            }
        }
    }

    public StH3DowngradeConfig h(String str) {
        PnetH3DowngradeConfigMap pnetH3DowngradeConfigMap;
        HashMap<String, StH3DowngradeConfig> hashMap;
        if (TextUtils.isEmpty(str) || (pnetH3DowngradeConfigMap = this.o) == null || (hashMap = pnetH3DowngradeConfigMap.configMap) == null || !hashMap.containsKey(str)) {
            return null;
        }
        return (StH3DowngradeConfig) com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap, str);
    }

    public boolean c() {
        return this.f8893a;
    }
}
