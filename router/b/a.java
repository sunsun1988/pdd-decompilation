package com.xunmeng.pinduoduo.router.b;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class a {
    public static void a(String str, String str2) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str2);
        b(63114, str, hashMap);
    }

    private static void b(int i, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(10087).p(str).B(map).F());
    }
}
