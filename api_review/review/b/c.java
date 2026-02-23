package com.xunmeng.pinduoduo.api_review.review.b;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_review.review.constant.ServicePmmEvent;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    private static void b(int i, String str, Map<String, String> map) {
        ErrorReportParams.a p = new ErrorReportParams.a().i(NewBaseApplication.getContext()).q(30814).o(i).p(str);
        if (map != null && !map.isEmpty()) {
            p.A(map);
        }
        ITracker.PMMReport().errorReport(p.F());
    }

    public static void a(ServicePmmEvent servicePmmEvent, String str) {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str)) {
            hashMap = new HashMap(2);
            l.I(hashMap, "additional", str);
        } else {
            hashMap = null;
        }
        b(servicePmmEvent.eventCode, servicePmmEvent.eventMsg, hashMap);
    }
}
