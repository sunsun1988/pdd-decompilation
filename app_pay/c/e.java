package com.xunmeng.pinduoduo.app_pay.c;

import android.text.TextUtils;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.List;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e {
    private static final String b = "DDPay." + e.class.getSimpleName();

    public static boolean a(String str) {
        if (!com.xunmeng.pinduoduo.app_pay.a.p()) {
            return false;
        }
        String str2 = b;
        Logger.logD(str2, "url: " + str, "0");
        if (!TextUtils.isEmpty(str) && str.endsWith(".apk")) {
            d();
            return true;
        }
        List<String> c = c();
        if (c == null || l.u(c) == 0) {
            return false;
        }
        return c.contains(str);
    }

    private static List<String> c() {
        String g = com.xunmeng.pinduoduo.app_pay.b.g();
        if (TextUtils.isEmpty(g)) {
            return null;
        }
        try {
            return JSONFormatUtils.fromJson2List(g, String.class);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void d() {
        EventTrackSafetyUtils.with(NewBaseApplication.getContext()).append("page_sn", "82106").append("page_el_sn", "4222683").append("page_name", "alipay_html").append("page_id", e()).click().track();
    }

    private static String e() {
        long c = p.c(TimeStamp.getRealLocalTime());
        return "82106_" + c + "_" + h.i(Locale.US, "%010d", Integer.valueOf(RandomUtils.getInstance().nextInt(Integer.MAX_VALUE)));
    }
}
