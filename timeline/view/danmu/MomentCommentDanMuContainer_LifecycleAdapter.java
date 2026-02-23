package com.xunmeng.pinduoduo.timeline.view.danmu;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.k;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentCommentDanMuContainer_LifecycleAdapter implements android.arch.lifecycle.e {
    final MomentCommentDanMuContainer mReceiver;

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
            if (!z2 || kVar.a("onStart", 2)) {
                this.mReceiver.onStart(lifecycleOwner);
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

    MomentCommentDanMuContainer_LifecycleAdapter(MomentCommentDanMuContainer momentCommentDanMuContainer) {
        this.mReceiver = momentCommentDanMuContainer;
    }
}
