package com.xunmeng.pinduoduo.v;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25219a;
    private static volatile com.xunmeng.pinduoduo.data_reporter.e h;
    private static volatile b i;
    private static String j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.v.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public static class C0925a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f25220a;
        private final Map<String, String> g = new HashMap();

        public C0925a b(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25220a, false, 5896);
            if (c.f1422a) {
                return (C0925a) c.b;
            }
            l.I(this.g, "op", str);
            return this;
        }

        public C0925a c(String str) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f25220a, false, 5899);
            if (c.f1422a) {
                return (C0925a) c.b;
            }
            l.I(this.g, "sub_op", str);
            return this;
        }

        public C0925a d(String str, String str2) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, this, f25220a, false, 5901);
            if (c.f1422a) {
                return (C0925a) c.b;
            }
            l.I(this.g, str, str2);
            return this;
        }

        public C0925a e(Map<String, String> map) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{map}, this, f25220a, false, 5904);
            if (c.f1422a) {
                return (C0925a) c.b;
            }
            this.g.putAll(map);
            return this;
        }

        public void f() {
            int i = 0;
            if (com.android.efix.d.c(new Object[0], this, f25220a, false, 5905).f1422a) {
                return;
            }
            if (!AbTest.instance().isFlowControl("ab_cs_tracker_enable_5930", true)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073g0", "0");
                return;
            }
            String str = (String) l.h(this.g, "op");
            String str2 = (String) l.h(this.g, "sub_op");
            if (TextUtils.equals(str, "PERF") && AbTest.instance().isFlowControl("ab_fix_perf_uppercase_6070", true)) {
                str = str.toLowerCase();
                l.I(this.g, "op", str);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073gx", "0");
            }
            String lowerCase = (str + "_" + str2).toLowerCase();
            String str3 = null;
            b f = a.f();
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if ((AbTest.instance().isFlowControl("ab_check_cs_tracker_op_6070", false) || !com.aimi.android.common.build.a.Y()) && !f.f25221a.contains(str)) {
                    str3 = "op(" + str + ") is not in " + f.f25221a;
                } else if (f.c != null && !f.b(f.c, lowerCase)) {
                    str3 = "sampling is enabled for " + lowerCase + ", but not hit";
                }
            } else {
                str3 = "op(" + str + ") or subOp(" + str2 + ") is empty";
            }
            if (!TextUtils.isEmpty(str3)) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "errorMsg", str3);
                l.I(hashMap, "trackData", this.g.toString());
                j.b("track_err", hashMap);
                if (!com.aimi.android.common.build.a.f883a) {
                    return;
                }
                throw new RuntimeException(str3);
            }
            HashSet<String> hashSet = f.b;
            if (hashSet != null && hashSet.contains(lowerCase)) {
                i = 1;
            }
            Logger.logI("Pdd.CsTracker", "track2 key " + lowerCase + ", prio " + i + ", data " + this.g, "0");
            a.c().b(a.e(), i, this.g);
        }
    }

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f25219a, true, 5891).f1422a) {
            return;
        }
        c();
    }

    public static com.xunmeng.pinduoduo.data_reporter.e c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25219a, true, 5893);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.data_reporter.e) c.b;
        }
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    h = new com.xunmeng.pinduoduo.data_reporter.e(new g());
                }
            }
            Logger.logI("Pdd.CsTracker", "high priority set: " + f().b, "0");
        }
        return h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void d() {
        if (com.android.efix.d.c(new Object[0], null, f25219a, true, 5895).f1422a) {
            return;
        }
        c().a();
    }

    public static String e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25219a, true, 5898);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (j == null) {
            if (com.xunmeng.pinduoduo.aop_defensor.h.g(m.j().t("cstrk.meta_domain_6540", null))) {
                j = com.xunmeng.pinduoduo.aj.b.c() + "/api/ptt/data";
            } else if (com.xunmeng.pinduoduo.bridge.a.e() && com.xunmeng.pinduoduo.bridge.a.k()) {
                j = "https://apiv2.hutaojie.com/api/ptt/data";
            } else {
                j = "https://meta.pinduoduo.com/api/ptt/data";
            }
            Logger.logI("Pdd.CsTracker", j, "0");
        }
        return j;
    }

    public static b f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25219a, true, 5900);
        if (c.f1422a) {
            return (b) c.b;
        }
        if (i == null) {
            synchronized (b.class) {
                if (i == null) {
                    i = k();
                    m.j().p("cstrk.tracker_settings_6250", false, com.xunmeng.pinduoduo.v.b.f25222a);
                }
            }
        }
        return i;
    }

    private static b k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f25219a, true, 5902);
        if (c.f1422a) {
            return (b) c.b;
        }
        String y = m.j().y("cstrk.tracker_settings_6250", com.pushsdk.a.d);
        b bVar = (b) JSONFormatUtils.fromJson(y, b.class);
        if (bVar == null) {
            bVar = new b();
        }
        Logger.logI("Pdd.CsTracker", "load track settings " + JSONFormatUtils.toJson(bVar) + " from config " + y, "0");
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {
        @SerializedName("validOps")

        /* renamed from: a  reason: collision with root package name */
        public HashSet<String> f25221a;
        @SerializedName("highPrioKeys")
        public HashSet<String> b;
        @SerializedName("sampleKeys")
        public Map<String, Integer> c;

        private b() {
            this.f25221a = new HashSet<>(Arrays.asList("channel_a", "perf", "s", "push"));
            this.b = new HashSet<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073g2", "0");
        i = k();
    }

    private a() {
    }
}
