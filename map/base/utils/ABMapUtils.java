package com.xunmeng.pinduoduo.map.base.utils;

import com.xunmeng.core.ab.AbTest;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ABMapUtils {
    public static boolean enableDelayCapture() {
        return AbTest.isTrue("ab_express_enable_map_delay_capture_6880", true);
    }

    public static boolean enableJumpNaviPage() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_enable_jump_navi_page_5860", true);
    }

    public static boolean enableLocalDeliver() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_enable_local_deliver_6120", true);
    }

    public static boolean enableMapCabinet() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_map_cabinet_5540", false);
    }

    public static boolean enableMapSlide() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_enable_map_slide_5370", false);
    }

    public static boolean enableMapTrace() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_map_trace_5520", true);
    }

    public static boolean enableNewMapFocus() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_enable_new_map_focus_5500", true);
    }

    public static boolean enableShorterTimeOut() {
        return AbTest.instance().getGrayValue("ab_express_enable_shorter_time_out_6720", true);
    }

    public static boolean enableWarehouse() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_express_enable_warehouse_6160", true);
    }
}
