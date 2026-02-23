package com.xunmeng.pinduoduo.power_monitor.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.n;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static long a(Context context) {
        try {
            long longProperty = ((BatteryManager) context.getSystemService("batterymanager")).getLongProperty(1);
            Logger.logI("Pdd.BatteryUtil", "getChargingBattery:" + longProperty + " uAh", "0");
            return longProperty / 1000;
        } catch (Throwable th) {
            Logger.e("Pdd.BatteryUtil", th);
            return 0L;
        }
    }

    public static boolean b() {
        Intent a2 = n.a(NewBaseApplication.getContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a2 == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071WB", "0");
            return false;
        } else if (j.b(a2, "plugged", -1) == 0) {
            return false;
        } else {
            return true;
        }
    }

    public static int c() {
        Intent a2 = n.a(NewBaseApplication.getContext(), null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (a2 == null) {
            return 0;
        }
        return j.b(a2, "temperature", 0) / 10;
    }
}
