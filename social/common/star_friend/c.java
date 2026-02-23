package com.xunmeng.pinduoduo.social.common.star_friend;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.Observer;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.social.common.event.observer.a<com.xunmeng.pinduoduo.social.common.event.b> {
    private static volatile c e;
    private com.xunmeng.pinduoduo.social.common.event.d f = new com.xunmeng.pinduoduo.social.common.event.d();

    public static c a() {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c();
                }
            }
        }
        return e;
    }

    public void b(LifecycleOwner lifecycleOwner, BaseSocialObserver baseSocialObserver) {
        boolean z;
        if (this.f.getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        baseSocialObserver.setObserverInfo(lifecycleOwner, this, z);
        this.f.observeForever(baseSocialObserver);
    }

    public void c(com.xunmeng.pinduoduo.social.common.event.b bVar) {
        if (bVar != null) {
            PLog.logI("StarFriendEventManager", "action.type=" + bVar.d(), "0");
            this.f.setValue(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.a
    public void d(Observer<com.xunmeng.pinduoduo.social.common.event.b> observer) {
        this.f.removeObserver(observer);
    }
}
