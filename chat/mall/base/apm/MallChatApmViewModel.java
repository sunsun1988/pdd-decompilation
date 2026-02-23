package com.xunmeng.pinduoduo.chat.mall.base.apm;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class MallChatApmViewModel extends ApmViewModel {
    public void b() {
        long routerTimeTimeMills = getRouterTimeTimeMills();
        if (routerTimeTimeMills != -1) {
            float fragmentResumedTimeMills = (float) (getFragmentResumedTimeMills() - routerTimeTimeMills);
            PLog.logD(com.pushsdk.a.d, "\u0005\u00072YT\u0005\u0007%s", "0", Float.valueOf(fragmentResumedTimeMills));
            if (fragmentResumedTimeMills > 0.0f) {
                putTimeRecord("mall_chat_init_view_start_time", (float) (getFragmentInitViewStartTimeMills() - routerTimeTimeMills));
                putTimeRecord("mall_chat_init_view_end_time", (float) (getFragmentInitViewEndTimeMills() - routerTimeTimeMills));
                putTimeRecord("mall_chat_bind_view_holder_time", (float) (getBindViewHolderTimeMills() - routerTimeTimeMills));
                d.a("mall_chat", getTimeRecordMap());
            }
        }
    }

    public void c() {
        super.setBindViewHolderTimeMills();
        b();
    }
}
