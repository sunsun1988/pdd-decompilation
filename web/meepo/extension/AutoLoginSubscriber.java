package com.xunmeng.pinduoduo.web.meepo.extension;

import android.webkit.WebResourceRequest;
import com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent;
import com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AutoLoginSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnDestroyEvent, ShouldOverrideUrlLoadingEvent {
    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnDestroyEvent
    public void onDestroy() {
        com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a.c(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(WebResourceRequest webResourceRequest) {
        if (com.xunmeng.pinduoduo.web.e.j) {
            return com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a.a(this.page, webResourceRequest.getUrl().toString());
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.ShouldOverrideUrlLoadingEvent
    public boolean shouldOverrideUrlLoading(String str) {
        return com.xunmeng.pinduoduo.web.parallelrequesthtml.a.a.a(this.page, str);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
