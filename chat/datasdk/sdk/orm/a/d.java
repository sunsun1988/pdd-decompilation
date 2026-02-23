package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.po.ConversationPO;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.arch.foundation.a.d {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.d f10840a = new d();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
    public boolean test(Object obj) {
        boolean isEmpty;
        isEmpty = TextUtils.isEmpty(((ConversationPO) obj).getUid());
        return isEmpty;
    }

    private d() {
    }
}
