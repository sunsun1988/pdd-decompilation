package com.xunmeng.pinduoduo.web.m.a;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.meepo.core.message.c;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.web_util.q;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static final boolean c = AbTest.instance().isFlowControl("ab_enable_change_parallel_request_header_6550", com.xunmeng.pinduoduo.operation.a.a.f18618a);

    public static void a(String str, int i, ForwardProps forwardProps, Object obj) {
        c cVar;
        Throwable th;
        Exception e;
        c cVar2;
        try {
            if (c) {
                c cVar3 = new c();
                try {
                    Activity activity = obj instanceof Activity ? (Activity) obj : null;
                    cVar3.d = q.f(NewBaseApplication.getContext(), activity);
                    cVar3.e = q.e(NewBaseApplication.getContext(), activity);
                    if (!TextUtils.isEmpty(forwardProps.getProps())) {
                        cVar3.f = com.xunmeng.pinduoduo.web.j.q.a(new JSONObject(forwardProps.getProps()));
                    }
                    cVar2 = cVar3;
                } catch (Exception e2) {
                    e = e2;
                    cVar = cVar3;
                    try {
                        Logger.e("Uno.WebProcessParallelRequestAdapter", "startParallelRequest: exception, ", e);
                        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().c(str, i, forwardProps, obj, cVar);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().c(str, i, forwardProps, obj, cVar);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    cVar = cVar3;
                    com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().c(str, i, forwardProps, obj, cVar);
                    throw th;
                }
            } else {
                cVar2 = null;
            }
            com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a().c(str, i, forwardProps, obj, cVar2);
        } catch (Exception e3) {
            cVar = null;
            e = e3;
        } catch (Throwable th4) {
            cVar = null;
            th = th4;
        }
    }

    public static boolean b() {
        return c;
    }
}
