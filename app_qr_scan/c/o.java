package com.xunmeng.pinduoduo.app_qr_scan.c;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    private static Boolean e;
    private static Boolean f;

    public static boolean c() {
        if (e == null) {
            e = Boolean.valueOf(AbTest.instance().isFlowControl("ab_scan_pref_use_pddxing_63600", true));
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(e);
    }

    public static boolean d() {
        if (f == null) {
            f = Boolean.valueOf(com.xunmeng.pinduoduo.apollo.a.l().s("ab_image_search_check_camera_permission_63000", true));
            Logger.logI("ScanAbUtils", "disableCheckCameraPermission: " + f, "0");
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(f);
    }

    public static boolean a() {
        return AbTest.instance().isFlowControl("ab_scan_album_ocr_5540", true);
    }

    public static long b() {
        long b = com.xunmeng.pinduoduo.basekit.commonutil.b.b(Configuration.getInstance().getConfiguration("qr_scan.camera_sdk_decode_gap", "800"));
        if (b <= 0) {
            b = 800;
        }
        Logger.logI("ScanAbUtils", "decodeGapConfig.camera_sdk_decode_gap:" + b, "0");
        return b;
    }
}
