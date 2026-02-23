package com.xunmeng.pinduoduo.app_pay;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static int f7698a;
    public static int b;

    public static void c() {
        int i = f7698a + 1;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072cT\u0005\u0007%s", "0", Integer.valueOf(i));
        h(i);
    }

    public static void d() {
        int i = b + 1;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072dA\u0005\u0007%s", "0", Integer.valueOf(i));
        i(i);
    }

    public static boolean g(Context context, String str) {
        if (context != null && str != null && !l.l(str).isEmpty()) {
            return AppUtils.h(context, str);
        }
        return false;
    }

    public static boolean e() {
        if (f7698a >= com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("Payment.pay_invoke_times_threshold", com.pushsdk.a.d), 3)) {
            return true;
        }
        return false;
    }

    public static boolean f(long j) {
        if (j >= com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.apollo.a.l().y("Payment.pay_jump_timeout", com.pushsdk.a.d), 1000)) {
            return true;
        }
        return false;
    }

    private static void h(int i) {
        f7698a = i;
    }

    private static void i(int i) {
        b = i;
    }
}
