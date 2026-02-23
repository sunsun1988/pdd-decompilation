package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent;

import android.media.AudioManager;

/* loaded from: classes3.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9810a = new ad();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Integer valueOf;
        valueOf = Integer.valueOf(((AudioManager) obj).getStreamVolume(3));
        return valueOf;
    }

    private ad() {
    }
}
