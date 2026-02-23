package com.xunmeng.pinduoduo.social.common.view;

import android.view.View;
import com.tencent.mars.xlog.PLog;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class r {
    public static void a(q qVar, View view) {
        if (com.xunmeng.pinduoduo.util.aa.b(qVar.getFastClickInterval())) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750Z", "0");
        } else {
            qVar.a(view);
        }
    }

    public static long b(q qVar) {
        return 500L;
    }
}
