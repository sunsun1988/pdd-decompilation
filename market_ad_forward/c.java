package com.xunmeng.pinduoduo.market_ad_forward;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18080a;

    public static boolean b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22421);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_common_jump_skip_splash_5590", false);
    }

    public static boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22422);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("ab_common_jump_track_5590", false);
    }

    public static boolean d() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22424);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return AbTest.instance().isFlowControl("ab_common_jump_send_bundle_5740", true);
    }

    public static boolean e() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22427);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        boolean equals = TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_enable_widget_main_transfer_5910", "false"));
        Logger.logI("MAF.commonForwardAb", "enableWidgetMainTransfer :" + equals, "0");
        return equals;
    }

    public static boolean f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22428);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_enable_transfer_activity_invisible_6220", "false"));
    }

    public static boolean g() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22429);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_enable_cs_unified_widget_jump_6100", "false"));
    }

    public static boolean h() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22430);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("ab_enable_transferActivity_exclude_from_recent_6160", false);
    }

    public static boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22431);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_fix_page_forward_context_6380", "false")) || com.aimi.android.common.build.a.f883a;
    }

    public static boolean j() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22435);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals("true", com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_enable_unified_jump_preload_video_6460", "false")) || com.aimi.android.common.build.a.f883a;
    }

    public static List<String> k() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22436);
        if (c.f1422a) {
            return (List) c.b;
        }
        return n(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_get_preload_url_list_6400", com.pushsdk.a.d));
    }

    public static boolean l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22438);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_enable_common_transfer_6430", "false"), "true") || com.aimi.android.common.build.a.f883a;
    }

    public static boolean m() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f18080a, true, 22440);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals(com.xunmeng.pinduoduo.market_ad_common.util.b.a("ab_lfs_enable_time_stamp_6470", "false"), "true") || com.aimi.android.common.build.a.f883a;
    }

    private static List<String> n(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f18080a, true, 22437);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Arrays.asList(com.xunmeng.pinduoduo.aop_defensor.l.k(str, ","));
    }
}
