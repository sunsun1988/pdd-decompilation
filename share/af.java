package com.xunmeng.pinduoduo.share;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af {
    public static long e() {
        long j;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074R4", "0");
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("share.share_control_timeout", "5");
        Logger.logI("AppShare.ShareConfig", "config=" + y, "0");
        long j2 = 5;
        try {
            j = Long.parseLong(y);
        } catch (Exception e) {
            Logger.e("AppShare.ShareConfig", e);
            j = 5;
        }
        if (j >= 0) {
            j2 = j;
        }
        long j3 = j2 * 1000;
        Logger.logI("AppShare.ShareConfig", "timeout=" + j3 + "ms", "0");
        return j3;
    }

    public static boolean a() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_share_remote_filter_4820", true);
    }

    public static boolean b() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_qt_share_content_enabled_6340", false);
    }

    public static boolean c() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_qt_multi_clip_data_items_5470", false);
    }

    public static boolean d() {
        return com.xunmeng.pinduoduo.apollo.a.l().s("ab_qt_fit_for_oppo_fold_5770", true);
    }

    public static long f() {
        long j;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("share.share_content_timeout", GalerieService.APPID_OTHERS);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ry\u0005\u0007%s", "0", y);
        long j2 = 10;
        try {
            j = Long.parseLong(y);
        } catch (Exception e) {
            Logger.e("AppShare.ShareConfig", e);
            j = 10;
        }
        if (j >= 0) {
            j2 = j;
        }
        long j3 = j2 * 1000;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074RI\u0005\u0007%d", "0", Long.valueOf(j3));
        return j3;
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("10014", str)) {
            return true;
        }
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("share.contact_channel_white_list", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            return false;
        }
        try {
            JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(y);
            int length = c.length();
            for (int i = 0; i < length; i++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, c.get(i))) {
                    return true;
                }
            }
        } catch (JSONException e) {
            Logger.e("AppShare.ShareConfig", e);
        }
        return false;
    }
}
