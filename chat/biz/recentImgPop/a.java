package com.xunmeng.pinduoduo.chat.biz.recentImgPop;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.sensitive_api.c;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static RecentImageBean b(Context context, String[] strArr, long j) {
        RecentImageBean recentImageBean = null;
        try {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            List<c.a> h = com.xunmeng.pinduoduo.sensitive_api.c.h(context, uri, strArr, "date_added >= ?", new String[]{j + com.pushsdk.a.d}, "date_added DESC", "chat");
            if (h.size() <= 0 || h.get(0) == null) {
                return null;
            }
            RecentImageBean recentImageBean2 = new RecentImageBean(h.get(0).b, h.get(0).j(), true);
            try {
                recentImageBean2.object = h.get(0);
                return recentImageBean2;
            } catch (Exception e) {
                e = e;
                recentImageBean = recentImageBean2;
                PLog.logI("ObtainRecentImgUtils", Log.getStackTraceString(e), "0");
                return recentImageBean;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static RecentImageBean a(Context context) {
        long currentTimeMillis = System.currentTimeMillis();
        String[] strArr = {"_data", "date_modified", "_id"};
        long c = p.c(TimeStamp.getRealLocalTime());
        if (TimeStamp.isMills(c)) {
            c /= 1000;
        }
        RecentImageBean b = b(context, strArr, c - 60);
        long currentTimeMillis2 = System.currentTimeMillis();
        PLog.logI("ObtainRecentImgUtils", "time1:" + (currentTimeMillis2 - currentTimeMillis), "0");
        return b;
    }
}
