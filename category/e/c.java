package com.xunmeng.pinduoduo.category.e;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void b(int i, String str, Map<String, String> map, Map<String, Long> map2) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30006")).p(str).B(map).C(map2).i(NewBaseApplication.getContext()).F());
    }

    public static void a(int i, String str, String str2) {
        if (e.b()) {
            b(i, str, null, null);
            return;
        }
        HashMap hashMap = new HashMap(2);
        com.xunmeng.core.track.api.b b = ITracker.error().e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30006")).d(i).c(NewBaseApplication.getContext()).g(hashMap).f(str).b(true);
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "msg_details", str2);
            b.g(hashMap);
        }
        b.l();
    }

    public static void c(String str, String str2) {
        if (e.b()) {
            com.xunmeng.pinduoduo.home.base.util.b.b(str, str2);
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "event", str);
        if (!TextUtils.isEmpty(str2)) {
            l.I(hashMap, "msg_details", str2);
        }
        ITracker.cmtKV().G(10605L, hashMap, null);
    }
}
