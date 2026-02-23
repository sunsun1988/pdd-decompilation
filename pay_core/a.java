package com.xunmeng.pinduoduo.pay_core;

import android.app.PddActivityThread;
import com.aimi.android.common.build.ServerEnv;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static int b() {
        int i = com.xunmeng.pinduoduo.ag.a.f("app_pay", "Wallet").getInt("k_last_pay_type", -1);
        if (i == -1) {
            return com.aimi.android.common.e.d.a().ae();
        }
        return i;
    }

    public static void c(int i) {
        com.xunmeng.pinduoduo.ag.a.f("app_pay", "Wallet").putInt("k_last_pay_type", i);
        com.aimi.android.common.e.d.a().ag();
    }

    public static int a(int i) {
        boolean z;
        if (com.aimi.android.common.build.c.a() != ServerEnv.TEST && !NewAppConfig.c()) {
            z = false;
        } else {
            z = true;
        }
        switch (i) {
            case 1:
            case 8:
                if (z) {
                    return 36;
                }
                return 6;
            case 2:
                if (!z) {
                    return 4;
                }
                return 32;
            case 3:
                return 12;
            case 4:
            case 6:
            case 16:
            default:
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074hr\u0005\u0007%s", "0", Integer.valueOf(i));
                return 4;
            case 5:
                if (AppUtils.g(PddActivityThread.getApplication(), 5)) {
                    if (z) {
                        return 34;
                    }
                    return 35;
                } else if (z) {
                    return 36;
                } else {
                    return 6;
                }
            case 7:
                if (z) {
                    return 1008;
                }
                return 52;
            case 9:
                return 42001;
            case 10:
                return 97;
            case 11:
                return 322;
            case 12:
                if (z) {
                    return 115;
                }
                return 122;
            case 13:
                return 135;
            case 14:
                return 45001;
            case 15:
                return 56001;
            case 17:
                return 36001;
            case 18:
                return 41301;
        }
    }

    public static int d() {
        return a(b());
    }
}
