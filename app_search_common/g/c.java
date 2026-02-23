package com.xunmeng.pinduoduo.app_search_common.g;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void a(int i, String str) {
        b(i, str, null);
    }

    public static void b(int i, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(30033).p(str).B(map).F());
    }
}
