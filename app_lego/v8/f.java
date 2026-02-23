package com.xunmeng.pinduoduo.app_lego.v8;

import com.xunmeng.pinduoduo.lego.service.ILegoPageService;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static final Map<com.xunmeng.pinduoduo.lego.service.e, Map<String, Object>> g = new HashMap();
    private static final Map<com.xunmeng.pinduoduo.lego.service.e, ILegoPageService.a> h = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(com.xunmeng.pinduoduo.lego.service.e eVar, ILegoPageService.a aVar) {
        if (eVar != null && aVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(h, eVar, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ILegoPageService.a d(com.xunmeng.pinduoduo.lego.service.e eVar) {
        return (ILegoPageService.a) com.xunmeng.pinduoduo.aop_defensor.l.h(h, eVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(com.xunmeng.pinduoduo.lego.service.e eVar) {
        if (eVar != null) {
            h.remove(eVar);
        }
    }

    public static ILegoPageService.a c(LegoV8ContainerFragment legoV8ContainerFragment) {
        return d(legoV8ContainerFragment);
    }

    public static void a(LegoV8ContainerFragment legoV8ContainerFragment, ILegoPageService.a aVar) {
        b(legoV8ContainerFragment, aVar);
    }

    public static void e(LegoV8ContainerFragment legoV8ContainerFragment) {
        f(legoV8ContainerFragment);
    }
}
