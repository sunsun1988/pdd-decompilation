package com.xunmeng.pinduoduo.pddplaycontrol.player;

import android.os.Bundle;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;

/* loaded from: classes5.dex */
final /* synthetic */ class g implements IPlayErrorListener {
    private final com.xunmeng.pdd_av_foundation.pddplayerkit.f.a b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IPlayErrorListener a(com.xunmeng.pdd_av_foundation.pddplayerkit.f.a aVar) {
        return new g(aVar);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
    public void onError(int i, Bundle bundle) {
        this.b.onErrorEvent(i, bundle);
    }

    private g(com.xunmeng.pdd_av_foundation.pddplayerkit.f.a aVar) {
        this.b = aVar;
    }
}
