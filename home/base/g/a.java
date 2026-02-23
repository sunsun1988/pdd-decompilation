package com.xunmeng.pinduoduo.home.base.g;

import android.text.TextUtils;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(int i, String str, String str2) {
        HashMap hashMap;
        if (!TextUtils.isEmpty(str2)) {
            hashMap = new HashMap();
            l.I(hashMap, "msg_details", str2);
        } else {
            hashMap = null;
        }
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(111191).p(str).B(hashMap).o(i).F());
    }
}
