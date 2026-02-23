package com.xunmeng.pinduoduo.social.common.event;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.Observer;
import com.xunmeng.pinduoduo.social.common.event.observer.BaseSocialObserver;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.social.common.event.observer.a<b> {
    private d e = new d();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final c f21821a = new c();
    }

    public void b(LifecycleOwner lifecycleOwner, BaseSocialObserver baseSocialObserver) {
        boolean z;
        if (this.e.getValue() != null) {
            z = true;
        } else {
            z = false;
        }
        baseSocialObserver.setObserverInfo(lifecycleOwner, this, z);
        this.e.observeForever(baseSocialObserver);
    }

    public void c(b bVar) {
        if (bVar != null) {
            this.e.setValue(bVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.event.observer.a
    public void d(Observer<b> observer) {
        this.e.removeObserver(observer);
    }

    public static c a() {
        return a.f21821a;
    }
}
