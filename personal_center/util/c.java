package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.entity.IntroInfo;
import com.xunmeng.router.Router;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c<T> implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final T f19205a;
    private final int b;

    @Override // java.lang.Runnable
    public void run() {
        List<IconConfig> list;
        T t = this.f19205a;
        if (t instanceof com.xunmeng.pinduoduo.personal_center.entity.f) {
            l.n((com.xunmeng.pinduoduo.personal_center.entity.f) t);
            if (e.g() && (list = ((com.xunmeng.pinduoduo.personal_center.entity.f) this.f19205a).f) != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    IconConfig iconConfig = (IconConfig) V.next();
                    if (iconConfig != null && com.xunmeng.pinduoduo.aop_defensor.l.R("ime_shurufa", iconConfig.getName())) {
                        ((Runnable) Router.build("IMERouterService").getModuleService(Runnable.class)).run();
                    }
                }
                return;
            }
            return;
        }
        int i = this.b;
        if (i == 4) {
            l.k((com.xunmeng.pinduoduo.personal_center.entity.g) t);
        } else if (i == 1) {
            l.o((IntroInfo) t, a.d());
        } else if (i == 3) {
            l.u(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) t));
        } else if (i == 5) {
            l.l((com.xunmeng.pinduoduo.personal_center.entity.j) t);
        }
    }

    public c(T t, int i) {
        this.f19205a = t;
        this.b = i;
    }
}
