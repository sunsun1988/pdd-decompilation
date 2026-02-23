package com.xunmeng.pinduoduo.web.error_reload;

import android.graphics.Bitmap;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent;
import com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent;
import com.xunmeng.pinduoduo.web.j.n;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class UnoErrorReloadSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnPageFinishedEvent, OnPageStartedEvent {
    private boolean isErrorReloadPage() {
        if (this.page == null) {
            return false;
        }
        return this.page.w().k("IS_MAIN_FRAME_ERROR_RELOAD", false);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageFinishedEvent
    public void onPageFinished(String str) {
        if (!isErrorReloadPage()) {
            return;
        }
        n.b(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnPageStartedEvent
    public void onPageStarted(String str, Bitmap bitmap) {
        if (!isErrorReloadPage()) {
            return;
        }
        n.a(this.page);
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
