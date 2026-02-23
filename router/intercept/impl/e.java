package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import com.xunmeng.router.RouteRequest;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.pinduoduo.router.intercept.a {
    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        if (Router.hasRoute("ms_multitask_intercept") && ((com.xunmeng.pinduoduo.router.intercept.a) Router.build("ms_multitask_intercept").getModuleService(com.xunmeng.pinduoduo.router.intercept.a.class)).intercept(context, routeRequest)) {
            return true;
        }
        return false;
    }
}
