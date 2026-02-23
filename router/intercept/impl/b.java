package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements com.xunmeng.pinduoduo.router.intercept.a {
    @Override // com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        Bundle extras = routeRequest.getExtras();
        if (extras != null && extras.containsKey("pass_through_type") && extras.getInt("pass_through_type", 0) == 1) {
            if (context instanceof com.aimi.android.common.interfaces.c) {
                com.aimi.android.common.interfaces.c cVar = (com.aimi.android.common.interfaces.c) context;
                extras.putSerializable("_ex_", (Serializable) cVar.getExPassThroughContext());
                extras.putSerializable("_x_", (Serializable) cVar.getPassThroughContext());
            }
            if (context instanceof com.xunmeng.pinduoduo.base.activity.b) {
                com.xunmeng.pinduoduo.base.activity.b bVar = (com.xunmeng.pinduoduo.base.activity.b) context;
                extras.putSerializable("_p_", (Serializable) bVar.getPageSource(false, bVar.getPageSourceIndex()));
            }
        }
        if ((context instanceof com.xunmeng.pinduoduo.base.activity.b) && (context instanceof com.xunmeng.pinduoduo.base.activity.a) && extras != null) {
            String sourceApplication = ((com.xunmeng.pinduoduo.base.activity.b) context).getSourceApplication();
            if (!TextUtils.isEmpty(sourceApplication) && extras.getBoolean("from_splash", false)) {
                extras.putString("source_application", sourceApplication);
            }
        }
        return false;
    }
}
