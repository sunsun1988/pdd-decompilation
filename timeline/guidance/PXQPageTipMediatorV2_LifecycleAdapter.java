package com.xunmeng.pinduoduo.timeline.guidance;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PXQPageTipMediatorV2_LifecycleAdapter implements android.arch.lifecycle.e {
    final PXQPageTipMediatorV2 mReceiver;

    @Override // android.arch.lifecycle.e
    public void callMethods(LifecycleOwner lifecycleOwner, Lifecycle.Event event, boolean z, android.arch.lifecycle.k kVar) {
        boolean z2;
        if (kVar != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            return;
        }
        if (event == Lifecycle.Event.ON_CREATE) {
            if (!z2 || kVar.a("onCreate", 2)) {
                this.mReceiver.onCreate(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_START) {
            if (!z2 || kVar.a("onStart", 2)) {
                this.mReceiver.onStart(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_RESUME) {
            if (!z2 || kVar.a("onResume", 2)) {
                this.mReceiver.onResume(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            if (!z2 || kVar.a("onPause", 2)) {
                this.mReceiver.onPause(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_STOP) {
            if (!z2 || kVar.a("onStop", 2)) {
                this.mReceiver.onStop(lifecycleOwner);
            }
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            if (!z2 || kVar.a("onDestroy", 2)) {
                this.mReceiver.onDestroy(lifecycleOwner);
            }
        }
    }

    PXQPageTipMediatorV2_LifecycleAdapter(PXQPageTipMediatorV2 pXQPageTipMediatorV2) {
        this.mReceiver = pXQPageTipMediatorV2;
    }
}
