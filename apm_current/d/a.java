package com.xunmeng.pinduoduo.apm_current.d;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.n;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    public static long a(Context context) {
        long longProperty = ((BatteryManager) l.P(context, "batterymanager")).getLongProperty(1);
        Logger.logI("Pdd.BatteryUtil", "getChargingBattery:" + longProperty + " uAh", "0");
        return longProperty;
    }

    public static boolean b(Context context) {
        Intent a2 = n.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071WB", "0");
            return false;
        } else if (j.b(a2, "plugged", -1) == 0) {
            return false;
        } else {
            return true;
        }
    }
}
