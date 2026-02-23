package com.xunmeng.pinduoduo.popup.ac;

import android.text.TextUtils;
import com.aimi.android.common.e.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.template.app.activity.ActivityPopupDataEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String a(String str) {
        String b = com.xunmeng.pinduoduo.ag.a.f(ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP, "Popup").b(str);
        if (TextUtils.isEmpty(b)) {
            b = d.a().j(str);
            if (!TextUtils.isEmpty(b)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074xn\u0005\u0007%s\u0005\u0007%s", "0", str, b);
                com.xunmeng.pinduoduo.ag.a.f(ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP, "Popup").putString(str, b).apply();
            }
        }
        return b;
    }

    public static void b(String str, String str2) {
        com.xunmeng.pinduoduo.ag.a.f(ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP, "Popup").putString(str, str2).apply();
        d.a().l().putString(str, str2).apply();
    }

    public static boolean c(String str) {
        if (!com.xunmeng.pinduoduo.ag.a.f(ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP, "Popup").contains(str) && !d.a().c(str)) {
            return false;
        }
        return true;
    }
}
