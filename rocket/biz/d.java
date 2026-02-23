package com.xunmeng.pinduoduo.rocket.biz;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appinit.annotations.PddRocketTaskInfo;
import com.xunmeng.pinduoduo.rocket.PddRocketTask;
import com.xunmeng.pinduoduo.rocket.g;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d implements g {
    private final List<e> b;

    private PddRocketTaskInfo c(PddRocketTask pddRocketTask) {
        return new PddRocketTaskInfo(pddRocketTask.j(), new HashSet(pddRocketTask.k()), pddRocketTask.l(), new ArrayList(pddRocketTask.m()), pddRocketTask.o(), pddRocketTask.n());
    }

    @Override // com.xunmeng.pinduoduo.rocket.g
    public boolean a(PddRocketTask pddRocketTask) {
        List<e> list = this.b;
        if (list != null && !list.isEmpty()) {
            PddRocketTaskInfo c = c(pddRocketTask);
            for (e eVar : this.b) {
                if (eVar.a(c)) {
                    Logger.logI("PddRocket.Interceptor", "任务(" + c.getName() + ")被拦截器(" + eVar.b().getSimpleName() + ")丢弃", "0");
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public d() {
        List<e> pddRocketTaskFilter = PddRocketTaskFilterHolder.getPddRocketTaskFilter();
        this.b = pddRocketTaskFilter;
        for (e eVar : pddRocketTaskFilter) {
            Logger.logI("PddRocket.Interceptor", "注册任务拦截器: " + eVar.b().getSimpleName() + ", scope: " + eVar.c(), "0");
        }
    }
}
