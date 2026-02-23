package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.node.message;

import com.xunmeng.pinduoduo.chat.datasdk.sync.MsgSyncItem;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10979a = new l();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        return InstructMessageSyncNode.p((MsgSyncItem) obj);
    }

    private l() {
    }
}
