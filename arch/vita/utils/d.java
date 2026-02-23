package com.xunmeng.pinduoduo.arch.vita.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static void a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(broadcastReceiver, intentFilter, 4);
            } else {
                context.registerReceiver(broadcastReceiver, intentFilter);
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th);
        }
    }

    public static void b(Context context, Intent intent) {
        try {
            com.xunmeng.pinduoduo.sa.aop.a.a(context, intent, "com.xunmeng.pinduoduo.arch.vita.utils.a_0#a");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.arch.vita.b.a.e().a(th);
        }
    }
}
