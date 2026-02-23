package com.xunmeng.pinduoduo.aop_defensor;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mars.comm.Alarm;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    private static int e(int i) {
        boolean z;
        if (Build.VERSION.SDK_INT > 30) {
            boolean z2 = true;
            if ((67108864 & i) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i & Alarm.FLAG_MUTABLE) == 0) {
                z2 = false;
            }
            if (!z && !z2) {
                return i | Alarm.FLAG_MUTABLE;
            }
            return i;
        }
        return i;
    }

    public static PendingIntent a(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getActivity(context, i, intent, e(i2));
    }

    public static PendingIntent b(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getBroadcast(context, i, intent, e(i2));
    }

    public static PendingIntent c(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getService(context, i, intent, e(i2));
    }

    public static PendingIntent d(Context context, int i, Intent intent, int i2) {
        return PendingIntent.getForegroundService(context, i, intent, e(i2));
    }
}
