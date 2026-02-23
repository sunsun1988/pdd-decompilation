package com.xunmeng.pinduoduo.image_search.api.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static Boolean e;
    private static Boolean f;
    private static Boolean g;

    public static boolean b() {
        if (e == null) {
            e = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_fix_qr_scan_63000", false));
            Logger.logI("ABUtils", "enableFixQrScan: " + e, "0");
        }
        return p.g(e);
    }

    public static boolean c() {
        if (f == null) {
            f = Boolean.valueOf(AbTest.instance().isFlowControl("ab_img_search_fix_camera_preview_64800", false));
            Logger.logI("ABUtils", "fixCameraPreviewRatio: " + f, "0");
        }
        return p.g(f);
    }

    public static boolean d() {
        if (g == null) {
            g = Boolean.valueOf(AbTest.instance().isFlowControl("ab_img_search_camera_need_re_open_64800", false));
            Logger.logI("ABUtils", "isCameraNeedOpenAllOnResumed: " + g, "0");
        }
        return p.g(g);
    }

    public static boolean a() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_enable_album_bottom_sheet_5520", false);
    }
}
