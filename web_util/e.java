package com.xunmeng.pinduoduo.web_util;

import com.aimi.android.hybrid.module.AMNotification;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {
    public static void a(Page page, boolean z) {
        int i;
        PLog.logD("Uno.AMNotificationUtil", "sendWebVisibilityChangeNotification " + z + " fragment=" + page.l(), "0");
        JSONObject jSONObject = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 0;
        }
        try {
            jSONObject.put("visible", i);
        } catch (JSONException e) {
            PLog.logE("Uno.AMNotificationUtil", "sendWebVisibilityChangeNotification: " + e.getMessage(), "0");
        }
        AMNotification.get().sendNotification(page.p(), "onPageVisibilityChange", jSONObject);
    }

    public static void b(Page page, boolean z) {
        String str;
        PLog.logI("Uno.AMNotificationUtil", "onMultiWindowChange, isMultiWindow: " + z + " fragment=" + page.l(), "0");
        AMNotification aMNotification = AMNotification.get();
        com.aimi.android.hybrid.b.i p = page.p();
        if (z) {
            str = "onEnterMultiWindow";
        } else {
            str = "onExitMultiWindow";
        }
        aMNotification.sendNotification(p, str, null);
    }
}
