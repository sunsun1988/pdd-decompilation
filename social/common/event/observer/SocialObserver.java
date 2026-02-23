package com.xunmeng.pinduoduo.social.common.event.observer;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.event.b;
import java.util.Iterator;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class SocialObserver extends BaseSocialObserver {
    public abstract void onDataSetChanged(b bVar);

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void executeNow() {
        Iterator V = l.V(this.queue);
        while (V.hasNext()) {
            b bVar = (b) V.next();
            if (bVar != null) {
                onDataSetChanged(bVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected void merge() {
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver
    protected boolean shouldMerged() {
        return false;
    }
}
