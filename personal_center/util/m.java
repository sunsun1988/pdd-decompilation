package com.xunmeng.pinduoduo.personal_center.util;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class m {
    public static void a(int i, String str, HashMap<String, String> hashMap) {
        if (hashMap == null) {
            hashMap = new HashMap<>();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "pdduid", com.aimi.android.common.auth.b.g());
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(30027).o(i).p(str).B(hashMap).F());
    }
}
