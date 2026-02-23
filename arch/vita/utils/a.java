package com.xunmeng.pinduoduo.arch.vita.utils;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8589a;
    private static final AtomicBoolean v = new AtomicBoolean(false);
    private static boolean w = false;
    private static volatile int x = -1;

    private static int A() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4661);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (x == -1) {
            x = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_so_diff_and_new_move_api_6820", String.valueOf(2)), 2);
            Logger.logI("Vita.SoDiff", "getSoDiffAb ab=" + x, "0");
        }
        return x;
    }

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4579);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        if (h == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00072D1", "0");
            return false;
        }
        return h.a("ab_open_comp_usage_report_new_5540", true);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4596);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_comp_visit_statistics_5550", true);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4597);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("comp_auto_clean_5630", true);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4598);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_vita_clean_by_server_5560", true);
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4599);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_vita_manual_qps_5570", true);
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4600);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_comp_daily_usage_report_5630", true);
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4601);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return z("ab_comp_so_optimize_5590", true, false);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4604);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return z("ab_comp_delete_notify_5590", true, false);
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4605);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_comp_download_url_check_5590", true);
    }

    public static boolean k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4611);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("support_zip_diff_switch", false);
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4613);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        AtomicBoolean atomicBoolean = v;
        if (atomicBoolean.get()) {
            return w;
        }
        synchronized (atomicBoolean) {
            if (atomicBoolean.get()) {
                return w;
            }
            w = y("open_index_optimize", false);
            atomicBoolean.set(true);
            return w;
        }
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4627);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_comp_manual_update_5700", true);
    }

    public static boolean n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4637);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_vita_comp_conversion_rate_report_5740", true);
    }

    public static boolean o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4653);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_vita_no_update_local_null_5800", false);
    }

    public static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4656);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_comp_first_hit_update_5800", true);
    }

    public static boolean q() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4659);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return y("ab_vita_comp_auto_update_swtich_5880", false);
    }

    public static boolean r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4664);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return A() == 2;
    }

    public static boolean s() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4668);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return A() >= 1;
    }

    public static boolean t() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4671);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.S("true", com.xunmeng.pinduoduo.arch.vita.b.a.h().c("ab_vita_opt_so_comp_del_task_7000", "false"));
    }

    public static boolean u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f8589a, true, 4673);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.isTrue("ab_vita_enable_bulk_upload_v3_6940", false);
    }

    private static boolean y(String str, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0)}, null, f8589a, true, 4615);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return z(str, z, z);
    }

    private static boolean z(String str, boolean z, boolean z2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f8589a, true, 4619);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        com.xunmeng.pinduoduo.arch.vita.b h = com.xunmeng.pinduoduo.arch.vita.b.a.h();
        if (h == null) {
            return z2;
        }
        return h.a(str, z);
    }
}
