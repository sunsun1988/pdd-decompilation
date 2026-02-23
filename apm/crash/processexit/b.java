package com.xunmeng.pinduoduo.apm.crash.processexit;

import android.app.ApplicationExitInfo;
import android.os.Build;
import android.text.TextUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static volatile b c;

    public static b a() {
        if (c == null) {
            synchronized (b.class) {
                if (c == null) {
                    c = new b();
                }
            }
        }
        return c;
    }

    private void d(ApplicationExitInfo applicationExitInfo) {
        if (Build.VERSION.SDK_INT < 34 || applicationExitInfo.getReason() != 13) {
            return;
        }
        String description = applicationExitInfo.getDescription();
        if (!TextUtils.isEmpty(description) && description.contains("Can't deliver broadcast")) {
            com.xunmeng.pinduoduo.apm.common.b.g("Papm.ExceptionExitReasonProcessor", "last process exit because broadcast deliver error!");
            com.xunmeng.pinduoduo.apm.crash.core.a.l().E(new Throwable(), "exit_crash", null);
        }
    }

    public void b(ApplicationExitInfo applicationExitInfo) {
        if (applicationExitInfo != null && com.xunmeng.pinduoduo.apm.crash.core.a.l().p().m()) {
            d(applicationExitInfo);
        }
    }

    private b() {
    }
}
