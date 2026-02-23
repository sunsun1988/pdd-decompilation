package com.xunmeng.pinduoduo.map.vegetable;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interceptor.e;
import com.xunmeng.pinduoduo.map.base.utils.a;
import com.xunmeng.pinduoduo.map.utils.b;
import com.xunmeng.router.ModuleService;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class VegetableNavigationRouteInterceptor implements e, ModuleService {
    @Override // com.xunmeng.pinduoduo.api_router.interceptor.e
    public String rewriteType(String str) {
        try {
            if ("nav_vegetable_map".equals(str)) {
                if (AbTest.instance().isFlowControl("ab_vegetable_enable_native_type_5870", true) && a.b()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073W5", "0");
                } else {
                    b.a("so not ready", 53800001);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073W7", "0");
                    return "web";
                }
            } else {
                Logger.logI("VegetableNavigationRouteInterceptor", "error type=" + str, "0");
            }
        } catch (Exception e) {
            Logger.logE("VegetableNavigationRouteInterceptor", l.s(e), "0");
        }
        return str;
    }
}
