package com.xunmeng.pinduoduo.classification.j;

import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    public static void b(int i, String str) {
        c(i, str, null);
    }

    public static void a(String str) {
        Logger.logE("Classification.ErrorReport", str, "0");
    }

    public static void c(int i, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(30008).p(str).B(map).F());
    }
}
