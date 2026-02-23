package com.xunmeng.pinduoduo.app_base_ui.widget.nest_recycler;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(String str, Map<String, String> map, Exception exc) {
        if (AbTest.instance().isFlowControl("ab_enable_report_tracker_5310", false) || NewAppConfig.debuggable()) {
            if (map == null) {
                map = new HashMap<>();
            }
            for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
                l.I(map, "ParentProductListView:", stackTraceElement.toString());
            }
            ITracker.error().e(30003).d(200910).f(str).g(map).l();
        }
        if (AbTest.instance().isFlowControl("ab_enable_tracker_rhino_610", false) || NewAppConfig.debuggable()) {
            if (exc != null) {
                Logger.logE("ParentProductListView", l.s(exc), "0");
            }
            com.xunmeng.pinduoduo.apm.crash.core.a.l().v(exc);
        }
    }
}
