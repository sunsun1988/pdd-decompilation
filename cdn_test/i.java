package com.xunmeng.pinduoduo.cdn_test;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static String a(Context context) {
        if (PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.cdn_test.OperatorCodeReader", "read", "android.permission.READ_PHONE_STATE")) {
            return com.pushsdk.a.d;
        }
        if (Build.VERSION.SDK_INT >= 22) {
            List<SubscriptionInfo> a2 = l.a(context);
            if (a2 == null || a2.isEmpty()) {
                return com.pushsdk.a.d;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
                while (V.hasNext()) {
                    SubscriptionInfo subscriptionInfo = (SubscriptionInfo) V.next();
                    if (subscriptionInfo.getSubscriptionId() == defaultDataSubscriptionId) {
                        return subscriptionInfo.getMcc() + com.pushsdk.a.d + subscriptionInfo.getMnc();
                    }
                }
                return com.pushsdk.a.d;
            }
            return ((SubscriptionInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, 0)).getMcc() + com.pushsdk.a.d + ((SubscriptionInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(a2, 0)).getMnc();
        }
        return ((TelephonyManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "phone")).getSimOperator();
    }
}
