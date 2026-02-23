package com.xunmeng.pinduoduo.timeline.video_player;

import android.os.Bundle;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayDataListener;

/* loaded from: classes6.dex */
public final /* synthetic */ class d implements IPlayDataListener {

    /* renamed from: a  reason: collision with root package name */
    static final IPlayDataListener f24923a = new d();

    private d() {
    }

    @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayDataListener
    public void onPlayerData(int i, byte[] bArr, Bundle bundle) {
        SocialVideoPlayerView.F(i, bArr, bundle);
    }
}
