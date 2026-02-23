package com.xunmeng.pinduoduo.router.intercept;

import android.os.Bundle;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;

/* loaded from: classes5.dex */
public abstract /* synthetic */ class b {
    public static ForwardProps a(a aVar, RouteRequest routeRequest) {
        Bundle extras = routeRequest.getExtras();
        if (extras != null) {
            Serializable serializable = extras.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (serializable instanceof ForwardProps) {
                return (ForwardProps) serializable;
            }
            return null;
        }
        return null;
    }
}
