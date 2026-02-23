package com.xunmeng.pinduoduo.basiccomponent.pquic.base;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basiccomponent.pquic.base.ConfigStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static String s = "";
    private static ConfigStruct.NetworkConfig t = new ConfigStruct.NetworkConfig();
    private static final Map<String, String> u = new HashMap();
    private static ConfigStruct.TransportConfig v = new ConfigStruct.TransportConfig(true, false, false, "cubic", "bbr");
    private static ConfigStruct.NovaConfig w = null;
    private static ConfigStruct.StCCExpConfig x = null;
    private static volatile boolean y = false;
    private static volatile boolean z = false;
    private static volatile boolean A = false;
    private static volatile boolean B = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.pquic.base.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0503a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8824a;
        public boolean b;
        public boolean c;
        public boolean d;

        private C0503a() {
            this.f8824a = false;
            this.b = false;
            this.c = false;
            this.d = false;
        }
    }

    private static void C(String str, String str2) {
        if (str != null && str2 != null) {
            h(str, Configuration.getInstance().getConfiguration(str, str2), true);
            Configuration.getInstance().registerListener(str, new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.1
                @Override // com.xunmeng.core.config.d
                public void onConfigChanged(String str3, String str4, String str5) {
                    a.h(str3, str5, false);
                }
            });
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00072MU", "0");
    }

    private static synchronized void D(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072MW", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072MX\u0005\u0007%s\u0005\u0007%s", "0", s, str);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(s, str)) {
                ArrayList arrayList = (ArrayList) new Gson().fromJson(str, new TypeToken<List<ConfigStruct.HostConfig>>() { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.base.Config$2
                }.getType());
                if (arrayList == null) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00072MY", "0");
                    return;
                }
                ConfigStruct.NetworkConfig networkConfig = new ConfigStruct.NetworkConfig(arrayList);
                if (com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.g(networkConfig, z2) == 0) {
                    t = networkConfig;
                    s = str;
                    E();
                }
            }
        }
    }

    private static void E() {
        Map<String, String> map = u;
        synchronized (map) {
            map.clear();
            Iterator W = com.xunmeng.pinduoduo.aop_defensor.l.W(t.hostConfigList);
            while (W.hasNext()) {
                ConfigStruct.HostConfig hostConfig = (ConfigStruct.HostConfig) W.next();
                Iterator W2 = com.xunmeng.pinduoduo.aop_defensor.l.W(hostConfig.reqHostList);
                while (W2.hasNext()) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(u, (String) W2.next(), hostConfig.host);
                }
            }
        }
    }

    private static synchronized void F(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Nw", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nx\u0005\u0007%s", "0", str);
            ConfigStruct.TransportConfig transportConfig = (ConfigStruct.TransportConfig) new Gson().fromJson(str, (Class<Object>) ConfigStruct.TransportConfig.class);
            synchronized (a.class) {
                v = transportConfig;
                H(z2);
            }
        }
    }

    private static void G(ConfigStruct.TransportConfig transportConfig, boolean z2) {
        if (transportConfig == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Nw", "0");
        } else {
            com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.h(transportConfig, z2);
        }
    }

    private static void I(boolean z2) {
        C0503a c0503a = new C0503a();
        c0503a.f8824a = AbTest.instance().isFlowControl("ab_pquic_config_log_56000", false);
        c0503a.b = AbTest.instance().isFlowControl("ab_pquic_config_0rtt_63000", false);
        c0503a.c = AbTest.instance().isFlowControl("ab_pquic_config_conn_migration_56000", false);
        c0503a.d = AbTest.instance().isFlowControl("ab_pquic_config_h3_cc_algo_62800", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072OD\u0005\u0007%b\u0005\u0007%b\u0005\u0007%b\u0005\u0007%b", "0", Boolean.valueOf(c0503a.f8824a), Boolean.valueOf(c0503a.b), Boolean.valueOf(c0503a.c), Boolean.valueOf(c0503a.d));
        ConfigStruct.TransportConfig transportConfig = new ConfigStruct.TransportConfig(true, false, false, "cubic", "bbr");
        synchronized (a.class) {
            if (v != null) {
                if (c0503a.f8824a) {
                    transportConfig.quiet_log = v.quiet_log;
                }
                if (c0503a.b) {
                    transportConfig.switch_0RTT = v.switch_0RTT;
                }
                if (c0503a.c) {
                    transportConfig.switch_conn_migration = v.switch_conn_migration;
                }
                if (c0503a.d) {
                    transportConfig.http3_cc_algo = v.http3_cc_algo;
                }
            }
        }
        G(transportConfig, z2);
    }

    private static void K(String str, boolean z2, boolean z3) {
        if (str == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072Ry", "0");
        } else {
            com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.l(str, z2, z3);
        }
    }

    private static synchronized void L(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072S5", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nx\u0005\u0007%s", "0", str);
            ConfigStruct.ConnectionConfig connectionConfig = (ConfigStruct.ConnectionConfig) new Gson().fromJson(str, (Class<Object>) ConfigStruct.ConnectionConfig.class);
            if (connectionConfig == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072SB", "0");
            } else {
                com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.i(connectionConfig, z2);
            }
        }
    }

    private static synchronized void M(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072T7", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nx\u0005\u0007%s", "0", str);
            ConfigStruct.Http3Config http3Config = (ConfigStruct.Http3Config) new Gson().fromJson(str, (Class<Object>) ConfigStruct.Http3Config.class);
            if (http3Config == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072T9", "0");
            } else {
                com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.j(http3Config, z2);
            }
        }
    }

    private static synchronized void N(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072Tz", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072Nx\u0005\u0007%s", "0", str);
            ConfigStruct.NovaConfig novaConfig = (ConfigStruct.NovaConfig) new Gson().fromJson(str, (Class<Object>) ConfigStruct.NovaConfig.class);
            if (novaConfig == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072TB", "0");
                return;
            }
            w = novaConfig;
            com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.k(novaConfig, z2);
        }
    }

    private static synchronized void O(boolean z2) {
        synchronized (a.class) {
            if (z2) {
                com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.o(3);
            } else {
                com.xunmeng.pinduoduo.basiccomponent.pquic.jni.a.o(2);
            }
        }
    }

    private static synchronized void R(String str, boolean z2) {
        synchronized (a.class) {
            if (str == null) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072U9\u0005\u0007%s\u0005\u0007%b", "0", str, Boolean.valueOf(z2));
            ConfigStruct.StCCExpConfig stCCExpConfig = (ConfigStruct.StCCExpConfig) new Gson().fromJson(str, (Class<Object>) ConfigStruct.StCCExpConfig.class);
            if (stCCExpConfig == null) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072UH", "0");
            } else {
                x = stCCExpConfig;
            }
        }
    }

    public static String e(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        Map<String, String> map = u;
        synchronized (map) {
            if (map.containsKey(str)) {
                return (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
            }
            return com.pushsdk.a.d;
        }
    }

    public static synchronized ConfigStruct.StCCExpConfig f() {
        ConfigStruct.StCCExpConfig stCCExpConfig;
        synchronized (a.class) {
            stCCExpConfig = x;
        }
        return stCCExpConfig;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r8, "pquic.network_config_62800") != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(java.lang.String r8, java.lang.String r9, boolean r10) {
        /*
            java.lang.String r0 = "0"
            java.lang.String r1 = ""
            if (r8 == 0) goto L7a
            if (r9 != 0) goto La
            goto L7a
        La:
            r2 = 3
            java.lang.Object[] r3 = new java.lang.Object[r2]
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r10)
            r5 = 0
            r3[r5] = r4
            r4 = 1
            r3[r4] = r8
            r6 = 2
            r3[r6] = r9
            java.lang.String r7 = "\u0005\u00072Mq\u0005\u0007%b\u0005\u0007%s\u0005\u0007%s"
            com.xunmeng.core.log.Logger.logI(r1, r7, r0, r3)
            r0 = -1
            int r1 = com.xunmeng.pinduoduo.aop_defensor.l.i(r8)
            r3 = 4
            switch(r1) {
                case -346653546: goto L50;
                case 417605763: goto L46;
                case 439620469: goto L3c;
                case 580635248: goto L33;
                case 1574454360: goto L29;
                default: goto L28;
            }
        L28:
            goto L5a
        L29:
            java.lang.String r1 = "pquic.transport_config"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r1)
            if (r8 == 0) goto L5a
            r5 = 1
            goto L5b
        L33:
            java.lang.String r1 = "pquic.network_config_62800"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r1)
            if (r8 == 0) goto L5a
            goto L5b
        L3c:
            java.lang.String r1 = "pquic.nova_config"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r1)
            if (r8 == 0) goto L5a
            r5 = 4
            goto L5b
        L46:
            java.lang.String r1 = "pquic.connection_config"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r1)
            if (r8 == 0) goto L5a
            r5 = 2
            goto L5b
        L50:
            java.lang.String r1 = "pquic.http3_config"
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.l.R(r8, r1)
            if (r8 == 0) goto L5a
            r5 = 3
            goto L5b
        L5a:
            r5 = -1
        L5b:
            if (r5 == 0) goto L76
            if (r5 == r4) goto L72
            if (r5 == r6) goto L6e
            if (r5 == r2) goto L6a
            if (r5 == r3) goto L66
            goto L79
        L66:
            N(r9, r10)
            goto L79
        L6a:
            M(r9, r10)
            goto L79
        L6e:
            L(r9, r10)
            goto L79
        L72:
            F(r9, r10)
            goto L79
        L76:
            D(r9, r10)
        L79:
            return
        L7a:
            java.lang.String r8 = "\u0005\u00072Mo"
            com.xunmeng.core.log.Logger.logE(r1, r8, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.basiccomponent.pquic.base.a.h(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j() {
        A = AbTest.isTrue("ab_pquic_enable_wifi_ipv6_first_68900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072VG\u0005\u0007%b", "0", Boolean.valueOf(A));
        K("ab_pquic_enable_wifi_ipv6_first_68900", A, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072ZJ", "0");
        I(false);
    }

    private static void H(boolean z2) {
        I(z2);
        if (z2) {
            m.j().o(b.f8825a);
        }
    }

    private static void J() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_retry_connect_56100", true);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072OH\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        K("ab_pquic_enable_retry_connect_56100", isFlowControl, true);
        boolean isFlowControl2 = AbTest.instance().isFlowControl("ab_pquic_enable_fast_req_callback_57500", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pj\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl2));
        K("ab_pquic_enable_fast_req_callback_57500", isFlowControl2, true);
        y = AbTest.instance().isFlowControl("ab_pquic_enable_gslb_redirect_62800", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Pn\u0005\u0007%b", "0", Boolean.valueOf(y));
        z = AbTest.instance().isFlowControl("ab_pquic_enable_session_cache_65900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PV\u0005\u0007%b", "0", Boolean.valueOf(z));
        K("ab_pquic_enable_session_cache_65900", z, true);
        boolean isFlowControl3 = AbTest.instance().isFlowControl("ab_pquic_enable_warning_log_62800", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072PZ\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl3));
        O(isFlowControl3);
        boolean isFlowControl4 = AbTest.instance().isFlowControl("ab_pquic_enable_request_log", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qv\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl4));
        K("ab_pquic_enable_request_log", isFlowControl4, true);
        boolean equals = TextUtils.equals("true", AbTest.optional().c("ab_pquic_enable_smooth_exit_v2_65000", "false"));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Qy\u0005\u0007%b", "0", Boolean.valueOf(equals));
        K("ab_pquic_enable_smooth_exit_v2_65000", equals, true);
        A = AbTest.isTrue("ab_pquic_enable_wifi_ipv6_first_68900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072R2\u0005\u0007%b", "0", Boolean.valueOf(A));
        K("ab_pquic_enable_wifi_ipv6_first_68900", A, true);
        m.j().l("ab_pquic_enable_retry_connect_56100", false, c.f8826a);
        m.j().l("ab_pquic_enable_fast_req_callback_57500", false, d.f8827a);
        m.j().l("ab_pquic_enable_gslb_redirect_62800", false, e.f8828a);
        m.j().l("ab_pquic_enable_session_cache_65900", false, f.f8829a);
        AbTest.instance().staticRegisterABChangeListener("ab_pquic_enable_warning_log_62800", false, g.f8830a);
        AbTest.instance().staticRegisterABChangeListener("ab_pquic_enable_request_log", false, h.f8831a);
        AbTest.instance().staticRegisterExpKeyChangedListener("ab_pquic_enable_smooth_exit_v2_65000", false, i.f8832a);
        AbTest.registerKeyChangeListener("ab_pquic_enable_wifi_ipv6_first_68900", false, j.f8833a);
    }

    private static void P(final String str, final String str2) {
        Q(str, AbTest.optional().c(str, str2), true);
        AbTest.instance().staticRegisterExpKeyChangedListener(str, false, new com.xunmeng.core.ab.api.b(str, str2) { // from class: com.xunmeng.pinduoduo.basiccomponent.pquic.base.k

            /* renamed from: a  reason: collision with root package name */
            private final String f8834a;
            private final String b;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                a.Q(r0, AbTest.optional().c(this.f8834a, this.b), false);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8834a = str;
                this.b = str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void Q(String str, String str2, boolean z2) {
        boolean z3;
        String D = m.j().D(str);
        if (TextUtils.isEmpty(D)) {
            D = "null";
            z3 = false;
        } else {
            z3 = true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072U7\u0005\u0007%s\u0005\u0007%s\u0005\u0007%b", "0", str, D, Boolean.valueOf(z2));
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("ab_monica_pquic_cc_64500", str)) {
            B = z3;
            R(str2, z2);
        }
    }

    public static void a() {
        J();
        C("pquic.network_config_62800", "[{\"host\": \"quic.pinduoduo.com\",\"port\": 443,\"ipList\": [],\"reqHostList\": [\"api.pinduoduo.com\"]}]");
        C("pquic.transport_config", "{\"quiet_log\":\"true\",\"switch_0RTT\":\"false\",\"switch_conn_migration\":\"false\",\"http3_cc_algo\":\"cubic\",\"transport_cc_algo\":\"bbr\"}");
        C("pquic.connection_config", "{\"conn_default_timeout\":10,\"conn_wifi_timeout\":10,\"conn_4G_timeout\":10,\"conn_3G_timeout\":12,\"conn_2G_timeout\":15,\"dns_timeout\":2,\"idle_timeout\":30,\"client_all_max\":6,\"client_per_host_max\":3}");
        C("pquic.http3_config", "{\"req_timeout\":10,\"restart_max\":2,\"restart_stateless_reset_gap\":2000}");
        C("pquic.nova_config", "{\"enable_ipv6\":false,\"gslb_timeout\":0,\"httpdns_timeout\":500}");
        P("ab_monica_pquic_cc_64500", com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_smooth_exit_v2_65000", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Wa\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        K("ab_pquic_enable_smooth_exit_v2_65000", isFlowControl, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_request_log", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072WF\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        K("ab_pquic_enable_request_log", isFlowControl, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_warning_log_62800", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072X8\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        O(isFlowControl);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void n() {
        z = AbTest.instance().isFlowControl("ab_pquic_enable_session_cache_65900", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072XJ\u0005\u0007%b", "0", Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void o() {
        y = AbTest.instance().isFlowControl("ab_pquic_enable_gslb_redirect_62800", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ye\u0005\u0007%b", "0", Boolean.valueOf(y));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_fast_req_callback_57500", false);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072YL\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        K("ab_pquic_enable_fast_req_callback_57500", isFlowControl, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void q() {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_pquic_enable_retry_connect_56100", true);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072Ze\u0005\u0007%b", "0", Boolean.valueOf(isFlowControl));
        K("ab_pquic_enable_retry_connect_56100", isFlowControl, false);
    }

    public static boolean b() {
        return y;
    }

    public static boolean c() {
        return z;
    }

    public static boolean d() {
        return A;
    }

    public static boolean g() {
        return B;
    }
}
