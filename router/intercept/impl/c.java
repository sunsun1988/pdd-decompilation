package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.router.RouteRequest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements com.xunmeng.pinduoduo.router.intercept.a {
    public ForwardProps a(RouteRequest routeRequest) {
        return com.xunmeng.pinduoduo.router.intercept.b.a(this, routeRequest);
    }

    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        Bundle extras;
        String type;
        ForwardProps a2 = a(routeRequest);
        if (com.xunmeng.pinduoduo.router.utils.a.i() && a2 != null && (type = a2.getType()) != null) {
            a2.setType(com.xunmeng.pinduoduo.router.f.i(type));
        }
        if (com.xunmeng.pinduoduo.router.utils.a.L() && (extras = routeRequest.getExtras()) != null) {
            extras.putLong("router_start_act_time", SystemClock.elapsedRealtime());
            return false;
        }
        return false;
    }
}
