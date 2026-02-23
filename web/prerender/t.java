package com.xunmeng.pinduoduo.web.prerender;

import android.os.Bundle;
import android.os.SystemClock;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t {
    private static volatile t c;

    public boolean b(Object obj, RouteRequest routeRequest) {
        Bundle extras;
        Serializable serializable;
        if (routeRequest == null || routeRequest.getExtras() == null || (extras = routeRequest.getExtras()) == null || !extras.containsKey(BaseFragment.EXTRA_KEY_PROPS) || (serializable = extras.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) == null) {
            return false;
        }
        ForwardProps forwardProps = null;
        if (serializable instanceof ForwardProps) {
            forwardProps = (ForwardProps) serializable;
        }
        if (forwardProps == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000761F", "0");
            return false;
        }
        String A = PreRenderUtil.A(extras);
        String h = com.xunmeng.pinduoduo.aop_defensor.h.h("webview_%s_%s", A, Long.valueOf(SystemClock.elapsedRealtime()));
        routeRequest.getExtras().putString("WEBVIEW_PAGE_ID", h);
        d(routeRequest, forwardProps, h);
        if (l.g().b(A, forwardProps, true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000762e", "0");
            l.g().q();
            l.g().s(h);
        }
        return false;
    }

    public static synchronized t a() {
        t tVar;
        synchronized (t.class) {
            if (c == null) {
                synchronized (t.class) {
                    if (c == null) {
                        c = new t();
                    }
                }
            }
            tVar = c;
        }
        return tVar;
    }

    private void d(RouteRequest routeRequest, ForwardProps forwardProps, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("WEBVIEW_PAGE_ID", str);
        com.xunmeng.pinduoduo.web.modules.api_pre_request.e.c().e(forwardProps, routeRequest, bundle);
    }
}
