package com.xunmeng.pinduoduo.event_impl.h;

import android.app.PddActivityThread;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.connectivity.a.f;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.event.entity.Event;
import com.xunmeng.pinduoduo.event_impl.l.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.j.c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static AtomicLong c;
    private static Set<String> d;
    private static long e;
    private static long f;
    private static com.xunmeng.pinduoduo.event_impl.l.a h;
    private static final Map<String, String> b = new HashMap(6);
    private static final C0626a g = new C0626a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event_impl.h.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0626a {
        private com.xunmeng.pinduoduo.mmkv.a b;
        private String c;
        private long d;
        private boolean e;
        private final Map<String, Long> f = new HashMap();

        private long g(long j) {
            long j2 = j + 1;
            if (j2 > 1000000000) {
                return 1L;
            }
            return j2;
        }

        public void a(String str, Map<String, String> map) {
            long g;
            long e;
            long g2;
            if (str == null) {
                return;
            }
            if (this.e) {
                l.I(map, "_ck_seq", String.valueOf(0));
                l.I(map, "_ck_sequ", String.valueOf(0));
                return;
            }
            synchronized (this) {
                g = g(this.d);
                this.d = g;
                this.b.putLong("_ck_seq", g);
            }
            l.I(map, "_ck_seq", String.valueOf(g));
            l.I(map, "_ck_p", this.c);
            synchronized (this.f) {
                if (this.f.containsKey(str)) {
                    e = p.c((Long) l.h(this.f, str));
                } else {
                    e = this.b.e(str);
                }
                g2 = g(e);
                l.I(this.f, str, Long.valueOf(g2));
                this.b.putLong(str, g2);
            }
            l.I(map, "_ck_sequ", String.valueOf(g2));
        }

        C0626a() {
            this.c = com.pushsdk.a.d;
            this.d = 0L;
            this.e = false;
            String currentProcessName = PddActivityThread.currentProcessName();
            if (!TextUtils.isEmpty(currentProcessName)) {
                String[] k = l.k(currentProcessName, ":");
                if (k.length == 2) {
                    this.c = k[1];
                } else {
                    this.c = "main";
                }
            }
            com.xunmeng.pinduoduo.mmkv.a d = com.xunmeng.pinduoduo.ag.a.d("EVENT-CHECKER-" + this.c, false, "CS");
            this.b = d;
            if (d.l() == -1) {
                this.e = true;
            }
            this.d = this.b.e("_ck_seq");
        }
    }

    private static String i(Map<String, String> map, boolean z) {
        String str = (String) l.h(map, "platform");
        if (l.R("widget", str) || TextUtils.equals("widget", (CharSequence) l.h(map, "refer_chg_platform"))) {
            return "widget";
        }
        if (h == null) {
            h = new com.xunmeng.pinduoduo.event_impl.l.a(Arrays.asList("page_sn", "page_el_sn"), b.a(AbTest.optional().c("event_tracker.widget_filter", "{\"103443\":1,\"104329\":1,\"10441\":{\"2001785\":1,\"2001786\":1,\"2231961\":1,\"2231962\":1,\"2848571\":1,\"3756750\":1,\"4301878\":1,\"4541088\":1,\"4630255\":1,\"5030105\":1,\"5183097\":1,\"5184442\":1,\"5187589\":1,\"5518560\":1},\"63454\":1,\"67419\":{\"3410532\":1},\"73839\":1,\"73912\":1,\"78396\":1,\"79216\":1,\"80149\":1,\"82940\":1,\"84054\":{\"4318929\":1,\"4318930\":1,\"4319148\":1,\"5039462\":1,\"5039463\":1,\"5112987\":1},\"99972\":1,\"99974\":1,\"109436\":1}")), 0);
        }
        if (h.a(map) == 1) {
            return "widget";
        }
        if (z) {
            return "Android";
        }
        return str;
    }

    private static void j(Map<String, String> map, Map<String, String> map2) {
        if (!TextUtils.equals((String) l.h(map, "op"), "event")) {
            return;
        }
        String str = (String) l.h(map, "sub_op");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (d == null) {
            d = new HashSet(Arrays.asList("app_start", "app_resume", "app_pause", "app_stop", "network_changed", "app_url_boot", "app_acted", "app_authorize", "broadcast"));
        }
        if (d.contains(str)) {
            if (e == 0) {
                k();
            }
            long j = e;
            if (j > 0) {
                l.I(map2, "install_time", String.valueOf(j));
            }
            long j2 = f;
            if (j2 > 0) {
                l.I(map2, "update_time", String.valueOf(j2));
            }
        }
    }

    private static String l(Map<String, String> map) {
        Map<String, String> map2 = b;
        l.I(map2, "page_sn", (String) l.h(map, "page_sn"));
        l.I(map2, "page_el_sn", (String) l.h(map, "page_el_sn"));
        l.I(map2, "op", (String) l.h(map, "op"));
        l.I(map2, "sub_op", (String) l.h(map, "sub_op"));
        return AbTest.optional().d(map2);
    }

    public static Map<String, String> a(String str, Event event) {
        Map<String, String> a2 = event.a();
        HashMap hashMap = new HashMap();
        int i = 0;
        if (event.d()) {
            l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
            l.I(hashMap, "platform", i(a2, true));
            l.I(hashMap, "network", f.w() + com.pushsdk.a.d);
            l.I(hashMap, "network_operator", c.n(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.event_impl.params.CommonParamsUtil"));
            l.I(hashMap, "app_version", VersionUtils.getVersionName(NewBaseApplication.getContext()));
            l.I(hashMap, "time", TimeStamp.getRealLocalTimeV2() + com.pushsdk.a.d);
            l.I(hashMap, "local_ip", com.aimi.android.common.e.b.a().i());
            l.I(hashMap, "local_port", com.aimi.android.common.e.b.a().k());
            l.I(hashMap, "uin", com.aimi.android.common.auth.b.N());
            l.I(hashMap, "log_id", StringUtil.get32UUID());
            j(a2, hashMap);
        } else {
            if (TextUtils.isEmpty((CharSequence) l.h(a2, "log_id"))) {
                l.I(hashMap, "log_id", StringUtil.get32UUID());
            }
            String i2 = i(a2, false);
            if (i2 != null) {
                l.I(hashMap, "platform", i2);
            }
        }
        if (com.aimi.android.common.auth.b.S()) {
            i = 1;
        }
        if (DeviceUtil.enableAccessibility()) {
            i |= 10;
        }
        if (i > 0) {
            l.I(hashMap, "app_mode", String.valueOf(i));
        }
        if (c == null) {
            c = new AtomicLong(System.currentTimeMillis());
        }
        l.I(hashMap, "seq", String.valueOf(c.incrementAndGet()));
        String e2 = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (!TextUtils.isEmpty(e2)) {
            l.I(hashMap, "pdd_id", e2);
        }
        l.I(hashMap, "internal_version", String.valueOf(com.aimi.android.common.build.a.S));
        l.I(hashMap, "install_token", DeviceUtil.getUUID(NewBaseApplication.getContext()));
        l.I(hashMap, "pid", String.valueOf(Process.myPid()));
        l.I(hashMap, "manufacture", Build.MANUFACTURER);
        l.I(hashMap, "model", Build.MODEL);
        l.I(hashMap, "brand", Build.BRAND);
        String l = l(a2);
        if (!TextUtils.isEmpty(l)) {
            l.I(hashMap, "ab_tag", l);
        }
        String str2 = (String) l.h(hashMap, "time");
        if (TextUtils.isEmpty((String) l.h(hashMap, "app_version"))) {
            l.I(hashMap, "app_version", VersionUtils.getVersionName(NewBaseApplication.getContext()));
        }
        if (TextUtils.isEmpty(str2)) {
            l.I(hashMap, "time", TimeStamp.getRealLocalTimeV2() + com.pushsdk.a.d);
        }
        g.a(str, hashMap);
        return hashMap;
    }

    private static void k() {
        Context context = NewBaseApplication.getContext();
        try {
            PackageInfo a2 = d.a(context.getPackageManager(), l.F(context), 0);
            e = a2.firstInstallTime;
            f = a2.lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e2) {
            e = -1L;
            f = -1L;
            Logger.e("Event.Impl.CommonParamsUtil", e2);
        }
    }
}
