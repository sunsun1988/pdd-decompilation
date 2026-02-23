package com.xunmeng.pinduoduo.operation;

import android.content.Context;
import android.os.SystemClock;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OperationInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        boolean z;
        Logger.logD("OperationInitTask", "run", "0");
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!com.xunmeng.pinduoduo.bridge.a.e() && !com.aimi.android.common.build.a.f883a && !com.xunmeng.pinduoduo.bridge.a.l() && !com.xunmeng.pinduoduo.bridge.a.k()) {
            z = false;
        } else {
            z = true;
        }
        com.xunmeng.pinduoduo.operation.a.a.b(z);
        long elapsedRealtime2 = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.popup.a.a(context);
        long elapsedRealtime3 = SystemClock.elapsedRealtime();
        b.a(context);
        long elapsedRealtime4 = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.q.b.a().m("app_task_common_cost_0", elapsedRealtime2 - elapsedRealtime);
        com.xunmeng.pinduoduo.q.b.a().m("app_task_common_cost_1", elapsedRealtime3 - elapsedRealtime2);
        com.xunmeng.pinduoduo.q.b.a().m("app_task_common_cost_2", elapsedRealtime4 - elapsedRealtime3);
    }
}
