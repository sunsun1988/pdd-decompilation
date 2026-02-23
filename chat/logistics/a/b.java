package com.xunmeng.pinduoduo.chat.logistics.a;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.d;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.logistics.LogisticsChatProps;
import com.xunmeng.pinduoduo.chat.logistics.LogisticsNewChatFragment;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends e {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean g(d dVar, Message message) {
        if (!(dVar.f9893a instanceof LogisticsNewChatFragment)) {
            return false;
        }
        ((LogisticsNewChatFragment) dVar.f9893a).c((LogisticsChatProps) f.a(getValue(BaseFragment.EXTRA_KEY_PROPS), LogisticsChatProps.class));
        return true;
    }
}
