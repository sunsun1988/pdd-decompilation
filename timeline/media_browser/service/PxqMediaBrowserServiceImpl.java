package com.xunmeng.pinduoduo.timeline.media_browser.service;

import com.xunmeng.pinduoduo.social.common.media_browser.service.PxqMediaBrowserService;
import com.xunmeng.pinduoduo.timeline.service.di;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqMediaBrowserServiceImpl implements PxqMediaBrowserService {
    @Override // com.xunmeng.pinduoduo.social.common.media_browser.service.PxqMediaBrowserService
    public void updateMomentsPhotoBrowseDoubleUpGuide() {
        di.y(true);
    }

    @Override // com.xunmeng.pinduoduo.social.common.media_browser.service.PxqMediaBrowserService
    public boolean isMomentsPhotoBrowseDoubleUpGuide() {
        return di.x();
    }
}
