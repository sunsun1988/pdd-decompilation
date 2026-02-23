package com.xunmeng.pinduoduo.web;

import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.web.parallelrequesthtml.ParallelRequestHtmlUtil;
import com.xunmeng.pinduoduo.web.prerender.PreRenderUtil;
import com.xunmeng.router.RouteRequest;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ab {
    private static List<com.xunmeng.pinduoduo.web.base.a> c;

    static {
        ArrayList arrayList = new ArrayList();
        c = arrayList;
        arrayList.add(com.xunmeng.pinduoduo.web.i.a.d);
        c.add(com.xunmeng.pinduoduo.web.j.e.e());
    }

    public static void b(Object obj, RouteRequest routeRequest) {
        if (routeRequest != null && routeRequest.getExtras() != null) {
            d(routeRequest);
            Bundle extras = routeRequest.getExtras();
            if (extras != null && extras.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
                Serializable serializable = extras.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
                String A = PreRenderUtil.A(extras);
                if (serializable != null && (serializable instanceof ForwardProps)) {
                    ForwardProps forwardProps = (ForwardProps) serializable;
                    e(forwardProps);
                    String url = forwardProps.getUrl();
                    if (!TextUtils.isEmpty(url)) {
                        f(url);
                        ParallelRequestHtmlUtil.processParallelRequest(url, forwardProps, A, obj);
                    }
                }
            }
        }
    }

    private static void d(RouteRequest routeRequest) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.web.base.a) V.next()).a(routeRequest);
        }
    }

    private static void e(ForwardProps forwardProps) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.web.base.a) V.next()).b(forwardProps);
        }
    }

    private static void f(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(c);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.web.base.a) V.next()).c(str);
        }
    }

    public static void a() {
    }
}
