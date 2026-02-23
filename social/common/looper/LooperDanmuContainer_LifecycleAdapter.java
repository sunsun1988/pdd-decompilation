package com.xunmeng.pinduoduo.social.common.looper;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.k;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class LooperDanmuContainer_LifecycleAdapter implements android.arch.lifecycle.e {
    final LooperDanmuContainer mReceiver;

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
        if (event == Lifecycle.Event.ON_RESUME) {
            if (!z2 || kVar.a("onResume", 2)) {
                this.mReceiver.onResume(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            if (!z2 || kVar.a("onPause", 2)) {
                this.mReceiver.onPause(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            if (!z2 || kVar.a("onDestroy", 2)) {
                this.mReceiver.onDestroy(lifecycleOwner);
            }
        }
    }

    LooperDanmuContainer_LifecycleAdapter(LooperDanmuContainer looperDanmuContainer) {
        this.mReceiver = looperDanmuContainer;
    }
}
