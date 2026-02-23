package com.xunmeng.pinduoduo.push;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.aimi.android.common.util.RandomUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public static String f19641a = "fromNotification";

    public static PendingIntent b(Context context, int i, Intent intent) {
        String str;
        intent.setFlags(268435456);
        if (AbTest.instance().isFlowControl("ab_diff_action_5520", true) && com.aimi.android.common.build.b.k()) {
            str = "com.aimi.android.NOTIFICATION_CLICK_IN_TITAN";
        } else {
            str = "com.aimi.android.NOTIFICATION_CLICK";
        }
        Intent intent2 = new Intent(str);
        intent2.putExtra("notification_id", String.valueOf(i));
        intent2.putExtra("inner_intent", intent);
        intent2.setFlags(268435456);
        intent2.setPackage(l.F(context));
        try {
            return m.b(context, i, intent2, 1073741824);
        } catch (Exception e) {
            Logger.i("PushNotificationUtils", e);
            return null;
        }
    }

    public static PendingIntent d(Context context, String str) {
        Intent intent = new Intent("com.aimi.android.NOTIFICATION_CANCEL");
        intent.setPackage(l.F(context));
        intent.putExtra("cid", str);
        try {
            return m.b(context, RandomUtils.getInstance().nextInt(), intent, 1073741824);
        } catch (Exception e) {
            Logger.i("PushNotificationUtils", e);
            return null;
        }
    }

    public static boolean e(Intent intent) {
        return com.xunmeng.pinduoduo.aop_defensor.h.g(j.f(intent, f19641a));
    }

    public static boolean f(Bundle bundle) {
        return com.xunmeng.pinduoduo.aop_defensor.h.g(bundle.getString(f19641a));
    }

    public static void g(Intent intent, boolean z) {
        intent.putExtra(f19641a, String.valueOf(z));
    }

    public static void h(Bundle bundle, boolean z) {
        bundle.putString(f19641a, String.valueOf(z));
    }

    @Deprecated
    public static PendingIntent c(Context context, int i) {
        String str;
        if (AbTest.instance().isFlowControl("ab_diff_action_5520", true) && com.aimi.android.common.build.b.k()) {
            str = "com.aimi.android.NOTIFICATION_CANCEL_IN_TITAN";
        } else {
            str = "com.aimi.android.NOTIFICATION_CANCEL";
        }
        Intent intent = new Intent(str);
        intent.setPackage(l.F(context));
        intent.putExtra("notification_id", String.valueOf(i));
        try {
            return m.b(context, i, intent, 1073741824);
        } catch (Exception e) {
            Logger.i("PushNotificationUtils", e);
            return null;
        }
    }
}
