package com.xunmeng.pinduoduo.app_push_empower.b;

import com.android.efix.d;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.basekit.commonutil.b;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.helper.MonikaHelper;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7716a = null;
    public static int b = 0;
    public static int c = 1;
    public static int e = 1;
    public static int f = 2;
    public static long g;
    public static final e<Integer> h;
    private static final e<Integer> u = MonikaHelper.getExpValue("pinduoduo_Android.ontopMediaStyle", 0);
    public static int d = 0;
    private static final e<Integer> v = MonikaHelper.getExpValue("pinduoduo_Android.ontopWaitTime", d);

    public static boolean i() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20767);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return j() && p.b(v.get()) == f;
    }

    public static boolean j() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20768);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (p.b(MonikaHelper.getExpValue("notify_enable_default_refresh_on_top", 1).get()) == 1) {
            e<Integer> eVar = v;
            return p.b(eVar.get()) == d || p.b(eVar.get()) == f;
        }
        return false;
    }

    public static boolean k() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20770);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return p.b(MonikaHelper.getExpValue("notify_enable_future_time_ontop_5640", 1).get()) == 1;
    }

    public static boolean l() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20771);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_enable_future_time_ontop_hw_5590", true);
    }

    public static boolean m() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20784);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_enable_future_time_ontop_oppo_5590", false);
    }

    public static boolean n() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20785);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_empower_enable_wait_time_refresh_5590", true) && p.b(v.get()) == e;
    }

    public static boolean o() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20786);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_empower_enable_refresh_top_5580", false);
    }

    public static int p() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20789);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        int a2 = b.a(Configuration.getInstance().getConfiguration("notify.return_top_count", GalerieService.APPID_OTHERS));
        if (a2 <= 0) {
            return 10;
        }
        return a2;
    }

    public static boolean q() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20797);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("ab_empower_enable_refresh_times_limit_5590", true);
    }

    public static boolean r() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20805);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_empower_enable_media_style_5590", false) && p.b(u.get()) == c;
    }

    public static boolean s() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20806);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00072eT", "0");
        return p.b(MonikaHelper.getExpValue("pinduoduo_Android.ontopMediaStyle2", 0).get()) == 1;
    }

    public static boolean t() {
        com.android.efix.e c2 = d.c(new Object[0], null, f7716a, true, 20811);
        if (c2.f1422a) {
            return ((Boolean) c2.b).booleanValue();
        }
        if (RomOsUtil.a()) {
            return com.aimi.android.common.build.a.f883a || p.b(MonikaHelper.getExpValue("notify_enable_lock_show_5650", 0).get()) == 1;
        }
        return false;
    }

    static {
        long j;
        if (com.aimi.android.common.build.a.f883a) {
            j = 80000;
        } else {
            j = 900000;
        }
        g = j;
        h = MonikaHelper.getExpValue("notify_enable_new_medium_card_5620", 0);
    }
}
