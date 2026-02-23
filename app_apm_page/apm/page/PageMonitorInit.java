package com.xunmeng.pinduoduo.app_apm_page.apm.page;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class PageMonitorInit implements com.xunmeng.pinduoduo.appinit.annotations.a {
    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        try {
            com.xunmeng.pinduoduo.a.a.a().d(a.a());
        } catch (Exception e) {
            PLog.logE("PageMonitorInit", l.s(e), "0");
        }
    }
}
