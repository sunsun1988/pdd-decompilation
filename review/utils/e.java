package com.xunmeng.pinduoduo.review.utils;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.review.constants.ReviewPmmError;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    public static void b(ReviewPmmError reviewPmmError, Map<String, String> map) {
        c(reviewPmmError.errorCode, reviewPmmError.errorMsg, map);
    }

    public static void a(ReviewPmmError reviewPmmError, String str) {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str)) {
            hashMap = new HashMap(2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "additional", str);
        } else {
            hashMap = null;
        }
        c(reviewPmmError.errorCode, reviewPmmError.errorMsg, hashMap);
    }

    private static void c(int i, String str, Map<String, String> map) {
        if (!com.xunmeng.pinduoduo.review.c.a.k()) {
            return;
        }
        ErrorReportParams.a p = new ErrorReportParams.a().i(NewBaseApplication.getContext()).q(30814).o(i).p(str);
        if (map != null && !map.isEmpty()) {
            p.A(map);
        }
        ITracker.PMMReport().errorReport(p.F());
    }
}
