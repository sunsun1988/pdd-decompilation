package com.xunmeng.pinduoduo.social.common.event.observer;

import com.xunmeng.pinduoduo.social.common.event.b;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class SocialOneForAllObserver extends BaseSocialObserver {
    public abstract void onDataSetChanged(List<b> list);

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void executeNow() {
        onDataSetChanged(this.queue);
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void merge() {
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected boolean shouldMerged() {
        return true;
    }
}
