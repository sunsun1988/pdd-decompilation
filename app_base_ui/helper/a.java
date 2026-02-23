package com.xunmeng.pinduoduo.app_base_ui.helper;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static boolean c() {
        return AbTest.isTrue("ab_base_ui_fix_max_min_same_case_6640", false);
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_base_ui_enable_date_picker_new_hour_feature_6480", true);
    }

    public static boolean b() {
        return AbTest.instance().isFlowControl("ab_base_ui_fix_date_picker_edge_case_6480", true);
    }
}
