package com.xunmeng.pinduoduo.app_default_home.d;

import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.commonutil.DeviceUtil;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.home.base.util.g;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private final Map<String, Long> h;
    private final Map<String, String> i;
    private boolean j;
    private boolean k;
    private long l;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_default_home.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0397a {

        /* renamed from: a  reason: collision with root package name */
        public static a f7131a = new a();
    }

    private void o() {
        long j;
        Long l = (Long) l.h(this.h, "head_first_request_10icon_ready");
        Long l2 = (Long) l.h(this.h, "body_first_request_image_ready");
        Map<String, Long> map = this.h;
        long j2 = 0;
        if (l != null) {
            j = p.c(l);
        } else {
            j = 0;
        }
        if (l2 != null) {
            j2 = p.c(l2);
        }
        l.I(map, "home_api_render_complete", Long.valueOf(Math.max(j, j2)));
    }

    private static long p() {
        if (Build.VERSION.SDK_INT >= 24) {
            return Process.getStartElapsedRealtime();
        }
        return com.xunmeng.pinduoduo.q.b.a().r();
    }

    private Map<String, String> q() {
        boolean z;
        Object obj;
        HashMap hashMap = new HashMap();
        String str = "0";
        if (l.R("0", l.h(this.i, "splash_advert_visible")) && l.R("0", l.h(this.i, "isFirstOpen")) && l.R("0", l.h(this.i, "is_lite_mode")) && l.R("1", l.h(this.i, "is_add_apm")) && l.R("1", l.h(this.i, "isJumpHome")) && l.R("1", l.h(this.i, "home_home_header_cache_exists")) && l.R("1", l.h(this.i, "is_home_tab")) && l.R("1", l.h(this.i, "is_default_home_visible")) && l.R("1", l.h(this.i, "body_first_request_result")) && l.R("1", l.h(this.i, "head_first_request_result")) && !l.R("1", l.h(this.i, "home_render_popup_view")) && !l.R("1", l.h(this.i, "home_10icon_resource")) && !this.i.containsKey("body_first_request_image_exception") && !this.i.containsKey("head_first_request_10icon_exception") && !this.i.containsKey("body_not_in_screen")) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            obj = "0";
        } else {
            obj = "1";
        }
        l.I(hashMap, "available_data", obj);
        if (Build.VERSION.SDK_INT < 24) {
            str = "1";
        }
        l.I(hashMap, "below_24", str);
        return hashMap;
    }

    public void b(String str) {
        if (this.k) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime > this.l && !this.h.containsKey(str)) {
            l.I(this.h, str, Long.valueOf(elapsedRealtime - this.l));
        }
    }

    public void c(String str, long j) {
        if (!this.k && !this.h.containsKey(str)) {
            l.I(this.h, str, Long.valueOf(j));
        }
    }

    public void d(String str, String str2) {
        if (!this.k && !this.i.containsKey(str)) {
            l.I(this.i, str, str2);
        }
    }

    public void e() {
        if (this.j) {
            return;
        }
        this.j = true;
    }

    public void g() {
        if (this.k) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000723i", "0");
            return;
        }
        e();
        n();
        a().m();
        com.xunmeng.pinduoduo.q.b.a().c();
        o();
        this.k = true;
        if (!this.h.isEmpty()) {
            Map<String, String> q = q();
            ITracker.PMMReport().customReport(new c.a().q(10482L).l(q).n(this.i).o(this.h).v());
            Logger.logI(com.pushsdk.a.d, "\u0005\u000723n\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", q, this.i, this.h);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000723o", "0");
    }

    private a() {
        this.j = false;
        this.k = false;
        this.l = p();
        this.h = new LinkedHashMap();
        this.i = new HashMap();
    }

    private void m() {
        Map<String, Long> d = com.xunmeng.pinduoduo.q.b.a().d();
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "app_create_end")) {
            l.I(this.h, "app_create_end", Long.valueOf(p.c((Long) l.h(d, "app_create_end")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_activity_create_start")) {
            l.I(this.h, "home_activity_create_start", Long.valueOf(p.c((Long) l.h(d, "home_activity_create_start")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_activity_visible")) {
            l.I(this.h, "home_activity_visible", Long.valueOf(p.c((Long) l.h(d, "home_activity_visible")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_activity_visible_new")) {
            l.I(this.h, "home_activity_visible_new", Long.valueOf(p.c((Long) l.h(d, "home_activity_visible_new")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_fragment_parent_onCreate_start")) {
            l.I(this.h, "home_fragment_parent_onCreate_start", Long.valueOf(p.c((Long) l.h(d, "home_fragment_parent_onCreate_start")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_fragment_onStart_start")) {
            l.I(this.h, "home_fragment_onStart_start", Long.valueOf(p.c((Long) l.h(d, "home_fragment_onStart_start")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_fragment_onResume_start")) {
            l.I(this.h, "home_fragment_onResume_start", Long.valueOf(p.c((Long) l.h(d, "home_fragment_onResume_start")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "default_home_fragment_onCreate_start")) {
            l.I(this.h, "default_home_fragment_onCreate_start", Long.valueOf(p.c((Long) l.h(d, "default_home_fragment_onCreate_start")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_default_fragment_onStart_begin")) {
            l.I(this.h, "home_default_fragment_onStart_begin", Long.valueOf(p.c((Long) l.h(d, "home_default_fragment_onStart_begin")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_default_fragment_onResume_begin")) {
            l.I(this.h, "home_default_fragment_onResume_begin", Long.valueOf(p.c((Long) l.h(d, "home_default_fragment_onResume_begin")) - this.l));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.a.b(this.h, "home_activity_create_start") && com.xunmeng.pinduoduo.app_default_home.util.a.b(this.h, "home_10icon_ready")) {
            Map<String, Long> map = this.h;
            l.I(map, "home_activity_startup", Long.valueOf(p.c((Long) l.h(map, "home_10icon_ready")) - p.c((Long) l.h(this.h, "home_activity_create_start"))));
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.c.f() && com.xunmeng.pinduoduo.app_default_home.util.a.b(this.h, "privacy_policy_dialog_show") && com.xunmeng.pinduoduo.app_default_home.util.a.b(this.h, "privacy_policy_accepted")) {
            long c = p.c((Long) l.h(this.h, "privacy_policy_dialog_show"));
            long c2 = p.c((Long) l.h(this.h, "privacy_policy_accepted"));
            if (com.xunmeng.pinduoduo.app_default_home.util.a.b(d, "home_activity_visible_new")) {
                l.I(this.h, "home_activity_visible_new", Long.valueOf((p.c((Long) l.h(d, "home_activity_visible_new")) - (c2 - c)) - this.l));
            }
            if (com.xunmeng.pinduoduo.app_default_home.util.a.b(this.h, "home_10icon_ready")) {
                l.I(this.h, "home_10icon_ready", Long.valueOf(p.c((Long) l.h(this.h, "home_10icon_ready")) - (c2 - c)));
            }
        }
        this.i.putAll(com.xunmeng.pinduoduo.q.b.a().e());
    }

    private void n() {
        String str;
        String str2 = "1";
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_x5_home_idle", false)) {
            d("x5_home_idle", "1");
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.c.d()) {
            d("lego_preload_ab", "1");
        } else {
            d("lego_preload_ab", "0");
        }
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            d("home_snapshot_ab", "1");
        } else if (g.b()) {
            d("home_snapshot_ab", "0");
        }
        boolean s = com.xunmeng.pinduoduo.apollo.a.l().s("ab_speed_compile_switch", false);
        a a2 = a();
        if (s) {
            str = "1";
        } else {
            str = "0";
        }
        a2.d("ab_speed_compile_switch", str);
        if (e.a("ab_app_home_activity_calculate_fps_on_cold_start", false, true)) {
            d("calculate_fps_ab", "1");
        } else {
            d("calculate_fps_ab", "0");
        }
        if (com.aimi.android.common.auth.b.S()) {
            d("is_elder_mode", "1");
        }
        if (DeviceUtil.enableAccessibility()) {
            d("is_enable_accessibility_mode", "1");
        }
        if (!com.xunmeng.pinduoduo.app_default_home.util.c.n()) {
            str2 = "0";
        }
        d("commonExpKey1", str2);
    }

    public static a a() {
        return C0397a.f7131a;
    }

    public boolean f() {
        return this.j;
    }
}
