package com.xunmeng.pinduoduo.pddplaycontrol.player;

import android.os.Bundle;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;

/* loaded from: classes5.dex */
final /* synthetic */ class e implements IPlayEventListener {
    private final com.xunmeng.pdd_av_foundation.pddplayerkit.f.e b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static IPlayEventListener a(com.xunmeng.pdd_av_foundation.pddplayerkit.f.e eVar) {
        return new e(eVar);
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
    public void onPlayerEvent(int i, Bundle bundle) {
        this.b.onPlayerEvent(i, bundle);
    }

    private e(com.xunmeng.pdd_av_foundation.pddplayerkit.f.e eVar) {
        this.b = eVar;
    }
}
