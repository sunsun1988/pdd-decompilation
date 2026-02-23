package com.xunmeng.pinduoduo.chat.newChat.apm;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_apm_page.apm.a;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MomentsChatApmViewModel extends ApmViewModel {
    private String f = "moments_chat";
    private long g = 0;
    private long h = 0;

    public void b() {
        this.h = a.a();
    }

    public void c() {
        this.g = a.a();
    }

    public void d() {
        long routerTimeTimeMills = getRouterTimeTimeMills();
        if (routerTimeTimeMills != -1) {
            float fragmentResumedTimeMills = (float) (getFragmentResumedTimeMills() - routerTimeTimeMills);
            PLog.logD(com.pushsdk.a.d, "\u0005\u000730v\u0005\u0007%s", "0", Float.valueOf(fragmentResumedTimeMills));
            if (fragmentResumedTimeMills > 0.0f) {
                long j = this.h;
                if (j > 0) {
                    putTimeRecord("load_data", (float) (j - routerTimeTimeMills));
                }
                long j2 = this.g;
                if (j2 > 0) {
                    putTimeRecord("render_data_end", (float) (j2 - routerTimeTimeMills));
                }
                PLog.logD(com.pushsdk.a.d, "\u0005\u000730V\u0005\u0007%s", "0", getTimeRecordMap());
                d.a(this.f, getTimeRecordMap());
            }
        }
    }

    public void e(String str) {
        this.f = str;
    }
}
