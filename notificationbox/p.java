package com.xunmeng.pinduoduo.notificationbox;

import com.xunmeng.pinduoduo.notificationbox.parent.AbsBoxMsgAdapter;

/* loaded from: classes5.dex */
public final /* synthetic */ class p implements com.xunmeng.pinduoduo.chat.api.foundation.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.chat.api.foundation.c f18522a = new p();

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
    public void accept(Object obj) {
        ((AbsBoxMsgAdapter) obj).notifyDataSetChanged();
    }

    private p() {
    }
}
