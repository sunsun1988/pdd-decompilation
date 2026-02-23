package com.xunmeng.pinduoduo.minos.v2.updater;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.arch.foundation.e;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.arch.quickcall.f;
import com.xunmeng.pinduoduo.minos.v2.config.AtomicTaskConfig;
import com.xunmeng.pinduoduo.minos.v2.config.MinosConfig;
import com.xunmeng.pinduoduo.minos.v2.e;
import com.xunmeng.pinduoduo.minos.v2.recorder.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements e {
    private static volatile a d;
    private final com.xunmeng.pinduoduo.minos.v2.recorder.a e = com.xunmeng.pinduoduo.minos.v2.recorder.a.a();
    private final MinosConfig f = MinosConfig.get();
    public final b b = b.b();

    public static a c() {
        if (d == null) {
            synchronized (a.class) {
                if (d == null) {
                    d = new a();
                }
            }
        }
        return d;
    }

    @Override // com.xunmeng.pinduoduo.minos.v2.e
    public void a(boolean z) {
        if (!z && (System.currentTimeMillis() - this.b.e() < this.f.getUpdateDeviceScoreIntervalMS() || !com.xunmeng.pinduoduo.minos.v2.b.a().b().a())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007415\u0005\u0007%s", "0", Long.valueOf(this.b.e()));
            return;
        }
        Map<String, Float> g = this.e.g();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator V = l.V(this.f.getAtomicTasks());
        while (V.hasNext()) {
            AtomicTaskConfig atomicTaskConfig = (AtomicTaskConfig) V.next();
            if (atomicTaskConfig != null) {
                Float f = (Float) l.h(g, atomicTaskConfig.getTaskId());
                if (f != null) {
                    arrayList.add(new TaskResult(atomicTaskConfig.getTaskId(), p.d(f)));
                } else {
                    arrayList2.add(atomicTaskConfig.getTaskId());
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000741A\u0005\u0007%s\u0005\u0007%s", "0", arrayList, arrayList2);
        e.a a2 = c.c().g().d().a("tasks_with_result", arrayList).a("tasks_without_result", arrayList2);
        QuickCall.n(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/one-gateway-client/zone/v1/device_score/mapping").p(com.xunmeng.pinduoduo.aj.c.e(true)).E(false).u(a2.c()).L().w(new QuickCall.b<ScoreResponse>() { // from class: com.xunmeng.pinduoduo.minos.v2.updater.a.1
            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onFailure(IOException iOException) {
                Logger.e("Minos.ScoreUpdater", "onFailure", iOException);
            }

            @Override // com.xunmeng.pinduoduo.arch.quickcall.QuickCall.b
            public void onResponse(f<ScoreResponse> fVar) {
                ScoreResponse h;
                if (fVar == null || !fVar.c() || (h = fVar.h()) == null) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u0007413\u0005\u0007%s", "0", h);
                HashMap hashMap = new HashMap();
                Iterator V2 = l.V(h.getTasksScore());
                while (V2.hasNext()) {
                    TaskScore taskScore = (TaskScore) V2.next();
                    int finalScore = taskScore.getFinalScore();
                    if (com.xunmeng.pinduoduo.minos.v2.f.b.a(finalScore)) {
                        l.I(hashMap, taskScore.getTaskId(), Integer.valueOf(finalScore));
                    }
                }
                a.this.b.c(hashMap);
                a.this.b.d();
            }
        });
    }

    private a() {
    }
}
