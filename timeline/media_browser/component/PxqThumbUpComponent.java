package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.os.Bundle;
import com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqThumbUpComponent extends ThumbUpComponent {
    private final TimelineInternalService timelineInternalService = new TimelineInternalServiceImpl();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$toSendQuoteQuest$2$PxqThumbUpComponent(boolean z, Bundle bundle) {
        long j = bundle.getLong("moment_timestamp");
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().f).h(cn.f23584a).h(co.f23585a).j(null);
        if (str != null && j > 0) {
            if (z) {
                this.timelineInternalService.requestTriggerAddQuote(this.mContext, j, getProps().c, str, cp.f23586a);
            } else {
                this.timelineInternalService.requestTriggerDeleteQuote(this.mContext, j, getProps().c, str, cq.f23587a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent
    public void toSendQuoteQuest(final boolean z) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(cj.f23581a).h(ck.f23582a).h(cl.f23583a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.cm
            private final PxqThumbUpComponent b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$toSendQuoteQuest$2$PxqThumbUpComponent(this.c, (Bundle) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
            }
        });
        if (z) {
            com.xunmeng.pinduoduo.timeline.b.aw.k(getProps().c);
        } else {
            com.xunmeng.pinduoduo.timeline.b.aw.h(getProps().c);
        }
    }
}
