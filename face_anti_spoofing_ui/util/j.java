package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    public static String a(String str) {
        return MD5Utils.digest(d() + str + "ctky0FJPq8Tf3gLkiMj0scY3GEM7qUsi");
    }

    public static String b(String str) {
        return MD5Utils.digest(d() + str);
    }

    public static String c(String str) {
        return MD5Utils.digest(d() + str + "TfUDt9gLsRuU4ofqBY6ret2c6m4cNlaJ");
    }

    private static String d() {
        String e = com.xunmeng.pinduoduo.basekit.a.b.b().e();
        if (TextUtils.isEmpty(e) || l.R("dummy", e)) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "error_pdd_id", e);
            e.b(10016).g(hashMap).l();
        }
        return e;
    }
}
