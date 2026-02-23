package com.xunmeng.pinduoduo.auth_pay.finshellpay.a.b;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.d;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static PackageInfo a(Context context, String str) {
        try {
            return d.a(context.getPackageManager(), str, 0);
        } catch (Exception e) {
            Logger.e("Pay.FinShellUtil", e);
            return null;
        }
    }

    public static int b(Context context, String str) {
        PackageInfo a2 = a(context, str);
        if (a2 != null) {
            return a2.versionCode;
        }
        return 0;
    }
}
