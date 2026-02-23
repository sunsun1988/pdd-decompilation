package com.xunmeng.pinduoduo.chat.datasdk.sync.conversation;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.MessagePO;

/* loaded from: classes4.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f11018a = new d();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean equals;
        equals = TextUtils.equals(r1.getTo(), ((MessagePO) obj).getFrom());
        return equals;
    }

    private d() {
    }
}
