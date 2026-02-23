package com.xunmeng.pinduoduo.goods.m.a;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.goods.util.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static void a(int i, String str, String str2) {
        b(null, i, str, str2);
    }

    public static void c(int i, String str, Map<String, String> map) {
        d(null, i, str, map);
    }

    public static void f(String str, Throwable th) {
        g(null, str, th);
    }

    public static void b(Context context, int i, String str, String str2) {
        HashMap hashMap = new HashMap(2);
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "additional", str2);
        }
        d(context, i, str, hashMap);
    }

    public static void d(Context context, int i, String str, Map<String, String> map) {
        e(context, i, str, map, com.pushsdk.a.d, com.pushsdk.a.d);
    }

    public static void e(Context context, int i, String str, Map<String, String> map, String str2, String str3) {
        if (!j.an()) {
            return;
        }
        if (context == null) {
            context = NewBaseApplication.getContext();
        }
        ErrorReportParams.a p = new ErrorReportParams.a().i(context).q(30015).o(i).p(str);
        if (map != null && !map.isEmpty()) {
            p.A(map);
        }
        if (!TextUtils.isEmpty(str2)) {
            p.x(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            p.y(str3);
        }
        ITracker.PMMReport().errorReport(p.F());
    }

    public static void g(Context context, String str, Throwable th) {
        if (!NewAppConfig.debuggable()) {
            Logger.e(str, "throwDebugException(), [1]", th);
            b(context, 50000, str, (String) f.c(th).h(d.f16043a).j(com.pushsdk.a.d));
            return;
        }
        Logger.d(str, "throwDebugException(), [1]", th);
        throw new RuntimeException(th);
    }
}
