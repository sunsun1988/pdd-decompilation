package com.xunmeng.pinduoduo.app_dynamic_view.e;

import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    private static void b(String str, Map<String, String> map) {
        Logger.logE("DynamicViewReporter", str, "0");
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(1).q(38888).p(str).B(map).F());
    }

    public static void a(String str, DynamicViewEntity dynamicViewEntity, String str2, Exception exc) {
        String str3;
        if (!i.b()) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.K(hashMap, "template_error_code", String.valueOf(str));
        String str4 = "null";
        if (exc == null) {
            str3 = "null";
        } else {
            str4 = l.s(exc);
            str3 = Log.getStackTraceString(exc);
        }
        l.K(hashMap, "template_exception_msg", str4);
        l.K(hashMap, "template_exception_stack", str3);
        if (dynamicViewEntity != null) {
            str2 = str2 + "," + dynamicViewEntity.toString();
            l.K(hashMap, "template_sn", dynamicViewEntity.getTemplateSn());
            l.K(hashMap, "module_sn", dynamicViewEntity.getModuleSn());
            l.K(hashMap, "page_id", dynamicViewEntity.getPageId());
        }
        b(str2, hashMap);
    }
}
