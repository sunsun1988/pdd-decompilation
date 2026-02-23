package com.xunmeng.pinduoduo.search.apm;

import com.pushsdk.a;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.d;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchApmViewModel extends ApmViewModel {
    private boolean c = false;

    private void d() {
        if (!this.c) {
            return;
        }
        long routerTimeTimeMills = getRouterTimeTimeMills();
        if (routerTimeTimeMills == -1) {
            PLog.logE(a.d, "\u0005\u00074JQ", "0");
            return;
        }
        float renderEndTimeMills = (float) (getRenderEndTimeMills() - routerTimeTimeMills);
        if (renderEndTimeMills > 1000.0f) {
            PLog.logE(a.d, "\u0005\u00074JX", "0");
            return;
        }
        HashMap hashMap = new HashMap(9);
        l.I(hashMap, "search_history_start_activity_time_v2", Float.valueOf((float) (getBeforeStartActivityTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_activity_created_time_v2", Float.valueOf((float) (getActivityCreatedTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_activity_resumed_time_v2", Float.valueOf((float) (getActivityResumedTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_fragment_attached_time_v2", Float.valueOf((float) (getFragmentAttachedTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_fragment_created_time_v2", Float.valueOf((float) (getFragmentCreatedTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_fragment_resumed_time_v2", Float.valueOf((float) (getFragmentResumedTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_init_view_start_time_v2", Float.valueOf((float) (getFragmentInitViewStartTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_init_view_end_time_v2", Float.valueOf((float) (getFragmentInitViewEndTimeMills() - routerTimeTimeMills)));
        l.I(hashMap, "search_history_page_cost_time_v2", Float.valueOf(renderEndTimeMills));
        d.a("main_search_history_v2", hashMap);
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel
    public void setRenderEndTimeMills() {
        if (getRenderEndTimeMills() != -1) {
            return;
        }
        super.setRenderEndTimeMills();
        d();
    }

    public void b(boolean z) {
        this.c = z;
    }
}
