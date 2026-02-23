package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.os.Bundle;

/* loaded from: classes6.dex */
public final /* synthetic */ class k implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f23599a = new k();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Long valueOf;
        valueOf = Long.valueOf(((Bundle) obj).getLong("moment_timestamp", 0L));
        return valueOf;
    }

    private k() {
    }
}
