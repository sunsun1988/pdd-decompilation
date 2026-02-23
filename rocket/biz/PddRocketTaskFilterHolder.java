package com.xunmeng.pinduoduo.rocket.biz;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class PddRocketTaskFilterHolder {
    private static Class<com.xunmeng.pinduoduo.appinit.annotations.b> marketPddRocketTaskFilterImpl;

    private static void __initRouter() {
        marketPddRocketTaskFilterImpl = com.xunmeng.pinduoduo.af.a.a.class;
    }

    public static List<e> getPddRocketTaskFilter() {
        ArrayList arrayList = new ArrayList();
        if (marketPddRocketTaskFilterImpl != null) {
            arrayList.add(new e(marketPddRocketTaskFilterImpl, com.xunmeng.pinduoduo.rocket.core.a.d.a(new String[0])));
        }
        return arrayList;
    }

    public PddRocketTaskFilterHolder() {
        _initRouter();
    }

    static {
        __initRouter();
    }

    private void _initRouter() {
    }
}
