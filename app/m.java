package com.xunmeng.pinduoduo.app;

import android.app.Application;
import com.tencent.mars.xlog.PLog;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class m {
    public static Runnable a(final Application application) {
        return new Runnable() { // from class: com.xunmeng.pinduoduo.app.m.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Class.forName("com.xunmeng.pinduoduo.ui.activity.MainFrameActivity");
                    Class.forName("com.xunmeng.pinduoduo.ut.util.UTConsts$ACTION");
                    Class.forName("com.xunmeng.pinduoduo.ui.activity.HomeActivity");
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00071XL", "0");
                } catch (ClassNotFoundException unused) {
                }
                com.xunmeng.pinduoduo.basekit.f.a.a();
                com.xunmeng.pinduoduo.ut.a.b();
                com.xunmeng.pinduoduo.ut.util.b.d(application);
                com.aimi.android.common.stat.c.d();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00071XM", "0");
            }
        };
    }
}
