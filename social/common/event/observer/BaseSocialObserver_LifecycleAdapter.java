package com.xunmeng.pinduoduo.social.common.event.observer;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.e;
import android.arch.lifecycle.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BaseSocialObserver_LifecycleAdapter implements e {
    final BaseSocialObserver mReceiver;

    @Override // android.arch.lifecycle.e
    public void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z, k kVar) {
        boolean z2;
        if (kVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            if (!z2 || kVar.a("executeOnStart", 1)) {
                this.mReceiver.executeOnStart();
            }
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            if (!z2 || kVar.a("unregisterObserver", 1)) {
                this.mReceiver.unregisterObserver();
            }
        }
    }

    BaseSocialObserver_LifecycleAdapter(BaseSocialObserver baseSocialObserver) {
        this.mReceiver = baseSocialObserver;
    }
}
