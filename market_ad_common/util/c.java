package com.xunmeng.pinduoduo.market_ad_common.util;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.market_ad_common.scheduler.i;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static JSONObject a(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                Logger.e("MRS.Utils", "parserJSONObject error", e);
                return new JSONObject();
            }
        }
        return new JSONObject();
    }

    public static int d() {
        if (Build.VERSION.SDK_INT > 30 && i.c()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073XM", "0");
            return 201326592;
        }
        return 134217728;
    }

    public static long b() {
        if (i.b()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Xe", "0");
            return TimeStamp.getRealLocalTimeV2();
        }
        return System.currentTimeMillis();
    }

    public static long c() {
        return TimeStamp.getRealLocalTimeV2();
    }

    public static boolean e() {
        return com.xunmeng.pinduoduo.app_status.c.a();
    }
}
