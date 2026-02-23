package com.xunmeng.pinduoduo.web.resource;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ResourceSwitchSubscriber extends com.xunmeng.pinduoduo.meepo.core.base.a implements OnLoadUrlEvent {
    private String preUrl = com.pushsdk.a.d;

    @Override // com.xunmeng.pinduoduo.meepo.core.event.OnLoadUrlEvent
    public void onLoadUrl(String str) {
        if (!TextUtils.equals(this.preUrl, str)) {
            this.page.w().a("IS_NEED_RESOURCE_SWITCH", false);
            this.preUrl = str;
        }
    }

    @Override // com.xunmeng.pinduoduo.meepo.core.base.k
    public void onInitialized() {
    }
}
