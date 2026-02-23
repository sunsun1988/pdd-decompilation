package com.xunmeng.pinduoduo.arch.config.e;

import android.app.PddActivityThread;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                PddActivityThread.currentApplication().registerReceiver(broadcastReceiver, intentFilter, 4);
            } else {
                PddActivityThread.currentApplication().registerReceiver(broadcastReceiver, intentFilter);
            }
        } catch (Exception e) {
            Logger.e("PinRC.BroadcastUtils", "registerBroadcast exception: ", e);
        }
    }

    public static void b(Intent intent) {
        try {
            com.xunmeng.pinduoduo.sa.aop.a.a(PddActivityThread.currentApplication(), intent, "com.xunmeng.pinduoduo.arch.config.util.a_0#a");
        } catch (Exception e) {
            Logger.e("PinRC.BroadcastUtils", "send broadcast exception: ", e);
        }
    }
}
