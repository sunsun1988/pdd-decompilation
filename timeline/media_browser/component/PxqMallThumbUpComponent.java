package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqMallThumbUpComponent extends ThumbUpComponent {
    private final TimelineInternalService timelineInternalService = new TimelineInternalServiceImpl();

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$toSendQuoteQuest$2$PxqMallThumbUpComponent(boolean z, Bundle bundle) {
        long j = bundle.getLong("moment_timestamp");
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().f).h(ba.f23554a).h(bb.f23555a).j(null);
        if (str != null && j > 0) {
            if (z) {
                this.timelineInternalService.requestTriggerAddQuote(this.mContext, j, getProps().c, str, bc.f23556a);
            } else {
                this.timelineInternalService.requestTriggerDeleteQuote(this.mContext, j, getProps().c, str, bd.f23557a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent
    public void toSendQuoteQuest(final boolean z) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(aw.f23550a).h(ax.f23551a).h(ay.f23552a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, z) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.az
            private final PxqMallThumbUpComponent b;
            private final boolean c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$toSendQuoteQuest$2$PxqMallThumbUpComponent(this.c, (Bundle) obj);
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

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent
    protected int getLayoutId() {
        return R.layout.pdd_res_0x7f0c05d5;
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.ThumbUpComponent, com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, aVar);
    }
}
