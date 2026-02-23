package com.xunmeng.pinduoduo.chat.chatBiz.conversation.d;

import android.text.TextUtils;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class af extends a<MConversation> {
    private MConversation d;

    @Override // com.xunmeng.pinduoduo.chat.chatBiz.conversation.d.a
    public void b(BaseFragment baseFragment) {
        int i;
        if (this.t == 0) {
            return;
        }
        boolean equals = TextUtils.equals(((MConversation) this.t).getMallId(com.aimi.android.common.auth.b.g()), MConversation.getOfficialMallId());
        if (equals) {
            i = 742101;
        } else {
            i = 318803;
        }
        NewEventTrackerUtils.with(baseFragment).pageElSn(i).append("mall_id", this.d.getMallId(com.aimi.android.common.auth.b.g())).append("shop_unread", this.d.getAllUnreadCount()).append("unread_count", this.d.getAllUnreadCount()).impr().track();
        if (!equals && AbTest.instance().isFlowControl("app_chat_enable_mall_conversation_mention_text_track_6670", true)) {
            Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(this.d.getExt(), "conversation_mention_text");
            if ((h instanceof String) && !TextUtils.isEmpty((String) h)) {
                NewEventTrackerUtils.with(baseFragment).pageElSn(8166526).impr().track();
            }
        }
    }

    public af(MConversation mConversation) {
        super(mConversation);
        this.d = mConversation;
    }
}
