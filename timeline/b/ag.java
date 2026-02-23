package com.xunmeng.pinduoduo.timeline.b;

import android.os.Build;
import android.os.Vibrator;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ag {
    private static Vibrator b;

    public static void a(long j) {
        if (b == null) {
            c();
        }
        Vibrator vibrator = b;
        if (vibrator == null || !vibrator.hasVibrator()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            com.xunmeng.pinduoduo.sensitive_api.o.a.e(b, com.xunmeng.pinduoduo.sensitive_api.o.a.g(j, -1, "com.xunmeng.pinduoduo.timeline.b.d_0"), "com.xunmeng.pinduoduo.timeline.b.d_0");
        } else {
            com.xunmeng.pinduoduo.sensitive_api.o.a.a(b, j, "com.xunmeng.pinduoduo.timeline.b.d_0");
        }
    }

    private static void c() {
        b = (Vibrator) com.xunmeng.pinduoduo.aop_defensor.l.P(NewBaseApplication.getContext(), "vibrator");
    }
}
