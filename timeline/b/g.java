package com.xunmeng.pinduoduo.timeline.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g {
    public static String a(String str, int i, String str2) {
        if (!TextUtils.isEmpty(str)) {
            PLog.logI("UserProfilePageUtils", "getScene is" + str, "0");
            return str;
        } else if (i != 3) {
            if (i != 10108) {
                if (i != 10109) {
                    return "HOME_PAGE";
                }
                return "GROUP_CHAT";
            } else if (!b(str2, i)) {
                return "HOME_PAGE";
            } else {
                return "CONTACT_CARD";
            }
        } else {
            return "SCAN_CODE";
        }
    }

    public static boolean b(String str, int i) {
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, com.xunmeng.pinduoduo.timeline.extension.b.b.b()) && i == 10108) {
            return true;
        }
        return false;
    }
}
