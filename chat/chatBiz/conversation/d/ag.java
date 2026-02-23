package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.push.model.PushConversation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ag extends a<PushConversation> {
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.a
    public void b(BaseFragment baseFragment) {
        int a2;
        if (this.t != 0 && (a2 = com.xunmeng.pinduoduo.chat.foundation.utils.r.a(((PushConversation) this.t).getMsgGroup())) > 0) {
            NewEventTrackerUtils.with(baseFragment).pageElSn(a2).append("unread_count", ((PushConversation) this.t).getAllUnreadCount()).impr().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.a
    public void c(BaseFragment baseFragment) {
        NewEventTrackerUtils.with(baseFragment).pageElSn(4715042).append("type", ((PushConversation) this.t).getMsgGroup()).append("unread_count", ((PushConversation) this.t).getAllUnreadCount()).impr().track();
    }

    public ag(PushConversation pushConversation) {
        super(pushConversation);
    }
}
