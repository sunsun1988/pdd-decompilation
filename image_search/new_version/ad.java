package com.xunmeng.pinduoduo.image_search.new_version;

import java.util.concurrent.ScheduledFuture;

/* loaded from: classes4.dex */
public final /* synthetic */ class ad implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f16513a = new ad();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((ScheduledFuture) obj).cancel(false);
    }

    private ad() {
    }
}
