package com.xunmeng.pinduoduo.timeline.videoalbum.b;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_photo_classify_model_preload_5530", true);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_report_classify_apm_5650", true);
    }

    public static boolean c() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_report_photo_classify_status_6050", true);
    }

    public static boolean d() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_download_model_fast_fail_5530", true);
    }

    public static boolean e() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_support_classify_photo_5630", true);
    }

    public static boolean f() {
        return AbTest.instance().isFlowControl("ab_timeline_enable_track_in_sub_thread_5940", true);
    }
}
