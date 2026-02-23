package com.xunmeng.pinduoduo.timeline.videoalbum.c;

import com.xunmeng.algorithm.detect_source.IPhotoTagEngine;
import com.xunmeng.effect.aipin_wrapper.core.AipinAiMode;

/* loaded from: classes6.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.a {
    static final com.xunmeng.pinduoduo.arch.foundation.a.a b = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
    public void a(Object obj) {
        ((IPhotoTagEngine) obj).setRunnningMode(AipinAiMode.REALTIME);
    }

    private f() {
    }
}
