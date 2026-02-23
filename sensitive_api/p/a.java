package com.xunmeng.pinduoduo.sensitive_api.p;

import android.os.PowerManager;
import android.view.View;
import com.xunmeng.pinduoduo.sensitive_api_impl.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(PowerManager.WakeLock wakeLock, String str) {
        b.b("15", "94", str);
        com.xunmeng.pinduoduo.an.a.b.b(wakeLock);
    }

    public static void b(PowerManager.WakeLock wakeLock, long j, String str) {
        b.b("15", "94", str);
        com.xunmeng.pinduoduo.an.a.b.c(wakeLock, j);
    }

    public static void c(PowerManager.WakeLock wakeLock, String str) {
        b.b("15", "88", str);
        com.xunmeng.pinduoduo.an.a.b.d(wakeLock);
    }

    public static void d(PowerManager.WakeLock wakeLock, int i, String str) {
        b.b("15", "88", str);
        com.xunmeng.pinduoduo.an.a.b.e(wakeLock, i);
    }

    public static void e(View view, boolean z, String str) {
        b.b("15", "95", str);
        view.setKeepScreenOn(z);
    }
}
