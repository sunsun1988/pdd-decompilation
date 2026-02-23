package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import com.xunmeng.router.RouteRequest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class q implements com.xunmeng.pinduoduo.router.intercept.a {
    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        return com.android.uno_api.e.a().b().unoWebIntercept(context, routeRequest);
    }
}
